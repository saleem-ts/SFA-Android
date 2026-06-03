package com.product.sfa;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;

import java.util.ArrayList;

public class PendingUploadActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners {

    private static PendingUploadActivity activity;
    public ProgressBar progressBar;
    TextView tvActivityTitle, tvNoData;
    RelativeLayout rlTitle;
    Button btSync;
    View albView;
    RecyclerView rvPendingList;
    EditText etSearch;
    ImageView ivClear;
    LanguageManager languageManager;
    ArrayList<CollectionHeaderDataModel> pendingList = new ArrayList<>();

    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {
            String action = intent.getAction();
            if (action.equals("pendingUpload")) {

                showAlertDialog("", getResources().getString(R.string.All_Pending_Uploads_Synced),
                        getResources().getString(R.string.ok), "", "upload", null);

            }
        }
    };
    private PendingUploadAdapter pendingUploadAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        NewCollectionHeaderTableAdapter.init(this);

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_pending_upload);
        cast();
        initValuesToViews();
        listeners();
        initCustomerRecyclerView();
        getPendingData();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void getPendingData() {
        pendingList.clear();
        ArrayList<CollectionHeaderDataModel> list = new ArrayList<>();
        list.addAll(NewCollectionHeaderTableAdapter.getPendingUploadData());
        for (int i = 0; i < list.size(); i++) {
            CollectionHeaderDataModel model = new CollectionHeaderDataModel();
            model.setTransaction_id(list.get(i).getTransaction_id());
            model.setCustomer_code(CustomerTableAdapter.getSingleCustomerCode(list.get(i).getCus_id()));
            model.setCollection_date(list.get(i).getCollection_date());
            model.setCollection_time(list.get(i).getCollection_time());
            model.setTransType(list.get(i).getTransType());
            model.setCus_id(list.get(i).getCus_id());
            if(languageManager.getLang().equals("en")){
                model.setCustomer_name(CustomerTableAdapter.getSingleCustomerName(list.get(i).getCus_id()));
            }else{
                model.setCustomer_name(CustomerTableAdapter.getSingleCustomerNameArabic(list.get(i).getCus_id()));
            }
            pendingList.add(model);
        }
        pendingUploadAdapter.notifyDataSetChanged();

        if (pendingList.size() > 0) {
            tvNoData.setVisibility(View.GONE);
            btSync.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.VISIBLE);
            btSync.setVisibility(View.GONE);
        }


    }

    private void initCustomerRecyclerView() {
        setCustomerLayoutManager();
        pendingUploadAdapter = new PendingUploadAdapter(this, pendingList);
        rvPendingList.setAdapter(pendingUploadAdapter);
    }

    private void setCustomerLayoutManager() {
        rvPendingList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void listeners() {
        rlTitle.setOnClickListener(view -> {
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
                    pendingUploadAdapter.updateList(filter(editable.toString().toLowerCase()));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    pendingUploadAdapter.updateList(pendingList);


                }

            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        btSync.setOnClickListener(v -> {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                registerReceiver(broadcast_reciever, new IntentFilter("pendingUpload"),Context.RECEIVER_NOT_EXPORTED);

            } else {
                registerReceiver(broadcast_reciever, new IntentFilter("pendingUpload"));

            }
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(PendingUploadActivity.this, "pendingUpload", PendingUploadActivity.activity);
                    dataSynchronizing.callAllOfflineData();
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                            getResources().getString(R.string.ok), "", "", null);
                }
        });


    }

    public ArrayList<CollectionHeaderDataModel> filter(String searchKey) {
        ArrayList<CollectionHeaderDataModel> list = new ArrayList<>();
        for (int i = 0; i < pendingList.size(); i++) {
            CollectionHeaderDataModel model = pendingList.get(i);
            if (model.getTransaction_id().toLowerCase().contains(searchKey) || model.getTransType().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlTitle = albView.findViewById(R.id.rl_back);
        etSearch = findViewById(R.id.et_search_pending_upload);
        ivClear = findViewById(R.id.iv_clear_pending_upload);
        rvPendingList = findViewById(R.id.rv_pending_upload);
        btSync = findViewById(R.id.btn_sync_pending_upload);
        tvNoData = findViewById(R.id.tv_nodata_pending_upload);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);


    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Pending_Uploads));
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("upload")) {
            finish();
        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}