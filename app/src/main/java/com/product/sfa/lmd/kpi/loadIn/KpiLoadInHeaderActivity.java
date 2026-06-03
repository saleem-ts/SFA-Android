package com.product.sfa.lmd.kpi.loadIn;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.LoadInHomeArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;

public class KpiLoadInHeaderActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    private ArrayList<LoadInHomeArrayList> item_list = new ArrayList<>();
    KpiLoadInHeaderAdapter AdapterLoadIn;

    RecyclerView rvItems;
    View inventView;
    RelativeLayout rl_back,rlClear;
    CardView cvCompleted, cvPending, cvNotProcessed,cvRejected;
    TextView tvAppBarTitle,tvNoData,tvLiCopmletedCount,tvLiNotProcessedCount,tvLiPendingCount,tvLiRejectedCount;
    public ProgressBar progressBar;
    private LogFile logFile;
    String dispatch_li_completed,dispatch_li_not_processed,dispatch_li_pending_value,liRejected,li_total_count;
    Boolean LiCompleted = true, LiNotProcessed = true, LiPending = true , LiRejected = true;
    EditText etSearch;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpi_load_in_header);
        getIntentValues();
        cast();
        initValuestoviews();
        initItemsRecylerView();
        callLoadInCustomerListPhp();
        lisners();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void initValuestoviews() {
        try {
            tvAppBarTitle.setText(getResources().getString(R.string.KPI_Load_In));

            cvCompleted.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
            cvPending.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
            cvNotProcessed.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
            cvRejected.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));

            tvLiCopmletedCount.setText(dispatch_li_completed);
            tvLiPendingCount.setText(dispatch_li_pending_value);
            tvLiNotProcessedCount.setText(dispatch_li_not_processed);
            tvLiRejectedCount.setText(liRejected);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }
    private void initItemsRecylerView() {
        try{
        rvItems = findViewById(R.id.rv_load_in_kpi);
        setCustomerLayoutManager();
        AdapterLoadIn = new KpiLoadInHeaderAdapter(this, item_list);
        rvItems.setAdapter(AdapterLoadIn);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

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
    private void getIntentValues() {
        try{
        if (getIntent().hasExtra("dispatch_li_completed")) {
            dispatch_li_completed = getIntent().getStringExtra("dispatch_li_completed");
            dispatch_li_not_processed = getIntent().getStringExtra("dispatch_li_not_processed");
            dispatch_li_pending_value = getIntent().getStringExtra("dispatch_li_pending_value");
            liRejected = getIntent().getStringExtra("liRejected");
            li_total_count = getIntent().getStringExtra("li_total_count");
        } else {
            throw new RuntimeException("No liCompleted has been send via intent");
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }
    private void cast() {
        inventView =findViewById(R.id.dl_load_in_kpi);
        rl_back=inventView.findViewById(R.id.rl_back);
        tvAppBarTitle=inventView.findViewById(R.id.tv_activity_title);
        cvCompleted=inventView.findViewById(R.id.rl_completd_load_in_kpi);
        cvPending=inventView.findViewById(R.id.rl_pending_load_in_kpi);
        cvNotProcessed=inventView.findViewById(R.id.rl_not_approvel_loadin_kpi);
        tvNoData=inventView.findViewById(R.id.tv_nodata);
        tvLiCopmletedCount=inventView.findViewById(R.id.tv_completed_count_load_in_kpi);
        tvLiPendingCount=inventView.findViewById(R.id.tv_pending_approvel_count_loadin_kpi);
        tvLiNotProcessedCount=inventView.findViewById(R.id.tv_not_approvel_count_loadin_kpi);
        etSearch=inventView.findViewById(R.id.et_load_in_kpi);
        rlClear=inventView.findViewById(R.id.rel_clear_search_Cus_item_list);
        tvLiRejectedCount=inventView.findViewById(R.id.tv_rejected_count_loadin_kpi);
        cvRejected=inventView.findViewById(R.id.cv_rejected_load_in_kpi);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);


    }
    private void lisners() {
        try {

            rl_back.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                    if (etSearch.getText().length() > 0) {
                        rlClear.setVisibility(View.VISIBLE);
                    } else {
                        rlClear.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    if (etSearch.getText().length() > 0) {
                        rlClear.setVisibility(View.VISIBLE);
                        AdapterLoadIn.updateList(filterSearch(editable.toString().trim()));
                    } else {
                        rlClear.setVisibility(View.INVISIBLE);
                        AdapterLoadIn.updateList(item_list);
                    }
                }

            });
            rlClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
            cvCompleted.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (LiCompleted) {
                        LiCompleted = false;
                        cvCompleted.setBackground(getResources().getDrawable(R.drawable.background_ar));
                        AdapterLoadIn.updateList(filter());
                    } else {
                        LiCompleted = true;
                        cvCompleted.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
                        AdapterLoadIn.updateList(filter());
                    }
                }

            });
            cvPending.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (LiPending) {
                        LiPending = false;
                        cvPending.setBackground(getResources().getDrawable(R.drawable.background_ar));
                        AdapterLoadIn.updateList(filter());
                    } else {
                        LiPending = true;
                        cvPending.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
                        AdapterLoadIn.updateList(filter());
                    }
                }

            });
            cvNotProcessed.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (LiNotProcessed) {
                        LiNotProcessed = false;
                        cvNotProcessed.setBackground(getResources().getDrawable(R.drawable.background_ar));
                        AdapterLoadIn.updateList(filter());
                    } else {
                        LiNotProcessed = true;
                        cvNotProcessed.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
                        AdapterLoadIn.updateList(filter());
                    }
                }

            });

            cvRejected.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (LiRejected) {
                        LiRejected = false;
                        cvRejected.setBackground(getResources().getDrawable(R.drawable.background_ar));
                        AdapterLoadIn.updateList(filter());
                    } else {
                        LiRejected = true;
                        cvRejected.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
                        AdapterLoadIn.updateList(filter());
                    }
                }

            });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private ArrayList<LoadInHomeArrayList> filter() {
        ArrayList<LoadInHomeArrayList> filerList = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            if (LiCompleted) {
                if (item_list.get(i).getStatus().equals("Completed")) {
                    filerList.add(item_list.get(i));
                }
            }

            if (LiPending) {
                if (item_list.get(i).getStatus().equals("Pending")) {
                    filerList.add(item_list.get(i));
                }
            }

            if (LiNotProcessed) {
                if (item_list.get(i).getStatus().equals("Not Processed")) {
                    filerList.add(item_list.get(i));
                }
            }

            if (LiRejected) {
                if (item_list.get(i).getStatus().equals("Rejected")) {
                    filerList.add(item_list.get(i));
                }
            }
        }

        return filerList;
    }
    public ArrayList<LoadInHomeArrayList> filterSearch(String searchKey) {
            ArrayList<LoadInHomeArrayList> list = new ArrayList<>();
            for (int i = 0; i < item_list.size(); i++) {
                LoadInHomeArrayList model = item_list.get(i);
                if (model.getCusCode().toLowerCase().contains(searchKey) || model.getOrdId().toLowerCase().contains(searchKey) || model.getCusName().toLowerCase().contains(searchKey)) {
                    list.add(model);
                }
            }
            return list;

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
    private void callLoadInCustomerListPhp() {

        try{
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.SelKpiLoadInHeader)
                    .setTag(Constants.SelKpiLoadInHeaderTag)
                    .setListener(this)
                    .setKeys(Constants.SelKpiLoadInHeaderRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),"0"})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "");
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try{
        switch (String.valueOf(tag)) {
            case Constants.SelKpiLoadInHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelKpiLoadInHeaderJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {

                            for (int i = 0; i < res.length; i++) {
                                LoadInHomeArrayList model = new LoadInHomeArrayList();
                                model.setOrdId(res[i][0]);
                                model.setRot_ID(res[i][1]);
                                model.setRot_Code(res[0][2]);
                                model.setRot_Name(res[i][3]);
                                model.setCusId(res[i][4]);
                                model.setCusCode(res[i][5]);
                                model.setDispatchID(res[i][7]);
                                model.setDispatchNo(res[i][8]);
                                model.setDate(res[i][9]);
                                model.setStatus(res[i][10]);
                                model.setModifiedDate(res[i][11]);
                                model.setTime(res[i][13]);
                                model.setType(res[i][14]);
                                model.setPaymentType(res[i][15]);
                                model.setDsp_ord_id(res[i][16]);
                                if(languageManager.getLang().equals("en"))
                                    model.setCusName(res[i][6]);
                                else
                                    model.setCusNameAr(res[i][12]);

                                item_list.add(model);
                            }
                            AdapterLoadIn.notifyDataSetChanged();
                        }
                        else {
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.SelKpiLoadInHeaderTag);
                                logFile.generateKeyValueLog("Response", response);

                            }
                        }
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.SelKpiLoadInHeader);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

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
            case Constants.SelKpiLoadInHeaderTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.SelKpiLoadInHeaderTag, null);
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.SelKpiLoadInHeader);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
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