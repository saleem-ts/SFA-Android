package com.product.sfa.inventory.V2VTRANSFER.TransferIn;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.TransferInRejectTag;
import static com.product.sfa.utils.volley.Constants.vanToVanTransferCompletedDetailNwTag;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.inventory.V2VTRANSFER.TransferIn.Serial.TransferInSerialActivity;
import com.product.sfa.inventory.V2VTRANSFER.TransferIn.TRINBatch.TransferInBatchActivity;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TRINBatch.BatchListner;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TRINBatch.TRINBatchArrayList;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TempTrIntBatchTableAdapter;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TransferInCompleteActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners, BatchListner {

    TextView tvAppBarTitle, tvRoute,tv_head,tvNoData,tvDate,tvCode;
    EditText etSearch;
    ImageView ivClear,ivFilter,ivDot;
    View inventView,headerWidget,footerWidget,footerWidget1;
    RecyclerView rvItems;
    RelativeLayout rl_Back,rl_footer1,rl_footer2,rlFilter,rlFilterDetail;
    LinearLayout ll_cancel,liFilter;
    TransferInCompleteAdapter transferInCompleteAdapter;
    Button btnComplete;
    TextView tvItemCount;
    private ArrayList<VanTransferDataModel> TrInDetailCmpltList = new ArrayList<>();
    private ArrayList<TRINBatchArrayList> batchArray = new ArrayList<>();
    private LogFile logFile;
    String TransferCode,route,Status,createdDate="",date,routeName;
    ProgressBar progressBar;
    RelativeLayout rlButton;
    int pkey;

    Handler handler = new Handler();

    LanguageManager languageManager;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    String filter = "N";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        StockTableAdapter.init(this);
        StockBatchTableAdapter.init(this);
        TransferInDetailTableAdapter.init(this);
        FilterTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        TransferInHeaderTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        TempTrIntBatchTableAdapter.init(this);
        setContentView(R.layout.activity_transfer_in_complete_new);
        getIntentValues();
        cast();
        initValuesToViews();
        listners();
        initItemsRecyclerView();
        getItemDetailData();

            btnComplete.setText(getResources().getText(R.string.Complete_Transfer));
        //callTransferInDetailPhp();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }
    @Override
    public void onResume() {
        try{
        super.onResume();
        progressBar.setCancelable(false);
     //   progressBar.show();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
               // progressBar.show();
              //  filteredData();
            }
        }, 1);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
        //   this.registerReceiver(broadcast_reciever, new IntentFilter("transferOut"));
    }
    public void onBackPressed()
    {
        FilterTableAdapter.clearAllFiltersForPage("TrInCmplt");
        {
            finish();
        }
    }
    private void getIntentValues() {
        TransferCode = getIntent().getStringExtra("TransferCode");
        route = getIntent().getStringExtra("route");
        Status = getIntent().getStringExtra("Status");
        date = getIntent().getStringExtra("date");
        routeName = getIntent().getStringExtra("routeName");
    }

    private void cast() {

        inventView =findViewById(R.id.abl_customer_selection);

        rvItems=findViewById(R.id.rv_items_transfer_in_detail_activity);


        rlButton = findViewById(R.id.rl_button_transfer_out_activity);
        etSearch = findViewById(R.id.et_search_transfer_out_activity);
        ivClear = findViewById(R.id.iv_clear_transfer_out_activity);
        ivFilter = findViewById(R.id.iv_filter_Transfer_out_Activity);
        ivDot = findViewById(R.id.iv_greendot_transfer_out_activity);
        languageManager = new LanguageManager(this);
        new DismissKeyboard(this, findViewById(R.id.rl_transfer_in_detail_activity));
        tvNoData = findViewById(R.id.tv_nodata_loadin_details);
        tv_head = findViewById(R.id.tv_currstock);
        progressBar = new ProgressBar(this);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);

        rl_Back = inventView.findViewById(R.id.rl_back);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        headerWidget = findViewById(R.id.loadin_header);
        tvRoute = headerWidget.findViewById(R.id.tv_Route);
        tvDate = headerWidget.findViewById(R.id.tv_date);
        tvCode = headerWidget.findViewById(R.id.tv_code);
        etSearch = findViewById(R.id.et_search_loadin_details);
        ivClear = findViewById(R.id.iv_clear_loadin_details);
        ivDot = findViewById(R.id.iv_greendot_load_in_details);
        ivFilter = findViewById(R.id.iv_filter_load_in_details);





        footerWidget = findViewById(R.id.footerLayout);
        footerWidget1 = findViewById(R.id.footerLayout1);
        btnComplete = footerWidget.findViewById(R.id.btn_complete_transfer_out_activity);
        btnComplete.setText(getResources().getText(R.string.Complete_Transfer));
        rl_footer1 = footerWidget.findViewById(R.id.rltrout);
        tvItemCount = findViewById(R.id.tv_item_count);
        ll_cancel = findViewById(R.id.ll_cancel);
        rlFilter = findViewById(R.id.rl_filter);
        rlFilterDetail = findViewById(R.id.rl_filtering_section);
        liFilter = findViewById(R.id.ll_dropdown);
        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.rl_transfer_in_detail_activity));
        if (logFile == null)
            logFile = new LogFile(this);
    }

    private void initValuesToViews() {

        tvAppBarTitle.setText(getResources().getString(R.string.Trasfer_In));
        tvRoute.setText(route);
        //tvRoute.setText(getResources().getString(R.string.FromRoute)+" : "+route+ " ( " +routeName+" ) ");
        tvDate.setText(date);
        tvCode.setText(TransferCode);

        if(Status.equals("RM") || Status.equals("SJ") || Status.equals("RC") ){
            rl_footer1.setVisibility(View.GONE);


        }
        if (Status.equals("SR")){
            rl_footer1.setVisibility(View.VISIBLE);

        }


    }
    private void getItemDetailData() {
//        try
        {
        if (Status.equals("RC"))
            callTransferInRCDetailPhp();
        else {
            callTransferInDetailPhp();
        }
        }
//        catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//
//        }
    }
    private void callTransferInRCDetailPhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.vanToVanTransferCompletedDetailNwPHP)
                    .setTag(vanToVanTransferCompletedDetailNwTag)
                    .setListener(this)
                    .setKeys(Constants.vanToVanTransferCompletedDetailNwKeys)
                    .setValues(new String[]{TransferCode, getString(R.string.datakey)})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
//        }
        }else {
            showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"","",null);
        }

    }

    private void listners() {
//        try
        {
        rl_Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FilterTableAdapter.clearAllFiltersForPage("TrInCmplt");
                finish();
            }
        });
        btnComplete.setOnClickListener(view -> {
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_complete), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Complete", null);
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
                transferInCompleteAdapter.updateList(filter(editable.toString().toLowerCase()));
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });

            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
            ivFilter.setOnClickListener(v -> {
                if(filter.equals("N")) {
                    filter = "Y";
                    liFilter.setVisibility(View.VISIBLE);
                    rlFilterDetail.setVisibility(View.VISIBLE);
                    ll_cancel.setVisibility(View.GONE);
                }else {
                    filter = "N";
                    liFilter.setVisibility(View.GONE);
                    ll_cancel.setVisibility(View.GONE);
                    rlFilterDetail.setVisibility(View.GONE);

                }

            });
            rlFilter.setOnClickListener(view -> {
                if (rlFilterDetail.getVisibility() == View.VISIBLE) {
                    rlFilterDetail.setVisibility(View.GONE);
                } else {
                    rlFilterDetail.setVisibility(View.VISIBLE);
                }
            });
            ll_cancel.setOnClickListener(view -> {
                spinnerFilter("0", "0");
                categoryList.clear();
                setCategorySpinner();
                filter = "N";
                rlFilterDetail.setVisibility(View.GONE);
            });

        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                setsubCatSpinner();

                spinnerFilter(categoryList.get(position).getId(), "");
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        }
//        catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//
//        }

    }

    private void setCategorySpinner() {
        try{
        categoryList = new ArrayList<>();
        ArrayList<CategoryDataModel> cateList = CategoryTableAdapter.getAllCategoryItems();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.all_category));
        categoryList.add(dataModel);
        for (int i = 0; i < cateList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(cateList.get(i).getId());
            if (languageManager.getLang().equals("en")) {
                data.setName(cateList.get(i).getName());
            } else if (languageManager.getLang().equals("ar")) {
                data.setName(cateList.get(i).getCatArabicName());
            }
            categoryList.add(data);
        }

        categoryAdapter = new SpinnerAdapter(TransferInCompleteActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

    }

    private void setsubCatSpinner() {
        subCatList = new ArrayList<>();
        ArrayList<SubCategoryDataModel> subCateList = SubCategoryTableAdapter.getAllSubCatWithCatID(categoryList.get(categorySpinner.getSelectedItemPosition()).getId());
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.all_Subcategory));
        subCatList.add(dataModel);
        for (int i = 0; i < subCateList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(subCateList.get(i).getId());
            if (languageManager.getLang().equals("en")) {
                data.setName(subCateList.get(i).getName());
            } else if (languageManager.getLang().equals("ar")) {
                data.setName(subCateList.get(i).getSubArabicName());
            }
            subCatList.add(data);
        }

        subCatAdapter = new SpinnerAdapter(TransferInCompleteActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<VanTransferDataModel> list = new ArrayList<>();
        for (int i = 0; i < TrInDetailCmpltList.size(); i++) {
            VanTransferDataModel model = TrInDetailCmpltList.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            }else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
                if (catId.equals(model.getCatId())) {
                    list.add(model);
                }
            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatId())) {
                    list.add(model);
                }
            }
        }

        if(Integer.parseInt(catId) > 0) {
            ivDot.setVisibility(View.VISIBLE);
            ll_cancel.setVisibility(View.VISIBLE);
        }
        else {
            ivDot.setVisibility(View.GONE);
            ll_cancel.setVisibility(View.GONE);
        }
        transferInCompleteAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
    }


    private void filteredData() {

        if (FilterTableAdapter.getAllFiltersForPage("TrInCmplt", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("TrInCmplt", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<VanTransferDataModel> list = new ArrayList<>();
            for (int i = 0; i < TrInDetailCmpltList.size(); i++) {
                VanTransferDataModel model = TrInDetailCmpltList.get(i);
                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            transferInCompleteAdapter.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
              ivDot.setVisibility(View.VISIBLE);
        }
        else {
            transferInCompleteAdapter.updateList(TrInDetailCmpltList);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(TrInDetailCmpltList.size() == 0){
              //  tvNoData.setVisibility(View.VISIBLE);
            }else{
                tvNoData.setVisibility(View.GONE);
            }
            //  ivDot.setVisibility(View.INVISIBLE);

        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("TrInCmplt", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("TrInCmplt", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }


    public ArrayList<VanTransferDataModel> filter(String searchKey) {
        ArrayList<VanTransferDataModel> list = new ArrayList<>();
        for (int i = 0; i < TrInDetailCmpltList.size(); i++) {
            VanTransferDataModel model = TrInDetailCmpltList.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) || model.getItemID().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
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

    private void initItemsRecyclerView() {
try{
        rvItems= findViewById(R.id.rv_items_transfer_in_detail_activity);
        SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rvItems.getItemAnimator();
        itemAnimator.setSupportsChangeAnimations(false);
        setCustomerLayoutManager();
        transferInCompleteAdapter= new TransferInCompleteAdapter( this, TrInDetailCmpltList,Status);
        // transferInCompleteAdapter= new TransferInDetailAdapter( this, TrInDetailLIst);
        rvItems.setAdapter( transferInCompleteAdapter);
} catch (Exception ex) {
    ex.printStackTrace();
    StackTraceElement element = ex.getStackTrace()[0];
    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
    String fullMessage = String.valueOf(ex) + "\n" + location;
    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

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

    private void callTransferInDetailPhp() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + Constants.vanToVanTransferCompletedDetailNwPHP)
                .setTag(vanToVanTransferCompletedDetailNwTag)
                .setListener(this)
                .setKeys(Constants.vanToVanTransferCompletedDetailNwKeys)
                .setValues(new String[]{ TransferCode , getString(R.string.datakey)})
                .setSupplementary(null)
                .setLogfile(true)
                .start();
//        }
        }else {
            showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"","",null);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

    }

    public void completeTransferInPhpCall() {

        if (logFile != null) {
            logFile.generateHeadLineLog(TransferInRejectTag);
        }

        createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.TransferInRejectPHP)
                .setTag(TransferInRejectTag)
                .setKeys(Constants.TransferInRejectRequestKeys)
                .setValues(new String[]{TransferCode,"RM", StartEndDayProcessSharedPref.getUdpId(),createdDate,getString(R.string.datakey)})
                .setListener(this)
                .setLogfile(true)
                .setFullResponsePrint(true)
                .start();

      //  TransferInHeaderTableAdapter.updateUploadStatusTransferIn(TransferCode,"RM");
    //    finish();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

        try{
        if (String.valueOf(tag).equals("Complete")) {
            FilterTableAdapter.clearAllFiltersForPage("TrInCmplt");
            completeTransferInPhpCall();
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try{
        switch (String.valueOf(tag)) {
            case vanToVanTransferCompletedDetailNwTag: {
                try {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog(vanToVanTransferCompletedDetailNwTag);
                            logFile.generateKeyValueLog("Response", response);
                        }
                        break;
                    }

                    tvNoData.setVisibility(View.GONE);
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }

                    String[][] res = CustomVolleyRequest.returnResponse(
                            response,
                            Constants.vanToVanTransferCompletedDetailNwJson,
                            Constants.JSON_ARRAY_RESULT
                    );

                    if (res.length > 0) {
                        List<VanTransferDataModel> transferDataList = new ArrayList<>();
                        List<TRINBatchArrayList> batchDataList = new ArrayList<>();

                        for (String[] item : res) {
                            VanTransferDataModel model = new VanTransferDataModel();
                            model.setItemCode(item[0]);
                            model.setItemID(RouteItemsTableAdapter.getSingleItemCode(item[0]));
                            model.setItemName(languageManager.getLang().equals("en")
                                    ? RouteItemsTableAdapter.getSingleItemName(item[0])
                                    : RouteItemsTableAdapter.getSingleArabicItemName(item[0])
                            );
                            model.setCatId(RouteItemsTableAdapter.getCatIdByPrdId(item[0]));
                            model.setSubCatId(RouteItemsTableAdapter.getSubCatIdByPrdId(item[0]));
                            model.setHUOM(item[1]);
                            model.setHUOMName(ItemsUOMTableAdapter.getSingleUomName(item[1]));

                            model.setLUOM(item[3]);
                            model.setWeighingItem(item[14]);
                            model.setLUOMName(ItemsUOMTableAdapter.getSingleUomName(item[3]));

                            model.setConfirmHUOM(item[6].isEmpty() ? "-" : ItemsUOMTableAdapter.getSingleUomName(item[5]));
                            model.setConfirmHUomId(item[5].isEmpty() ? "0" : item[5]);
                            model.setConfirmLUOM(item[8].isEmpty() ? "-" : ItemsUOMTableAdapter.getSingleUomName(item[7]));
                            model.setConfirmLUomId(item[7].isEmpty() ? "0" : item[7]);

                            model.setAdjHUOM(item[9].isEmpty() ? "-" : ItemsUOMTableAdapter.getSingleUomName(item[12]));

                            model.setAdjLUOM(item[10].isEmpty() ? "-" : ItemsUOMTableAdapter.getSingleUomName(item[13]));
                            if (item[14].equals("Y")){
                                model.setHQty(item[2].isEmpty() ? String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble("0"))) : String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble(item[2]))));
                                model.setLQty(item[4].isEmpty() ? String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble("0"))) : String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble(item[4]))));
                                model.setCsQty(item[6].isEmpty() ? String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble("0"))) : String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble(item[6]))));
                                model.setPcQty(item[8].isEmpty() ? String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble("0"))) : String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble(item[8]))));
                                model.setAdjQty(item[9].isEmpty() ? String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble("0"))) : String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble(item[9]))));
                                model.setLAdjQty(item[10].isEmpty() ? String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble("0"))) : String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble(item[10]))));
                            }

                            else{
                            model.setHQty(item[2].isEmpty() ? "0" : item[2]);
                            model.setLQty(item[4].isEmpty() ? "0" : item[4]);
                            model.setCsQty(item[6].isEmpty() ? "0" : item[6]);
                            model.setPcQty(item[8].isEmpty() ? "0" : item[8]);
                            model.setAdjQty(item[9].isEmpty() ? "0" : item[9]);
                            model.setLAdjQty(item[10].isEmpty() ? "0" : item[10]);}
                            model.setIndex(transferDataList.size());
                            transferDataList.add(model);

                            if (!item[11].isEmpty()) {
                                String batchJson = "{\"VanToVanBatch\":" + item[11] + "}";
                                String[][] batchRes = CustomVolleyRequest.returnResponse(
                                        batchJson,
                                        Constants.vanToVanTransferCompletedDetailBatchNwJson,
                                        Constants.JSON_ARRAY_BATCH_DETAIL_VAN
                                );

                                for (String[] batchItem : batchRes) {
                                    TRINBatchArrayList batch = new TRINBatchArrayList();
                                    batch.setDln_id(TransferCode);
                                    batch.setItemId(batchItem[6]);
                                    batch.setBatchId(batchItem[7]);
                                    batch.setDspSerialId(batchItem[8]);
                                    batch.setBatchNumber(batchItem[0]);
                                    batch.setBatch_Date(batchItem[1]);
                                    batch.setBatch_Uom(batchItem[2]);
                                    batch.setSysQty(batchItem[3]);
                                    batch.setChecked("Y");
                                    batch.setAdjQty(batchItem[4].isEmpty() ? "0" : batchItem[4]);
                                    batch.setLiQty(batchItem[5].isEmpty() || batchItem[5].equals("0") ? batchItem[3] : batchItem[5]);
                                    batchDataList.add(batch);
                                }
                            }
                        }

                        TrInDetailCmpltList.addAll(transferDataList);
                        batchArray.addAll(batchDataList);
                        TempTrIntBatchTableAdapter.insertAllBatchData(batchArray);
                        transferInCompleteAdapter.notifyDataSetChanged();
                        setCategorySpinner();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("van to van transfer batch details php : " + Constants.vanToVanTransferCompletedDetailNwPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }
                }
                break;
            }
            case TransferInRejectTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
/*                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }*/
                    finish();
                } else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.TransferInRejectJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                for (int i = 0; i < TrInDetailCmpltList.size(); i++) {
                                    if (!TrInDetailCmpltList.get(i).getCsQty().equals("0") || !TrInDetailCmpltList.get(i).getPcQty().equals("0") || !TrInDetailCmpltList.get(i).getCsQty().equals(" ") || !TrInDetailCmpltList.get(i).getPcQty().equals(" ")) {
                                        double tranOutqty = (Double.parseDouble(TrInDetailCmpltList.get(i).getCsQty()) *
                                                Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(TrInDetailCmpltList.get(i).getItemCode(), TrInDetailCmpltList.get(i).getConfirmHUomId()))) +
                                                (Double.parseDouble(TrInDetailCmpltList.get(i).getPcQty()) *
                                                        Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(TrInDetailCmpltList.get(i).getItemCode(), TrInDetailCmpltList.get(i).getConfirmLUomId())));

                                        int itmid = StockTableAdapter.IsItemExits(TrInDetailCmpltList.get(i).getItemCode());
                                        if (itmid == 0) {
                                            StockTableAdapter.InsertTransferInVan(TrInDetailCmpltList.get(i).getItemCode(), String.valueOf(tranOutqty));
                                            TransferInDetailTableAdapter.update_Total_qty(TransferCode, TrInDetailCmpltList.get(i).getItemCode(), tranOutqty);
                                            ArrayList<BatchArrayList> model1 = TempTrIntBatchTableAdapter.getAllBatchDataTrout(TrInDetailCmpltList.get(i).getItemCode());
                                            StockBatchTableAdapter.insertAllBatchDataVanTovan(model1);

                                        } else {
                                            StockTableAdapter.updateStockQtyVanComplete(TrInDetailCmpltList.get(i).getItemCode(), tranOutqty);
                                            TransferInDetailTableAdapter.update_Total_qty(TransferCode, TrInDetailCmpltList.get(i).getItemCode(), tranOutqty);
                                            ArrayList<BatchArrayList> model1 = TempTrIntBatchTableAdapter.getAllBatchDataTrout(TrInDetailCmpltList.get(i).getItemCode());
                                            StockBatchTableAdapter.insertAllBatchDataVanTovan(model1);

//                                        for (int k=0;k<model1.size();k++){
//                                            StockBatchTableAdapter.update_Total_qty(model1.get(k).getItemId(),model1.get(k).getBatch_Code(),model1.get(k).getLiQty());
//                                        }
                                            //StockTableAdapter.updateStockQty(Integer.parseInt(TrInDetailCmpltList.get(i).getItemCode()), tranOutqty);
                                        }
                                    }
                                }

                            }
                            TransferInHeaderTableAdapter.updateUploadStatusTransferIn(TransferCode, "RM");
                            finish();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("transfer in reject php : " + Constants.TransferInRejectPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                    break;

                }


            }
        } } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
            }


    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        if (tag == Constants.vanToVanTransferCompletedDetailNwTag) {
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.vanToVanTransferCompletedDetailNwPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.vanToVanTransferCompletedDetailTag);
        }else if (tag == Constants.TransferInRejectTag) {
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.TransferInRejectPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.TransferInRejectTag);
        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    @Override
    public void onBatchClick(int index) {

        try{
        if (RouteItemsTableAdapter.getSpec(TrInDetailCmpltList.get(index).getItemCode()).equals("Y")) {
            Intent intent = new Intent(this, TransferInBatchActivity.class);
            intent.putExtra("page", "addNew");

            intent.putExtra("ItemCode", TrInDetailCmpltList.get(index).getItemID());
            intent.putExtra("ItemID", TrInDetailCmpltList.get(index).getItemCode());
            intent.putExtra("ItemName", TrInDetailCmpltList.get(index).getItemName());
            intent.putExtra("currHQty", TrInDetailCmpltList.get(index).getHQty());
            intent.putExtra("currLQty", TrInDetailCmpltList.get(index).getLQty());
            intent.putExtra("currHUom", TrInDetailCmpltList.get(index).getHUOM());
            intent.putExtra("currLUom", TrInDetailCmpltList.get(index).getLUOM());
            intent.putExtra("confirmHqty", TrInDetailCmpltList.get(index).getCsQty());
            intent.putExtra("confirmLQty", TrInDetailCmpltList.get(index).getPcQty());
            intent.putExtra("confirmHUom", TrInDetailCmpltList.get(index).getConfirmHUomId());
            intent.putExtra("confirmLUom", TrInDetailCmpltList.get(index).getConfirmLUomId());
            intent.putExtra("WeighingItem", TrInDetailCmpltList.get(index).getWeighingItem());
            intent.putExtra("frompage", "complete");
            intent.putExtra("index", String.valueOf(index));
            intent.putExtra("transferID", "");
            intent.putExtra("transDate", "");
            intent.putExtra("transStatus", Status);
            intent.putExtra("routeName", "");
            //  startActivity(intent);

            startActivityForResult(intent, 1);
        }
        if (RouteItemsTableAdapter.getSpec(TrInDetailCmpltList.get(index).getItemCode()).equals("S")) {
            Intent intent = new Intent(this, TransferInSerialActivity.class);
            intent.putExtra("page", "addNew");

            intent.putExtra("ItemCode", TrInDetailCmpltList.get(index).getItemID());
            intent.putExtra("ItemID", TrInDetailCmpltList.get(index).getItemCode());
            intent.putExtra("ItemName", TrInDetailCmpltList.get(index).getItemName());
            intent.putExtra("currHQty", TrInDetailCmpltList.get(index).getHQty());
            intent.putExtra("currLQty", TrInDetailCmpltList.get(index).getLQty());
            intent.putExtra("currHUom", TrInDetailCmpltList.get(index).getHUOM());
            intent.putExtra("currLUom", TrInDetailCmpltList.get(index).getLUOM());
            intent.putExtra("confirmHqty", TrInDetailCmpltList.get(index).getCsQty());
            intent.putExtra("confirmLQty", TrInDetailCmpltList.get(index).getPcQty());
            intent.putExtra("confirmHUom", TrInDetailCmpltList.get(index).getConfirmHUomId());
            intent.putExtra("confirmLUom", TrInDetailCmpltList.get(index).getConfirmLUomId());
            intent.putExtra("WeighingItem", TrInDetailCmpltList.get(index).getWeighingItem());
            intent.putExtra("index", String.valueOf(index));
            intent.putExtra("transferID", "");
            intent.putExtra("transDate", "");
            intent.putExtra("transStatus", Status);
            intent.putExtra("routeName", "");
            intent.putExtra("frompage", "complete");
            //  startActivity(intent);

            startActivityForResult(intent, 1);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }

    @Override
    public void updateTotalDecimal() {

    }
}