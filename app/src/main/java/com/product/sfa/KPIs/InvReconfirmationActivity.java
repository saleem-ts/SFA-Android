package com.product.sfa.KPIs;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import androidx.appcompat.app.AppCompatActivity;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.os.Bundle;
import android.widget.Toast;

import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;

import com.product.sfa.R;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetInvRecHeader;
import static com.product.sfa.utils.volley.Constants.GetInvRecHeaderRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetInvRecHeaderTag;

public class InvReconfirmationActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    private ArrayList<InvReconfirmDataModel> customer_list = new ArrayList<>();
    private InvReconfirmationAhHeaderAdapter invReconfirmAdapter;
    private RecyclerView rvCustomer;

    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle, tvNoData;
    EditText etSearch;
    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    View albView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        InvReconfirmationHeaderTableAdapter.init(this);
        PrinterTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inv_reconfirmation);
        cast();
        initValuesToViews();

        initCustomerRecyclerView();


//        getCustomerData();
        listeners();
    }
    @Override
    protected void onResume() {
        super.onResume();
        getCustomerData();

    }
    private void getCustomerData() {
//        customer_list.clear();
//        ArrayList<InvReconfirmDataModel> invoiceList = new ArrayList<>();
//        invoiceList.addAll(InvReconfirmationHeaderTableAdapter.getAllHeaderData());
//        for (int i = 0; i < invoiceList.size(); i++) {
//            InvReconfirmDataModel model = new InvReconfirmDataModel();
//            model.setTransferCode(invoiceList.get(i).getTransferCode());
//            model.setDate(invoiceList.get(i).getDate());
//            model.setTime(invoiceList.get(i).getTime());
//            model.setHeaderId(invoiceList.get(i).getHeaderId());
//            customer_list.add(model);
//        }
//        ahLoadTransferGdHeaderAdapter.notifyDataSetChanged();
//
//        if(customer_list.size()>0){
//            tvNoData.setVisibility(View.GONE);
//        }
//        else {
//            tvNoData.setVisibility(View.VISIBLE);
//        }

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetInvRecHeader)
                    .setTag(GetInvRecHeaderTag)
                    .setListener(this)
                    .setKeys(GetInvRecHeaderRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId()})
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
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search_loadin_home_history);
        etSearch = findViewById(R.id.tv_search_loadin_home_history);
        ivClear = findViewById(R.id.iv_clear_loadin_home_history);
        tvNoData = findViewById(R.id.tv_nodata_load_in_home_history);
        rl_title = albView.findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);
        new DismissKeyboard(this, findViewById(R.id.rl_loadin_home_history));
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.kpi_inv_reconfirmation));
    }

    private void initCustomerRecyclerView() {
        rvCustomer = findViewById(R.id.rv_customers_loadin_home_history);
        setCustomerLayoutManager();
        invReconfirmAdapter = new InvReconfirmationAhHeaderAdapter(this, customer_list);
        rvCustomer.setAdapter(invReconfirmAdapter);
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
        invReconfirmAdapter.notifyDataSetChanged();
    }

    private void listeners() {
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
                    invReconfirmAdapter.updateList(filter(editable.toString().toLowerCase()));
                } else {
                    invReconfirmAdapter.updateList(customer_list);
                    ivClear.setVisibility(View.INVISIBLE);

                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
    }

    public ArrayList<InvReconfirmDataModel> filter(String searchKey) {
        ArrayList<InvReconfirmDataModel> list = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            InvReconfirmDataModel model = customer_list.get(i);
            if (model.getTransferCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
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
            case GetInvRecHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    invReconfirmAdapter.notifyDataSetChanged();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    customer_list.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetInvRecHeaderJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        InvReconfirmDataModel model = new InvReconfirmDataModel();
                        model.setId(res[i][0]);
                        model.setTransId(res[i][1]);
                        model.setDate(res[i][2]);
                        model.setTime(res[i][3]);
                        customer_list.add(model);
                    }
                    invReconfirmAdapter.notifyDataSetChanged();
//                    tvCount.setText(String.valueOf(customer_list.size()));
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetInvRecHeaderTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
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