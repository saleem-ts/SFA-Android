package com.product.sfa.actionhistory.AHSplPrice;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.SpecialPrice.SpecialPriceDataModel;
import com.product.sfa.merchandisingothers.SpecialPrice.SpecialPriceHeaderAdapter;
import com.product.sfa.merchandisingothers.SpecialPrice.SpecialPriceItemSelectionActivity;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.SpecialPricerRequestTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelectSpecialPriceRequestKeys;
import static com.product.sfa.utils.volley.Constants.SelectSpecialPriceRequestPHP;
import static com.product.sfa.utils.volley.Constants.SelectSpecialPriceRequestTag;
import static com.product.sfa.utils.volley.ConstantsNew.AHSelSpecialPriceRequestKeys;
import static com.product.sfa.utils.volley.ConstantsNew.AHSelSpecialPriceRequestPHP;
import static com.product.sfa.utils.volley.ConstantsNew.AHSelSpecialPriceRequestTag;

public class AHSpecialPriceHeaderActivity extends AppCompact implements
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners  {
    RelativeLayout rladdnew,rlBack;
    RecyclerView rvRequest;
    View albView;
    ImageView ivBack;
    String customer_id,transaction_id,fromPage;
    TextView tvActivityTitle,tvNoData,tvRequestCount;
    String[] Header={"HT_FEED","HTFEED2"};
    String[] Date={"20-dec-2024|2:23","20-dec-2024|2:25"};
    String[] Status={"Completed","2ndLevel"};
    private ArrayList<SpecialPriceDataModel> reqList = new ArrayList<>();
    private AHSpecialPriceHeaderAdapter specialPriceHeaderAdapter;
    ProgressBar progressBar;
    LanguageManager languageManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SpecialPricerRequestTableAdapter.init(this);
        setContentView(R.layout.ah_activity_special_price_header);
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
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage= getIntent().getStringExtra("fromPage");

        } else {
            throw new RuntimeException("No customerId has been send via intent");
        }
    }


    private void getRequestData() {
        String cusid,cseid;
        if(fromPage.equals("ah"))
        {
            cusid=customer_id;
            cseid = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

        }else{
            cusid="";
            cseid="";
        }

          new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + AHSelSpecialPriceRequestPHP)
                .setTag(AHSelSpecialPriceRequestTag)
                .setListener(this)
                .setKeys(AHSelSpecialPriceRequestKeys)
                .setValues(new String[]{
                       cusid,LoginSharedPref.getRouteId(),cseid
                })
                .setSupplementary(null)
                .setLogfile(true)
                .start();
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Special_Price_Request));

    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
//        rladdnew.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                SpecialPricerRequestTableAdapter.delete();
//                Intent intent = new Intent(AHSpecialPriceHeaderActivity.this, SpecialPriceItemSelectionActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage", fromPage);
//                startActivity(intent);
//            }
//        });

    }

    private void initCustomerRecyclerView() {
        rvRequest = findViewById(R.id.rv_new_open_request_header);
        setCustomerLayoutManager();
        specialPriceHeaderAdapter = new AHSpecialPriceHeaderAdapter(this, reqList);
        rvRequest.setAdapter(specialPriceHeaderAdapter);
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
//        rladdnew = findViewById(R.id.rl_add_new_request_header);
        tvRequestCount = findViewById(R.id.tv_open_request_header_count);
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
        if (tag == ConstantsNew.AHSelSpecialPriceRequestTag) {
            reqList.clear();
            if (response.contains(Constants.JSON_NO_DATA)) {
              //  showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.AHSelSpecialPriceRequestJson,
                        Constants.JSON_ARRAY_RESULT);

                for (int i=0;i<res.length;i++)
                {
                    SpecialPriceDataModel model = new SpecialPriceDataModel();
                    model.setSpr_ID(res[i][0]);
                    model.setSpr_fromDate(res[i][2]);
                    model.setSpr_toDate(res[i][3]);
                    model.setCreatedDate(res[i][4]);
                    if(languageManager.getLang().equals("en")) {
                        model.setStatus(res[i][5]);
                        model.setSpr_Name(res[i][1]);

                    }else{
                        model.setStatus(res[i][7]);
                        model.setSpr_Name(res[i][1]);
                    }
                    model.setCurrent_Level(res[i][6]);
                    reqList.add(model);
                }
                tvRequestCount.setText(String.valueOf(reqList.size()));
                specialPriceHeaderAdapter.notifyDataSetChanged();
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.SelectSpecialPriceRequestTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }



    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

}