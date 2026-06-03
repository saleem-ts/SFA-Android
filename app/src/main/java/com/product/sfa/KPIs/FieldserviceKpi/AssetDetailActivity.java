package com.product.sfa.KPIs.FieldserviceKpi;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.Image;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;

import com.product.sfa.merchandising.coolertracking.CheckBoxArrayList;
import com.product.sfa.merchandising.coolertracking.RadioButtonArrayList;
import com.product.sfa.merchandising.coolertracking.SpinnerArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static com.product.sfa.utils.MyApplication.URLNEW;

import static com.product.sfa.utils.volley.Constants.SelectCusAssetTrackingDetailKeys;
import static com.product.sfa.utils.volley.Constants.SelectCusAssetTrackingDetailPHP;
import static com.product.sfa.utils.volley.Constants.SelectCusAssetTrackingDetailTag;

public class AssetDetailActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners  {
    View ablView;
    RelativeLayout rl_back;
    TextView tvTitle,tvSerialNo,tvAssetType,tvAssetReference;
    ImageView ivImage,ivPlanoImage;
    ProgressBar progressBar;
    String assetType,assetReference,SerialNo,assetImage,assetPlanoImage,AssetTrackingID;
    RecyclerView RvAssetUpdates;
    private AssetDetailAdapter assetDetailAdapter;
    private ArrayList<AssetTrackingHeaderKpiModel> assetList = new ArrayList<>();
    private ArrayList<CheckBoxArrayList> optionList = new ArrayList<>();
    private ArrayList<RadioButtonArrayList> radioList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asset_detail);
        getIntentValue();
        cast();
        initValuesToViews();
        initItemsRecyclerView();
        getDetailData();
        listners();
    }

    private void initItemsRecyclerView() {
        RvAssetUpdates = findViewById(R.id.rv_asset_update);
        setCustomerLayoutManager();
        assetDetailAdapter = new AssetDetailAdapter(this,assetList,optionList,radioList);
        RvAssetUpdates.setAdapter(assetDetailAdapter);
    }
    private void setCustomerLayoutManager() {
        RvAssetUpdates.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void cast() {
        ablView = findViewById(R.id.abl_asset_track);
        tvTitle = ablView.findViewById(R.id.tv_activity_title);
        rl_back = ablView.findViewById(R.id.rl_back);
        progressBar = new ProgressBar(this);
        tvSerialNo = findViewById(R.id.tv_cooler_asset_code);
        tvAssetType = findViewById(R.id.tv_capacity_value);
        tvAssetReference = findViewById(R.id.tv_cooler_name_value);
        ivImage = findViewById(R.id.iv_image_current);
        ivPlanoImage = findViewById(R.id.iv_image_planogram);

    }
    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.asset_tracking_detail));
        tvSerialNo.setText(SerialNo);
        tvAssetType.setText(assetType);
        tvAssetReference.setText(assetReference);
        Picasso.get().load(assetImage).into(ivImage);
        Picasso.get().load(assetPlanoImage).into(ivPlanoImage);
    }
    private void getIntentValue(){
        if (getIntent().hasExtra("SerialNo")) {
            AssetTrackingID =getIntent().getStringExtra("AssetID");
            SerialNo = getIntent().getStringExtra("SerialNo");
            assetType = getIntent().getStringExtra("AssetType");
            assetReference = getIntent().getStringExtra("AssetReference");
            assetImage = getIntent().getStringExtra("image");
            assetPlanoImage = getIntent().getStringExtra("Planogram");

        }else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    private void listners() {
        rl_back.setOnClickListener(view -> {
            finish();
        });
    }
    public void getDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + SelectCusAssetTrackingDetailPHP)
                    .setListener(this)
                    .setKeys(SelectCusAssetTrackingDetailKeys)
                    .setValues(new String[]{AssetTrackingID})
                    .setTag(SelectCusAssetTrackingDetailTag)
                    .setLogfile(true)
                    .start();

        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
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
            case SelectCusAssetTrackingDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
//                    assetList.clear();
//                    assetDetailAdapter.notifyDataSetChanged();
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelectCusAssetTrackingDetailJson, Constants.JSON_ARRAY_RESULT);

//                    assetList.clear();

                    for (int i = 0; i < res.length; i++) {
                        AssetTrackingHeaderKpiModel model = new AssetTrackingHeaderKpiModel();
                        model.setAssetTrackingID(res[i][0]);
                        model.setAssetTrackDetailID(res[i][1]);
                        model.setQuestion(res[i][2]);
                        model.setAnswer(res[i][3]);
                        model.setType(res[i][4]);
                        model.setRemarks(res[i][5]);
                        model.setQst_Name(res[i][6]);
                        model.setOptions(res[i][7]);
                        if(res[i][4].equals("RB")){
                            String options = "Yes,No";
                            radioList.clear();
                            String[] optionsArray = options.split(",");
                            for(int j = 0; j<optionsArray.length; j++){
                                RadioButtonArrayList model3 = new RadioButtonArrayList();
                                model3.setOptID(j);
                                model3.setName(optionsArray[j]);
                                if(res[i][3].equals(optionsArray[j])){
                                    model3.setSelect(true);
                                } else {
                                    model3.setSelect(false);
                                }
                                radioList.add(model3);
                            }
                            model.setRadioList(radioList);
                        }
                        if(res[i][4].equals("CB")) {
                            String optionsString = model.getOptions();
                            optionList.clear();
                            String[] optionsArray = optionsString.split(",");
                            for (int j = 0; j < optionsArray.length; j++) {
                                CheckBoxArrayList model2 = new CheckBoxArrayList();
                                model2.setOpt_ID(j);
                                model2.setName(optionsArray[j]);
                                if (res[i][3].equals(optionsArray[j])) {
                                    model2.setSelect(true);
                                } else {
                                    model2.setSelect(false);
                                }
                                optionList.add(model2);
                            }
                            model.setCheckList(optionList);
                        }
                        assetList.add(model);
                    }
                    assetDetailAdapter.notifyDataSetChanged();
                    progressBar.dismiss();
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.SelectCusAssetTrackingDetailTag) {
            progressBar.dismiss();
        }
    }
}