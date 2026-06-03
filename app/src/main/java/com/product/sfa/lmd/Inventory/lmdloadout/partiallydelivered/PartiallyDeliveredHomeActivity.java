package com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelPDPHP;
import static com.product.sfa.utils.volley.Constants.SelPDTag;

public class PartiallyDeliveredHomeActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
    private ArrayList<FullyDeliveredHomeArrayList> customer_list = new ArrayList<>();
    private PartiallyDeliveredHomeAdapter partially_delivered_adapter;
    private RecyclerView rvCustomer;
    private LogFile logFile;
    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle,tvNoData;
    EditText etSearch;
    RelativeLayout rl_title,rlBack;
    View albView;
    String empId;
    public ProgressBar progressBar;
    LanguageManager languageManager;

    private String driverID, loadOutType, intentFlag;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_partially_delivered_home);
        cast();
        getIntentValues();
        initValuesToViews();
        initCustomerRecyclerView();
        //getcustomerdata();
//        fontSizeAssign(screenTextSize);
        listeners();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        //callForPartDeliveredCustomerListPhp();

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

        }
    public void onBackPressed() {
        finish();
    }
    @Override
    protected void onResume() {
        super.onResume();

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            clearData();
            progressBar.setCancelable(false);
            progressBar.show();
            callForPartDeliveredCustomerListPhp();
        } else {
            showAlertDialog(getString(R.string.alert), getString(R.string.No_internet_connection),
                    getString(R.string.Try_again), getString(R.string.Discard), "", null);
        }
    }

    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        intentFlag = savedInstanceState.getString("intentFlag");
        //empID = savedInstanceState.getString("empID");
        loadOutType = savedInstanceState.getString("loadOutType");
        driverID = savedInstanceState.getString("driverID");
        empId = savedInstanceState.getString("empId");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("intentFlag", intentFlag);
        // outState.putString("empID", empID);
        outState.putString("loadOutType", loadOutType);
        outState.putString("driverID", driverID);
        outState.putString("empId", empId);

    }

    private void getIntentValues() {
        try{
        if (getIntent().hasExtra("intentFlag")) {
            intentFlag = getIntent().getStringExtra("intentFlag");
            //empID = getIntent().getStringExtra("empID");
            loadOutType = getIntent().getStringExtra("loadOutType");
            empId = getIntent().getStringExtra("empId");
            if (loadOutType.equals("V")) {
                driverID = getIntent().getStringExtra("driverID");
            } else {
                driverID = "";
            }


        } else {
            throw new RuntimeException("No intentFlag has been send via intent");
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

//    private void getcustomerdata() {
//        for(int i=0;i< customer_name.length;i++)
//        {
//            FullyDeliveredHomeArrayList model = new FullyDeliveredHomeArrayList();
//            model.setCustomer_name(customer_name[i]);
//            model.setCustomer_phone(customer_phone[i]);
//            model.setCusShortName(customer_order_no[i]);
//            model.setCreatedDate(customer_date[i]);
//            model.setCustomer_time(customer_time[i]);
//            customer_list.add(model);
//
//        }
//        partially_delivered_adapter.notifyDataSetChanged();
//
//    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search_partially_delivered_home);
        etSearch = findViewById(R.id.tv_search_partially_delivered_home);
        ivClear = findViewById(R.id.iv_clear_partially_delivered_home);
        tvNoData = findViewById(R.id.tv_nodata_partially_delivered_home);
        rl_title = albView.findViewById(R.id.rl_title);
        rlBack = albView.findViewById(R.id.rl_back);
        progressBar = new ProgressBar(this);
        languageManager= new LanguageManager(this);
        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.rl_partially_delivered_home));
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.LOpartially_delivered);
    }


    private void initCustomerRecyclerView() {
        try{
        rvCustomer = findViewById(R.id.rv_customers_partially_delivered_home);
        setCustomerLayoutManager();
        partially_delivered_adapter = new PartiallyDeliveredHomeAdapter(this, customer_list);
        rvCustomer.setAdapter(partially_delivered_adapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private void setCustomerLayoutManager() {
        rvCustomer.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData() {
        customer_list.clear();
        partially_delivered_adapter.notifyDataSetChanged();
    }

    private void listeners() {
        try{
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
                    partially_delivered_adapter.updateList(filter(editable.toString().toLowerCase()));

                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    partially_delivered_adapter.updateList(filter(editable.toString().toLowerCase()));

                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private void callForPartDeliveredCustomerListPhp() {
        try{
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW +SelPDPHP)
                .setTag(SelPDTag)
                .setListener(this)
                .setKeys(Constants.SelPDRequestKeys)
                .setValues(new String[]{LoginSharedPref.getUsrId(),LoginSharedPref.getRouteId()})
                .setSupplementary(null)
                .setLogfile(true)
                .start();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }


    public ArrayList<FullyDeliveredHomeArrayList> filter(String searchKey) {
        ArrayList<FullyDeliveredHomeArrayList> list = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            FullyDeliveredHomeArrayList model = customer_list.get(i);
            if (model.getDeliveryNumber().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
//        if (String.valueOf(tag).equals(Constants.LoPartDeliveredListTag)) {
//            callForPartDeliveredCustomerListPhp();
//        }
        if (String.valueOf(tag).equals("Exit")) {
            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Nodata")) {
            finish();
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
       try{
        switch (String.valueOf(tag)) {
            case SelPDTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);

                }
                else {
                    tvNoData.setVisibility(View.GONE);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SelPDJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        customer_list.clear();
                        for (int i = 0; i < res.length; i++) {
                            FullyDeliveredHomeArrayList model = new FullyDeliveredHomeArrayList();
                            model.setDeliveryNumber(res[i][0]);
                            model.setCreatedDate(res[i][1]);
                            model.setCusCode(res[i][2]);
                            if (languageManager.getLang().equals("en"))
                            model.setCustomer_name(res[i][3]);
                            else
                            model.setCustomer_name(res[i][10]);
                            model.setDln_ID(res[i][4]);
                            model.setOrd_ID(res[i][5]);
                            model.setCusID(res[i][6]);
                            model.setReadyToLoadOut(res[i][7]);
                            model.setDspId(res[i][11]);
                            model.setEmpId(empId);
                            customer_list.add(model);
                        }
                        partially_delivered_adapter.notifyDataSetChanged();
                    }
                }
                break;
            }
        }
       } catch (Exception ex) {
           ex.printStackTrace();
           StackTraceElement element = ex.getStackTrace()[0];
           String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
           String fullMessage = String.valueOf(ex) + "\n" + location;
           showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
       }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case SelPDTag:
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( SelPDPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog(getString(R.string.alert), errorMessage, getString(R.string.Try_again), getString(R.string.Discard), "", null);
        }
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