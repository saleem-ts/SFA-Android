package com.product.sfa.inventory.loadtransfer.details.badNew;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadtransfer.ItemApprovalStatusTableAdapter;
import com.product.sfa.inventory.loadtransfer.LoadTransferGdFragment;
import com.product.sfa.inventory.loadtransfer.LoadTransferGdNewFragment;
import com.product.sfa.inventory.loadtransfer.LoadTransferListener;
import com.product.sfa.inventory.loadtransfer.batch.BadReturnBatch.LoadTransferBRBatchDataModel;
import com.product.sfa.inventory.loadtransfer.batch.BadReturnBatch.LoadTransferBRBatchTableAdapter;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.inventory.loadtransfer.details.ApprovalActivity;
import com.product.sfa.inventory.loadtransfer.details.LTApprovalNewActivity;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferBDConfirmFragment;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferBDConfirmFragmentListener;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferBRDetailBatchTableTempAdapter;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferBadDetailAdapter;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferDetailBatchTableAdapter;
import com.product.sfa.inventory.loadtransfer.details.TempLoadTransferTableAdapter;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.LoadOutBadDetailsDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashSet;

public class LoadTransferBadDetailNewActivity extends AppCompact implements LoadTransferBDConfirmFragmentListener,CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners, LoadTransferListener {
    private ArrayList<VanGoodStockArrayList> itemList = new ArrayList<>();
    private ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack, ivSearch,ivClear;
    ImageView ivDot, ivFilter,ivmenu,ivcalender;
    Button btnConfirm,btnApproval;
    RelativeLayout rlTitle,rlBack,rlFilter,rlFilterDetail,rl_clear;
    EditText etSearch;
    TextView tvTitle,tvNoData,tv_item_count;
    View albView, albView2,footerWidget;
    String isPage,Id;
    private LogFile logFile;
    String comment1;
    Bitmap SignImageBitmap;
    private LoadTransferBadDetailNewAdapter loadTransferAdapter;
    public ProgressBar progressBar;
    Handler handler = new Handler();
    LanguageManager languageManager;
    LoadTransferGdNewFragment loadTransferGdFragment;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    String headerId;
    LinearLayout ll_cancel,liFilter;
    String filter = "N";

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            RouteItemsTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            StockTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            LoadDetailsTableAdapter.init(this);
            LoadOutBadDetailsTableAdapter.init(this);
            LoadOutBadHeaderTableAdapter.init(this);
            FilterTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteTableAdapter.init(this);
            TempLoadTransferTableAdapter.init(this);
            ItemApprovalStatusTableAdapter.init(this);
            BadStockBatchTableAdapter.init(this);
            LoadTransferBRBatchTableAdapter.init(this);
            LoadTransferBRDetailBatchTableTempAdapter.init(this);
            LoadTransferDetailBatchTableAdapter.init(this);
            setContentView(R.layout.activity_load_transfer_bad_detail_new);

            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getcustomerdata();
            listener();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        progressBar.setCancelable(false);
        progressBar.show();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                filteredData();
            }
        }, 1);
    }
    @Override
    public void onBackPressed() {
        FilterTableAdapter.clearAllFiltersForPage("LoadTransferBad");
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("isPage")) {
            isPage = getIntent().getStringExtra("isPage");
            Id = getIntent().getStringExtra("Id");
        }else{
            throw new RuntimeException("No customerID has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        isPage = savedInstanceState.getString("isPage");
        Id = savedInstanceState.getString("Id");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("isPage", isPage);
        outState.putString("Id", Id);
    }

    private void getcustomerdata() {
        try {
            if (isPage.equals("addNew")) {
                getItemData();
            } else if (isPage.equals("header")) {
                getConfirmData();
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");

        }

    }

    private void setCategorySpinner() {
        try {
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

            categoryAdapter = new SpinnerAdapter(LoadTransferBadDetailNewActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");

        }

    }

    private void setsubCatSpinner() {
        try {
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

            subCatAdapter = new SpinnerAdapter(LoadTransferBadDetailNewActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");

        }
    }


    public void getConfirmData() {
        try {
            ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
            list = LoadOutBadDetailsTableAdapter.getConfirmData(String.valueOf(Id));
            for (int i = 0; i < list.size(); i++) {
                VanGoodStockArrayList model = new VanGoodStockArrayList();
                model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItem_id()));
                model.setArabicItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItem_id()));
                model.setItem_id(list.get(i).getItem_id());
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItem_id()));
                model.setSpec(RouteItemsTableAdapter.getSpecValue(list.get(i).getItem_id()));
                model.setCatId(list.get(i).getCatId());
                model.setSubCatId(list.get(i).getSubCatId());

                model.setCurntStkUomH(list.get(i).getCurntStkUomH());
                model.setCurntStkQtyH(list.get(i).getCurntStkQtyH());
                model.setBalVanUomH(list.get(i).getBalVanUomH());
                model.setBalVanHQty(list.get(i).getBalVanHQty());

                model.setCurntStkUomL(list.get(i).getCurntStkUomL());
                model.setCurntStkQtyL(list.get(i).getCurntStkQtyL());
                model.setBalVanUomL(list.get(i).getBalVanUomL());
                model.setBalVanLQty(list.get(i).getBalVanLQty());

                model.setOffloadUomH(list.get(i).getOffloadUomH());
                model.setOffloadUomL(list.get(i).getOffloadUomL());
                model.setOffloadHQty(list.get(i).getOffloadHQty());
                model.setOffloadLQty(list.get(i).getOffloadLQty());

                model.setIndex(String.valueOf(i));
                model.setWeighingItem(list.get(i).getWeighingItem());


                itemList.add(model);
            }
            loadTransferAdapter.notifyDataSetChanged();
            setCategorySpinner();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");

        }
    }

    private void getItemData() {
        try {
            itemList.clear();
            BadStockList.clear();
            BadStockList = BadStockTableAdapter.getAllItems();
            for (int i = 0; i < BadStockList.size(); i++) {
                VanGoodStockArrayList model = new VanGoodStockArrayList();
                if (languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(BadStockList.get(i).getItem_id()));
                } else {
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(BadStockList.get(i).getItem_id()));
                }
                model.setArabicItemName(RouteItemsTableAdapter.getSingleArabicItemName(BadStockList.get(i).getItem_id()));
                model.setItem_id(BadStockList.get(i).getItem_id());
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(BadStockList.get(i).getItem_id()));
                model.setTotalQty(BadStockList.get(i).getQuantity());
                model.setCatId(BadStockList.get(i).getCatId());
                model.setSubCatId(BadStockList.get(i).getSubCatId());
                model.setWeighingItem(BadStockList.get(i).getWeighingItem());

                model.setSpec(RouteItemsTableAdapter.getSpecValue(BadStockList.get(i).getItem_id()));


                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(BadStockList.get(i).getItem_id()));
                if(BadStockList.get(i).getWeighingItem().equals("Y")) {
                    String[] returnArrayH = getQtyDistributionDb(uomList, BadStockList.get(i).getQuantity());
                    model.setCurntStkUomH(returnArrayH[0]);
                    model.setCurntStkQtyH(returnArrayH[1]);
                    model.setBalVanUomH(returnArrayH[0]);
                    model.setBalVanHQty(returnArrayH[1]);

                    String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                    model.setCurntStkUomL(returnArrayL[0]);
                    model.setCurntStkQtyL(returnArrayL[1]);
                    model.setBalVanUomL(returnArrayL[0]);
                    model.setBalVanLQty(returnArrayL[1]);
                }
                else{
                    String[] returnArrayH = getQtyDistribution(uomList, BadStockList.get(i).getQuantity());
                    model.setCurntStkUomH(returnArrayH[0]);
                    model.setCurntStkQtyH(returnArrayH[1]);
                    model.setBalVanUomH(returnArrayH[0]);
                    model.setBalVanHQty(returnArrayH[1]);

                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                    model.setCurntStkUomL(returnArrayL[0]);
                    model.setCurntStkQtyL(returnArrayL[1]);
                    model.setBalVanUomL(returnArrayL[0]);
                    model.setBalVanLQty(returnArrayL[1]);
                }
                model.setOffloadUomH("0");
                model.setOffloadUomL("0");
                model.setOffloadHQty("0");
                model.setOffloadLQty("0");

                model.setIndex(String.valueOf(i));


                itemList.add(model);
            }

            loadTransferAdapter.notifyDataSetChanged();

            ArrayList<BatchArrayList> list = BadStockBatchTableAdapter.getAllBatchDataLoad();
            LoadTransferBRBatchTableAdapter.insertAllDetailsData(list);

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            setCategorySpinner();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");

        }
    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_customer_selection);
        albView2 = findViewById(R.id.rl_transaction_details);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = findViewById(R.id.iv_search_load_transfer);
        etSearch = findViewById(R.id.et_search_load_transfer);
        ivClear = findViewById(R.id.iv_clear_load_transfer);
            ivmenu = albView.findViewById(R.id.iv_menu);
            ivcalender = albView.findViewById(R.id.iv_calender);
        btnApproval = findViewById(R.id.btn_Send_load_transfer);
        ivDot = findViewById(R.id.iv_greendot_load_transfer);
        tvNoData = findViewById(R.id.tv_nodata_load_transfer);
        ivFilter = findViewById(R.id.iv_filter_load_transfer);
        rlTitle = albView.findViewById(R.id.rl_title);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
            footerWidget = findViewById(R.id.footerLayout);
            btnApproval = footerWidget.findViewById(R.id.btn_Send_load_transfer);
            btnConfirm = footerWidget.findViewById(R.id.btn_confirm_load_transfer);
            tv_item_count = findViewById(R.id.tv_item_count);
            rl_clear = findViewById(R.id.rl_clear);
            liFilter = findViewById(R.id.ll_dropdown);
            ll_cancel = findViewById(R.id.ll_cancel);
            rlFilter = findViewById(R.id.rl_filter);
            rlFilterDetail = findViewById(R.id.rl_filtering_section);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        if (logFile == null)
            logFile = new LogFile(this);

        new DismissKeyboard(this, findViewById(R.id.dl_load_transfer));

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void initValuesToViews() {


        try{
            tvTitle.setText(String.format(getText(R.string.load_transfer) +  " - "  + getText(R.string.bad_stock)));


        if(isPage.equals("addNew")) {
            if (LoginSharedPref.getLoadTransferRequest().equals("Y")){
                btnApproval.setVisibility(View.VISIBLE);
                btnConfirm.setVisibility(View.GONE);}
            else{
                btnConfirm.setVisibility(View.VISIBLE);
                btnApproval.setVisibility(View.GONE);}
        }else if(isPage.equals("header")) {
            btnConfirm.setVisibility(View.INVISIBLE);
            btnApproval.setVisibility(View.INVISIBLE);

        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }



    private void initCustomerRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items_load_transfer);
            setCustomerLayoutManager();
            loadTransferAdapter = new LoadTransferBadDetailNewAdapter(this, itemList, isPage, Id);
            rvItems.setAdapter(loadTransferAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");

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


    private void listener() {
        try {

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
                    loadTransferAdapter.updateList(filter(editable.toString().toLowerCase()));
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
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    if (etSearch.getText().length() > 0) {
                        rl_clear.setVisibility(View.VISIBLE);
                    } else {
                        rl_clear.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    loadTransferAdapter.updateList(filter(editable.toString().toLowerCase()));
                    if (etSearch.getText().length() > 0) {
                        rl_clear.setVisibility(View.VISIBLE);
                    } else {
                        rl_clear.setVisibility(View.INVISIBLE);
                    }
                }

            });
            rl_clear.setOnClickListener(view -> {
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

            if (itemList.size() > 0) {
                btnConfirm.setOnClickListener(view -> {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_continue_load_transfer), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm", null);
                });
            } else {
                btnConfirm.setVisibility(View.GONE);
                tvNoData.setVisibility(View.VISIBLE);
            }

            if (itemList.size() > 0) {
                btnApproval.setOnClickListener(view -> {

                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_continue_load_transfer), getResources().getString(R.string.yes), getResources().getString(R.string.no), "ConfirmReq", null);


                });
            } else {
                btnConfirm.setVisibility(View.GONE);
                btnApproval.setVisibility(View.GONE);
                tvNoData.setVisibility(View.VISIBLE);
            }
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
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");

        }
    }

    private void spinnerFilter(String catId, String subCatId) {
        try {
            ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
            for (int i = 0; i < itemList.size(); i++) {
                VanGoodStockArrayList model = itemList.get(i);
                if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                    list.add(model);
                } else if (!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))) {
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
            loadTransferAdapter.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");

        }
    }

    public ArrayList<VanGoodStockArrayList> filter (String searchKey){
        ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            VanGoodStockArrayList model = itemList.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) ||  model.getArabicItemName().toLowerCase().contains(searchKey)  || model.getItemCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void filteredData() {
        try{

        if (FilterTableAdapter.getAllFiltersForPage("LoadTransferBad", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("LoadTransferBad", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
            for (int i = 0; i < itemList.size(); i++) {
                VanGoodStockArrayList model = itemList.get(i);
                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            loadTransferAdapter.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
        }
        else {
            loadTransferAdapter.updateList(itemList);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(itemList.size() == 0){
                tvNoData.setVisibility(View.VISIBLE);
            }else{
                tvNoData.setVisibility(View.GONE);
            }
//            ivDot.setVisibility(View.INVISIBLE);

        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("LoadTransferBad", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("LoadTransferBad", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }

    public void insertLoadOutCall(String comment, Bitmap img) {
        try{
        headerId = "LTB-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);

        if(logFile != null){
            logFile.generateHeadLineLog(Constants.InsLoadTransferGoodTag);
        }
        String sign = "", commnt = "";
        if (LoginSharedPref.getEnableLoadtransferSign().equals("Y")) {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray2 = stream.toByteArray();
            String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
            sign = encoded2;
            commnt = comment;
            SignImageBitmap = img;
            comment1 = comment;
        }else {
            sign = "";
            commnt = "";
        }
        String userID = LoginSharedPref.getUsrId();
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.InsLoadTransferGoodPHP)
                .setTag(Constants.InsLoadTransferGoodTag)
                .setKeys(Constants.InsLoadTransferGoodRequestKeys)
                .setValues(new String[]{userID, StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),"BD", getLoadTransferBadItemsJson(),sign,commnt,headerId,getItemBatchInfo(),getString(R.string.datakey),LoginSharedPref.getRotCompanyCode(),""})
                .setListener(this)
                .setLogfile(true)
                .setExcludePrinting("lth_Signature")
                .start();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private String getItemBatchInfo() {
        JSONArray jsonArray = new JSONArray();//null;
        try {
            ArrayList<LoadTransferBatchDataModel> data = LoadTransferBRBatchTableAdapter.getAllBatchDataForUpload();


            JSONObject obj;
            jsonArray = new JSONArray();
            for (int i = 0; i < data.size(); i++) {
                obj = new JSONObject();
                try {

                    obj.put("ltb_prd_ID", data.get(i).getItem_id());
                    obj.put("ltb_BatchNum", data.get(i).getBatch_no());
                    obj.put("ltb_BatchQty", data.get(i).getAdj_qty());

                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
                // }
            }
        } catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
        }

        return String.valueOf(jsonArray);
    }

    public void sendForApproval() {
        try{
        String ReqID ="LT_"+ LoginSharedPref.getRouteCode()+"_"+ RouteTableAdapter.GetNextTransferSequence();
        if (logFile != null) {
            logFile.generateHeadLineLog(Constants.ApprovalLoadTransferGoodTag);
        }
        String userID = LoginSharedPref.getUsrId();
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + Constants.ApprovalLoadTransferGoodPHP)
                .setTag(Constants.ApprovalLoadTransferGoodTag)
                .setKeys(Constants.ApprovalLoadTransferGoodRequestKeys)
                .setValues(new String[]{userID, StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(), "","BD","","",getLoadTransferBadItemsApprovalJson(),LoginSharedPref.getRotCompanyCode(),getbatchDetailApproval()})
                .setListener(this)
                .setLogfile(true)
                .setExcludePrinting("Signature")
                .start();

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private String getbatchDetailApproval() {
        JSONArray jsonArray = new JSONArray();//null;
        try {
            ArrayList<LoadTransferBatchDataModel> data = LoadTransferBRBatchTableAdapter.getAllBatchDataForUpload();


            JSONObject obj;
            jsonArray = new JSONArray();
            for (int i = 0; i < data.size(); i++) {
                obj = new JSONObject();
                try {
                    DateTimeModel model2 = new DateTimeModel();
                    model2.setValue(data.get(i).getBatch_date());
                    model2.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
                    model2.setToFormat(DateTimeModel.YYYYMMDD);
                    String date = DateTimeUtils.parseTwoDateFormats(model2);

                    obj.put("prdID", data.get(i).getItem_id());
                    obj.put("BatchNo", data.get(i).getBatch_no());
                    obj.put("ExpiryDate", date);
                    obj.put("Qty", data.get(i).getAdj_qty());
                    obj.put("BaseUOM", data.get(i).getBatch_uom());

                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);

            }
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

        return String.valueOf(jsonArray);
    }
    @SuppressLint("LongLogTag")
    private String getLoadTransferBadItemsApprovalJson() {
        ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            VanGoodStockArrayList model = itemList.get(i);
            if (!model.getOffloadHQty().equals("0") || !model.getOffloadLQty().equals("0"))
            {
                list.add(model);
            }
        }
        Log.d("LoadTransferItemsApproval", String.valueOf(list.size()));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
                if (!list.get(i).getOffloadHQty().equals("0") || !list.get(i).getOffloadLQty().equals("0")) {
                    obj.put("prd_ID", list.get(i).getItem_id());
                    obj.put("CurrentStockHQty", list.get(i).getCurntStkQtyH());
                    obj.put("CurrentStockLQty", list.get(i).getCurntStkQtyL());
                    obj.put("CurrentStockHUOM", list.get(i).getCurntStkUomH());
                    obj.put("CurrentStockLUOM", list.get(i).getCurntStkUomL());
                    obj.put("BalanceHQty", list.get(i).getBalVanHQty());
                    obj.put("BalanceLQty", list.get(i).getBalVanLQty());
                    obj.put("BalanceHUOM", list.get(i).getBalVanUomH());
                    obj.put("BalanceLUOM", list.get(i).getBalVanUomL());
                    obj.put("OffloadHQty", list.get(i).getOffloadHQty());
                    obj.put("OffloadLQty", list.get(i).getOffloadLQty());
                    obj.put("OffloadHUOM", list.get(i).getOffloadUomH());
                    obj.put("OffloadLUOM", list.get(i).getOffloadUomL());
                    obj.put("HigherPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(list.get(i).getItem_id(),list.get(i).getOffloadUomH()));
                    obj.put("LowerPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(list.get(i).getItem_id(),list.get(i).getOffloadUomL()));

                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadTransferBadApprovalItemsJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }



    private String getLoadTransferBadItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < itemList.size(); i++) {
            obj = new JSONObject();
            try {
                if(!itemList.get(i).getOffloadHQty().equals("0") ||  !itemList.get(i).getOffloadLQty().equals("0"))
                {
                    obj.put("ltd_prd_ID", itemList.get(i).getItem_id());
                    obj.put("ltd_CurrentStockHQty", itemList.get(i).getCurntStkQtyH());
                    obj.put("ltd_CurrentStockLQty", itemList.get(i).getCurntStkQtyL());
                    obj.put("ltd_CurrentStockHUOM", itemList.get(i).getCurntStkUomH());
                    obj.put("ltd_CurrentStockLUOM", itemList.get(i).getCurntStkUomL());
                    obj.put("ltd_BalanceHQty", itemList.get(i).getBalVanHQty());
                    obj.put("ltd_BalanceLQty", itemList.get(i).getBalVanLQty());
                    obj.put("ltd_BalanceHUOM", itemList.get(i).getBalVanUomH());
                    obj.put("ltd_BalanceLUOM", itemList.get(i).getBalVanUomL());
                    obj.put("ltd_OffloadHQty", itemList.get(i).getOffloadHQty());
                    obj.put("ltd_OffloadLQty", itemList.get(i).getOffloadLQty());
                    obj.put("ltd_OffloadHUOM", itemList.get(i).getOffloadUomH());
                    obj.put("ltd_OffloadLUOM", itemList.get(i).getOffloadUomL());
                    obj.put("HigherPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(itemList.get(i).getItem_id(),itemList.get(i).getOffloadUomH()));
                    obj.put("LowerPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(itemList.get(i).getItem_id(),itemList.get(i).getOffloadUomL()));
                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadTransferBadItemsJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
       try{
        if (String.valueOf(tag).equals("Confirm")) {
            int chkbal = 0;
            for (int i = 0; i < itemList.size(); i++) {
                if (!itemList.get(i).getOffloadHQty().equals("0") || !itemList.get(i).getOffloadLQty().equals("0")) {
                    chkbal = 1;
                    break;
                }

            }
            if (chkbal == 1) {

                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {
                    if(LoginSharedPref.getEnableLoadtransferSign().equals("Y"))
                    {
                        LoadTransferBDConfirmNewFragment confirmDialog = new LoadTransferBDConfirmNewFragment();
                        confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                    }
                    else {
                        progressBar.setCancelable(false);
                        progressBar.show();
                        insertLoadOutCall("",null);
                    }
                } else {

                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "Constants.InsLoadInTag", null);

                }
            } else {

                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Enter_offload_Qty_for_atleast_one_item),
                        getResources().getString(R.string.ok), null, null, null);

            }
        }
        if (String.valueOf(tag).equals("ConfirmReq")) {
            int chkbal = 0;
            for (int i = 0; i < itemList.size(); i++) {
                if (!itemList.get(i).getOffloadHQty().equals("0") || !itemList.get(i).getOffloadLQty().equals("0")) {
                    chkbal = 1;
                    break;
                }

            }
            if (chkbal == 1) {

                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {

                    {
                        progressBar.setCancelable(false);
                        progressBar.show();
                        sendForApproval();

                    }
                } else {

                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "Constants.InsLoadInTag", null);

                }
            } else {

                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Enter_offload_Qty_for_atleast_one_item),
                        getResources().getString(R.string.ok), null, null, null);

            }
        }

        if (String.valueOf(tag).equals("back")) {
            finish();
        }
       } catch (Exception ex) {
           ex.printStackTrace();
           StackTraceElement element = ex.getStackTrace()[0];
           String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
           String fullMessage = String.valueOf(ex) + "\n" + location;
           showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
       }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.InsLoadTransferGoodTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.InsLoadTransferGoodTag);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadTransferGoodTag, null);
                } else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsLoadTransferGoodJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            Loggable.d(res[0][1]);
                            if (res[0][1].contains("Success")) {
                                if (logFile != null) {
                                    logFile.generateHeadLineLog(Constants.InsLoadTransferGoodTag);
                                    logFile.generateKeyValueLog("Response", res[0][1]);
                                }
                                saveToDB();


                            } else {

                                if (logFile != null) {
                                    logFile.generateHeadLineLog(Constants.InsLoadTransferGoodTag);
                                    logFile.generateKeyValueLog("Response", res[0][2]);
                                }
                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                            }
                        }
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Load transfer insertion php : " + Constants.InsLoadTransferGoodPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                break;
            }

            case Constants.InsVanStockTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.InsVanStockTag);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadInTag, null);
                } else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsVanStockJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            Loggable.d(res[0][1]);
                            if (res[0][1].contains("Success")) {
                                if (logFile != null) {
                                    logFile.generateHeadLineLog(Constants.InsVanStockTag);
                                    logFile.generateKeyValueLog("Response", res[0][1]);
                                }
                                finish();
                            } else {

                                if (logFile != null) {
                                    logFile.generateHeadLineLog(Constants.InsVanStockTag);
                                    logFile.generateKeyValueLog("Response", res[0][2]);
                                }
                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                            }
                        }
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                break;
            }

            case Constants.ApprovalLoadTransferGoodTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    //masterdatanotification( String.valueOf(supplementary));
                    progressBar.dismiss();

                } else {
                    progressBar.dismiss();
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.ApprovalLoadTransferGoodJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                ArrayList<LoadOutBadDetailsDataModel> Dmodel = new ArrayList<>();
                                for (int i = 0; i < itemList.size(); i++) {
                                    if (!itemList.get(i).getOffloadHQty().equals("0") || !itemList.get(i).getOffloadLQty().equals("0")) {
                                        LoadOutBadDetailsDataModel list = new LoadOutBadDetailsDataModel();
                                        list.setLoad_out_header_id(res[0][2]);
                                        list.setItem_id(itemList.get(i).getItem_id());

                                        list.setCurr_stk_case_qty(itemList.get(i).getCurntStkQtyH());
                                        list.setCurr_stk_case_uom(itemList.get(i).getCurntStkUomH());
                                        list.setCurr_stk_piece_qty(itemList.get(i).getCurntStkQtyL());
                                        list.setCurr_stk_piece_uom(itemList.get(i).getCurntStkUomL());

                                        list.setAdj_case_qty("0");
                                        list.setAdj_case_uom("0");
                                        list.setAdj_piece_qty("0");
                                        list.setAdj_piece_uom("0");

                                        list.setOffload_case_qty(itemList.get(i).getOffloadHQty());
                                        list.setOffload_case_uom(itemList.get(i).getOffloadUomH());
                                        list.setOffload_piece_qty(itemList.get(i).getOffloadLQty());
                                        list.setOffload_piece_uom(itemList.get(i).getOffloadUomL());

                                        list.setBal_stk_case_qty(itemList.get(i).getBalVanHQty());
                                        list.setBal_stk_case_uom(itemList.get(i).getBalVanUomH());
                                        list.setBal_stk_piece_qty(itemList.get(i).getBalVanLQty());
                                        list.setBal_stk_piece_uom(itemList.get(i).getBalVanUomL());

                                        Dmodel.add(list);
                                    }

                                }

                                int id1 = TempLoadTransferTableAdapter.insertAllLoadOutBadItemDetails(Dmodel);


                                ItemApprovalStatusTableAdapter.deleteApprovalTable();
                                Intent intent = new Intent(this, LTApprovalNewActivity.class);

                                intent.putExtra("TransID", res[0][2]);
                                intent.putExtra("transId", res[0][2]);
                                intent.putExtra("transactionNo", res[0][3]);
                                intent.putExtra("createdDate", res[0][4]);
                                intent.putExtra("isPage", "Approvel");
                                intent.putExtra("type", "Bad");

                                startActivity(intent);
                                finish();
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), res[0][1],
                                        "OK", "", "returnApproval", "");
                            }

                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Load transfer approval request php : " + Constants.ApprovalLoadTransferGoodPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }

                break;
            }
            default:
                break;
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.InsLoadTransferGoodTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsLoadTransferGoodPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }

                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
            case Constants.InsVanStockTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsVanStockPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }

                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
            case Constants.ApprovalLoadTransferGoodTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.ApprovalLoadTransferGoodPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }

                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
        }
    }

    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {

                    }
                }
            }
        }

        return returnArray;
    }
    private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {

                    }
                }
            }
        }

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0 ) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {

                    }
                }
            }
        }

        return returnArray;
    }
    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0 ) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {

                    }
                }
            }
        }

        return returnArray;
    }

    public void saveToDB(){
        try{
            boolean shouldFinish = false;
            android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(getApplicationContext()).getWritableDatabase();
            dbOuter.beginTransaction();
        try
        {
        int stkupdate=0;
        for (int i = 0; i < itemList.size(); i++) {
            if(!itemList.get(i).getOffloadHQty().equals("0") ||  !itemList.get(i).getOffloadLQty().equals("0"))
            {
                if (itemList.get(i).getWeighingItem().equals("Y")) {

                    double offloadqty = (Double.parseDouble(itemList.get(i).getOffloadHQty()) *
                            Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpcLoad(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getOffloadUomH()))) +
                            (Double.parseDouble(itemList.get(i).getOffloadLQty()) *
                                    Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpcLoad(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getOffloadUomL())));
                    BadStockTableAdapter.updateoffloadqty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), offloadqty);
                    BadStockTableAdapter.updateStockQty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), offloadqty);
                }
                else{
                    int offloadqty = (Integer.parseInt(itemList.get(i).getOffloadHQty()) *
                            Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpcLoad(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getOffloadUomH()))) +
                            (Integer.parseInt(itemList.get(i).getOffloadLQty()) *
                                    Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpcLoad(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getOffloadUomL())));
                    BadStockTableAdapter.updateoffloadqty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), offloadqty);
                    BadStockTableAdapter.updateStockQty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), offloadqty);
                }
                    ArrayList<LoadTransferBRBatchDataModel> model = LoadTransferBRBatchTableAdapter.getAllBatchDataLoad(dbOuter,itemList.get(i).getItem_id());

                    for (int j = 0; j < model.size(); j++) {
                        BadStockBatchTableAdapter.update_Batch_qty(dbOuter,(model.get(j).getItem_id()), model.get(j).getVan_stk_qty(), model.get(j).getBatch_no());
                    }

                stkupdate=1;
            }
        }
        if(stkupdate==1) {
            String sig="",comm="";
            if(LoginSharedPref.getEnableLoadtransferSign().equals("Y")) {
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                SignImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray2 = stream.toByteArray();
                SignImageBitmap = null;
                String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                sig=encoded2;
                comm=comment1;

            }
            else
            {
                sig=null;
                comm="";
            }
            int pkey = LoadOutBadHeaderTableAdapter.insertAllLoadOutBadHeaderDetails(dbOuter,"N","LT",headerId,sig,comm);
            if (pkey > 0) {
                ArrayList<LoadOutBadDetailsDataModel> Dmodel = new ArrayList<>();
                for (int i = 0; i < itemList.size(); i++) {
                    if(!itemList.get(i).getOffloadHQty().equals("0") ||  !itemList.get(i).getOffloadLQty().equals("0"))
                    {
                        LoadOutBadDetailsDataModel list = new LoadOutBadDetailsDataModel();
                        list.setLoad_out_header_id(String.valueOf(pkey));
                        list.setItem_id(itemList.get(i).getItem_id());

                        list.setCurr_stk_case_qty(itemList.get(i).getCurntStkQtyH());
                        list.setCurr_stk_case_uom(itemList.get(i).getCurntStkUomH());
                        list.setCurr_stk_piece_qty(itemList.get(i).getCurntStkQtyL());
                        list.setCurr_stk_piece_uom(itemList.get(i).getCurntStkUomL());

                        list.setAdj_case_qty("0");
                        list.setAdj_case_uom("0");
                        list.setAdj_piece_qty("0");
                        list.setAdj_piece_uom("0");

                        list.setOffload_case_qty(itemList.get(i).getOffloadHQty());
                        list.setOffload_case_uom(itemList.get(i).getOffloadUomH());
                        list.setOffload_piece_qty(itemList.get(i).getOffloadLQty());
                        list.setOffload_piece_uom(itemList.get(i).getOffloadUomL());

                        list.setBal_stk_case_qty(itemList.get(i).getBalVanHQty());
                        list.setBal_stk_case_uom(itemList.get(i).getBalVanUomH());
                        list.setBal_stk_piece_qty(itemList.get(i).getBalVanLQty());
                        list.setBal_stk_piece_uom(itemList.get(i).getBalVanUomL());

                        Dmodel.add(list);
                    }

                }

                int id1= LoadOutBadDetailsTableAdapter.insertAllLoadOutBadItemDetails(dbOuter,Dmodel);
                ArrayList<LoadTransferBRBatchDataModel> model = LoadTransferBRBatchTableAdapter.getAllBatchDataLoad(dbOuter);
                LoadTransferBRDetailBatchTableTempAdapter.insertAllDetailsData(dbOuter,model,pkey);

            }
//            CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
//            if (statusnew.isConnected() != null) {
//                insertVanStockPhp();
//            }
        }
            dbOuter.setTransactionSuccessful();
            shouldFinish = true;

        }
        catch (Exception e) {
            e.printStackTrace();
            if (logFile != null) {
                logFile.generateHeadLineLog("Transaction failed: " + e.getLocalizedMessage());
            }
        } finally {
            if (dbOuter.inTransaction()) {
                dbOuter.endTransaction();
            }
        }
            if (shouldFinish) {
                CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
                if (statusnew.isConnected() != null) {
                    insertVanStockPhp();
                }
            }else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.try_again), getResources().getString(R.string.ok), "", "","");
            }

        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok), "", "","");

        }

    }




    public void insertVanStockPhp() {



try{
        progressBar.setCancelable(false);
        progressBar.setTitle(getResources().getString(R.string.Please_wait));
        progressBar.setDescription(getResources().getString(R.string.Sync_VanStock));

        if (!progressBar.isShowing()) {
            progressBar.show();
        }



        if (logFile != null) {
            logFile.generateHeadLineLog(Constants.InsVanStockTag);
            logFile.generateKeyValueLog("vsn_udpID", StartEndDayProcessSharedPref.getUdpId());
            logFile.generateKeyValueLog("XMLdata", getVanStockItemsJson());
            logFile.generateKeyValueLog("vsn_rotID", LoginSharedPref.getRouteId());

        }
        //Log.d("status", getStatus());
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.InsVanStockPHP)
                .setTag(Constants.InsVanStockTag)
                .setKeys(Constants.InsVanStockRequestKeys)
                .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getVanStockItemsJson(), LoginSharedPref.getRouteId(), getString(R.string.datakey),getVanStockBatchJson(),LoginSharedPref.getRotCompanyCode()})
                .setListener(this)
                .setLogfile(true)
                .start();
} catch (Exception ex) {
    ex.printStackTrace();
    StackTraceElement element = ex.getStackTrace()[0];
    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
    String fullMessage = String.valueOf(ex) + "\n" + location;
    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
}

    }

    private String getVanStockBatchJson() {
        String type;
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        HashSet<String> uniqueBatches = new HashSet<>(); // To store unique batch codes

        for (int i = 0; i < vanStock_list.size(); i++) {
            type = vanStock_list.get(i).getItemType();
            ArrayList<BatchArrayList> vanStockList = StockBatchTableAdapter.getAllItemsGRBR(type);

            for (int j = 0; j < vanStockList.size(); j++) {
                BatchArrayList batch = vanStockList.get(j);
                String uniqueKey = batch.getBatch_Code() + batch.getBatch_Date() + batch.getItemId() + batch.getLiQty();

                // Only add the batch if it hasn't been added before
                if (!uniqueBatches.contains(uniqueKey)) {
                    uniqueBatches.add(uniqueKey);
                    obj = new JSONObject();
                    try {
                        obj.put("vsb_Code", batch.getBatch_Code());
                        obj.put("vsb_Qty", batch.getLiQty());
                        obj.put("vsb_prd_ID", batch.getItemId());
                        obj.put("vsb_Date", batch.getBatch_Date());
                        obj.put("baseUom", batch.getBatch_Uom());
                        obj.put("vsn_Type", batch.getType());
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jsonArray.put(obj);
                }
            }
        }

        Loggable.d("LoadInBatchJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);
    }

    private String getVanStockItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        vanStock_list= StockTableAdapter.getAllItemsGRBR();
        for (int i = 0; i < vanStock_list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("vsn_prd_ID", vanStock_list.get(i).getItem_id());
                obj.put("vsn_Qty", vanStock_list.get(i).getQuantity());
                obj.put("vsn_Type", vanStock_list.get(i).getItemType());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

    @Override
    public void OpenPopup(int pos, int index) {
        if (isPage.equals("addNew")) {
            FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
            Fragment prev = getSupportFragmentManager().findFragmentByTag("loadTransfer");
            if (prev != null) {
                ft.remove(prev);
            }
            ft.addToBackStack(null);
            loadTransferGdFragment = new LoadTransferGdNewFragment();
            Bundle bundle = new Bundle();
            bundle.putString("itemId", itemList.get(index).getItem_id());
            bundle.putString("itemCode", itemList.get(index).getItemCode());
            bundle.putString("itemName", itemList.get(index).getItemName());
            bundle.putString("curntUomH", itemList.get(index).getCurntStkUomH());
            bundle.putString("curntUomL", itemList.get(index).getCurntStkUomL());
            bundle.putString("curntUomHQty", itemList.get(index).getCurntStkQtyH());
            bundle.putString("curntUomLQty", itemList.get(index).getCurntStkQtyL());
            bundle.putString("currentTotal", itemList.get(index).getTotalQty());
            bundle.putString("offloadUomH", itemList.get(index).getOffloadUomH());
            bundle.putString("offloadUomL", itemList.get(index).getOffloadUomL());
            bundle.putString("offloadHQty", itemList.get(index).getOffloadHQty());
            bundle.putString("offloadLQty", itemList.get(index).getOffloadLQty());
            bundle.putString("ExpVanStkUomH", itemList.get(index).getBalVanUomH());
            bundle.putString("ExpVanStkUomL", itemList.get(index).getBalVanUomL());
            bundle.putString("ExpVanStkHQty", itemList.get(index).getBalVanHQty());
            bundle.putString("ExpVanStkLQty", itemList.get(index).getBalVanLQty());
            bundle.putString("isWeighing", itemList.get(index).getWeighingItem());
            bundle.putString("index", String.valueOf(index));
            bundle.putString("pos", String.valueOf(pos));
            loadTransferGdFragment.setArguments(bundle);
            loadTransferGdFragment.show(getSupportFragmentManager(), "loadTransfer");

        }
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        // Define TAG for logging
        final String TAG = "LoadTransferActivity";

        if (requestCode == 1) {
            if (resultCode == RESULT_OK) {
                String Huom, HuomVal, Luom, LuomVal, AdjHuom, AdjHuomVal, AdjLuom, AdjLuomVal, reasonId,ItemId;
                String Index, pos;
                Huom = data.getStringExtra("Huom");
                HuomVal = data.getStringExtra("HuomVal");
                Luom = data.getStringExtra("Luom");
                LuomVal = data.getStringExtra("LuomVal");
                AdjHuom = data.getStringExtra("AdjHuom");
                AdjHuomVal = data.getStringExtra("AdjHuomVal");
                AdjLuom = data.getStringExtra("AdjLuom");
                AdjLuomVal = data.getStringExtra("AdjLuomVal");
                ItemId = data.getStringExtra("ItemId");
                Index = data.getStringExtra("Index");
                pos = data.getStringExtra("pos");


                int indexValue = Integer.parseInt(Index);
                confirmData(AdjHuom, AdjLuom, AdjHuomVal, AdjLuomVal, Huom, Luom, HuomVal, LuomVal, indexValue,ItemId);
            }
        }
    }


    private void confirmData(String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, int index,String ItemId) {
       try{
        itemList.get(index).setOffloadUomH(adjHUom);
        itemList.get(index).setOffloadUomL(adjLUom);
        itemList.get(index).setOffloadHQty(String.valueOf(adjHQty));
        itemList.get(index).setOffloadLQty(String.valueOf(adjLQty));

        itemList.get(index).setBalVanUomH(LoadInHUom);
        itemList.get(index).setBalVanUomL(LoadInLUom);
        itemList.get(index).setBalVanHQty(LoadInHQty);
        itemList.get(index).setBalVanLQty(LoadInLQty);

        loadTransferAdapter.notifyDataSetChanged();
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }

    @Override
    public void Confirm(String offloadUomH, String offloadUomL, String offloadHQty, String offloadLQty, String ExpVanStkUomH, String ExpVanStkUomL, String ExpVanStkHQty, String ExpVanStkLQty, int pos, int index) {
        itemList.get(index).setOffloadUomH(offloadUomH);
        itemList.get(index).setOffloadUomL(offloadUomL);
        itemList.get(index).setOffloadHQty(offloadHQty);
        itemList.get(index).setOffloadLQty(offloadLQty);
        itemList.get(index).setBalVanUomH(ExpVanStkUomH);
        itemList.get(index).setBalVanUomL(ExpVanStkUomL);
        itemList.get(index).setBalVanHQty(ExpVanStkHQty);
        itemList.get(index).setBalVanLQty(ExpVanStkLQty);
        loadTransferAdapter.notifyItemChanged(pos);
    }

    @Override
    public void LoadTransferBDConfirm(String comment, Bitmap img) {
        progressBar.setCancelable(false);
        progressBar.show();
        insertLoadOutCall(comment,img);
    }
}
