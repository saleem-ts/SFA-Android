package com.product.sfa.actionhistory.FieldServiceActionHistory.AssetAddingRequest;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AssetAddingRequest.AssetAddingRequestAdapter;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AssetAddingRequest.AssetAddingRequestDataModel;
import com.product.sfa.completedCreditnote.CompletedCreditNoteRequestDataModel;
import com.product.sfa.login.LoginSharedPref;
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
import static com.product.sfa.utils.volley.Constants.GetPreviousCNRPHP;
import static com.product.sfa.utils.volley.Constants.GetPreviousCNRRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetPreviousCNRTag;

public class AssetAddingRequestActivity extends AppCompatActivity  implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    View intentView;
    TextView tvAddRequest,tvRequestCount,tvNoData,tvTitle;
    RecyclerView rvRequestList;
    RelativeLayout rlBack;
    ProgressBar progressBar;
    String fromPage,custID;
    String[] AssetHeaderRequest={"A029004","A029004"};
    String[] AssetHeaderDescr={"LG 43 L 4 Star Direct Cool Single Door Mini Refridgerator ","LG 43 L 4 Star Direct Cool Single Door Mini Refridgerator "};
    String[] AssetHeaderDescr1={"LG 43 L 4 Star Direct Cool Single Door Mini Refridgerator ","LG 43 L 4 Star Direct Cool Single Door Mini Refridgerator "};
    String[] assetReference={"A029004-JW Marriot Marquis Hotel","A029004-JW Marriot Marquis Hotel"};
    private ArrayList<AssetAddingRequestDataModel> credList = new ArrayList<>() ;
    private AssetAddingRequestAdapter assetAddingRequestAdapter;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_asset_adding_request);
            getIntentValue();
            cast();
            initItemRecyclerView();
            getItemData();
            listener();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        tvTitle.setText(R.string.asset_adding_requests);
    }

    private void initItemRecyclerView() {
        rvRequestList=findViewById(R.id.rv_request_list);
        setCustomerLayoutManager();
        assetAddingRequestAdapter = new AssetAddingRequestAdapter( this, credList);
        rvRequestList.setAdapter(assetAddingRequestAdapter);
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
    private void getIntentValue()
    {

        if (getIntent().hasExtra("fromPage")) {
            fromPage = getIntent().getStringExtra("fromPage");
            custID = getIntent().getStringExtra("customer_id");

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent)
            );
        }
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
                        .setUrl(MyApplication.URLNEW + GetAssetAddRequestAHPHP)
                        .setTag(GetAssetAddRequestAHTag)
                        .setListener(this)
                        .setKeys(GetAssetAddRequestAHKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),customerId})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            }
            else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
    //        for(int i=0;i< AssetHeaderRequest.length;i++)
    //        {
    //            AssetAddingRequestDataModel model = new AssetAddingRequestDataModel();
    //            model.setAssetHeaderRequest(AssetHeaderRequest[i]);
    //            model.setAssetHeaderDescr(AssetHeaderDescr[i]);
    //            model.setAssetHeaderDescr1(AssetHeaderDescr1[i]);
    //            model.setAssetReference(assetReference[i]);
    //
    //            credList.add(model); //saving data into arraylist
    //        }
    //        assetAddingRequestAdapter.notifyDataSetChanged();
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
            case GetAssetAddRequestAHTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    assetAddingRequestAdapter.notifyDataSetChanged();

                } else {

                    tvNoData.setVisibility(View.GONE);
                    credList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAssetAddRequestAHJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        AssetAddingRequestDataModel model = new AssetAddingRequestDataModel();
                        model.setAssetAddReqID(res[i][0]);
                        model.setAah_slno(res[i][1]);
                        if (languageManager.getLang().equals("en")) {
                            model.setAah_Name(res[i][2]);
                            model.setCus_Name(res[i][9]);
                            model.setRot_Name(res[i][12]);
                            model.setAst_Name(res[i][15]);
                            model.setRsn_Name(res[i][18]);

                        }else{
                            model.setAah_Name(res[i][20]);
                            model.setCus_Name(res[i][22]);
                            model.setRot_Name(res[i][23]);
                            model.setAst_Name(res[i][24]);
                            model.setRsn_Name(res[i][25]);

                        }
                        model.setAah_rsn_ID(res[i][3]);
                        model.setAah_Remarks(res[i][4]);
                        model.setAah_img(res[i][5]);
                        model.setUdp_ID(res[i][6]);
                        model.setCus_ID(res[i][7]);
                        model.setCus_Code(res[i][8]);
                        model.setRot_ID(res[i][10]);
                        model.setRot_Code(res[i][11]);
                        model.setAst_ID(res[i][13]);
                        model.setAst_Code(res[i][14]);
                        model.setCreatedDate(res[i][16]);
                        model.setRsn_ID(res[i][17]);
                        model.setStatus(res[i][19]);


                        credList.add(model);
                    }
                    assetAddingRequestAdapter.notifyDataSetChanged();
                    tvRequestCount.setText(String.valueOf(credList.size()));
                    progressBar.dismiss();
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetAssetAddRequestAHTag) {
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

