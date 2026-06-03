package com.product.sfa.KPIs.standardprice;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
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
import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customerprofile.specialpricing.SpecialPricingArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

public class StandardPricingActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {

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

    //    String[] Item_Name = {"Divella Farfalle Farfalle Pasta 500g Offer Pack","Small Granite Cheese 500g"};
//    String[] Item_Code={"PR72635","PR72635"};
//    String[] CsStd={"10.00","11.00"};
//    String[] PcStd={"10.00","11.00"};
//    String[] CsSpcl={"10.00","11.00"};
//    String[] PcSpcl={"10.00","11.00"};
    private StandardPricingAdapter ActAdapter;
    private ArrayList<CustomerItemDataModel> item_list_new = new ArrayList<>();




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        CustomerItemsTableAdapter.init(this);
        FilterTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_standard_pricing);
       // getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        //setSpinnerCash();
        getItemData("HC");
        listner();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        FilterTableAdapter.clearAllFiltersForPage("SpecialPrizing");
    }

    @Override
    public void onBackPressed() {

        FilterTableAdapter.clearAllFiltersForPage("SpecialPrizing");
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        filteredData();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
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
        tvTitle.setText("Standard Pricing");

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


        ivFilter.setOnClickListener(v -> {
            //dl_filter.openDrawer(GravityCompat.END);
            Intent intent = new Intent(this, FilterActivity.class);
            intent.putExtra("fromPage","SpecialPrizing");
            intent.putExtra("customer_id",customer_id);
            intent.putExtra("transaction_id",transaction_id);
            startActivity(intent);

        });


        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
    }

    public ArrayList<SpecialPricingArrayList> filter(String searchKey) {
        ArrayList<SpecialPricingArrayList> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            SpecialPricingArrayList model = item_list.get(i);
            if (model.getProduct_Code().toLowerCase().contains(searchKey) || model.getProduct_name_arabic().toLowerCase().contains(searchKey) || (model.getProduct_name_arabic().toLowerCase().contains(searchKey))) {
                list.add(model);
            }
        }
        return list;
    }

//    private void setSpinnerCash() {
//        String HC = "",POS = "",OP = "",Credit = "";
//       cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
//        if(cusData.getRcs_CusType().equals("CR")){
//            Credit = getResources().getString(R.string.Credit);
//            if(cusData.getCashPayEnable().equals("Y")) {
//                if(cusData.getPaymentModes().contains("HC")){
//                    HC =  getResources().getString(R.string.Hard_Cash);
//                }
//                if(cusData.getPaymentModes().contains("OP")){
//                    OP =  getResources().getString(R.string.online_payment);
//                }
//                if(cusData.getPaymentModes().contains("POS")){
//                    POS =  getResources().getString(R.string.POS);
//                }
//            }
//
//        }
//        else if(cusData.getRcs_CusType().equals("CS")){
//            if(cusData.getPaymentModes().contains("HC")){
//                HC =  getResources().getString(R.string.Hard_Cash);
//            }
//            if(cusData.getPaymentModes().contains("OP")){
//                OP =  getResources().getString(R.string.online_payment);
//            }
//            if(cusData.getPaymentModes().contains("POS")){
//                POS =  getResources().getString(R.string.POS);
//            }
//        }
//        else if(cusData.getRcs_CusType().equals("TC")){
//            if(cusData.getPaymentModes().contains("HC")){
//                HC =  getResources().getString(R.string.Hard_Cash);
//            }
//            if(cusData.getPaymentModes().contains("OP")){
//                OP =  getResources().getString(R.string.online_payment);
//            }
//            if(cusData.getPaymentModes().contains("POS")){
//                POS =  getResources().getString(R.string.POS);
//            }
//            Credit = getResources().getString(R.string.Credit);
//        }
//
//        String[] sections = {HC,POS,OP,Credit};
//        for (int i = 0; i < sections.length; i++) {
//            if(sections[i].equals("")){
//                continue;
//            }
//            SpinnerDataModel model = new SpinnerDataModel();
//            model.setName(sections[i]);
//            model.setId(String.valueOf(i));
//            spinnerUomList.add(model);
//        }
//        spinnerUomAdapter = new SpinnerAdapter(StandardPricingActivity.this, spinnerUomList);
//        spUom.setAdapter(spinnerUomAdapter);
//    }


    private void getItemData(String paytype) {
//        for(int i=0;i< Item_Code.length;i++)
//        {
//            SpecialPricingArrayList model = new SpecialPricingArrayList();
//            model.setProduct_Name(Item_Name[i]);
//            model.setProduct_Code(Item_Code[i]);
//            model.setCs_Std(CsStd[i]);
//            model.setPc_Std(PcStd[i]);
//            model.setCs_Spcl(CsSpcl[i]);
//            model.setPc_Spcl(PcSpcl[i]);
//
//            item_list.add(model); //saving data into arraylist
//
//
//
//        }
//        ActAdapter.notifyDataSetChanged(); //notify to the adapater

        item_list_new.clear();
        item_list.clear();
        item_list_new = RouteItemsSelUOMTableAdapter.getAllStandardPriceItemList();
        //item_list_new = RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPEForCustomerWithoutItem(customer_id,paytype);

        for (int i = 0; i < item_list_new.size(); i++) {
            SpecialPricingArrayList model = new SpecialPricingArrayList();
            if(languageManager.getLang().equals("en")){
                model.setProduct_name_arabic(item_list_new.get(i).getItm_name());}
            else {
                model.setProduct_name_arabic(item_list_new.get(i).getItm_name_arabic());}
            //model.setProduct_Name(item_list_new.get(i).getItm_name());

            model.setProduct_Code(item_list_new.get(i).getPrd_code());
            model.setCs_Std(item_list_new.get(i).getCasePrice());
            model.setUomId(item_list_new.get(i).getUom_id());
            model.setUomName(item_list_new.get(i).getUomName());
            model.setCatId(item_list_new.get(i).getCat_ID());
            model.setSubCatId(item_list_new.get(i).getSubCatID());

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
        ActAdapter= new StandardPricingAdapter( this, item_list);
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

    private void filteredData() {

        if (FilterTableAdapter.getAllFiltersForPage("SpecialPrizing", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("SpecialPrizing", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<SpecialPricingArrayList> list = new ArrayList<>();
//                list.clear();
            for (int i = 0; i < item_list.size(); i++) {
                SpecialPricingArrayList model = item_list.get(i);
                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            ActAdapter.updateList(list);
            if (list.size() == 0) {
                tvNodata.setVisibility(View.VISIBLE);
            } else {
                tvNodata.setVisibility(View.GONE);
            }
            ivFilterStatus.setVisibility(View.VISIBLE);

        }
        else {
            ActAdapter.updateList(item_list);
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            if(item_list.size() == 0){
                tvNodata.setVisibility(View.VISIBLE);
            }else{
                tvNodata.setVisibility(View.GONE);
            }
            ivFilterStatus.setVisibility(View.INVISIBLE);

        }


    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("SpecialPrizing", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("SpecialPrizing", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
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

//    @Override
//    public void filtered(int count) {
//        tvcount.setText(String.valueOf(count));
//    }
 }
