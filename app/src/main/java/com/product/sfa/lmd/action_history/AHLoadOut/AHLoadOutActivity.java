package com.product.sfa.lmd.action_history.AHLoadOut;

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
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.lmd.customer.customeroperation.Return.ReturnDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetLoadOutAHPHP;
import static com.product.sfa.utils.volley.Constants.GetLoadOutAHRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetLoadOutAHTag;

public class AHLoadOutActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    private ArrayList<ReturnDataModel> customer_list = new ArrayList<>();
    private RecyclerView rvCustomer;

    ImageView ivBack,ivSearch,ivClear;
    TextView tvActivityTitle,tvNoData;
    RelativeLayout rl_title;
    View albView;
    EditText etSearch;
    private Spinner spinnerOrder;
    ArrayList<SpinnerDataModel> spinnerOrderList;
    SpinnerAdapter SpinnerOrderAdapter;
    String orderStatus;
    private AHLoadOutADapter Loadout_Adapter;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ahload_out);
        cast();
        initValuesToViews();
        initCustomerRecyclerView ();
        getcustomerdata();
        listeners();
        setSpinnerOrderStatus();
    }
    private void listeners() {
        rl_title.setOnClickListener(view -> {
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
                    Loadout_Adapter.updateList(filter(editable.toString().toLowerCase()));
                    ivClear.setVisibility(View.VISIBLE);
                } else {
                    Loadout_Adapter.updateList(customer_list);
                    ivClear.setVisibility(View.INVISIBLE);
                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        spinnerOrder.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (spinnerOrderList.get(position)!=null){
                    orderStatus = spinnerOrderList.get(position).getName();
                    if (orderStatus.equals("All Orders")){
                        Loadout_Adapter.updateList(customer_list);
//                        tvCount.setText(String.valueOf(CollectionHeaderArrayList.size()));
                    }else {
                        Loadout_Adapter.updateList(Filter(position));
                    }
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }

        });
    }
    public ArrayList<ReturnDataModel> filter(String searchKey) {
        ArrayList<ReturnDataModel> filerList = new ArrayList<>();
//        ArrayList<ReturnDataModel> list = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            ReturnDataModel model = customer_list.get(i);
            if (model.getRrh_RequestNumber().toLowerCase().contains(searchKey)) {
                filerList.add(model);
            }
        }
        return filerList;
    }

    private void initCustomerRecyclerView() {
        rvCustomer = findViewById(R.id.rv_customers_load_out_home_history);
        setCustomerLayoutManager();
        Loadout_Adapter = new AHLoadOutADapter(this, customer_list);
        rvCustomer.setAdapter(Loadout_Adapter);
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

    public void onBackPressed() {
        finish();
    }
    private void getcustomerdata() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetLoadOutAHPHP)
                    .setTag(GetLoadOutAHTag)
                    .setListener(this)
                    .setKeys(GetLoadOutAHRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),""})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }


    }
    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search_load_out_home_history);
        etSearch = findViewById(R.id.tv_search_load_out_home_history);
        ivClear = findViewById(R.id.iv_clear_load_out_home_history);
        rl_title = albView.findViewById(R.id.rl_back);
        tvNoData = findViewById(R.id.tv_nodata);
        spinnerOrderList = new ArrayList<>();
        spinnerOrder = findViewById(R.id.sp_categories_load_out_home_history);
        new DismissKeyboard(this, findViewById(R.id.rl_load_out_home_history));
        progressBar = new ProgressBar(this);

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.AH_Load_Out);
    }
    private void setSpinnerOrderStatus() {
        String[] sections = {getResources().getString(R.string.All),getResources().getString(R.string.partially_Delivered), getResources().getString(R.string.not_Delivered), getResources().getString(R.string.Not_Processed), getResources().getString(R.string.Good_Return),getResources().getString(R.string.Bad_Return)};
        spinnerOrderList.clear();;
        for (int i = 0; i < 6; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerOrderList.add(model);
        }
        SpinnerOrderAdapter = new SpinnerAdapter(AHLoadOutActivity.this, spinnerOrderList);
        spinnerOrder.setAdapter(SpinnerOrderAdapter);
    }

    private ArrayList<ReturnDataModel> Filter(int position) {
        ArrayList<ReturnDataModel> spinnerList = new ArrayList<>();
        if (position == 1) {
            for (int i = 0; i < customer_list.size(); i++) {
                if (customer_list.get(i).getStatus().equalsIgnoreCase("PD")) {
                    spinnerList.add(customer_list.get(i));
                }
            }
//            tvCount.setText(String.valueOf(spinnerList.size()));
            if(spinnerList.size() > 0){
                tvNoData.setVisibility(View.GONE);
            }else {
                tvNoData.setVisibility(View.VISIBLE);

            }
            return spinnerList;
        }
        else if (position == 2) {
            for (int i = 0; i < customer_list.size(); i++) {
                if (customer_list.get(i).getStatus().equalsIgnoreCase("ND")) {
                    spinnerList.add(customer_list.get(i));
                }
            }
//            tvCount.setText(String.valueOf(spinnerList.size()));
            if(spinnerList.size() > 0){
                tvNoData.setVisibility(View.GONE);
            }else {
                tvNoData.setVisibility(View.VISIBLE);

            }
            return spinnerList;
        }  else if (position == 3) {
            for (int i = 0; i < customer_list.size(); i++) {
                if (customer_list.get(i).getStatus().equalsIgnoreCase("NP")) {
                    spinnerList.add(customer_list.get(i));
                }
            }
//            tvCount.setText(String.valueOf(spinnerList.size()));
            if(spinnerList.size() > 0){
                tvNoData.setVisibility(View.GONE);
            }else {
                tvNoData.setVisibility(View.VISIBLE);

            }
            return spinnerList;
        }else if (position == 4) {
            for (int i = 0; i < customer_list.size(); i++) {
                if (customer_list.get(i).getStatus().equalsIgnoreCase("GR")) {
                    spinnerList.add(customer_list.get(i));
                }
            }
//            tvCount.setText(String.valueOf(spinnerList.size()));
            if(spinnerList.size() > 0){
                tvNoData.setVisibility(View.GONE);
            }else {
                tvNoData.setVisibility(View.VISIBLE);

            }
            return spinnerList;
        }else if (position == 5) {
            for (int i = 0; i < customer_list.size(); i++) {
                if (customer_list.get(i).getStatus().equalsIgnoreCase("BR")) {
                    spinnerList.add(customer_list.get(i));
                }
            }
//            tvCount.setText(String.valueOf(spinnerList.size()));
            if(spinnerList.size() > 0){
                tvNoData.setVisibility(View.GONE);
            }else {
                tvNoData.setVisibility(View.VISIBLE);

            }
            return spinnerList;
        } else {
            return customer_list;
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
            case GetLoadOutAHTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);

                } else {
                    try {
                        tvNoData.setVisibility(View.GONE);
                        customer_list.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetLoadOutHeaderAHJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            ReturnDataModel model = new ReturnDataModel();

                            model.setDate(res[i][0]);
                            model.setRrh_RequestNumber(res[i][1]);
                            model.setTime(res[i][2]);
                            model.setStatus(res[i][3]);
                            model.setDspID(res[i][4]);
                            model.setRrh_ID(res[i][5]);

                            customer_list.add(model);
                        }

                        Loadout_Adapter.notifyDataSetChanged();
                        progressBar.dismiss();
                    }catch (Exception e){
                        showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");

                    }
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetLoadOutAHTag) {
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }
}