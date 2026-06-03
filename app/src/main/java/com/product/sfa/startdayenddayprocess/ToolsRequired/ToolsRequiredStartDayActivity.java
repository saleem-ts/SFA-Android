package com.product.sfa.startdayenddayprocess.ToolsRequired;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceRequestDetailDataModel;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ToolsRequiredAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetAccessoriesServicesKeys;
import static com.product.sfa.utils.volley.Constants.GetAccessoriesServicesPHP;
import static com.product.sfa.utils.volley.Constants.GetAccessoriesServicesTag;
import static com.product.sfa.utils.volley.Constants.GetServicejobToolListKeys;
import static com.product.sfa.utils.volley.Constants.GetServicejobToolListPhp;
import static com.product.sfa.utils.volley.Constants.GetServicejobToolListTag;

public class ToolsRequiredStartDayActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    View ablCustomerSelection;
    CardView cvSearch;
    ImageView ivClear;
    TextView tvTitle,tvnodata;
    RecyclerView rvtoolslist;
    RelativeLayout rlBack;
    String reqId,isPage="",jobId;
    EditText etSearch,etDiscVal;
    public ProgressBar progressBar;
    private LogFile logFile;
    LanguageManager languageManager;

    private ToolsRequiredStartDayAdapter ToolsAdapter;
    private ArrayList<ServiceRequestDetailDataModel> tools = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tools_required_start_day);
        cast();
        getIntentValues();
        initValuesToViews();
        initItemsRecyclerView();
        getDetailData();
        listener();

    }

    private void cast(){
        ablCustomerSelection = findViewById(R.id.abl_customer_selection);
        rlBack = ablCustomerSelection.findViewById(R.id.rl_back);
        tvTitle = ablCustomerSelection.findViewById(R.id.tv_activity_title);
        cvSearch = findViewById(R.id.cv_search);
        etSearch = findViewById(R.id.et_search);
        rvtoolslist=findViewById(R.id.rv_toolslist);
        tvnodata=findViewById(R.id.tv_nodata);
        ivClear=findViewById(R.id.iv_clear);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        languageManager =new LanguageManager(this);
    }
    private  void  listener(){
        rlBack.setOnClickListener(view -> {
            finish();

        });
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);

                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                    ToolsAdapter.updateList(filter(editable.toString().toLowerCase()));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    ToolsAdapter.updateList(tools);


                }

            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });

    }
    public ArrayList<ServiceRequestDetailDataModel> filter(String searchKey) {
        ArrayList<ServiceRequestDetailDataModel> filteredList = new ArrayList<>();
        if (searchKey == null || searchKey.trim().isEmpty()) {
            return tools; // Return full list if search key is empty
        }

        String key = searchKey.trim().toLowerCase();

        for (ServiceRequestDetailDataModel model : tools) {
            String toolId = model.getToolcode() != null ? model.getToolcode().toLowerCase() : "";
            String toolName = model.getToolname() != null ? model.getToolname().toLowerCase() : "";

            if (toolId.contains(key) || toolName.contains(key)) {
                filteredList.add(model);
            }
        }

        return filteredList;
    }




    private void getIntentValues() {
//        jobId = getIntent().getStringExtra("job_id");
    }
    private void initValuesToViews() {

        tvTitle.setText(getResources().getString(R.string.tools_required));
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

    private void initItemsRecyclerView() {
        setCustomerLayoutManager();
        ToolsAdapter = new ToolsRequiredStartDayAdapter( this, tools);
        rvtoolslist.setAdapter(ToolsAdapter);
    }


    private void setCustomerLayoutManager() {
        rvtoolslist.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    public void getDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetServicejobToolListPhp)
                    .setListener(this)
                    .setKeys(GetServicejobToolListKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(GetServicejobToolListTag)
                    .setLogfile(true)
                    .start();

        } else {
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
            case GetServicejobToolListTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    tvnodata.setVisibility(View.VISIBLE);
                } else {
                    try {
                        tvnodata.setVisibility(View.GONE);
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }

                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServicejobToolListJson, Constants.JSON_ARRAY_RESULT);

                        for (int i = 0; i < res.length; i++) {
                            ServiceRequestDetailDataModel model = new ServiceRequestDetailDataModel();
                            model.setToolId(res[i][0]);
                            model.setToolcode(res[i][2]);
                            if(languageManager.getLang().equals("en"))
                                model.setToolname(res[i][1]);
                            else
                                model.setToolname(res[i][3]);
                            model.setInv_qty(res[i][4]);
                            tools.add(model);
                        }
                        ToolsAdapter.notifyDataSetChanged();
                        progressBar.dismiss();
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetAccessoriesServicesPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                    break;
                }

            }

        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetServicejobToolListTag: {
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.GetAccessoriesServicesPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
            }
            break;
        }




    }
}