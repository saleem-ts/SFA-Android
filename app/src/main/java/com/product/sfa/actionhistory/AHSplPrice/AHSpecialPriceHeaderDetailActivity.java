package com.product.sfa.actionhistory.AHSplPrice;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.SpecialPrice.HeaderDetailAdapter;
import com.product.sfa.merchandisingothers.SpecialPrice.SpecialPriceDataModel;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelectSpecialPriceRequestDetailKeys;
import static com.product.sfa.utils.volley.Constants.SelectSpecialPriceRequestDetailPHP;
import static com.product.sfa.utils.volley.Constants.SelectSpecialPriceRequestDetailTag;
import static com.product.sfa.utils.volley.ConstantsNew.AHSelSpecialPriceDetailsKeys;
import static com.product.sfa.utils.volley.ConstantsNew.AHSelSpecialPriceDetailsPHP;
import static com.product.sfa.utils.volley.ConstantsNew.AHSelSpecialPriceDetailsTag;

public class AHSpecialPriceHeaderDetailActivity extends AppCompact implements
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners  {

    RelativeLayout rlBack;
    RecyclerView rvRequest;
    View albView;
    ImageView ivBack;
    String customer_id,transaction_id,fromPage;
    TextView tvActivityTitle,tvNoData,tvRequestCount;
    String spr_ID,
            spr_Name,
            spr_fromDate,
            spr_toDate,
            CreatedDate,
            Status,Current_Level,cuscode,cusname,page;
    TextView tv_spr_Name,
            tv_spr_fromDate,
            tv_spr_toDate,
            tv_CreatedDate,
            tvCustomer,
            tv_Status,tv_Appr;
    ProgressBar progressBar;
    AHHeaderDetailAdapter headerDetailAdapter;
LanguageManager languageManager;

    private ArrayList<SpecialPriceDataModel> itemList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ah_activity_special_price_header_detail);
        cast();
        getIntentValues();
        initValuesToViews();
        initCustomerRecyclerView();
        getRequestData();
        listeners();

    }
    @Override
    public void onResume() {
        super.onResume();
//        progressBar.setCancelable(false);
//        progressBar.show();

    }
    private void getRequestData() {

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW +AHSelSpecialPriceDetailsPHP )
                .setTag(AHSelSpecialPriceDetailsTag)
                .setListener(this)
                .setKeys(AHSelSpecialPriceDetailsKeys)
                .setValues(new String[]{
                       spr_ID
                })
                .setSupplementary(null)
                .setLogfile(true)
                .start();
    }



    private void getIntentValues() {
        if (getIntent().hasExtra("spr_ID")) {
            spr_ID = getIntent().getStringExtra("spr_ID");
            spr_Name = getIntent().getStringExtra("spr_Name");
            spr_fromDate= getIntent().getStringExtra("spr_fromDate");
            spr_toDate= getIntent().getStringExtra("spr_toDate");
            CreatedDate= getIntent().getStringExtra("CreatedDate");
            Status= getIntent().getStringExtra("Status");
            Current_Level= getIntent().getStringExtra("Current_Level");
            cusname= getIntent().getStringExtra("cusname");
            cuscode= getIntent().getStringExtra("cuscode");
            page= getIntent().getStringExtra("page");

        } else {
            throw new RuntimeException("No customerId has been send via intent");
        }
    }




    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Special_Price_Request));
        tv_spr_Name. setText(spr_Name);
        tv_spr_fromDate. setText(spr_fromDate);
        tv_spr_toDate. setText(spr_toDate);
        if (page.equals("KPI")){
            tvCustomer.setVisibility(View.VISIBLE);
        tvCustomer.setText(cuscode + " - " + cusname);}
        else tvCustomer.setVisibility(View.GONE);

        if (Status.equals(getResources().getString(R.string.level_approved)) || Status.equals(getResources().getString(R.string.rejected)) ){
            if (Status.equals(getResources().getString(R.string.rejected))){
                tv_Status.setText(Status);
                tv_Status.setTextColor(Color.parseColor("#e4a5a5"));}
            else  if (Status.equals(getResources().getString(R.string.level_approved))) {
                tv_Status.setText(getResources().getString(R.string.completed));
                tv_Status.setTextColor(Color.parseColor("#bbdeb8"));
            }
        }
        else{
            tv_Status.setText(getResources().getString(R.string.level) +Current_Level);
            if (Current_Level.equals("1"))
                tv_Status.setTextColor(Color.parseColor("#d7d1a9"));
            else if (Current_Level.equals("2"))
                tv_Status.setTextColor(Color.parseColor("#b4badc"));
        }


    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });

    }

    private void initCustomerRecyclerView() {
        rvRequest = findViewById(R.id.rv_new_open_request_header);
        setCustomerLayoutManager();
        headerDetailAdapter = new AHHeaderDetailAdapter(this, itemList);
        rvRequest.setAdapter(headerDetailAdapter);
    }
    private void setCustomerLayoutManager() {
        rvRequest.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void cast() {
        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tv_spr_Name=findViewById(R.id.tv_header_id_new_request_adapter);
                tv_spr_fromDate=findViewById(R.id.tv_date_load_request_adapter);
                tv_spr_toDate=findViewById(R.id.tv_time_load_request_adapter);
        tvCustomer=findViewById(R.id.tvCustomer);

                tv_Status=findViewById(R.id.tv_status_request);
                tv_Appr=findViewById(R.id.tv_Appr_req_price);

        progressBar= new ProgressBar(this);
        languageManager=new LanguageManager(this);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == AHSelSpecialPriceDetailsTag) {
            itemList.clear();
            if (response.contains(Constants.JSON_NO_DATA)) {
                //  showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.AHSelSpecialPriceDetailsJson,
                        Constants.JSON_ARRAY_RESULT);

                for (int i=0;i<res.length;i++)
                {
                    SpecialPriceDataModel model = new SpecialPriceDataModel();
                    if(languageManager.getLang().equals("en")) {
                        model.setItm_name(res[i][0]);
                        model.setStatus(res[i][4]);

                    }else{
                        model.setItm_name(res[i][6]);
                        model.setStatus(res[i][7]);
                    }
                    model.setPrd_code(res[i][1]);
                    model.setHuom(res[i][2]);
                    model.setHprice(res[i][3]);
                    if (res[i][4].equals(getResources().getString(R.string.Pending)))
                        tv_Appr.setVisibility(View.INVISIBLE);
                    model.setChangedPrice(res[i][5]);
                    itemList.add(model);
                }
                headerDetailAdapter.notifyDataSetChanged();
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.SelectSpecialPriceRequestDetailTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }
}