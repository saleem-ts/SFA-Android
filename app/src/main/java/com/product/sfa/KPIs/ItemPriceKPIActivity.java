package com.product.sfa.KPIs;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customerprofile.specialpricing.SpecialPricingArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

public class ItemPriceKPIActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners{
    View inventView;
    RelativeLayout rl1,rlBack;
    ImageView ivBack,ivSearch, ivClear, ivFilter,ivFilterStatus;
    EditText etSearch;
    TextView tvTitle,tvNodata,tvcount;
    private ArrayList<SpecialPricingArrayList> item_list = new ArrayList<>();
    RecyclerView rvItems;
    String customer_id,transaction_id;
    LanguageManager languageManager;
    public ProgressBar progressBar;
    private String transactionId,date,time,status,lih_ID,emp_ID;
    Handler handler = new Handler();
    CustomerDataModel cusData;

    Spinner spUom;
    private ArrayList<SpinnerDataModel> spinnerUomList;
    SpinnerAdapter spinnerUomAdapter;

    private ItemPriceAdapter ActAdapter;
    private ArrayList<CustomerItemDataModel> item_list_new = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RouteItemsSelUOMTableAdapter.init(this);
        setContentView(R.layout.activity_item_price_kpiactivity);

        cast();
        initValuesToViews();
        initItemsRecylerView();

        getItemData();
        listner();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }

    }
    @Override
    public void onBackPressed() {
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        getItemData();
    }


    private void cast(){
        inventView =findViewById(R.id.abl_spcl_pricing);
        rl1=inventView.findViewById(R.id.rl_title);
        tvTitle=inventView.findViewById(R.id.tv_activity_title);
        rlBack=inventView.findViewById(R.id.rl_back);
        tvNodata = findViewById(R.id.tv_nodata_spcl_pricing);
        ivSearch = findViewById(R.id.iv_search_spcl_pricing);
        etSearch = findViewById(R.id.et_search_spcl_pricing);
        ivClear = findViewById(R.id.iv_clear_spcl_pricing);
        ivFilter = findViewById(R.id.iv_filter_spcl_pricing);
        tvcount = findViewById(R.id.tv_new_item_list_count);
        ivFilterStatus = findViewById(R.id.iv_greendot_spcl_pricing);
        spUom = findViewById(R.id.sp_uom);
        spinnerUomList = new ArrayList<>();


        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);

    }
    private void initValuesToViews(){
        tvTitle.setText(getResources().getString(R.string.Item_Price));

    }
    private void listner() {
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

            /* @Override
             public void afterTextChanged(Editable editable) {
                 ActAdapter.updateList(filter(editable.toString().toLowerCase()));
                 if (etSearch.getText().length() > 0) {
                     ivClear.setVisibility(View.VISIBLE);
                 } else {
                     ivClear.setVisibility(View.INVISIBLE);
                 }
             }*/
            @Override
            public void afterTextChanged(Editable editable) {
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                    ActAdapter.updateList(filter(editable.toString().toLowerCase()));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    ActAdapter.updateList(item_list);
                }

            }


        });


        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
    }

    private void getItemData() {

        item_list_new.clear();
        item_list.clear();
        item_list_new = RouteItemsSelUOMTableAdapter.getAllItemDataWithPrice();
        //item_list_new = RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPEForCustomerWithoutItem(customer_id,paytype);

        for (int i = 0; i < item_list_new.size(); i++) {
            SpecialPricingArrayList model = new SpecialPricingArrayList();
            if(languageManager.getLang().equals("en")){
                model.setProduct_Name(item_list_new.get(i).getItm_name());}
            else {
                model.setProduct_Name(RouteItemsTableAdapter.getSingleArabicItemName(item_list_new.get(i).getPrd_id()));}
            //model.setProduct_Name(item_list_new.get(i).getItm_name());
            model.setProduct_Code(item_list_new.get(i).getPrd_code());
            model.setCs_Std(item_list_new.get(i).getCasePrice());
            model.setUomId(item_list_new.get(i).getUom_id());
            model.setUomName(item_list_new.get(i).getUomName());
            model.setCs_Spcl(item_list_new.get(i).getSplcasePrice());
            item_list.add(model); //saving data into arraylist
        }

        if (item_list.size() <= 0) {
            tvNodata.setVisibility(View.VISIBLE);
        }else{
            tvNodata.setVisibility(View.GONE);
        }


//            if (item_list.size() == 0) { tvNodata.setVisibility(View.VISIBLE);}

        ActAdapter.notifyDataSetChanged();

        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }

        tvcount.setText(String.valueOf(item_list.size()));

    }

    private void initItemsRecylerView() {
        rvItems= findViewById(R.id.rv_items_spcl_pricing);
        setCustomerLayoutManager();
        ActAdapter= new ItemPriceAdapter( this, item_list);
        rvItems.setAdapter( ActAdapter);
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



    public ArrayList<SpecialPricingArrayList> filter(String searchKey) {
        ArrayList<SpecialPricingArrayList> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            SpecialPricingArrayList model = item_list.get(i);
            if (
                    (model.getProduct_Code() != null && model.getProduct_Code().toLowerCase().contains(searchKey)) ||
                            (model.getProduct_name_arabic() != null && model.getProduct_name_arabic().toLowerCase().contains(searchKey)) ||
                            (model.getProduct_Name() != null && model.getProduct_Name().toLowerCase().contains(searchKey))
            ) {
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

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}