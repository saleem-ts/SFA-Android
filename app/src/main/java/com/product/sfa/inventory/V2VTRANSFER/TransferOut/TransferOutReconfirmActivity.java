package com.product.sfa.inventory.V2VTRANSFER.TransferOut;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.TransferOutTransferDetailTag;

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
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.inventory.V2VTRANSFER.TransferOut.TrOutBatch.TransferOutBatchActivity;
import com.product.sfa.inventory.V2VTRANSFER.TransferOut.Serial.TransferOutSerialActivity;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutDataModel;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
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
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;
import java.util.Locale;


public class TransferOutReconfirmActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners, TransferOutListener {
    public ProgressBar progressBar;
    RecyclerView rvItems;
    View inventView,footerWidget1;
    TextView tvAppBarTitle, tvRouteName,tvNoData,tvDate,tvTransferCode;
    TranOutReconfirmAdapter tranOutReconfirmAdapter;
    EditText etSearch;
    ImageView ivFilter, ivClear,ivDot;
    Button btnReConfirm, btnReject,btnCmplete, btnProceed,btnCancel;
    TextView tvItemCount;
    RelativeLayout rl_Back,rl_footer1,rl_footer2,footerWidget,headerWidget,rlFilter,rlFilterDetail;
    LinearLayout ll_cancel,liFilter;
    LanguageManager languageManager;
    String page, transferID, transDate, transStatus, routeName,createdDate="",route;
    private ArrayList<TransferOutDataModel> item_list = new ArrayList<>();
    private LogFile logFile;
    RelativeLayout rlButton;
    Handler handler = new Handler();
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    String filter = "N";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
//        try
        {
        super.onCreate(savedInstanceState);
        RouteItemsTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        StockTableAdapter.init(this);
        TransferOutHeaderTableAdapter.init(this);
        TransferOutDetailTableAdapter.init(this);
        FilterTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        setContentView(R.layout.activity_transfer_out_reconfirm_new);
        getIntentValues();
        cast();
        initValuesToViews();
        listners();
        initItemsRecyclerView();
        getTransferOutItemData();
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

    @Override
    public void onResume() {
//        try
        {
        super.onResume();
//        progressBar.setCancelable(false);
//        progressBar.show();
//        handler.postDelayed(new Runnable() {
//            @Override
//            public void run() {
////                filteredData();
//            }
//        }, 1);
        //   this.registerReceiver(broadcast_reciever, new IntentFilter("transferOut"));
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
    public void onBackPressed()
    {
        FilterTableAdapter.clearAllFiltersForPage("TrOutReCnfrm");
        {
            finish();
        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("page")) {
            page = getIntent().getStringExtra("page");
            transferID = getIntent().getStringExtra("transferID");
            transDate = getIntent().getStringExtra("transDate");
            transStatus = getIntent().getStringExtra("transStatus");
            routeName = getIntent().getStringExtra("routeName");
            route = getIntent().getStringExtra("route");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }

    }

    private void cast() {





        tvNoData = findViewById(R.id.tv_nodata_loadin_details);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);


        inventView = findViewById(R.id.abl_customer_selection);

        rl_Back = inventView.findViewById(R.id.rl_back);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        headerWidget = findViewById(R.id.loadin_header);
        tvRouteName = headerWidget.findViewById(R.id.tv_Route);
        tvDate = headerWidget.findViewById(R.id.tv_date);
        tvTransferCode =headerWidget.findViewById(R.id.tv_code);

        etSearch = findViewById(R.id.et_search_loadin_details);
        ivClear = findViewById(R.id.iv_clear_loadin_details);
        ivDot = findViewById(R.id.iv_greendot_load_in_details);
        ivFilter = findViewById(R.id.iv_filter_load_in_details);

         footerWidget = findViewById(R.id.footerLayout);
         footerWidget1 = findViewById(R.id.footerLayout1);

        btnReConfirm = footerWidget.findViewById(R.id.btn_confirm_transfer_out_activity);
        btnReject = footerWidget.findViewById(R.id.btn_rejct_transfer_out_activity);
        btnCmplete = footerWidget.findViewById(R.id.btn_complete_transfer_out_activity);
        btnProceed = footerWidget.findViewById(R.id.btnProceed);
        btnCancel = footerWidget.findViewById(R.id.btnCancel);

        rl_footer1 = footerWidget.findViewById(R.id.rltrout);
        rl_footer2 = footerWidget.findViewById(R.id.rl_button_transfer_out_activity);


        tvItemCount = findViewById(R.id.tv_item_count);
        ll_cancel = findViewById(R.id.ll_cancel);
        rlFilter = findViewById(R.id.rl_filter);
        rlFilterDetail = findViewById(R.id.rl_filtering_section);
        liFilter = findViewById(R.id.ll_dropdown);

        btnReConfirm.setText("ReConfirm");
        rl_footer2.setVisibility(View.GONE);

        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.transaction_selection_loadin_details));

        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        btnCmplete.setVisibility(View.GONE);


    }

    private void initValuesToViews() {
        tvAppBarTitle.setText(getResources().getString(R.string.Trasfer_Out));
//     //   tvRouteName.setText(routeName);
        if(transStatus.equals("SR") || transStatus.equals("SJ") || transStatus.equals("RM")|| transStatus.equals("SR")){
            footerWidget.setVisibility(View.GONE);
            footerWidget1.setVisibility(View.GONE);
        }else {
            footerWidget.setVisibility(View.VISIBLE);
            footerWidget1.setVisibility(View.VISIBLE);
        }
        tvTransferCode.setText(transferID);
        tvDate.setText(transDate);
        tvRouteName.setText(route);

    }

    private void listners() {
        //try
        {
        rl_Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        btnReConfirm.setOnClickListener(view -> {
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_reconfirm), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Reconfirm", null);
        });
        btnReject.setOnClickListener(view -> {
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_reject), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Reject", null);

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
                tranOutReconfirmAdapter.updateList(filter(editable.toString().toLowerCase()));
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
                    tranOutReconfirmAdapter.updateList(filter(editable.toString().toLowerCase()));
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
        categoryList = new ArrayList<>();
        ArrayList<CategoryDataModel> cateList = CategoryTableAdapter.getAllCategoryItems();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.Category));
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

        categoryAdapter = new SpinnerAdapter(TransferOutReconfirmActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);

    }

    private void setsubCatSpinner() {
        subCatList = new ArrayList<>();
        ArrayList<SubCategoryDataModel> subCateList = SubCategoryTableAdapter.getAllSubCatWithCatID(categoryList.get(categorySpinner.getSelectedItemPosition()).getId());
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.SubCategory));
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

        subCatAdapter = new SpinnerAdapter(TransferOutReconfirmActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<TransferOutDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            TransferOutDataModel model = item_list.get(i);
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
        tranOutReconfirmAdapter.updateList(list);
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

        if (FilterTableAdapter.getAllFiltersForPage("TrOutReCnfrm", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("TrOutReCnfrm", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<TransferOutDataModel> list = new ArrayList<>();
            for (int i = 0; i < item_list.size(); i++) {
                TransferOutDataModel model = item_list.get(i);
                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            tranOutReconfirmAdapter.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            //  ivDot.setVisibility(View.VISIBLE);
        }
        else {
            tranOutReconfirmAdapter.updateList(item_list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(item_list.size() == 0){
                tvNoData.setVisibility(View.VISIBLE);
            }else{
                tvNoData.setVisibility(View.GONE);
            }
            //  ivDot.setVisibility(View.INVISIBLE);

        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("TrOutReCnfrm", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("TrOutReCnfrm", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }


    public ArrayList<TransferOutDataModel> filter(String searchKey) {
        ArrayList<TransferOutDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            TransferOutDataModel model = item_list.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) || model.getItemCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void initItemsRecyclerView() {
        try{

        rvItems = findViewById(R.id.rv_items_transfer_out_activity);
        setCustomerLayoutManager();
        tranOutReconfirmAdapter = new TranOutReconfirmAdapter(this, item_list);
        rvItems.setAdapter(tranOutReconfirmAdapter);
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

    private void getTransferOutItemData() {
        String pKey = TransferOutHeaderTableAdapter.getSingleId(transferID);
        item_list.clear();
        ArrayList<TransferOutDataModel> list = new ArrayList<>();
        list.addAll(TransferOutDetailTableAdapter.getAllTransferOutDetailsReconfirmData(pKey));
        for (int i = 0; i < list.size(); i++) {
            TransferOutDataModel model = new TransferOutDataModel();
            if(languageManager.getLang().equals("en")) {
                model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItmId()));
            }else {
                model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItmId()));
            }
            model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItmId()));
            model.setItmId(list.get(i).getItmId());
            model.setCatId(list.get(i).getCatId());
            model.setSubCatId(list.get(i).getSubCatId());
            model.setTrnOutHUom(list.get(i).getTrnOutHUom());
            model.setTrnOutLUom(list.get(i).getTrnOutLUom());
            model.setConfirmHUOM(list.get(i).getConfirmHUOM());
            model.setConfirmLUOM(list.get(i).getConfirmLUOM());
            model.setAdjHUOM(list.get(i).getAdjHUOM());
            model.setAdjLUOM(list.get(i).getAdjLUOM());
            model.setWeighingItem(list.get(i).getWeighingItem());
            if (list.get(i).getWeighingItem().equals("Y")){
                model.setTrnOutHUomQty(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble(list.get(i).getTrnOutHUomQty()))));
                model.setTrnOutLUomQty(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble(list.get(i).getTrnOutLUomQty()))));
                model.setConfirmHQty(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble(list.get(i).getConfirmHQty()))));
                model.setConfirmLQty(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble(list.get(i).getConfirmLQty()))));
                model.setAdjHQty(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble(list.get(i).getAdjHQty()))));
                model.setAdjLQty(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble(list.get(i).getAdjLQty()))));
            }
            else{
                model.setTrnOutHUomQty(list.get(i).getTrnOutHUomQty());
                model.setTrnOutLUomQty(list.get(i).getTrnOutLUomQty());
                model.setConfirmHQty(list.get(i).getConfirmHQty());
                model.setConfirmLQty(list.get(i).getConfirmLQty());
                model.setAdjHQty(list.get(i).getAdjHQty());
                model.setAdjLQty(list.get(i).getAdjLQty());
            }
            model.setIndex(String.valueOf(i));
            item_list.add(model);

        }
        tranOutReconfirmAdapter.notifyDataSetChanged();
        setCategorySpinner();

    }



    public void rejectionTransferOutPhpCall() {

        if (logFile != null) {
            logFile.generateHeadLineLog(Constants.TransferOutCancelTag);
        }
        createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.TransferOutCancelPHP)
                .setTag(Constants.TransferOutCancelTag)
                .setKeys(Constants.TransferOutCancelRequestKeys)
                .setValues(new String[]{transferID, "SJ", StartEndDayProcessSharedPref.getUdpId(),createdDate,getString(R.string.datakey)})
                .setListener(this)
                .setLogfile(true)
                .start();

    }

    public void reconfirmTransferOutPhpCall() {

        if (logFile != null) {
            logFile.generateHeadLineLog(Constants.TransferOutReconfirmTag);
        }
        createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.TransferOutReconfirmPHP)
                .setTag(Constants.TransferOutReconfirmTag)
                .setKeys(Constants.TransferOutReconfirmRequestKeys)
                .setValues(new String[]{transferID, "SR", StartEndDayProcessSharedPref.getUdpId(),createdDate,getString(R.string.datakey)})
                .setListener(this)
                .setLogfile(true)
                .start();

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


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try{
        if (String.valueOf(tag).equals("Reconfirm")) {
            reconfirmTransferOutPhpCall();
        } else if (String.valueOf(tag).equals("Reject")) {
            rejectionTransferOutPhpCall();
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
//       try
       {
        switch (String.valueOf(tag)) {
            case TransferOutTransferDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }

                } else {
                    try {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.TransferOutTransferDetailJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            item_list.clear();
                            for (int i = 0; i < res.length; i++) {
                                TransferOutDataModel model = new TransferOutDataModel();
                                model.setItmId(res[i][0]);
                                model.setTrnOutHUom(res[i][1]);
                                model.setTrnOutHUomQty(res[i][2]);
                                model.setTrnOutLUom(res[i][3]);
                                model.setTrnOutLUomQty(res[i][4]);
                                model.setConfirmHQty(res[i][6]);
                                model.setConfirmLQty(res[i][8]);
                                model.setAdjHQty(res[i][9]);
                                model.setAdjLQty(res[i][10]);
                                model.setItemName(RouteItemsTableAdapter.getSingleItemName(res[i][0]));
                                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(res[i][0]));
                                item_list.add(model);
                            }
                            tranOutReconfirmAdapter.notifyDataSetChanged();
                            setCategorySpinner();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Van to van transfer detail php : " + Constants.TransferOutTransferDetailPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                break;
            }
            case Constants.TransferOutReconfirmTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.TransferOutReconfirmTag);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.TransferOutReconfirmTag, null);
                } else {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.TransferOutReconfirmJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                if (logFile != null) {
                                    logFile.generateHeadLineLog(Constants.TransferOutReconfirmTag);
                                    logFile.generateKeyValueLog("Response", res[0][1]);
                                }
                                for (int i = 0; i < item_list.size(); i++) {
                                    if (!item_list.get(i).getConfirmHQty().equals("0") || !item_list.get(i).getConfirmLQty().equals("0")) {
                                       if (item_list.get(i).getWeighingItem().equals("Y")) {
                                           double tranOutqty = (Double.parseDouble(item_list.get(i).getConfirmHQty()) *
                                                   Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getTrnOutHUom()))) +
                                                   (Double.parseDouble(item_list.get(i).getConfirmLQty()) *
                                                           Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getTrnOutLUom())));
                                           String pKey = TransferOutHeaderTableAdapter.getSingleId(transferID);
                                           TransferOutDetailTableAdapter.update_Total_qty(pKey, item_list.get(i).getItmId(), String.valueOf(tranOutqty));
                                       }
                                        else{
                                        int tranOutqty = (Integer.parseInt(item_list.get(i).getConfirmHQty()) *
                                                Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getTrnOutHUom()))) +
                                                (Integer.parseInt(item_list.get(i).getConfirmLQty()) *
                                                        Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getTrnOutLUom())));
                                        //StockTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getItmId()), tranOutqty);
                                        String pKey = TransferOutHeaderTableAdapter.getSingleId(transferID);
                                        TransferOutDetailTableAdapter.update_Total_qty(pKey, item_list.get(i).getItmId(), String.valueOf(tranOutqty));}
                                    }
                                }
                                TransferOutHeaderTableAdapter.updateTranOutStatus("SR", transferID);
                                Toast.makeText(this, getResources().getString(R.string.Transaction_has_been_reconfirmed_successfully), Toast.LENGTH_SHORT).show();


                                finish();

                            } else {

                                if (logFile != null) {
                                    logFile.generateHeadLineLog(Constants.TransferOutReconfirmTag);
                                    logFile.generateKeyValueLog("Response", res[0][2]);
                                }
                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                            }
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("update van to van status" + Constants.TransferOutReconfirmPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
                break;
            }

            case Constants.TransferOutCancelTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.TransferOutCancelTag, null);
                } else {
                    try {
                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.TransferOutCancelJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                Toast.makeText(this, getResources().getString(R.string.Transaction_has_been_rejected_successfully), Toast.LENGTH_SHORT).show();
                                TransferOutHeaderTableAdapter.updateTranOutStatus("SJ", transferID);
                                finish();
                            } else {
                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                            }
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("update van to van status php : " + Constants.TransferOutCancelPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                break;
            }
        }
       }
//       catch (Exception ex) {
//           ex.printStackTrace();
//           StackTraceElement element = ex.getStackTrace()[0];
//           String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//           String fullMessage = String.valueOf(ex) + "\n" + location;
//           showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//
//       }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.TransferOutTransferDetailNwTag: {

                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.TransferOutTransferDetailNwPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.TransferOutTransferDetailTag, "");
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;

            case Constants.TransferOutReconfirmTag: {

                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.TransferOutReconfirmPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.TransferOutReconfirmTag, "");
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;

            case Constants.TransferOutCancelTag: {

                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.TransferOutCancelPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.TransferOutCancelTag, "");
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;

        }
    }

    @Override
    public void OpenPopup(int pos, int index) {
        if (RouteItemsTableAdapter.getSpec(item_list.get(index).getItmId()).equals("Y")) {
            Intent intent = new Intent(this, TransferOutBatchActivity.class);
            intent.putExtra("page", "addNew");

            intent.putExtra("ItemCode", item_list.get(index).getItemCode());
            intent.putExtra("ItemID", item_list.get(index).getItmId());
            intent.putExtra("ItemName", item_list.get(index).getItemName());
            intent.putExtra("currHQty", item_list.get(index).getCurrStkHUomQty());
            intent.putExtra("currLQty", item_list.get(index).getCurrStkLUomQty());
            intent.putExtra("currHUom", item_list.get(index).getCurrStkHUom());
            intent.putExtra("currLUom", item_list.get(index).getCurrStkLUom());
            intent.putExtra("currHQty", item_list.get(index).getConfirmHQty());
            intent.putExtra("currLQty", item_list.get(index).getConfirmLQty());
            intent.putExtra("currHUom", item_list.get(index).getTrnOutHUom());
            intent.putExtra("currLUom", item_list.get(index).getTrnOutLUom());
            intent.putExtra("balHQty", item_list.get(index).getBalHUomQty());
            intent.putExtra("balLQty", item_list.get(index).getBalLUomQty());
            intent.putExtra("balHUom", item_list.get(index).getBalHUom());
            intent.putExtra("balLUom", item_list.get(index).getBalLUom());
            intent.putExtra("weighingItem", item_list.get(index).getWeighingItem());
            intent.putExtra("WeighingItem", item_list.get(index).getWeighingItem());
            intent.putExtra("index", String.valueOf(index));
            intent.putExtra("transferID",transferID);
            intent.putExtra("transDate", "");
            intent.putExtra("transStatus",transStatus);
            intent.putExtra("routeName","");
            //  startActivity(intent);

            startActivityForResult(intent,1);
        }
        else if (RouteItemsTableAdapter.getSpec(item_list.get(index).getItmId()).equals("S")) {
            Intent intent = new Intent(this, TransferOutSerialActivity.class);
            intent.putExtra("page", "reconfirm");

            intent.putExtra("ItemCode", item_list.get(index).getItemCode());
            intent.putExtra("ItemID", item_list.get(index).getItmId());
            intent.putExtra("ItemName", item_list.get(index).getItemName());
            intent.putExtra("currHUom", item_list.get(index).getConfirmHUOM());
            intent.putExtra("currLUom", item_list.get(index).getConfirmLUOM());
            intent.putExtra("currHQty", item_list.get(index).getConfirmHQty());
            intent.putExtra("currLQty", item_list.get(index).getConfirmLQty());
//            intent.putExtra("currHUom", item_list.get(index).getTrnOutHUom());
//            intent.putExtra("currLUom", item_list.get(index).getTrnOutLUom());
            intent.putExtra("balHQty", item_list.get(index).getBalHUomQty());
            intent.putExtra("balLQty", item_list.get(index).getBalLUomQty());
            intent.putExtra("balHUom", item_list.get(index).getBalHUom());
            intent.putExtra("balLUom", item_list.get(index).getBalLUom());
            intent.putExtra("index", String.valueOf(index));
            intent.putExtra("transferID",transferID);
            intent.putExtra("transDate", "");
            intent.putExtra("transStatus",transStatus);
            intent.putExtra("routeName","");
            //  startActivity(intent);

            startActivityForResult(intent,1);
        }
    }

    @Override
    public void confirm(String tranHUom, String tranLUom, String tranLHQty, String tranLQty, String balHUom, String balLUom, String balHQty, String balLQty, int pos, int index, String excess) {

    }
}