package com.product.sfa.inventory.loadRequest.loadrequestdetail.lditemlisting;

import static android.view.View.GONE;
import static com.product.sfa.utils.MyApplication.URL;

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

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.inventory.loadRequest.LoadRequestNew.LoadRequestNewActivity;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.loadRequestDetailNew.ConfirmLoadDialogNewFragment;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.LoadRequestDetailDataModel;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.loadRequestDetailNew.LoadRequestFragmentNew;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.LoadRequestListener;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.LoadRequestTempListener;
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
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.LoadRequestDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadRequestHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempLoadRequestDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;

public class NewLoadRequestItemViewActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack, LoadRequestListener, LoadRequestTempListener {

    LanguageManager languageManager;
    ImageView ivBack, ivClear, ivSearch,ivmenu,ivcalender;
    ImageView  ivDot,ivFilter;
    RelativeLayout rl_title, rlBack,rlFilterDetail,rlFilter,rlClear;
    View albView,footerWidget;
    EditText etSearch;
    TextView tvActivityTitle, tvNoData,tvTotalItemCount;
    Handler handler = new Handler();
    ProgressBar progressBar;
    String id,isPage,HeaderId,headerNmeber,Id,datenew="",commentnew="";
    SpinnerAdapter categoryAdapter, subCatAdapter,spinnerBrandAdapter;
    private ArrayList<LoadRequestDetailDataModel> loadRequestDetailDataModels = new ArrayList<>();
    private NewLoadRequestItemListingAdapter ahLoadRequestDetailAdapter;
    private RecyclerView rvLoadDetailList;
    private LogFile logFile;

    private Spinner categorySpinner, subCatSpinner,spBrand;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    ArrayList<SpinnerDataModel> spinnerBrandList;
    Button btn_go_back,btn_confirm;
    String filter = "N";
    LinearLayout ll_cancel,liFilter,ll_reject_confirm_loadrequest_details,ll_goback_confirm_loadrequest_details,ll_sync_loadirequest_details;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
//        try{
        LoadRequestDetailTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        BrandTableAdapter.init(this);
        TempLoadRequestDetailTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_load_request_item_view_new);
            getIntentValues();
            cast();
        initValuesToViews();
        initCustomerRecyclerView();
        getLoadRequestDetail("","","","");

        setCategorySpinner();
        setSpinner();
        listeners();

        if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (ahLoadRequestDetailAdapter != null) {
            getLoadRequestDetail("", "", "", "");
        }
//        getLoadRequestDetail("","","","");
    }

    @Override
    public void onBackPressed() {
        finish();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("isPage")) {
            isPage = getIntent().getStringExtra("isPage");
            headerNmeber = getIntent().getStringExtra("headerNmeber");
            Id = getIntent().getStringExtra("Id");
        }else{
            throw new RuntimeException("No customerID has been send via intent");
        }
    }

    public void getLoadRequestDetail(String catId, String subCatId,String brdIdId,String prdName) {
        loadRequestDetailDataModels.clear();

        String query = "";
        if(brdIdId.equals("")){
            brdIdId = "0";
        }
        if (subCatId.equals("")) {
            subCatId = "0";
        }
        if (catId.equals("")) {
            catId = "0";
        }

        if (!prdName.equals("")) {

            if(query.equals("")) {
                query = query + " (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
            }else {
                query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
            }
        }
        if (!catId.equals("0")) {
            if(query.equals("")) {
                query = query + " a.prd_cat_id = " + catId;
            }else {
                query = query + " and a.prd_cat_id = " + catId;

            }
        }
        if (Integer.parseInt(subCatId) > 0) {
            if(query.equals("")) {
                query = query + " a.prd_sct_id = " + subCatId;
            }else {
                query = query + " and a.prd_sct_id = " + subCatId;
            }
        }

        if (Integer.parseInt(brdIdId) > 0) {
            if(query.equals("")) {
                query = query + " a.prd_brd_id = " + brdIdId;
            }else {
                query = query + " and a.prd_brd_id = " + brdIdId;
            }

        }
        if(catId.equals("0")&&subCatId.equals("0")&&brdIdId.equals("0")){
            ivDot.setVisibility(View.GONE);
        }
        else{
            ivDot.setVisibility(View.VISIBLE);
        }

        ArrayList<LoadRequestDetailDataModel> list = new ArrayList<>();
        list = TempLoadRequestDetailTableAdapter.getNewItemDetails(query);
        for (int i = 0; i < list.size(); i++) {
            LoadRequestDetailDataModel model = new LoadRequestDetailDataModel();
            if (languageManager.getLang().equals("en")) {
                model.setItemName(list.get(i).getItemName());
            } else {
                model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItemId()));
            }
            model.setItemCode(list.get(i).getItemCode());
            model.setCaseQty(list.get(i).getCaseQty());
            model.setPieceQty(list.get(i).getPieceQty());
            model.setItemId(list.get(i).getItemId());
            model.setCatId(list.get(i).getCatId());
            model.setSubCatId(list.get(i).getSubCatId());
            model.setPrd_brd_id(list.get(i).getPrd_brd_id());
            model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getItemId()));

            if(list.get(i).getL_uom_id() == null) {
                model.setSelectedHigherUom(list.get(i).getH_uom_id());
                model.setSelectedLowerUom(list.get(i).getH_uom_id());
            }else {
                model.setSelectedHigherUom(list.get(i).getH_uom_id());
                model.setSelectedLowerUom(list.get(i).getL_uom_id());
            }

            loadRequestDetailDataModels.add(model);
        }
        ahLoadRequestDetailAdapter.notifyDataSetChanged();

        tvTotalItemCount.setText(String.valueOf(loadRequestDetailDataModels.size()));

    }

    private void setCategorySpinner() {
        try{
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

        categoryAdapter = new SpinnerAdapter(NewLoadRequestItemViewActivity.this, categoryList);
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

        subCatAdapter = new SpinnerAdapter(NewLoadRequestItemViewActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }

    private void setSpinner() {
        spinnerBrandList = new ArrayList<>();
        ArrayList<BrandDataModel> brandList = new ArrayList<>(BrandTableAdapter.getAllBrandsForLoadrequest());

        SpinnerDataModel model1 = new SpinnerDataModel();
        model1.setId("0");
        model1.setName(getString(R.string.Brand));
        spinnerBrandList.add(model1);

        for (int i = 0; i < brandList.size(); i++) {
            SpinnerDataModel model2 = new SpinnerDataModel();
            model2.setId(brandList.get(i).getBrd_id());
            if(languageManager.getLang().equals("en")){
                model2.setName(brandList.get(i).getBrd_name());}
            else {
                model2.setName(brandList.get(i).getBrd_name_arabic());}
            spinnerBrandList.add(model2);
        }
        spinnerBrandAdapter = new SpinnerAdapter(NewLoadRequestItemViewActivity.this, spinnerBrandList);
        spBrand.setAdapter(spinnerBrandAdapter);
    }


    private void cast() {
//        try{
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search_load_request_detail);
        etSearch = findViewById(R.id.et_search_load_request_detail);
        ivClear = findViewById(R.id.iv_clear_load_request_detail);
        tvNoData = findViewById(R.id.tv_nodata_load_request_detail);
        ivDot = findViewById(R.id.iv_greendot_load_request_details);
        ivFilter = findViewById(R.id.iv_filter_load_request_details);

        rl_title = albView.findViewById(R.id.rl_title);
        liFilter = findViewById(R.id.ll_dropdown);
        languageManager = new LanguageManager(this);

        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        spBrand = findViewById(R.id.sp_additem_brand);
        tvTotalItemCount = findViewById(R.id.tv_item_count);

        rlClear = findViewById(R.id.rl_clear);
            footerWidget = findViewById(R.id.footerLayout);
            btn_go_back = footerWidget.findViewById(R.id.btn_go_back_loadreq_details);
            btn_confirm = footerWidget.findViewById(R.id.btn_done_loadreq_details);
        ll_reject_confirm_loadrequest_details = footerWidget.findViewById(R.id.ll_reject_confirm_loadrequest_details);
        ll_goback_confirm_loadrequest_details = footerWidget.findViewById(R.id.ll_goback_confirm_loadrequest_details);
        ll_sync_loadirequest_details = footerWidget.findViewById(R.id.ll_sync_loadirequest_details);
        rlFilterDetail = findViewById(R.id.rl_filtering_section);
        ll_cancel = findViewById(R.id.ll_cancel);
        rlFilter = findViewById(R.id.rl_filter);

        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.rl_load_request_detail_history));
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.load_request_summary));
//        ivcalender.setVisibility(View.GONE);
//        ivmenu.setVisibility(View.GONE);
        ll_goback_confirm_loadrequest_details.setVisibility(View.VISIBLE);
        ll_reject_confirm_loadrequest_details.setVisibility(View.GONE);
        ll_sync_loadirequest_details.setVisibility(View.GONE);
        if (etSearch.getText().length() > 0) {
            rlClear.setVisibility(View.VISIBLE);
//            rlFilter.setVisibility(GONE);
        } else {
            rlClear.setVisibility(View.INVISIBLE);
//            rlFilter.setVisibility(View.VISIBLE);
        }
    }

    private void initCustomerRecyclerView() {
        try{
            rvLoadDetailList = findViewById(R.id.rv_items_load_request_details);
            setCustomerLayoutManager();
        ahLoadRequestDetailAdapter = new NewLoadRequestItemListingAdapter(this, loadRequestDetailDataModels);
        rvLoadDetailList.setAdapter(ahLoadRequestDetailAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void setCustomerLayoutManager() {
        rvLoadDetailList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData() {
        loadRequestDetailDataModels.clear();
        ahLoadRequestDetailAdapter.notifyDataSetChanged();
    }

    private void listeners() {
//        try{
        rlBack.setOnClickListener(view -> {
//            finish();
                Intent intent = new Intent("backfromItemView");
                sendBroadcast(intent);
                finish();
        });
        btn_go_back.setOnClickListener(view -> {
                Intent intent = new Intent("backfromItemView");
                sendBroadcast(intent);
                finish();
        });
        btn_confirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Intent intent = new Intent("backfromItemView");
//                sendBroadcast(intent);
//                finish();
                showAlertDialog("", getResources().getString(R.string.do_u_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "confirm", null);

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
            getLoadRequestDetail("0", "0","0","0");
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
                    rlClear.setVisibility(View.VISIBLE);
                } else {
                    rlClear.setVisibility(View.INVISIBLE);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (etSearch.getText().length() > 0) {
                    rlClear.setVisibility(View.VISIBLE);
                    getLoadRequestDetail("","","",etSearch.getText().toString());
                } else {
                    getLoadRequestDetail("","","",etSearch.getText().toString());
                    rlClear.setVisibility(View.INVISIBLE);
                }
            }

        });
        rlClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        ll_cancel.setOnClickListener(view -> {
            etSearch.setText("");
            categoryList.clear();
            subCatList.clear();
            spinnerBrandList.clear();
            setCategorySpinner();
            setSpinner();
            filter = "N";
            getLoadRequestDetail("", "","","");

        });
        ivFilter.setOnClickListener(v -> {
            if(filter.equals("N")) {
                filter = "Y";
                liFilter.setVisibility(View.VISIBLE);
                rlFilterDetail.setVisibility(View.VISIBLE);
//                ll_cancel.setVisibility(View.VISIBLE);
            }else {
                filter = "N";
                liFilter.setVisibility(View.GONE);
//                ll_cancel.setVisibility(View.GONE);
                rlFilterDetail.setVisibility(View.GONE);

            }

        });

        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                setsubCatSpinner();
                getLoadRequestDetail(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "",spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(),etSearch.getText().toString());
//                spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "",spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                getLoadRequestDetail(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(),etSearch.getText().toString());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        spBrand.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                getLoadRequestDetail(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId(),etSearch.getText().toString());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }
    }
    private void spinnerFilter(String catId, String subCatId,String brdId) {
        ArrayList<LoadRequestDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < loadRequestDetailDataModels.size(); i++) {
            LoadRequestDetailDataModel model = loadRequestDetailDataModels.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0")) && brdId.equals("0")) {
                list.add(model);
            }else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
                if (catId.equals(model.getCatId())) {
                    list.add(model);
                }
            }else if(catId.equals("0") && (subCatId.equals("") || subCatId.equals("0")) && !(brdId.equals("0"))){
                if (brdId.equals(model.getPrd_brd_id())) {
                    list.add(model);
                }
            }
            else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0")) && !(brdId.equals("0"))){
                if (catId.equals(model.getCatId()) && brdId.equals(model.getPrd_brd_id())) {
                    list.add(model);
                }
            }
            else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")) && brdId.equals("0"))) {
                if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatId()) && brdId.equals(model.getPrd_brd_id())) {
                    list.add(model);
                }
            }
        }
        ahLoadRequestDetailAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
    }

    public ArrayList<LoadRequestDetailDataModel> filter(String searchKey) {
        ArrayList<LoadRequestDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < loadRequestDetailDataModels.size(); i++) {
            LoadRequestDetailDataModel model = loadRequestDetailDataModels.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) || model.getItemCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
         if(String.valueOf(tag).equals("confirm")){

             ConfirmLoadDialogNewFragment confirmDialog = new ConfirmLoadDialogNewFragment();
            Bundle bundle = new Bundle();
            bundle.putString("isPage", isPage);
            bundle.putString("headernumber", HeaderId);
            confirmDialog.setArguments(bundle);
            confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");


        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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
    public void SaveData(String Comment, String isPage, String date) {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                if(isPage.equals("draft")){
                    headerNmeber = headerNmeber;
                }else {
                    headerNmeber = "LR" + LoginSharedPref.getRouteCode()  + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
                }

                insertLoadRequestCall(Comment,date);
            } else {

                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "Constants.InsLoadRequestTag", null);

            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    public void insertLoadRequestCall(String comment,String date) {
        try{
            commentnew=comment;
            datenew=date;

            DateTimeModel model2 = new DateTimeModel();
            model2.setValue(date);
            model2.setFromFormat(DateTimeModel.DD_MM_YYY);
            model2.setToFormat(DateTimeModel.YYYYMMDD);
            String reqdate = DateTimeUtils.parseTwoDateFormats(model2);


            if(logFile != null){
                logFile.generateHeadLineLog(Constants.InsLoadRequestTag);
            }
            String userID = LoginSharedPref.getUsrId();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.InsLoadRequestPHP)
                    .setTag(Constants.InsLoadRequestTag)
                    .setKeys(Constants.InsLoadRequestRequestKeys)
                    .setValues(new String[]{headerNmeber,userID,StartEndDayProcessSharedPref.getUdpId(),getLoadRequestJson(),LoginSharedPref.getRouteId(),reqdate,commentnew,getString(R.string.datakey),LoginSharedPref.getRotCompanyCode()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private String getLoadRequestJson(){
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        DecimalFormat df = new DecimalFormat("0.00", new DecimalFormatSymbols(Locale.US));
        df.setGroupingUsed(false);
        try {
            loadRequestDetailDataModels = TempLoadRequestDetailTableAdapter.getNewLoadReqDetailsToSave();
            for (int i = 0; i < loadRequestDetailDataModels.size(); i++) {

                if (!loadRequestDetailDataModels.get(i).getCaseQty().equals("0") || !loadRequestDetailDataModels.get(i).getPieceQty().equals("0")
                        || !loadRequestDetailDataModels.get(i).getCurrentHqty().equals("0") || !loadRequestDetailDataModels.get(i).getCurrentLqty().equals("0")) {
                    obj = new JSONObject();
                    try {
                        double totalQty = ((Double.parseDouble(loadRequestDetailDataModels.get(i).getCaseQty()) * Integer.parseInt(loadRequestDetailDataModels.get(i).getHigherUpc())) + (Double.parseDouble(loadRequestDetailDataModels.get(i).getPieceQty()) * Integer.parseInt(loadRequestDetailDataModels.get(i).getLowerUpc())))
                                + ((Double.parseDouble(loadRequestDetailDataModels.get(i).getCurrentHqty()) * Integer.parseInt(loadRequestDetailDataModels.get(i).getCurrentHupc())) + (Double.parseDouble(loadRequestDetailDataModels.get(i).getCurrentLqty()) * Integer.parseInt(loadRequestDetailDataModels.get(i).getCurrentLupc())));
                        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(loadRequestDetailDataModels.get(i).getItemId()));

                        obj.put("prdID", loadRequestDetailDataModels.get(i).getItemId());
                        obj.put("lrd_HQty", loadRequestDetailDataModels.get(i).getCaseQty());
                        obj.put("lrd_LQty", loadRequestDetailDataModels.get(i).getPieceQty());
                        obj.put("lrd_apv_HQty", "");
                        obj.put("lrd_apv_LQty", "");
//                        obj.put("totalQty", String.valueOf(totalQty));
                        obj.put("totalQty", df.format(totalQty));

                        obj.put("apv_totalQty", "");
                        obj.put("lrd_HUOM", loadRequestDetailDataModels.get(i).getSelectedHigherUom());
                        obj.put("lrd_LUOM", loadRequestDetailDataModels.get(i).getSelectedLowerUom());
                        obj.put("HigherPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(loadRequestDetailDataModels.get(i).getItemId(), loadRequestDetailDataModels.get(i).getSelectedHigherUom()));
                        obj.put("LowerPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(loadRequestDetailDataModels.get(i).getItemId(), loadRequestDetailDataModels.get(i).getSelectedLowerUom()));

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jsonArray.put(obj);
                }
            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
        return String.valueOf(jsonArray);

    }


    @Override
    public void OpenPopup(int pos, int index) {

        try {
            LoadRequestFragmentNew dialog = new LoadRequestFragmentNew();
            Bundle bundle = new Bundle();
            bundle.putString("ItemCode", loadRequestDetailDataModels.get(pos).getItemCode());
            bundle.putString("ItemID", loadRequestDetailDataModels.get(pos).getItemId());
            bundle.putString("ItemName", loadRequestDetailDataModels.get(pos).getItemName());
            bundle.putString("trnOutHQty", loadRequestDetailDataModels.get(pos).getCaseQty());
            bundle.putString("trnOutLQty", loadRequestDetailDataModels.get(pos).getPieceQty());
            bundle.putString("trnOutHUom", loadRequestDetailDataModels.get(pos).getSelectedHigherUom());
            bundle.putString("trnOutLUom", loadRequestDetailDataModels.get(pos).getSelectedLowerUom());
            bundle.putString("weighingItem", loadRequestDetailDataModels.get(pos).getWeighingItem());

            bundle.putString("index", String.valueOf(index));
            bundle.putString("pos", String.valueOf(pos));
            dialog.setArguments(bundle);
            dialog.show(getSupportFragmentManager(), "AddItemDetail");

        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void confirm(String tranHUom, String tranLUom, String tranHQty, String tranLQty, int pos, int index, String TotQty, String ItemID) {
        try {
            loadRequestDetailDataModels.get(pos).setCaseQty(tranHQty);
            loadRequestDetailDataModels.get(pos).setPieceQty(tranLQty);
            loadRequestDetailDataModels.get(pos).setOdd_TotalQty(TotQty);
            loadRequestDetailDataModels.get(pos).setSelectedHigherUom(tranHUom);
            loadRequestDetailDataModels.get(pos).setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(ItemID, tranHUom));
            loadRequestDetailDataModels.get(pos).setSelectedLowerUom(tranLUom);
            loadRequestDetailDataModels.get(pos).setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(ItemID, tranLUom));
            loadRequestDetailDataModels.get(pos).sethUomName(ItemsUOMTableAdapter.getSingleUomName(tranHUom));
            loadRequestDetailDataModels.get(pos).setlUomName(ItemsUOMTableAdapter.getSingleUomName(tranLUom));
            ahLoadRequestDetailAdapter.notifyItemChanged(pos);
            ahLoadRequestDetailAdapter.notifyDataSetChanged();

            PlusPressed(pos);
            ahLoadRequestDetailAdapter.notifyDataSetChanged();
            ahLoadRequestDetailAdapter.notifyItemChanged(pos);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }
    @Override
    public void PlusPressed(int pos) {
        try {
            int itemExist = TempLoadRequestDetailTableAdapter.IsItemExistsInDb(loadRequestDetailDataModels.get(pos).getItemId());

            if (itemExist > 0) {

                TempLoadRequestDetailTableAdapter.insertAllLoadRequestDetail(loadRequestDetailDataModels.get(pos));
            } else if (!(loadRequestDetailDataModels.get(pos).getCaseQty().equals("0") && loadRequestDetailDataModels.get(pos).getPieceQty().equals("0"))
                    || !(loadRequestDetailDataModels.get(pos).getCurrentHqty().equals("0") && loadRequestDetailDataModels.get(pos).getCurrentLqty().equals("0"))) {
                TempLoadRequestDetailTableAdapter.insertAllLoadRequestDetail(loadRequestDetailDataModels.get(pos));

            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void PlusPressedDouble(int pos) {
        try {
            int itemExist = TempLoadRequestDetailTableAdapter.IsItemExistsInDb(loadRequestDetailDataModels.get(pos).getItemId());

            // for (int i = 0; i < loadRequestList.size(); i++) {
            if (itemExist > 0) {

                TempLoadRequestDetailTableAdapter.insertAllLoadRequestDetail(loadRequestDetailDataModels.get(pos));
            } else if (!(loadRequestDetailDataModels.get(pos).getCaseQty().equals("0") && loadRequestDetailDataModels.get(pos).getPieceQty().equals("0"))
                    || !(loadRequestDetailDataModels.get(pos).getCurrentHqty().equals("0") && loadRequestDetailDataModels.get(pos).getCurrentLqty().equals("0"))) {
                TempLoadRequestDetailTableAdapter.insertAllLoadRequestDetail(loadRequestDetailDataModels.get(pos));

            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        try{
            switch (String.valueOf(tag)) {
                case Constants.InsLoadRequestTag:
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        if(logFile != null){
                            logFile.generateHeadLineLog(Constants.InsLoadRequestTag);
                            logFile.generateKeyValueLog("Response", response);
                        }
                        showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                                getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadRequestTag, null);
                    } else {
                        try {
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsLoadRequestJson, Constants.JSON_ARRAY_RESULT);
                            if (res.length > 0) {
                                Loggable.d(res[0][1]);
                                if (res[0][1].contains("Success")) {
                                    if (logFile != null) {
                                        logFile.generateHeadLineLog(Constants.InsLoadRequestTag);
                                        logFile.generateKeyValueLog("Response", res[0][1]);
                                    }
                                    if (isPage.equals("addNew")) {
                                        saveToDb("c");
                                    } else if (isPage.equals("draft")) {
                                        UpdateToDb(Id, "c");
                                    } else if (isPage.equals("recent")) {
                                        saveToDb("c");
                                    } else if (isPage.equals("suggested")) {
                                        saveToDb("c");
                                    }

//                                    finish();
                                    // 3️⃣ Go back to LoadRequestActivity
                                    Intent intent = new Intent(this, LoadRequestNewActivity.class);
                                    intent.addFlags(
                                            Intent.FLAG_ACTIVITY_CLEAR_TOP |
                                                    Intent.FLAG_ACTIVITY_NEW_TASK
                                    );


                                    startActivity(intent);
                                    finish(); // close current activity

                                } else {

                                    if (logFile != null) {
                                        logFile.generateHeadLineLog(Constants.InsLoadRequestTag);
                                        logFile.generateKeyValueLog("Response", res[0][2]);
                                    }
                                    showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                                }
                            }
                        }catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.InsLoadRequestPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                    break;

                default:
                    break;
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
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.InsLoadRequestTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsLoadRequestPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
        }
    }
    public void saveToDb(String flag){
        try
        {
            int pkey =  LoadRequestHeaderTableAdapter.insertAllLoadRequestHeader(flag);
            LoadRequestHeaderTableAdapter.updateHeaderId(headerNmeber,String.valueOf(pkey),datenew,commentnew);
            loadRequestDetailDataModels.clear();
            loadRequestDetailDataModels = TempLoadRequestDetailTableAdapter.getNewLoadReqDetailsToSave();
            for (int i =0; i<loadRequestDetailDataModels.size(); i++){
                if(!(loadRequestDetailDataModels.get(i).getCaseQty().equals("0") && loadRequestDetailDataModels.get(i).getPieceQty().equals("0"))
                        || !(loadRequestDetailDataModels.get(i).getCurrentHqty().equals("0") && loadRequestDetailDataModels.get(i).getCurrentLqty().equals("0")))
                    LoadRequestDetailTableAdapter.insertAllLoadRequestDetail(loadRequestDetailDataModels.get(i), String.valueOf(pkey));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public void UpdateToDb(String headerid,String flag){
        try {
            if (flag.equals("c")) {
                LoadRequestHeaderTableAdapter.updateStatus(flag, headerid);
            }
            LoadRequestDetailTableAdapter.deleteByID(headerid);

            loadRequestDetailDataModels.clear();
            loadRequestDetailDataModels = TempLoadRequestDetailTableAdapter.getNewLoadReqDetailsToSave();
            for (int i = 0; i < loadRequestDetailDataModels.size(); i++) {
                if (!(loadRequestDetailDataModels.get(i).getCaseQty().equals("0") && loadRequestDetailDataModels.get(i).getPieceQty().equals("0"))
                        || !(loadRequestDetailDataModels.get(i).getCurrentHqty().equals("0") && loadRequestDetailDataModels.get(i).getCurrentLqty().equals("0")))
                    LoadRequestDetailTableAdapter.insertAllLoadRequestDetail(loadRequestDetailDataModels.get(i), headerid);
            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }


    }
}