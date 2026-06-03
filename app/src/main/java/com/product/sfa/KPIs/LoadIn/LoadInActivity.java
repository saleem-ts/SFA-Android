package com.product.sfa.KPIs.LoadIn;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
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
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.LoadInHeaderListTag;

public class LoadInActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    private ArrayList<LoadInHomeArrayList> item_list = new ArrayList<>();
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rl_back,rlClear;
    CardView cvCompleted, cvPending, cvNotProcessed,cvRejected;
    TextView tvAppBarTitle,tvNoData,tvLiCopmletedCount,tvLiNotProcessedCount,tvLiPendingCount,tvLiRejectCount;
    LoadInAdapter AdapterLoadIn;
    Animation fadeInAnimation;

    public ProgressBar progressBar;
    private LogFile logFile;
    String liCompleted,liNotProcessed,liPending,liRejected;
    Boolean LiCompleted = true, LiNotProcessed = true, LiPending = true, LiRejected = true;;
    EditText etSearch;





    String[] CusName = {"TRN567896","TRN567896"};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_load_in);
        getIntentValues();
        cast();
        initValuestoviews();
        initItemsRecylerView();
        callLoadInCustomerListPhp();
        lisners();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("liCompleted")) {
            liCompleted = getIntent().getStringExtra("liCompleted");
            liNotProcessed = getIntent().getStringExtra("liNotProcessed");
            liPending = getIntent().getStringExtra("liPending");
            liRejected = getIntent().getStringExtra("liRejected");
        } else {
            throw new RuntimeException("No liCompleted has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        liCompleted = savedInstanceState.getString("liCompleted");
        liNotProcessed = savedInstanceState.getString("liNotProcessed");
        liPending = savedInstanceState.getString("liPending");
        liRejected = savedInstanceState.getString("liRejected");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("liCompleted", liCompleted);
        outState.putString("liNotProcessed", liNotProcessed);
        outState.putString("liPending", liPending);
        outState.putString("liRejected", liRejected);
    }


    private void initValuestoviews() {
        tvAppBarTitle.setText(getResources().getString(R.string.load_in));

        cvCompleted.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvPending.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvNotProcessed.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvRejected.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));

        tvLiCopmletedCount.setText(liCompleted);
        tvLiPendingCount.setText(liPending);
        tvLiNotProcessedCount.setText(liNotProcessed);
        tvLiRejectCount.setText(liRejected);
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
        tvLiRejectCount=inventView.findViewById(R.id.tv_rejected_count_loadin_kpi);
        cvRejected=inventView.findViewById(R.id.cv_rejected_load_in_kpi);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);

        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);


    }
    private void lisners() {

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
                cvCompleted.startAnimation(fadeInAnimation);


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
                cvRejected.startAnimation(fadeInAnimation);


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
    }
    private ArrayList<LoadInHomeArrayList> filter() {
        ArrayList<LoadInHomeArrayList> filerList = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            if (LiCompleted) {
                if (item_list.get(i).getStatus().equals("Load In Completed")) {
                    filerList.add(item_list.get(i));
                }
            }

            if (LiPending) {
                if (item_list.get(i).getStatus().equals("Load In Pending")) {
                    filerList.add(item_list.get(i));
                }
            }

            if (LiNotProcessed) {
                if (item_list.get(i).getStatus().equals("Load In Not Processed")) {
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
            if (model.getTransactionId().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void callLoadInCustomerListPhp() {
        CheckNetworkStatus status1 = new CheckNetworkStatus(getApplicationContext());
        if (status1.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                .setUrl(URL + Constants.LoadInHeaderListPHP)
                .setTag(LoadInHeaderListTag)
                .setListener(this)
                .setKeys(Constants.LoadInHeaderListRequestKeys)
                .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)})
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

    }

    private void initItemsRecylerView() {
        rvItems= findViewById(R.id.rv_load_in_kpi);
        setCustomerLayoutManager();
        AdapterLoadIn= new LoadInAdapter( this, item_list);
        rvItems.setAdapter(AdapterLoadIn);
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
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(LoadInHeaderListTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.LoadInHeaderListTag);
                    logFile.generateKeyValueLog("Response", response);

                }
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadInHeaderListJson,
                        Constants.JSON_ARRAY_RESULT);
                item_list.clear();
                for (int i = 0; i < res.length; i++) {
                    LoadInHomeArrayList model = new LoadInHomeArrayList();
                    model.setLih_ID(res[i][0]);
                    model.setTransactionId(res[i][2]);
                    model.setDate(res[i][5]);
                    model.setTime(res[i][6]);
                    model.setStatus(res[i][7]);
                    if(res[i][7].equals("Load In Completed")){
                        model.setStatusNew("DD");
                        model.setLoadStatusManualUpdateFlag("Y");
                    }
                    else{
                        model.setStatusNew("NP");
                        model.setLoadStatusManualUpdateFlag("Y");
                    }

                    item_list.add(model);
                }
                AdapterLoadIn.notifyDataSetChanged();

            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case LoadInHeaderListTag: {
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoadInHeaderListPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
                progressBar.dismiss();
            }
        }
    }
}