package com.product.sfa.actionhistory.loadout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

public class LoadOutHistoryActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners  {

    private ArrayList<LoadOutHistoryArrayList> customerList = new ArrayList<>();
    private LoadOutHistoryAdapter loadOutHistoryAdapter;
    private RecyclerView rvCustomer;



    ImageView ivBack,ivSearch,ivClear;
    TextView tvActivityTitle,tvNoData;
    RelativeLayout rlTitle,rlBack;
    View albView;
    EditText etSearch;
    String spinner;
    ProgressBar progressBar;
    private Spinner sectionSpinner;
    SpinnerAdapter spinnerAdapterSection;
    ArrayList<SpinnerDataModel>  sectionList;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_load_out_history);

            cast();
            initValuesToViews();
            initCustomerRecyclerView ();
            getcustomerdata();
            listeners();
            setSpinnerSection();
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

    private void getcustomerdata() {


    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = findViewById(R.id.iv_search_ah_load_out);
        etSearch = findViewById(R.id.et_search_ah_load_out);
        ivClear = findViewById(R.id.iv_clear_ah_load_out);
        tvNoData = findViewById(R.id.tv_nodata_ah_loadout_home);
        rlTitle = albView.findViewById(R.id.rl_title);
        sectionList = new ArrayList<SpinnerDataModel>();
        sectionSpinner = findViewById(R.id.sp_categories_ah_load_out);
        progressBar = new ProgressBar(this);
        new DismissKeyboard(this, findViewById(R.id.rl_ah_load_out));


    }

    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.AH_Load_Out);
    }
    private void setSpinnerSection() {
        String[] sections = {getResources().getString(R.string.All)
                ,getResources().getString(R.string.good_stock)
                ,getResources().getString(R.string.bad_stock)
        };
        for (int i = 0; i <3 ; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            sectionList.add(model);
        }
        spinnerAdapterSection = new SpinnerAdapter(LoadOutHistoryActivity.this, sectionList);
        sectionSpinner.setAdapter(spinnerAdapterSection);
    }

    private void initCustomerRecyclerView () {
        rvCustomer = findViewById(R.id.rv_customers_ah_load_out);
        setCustomerLayoutManager();
        loadOutHistoryAdapter = new LoadOutHistoryAdapter( this, customerList);
        rvCustomer.setAdapter(loadOutHistoryAdapter);
    }


    private void setCustomerLayoutManager () {
        rvCustomer.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData(){
        customerList.clear();
        loadOutHistoryAdapter.notifyDataSetChanged();
    }

    private void listeners(){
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
                        loadOutHistoryAdapter.updateList(filter(editable.toString().toLowerCase()));
                    } else {
                        loadOutHistoryAdapter.updateList(customerList);
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });

            sectionSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    spinner = sectionList.get(position).getName();
                    if(spinner.equals("All")){
                        loadOutHistoryAdapter.upDateSpinner(customerList);
                    }
                    else{
                        loadOutHistoryAdapter.upDateSpinner(spiner(position));
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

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


    public ArrayList<LoadOutHistoryArrayList> filter(String searchKey) {
        ArrayList<LoadOutHistoryArrayList> list = new ArrayList<>();
        for (int i = 0; i < customerList.size(); i++) {
            LoadOutHistoryArrayList model = customerList.get(i);
            if (model.getCustomerName().toLowerCase().contains(searchKey) || model.getDespRefId().toLowerCase().contains(searchKey) || model.getCategory().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private ArrayList<LoadOutHistoryArrayList> spiner(int position) {

        ArrayList<LoadOutHistoryArrayList> spinnerList = new ArrayList<>();
        if (position == 1) {
            for (int i = 0; i < customerList.size(); i++) {
                if (customerList.get(i).getCategory().equalsIgnoreCase("GS")) {
                    spinnerList.add(customerList.get(i));
                }
            }
            return spinnerList;
        }

        else if (position == 2) {

            for (int i = 0; i < customerList.size(); i++) {
                if (customerList.get(i).getCategory().equalsIgnoreCase("BS")) {
                    spinnerList.add(customerList.get(i));
                }
            }
            return spinnerList;
        }


        else {
            return customerList;
        }

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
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

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}