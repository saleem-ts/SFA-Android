package com.product.sfa.actionhistory.loadout.loadoutdetails;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadOutDetailsHistoryActivity extends AppCompatActivity {

    private ArrayList<LoadOutDetailsArrayList> itemList = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack,ivSearch,ivClear,ivDot,ivFilter;
    Button btnCustomerAlphabet;
    TextView tvCusName, tvCustomerId,tvCustomerDate,tvCustomerTime,tvCategory,tvNoData;
    TextView tvActivityTitle;
    RelativeLayout rlTitle,rlBack;
    View albView;
    EditText etSearch;
    ProgressBar progressBar;

    String[] itemName = {"Storke Toffifee 400g","Storke Toffifee 400g","Storke Toffifee 400g","Storke Toffifee 400g","Storke Toffifee 400g","Storke Toffifee 400g","Storke Toffifee 400g","Storke Toffifee 400g","Storke Toffifee 400g","Storke Toffifee 400g"};
    String[] itemUpc = {"10","10","10","10","10","10","10","10","10","10"};
    String[] totalPrice = {"45.00","45.00","45.00","45.00","45.00","45.00","45.00","45.00","45.00","45.00"};
    String[] caseLoQty = {"10","10","10","10","10","10","10","10","10","10"};
    String[] caseDelQty = {"9","9","9","9","9","9","9","9","9","9"};
    String[] pieceLoQty = {"2","2","2","2","2","2","2","2","2","2"};
    String[] pieceDelQty = {"2","2","2","2","2","2","2","2","2","2"};

    private LoadOutDetailsHistoryAdapter loadOutDetailsHistoryAdapter;
    private String LoadOutTypeFlag;
    String csName,dspId,orderId,dspDate,otyName,dspNo,time,csID,ordIsLoadOut,lohId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_load_out_details_history);

            cast();
            initValuesToViews();
            getIntentValues();
            initCustomerRecyclerView ();
            getcustomerdata();
            listeners();

            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("dsp_id")) {
            csName = getIntent().getStringExtra("cs_name");
            dspId = getIntent().getStringExtra("dsp_id");
            dspNo = getIntent().getStringExtra("dsp_no");
            orderId = getIntent().getStringExtra("order_id");
            dspDate = getIntent().getStringExtra("date");
            otyName = getIntent().getStringExtra("oty_name");
            time = getIntent().getStringExtra("time");
            csID = getIntent().getStringExtra("cs_id");
            LoadOutTypeFlag = getIntent().getStringExtra("LoadOut_Type_Flag");
            ordIsLoadOut = getIntent().getStringExtra("ordIsLoadOut");
            lohId = getIntent().getStringExtra("lohId");


        } else {
            throw new RuntimeException("No intentFlag has been send via intent");
        }
    }

    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        csName= savedInstanceState.getString("cs_name");
        dspId = savedInstanceState.getString("dsp_id");
        dspNo = savedInstanceState.getString("dsp_no");
        orderId = savedInstanceState.getString("order_id");
        dspDate = savedInstanceState.getString("date");
        otyName = savedInstanceState.getString("oty_name");
        time = savedInstanceState.getString("time");
        csID = savedInstanceState.getString("cs_id");
        LoadOutTypeFlag = savedInstanceState.getString("LoadOut_Type_Flag");
        ordIsLoadOut = savedInstanceState.getString("ordIsLoadOut");
        lohId = savedInstanceState.getString("lohId");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("cs_name", csName);
        outState.putString("dsp_id", dspId);
        outState.putString("dsp_no", dspNo);
        outState.putString("order_id", orderId);
        outState.putString("date", dspDate);
        outState.putString("oty_name", otyName);
        outState.putString("time", time);
        outState.putString("cs_id", csID);
        outState.putString("LoadOut_Type_Flag", LoadOutTypeFlag);
        outState.putString("lohId", lohId);

    }

    private void getcustomerdata() {
        /*
        for(int i=0;i< itemName.length;i++)
        {
            AhLoadOutDetailsArrayList model = new AhLoadOutDetailsArrayList();
            model.setItemName(itemName[i]);
            model.setItemUpc(itemUpc[i]);
            model.setTotalPrice(totalPrice[i]);
            model.setCaseLoQty(caseLoQty[i]);
            model.setPieceLoQty(pieceLoQty[i]);
            model.setCaseDelQty(caseDelQty[i]);
            model.setPieceDelQty(pieceDelQty[i]);
            itemList.add(model);

        }
        ahLoadOutDetailsAdapter.notifyDataSetChanged();
        */
//
//        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//        if (status.isConnected() != null) {
//            progressBar.show();
//            new CustomVolleyRequest.Builder()
//                    .with(this)
//                    .setUrl(URL + AhLoadOutDetailsHistoryPHP)
//                    .setListener(this)
//                    .setKeys(AhLoadOutDetailsHistoryRequestKeys)
//                    .setValues(new String[]{lohId, getString(R.string.datakey)})
//                    .setTag(AhLoadOutDetailsHistoryTag)
//                    .start();
//        } else {
//            showAlertDialog("Alert", "Check your network", "OK", "", "");
//        }
        try{
            tvCusName.setText(csName);
            tvCustomerId.setText(dspNo);
            tvCustomerDate.setText(dspDate);
            tvCustomerTime.setText(time);
            tvCategory.setText(LoadOutTypeFlag);
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = findViewById(R.id.iv_search_load_out_details_history);
        etSearch = findViewById(R.id.et_search_load_out_details_history);
        ivClear = findViewById(R.id.iv_clear_load_out_details_history);
        tvCustomerId = findViewById(R.id.tv_customer_id_load_out_details_history);
        tvCusName = findViewById(R.id.tv_customer_name_load_out_details_history);
        tvNoData = findViewById(R.id.tv_nodata_load_out_details_history);
        tvCustomerDate = findViewById(R.id.tv_customer_date_load_out_details_history);
        tvCustomerTime = findViewById(R.id.tv_customer_time_load_out_details_history);
        tvCategory = findViewById(R.id.tv_category_load_out_details_history);
        rlTitle = albView.findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);

        new DismissKeyboard(this, findViewById(R.id.rl_load_out_details_history));

    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.AH_Load_Out));
    }


    private void initCustomerRecyclerView () {
        rvItems = findViewById(R.id.rv_items_load_out_details_history);
        setCustomerLayoutManager();
        loadOutDetailsHistoryAdapter = new LoadOutDetailsHistoryAdapter( this, itemList);
        rvItems.setAdapter(loadOutDetailsHistoryAdapter);
    }


    private void setCustomerLayoutManager () {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData(){
        itemList.clear();
        loadOutDetailsHistoryAdapter.notifyDataSetChanged();
    }

    private void listeners(){
//        ivFilter.setOnClickListener(v -> {
//            FilterFragment menuDialog = new FilterFragment();
//            menuDialog.show(getSupportFragmentManager(), "MenuAlert");
//        });
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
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
                        loadOutDetailsHistoryAdapter.updateList(filter(editable.toString().trim()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        loadOutDetailsHistoryAdapter.updateList(itemList);
                    }

                }
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    public ArrayList<LoadOutDetailsArrayList> filter(String searchKey) {
        ArrayList<LoadOutDetailsArrayList> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            LoadOutDetailsArrayList model = itemList.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey)) {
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
                .setNegativeButtonText(negativeBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(false)
                .show();
    }
}