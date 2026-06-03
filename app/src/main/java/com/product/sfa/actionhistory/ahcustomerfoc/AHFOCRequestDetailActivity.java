package com.product.sfa.actionhistory.ahcustomerfoc;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerfoc.CustomerFocDatamodel;
import com.product.sfa.merchandisingothers.customerfoc.FOCRequestDetailAdapter;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.AHFocReqPrdDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CusFocPrdDetailsTableAdapter;

import java.util.ArrayList;

public class AHFOCRequestDetailActivity extends AppCompatActivity implements  CustomAlertDialog.OnAlertButtonClickListeners{
    ImageView ivBack;
    TextView tvActivityTitle,tvReqId,tvFromDate,tvToDate,tvCreateDate,tvCusCode;
    RelativeLayout rl_title, rlBack;
    View albView;
    String customer_id,headerid,fromdate,todate,createddate,cus_code,cus_name;
    LanguageManager languageManager;
    ProgressBar progressBar;
    private FOCRequestDetailAdapter CustomerFocAdapter;
    private ArrayList<CustomerFocDatamodel> customerfoc_req = new ArrayList<>();
    private ArrayList<CustomerFocDatamodel> customerfoc = new ArrayList<>();
    Animation fadeInAnimation;
    RecyclerView rvItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            AHFocReqPrdDetailsTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahfocrequest_detail);
            getIntentValues();
            cast();
            initValuesToViews();
            initRequestRecyclerView();
            listeners();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    @Override
    public void onBackPressed() {
        finish();
    }
    private void cast() {
        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        rvItems =findViewById(R.id.rv_return_requests);
        tvReqId =findViewById(R.id.req_id);
        tvCusCode =findViewById(R.id.cus_id);
        tvFromDate =findViewById(R.id.from_date);
        tvToDate =findViewById(R.id.todate);
        tvCreateDate =findViewById(R.id.created_date);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            cus_code = getIntent().getStringExtra("cus_code");
            cus_name = getIntent().getStringExtra("cus_name");
            headerid = getIntent().getStringExtra("headerid");
            fromdate = getIntent().getStringExtra("fromdate");
            todate = getIntent().getStringExtra("todate");
            createddate = getIntent().getStringExtra("createddate");


        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getString(R.string.FOC_Req_Detail));
        tvCusCode.setText(cus_code+"-"+cus_name);
        tvReqId.setText(headerid);
        tvFromDate.setText(getString(R.string.Exp_Start)+fromdate);
        tvToDate.setText(getString(R.string.Exp_End)+todate);
        tvCreateDate.setText(createddate);

    }
    @Override
    protected void onResume() {
        clearData();
        GetCustomerFOCList();
        super.onResume();
    }
    private void clearData() {
        customerfoc_req.clear();
        CustomerFocAdapter.notifyDataSetChanged();
    }

    private void initRequestRecyclerView() {
        setCustomerLayoutManager();

        CustomerFocAdapter = new FOCRequestDetailAdapter(this,customerfoc_req);
        rvItems.setAdapter(CustomerFocAdapter);
    }
    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }
    private  void GetCustomerFOCList(){
        try{
            customerfoc_req.clear();
            customerfoc.addAll(AHFocReqPrdDetailsTableAdapter.getNewCollectionDetailsToSave(headerid));
            for (int i = 0; i < customerfoc.size(); i++) {
                CustomerFocDatamodel model = new CustomerFocDatamodel();
                model.setHeaderId(customerfoc.get(i).getHeaderId());
                model.setPrdCode(customerfoc.get(i).getPrdCode());
                if(languageManager.getLang().equals("en")) {
                    model.setItm_name(customerfoc.get(i).getItm_name());
                }else{
                    model.setItm_name(customerfoc.get(i).getItm_nameArabic());

                }
                model.setSelectedHigherUom(customerfoc.get(i).getSelectedHigherUom());
                model.setCaseQty(customerfoc.get(i).getCaseQty());
                model.setSelectedLowerUom(customerfoc.get(i).getSelectedLowerUom());
                model.setPieceQty(customerfoc.get(i).getPieceQty());
                customerfoc_req.add(model);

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