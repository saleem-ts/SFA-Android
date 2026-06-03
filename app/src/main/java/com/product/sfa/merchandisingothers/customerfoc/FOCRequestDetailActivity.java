package com.product.sfa.merchandisingothers.customerfoc;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CusFocPrdDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporaryCustomerFocDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.PostCustomerFOCListKeys;
import static com.product.sfa.utils.volley.Constants.PostCustomerFOCListPHP;
import static com.product.sfa.utils.volley.Constants.PostCustomerFOCListTag;

public class FOCRequestDetailActivity extends AppCompact implements  CustomAlertDialog.OnAlertButtonClickListeners{
    ImageView ivBack;
    TextView tvActivityTitle,tvReqId,tvFromDate,tvToDate,tvCreateDate,tvStatus;
    RelativeLayout rl_title, rlBack;
    View albView;
    String customer_id,headerid,fromdate,todate,createddate,status;
    LanguageManager languageManager;
    ProgressBar progressBar;
    private FOCRequestDetailAdapter CustomerFocAdapter;
    private ArrayList<CustomerFocDatamodel> customerfoc_req = new ArrayList<>();
    private ArrayList<CustomerFocDatamodel> customerfoc = new ArrayList<>();
    Animation fadeInAnimation;
    RecyclerView rvItems;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CusFocPrdDetailsTableAdapter.init(this);
        setContentView(R.layout.activity_focrequest_detail);
        getIntentValues();
        cast();
        initValuesToViews();
        initRequestRecyclerView();
        listeners();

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
        tvFromDate =findViewById(R.id.from_date);
        tvToDate =findViewById(R.id.todate);
        tvCreateDate =findViewById(R.id.created_date);
        tvStatus =findViewById(R.id.status);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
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
        customerfoc_req.clear();
        customerfoc.addAll(CusFocPrdDetailsTableAdapter.getNewCollectionDetailsToSave(headerid));
        for (int i = 0; i < customerfoc.size(); i++) {
            CustomerFocDatamodel model = new CustomerFocDatamodel();
            model.setHeaderId(customerfoc.get(i).getHeaderId());
            model.setPrdCode(customerfoc.get(i).getPrdCode());
            if (languageManager.getLang().equals("en")) {
                model.setItm_name(customerfoc.get(i).getItm_name());
            } else{
                model.setItm_name(customerfoc.get(i).getItm_nameArabic());
                 }
            model.setSelectedHigherUom(customerfoc.get(i).getSelectedHigherUom());
            model.setCaseQty(customerfoc.get(i).getCaseQty());
            model.setSelectedLowerUom(customerfoc.get(i).getSelectedLowerUom());
            model.setPieceQty(customerfoc.get(i).getPieceQty());
            model.setStatus(customerfoc.get(i).getStatus());
            status=customerfoc.get(i).getStatus();
            customerfoc_req.add(model);

        }
        if(status.equals("Approved")||status.equals("Rejected")){
            tvStatus.setTextColor(getResources().getColor(R.color.red_three));
        }
        else{
            tvStatus.setTextColor(getResources().getColor(R.color.green_1));
        }
        tvStatus.setText(status);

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