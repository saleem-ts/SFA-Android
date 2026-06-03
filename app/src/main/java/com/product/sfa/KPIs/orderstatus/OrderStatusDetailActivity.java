package com.product.sfa.KPIs.orderstatus;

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

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.OrderDetailListTag;

public class OrderStatusDetailActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    String ordId,ord_number,vat,subTotal,totalAmount,customerCode,customerName,date,time,grantTotal,expDate,discount,orderStatus;
    private ArrayList<CollectionReqDetailsDataModel> collection_details = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack, ivSearch, ivClear, ivDot, ivFilter,ivMenu;
    RelativeLayout rl_title,rlBack;
    EditText etSearch;
    TextView tvTransactionNo,tvCusCode,tvCusName,tvDate,tvTime,tvExpDate;
    TextView tvSubTotal, tvVat, tvTotalPrice,tvTotalAmount,tvDiscAmt, tvOrderStatus;
    TextView tvActivityTitle, tvNoData,tvVoid;
    View albView;
    public ProgressBar progressBar;
    private OrderStatusDetailAdapter salesOrdersAndQuotationAdapter;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_status_detail);
        getIntentValues();
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        callOrderStatusDetailPhp();
        listener();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("ordId")) {
            ordId = getIntent().getStringExtra("ordId");
            ord_number = getIntent().getStringExtra("ord_number");
            vat = getIntent().getStringExtra("vat");
            subTotal = getIntent().getStringExtra("subTotal");
            totalAmount = getIntent().getStringExtra("totalAmount");
            customerCode = getIntent().getStringExtra("customerCode");
            customerName = getIntent().getStringExtra("customerName");
            date = getIntent().getStringExtra("date");
            time = getIntent().getStringExtra("time");
            grantTotal = getIntent().getStringExtra("grantTotal");
            expDate = getIntent().getStringExtra("expDate");
            discount = getIntent().getStringExtra("discount");
            orderStatus = getIntent().getStringExtra("orderStatus");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        ordId = savedInstanceState.getString("ordId");
        ord_number = savedInstanceState.getString("ord_number");
        vat = savedInstanceState.getString("vat");
        subTotal = savedInstanceState.getString("subTotal");
        totalAmount = savedInstanceState.getString("totalAmount");
        grantTotal = savedInstanceState.getString("grantTotal");
        expDate = savedInstanceState.getString("expDate");
        customerCode = savedInstanceState.getString("customerCode");
        customerName = savedInstanceState.getString("customerName");
        discount = savedInstanceState.getString("discount");
        orderStatus = savedInstanceState.getString("orderStatus");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("ordId", ordId);
        outState.putString("ord_number", ord_number);
        outState.putString("vat", vat);
        outState.putString("subTotal", subTotal);
        outState.putString("totalAmount", totalAmount);
        outState.putString("grantTotal", grantTotal);
        outState.putString("expDate", expDate);
        outState.putString("customerCode", customerCode);
        outState.putString("customerName", customerName);
        outState.putString("discount", discount);
        outState.putString("orderStatus", orderStatus);
    }

    private void initValuesToViews() {

        tvActivityTitle.setText(getResources().getString(R.string.Order_Status));
        ivMenu.setVisibility(View.INVISIBLE);
        tvTransactionNo.setText(ord_number);
        tvCusCode.setText(customerCode+" - ");
        tvCusName.setText(customerName);
        tvDate.setText(date);
        tvTime.setText(time);
        tvExpDate.setText(expDate);
        tvTotalAmount.setText(totalAmount);
        tvDiscAmt.setText(discount);
        tvVat.setText(vat);
        tvSubTotal.setText(subTotal);
//        tvTotalPrice.setText(grantTotal);
        tvTotalPrice.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(grantTotal)));


        if(orderStatus.equals("P")){
            tvOrderStatus.setText("Sales Order");
            tvOrderStatus.setTextColor(getResources().getColor(R.color.red_two));
        }else if(orderStatus.equals("D")){
            tvOrderStatus.setText(R.string.Quotation);
            tvOrderStatus.setTextColor(getResources().getColor(R.color.yellow_five));
        }else if(orderStatus.equals("C")){
            tvOrderStatus.setText(getString(R.string.Confirmed));
            tvOrderStatus.setTextColor(getResources().getColor(R.color.green_2));
        }
        else if(orderStatus.equals("DR")){
            tvOrderStatus.setText(getString(R.string.full_Delivered));
            tvOrderStatus.setTextColor(getResources().getColor(R.color.green_2));
        }

    }

    private void listener() {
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
                    salesOrdersAndQuotationAdapter.updateList(filter(editable.toString().trim()));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    salesOrdersAndQuotationAdapter.updateList(collection_details);
                }

            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
    }

    public ArrayList<CollectionReqDetailsDataModel> filter(String searchKey) {
        ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
        for (int i = 0; i < collection_details.size(); i++) {
            CollectionReqDetailsDataModel model = collection_details.get(i);
            if (model.getItm_name().toLowerCase().contains(searchKey) || model.getPrdCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }


    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivMenu = albView.findViewById(R.id.iv_menu);
        ivSearch = findViewById(R.id.iv_search_collection_details_history);
        etSearch = findViewById(R.id.et_search_collection_details_history);
        ivClear = findViewById(R.id.iv_clear_collection_details_history);
        ivDot = findViewById(R.id.iv_greendot_collection_details_history);
        ivFilter = findViewById(R.id.iv_filter_collection_details_history);
        tvTotalPrice = findViewById(R.id.tv_grand_total_val_order_rqst_detail_history);
        tvSubTotal = findViewById(R.id.tv_sub_total_val_order_rqst_detail_history);
        tvVat = findViewById(R.id.tv_vat_val_order_rqst_detail_history);
        tvNoData = findViewById(R.id.tv_nodata_collection_detail_history);
        tvTotalAmount = findViewById(R.id.tv_total_val_order_rqst_detail_history);
        tvDiscAmt = findViewById(R.id.tv_discount_val_order_rqst_detail_history);
        tvVoid = findViewById(R.id.tv_void_flag_order_request_details);
        tvOrderStatus = findViewById(R.id.tv_order_status);
        rl_title = albView.findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        tvTransactionNo=findViewById(R.id.tv_transaction_no);
        tvCusCode=findViewById(R.id.tv_cus_code);
        tvCusName=findViewById(R.id.tv_cus_name);
        tvDate=findViewById(R.id.tv_date);
        tvTime=findViewById(R.id.tv_time);
        tvExpDate=findViewById(R.id.tv_exp_date);

        new DismissKeyboard(this, findViewById(R.id.rl_collection_details_history));



    }


    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_collection_details_history);
        setCustomerLayoutManager();
        salesOrdersAndQuotationAdapter = new OrderStatusDetailAdapter(this, collection_details);
        rvItems.setAdapter(salesOrdersAndQuotationAdapter);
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

    private void callOrderStatusDetailPhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.OrderDetailListPHP)
                    .setTag(OrderDetailListTag)
                    .setListener(this)
                    .setKeys(Constants.OrderDetailListRequestKeys)
                    .setValues(new String[]{ordId})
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
        if (String.valueOf(tag).equals(OrderDetailListTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                tvNoData.setVisibility(View.VISIBLE);
            } else {

                try {
                    tvNoData.setVisibility(View.GONE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.OrderDetailListJson,
                            Constants.JSON_ARRAY_RESULT);
                    collection_details.clear();
                    for (int i = 0; i < res.length; i++) {
                        CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                        model.setPrdCode(res[i][6]);
                        if (languageManager.getLang().equals("en")) {
                            model.setItm_name(res[i][5]);
                        }else{
                            model.setItm_name(res[i][23]);
                        }
                        model.setLineTotal(res[i][9]);
                        model.setCaseQty(res[i][2]);
                        model.setPieceQty(res[i][4]);
                        model.setCasePrice(res[i][7]);
                        model.setPiecePrice(res[i][8]);
                        model.setSelectedHigherUom(res[i][1]);
                        model.setSelectedLowerUom(res[i][3]);
                        model.setOdd_TransType(res[i][16]);

                        collection_details.add(model);
                    }
                    salesOrdersAndQuotationAdapter.notifyDataSetChanged();
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }catch (Exception e){
                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "");

                }

            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case OrderDetailListTag: {

                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }
    }
}