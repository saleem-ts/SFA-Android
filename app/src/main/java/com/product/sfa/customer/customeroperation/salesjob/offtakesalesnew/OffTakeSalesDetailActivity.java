package com.product.sfa.customer.customeroperation.salesjob.offtakesalesnew;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailActivity;
import com.product.sfa.customer.customeroperation.salesjob.SalesJobHomeActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesActivity;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutFragment;
import com.product.sfa.inventory.VanToVanTransfer.batch.TransferOutBatchActivity;
import com.product.sfa.inventory.loadRequest.LoadRequestActivity;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.lditemlisting.LoadRequestItemViewActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.ItemPricing.AddItemPricingActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;

import com.product.sfa.utils.sqlite.adapter.LoadRequestDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempLoadRequestDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadRequestHeaderTableAdapter;
import com.product.sfa.R;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOffTakeSalesDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PreviousLoadRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SuggestedLoadReqTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.PreviousLoadRequestDataModel;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;

public class OffTakeSalesDetailActivity extends AppCompact implements OffTakeSalesListener,CustomAlertDialogOld.OnAlertButtonClickListeners,OffTakeSalesTempListener,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    private ArrayList<OffTakeSalesDetailDataModel> loadRequestList = new ArrayList<>();
    private ArrayList<OffTakeSalesDetailDataModel> loadRequestList1 = new ArrayList<>();
    private ArrayList<RouteItemDataModel> item_list = new ArrayList<>();
    private ArrayList<PreviousLoadRequestDataModel> recent_list = new ArrayList<>();
    private RecyclerView rvLoadRequestDetail;
    ImageView ivBack,ivClear;
    ImageView ivDot, ivFilter;
    EditText etSearch;
    TextView tvActivityTitle,tvNoData,tvDraft,tvSubmit,tvCurrentQty,tvNewQty,tvSync_again,tvHeaderName;
    RelativeLayout rl_title,rlBack,liButton,rlItemSummary;
    LinearLayout liDivider;
    View albView;
    String isPage,Id,lrdLrhId,HeaderId,customer_id,transaction_id,payment_type;
    //pagination
    LinearLayoutManager layoutManager;
    LinearLayoutManager layoutManager1;
    String progressFlag = "0",clickInProgress="N";
    String stopFunctionCall = "0";
    int i = 1;
    public ProgressBar progressBar;
    private OffTakeSalesDetailAdapter loadRequestDetailAdapter;
    Handler handler = new Handler();
    private LogFile logFile;
    String headerNmeber = "",type,datenew="",commentnew="";
    private Spinner categorySpinner, subCatSpinner,spBrand;
    SpinnerAdapter categoryAdapter, subCatAdapter,spinnerBrandAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    ArrayList<SpinnerDataModel> spinnerBrandList;
    LanguageManager languageManager;
    boolean userSelectCategory = false;
    boolean userSelectSubCategory = false;
    boolean userSelectBrand = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            RouteItemsTableAdapter.init(this);
            LoadRequestHeaderTableAdapter.init(this);
            LoadRequestDetailTableAdapter.init(this);
            StockTableAdapter.init(this);
            PreviousLoadRequestTableAdapter.init(this);
            FilterTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            TempOffTakeSalesDetailTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            BrandTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            SuggestedLoadReqTableAdapter.init(this);
            setContentView(R.layout.activity_off_take_sales_detail);
            getIntentValues();
            cast();
            initCustomerRecyclerView();

            initValuesToViews();
            listeners();
            setSpinner();
            setCategorySpinner();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            progressBar.setCancelable(false);
            progressBar.show();

            getcustomerdata();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    @Override
    public void onBackPressed()
    {
        try {
            FilterTableAdapter.clearAllFiltersForPage("LoadRequest");
            if (isPage.equals("confirm")) {
                finish();
            } else {
                if (isDataChangeInAddNew()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes), getResources().getString(R.string.Discard), getResources().getString(R.string.no), "back", null);
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", null);
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("isPage")) {
            isPage = getIntent().getStringExtra("isPage");
            Id = getIntent().getStringExtra("Id");
            lrdLrhId = getIntent().getStringExtra("lrdLrhId");
            type = getIntent().getStringExtra("type");
            HeaderId = getIntent().getStringExtra("HeaderId");
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            payment_type= getIntent().getStringExtra("payment_type");

        }else{
            throw new RuntimeException("No customerID has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        isPage = savedInstanceState.getString("isPage");
        Id = savedInstanceState.getString("Id");
        lrdLrhId = savedInstanceState.getString("lrdLrhId");
        type = savedInstanceState.getString("type");
        HeaderId = savedInstanceState.getString("HeaderId");
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        payment_type = savedInstanceState.getString("payment_type");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("isPage", isPage);
        outState.putString("Id", Id);
        outState.putString("lrdLrhId", lrdLrhId);
        outState.putString("type", type);
        outState.putString("HeaderId", HeaderId);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("payment_type", payment_type);

    }

    private void getcustomerdata() {
        try {
            if (isPage.equals("addNew")) {
                //getRouteItems();
                getRouteItemsNew("", 1, "normal", "", "", "");
            } else if (isPage.equals("suggested")) {
                getRouteItemsSuggestedNew("", 1, "normal", "", "", "");

            } else if (isPage.equals("confirm")) {
                getConfirmDataNew("", 1, "normal", "", "", "");
            } else if (isPage.equals("draft")) {
                getDraftItemsNew("", 1, "normal", "", "", "");
            } else if (isPage.equals("recent")) {
                getRecentItemsNew("", 1, "normal", "", "", "");
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            rvLoadRequestDetail = findViewById(R.id.rv_items_load_request_details);
            etSearch = findViewById(R.id.tv_search_load_request_details);
            ivClear = findViewById(R.id.iv_clear_load_request_details);
            tvNoData = findViewById(R.id.tv_nodata_load_request_details);
            ivDot = findViewById(R.id.iv_greendot_load_request_details);
            ivFilter = findViewById(R.id.iv_filter_load_request_details);
            tvDraft = findViewById(R.id.tv_draft_load_request_details);
            tvSubmit = findViewById(R.id.tv_submit_load_request_details);
            liButton = findViewById(R.id.rel_bottom);
            liDivider = findViewById(R.id.lin_divider1);
            tvCurrentQty = findViewById(R.id.tv_curr_qty);
            tvNewQty = findViewById(R.id.rec_qty);
            categorySpinner = findViewById(R.id.sp_categories_load_request);
            subCatSpinner = findViewById(R.id.sp_sub_categories_load_request);
            spBrand = findViewById(R.id.sp_additem_brand);
            tvSync_again = findViewById(R.id.tv_sync_load_request_details);
            tvHeaderName = findViewById(R.id.tv_header_request_details);
            rlItemSummary = findViewById(R.id.rl_items);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
            if (logFile == null)
                logFile = new LogFile(this);
            new DismissKeyboard(this, findViewById(R.id.rl_load_request_details));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initValuesToViews() {
        try {
            tvActivityTitle.setText(getResources().getString(R.string.offtake_sales_stock_taking));
            if (isPage.equals("confirm")) {
                tvSubmit.setVisibility(View.GONE);
                tvDraft.setVisibility(View.GONE);
                tvSync_again.setVisibility(View.VISIBLE);
                liButton.setVisibility(View.VISIBLE);
                liDivider.setVisibility(View.VISIBLE);
                tvHeaderName.setVisibility(View.VISIBLE);
                tvHeaderName.setText(HeaderId);
            } else if (isPage.equals("draft")) {
                liButton.setVisibility(View.VISIBLE);
                liDivider.setVisibility(View.VISIBLE);
                tvSubmit.setVisibility(View.VISIBLE);
                tvDraft.setVisibility(View.VISIBLE);
                //rlItemSummary.setVisibility(View.VISIBLE);
                tvSync_again.setVisibility(View.GONE);
                tvHeaderName.setVisibility(View.VISIBLE);
                tvHeaderName.setText(HeaderId);
            } else if (isPage.equals("addNew") || isPage.equals("recent") || isPage.equals("suggested")) {
                liButton.setVisibility(View.VISIBLE);
                liDivider.setVisibility(View.VISIBLE);
                tvSubmit.setVisibility(View.VISIBLE);
                tvDraft.setVisibility(View.VISIBLE);
                //rlItemSummary.setVisibility(View.VISIBLE);
                tvSync_again.setVisibility(View.GONE);
                tvHeaderName.setVisibility(View.GONE);
            } else if (isPage.equals("AH")) {
                liButton.setVisibility(View.GONE);
                liDivider.setVisibility(View.GONE);
                // rlItemSummary.setVisibility(View.GONE);
                tvHeaderName.setVisibility(View.GONE);
            }
//        if(isPage.equals("draft")){
//            tvCurrentQty.setVisibility(View.VISIBLE);
//            tvNewQty.setText(getText(R.string.new_Qty));
//        }
//        else {
//            tvCurrentQty.setVisibility(View.GONE);
//            tvNewQty.setText(getText(R.string.Qty));
//        }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initCustomerRecyclerView() {
        try {

            rvLoadRequestDetail = findViewById(R.id.rv_items_load_request_details);
            SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rvLoadRequestDetail.getItemAnimator();
            itemAnimator.setSupportsChangeAnimations(false);
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvLoadRequestDetail.setLayoutManager(layoutManager);
            loadRequestDetailAdapter = new OffTakeSalesDetailAdapter(this, loadRequestList, isPage);
            rvLoadRequestDetail.setAdapter(loadRequestDetailAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void setCategorySpinner() {
        try {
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

            categoryAdapter = new SpinnerAdapter(OffTakeSalesDetailActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void setsubCatSpinner() {
        try {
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

            subCatAdapter = new SpinnerAdapter(OffTakeSalesDetailActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setSpinner() {
        try {
            spinnerBrandList = new ArrayList<>();
            ArrayList<BrandDataModel> brandList = new ArrayList<>(BrandTableAdapter.getAllBrandsForLoadrequest());

            SpinnerDataModel model1 = new SpinnerDataModel();
            model1.setId("0");
            model1.setName(getString(R.string.Select_Brand));
            spinnerBrandList.add(model1);

            for (int i = 0; i < brandList.size(); i++) {
                SpinnerDataModel model2 = new SpinnerDataModel();
                model2.setId(brandList.get(i).getBrd_id());
                if (languageManager.getLang().equals("en")) {
                    model2.setName(brandList.get(i).getBrd_name());
                } else {
                    model2.setName(brandList.get(i).getBrd_name_arabic());
                }
                spinnerBrandList.add(model2);
            }
            spinnerBrandAdapter = new SpinnerAdapter(OffTakeSalesDetailActivity.this, spinnerBrandList);
            spBrand.setAdapter(spinnerBrandAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void getRecentItems() {
        try {
            loadRequestList.clear();
            if (type.equals("PV")) {
                recent_list = PreviousLoadRequestTableAdapter.getPreviousLoadRequestItems(lrdLrhId);
                for (int i = 0; i < recent_list.size(); i++) {
                    OffTakeSalesDetailDataModel model = new OffTakeSalesDetailDataModel();
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(recent_list.get(i).getPrdId()));
                    model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(recent_list.get(i).getPrdId()));
                    model.setPrd_nameArabic(RouteItemsTableAdapter.getSingleArabicItemName(recent_list.get(i).getPrdId()));
                    model.setCaseQty(recent_list.get(i).getCaseQty());
                    model.setPieceQty(recent_list.get(i).getPieceQty());
                    model.setItemId(recent_list.get(i).getPrdId());
                    model.setSortOrder(Integer.parseInt("0"));
                    model.setCatId(recent_list.get(i).getCatId());
                    model.setSubCatId(recent_list.get(i).getSubCatId());
                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(recent_list.get(i).getPrdId()));
                    model.setSelectedHigherUom(recent_list.get(i).getH_uom_id());
                    model.setSelectedLowerUom(recent_list.get(i).getL_uom_id());
                    model.setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getPrdId(), recent_list.get(i).getH_uom_id()));
                    model.setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getPrdId(), recent_list.get(i).getH_uom_id()));


                    model.setCurrentHqty("0");
                    model.setCurrentLqty("0");
                    model.setCurrentLuom("-");
                    model.setCurrentHuom("-");
                    model.setCurrentHupc("0");
                    model.setCurrentLupc("0");
                    loadRequestList.add(model);
                }
            } else {
                ArrayList<OffTakeSalesDetailDataModel> list = new ArrayList<>();
                list = LoadRequestDetailTableAdapter.getNewItemDetailsNew(String.valueOf(lrdLrhId));
                for (int i = 0; i < list.size(); i++) {
                    OffTakeSalesDetailDataModel model = new OffTakeSalesDetailDataModel();
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItemId()));
                    model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItemId()));
                    model.setPrd_nameArabic(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItemId()));
//                model.setCaseQty(list.get(i).getCaseQty());
//                model.setPieceQty(list.get(i).getPieceQty());
                    model.setItemId(list.get(i).getItemId());
                    model.setSortOrder(Integer.parseInt("0"));
                    model.setCatId(list.get(i).getCatId());
                    model.setSubCatId(list.get(i).getSubCatId());


//                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getItemId()));
//                model.setSelectedHigherUom(list.get(i).getH_uom_id());
//                model.setSelectedLowerUom(list.get(i).getL_uom_id());
//                model.setLowerUpc(list.get(i).getHigherUpc());
//                model.setHigherUpc(list.get(i).getLowerUpc());

                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getItemId()));
                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getItemId()));

                    String[] returnArrayH = getQtyDistribution(uomList, list.get(i).getTotalQty());
                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
                    String HigherUOMname = returnArrayH[0];

                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                    String LowerUOMname = returnArrayL[0];


                    model.setCaseQty(String.valueOf(higheruomqty));
                    model.setPieceQty(String.valueOf(hloweruomqty));
                    model.setSelectedLowerUom(LowerUOMname);
                    model.setSelectedHigherUom(HigherUOMname);
                    model.setHigherUpc(returnArrayH[4]);
                    model.setLowerUpc(returnArrayL[4]);


                    model.setCurrentHqty("0");
                    model.setCurrentLqty("0");
                    model.setCurrentLuom("-");
                    model.setCurrentHuom("-");
                    model.setCurrentHupc("0");
                    model.setCurrentLupc("0");
                    loadRequestList.add(model);
                }
            }

            item_list = RouteItemsTableAdapter.getAllRouteItems();
            for (int i = 0; i < item_list.size(); i++) {
                if (!checkIdExits(item_list.get(i).getPrd_id())) {
                    OffTakeSalesDetailDataModel model = new OffTakeSalesDetailDataModel();
                    model.setItemName(item_list.get(i).getItm_name());
                    model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(item_list.get(i).getPrd_id()));
                    model.setPrd_nameArabic(item_list.get(i).getPrd_nameArabic());
                    model.setCaseQty("0");
                    model.setPieceQty("0");
                    model.setItemId(item_list.get(i).getPrd_id());
                    model.setSortOrder(Integer.parseInt("0"));
                    model.setCatId(item_list.get(i).getCatID());
                    model.setSubCatId(item_list.get(i).getSubCatID());
                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(item_list.get(i).getPrd_id()));
                    model.setSelectedHigherUom("0");
                    model.setSelectedLowerUom("0");
                    model.setCasePrice("0.00");
                    model.setPiecePrice("0.00");
                    model.setLowerUpc("0");
                    model.setHigherUpc("0");
                    model.setCurrentHqty("0");
                    model.setCurrentLqty("0");
                    model.setCurrentLuom("-");
                    model.setCurrentHuom("-");
                    model.setCurrentHupc("0");
                    model.setCurrentLupc("0");
                    loadRequestList.add(model);
                }

            }
            loadRequestDetailAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getRecentItemsNew( String prdName, int count, String typenew,String catId,String subCatId,String brdIdId) {
        try {

            if (typenew.equals("normal")) {
                loadRequestList.clear();
            }
            String query = "";
//        if (!prdName.equals("")) {
//            query1 = query1 + " and (a.prd_name LIKE '%" + prdName + "%' OR a.prd_code LIKE '%" + prdName + "%') ";
//            query2 = query2 + " and (b.prd_name LIKE '%" + prdName + "%' OR b.prd_code LIKE '%" + prdName + "%')";
//        }
            if (brdIdId.equals("")) {
                brdIdId = "0";
            }
            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }

            if (!prdName.equals("")) {
                query = query + " and (b.prd_name LIKE '%" + prdName + "%' OR b.prd_code LIKE '%" + prdName + "%')";
            }
            if (!catId.equals("0")) {
                query = query + " and b.prd_cat_id = " + catId;
            }
            if (Integer.parseInt(subCatId) > 0) {
                query = query + " and b.prd_sct_id = " + subCatId;
            }

            if (Integer.parseInt(brdIdId) > 0) {
                query = query + " and b.prd_brd_id = " + brdIdId;
            }


            if (type.equals("PV")) {
                //recent_list = PreviousLoadRequestTableAdapter.getPreviousLoadRequestItemsNew(lrdLrhId,count, query);
                recent_list = PreviousLoadRequestTableAdapter.getPreviousLoadRequestNew(lrdLrhId, count, query);
                for (int i = 0; i < recent_list.size(); i++) {
                    OffTakeSalesDetailDataModel model = new OffTakeSalesDetailDataModel();
                    model.setIndex(i);
//
                    model.setItemName(recent_list.get(i).getPrdName());
                    model.setItemCode(recent_list.get(i).getPrdCode());
                    model.setWeighingItem(recent_list.get(i).getWeighingItem());
                    model.setPrd_nameArabic(recent_list.get(i).getPrdNameArabic());
                    model.setCaseQty(recent_list.get(i).getCaseQty());
                    model.setPieceQty(recent_list.get(i).getPieceQty());
                    model.setItemId(recent_list.get(i).getPrdId());
//                    if (Integer.parseInt(recent_list.get(i).getStockQty()) > 0) {
//                        model.setHuomQty(recent_list.get(i).getH_van_stock());
//                        model.setLuomQty(recent_list.get(i).getL_van_stock());
//                        model.setHuomname(recent_list.get(i).getH_uom_name());
//                        model.setLuomname(recent_list.get(i).getL_uom_name());
//                    } else {
//                        model.setHuomQty("");
//                        model.setLuomQty("");
//                        model.setHuomname("");
//                        model.setLuomname("");
//                    }
                    String stockQtyStr = recent_list.get(i).getStockQty();
                    String weighingItem = recent_list.get(i).getWeighingItem(); // Assuming you have this flag (Y/N)

                    if (stockQtyStr != null && !stockQtyStr.isEmpty() && !stockQtyStr.equals(".")) {
                        try {
                            if ("Y".equalsIgnoreCase(weighingItem)) {
                                // Weighing item → use decimal check
                                double stockQty = Double.parseDouble(stockQtyStr);
                                if (stockQty > 0) {
                                    model.setHuomQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(recent_list.get(i).getH_van_stock())));
                                    model.setLuomQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(recent_list.get(i).getL_van_stock())));
                                    model.setHuomname(recent_list.get(i).getH_uom_name());
                                    model.setLuomname(recent_list.get(i).getL_uom_name());
                                } else {
                                    model.setHuomQty("");
                                    model.setLuomQty("");
                                    model.setHuomname("");
                                    model.setLuomname("");
                                }
                            } else {
                                // Non-weighing item → integer check
                                int stockQty = Integer.parseInt(stockQtyStr);
                                if (stockQty > 0) {
                                    model.setHuomQty(recent_list.get(i).getH_van_stock());
                                    model.setLuomQty(recent_list.get(i).getL_van_stock());
                                    model.setHuomname(recent_list.get(i).getH_uom_name());
                                    model.setLuomname(recent_list.get(i).getL_uom_name());
                                } else {
                                    model.setHuomQty("");
                                    model.setLuomQty("");
                                    model.setHuomname("");
                                    model.setLuomname("");
                                }
                            }
                        } catch (NumberFormatException e) {
                            // Invalid input like "." or non-numeric
                            model.setHuomQty("");
                            model.setLuomQty("");
                            model.setHuomname("");
                            model.setLuomname("");
                        }
                    } else {
                        // Empty input
                        model.setHuomQty("");
                        model.setLuomQty("");
                        model.setHuomname("");
                        model.setLuomname("");
                    }
                    model.setSortOrder(Integer.parseInt("0"));
                    model.setCatId(recent_list.get(i).getCatId());
                    model.setSubCatId(recent_list.get(i).getSubCatId());
                    model.setPrd_brd_id(recent_list.get(i).getPrd_brd_id());
                    model.setSelectedHigherUom(recent_list.get(i).getH_uom_id());
                    model.setSelectedLowerUom(recent_list.get(i).getL_uom_id());
                    model.sethUomName(recent_list.get(i).getH_uom_name());
                    model.setlUomName(recent_list.get(i).getL_uom_name());
                    model.setLowerUpc(recent_list.get(i).getLowerUpc());
                    model.setHigherUpc(recent_list.get(i).getHigherUpc());

                    model.setCurrentHqty("0");
                    model.setCurrentLqty("0");
                    model.setCurrentLuom("-");
                    model.setCurrentHuom("-");
                    model.setCurrentHupc("0");
                    model.setCurrentLupc("0");
                    loadRequestList.add(model);
                }
            } else {
                ArrayList<OffTakeSalesDetailDataModel> list = new ArrayList<>();
                list = LoadRequestDetailTableAdapter.getNewItemDetailsLoadReqNew(String.valueOf(lrdLrhId), count, query);
                for (int i = 0; i < list.size(); i++) {
                    OffTakeSalesDetailDataModel model = new OffTakeSalesDetailDataModel();
                    model.setItemCode(list.get(i).getItemCode());
                    model.setPrd_nameArabic(list.get(i).getArabicItemName());
                    model.setItemName(list.get(i).getItemName());
                    model.setItemId(list.get(i).getItemId());
                    model.setWeighingItem(list.get(i).getWeighingItem());
//                    if (Integer.parseInt(list.get(i).getStockQty()) > 0) {
//                        model.setHuomQty(list.get(i).getH_van_stock());
//                        model.setLuomQty(list.get(i).getL_van_stock());
//                        model.setHuomname(list.get(i).getCurrentHuom());
//                        model.setLuomname(list.get(i).getCurrentLuom());
//                    } else {
//                        model.setHuomQty("");
//                        model.setLuomQty("");
//                        model.setHuomname("");
//                        model.setLuomname("");
//                    }
                    String stockQtyStr = list.get(i).getStockQty();
                    String weighingItem = list.get(i).getWeighingItem(); // Assuming you have this flag (Y/N)

                    if (stockQtyStr != null && !stockQtyStr.isEmpty() && !stockQtyStr.equals(".")) {
                        try {
                            if ("Y".equalsIgnoreCase(weighingItem)) {
                                // Weighing item → use decimal check
                                double stockQty = Double.parseDouble(stockQtyStr);
                                if (stockQty > 0) {
                                    model.setHuomQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(list.get(i).getH_van_stock())));
                                    model.setLuomQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(list.get(i).getL_van_stock())));
                                    model.setHuomname(list.get(i).getCurrentHuom());
                                    model.setLuomname(list.get(i).getCurrentLuom());
                                } else {
                                    model.setHuomQty("");
                                    model.setLuomQty("");
                                    model.setHuomname("");
                                    model.setLuomname("");
                                }
                            } else {
                                // Non-weighing item → integer check
                                int stockQty = Integer.parseInt(stockQtyStr);
                                if (stockQty > 0) {
                                    model.setHuomQty(list.get(i).getH_van_stock());
                                    model.setLuomQty(list.get(i).getL_van_stock());
                                    model.setHuomname(list.get(i).getCurrentHuom());
                                    model.setLuomname(list.get(i).getCurrentLuom());
                                } else {
                                    model.setHuomQty("");
                                    model.setLuomQty("");
                                    model.setHuomname("");
                                    model.setLuomname("");
                                }
                            }
                        } catch (NumberFormatException e) {
                            // Invalid input like "." or non-numeric
                            model.setHuomQty("");
                            model.setLuomQty("");
                            model.setHuomname("");
                            model.setLuomname("");
                        }
                    } else {
                        // Empty input
                        model.setHuomQty("");
                        model.setLuomQty("");
                        model.setHuomname("");
                        model.setLuomname("");
                    }
                    model.setSortOrder(Integer.parseInt("0"));
                    model.setCatId(list.get(i).getCatId());
                    model.setSubCatId(list.get(i).getSubCatId());
                    model.setPrd_brd_id(list.get(i).getPrd_brd_id());
                    model.setSelectedHigherUom(list.get(i).getH_uom_id());
                    model.setSelectedLowerUom(list.get(i).getL_uom_id());
                    model.sethUomName(list.get(i).getCurrentHuom());
                    model.setlUomName(list.get(i).getCurrentLuom());

                    model.setLowerUpc(list.get(i).getLowerUpc());
                    model.setHigherUpc(list.get(i).getHigherUpc());
                    model.setCaseQty(list.get(i).getCaseQty());
                    model.setPieceQty(list.get(i).getPieceQty());


                    model.setCurrentHqty("0");
                    model.setCurrentLqty("0");
                    model.setCurrentLuom("-");
                    model.setCurrentHuom("-");
                    model.setCurrentHupc("0");
                    model.setCurrentLupc("0");
                    loadRequestList.add(model);
                }
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            loadRequestDetailAdapter.updateList(loadRequestList);
            clickInProgress = "N";

            ArrayList<PreviousLoadRequestDataModel> model = new ArrayList<>();
            for (int i = 0; i < loadRequestList.size(); i++) {
                if (!(loadRequestList.get(i).getCaseQty().equals("0")) || !(loadRequestList.get(i).getPieceQty().equals("0"))) {
                    PreviousLoadRequestDataModel list = new PreviousLoadRequestDataModel();
                    list.setPrdId(loadRequestList.get(i).getItemId());
                    list.setPrdName(loadRequestList.get(i).getItemName());
                    list.setWeighingItem(loadRequestList.get(i).getWeighingItem());
                    list.setCaseQty(loadRequestList.get(i).getCaseQty());
                    list.setPieceQty(loadRequestList.get(i).getPieceQty());
                    list.setH_uom_id(loadRequestList.get(i).getSelectedHigherUom());
                    list.setL_uom_id(loadRequestList.get(i).getSelectedLowerUom());
                    if (loadRequestList.get(i).getSelectedLowerUom() == null) {
                        list.setH_uom_id(loadRequestList.get(i).getSelectedHigherUom());
                        list.setL_uom_id(loadRequestList.get(i).getSelectedHigherUom());
                        list.setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(loadRequestList.get(i).getItemId(), loadRequestList.get(i).getSelectedHigherUom()));
                        list.setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(loadRequestList.get(i).getItemId(), loadRequestList.get(i).getSelectedHigherUom()));
                    } else {
                        list.setH_uom_id(loadRequestList.get(i).getSelectedHigherUom());
                        list.setL_uom_id(loadRequestList.get(i).getSelectedLowerUom());
                        list.setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(loadRequestList.get(i).getItemId(), loadRequestList.get(i).getSelectedHigherUom()));
                        list.setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(loadRequestList.get(i).getItemId(), loadRequestList.get(i).getSelectedLowerUom()));
                    }
                    model.add(list);
                }
            }

            int k = TempOffTakeSalesDetailTableAdapter.insertAllLoadRequestDetailNew(model);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getRouteItems() {
        loadRequestList.clear();
        item_list.clear();
        item_list = RouteItemsTableAdapter.getAllRouteItems();
        for (int i = 0; i < item_list.size(); i++) {
            OffTakeSalesDetailDataModel model = new OffTakeSalesDetailDataModel();
            model.setItemName(item_list.get(i).getItm_name());
            model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(item_list.get(i).getPrd_id()));
            model.setPrd_nameArabic(item_list.get(i).getPrd_nameArabic());
            model.setItemId(item_list.get(i).getPrd_id());
            model.setSortOrder(Integer.parseInt("0"));
            model.setCatId(item_list.get(i).getCatID());
            model.setSubCatId(item_list.get(i).getSubCatID());
            model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(item_list.get(i).getPrd_id()));
            model.setCaseQty("0");
            model.setPieceQty("0");
            model.setSelectedHigherUom("0");
            model.setSelectedLowerUom("0");
            model.setCasePrice("0.00");
            model.setPiecePrice("0.00");
            model.setLowerUpc("0");
            model.setHigherUpc("0");
            model.setCurrentHqty("0");
            model.setCurrentLqty("0");
            model.setCurrentLuom("-");
            model.setCurrentHuom("-");
            model.setCurrentHupc("0");
            model.setCurrentLupc("0");
            loadRequestList.add(model);

        }
        etSearch.setText("");
        ivClear.setVisibility(View.INVISIBLE);
        loadRequestDetailAdapter.notifyDataSetChanged();
    }

    private void getRouteItemsNew( String prdName, int count, String typenew,String catId,String subCatId,String brdIdId) {
        try {
            if (typenew.equals("normal")) {
                loadRequestList.clear();
            }
            String query = "";
            if (brdIdId.equals("")) {
                brdIdId = "0";
            }
            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }

            if (!prdName.equals("")) {
                query = query + " where (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
                if (!catId.equals("0")) {
                    query = query + " and a.prd_cat_id = " + catId;
                }
                if (Integer.parseInt(subCatId) > 0) {
                    query = query + " and a.prd_sct_id = " + subCatId;
                }

                if (Integer.parseInt(brdIdId) > 0) {
                    query = query + " and a.prd_brd_id = " + brdIdId;
                }
            } else {
                if (!catId.equals("0")) {
                    query = query + " where a.prd_cat_id = " + catId;
                }
                if (Integer.parseInt(subCatId) > 0) {
                    if (query.equals("")) {
                        query = query + " where a.prd_sct_id = " + subCatId;
                    } else {
                        query = query + " and a.prd_sct_id = " + subCatId;
                    }
                }
                if (Integer.parseInt(brdIdId) > 0) {
                    if (query.equals("")) {
                        query = query + " where a.prd_brd_id = " + brdIdId;
                    } else {
                        query = query + " and a.prd_brd_id = " + brdIdId;

                    }
                }
            }
            //item_list.clear();
            //item_list = RouteItemsTableAdapter.getAllRouteItemsPagination(count, query);

            item_list = RouteItemsTableAdapter.getAllRouteItemsForOfftakesales(count,customer_id, query);
            for (int i = 0; i < item_list.size(); i++) {
                OffTakeSalesDetailDataModel model = new OffTakeSalesDetailDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItemName(item_list.get(i).getItm_name());
                } else {
                    model.setPrd_nameArabic(item_list.get(i).getPrd_nameArabic());
                    model.setItemName(item_list.get(i).getPrd_nameArabic());

                }
                model.setItemCode(item_list.get(i).getPrd_code());
                model.setItemId(item_list.get(i).getPrd_id());
//                if (Integer.parseInt(item_list.get(i).getStockquantity()) > 0) {
//                    model.setHuomQty(item_list.get(i).getH_van_stock());
//                    model.setLuomQty(item_list.get(i).getL_van_stock());
//                    model.setHuomname(item_list.get(i).getH_uom_name());
//                    model.setLuomname(item_list.get(i).getL_uom_name());
//                } else {
//                    model.setHuomQty("");
//                    model.setLuomQty("");
//                    model.setHuomname("");
//                    model.setLuomname("");
//                }
                String stockQtyStr = item_list.get(i).getStockquantity();
                String weighingItem = item_list.get(i).getWeighingItem(); // Assuming you have this flag (Y/N)

                if (stockQtyStr != null && !stockQtyStr.isEmpty() && !stockQtyStr.equals(".")) {
                    try {
                        if ("Y".equalsIgnoreCase(weighingItem)) {
                            // Weighing item → use decimal check
                            double stockQty = Double.parseDouble(stockQtyStr);
                            if (stockQty > 0) {
                                model.setHuomQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_list.get(i).getH_van_stock())));
                                model.setLuomQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_list.get(i).getL_van_stock())));
                                model.setHuomname(item_list.get(i).getH_uom_name());
                                model.setLuomname(item_list.get(i).getL_uom_name());
                            } else {
                                model.setHuomQty("");
                                model.setLuomQty("");
                                model.setHuomname("");
                                model.setLuomname("");
                            }
                        } else {
                            // Non-weighing item → integer check
                            int stockQty = Integer.parseInt(stockQtyStr);
                            if (stockQty > 0) {
                                model.setHuomQty(item_list.get(i).getH_van_stock());
                                model.setLuomQty(item_list.get(i).getL_van_stock());
                                model.setHuomname(item_list.get(i).getH_uom_name());
                                model.setLuomname(item_list.get(i).getL_uom_name());
                            } else {
                                model.setHuomQty("");
                                model.setLuomQty("");
                                model.setHuomname("");
                                model.setLuomname("");
                            }
                        }
                    } catch (NumberFormatException e) {
                        // Invalid input like "." or non-numeric
                        model.setHuomQty("");
                        model.setLuomQty("");
                        model.setHuomname("");
                        model.setLuomname("");
                    }
                } else {
                    // Empty input
                    model.setHuomQty("");
                    model.setLuomQty("");
                    model.setHuomname("");
                    model.setLuomname("");
                }

                model.setSortOrder(Integer.parseInt("0"));
                model.setCatId(item_list.get(i).getCatID());
                model.setSubCatId(item_list.get(i).getSubCatID());
                model.setPrd_brd_id(item_list.get(i).getPrd_brd_id());
                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                model.sethUomName(item_list.get(i).getH_uom_name());
                model.setlUomName(item_list.get(i).getL_uom_name());
                model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                model.setCasePrice("0.00");
                model.setPiecePrice("0.00");
                model.setLowerUpc(item_list.get(i).getL_uom_upc());
                model.setHigherUpc(item_list.get(i).getH_uom_upc());
                model.setCurrentHqty("0");
                model.setCurrentLqty("0");
                model.setCurrentLuom("-");
                model.setCurrentHuom("-");
                model.setCurrentHupc("0");
                model.setCurrentLupc("0");
                model.setWeighingItem(item_list.get(i).getWeighingItem());
                model.setIndex(i);
                loadRequestList.add(model);
            }


            if (loadRequestList.size() > 0) {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "0";
                }
            } else {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "1";
                }
            }
            //  loadRequestDetailAdapter.updateList(loadRequestList);
            loadRequestDetailAdapter.notifyDataSetChanged();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            clickInProgress = "N";
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getRouteItemsSuggestedNew( String prdName, int count, String typenew,String catId,String subCatId,String brdIdId) {
        try {
            if (typenew.equals("normal")) {
                loadRequestList.clear();
            }
            String query1 = "", query2 = "";

            if (brdIdId.equals("")) {
                brdIdId = "0";
            }

            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }

            if (!prdName.equals("")) {
                query1 = query1 + " where (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
                query2 = query2 + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
                if (!catId.equals("0")) {
                    query1 = query1 + " and a.prd_cat_id = " + catId;
                }
                if (Integer.parseInt(subCatId) > 0) {
                    query1 = query1 + " and a.prd_sct_id = " + subCatId;
                }
                if (Integer.parseInt(brdIdId) > 0) {

                    query1 = query1 + " and a.prd_brd_id = " + brdIdId;

                }
                if (!catId.equals("0")) {
                    query2 = query2 + " and a.prd_cat_id = " + catId;
                }
                if (Integer.parseInt(subCatId) > 0) {
                    query2 = query2 + " and a.prd_sct_id = " + subCatId;
                }
                if (Integer.parseInt(brdIdId) > 0) {
                    query2 = query2 + " and a.prd_brd_id = " + brdIdId;
                }
            } else {
                if (!catId.equals("0")) {
                    query1 = query1 + " where a.prd_cat_id = " + catId;
                }
                if (Integer.parseInt(subCatId) > 0) {
                    if (!catId.equals("0")) {
                        query1 = query1 + " and a.prd_sct_id = " + subCatId;
                    } else {
                        query1 = query1 + " where a.prd_sct_id = " + subCatId;
                    }
                }
                if (!catId.equals("0")) {
                    query2 = query2 + " and a.prd_cat_id = " + catId;
                }
                if (Integer.parseInt(subCatId) > 0) {
                    query2 = query2 + " and a.prd_sct_id = " + subCatId;
                }
                if (Integer.parseInt(brdIdId) > 0) {
                    query2 = query2 + " and a.prd_brd_id = " + brdIdId;
                }
            }
            //  item_list.clear();
            item_list = RouteItemsTableAdapter.getAllRouteItemsWithSuggestLoadReqNew(count, query1, query2);
            for (int i = 0; i < item_list.size(); i++) {
                OffTakeSalesDetailDataModel model = new OffTakeSalesDetailDataModel();
                model.setIndex(i);
                model.setItemName(item_list.get(i).getItm_name());
                model.setItemCode(item_list.get(i).getPrd_code());
                model.setPrd_nameArabic(item_list.get(i).getPrd_nameArabic());
                model.setItemId(item_list.get(i).getPrd_id());
                model.setWeighingItem(item_list.get(i).getWeighingItem());
//                if (Integer.parseInt(item_list.get(i).getStockquantity()) > 0) {
//                    model.setHuomQty(item_list.get(i).getH_van_stock());
//                    model.setLuomQty(item_list.get(i).getL_van_stock());
//                    model.setHuomname(item_list.get(i).getH_uom_name());
//                    model.setLuomname(item_list.get(i).getL_uom_name());
//                } else {
//                    model.setHuomQty("");
//                    model.setLuomQty("");
//                    model.setHuomname("");
//                    model.setLuomname("");
//                }
                String stockQtyStr = item_list.get(i).getStockquantity();
                String weighingItem = item_list.get(i).getWeighingItem(); // Assuming you have this flag (Y/N)

                if (stockQtyStr != null && !stockQtyStr.isEmpty() && !stockQtyStr.equals(".")) {
                    try {
                        if ("Y".equalsIgnoreCase(weighingItem)) {
                            // Weighing item → use decimal check
                            double stockQty = Double.parseDouble(stockQtyStr);
                            if (stockQty > 0) {
                                model.setHuomQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_list.get(i).getH_van_stock())));
                                model.setLuomQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_list.get(i).getL_van_stock())));
                                model.setHuomname(item_list.get(i).getH_uom_name());
                                model.setLuomname(item_list.get(i).getL_uom_name());
                            } else {
                                model.setHuomQty("");
                                model.setLuomQty("");
                                model.setHuomname("");
                                model.setLuomname("");
                            }
                        } else {
                            // Non-weighing item → integer check
                            int stockQty = Integer.parseInt(stockQtyStr);
                            if (stockQty > 0) {
                                model.setHuomQty(item_list.get(i).getH_van_stock());
                                model.setLuomQty(item_list.get(i).getL_van_stock());
                                model.setHuomname(item_list.get(i).getH_uom_name());
                                model.setLuomname(item_list.get(i).getL_uom_name());
                            } else {
                                model.setHuomQty("");
                                model.setLuomQty("");
                                model.setHuomname("");
                                model.setLuomname("");
                            }
                        }
                    } catch (NumberFormatException e) {
                        // Invalid input like "." or non-numeric
                        model.setHuomQty("");
                        model.setLuomQty("");
                        model.setHuomname("");
                        model.setLuomname("");
                    }
                } else {
                    // Empty input
                    model.setHuomQty("");
                    model.setLuomQty("");
                    model.setHuomname("");
                    model.setLuomname("");
                }

                model.setSortOrder(Integer.parseInt("0"));
                model.setCatId(item_list.get(i).getCatID());
                model.setSubCatId(item_list.get(i).getSubCatID());
                model.setPrd_brd_id(item_list.get(i).getPrd_brd_id());
                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                model.sethUomName(item_list.get(i).getH_uom_name());
                model.setlUomName(item_list.get(i).getL_uom_name());
                model.setCasePrice(item_list.get(i).getCasePrice());
                model.setPiecePrice(item_list.get(i).getPiecePrice());
                model.setLowerUpc(item_list.get(i).getL_uom_upc());
                model.setHigherUpc(item_list.get(i).getH_uom_upc());
                model.setCurrentHqty("0");
                model.setCurrentLqty("0");
                model.setCurrentLuom("-");
                model.setCurrentHuom("-");
                model.setCurrentHupc("0");
                model.setCurrentLupc("0");
                loadRequestList.add(model);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            loadRequestDetailAdapter.updateList(loadRequestList);

            clickInProgress = "N";
            ArrayList<PreviousLoadRequestDataModel> model = new ArrayList<>();
            for (int i = 0; i < loadRequestList.size(); i++) {
                if (!(loadRequestList.get(i).getCaseQty().equals("0")) || !(loadRequestList.get(i).getPieceQty().equals("0"))) {
                    PreviousLoadRequestDataModel list = new PreviousLoadRequestDataModel();
                    list.setPrdId(loadRequestList.get(i).getItemId());
                    list.setPrdName(loadRequestList.get(i).getItemName());
                    list.setWeighingItem(loadRequestList.get(i).getWeighingItem());
                    list.setCaseQty(loadRequestList.get(i).getCaseQty());
                    list.setPieceQty(loadRequestList.get(i).getPieceQty());
                    list.setH_uom_id(loadRequestList.get(i).getSelectedHigherUom());
                    list.setL_uom_id(loadRequestList.get(i).getSelectedLowerUom());
                    if (loadRequestList.get(i).getSelectedLowerUom() == null) {
                        list.setH_uom_id(loadRequestList.get(i).getSelectedHigherUom());
                        list.setL_uom_id(loadRequestList.get(i).getSelectedHigherUom());
                        list.setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(loadRequestList.get(i).getItemId(), loadRequestList.get(i).getSelectedHigherUom()));
                        list.setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(loadRequestList.get(i).getItemId(), loadRequestList.get(i).getSelectedHigherUom()));
                    } else {
                        list.setH_uom_id(loadRequestList.get(i).getSelectedHigherUom());
                        list.setL_uom_id(loadRequestList.get(i).getSelectedLowerUom());
                        list.setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(loadRequestList.get(i).getItemId(), loadRequestList.get(i).getSelectedHigherUom()));
                        list.setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(loadRequestList.get(i).getItemId(), loadRequestList.get(i).getSelectedLowerUom()));
                    }
                    model.add(list);
                }
            }

            int k = TempOffTakeSalesDetailTableAdapter.insertAllLoadRequestDetailNew(model);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void getRouteItemsSuggested() {
        loadRequestList.clear();
        item_list.clear();
        item_list = RouteItemsTableAdapter.getAllRouteItemsWithSuggestLoadReq();
        for (int i = 0; i < item_list.size(); i++) {
            OffTakeSalesDetailDataModel model = new OffTakeSalesDetailDataModel();
            model.setItemName(item_list.get(i).getItm_name());
            model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(item_list.get(i).getPrd_id()));
            model.setPrd_nameArabic(item_list.get(i).getPrd_nameArabic());
            model.setItemId(item_list.get(i).getPrd_id());
            model.setSortOrder(Integer.parseInt("0"));
            model.setCatId(item_list.get(i).getCatID());
            model.setSubCatId(item_list.get(i).getSubCatID());
            model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(item_list.get(i).getPrd_id()));
            //model.setUomList(ItemUOM.);
            //if(LoginSharedPref.getEnableSuggestedLODReq().equals("Y")) {
            String H_Qty = SuggestedLoadReqTableAdapter.getHUomQty(item_list.get(i).getPrd_id());
            String L_Qty = SuggestedLoadReqTableAdapter.getLUomQty(item_list.get(i).getPrd_id());
            String H_Uom = SuggestedLoadReqTableAdapter.getHUom(item_list.get(i).getPrd_id());
            String L_Uom = SuggestedLoadReqTableAdapter.getLUom(item_list.get(i).getPrd_id());
            model.setCaseQty(H_Qty);
            model.setPieceQty(L_Qty);
            model.setSelectedHigherUom(H_Uom);
            model.setSelectedLowerUom(L_Uom);
            //}
            //else
            // {
            //    model.setCaseQty("0");
            //    model.setPieceQty("0");
            //   model.setSelectedHigherUom("0");
            //   model.setSelectedLowerUom("0");
            //}
            model.setCasePrice("0.00");
            model.setPiecePrice("0.00");
            model.setLowerUpc("0");
            model.setHigherUpc("0");
            model.setCurrentHqty("0");
            model.setCurrentLqty("0");
            model.setCurrentLuom("-");
            model.setCurrentHuom("-");
            model.setCurrentHupc("0");
            model.setCurrentLupc("0");
            loadRequestList.add(model);

        }
        item_list.clear();
        item_list = RouteItemsTableAdapter.getAllRouteItems();
        for (int i = 0; i < item_list.size(); i++) {
            if (!checkIdExits(item_list.get(i).getPrd_id())) {
                OffTakeSalesDetailDataModel model = new OffTakeSalesDetailDataModel();
                model.setItemName(item_list.get(i).getItm_name());
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(item_list.get(i).getPrd_id()));
                model.setPrd_nameArabic(item_list.get(i).getPrd_nameArabic());
                model.setCaseQty("0");
                model.setPieceQty("0");
                model.setItemId(item_list.get(i).getPrd_id());
                model.setSortOrder(Integer.parseInt("0"));
                model.setCatId(item_list.get(i).getCatID());
                model.setSubCatId(item_list.get(i).getSubCatID());
                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(item_list.get(i).getPrd_id()));
                model.setSelectedHigherUom("0");
                model.setSelectedLowerUom("0");
                model.setCasePrice("0.00");
                model.setPiecePrice("0.00");
                model.setLowerUpc("0");
                model.setHigherUpc("0");
                model.setCurrentHqty("0");
                model.setCurrentLqty("0");
                model.setCurrentLuom("-");
                model.setCurrentHuom("-");
                model.setCurrentHupc("0");
                model.setCurrentLupc("0");
                loadRequestList.add(model);
            }

        }
        etSearch.setText("");
        ivClear.setVisibility(View.INVISIBLE);
        loadRequestDetailAdapter.notifyDataSetChanged();
    }

    private void getDraftItems() {
        loadRequestList.clear();
        ArrayList<OffTakeSalesDetailDataModel> list = new ArrayList<>();
        list = LoadRequestDetailTableAdapter.getNewItemDetailsNew(String.valueOf(Id));
        for (int i = 0; i < list.size(); i++) {
            OffTakeSalesDetailDataModel model = new OffTakeSalesDetailDataModel();
            model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItemId()));
            model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItemId()));
            model.setPrd_nameArabic(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItemId()));
            model.setItemId(list.get(i).getItemId());

            model.setSortOrder(Integer.parseInt("0"));
            model.setCatId(list.get(i).getCatId());
            model.setSubCatId(list.get(i).getSubCatId());
            model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getItemId()));
//            model.setSelectedHigherUom(list.get(i).getH_uom_id());
//            model.setSelectedLowerUom(list.get(i).getL_uom_id());
//            model.setLowerUpc(list.get(i).getHigherUpc());
//            model.setHigherUpc(list.get(i).getLowerUpc());
            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getItemId()));

            String[] returnArrayH = getQtyDistribution(uomList, list.get(i).getTotalQty());
            int higheruomqty=Integer.parseInt(returnArrayH[1]);
            String HigherUOMname=returnArrayH[3];

            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
            int hloweruomqty=Integer.parseInt(returnArrayL[1]);
            String LowerUOMname=returnArrayL[3];


            model.setCurrentHqty(String.valueOf(higheruomqty));
            model.setCurrentLqty(String.valueOf(hloweruomqty));
            model.setCurrentLuom(LowerUOMname);
            model.setCurrentHuom(HigherUOMname);
            model.setCurrentHupc(returnArrayH[4]);
            model.setCurrentLupc(returnArrayL[4]);
            model.setCaseQty("0");
            model.setPieceQty("0");
            model.setSelectedHigherUom("0");
            model.setSelectedLowerUom("0");
            //           }
            model.setCasePrice("0.00");
            model.setPiecePrice("0.00");
            model.setLowerUpc("0");
            model.setHigherUpc("0");
            loadRequestList.add(model);
        }

        item_list = RouteItemsTableAdapter.getAllRouteItems();
        for (int i = 0; i < item_list.size(); i++) {
            if (!checkIdExits(item_list.get(i).getPrd_id())) {
                OffTakeSalesDetailDataModel model = new OffTakeSalesDetailDataModel();
                model.setItemName(item_list.get(i).getItm_name());
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(item_list.get(i).getPrd_id()));
                model.setPrd_nameArabic(item_list.get(i).getPrd_nameArabic());
                model.setCaseQty("0");
                model.setPieceQty("0");
                model.setItemId(item_list.get(i).getPrd_id());
                model.setSortOrder(Integer.parseInt("0"));
                model.setCatId(item_list.get(i).getCatID());
                model.setSubCatId(item_list.get(i).getSubCatID());
                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(item_list.get(i).getPrd_id()));
                model.setSelectedHigherUom("0");
                model.setSelectedLowerUom("0");
                model.setCasePrice("0.00");
                model.setPiecePrice("0.00");
                model.setLowerUpc("0");
                model.setHigherUpc("0");
                model.setCurrentHqty("0");
                model.setCurrentLqty("0");
                model.setCurrentLuom("-");
                model.setCurrentHuom("-");
                model.setCurrentHupc("0");
                model.setCurrentLupc("0");
                loadRequestList.add(model);
            }

        }
        loadRequestDetailAdapter.notifyDataSetChanged();
    }
    private void getDraftItemsNew( String prdName, int count, String typenew,String catId,String subCatId,String brdIdId) {
        try {
            if (typenew.equals("normal")) {
                loadRequestList.clear();
            }

            String query = "";
//        if (!prdName.equals("")) {
//            query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
//        }

            if (brdIdId.equals("")) {
                brdIdId = "0";
            }
            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }

            if (!prdName.equals("")) {
                query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
            }
            if (!catId.equals("0")) {
                query = query + " and b.prd_cat_id = " + catId;
            }
            if (Integer.parseInt(subCatId) > 0) {
                query = query + " and b.prd_sct_id = " + subCatId;
            }
            if (Integer.parseInt(brdIdId) > 0) {
                query = query + " and b.prd_brd_id = " + brdIdId;
            }

            ArrayList<OffTakeSalesDetailDataModel> list = new ArrayList<>();
            //list = LoadRequestDetailTableAdapter.getNewItemDetailsNew(String.valueOf(Id),count, query);
            list = LoadRequestDetailTableAdapter.getNewLoadRequestDraftDataNew(String.valueOf(Id), count, query);
            for (int i = 0; i < list.size(); i++) {
                OffTakeSalesDetailDataModel model = new OffTakeSalesDetailDataModel();
                model.setIndex(i);
                model.setItemName(list.get(i).getItemName());
                model.setItemCode(list.get(i).getItemCode());
                model.setPrd_nameArabic(list.get(i).getArabicItemName());
                model.setItemId(list.get(i).getItemId());
                model.setWeighingItem(list.get(i).getWeighingItem());
//                if (Integer.parseInt(list.get(i).getStockQty()) > 0) {
//                    model.setHuomQty(list.get(i).getH_van_stock());
//                    model.setLuomQty(list.get(i).getL_van_stock());
//                    model.setHuomname(list.get(i).getCurrentHuom());
//                    model.setLuomname(list.get(i).getCurrentLuom());
//                } else {
//                    model.setHuomQty("");
//                    model.setLuomQty("");
//                    model.setHuomname("");
//                    model.setLuomname("");
//                }
                String stockQtyStr = list.get(i).getStockQty();
                String weighingItem = list.get(i).getWeighingItem(); // Assuming you have this flag (Y/N)

                if (stockQtyStr != null && !stockQtyStr.isEmpty() && !stockQtyStr.equals(".")) {
                    try {
                        if ("Y".equalsIgnoreCase(weighingItem)) {
                            // Weighing item → use decimal check
                            double stockQty = Double.parseDouble(stockQtyStr);
                            if (stockQty > 0) {
                                model.setHuomQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(list.get(i).getH_van_stock())));
                                model.setLuomQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(list.get(i).getL_van_stock())));
                                model.setHuomname(list.get(i).getCurrentHuom());
                                model.setLuomname(list.get(i).getCurrentLuom());
                            } else {
                                model.setHuomQty("");
                                model.setLuomQty("");
                                model.setHuomname("");
                                model.setLuomname("");
                            }
                        } else {
                            // Non-weighing item → integer check
                            int stockQty = Integer.parseInt(stockQtyStr);
                            if (stockQty > 0) {
                                model.setHuomQty(list.get(i).getH_van_stock());
                                model.setLuomQty(list.get(i).getL_van_stock());
                                model.setHuomname(list.get(i).getCurrentLuom());
                                model.setLuomname(list.get(i).getCurrentLuom());
                            } else {
                                model.setHuomQty("");
                                model.setLuomQty("");
                                model.setHuomname("");
                                model.setLuomname("");
                            }
                        }
                    } catch (NumberFormatException e) {
                        // Invalid input like "." or non-numeric
                        model.setHuomQty("");
                        model.setLuomQty("");
                        model.setHuomname("");
                        model.setLuomname("");
                    }
                } else {
                    // Empty input
                    model.setHuomQty("");
                    model.setLuomQty("");
                    model.setHuomname("");
                    model.setLuomname("");
                }

                model.setLowerUpc(list.get(i).getLowerUpc());
                model.setHigherUpc(list.get(i).getHigherUpc());
                model.setSortOrder(Integer.parseInt("0"));
                model.setCatId(list.get(i).getCatId());
                model.setSubCatId(list.get(i).getSubCatId());
                model.setPrd_brd_id(list.get(i).getPrd_brd_id());
                model.setCaseQty(list.get(i).getCaseQty());
                model.setPieceQty(list.get(i).getPieceQty());
                model.setSelectedHigherUom(list.get(i).getH_uom_id());
                model.setSelectedLowerUom(list.get(i).getL_uom_id());
                model.sethUomName(list.get(i).getCurrentHuom());
                model.setlUomName(list.get(i).getCurrentLuom());
                double caseQty = Double.parseDouble(list.get(i).getCaseQty());
                double pieceQty = Double.parseDouble(list.get(i).getPieceQty());
                if (model.getHigherUpc().equals(model.getLowerUpc()) && (caseQty > 0 || pieceQty > 0)) {
                    model.setCurrentHqty(list.get(i).getCaseQty());
                    model.setCurrentLqty(list.get(i).getPieceQty());
                    model.setCurrentHuom(list.get(i).getCurrentHuom());
                    model.setCurrentLuom(list.get(i).getCurrentLuom());
                    model.setCurrentHupc(list.get(i).getHigherUpc());
                    model.setCurrentLupc(list.get(i).getLowerUpc());
                } else {
                    model.setCurrentHqty(list.get(i).getH_total_qty());
                    model.setCurrentLqty(list.get(i).getL_total_qty());
                    model.setCurrentLuom(list.get(i).getCurrentLuom());
                    model.setCurrentHuom(list.get(i).getCurrentHuom());
                    model.setCurrentHupc(list.get(i).getHigherUpc());
                    model.setCurrentLupc(list.get(i).getLowerUpc());
//                                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getItemId()));
//
//                String[] returnArrayH = getQtyDistribution(uomList, list.get(i).getTotalQty());
//                int higheruomqty = Integer.parseInt(returnArrayH[1]);
//                String HigherUOMname = returnArrayH[3];
//
//                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//                int hloweruomqty = Integer.parseInt(returnArrayL[1]);
//                String LowerUOMname = returnArrayL[3];
//
//
//                model.setCurrentHqty(String.valueOf(higheruomqty));
//                model.setCurrentLqty(String.valueOf(hloweruomqty));
//                model.setCurrentLuom(LowerUOMname);
//                model.setCurrentHuom(HigherUOMname);
//                model.setCurrentHupc(returnArrayH[4]);
//                model.setCurrentLupc(returnArrayL[4]);
                }
                model.setCasePrice("0.00");
                model.setPiecePrice("0.00");
                loadRequestList.add(model);
            }

//       c
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            loadRequestDetailAdapter.updateList(loadRequestList);
            clickInProgress = "N";
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    public void getConfirmData() {
        try {
            loadRequestList.clear();
            ArrayList<OffTakeSalesDetailDataModel> list = new ArrayList<>();
            list = LoadRequestDetailTableAdapter.getNewItemDetailsNew(String.valueOf(Id));
            for (int i = 0; i < list.size(); i++) {
                OffTakeSalesDetailDataModel model = new OffTakeSalesDetailDataModel();
                model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItemId()));
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItemId()));
                model.setWeighingItem(RouteItemsTableAdapter.getWeighingItem(list.get(i).getItemId()));
                model.setPrd_nameArabic(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItemId()));
//            model.setCaseQty(list.get(i).getCaseQty());
//            model.setPieceQty(list.get(i).getPieceQty());
                model.setItemId(list.get(i).getItemId());

                model.setSortOrder(Integer.parseInt("0"));
                model.setCatId(list.get(i).getCatId());
                model.setSubCatId(list.get(i).getSubCatId());
                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getItemId()));
//            model.setSelectedHigherUom(list.get(i).getH_uom_id());
//            model.setSelectedLowerUom(list.get(i).getL_uom_id());
//            model.setLowerUpc(list.get(i).getHigherUpc());
//            model.setHigherUpc(list.get(i).getLowerUpc());
                model.setCurrentHqty("0");
                model.setCurrentLqty("0");
                model.setCurrentLuom("-");
                model.setCurrentHuom("-");
                model.setCurrentHupc("0");
                model.setCurrentLupc("0");
                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getItemId()));

                String[] returnArrayH = getQtyDistribution(uomList, list.get(i).getTotalQty());
                int higheruomqty = Integer.parseInt(returnArrayH[1]);
                String HigherUOMname = returnArrayH[3];

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                String LowerUOMname = returnArrayL[3];


                model.setCaseQty(String.valueOf(higheruomqty));
                model.setPieceQty(String.valueOf(hloweruomqty));
                model.setSelectedHigherUom(returnArrayH[0]);
                model.setSelectedLowerUom(returnArrayL[0]);
                model.setHigherUpc(returnArrayH[4]);
                model.setLowerUpc(returnArrayL[4]);
                loadRequestList.add(model);
            }

            item_list = RouteItemsTableAdapter.getAllRouteItems();
            for (int i = 0; i < item_list.size(); i++) {
                if (!checkIdExits(item_list.get(i).getPrd_id())) {
                    OffTakeSalesDetailDataModel model = new OffTakeSalesDetailDataModel();
                    model.setItemName(item_list.get(i).getItm_name());
                    model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(item_list.get(i).getPrd_id()));
                    model.setPrd_nameArabic(item_list.get(i).getPrd_nameArabic());
                    model.setCaseQty("0");
                    model.setPieceQty("0");
                    model.setItemId(item_list.get(i).getPrd_id());
                    model.setSortOrder(Integer.parseInt("0"));
                    model.setCatId(item_list.get(i).getCatID());
                    model.setSubCatId(item_list.get(i).getSubCatID());
                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(item_list.get(i).getPrd_id()));
                    model.setSelectedHigherUom("0");
                    model.setSelectedLowerUom("0");
                    model.setCasePrice("0.00");
                    model.setPiecePrice("0.00");
                    model.setLowerUpc("0");
                    model.setHigherUpc("0");
                    model.setCurrentHqty("0");
                    model.setCurrentLqty("0");
                    model.setCurrentLuom("-");
                    model.setCurrentHuom("-");
                    model.setCurrentHupc("0");
                    model.setCurrentLupc("0");
                    loadRequestList.add(model);
                }

            }
            loadRequestDetailAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public void getConfirmDataNew( String prdName, int count, String typenew,String catId,String subCatId,String brdIdId) {
        try {
            if (typenew.equals("normal")) {
                loadRequestList.clear();
            }
            String query = "";
//        if (!prdName.equals("")) {
//            query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
//        }
            if (brdIdId.equals("")) {
                brdIdId = "0";
            }
            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }

            if (!prdName.equals("")) {
                query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
            }
            if (!catId.equals("0")) {
                query = query + " and b.prd_cat_id = " + catId;
            }
            if (Integer.parseInt(subCatId) > 0) {
                query = query + " and b.prd_sct_id = " + subCatId;
            }

            if (Integer.parseInt(brdIdId) > 0) {
                query = query + " and b.prd_brd_id = " + brdIdId;
            }

            ArrayList<OffTakeSalesDetailDataModel> list = new ArrayList<>();
            list = LoadRequestDetailTableAdapter.getNewItemDetailsNewofftake(String.valueOf(Id), count, query);
            for (int i = 0; i < list.size(); i++) {
                double caseQty = Double.parseDouble(list.get(i).getCaseQty());
                double pieceQty = Double.parseDouble(list.get(i).getPieceQty());

                if (caseQty > 0 || pieceQty > 0) {
//                if (Integer.parseInt(list.get(i).getCaseQty()) > 0 || Integer.parseInt(list.get(i).getPieceQty()) > 0) {
                    OffTakeSalesDetailDataModel model = new OffTakeSalesDetailDataModel();
                    model.setIndex(i);
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItemId()));
                    model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItemId()));
                    model.setPrd_nameArabic(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItemId()));
                    model.setWeighingItem(list.get(i).getWeighingItem());
                    model.setCaseQty(list.get(i).getCaseQty());
                    model.setPieceQty(list.get(i).getPieceQty());
                    model.setItemId(list.get(i).getItemId());
                    if (StockTableAdapter.IsItemExits(list.get(i).getItemId()) > 0) {
                        String stockQtyStr = StockTableAdapter.getStock(list.get(i).getItemId());
                        String weighingItem = RouteItemsTableAdapter.getWeighingItem(list.get(i).getItemId()); // assuming this returns "Y" or "N"

                        if (stockQtyStr != null && !stockQtyStr.isEmpty() && !stockQtyStr.equals(".")) {
                            try {
                                if ("Y".equalsIgnoreCase(weighingItem)) {
                                    double stockQty = Double.parseDouble(stockQtyStr);
                                    if (stockQty > 0) {
                                        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getItemId()));

                                        String[] returnArrayH = getQtyDistributionDouble(uomList, stockQtyStr);
                                        double higheruomqty = Double.parseDouble(returnArrayH[1]);
                                        String HigherUOMname = returnArrayH[3];

                                        String[] returnArrayL = getLQtyDistributionDouble(uomList, returnArrayH[2]);
                                        double loweruomqty = Double.parseDouble(returnArrayL[1]);
                                        String LowerUOMname = returnArrayL[3];

                                        model.setHuomQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", higheruomqty));
                                        model.setLuomQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", loweruomqty));
                                        model.setHuomname(HigherUOMname);
                                        model.setLuomname(LowerUOMname);
                                        model.setHigherUpc(returnArrayH[4]);
                                        model.setLowerUpc(returnArrayL[4]);
                                    } else {
                                        model.setHuomQty("");
                                        model.setLuomQty("");
                                        model.setHuomname("");
                                        model.setLuomname("");
                                    }
                                } else {
                                    // Non-weighing item → integer only
                                    int stockQty = Integer.parseInt(stockQtyStr);
                                    if (stockQty > 0) {
                                        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getItemId()));

                                        String[] returnArrayH = getQtyDistribution(uomList, stockQtyStr);
                                        int higheruomqty = Integer.parseInt(returnArrayH[1]);
                                        String HigherUOMname = returnArrayH[3];

                                        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                                        int loweruomqty = Integer.parseInt(returnArrayL[1]);
                                        String LowerUOMname = returnArrayL[3];

                                        model.setHuomQty(String.valueOf(higheruomqty));
                                        model.setLuomQty(String.valueOf(loweruomqty));
                                        model.setHuomname(HigherUOMname);
                                        model.setLuomname(LowerUOMname);
                                        model.setHigherUpc(returnArrayH[4]);
                                        model.setLowerUpc(returnArrayL[4]);
                                    } else {
                                        model.setHuomQty("");
                                        model.setLuomQty("");
                                        model.setHuomname("");
                                        model.setLuomname("");
                                    }
                                }
                            } catch (NumberFormatException e) {
                                model.setHuomQty("");
                                model.setLuomQty("");
                                model.setHuomname("");
                                model.setLuomname("");
                            }
                        } else {
                            model.setHuomQty("");
                            model.setLuomQty("");
                            model.setHuomname("");
                            model.setLuomname("");
                        }
                    } else {
                        model.setHuomQty("");
                        model.setLuomQty("");
                        model.setHuomname("");
                        model.setLuomname("");
                    }

                    model.setSortOrder(Integer.parseInt("0"));
                    model.setCatId(list.get(i).getCatId());
                    model.setSubCatId(list.get(i).getSubCatId());
                    model.setPrd_brd_id(list.get(i).getPrd_brd_id());
                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getItemId()));
//            model.setSelectedHigherUom(list.get(i).getH_uom_id());
//            model.setSelectedLowerUom(list.get(i).getL_uom_id());
//            model.setLowerUpc(list.get(i).getHigherUpc());
//            model.setHigherUpc(list.get(i).getLowerUpc());
                    model.setCurrentHqty("0");
                    model.setCurrentLqty("0");
                    model.setCurrentLuom("-");
                    model.setCurrentHuom("-");
                    model.setCurrentHupc("0");
                    model.setCurrentLupc("0");
                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getItemId()));

//                    String[] returnArrayH = getQtyDistribution(uomList, list.get(i).getTotalQty());
//                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
//                    String HigherUOMname = returnArrayH[3];
//
//                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
//                    String LowerUOMname = returnArrayL[3];


//                model.setCaseQty(String.valueOf(higheruomqty));
//                model.setPieceQty(String.valueOf(hloweruomqty));
                    model.setSelectedHigherUom(list.get(i).getH_uom_id());
                    model.setSelectedLowerUom(list.get(i).getL_uom_id());
                    model.setSelectedHigherUom(list.get(i).getH_uom_id());
                    model.setSelectedLowerUom(list.get(i).getL_uom_id());
                    model.sethUomName(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getH_uom_id()));
                    model.setlUomName(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getL_uom_id()));


                    loadRequestList.add(model);
                }
            }

//        item_list = RouteItemsTableAdapter.getAllRouteItems();
//        for (int i = 0; i < item_list.size(); i++) {
//            if (!checkIdExits(item_list.get(i).getPrd_id())) {
//                LoadRequestDetailDataModel model = new LoadRequestDetailDataModel();
//                model.setItemName(item_list.get(i).getItm_name());
//                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(item_list.get(i).getPrd_id()));
//                model.setPrd_nameArabic(item_list.get(i).getPrd_nameArabic());
//                model.setCaseQty("0");
//                model.setPieceQty("0");
//                model.setItemId(item_list.get(i).getPrd_id());
//                model.setSortOrder(Integer.parseInt("0"));
//                model.setCatId(item_list.get(i).getCatID());
//                model.setSubCatId(item_list.get(i).getSubCatID());
//                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(item_list.get(i).getPrd_id()));
//                model.setSelectedHigherUom("0");
//                model.setSelectedLowerUom("0");
//                model.setCasePrice("0.00");
//                model.setPiecePrice("0.00");
//                model.setLowerUpc("0");
//                model.setHigherUpc("0");
//                model.setCurrentHqty("0");
//                model.setCurrentLqty("0");
//                model.setCurrentLuom("-");
//                model.setCurrentHuom("-");
//                model.setCurrentHupc("0");
//                model.setCurrentLupc("0");
//                loadRequestList.add(model);
//            }
//
//        }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            loadRequestDetailAdapter.updateList(loadRequestList);
            clickInProgress = "N";
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","-","0"};
        try {
            if (Integer.parseInt(totalQty) != 0) {
                int total = Integer.parseInt(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[4] = uomList.get(i).getUpc();
                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                        break;
                    } else {
                        if (total == 0) {
//
                        }
                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        return returnArray;
    }
    private String[] getQtyDistributionDouble(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","-","0"};
        try {
            if (Double.parseDouble(totalQty) != 0) {
                double total = Double.parseDouble(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[4] = uomList.get(i).getUpc();
                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                        break;
                    } else {
                        if (total == 0) {
//
                        }
                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","-","0"};
        try {
            if (Integer.parseInt(totalQty) != 0) {
                int total = Integer.parseInt(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[4] = uomList.get(i).getUpc();
                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                        break;
                    } else {
                        if (total == 0) {
//
                        }
                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        return returnArray;
    }
    private String[] getLQtyDistributionDouble(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","-","0"};
        try {
            if (Double.parseDouble(totalQty) != 0) {
                double total = Double.parseDouble(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[4] = uomList.get(i).getUpc();
                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                        break;
                    } else {
                        if (total == 0) {
//
                        }
                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        return returnArray;
    }
    private Boolean checkIdExits(String id) {
        for (int i = 0; i < loadRequestList.size(); i++) {
            if (loadRequestList.get(i).getItemId().equals(id)) {
                return true;
            }
        }
        return false;
    }


    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
//            TempOffTakeSalesDetailTableAdapter.deleteTempLoadReqTable();
                if (isPage.equals("confirm")) {
                    FilterTableAdapter.clearAllFiltersForPage("LoadRequest");
                    finish();
                } else if (isPage.equals("addNew")) {
                    if (isDataChangeInAddNew()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes), getResources().getString(R.string.Discard), getResources().getString(R.string.no), "back", null);
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", null);
                    }
                } else if (isPage.equals("draft")) {
                    if (isDataChangeInAddNew()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes), getResources().getString(R.string.Discard), getResources().getString(R.string.no), "back", null);
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", null);
                    }
                } else if (isPage.equals("recent")) {
                    if (isDataChangeInAddNew()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes), getResources().getString(R.string.Discard), getResources().getString(R.string.no), "back", null);
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", null);
                    }
                } else if (isPage.equals("suggested")) {
                    if (isDataChangeInAddNew()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes), getResources().getString(R.string.Discard), getResources().getString(R.string.no), "back", null);
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", null);
                    }
                }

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
                        loadRequestDetailAdapter.updateList(filter(editable.toString().toLowerCase()));

                        ivClear.setVisibility(View.VISIBLE);
//                    if (isPage.equals("addNew")) {
//                        getRouteItemsNew(etSearch.getText().toString(),1,"normal",categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId());
//                    }
//                    else if(isPage.equals("suggested")){
//                        getRouteItemsSuggestedNew(etSearch.getText().toString(), 1, "normal",categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId());
//
//                    }
//                    else if(isPage.equals("confirm")){
//                        getConfirmDataNew(etSearch.getText().toString(), 1, "normal",categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId());
//                    }
//                    else if(isPage.equals("draft")){
//                        getDraftItemsNew(etSearch.getText().toString(), 1, "normal",categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId());
//                    }
//                    else if(isPage.equals("recent")){
//                        getRecentItemsNew(etSearch.getText().toString(), 1, "normal",categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId());
//                    }
                        //loadRequestDetailAdapter.updateList(filter(editable.toString().toLowerCase()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        loadRequestDetailAdapter.updateList(loadRequestList);

                        rvLoadRequestDetail.scrollToPosition(0);
//                    if (isPage.equals("addNew")) {
//                        getRouteItemsNew(etSearch.getText().toString(), 1, "normal",categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
//                    }
//                    else if(isPage.equals("suggested")){
//                        getRouteItemsSuggestedNew(etSearch.getText().toString(), 1, "normal",categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
//
//                    }
//                    else if(isPage.equals("confirm")){
//                        getConfirmDataNew(etSearch.getText().toString(), 1, "normal",categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
//                    }
//                    else if(isPage.equals("draft")){
//                        getDraftItemsNew(etSearch.getText().toString(), 1, "normal",categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
//                    }
//                    else if(isPage.equals("recent")){
//                        getRecentItemsNew(etSearch.getText().toString(), 1, "normal",categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
//                    }

//                    }
                        //loadRequestDetailAdapter.updateList(loadRequestList);
                    }

                }

            });

            etSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                    if (actionId == EditorInfo.IME_ACTION_DONE) {
                        clickInProgress = "Y";
                        if (etSearch.getText().length() > 0) {
                            ivClear.setVisibility(View.VISIBLE);
                            if (isPage.equals("addNew")) {
                                getRouteItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                            } else if (isPage.equals("suggested")) {
                                getRouteItemsSuggestedNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());

                            } else if (isPage.equals("confirm")) {
                                getConfirmDataNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                            } else if (isPage.equals("draft")) {
                                getDraftItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                            } else if (isPage.equals("recent")) {
                                getRecentItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());

                            }
                        } else {
                            ivClear.setVisibility(View.INVISIBLE);
                            rvLoadRequestDetail.scrollToPosition(0);
                            if (isPage.equals("addNew")) {
                                getRouteItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                            } else if (isPage.equals("suggested")) {
                                getRouteItemsSuggestedNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());

                            } else if (isPage.equals("confirm")) {
                                getConfirmDataNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                            } else if (isPage.equals("draft")) {
                                getDraftItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                            } else if (isPage.equals("recent")) {
                                getRecentItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                            }
                        }
                        return true; // Return true to indicate you have handled the action
                    }
                    return false; // Return false if you have not handled the action
                }
            });


            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
                i = 1;
                if (isPage.equals("addNew")) {
                    getRouteItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                } else if (isPage.equals("suggested")) {
                    getRouteItemsSuggestedNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());

                } else if (isPage.equals("confirm")) {
                    getConfirmDataNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                } else if (isPage.equals("draft")) {
                    getDraftItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                } else if (isPage.equals("recent")) {
                    getRecentItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                }
            });


            //Pagination process
            rvLoadRequestDetail.addOnScrollListener(new RecyclerView.OnScrollListener() {
                @Override
                public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                    super.onScrolled(recyclerView, dx, dy);
                    // Check if the last item is visible
                    int lastVisibleItemPosition = layoutManager.findLastCompletelyVisibleItemPosition();
                    int itemCount = layoutManager.getItemCount();
                    if (lastVisibleItemPosition == itemCount - 1) {
                        // End of list is reached
                        // Perform the desired action here
                        if (etSearch.getText().toString().length() <= 0) {
                            if (stopFunctionCall.equals("0")) {
                                progressFlag = "1";
                                i++;
                                if (isPage.equals("addNew")) {
                                    if (categoryList.get(categorySpinner.getSelectedItemPosition()).getId().equals("0")) {
                                        getRouteItemsNew("", i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "0", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());

                                    } else {
                                        getRouteItemsNew("", i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());

                                    }
                                } else if (isPage.equals("suggested")) {
                                    if (categoryList.get(categorySpinner.getSelectedItemPosition()).getId().equals("0")) {
                                        getRouteItemsSuggestedNew("", i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "0", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());

                                    } else {
                                        getRouteItemsSuggestedNew("", i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                                    }
                                } else if (isPage.equals("confirm")) {
//                                getConfirmDataNew("",i,"scroll",categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId());
                                    if (categoryList.get(categorySpinner.getSelectedItemPosition()).getId().equals("0")) {
                                        getConfirmDataNew("", i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "0", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                                    } else {
                                        getConfirmDataNew("", i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                                    }
                                } else if (isPage.equals("draft")) {
                                    if (categoryList.get(categorySpinner.getSelectedItemPosition()).getId().equals("0")) {
                                        getDraftItemsNew("", i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "0", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                                    } else {
                                        getDraftItemsNew("", i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                                    }
                                } else if (isPage.equals("recent")) {
                                    if (categoryList.get(categorySpinner.getSelectedItemPosition()).getId().equals("0")) {
                                        getRecentItemsNew("", i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "0", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                                    } else {
                                        getRecentItemsNew("", i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                                    }
                                }
                            }
                        } else if (etSearch.getText().toString().length() > 0) {
                            if (stopFunctionCall.equals("0")) {
                                progressFlag = "1";
                                i++;
                                if (isPage.equals("addNew")) {
                                    getRouteItemsNew(etSearch.getText().toString(), i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                                } else if (isPage.equals("suggested")) {
                                    getRouteItemsSuggestedNew(etSearch.getText().toString(), i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());

                                } else if (isPage.equals("confirm")) {
                                    getConfirmDataNew(etSearch.getText().toString(), i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                                } else if (isPage.equals("draft")) {
                                    getDraftItemsNew(etSearch.getText().toString(), i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                                } else if (isPage.equals("recent")) {
                                    getRecentItemsNew(etSearch.getText().toString(), i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                                }
                            }
                        }
                    }

                }
            });

//            tvSync_again.setOnClickListener(view -> {
//                CheckNetworkStatus status = new CheckNetworkStatus(this);
//                if (status.isConnected() != null) {
//                    progressBar.setCancelable(false);
//                    progressBar.show();
//
//                    insertLoadRequestCallForConfirmation();
//                } else {
//
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
//
//                }
//
//
//            });


            tvSubmit.setOnClickListener(view -> {
                etSearch.requestFocus();
                if (isPage.equals("draft")) {
                    showAlertDialog("", getResources().getString(R.string.do_u_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "confirm", null);
                } else {
                    if (!isDataChangeInAddNew()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "", null);
                    } else {
                        showAlertDialog("", getResources().getString(R.string.do_u_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "confirm", null);

                    }
                }

            });

            tvDraft.setOnClickListener(v -> {
                if (!isDataChangeInAddNew()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "", null);
                } else {
                    showAlertDialog("", getResources().getString(R.string.do_u_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "draft", null);
                }
            });
            categorySpinner.setOnTouchListener((v, event) -> {
                userSelectCategory = true;
                return false;
            });
            subCatSpinner.setOnTouchListener((v, event) -> {
                userSelectSubCategory = true;
                return false;
            });
            spBrand.setOnTouchListener((v, event) -> {
                userSelectBrand = true;
                return false;
            });


            spBrand.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    if (userSelectBrand) {

                        if (isPage.equals("addNew")) {

                            if (categoryList.get(categorySpinner.getSelectedItemPosition()).getId().equals("0")) {
                                getRouteItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "0", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                            } else {
                                getRouteItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                            }
                        } else if (isPage.equals("suggested")) {
                            if (categoryList.get(categorySpinner.getSelectedItemPosition()).getId().equals("0")) {

                                getRouteItemsSuggestedNew(etSearch.getText().toString(), 1, "normal", categoryList.get(position).getId(), "", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                            } else {
                                getRouteItemsSuggestedNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());

                            }

                        } else if (isPage.equals("confirm")) {
                            if (categoryList.get(categorySpinner.getSelectedItemPosition()).getId().equals("0")) {
                                getConfirmDataNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "0", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                            } else {
                                getConfirmDataNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                            }
                        } else if (isPage.equals("draft")) {
                            if (categoryList.get(categorySpinner.getSelectedItemPosition()).getId().equals("0")) {
                                getDraftItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "0", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                            } else {
                                getDraftItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                            }
                        } else if (isPage.equals("recent")) {
                            if (categoryList.get(categorySpinner.getSelectedItemPosition()).getId().equals("0")) {
                                getRecentItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "0", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                            } else {
                                getRecentItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                            }
                        }
                        userSelectBrand = false;
                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    setsubCatSpinner();
                    if (userSelectCategory) {
                        if (isPage.equals("addNew")) {
                            getRouteItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(position).getId(), "", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                        } else if (isPage.equals("suggested")) {
                            getRouteItemsSuggestedNew(etSearch.getText().toString(), 1, "normal", categoryList.get(position).getId(), "", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());

                        } else if (isPage.equals("confirm")) {
                            getConfirmDataNew(etSearch.getText().toString(), 1, "normal", categoryList.get(position).getId(), "", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                        } else if (isPage.equals("draft")) {
                            getDraftItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(position).getId(), "", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                        } else if (isPage.equals("recent")) {
                            getRecentItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(position).getId(), "", spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                        }
                        userSelectCategory = false;
                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    if (userSelectSubCategory) {
                        if (isPage.equals("addNew")) {
                            getRouteItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                        } else if (isPage.equals("suggested")) {
                            getRouteItemsSuggestedNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());

                        } else if (isPage.equals("confirm")) {
                            getConfirmDataNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                        } else if (isPage.equals("draft")) {
                            getDraftItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                        } else if (isPage.equals("recent")) {
                            getRecentItemsNew(etSearch.getText().toString(), 1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), spinnerBrandList.get(spBrand.getSelectedItemPosition()).getId());
                        }
                        userSelectSubCategory = false;
                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

            rlItemSummary.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    Intent intent = new Intent(OffTakeSalesDetailActivity.this, LoadRequestItemViewActivity.class);
                    startActivity(intent);
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

//    public Boolean isDataChangeInAddNew() {
//        loadRequestList1 = TempOffTakeSalesDetailTableAdapter.getNewLoadReqDetailsToSave();
//        for (int i = 0; i < loadRequestList1.size(); i++) {
//            if (!((loadRequestList1.get(i).getCaseQty().equals("0")) & (loadRequestList1.get(i).getPieceQty().equals("0")))) {
//                return true;
//            }
//        }
//        return false;
//    }
public Boolean isDataChangeInAddNew() {
    loadRequestList1 = TempOffTakeSalesDetailTableAdapter.getNewLoadReqDetailsToSaveNew();
    Log.d("DEBUG", "Checking list size: " + loadRequestList1.size());
    for (int i = 0; i < loadRequestList1.size(); i++) {
        Log.d("DEBUG", "Row " + i + " case=" + loadRequestList1.get(i).getCaseQty() +
                " piece=" + loadRequestList1.get(i).getPieceQty());
        if (!((loadRequestList1.get(i).getCaseQty().equals("0")) &
                (loadRequestList1.get(i).getPieceQty().equals("0")))) {
            Log.d("DEBUG", "Found non-zero → return true");
            return true;
        }
    }
    Log.d("DEBUG", "All rows were zero → return false");
    return false;
}

    public ArrayList<OffTakeSalesDetailDataModel> filter(String searchKey) {
        ArrayList<OffTakeSalesDetailDataModel> list = new ArrayList<>();
        try {
            if (searchKey == null) {
                searchKey = ""; // Prevent null issues
                tvNoData.setVisibility(View.VISIBLE);

            } else {
                searchKey = searchKey.toLowerCase(); // Convert input to lowercase
            }

            for (int i = 0; i < loadRequestList.size(); i++) {
                OffTakeSalesDetailDataModel model = loadRequestList.get(i);

                // Ensure all fields are non-null before calling toLowerCase()
                String itemName = model.getItemName() != null ? model.getItemName().toLowerCase() : "";
                String prdNameArabic = model.getPrd_nameArabic() != null ? model.getPrd_nameArabic().toLowerCase() : "";
                String itemCode = model.getItemCode() != null ? model.getItemCode().toLowerCase() : "";

                if (itemName.contains(searchKey) || prdNameArabic.contains(searchKey) || itemCode.contains(searchKey)) {
                    list.add(model);
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        return list;
    }

    private void filteredData() {

//        if (FilterTableAdapter.getAllFiltersForPage("LoadRequest", getString(R.string.flt_type_cat)).size() > 0 ||
//                FilterTableAdapter.getAllFiltersForPage("LoadRequest", getString(R.string.flt_type_subcat)).size() > 0) {
//            ArrayList<LoadRequestDetailDataModel> list = new ArrayList<>();
//            for (int i = 0; i < loadRequestList.size(); i++) {
//                LoadRequestDetailDataModel model = loadRequestList.get(i);
//                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
//                    list.add(model);
//                }
//            }
//            loadRequestDetailAdapter.updateList(list);
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
//            if (list.size() == 0) {
//                tvNoData.setVisibility(View.VISIBLE);
//            } else {
//                tvNoData.setVisibility(View.GONE);
//            }
//            ivDot.setVisibility(View.VISIBLE);
//        }
//        else {
//            loadRequestDetailAdapter.updateList(loadRequestList);
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
//            if(loadRequestList.size() == 0){
//                tvNoData.setVisibility(View.VISIBLE);
//            }else{
//                tvNoData.setVisibility(View.GONE);
//            }
//            ivDot.setVisibility(View.INVISIBLE);
//
//        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("LoadRequest", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("LoadRequest", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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
        try {

            if (String.valueOf(tag).equals("back")) {
                if (isPage.equals("draft")) {
//                LoadRequestHeaderTableAdapter.deleteRecordById(Id,HeaderId);
//                LoadRequestDetailTableAdapter.deleteByID(Id);


                } else {

                }
                //  TempOffTakeSalesDetailTableAdapter.deleteTempLoadReqTable();
                FilterTableAdapter.clearAllFiltersForPage("collection");
                finish();
            } else if (String.valueOf(tag).equals("confirm")) {

                Intent intent = new Intent(OffTakeSalesDetailActivity.this, SalesActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("isPage", "offTakeSales");
                startActivity(intent);
                finish();


            } else if (String.valueOf(tag).equals("draft")) {

//            if(isPage.equals("addNew")){
//                headerNmeber  = "LR" + LoginSharedPref.getRouteCode() +DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
//                saveToDb("d");
//            }else if(isPage.equals("draft")){
//                UpdateToDb(Id,"d");
//            }else if(isPage.equals("recent")){
//                headerNmeber  = "LR" + LoginSharedPref.getRouteCode()   + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
//                saveToDb("d");
//            }
//            else if(isPage.equals("suggested")){
//                headerNmeber  = "LR" + LoginSharedPref.getRouteCode()   +  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
//                saveToDb("d");
//            }
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.Stock_Taking_Done), Toast.LENGTH_SHORT).show();
                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public void saveToDb(String flag){
        try {
            int pkey = LoadRequestHeaderTableAdapter.insertAllLoadRequestHeader(flag);
            LoadRequestHeaderTableAdapter.updateHeaderId(headerNmeber, String.valueOf(pkey), datenew, commentnew);
            loadRequestList.clear();
            loadRequestList = TempOffTakeSalesDetailTableAdapter.getNewLoadReqDetailsToSaveNew();
            for (int i = 0; i < loadRequestList.size(); i++) {
                if (!(loadRequestList.get(i).getCaseQty().equals("0") && loadRequestList.get(i).getPieceQty().equals("0"))
                        || !(loadRequestList.get(i).getCurrentHqty().equals("0") && loadRequestList.get(i).getCurrentLqty().equals("0")))
//            if(!(loadRequestList.get(i).getCaseQty().equals("0") && loadRequestList.get(i).getPieceQty().equals("0")))
                    LoadRequestDetailTableAdapter.insertAllLoadRequestDetailNew(loadRequestList.get(i), String.valueOf(pkey));
            }
        }
        catch (Exception ex) {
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

            loadRequestList.clear();
            loadRequestList = TempOffTakeSalesDetailTableAdapter.getNewLoadReqDetailsToSaveNew();
            for (int i = 0; i < loadRequestList.size(); i++) {
                if (!(loadRequestList.get(i).getCaseQty().equals("0") && loadRequestList.get(i).getPieceQty().equals("0"))
                        || !(loadRequestList.get(i).getCurrentHqty().equals("0") && loadRequestList.get(i).getCurrentLqty().equals("0")))
//            if(!(loadRequestList.get(i).getCaseQty().equals("0") && loadRequestList.get(i).getPieceQty().equals("0")))
                    LoadRequestDetailTableAdapter.insertAllLoadRequestDetailNew(loadRequestList.get(i), headerid);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }

//    public void insertLoadRequestCall(String comment,String date) {
//        try {
//            commentnew = comment;
//            datenew = date;
//
//            DateTimeModel model2 = new DateTimeModel();
//            model2.setValue(date);
//            model2.setFromFormat(DateTimeModel.DD_MM_YYY);
//            model2.setToFormat(DateTimeModel.YYYYMMDD);
//            String reqdate = DateTimeUtils.parseTwoDateFormats(model2);
//
//
//            if (logFile != null) {
//                logFile.generateHeadLineLog(Constants.InsLoadRequestTag);
//            }
//            String userID = LoginSharedPref.getUsrId();
//            new CustomVolleyRequest.Builder()
//                    .with(this)
//                    .setUrl(URL + Constants.InsLoadRequestPHP)
//                    .setTag(Constants.InsLoadRequestTag)
//                    .setKeys(Constants.InsLoadRequestRequestKeys)
//                    .setValues(new String[]{headerNmeber, userID, StartEndDayProcessSharedPref.getUdpId(), getLoadRequestJson(), LoginSharedPref.getRouteId(), reqdate, commentnew, getString(R.string.datakey), LoginSharedPref.getRotCompanyCode()})
//                    .setListener(this)
//                    .setLogfile(true)
//                    .start();
//
//        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }
//    }

//    public void insertLoadRequestCallForConfirmation() {
//
//        if(logFile != null){
//            logFile.generateHeadLineLog(Constants.InsLoadRequestTag);
//        }
//        String userID = LoginSharedPref.getUsrId();
//        new CustomVolleyRequest.Builder()
//                .with(this)
//                .setUrl(URL + Constants.InsLoadRequestPHP)
//                .setTag(Constants.InsLoadRequestTag)
//                .setKeys(Constants.InsLoadRequestRequestKeys)
//                .setValues(new String[]{HeaderId,userID,StartEndDayProcessSharedPref.getUdpId(),getLoadRequestJsonConfirm(),LoginSharedPref.getRouteId(),"","",getString(R.string.datakey),LoginSharedPref.getRotCompanyCode()})
//                .setListener(this)
//                .setLogfile(true)
//                .start();
//    }
//    private String getLoadRequestJson(){
//        JSONObject obj;
//        JSONArray jsonArray = new JSONArray();
//        try {
//            loadRequestList = TempOffTakeSalesDetailTableAdapter.getNewLoadReqDetailsToSaveNew();
//            for (int i = 0; i < loadRequestList.size(); i++) {
//
//                if (!loadRequestList.get(i).getCaseQty().equals("0") || !loadRequestList.get(i).getPieceQty().equals("0")
//                       || !loadRequestList.get(i).getCurrentHqty().equals("0") || !loadRequestList.get(i).getCurrentLqty().equals("0")) {
//                    obj = new JSONObject();
//                  try {
////                    int totalQty = (Integer.parseInt(loadRequestList.get(i).getCaseQty()) * Integer.parseInt(loadRequestList.get(i).getHigherUpc())) + (Integer.parseInt(loadRequestList.get(i).getPieceQty()) * Integer.parseInt(loadRequestList.get(i).getLowerUpc()));
//                        double totalQty = ((Double.parseDouble(loadRequestList.get(i).getCaseQty()) * Integer.parseInt(loadRequestList.get(i).getHigherUpc())) + (Double.parseDouble(loadRequestList.get(i).getPieceQty()) * Integer.parseInt(loadRequestList.get(i).getLowerUpc())))
//                                + ((Double.parseDouble(loadRequestList.get(i).getCurrentHqty()) * Integer.parseInt(loadRequestList.get(i).getCurrentHupc())) + (Double.parseDouble(loadRequestList.get(i).getCurrentLqty()) * Integer.parseInt(loadRequestList.get(i).getCurrentLupc())));
//                        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(loadRequestList.get(i).getItemId()));
//
////                        String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalQty));
////                        int higheruomqty = Integer.parseInt(returnArrayH[1]);
////                        String HigherUOMname = returnArrayH[0];
////
////                        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
////                        int hloweruomqty = Integer.parseInt(returnArrayL[1]);
////                        String LowerUOMname = returnArrayL[0];
//
//                        //commented by minsha
////                    obj.put("prdID", loadRequestList.get(i).getItemId());
////                    obj.put("lrd_HQty", higheruomqty);
////                    obj.put("lrd_LQty", hloweruomqty);
////                    obj.put("lrd_apv_HQty", "");
////                    obj.put("lrd_apv_LQty", "");
////                    obj.put("totalQty", String.valueOf(totalQty));
////                    obj.put("apv_totalQty", "");
////                    obj.put("lrd_HUOM", loadRequestList.get(i).getSelectedHigherUom());
////                    obj.put("lrd_LUOM", loadRequestList.get(i).getSelectedLowerUom());
////                    obj.put("HigherPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(loadRequestList.get(i).getItemId(),HigherUOMname));
////                    obj.put("LowerPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(loadRequestList.get(i).getItemId(),LowerUOMname));
//
//                        obj.put("prdID", loadRequestList.get(i).getItemId());
//                        obj.put("lrd_HQty", loadRequestList.get(i).getCaseQty());
//                        obj.put("lrd_LQty", loadRequestList.get(i).getPieceQty());
//                        obj.put("lrd_apv_HQty", "");
//                        obj.put("lrd_apv_LQty", "");
//                        obj.put("totalQty", String.valueOf(totalQty));
//                        obj.put("apv_totalQty", "");
//                        obj.put("lrd_HUOM", loadRequestList.get(i).getSelectedHigherUom());
//                        obj.put("lrd_LUOM", loadRequestList.get(i).getSelectedLowerUom());
//                        obj.put("HigherPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(loadRequestList.get(i).getItemId(), loadRequestList.get(i).getSelectedHigherUom()));
//                        obj.put("LowerPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(loadRequestList.get(i).getItemId(), loadRequestList.get(i).getSelectedLowerUom()));
//
//                    } catch (JSONException e) {
//                        e.printStackTrace();
//                    }
//                    jsonArray.put(obj);
//                }
//            }
//        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }
//        return String.valueOf(jsonArray);
//
//    }
//    private String getLoadRequestJsonConfirm(){
//        JSONObject obj;
//        JSONArray jsonArray = new JSONArray();
//        try {
//            loadRequestList = LoadRequestDetailTableAdapter.getConfirmedItemDetailsNew(Id);
//            for (int i = 0; i < loadRequestList.size(); i++) {
//
//                if (!loadRequestList.get(i).getCaseQty().equals("0") || !loadRequestList.get(i).getPieceQty().equals("0")) {
//                    obj = new JSONObject();
//                    try {
//
//                        obj.put("prdID", loadRequestList.get(i).getItemId());
//                        obj.put("lrd_HQty", loadRequestList.get(i).getCaseQty());
//                        obj.put("lrd_LQty", loadRequestList.get(i).getPieceQty());
//                        obj.put("lrd_apv_HQty", "");
//                        obj.put("lrd_apv_LQty", "");
//                        obj.put("totalQty", loadRequestList.get(i).getTotalQty());
//                        obj.put("apv_totalQty", "");
//                        obj.put("lrd_HUOM", loadRequestList.get(i).getH_uom_id());
//                        obj.put("lrd_LUOM", loadRequestList.get(i).getL_uom_id());
//                        obj.put("HigherPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(loadRequestList.get(i).getItemId(), loadRequestList.get(i).getH_uom_id()));
//                        obj.put("LowerPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(loadRequestList.get(i).getItemId(), loadRequestList.get(i).getL_uom_id()));
//
//                    } catch (JSONException e) {
//                        e.printStackTrace();
//                    }
//                    jsonArray.put(obj);
//                }
//            }
//        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }
//        return String.valueOf(jsonArray);
//
//    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
//        try {
//            switch (String.valueOf(tag)) {
//                case Constants.InsLoadRequestTag:
//                    if (response.contains(Constants.JSON_NO_DATA)) {
//                        if (progressBar.isShowing() && !isFinishing()) {
//                            progressBar.dismiss();
//                        }
//                        if (logFile != null) {
//                            logFile.generateHeadLineLog(Constants.InsLoadRequestTag);
//                            logFile.generateKeyValueLog("Response", response);
//                        }
//                        showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
//                                getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadRequestTag, null);
//                    } else {
//                        try {
//                            if (progressBar.isShowing() && !isFinishing()) {
//                                progressBar.dismiss();
//                            }
//                            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsLoadRequestJson, Constants.JSON_ARRAY_RESULT);
//                            if (res.length > 0) {
//                                Loggable.d(res[0][1]);
//                                if (res[0][1].contains("Success")) {
//                                    if (logFile != null) {
//                                        logFile.generateHeadLineLog(Constants.InsLoadRequestTag);
//                                        logFile.generateKeyValueLog("Response", res[0][1]);
//                                    }
//                                    if (isPage.equals("addNew")) {
//                                        saveToDb("c");
//                                    } else if (isPage.equals("draft")) {
//                                        UpdateToDb(Id, "c");
//                                    } else if (isPage.equals("recent")) {
//                                        saveToDb("c");
//                                    } else if (isPage.equals("suggested")) {
//                                        saveToDb("c");
//                                    }
//
//                                    finish();
//
//                                } else {
//
//                                    if (logFile != null) {
//                                        logFile.generateHeadLineLog(Constants.InsLoadRequestTag);
//                                        logFile.generateKeyValueLog("Response", res[0][2]);
//                                    }
//                                    showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
//                                }
//                            }
//                        } catch (Exception e) {
//                            e.printStackTrace();
//                            if (logFile != null) {
//                                logFile.generateHeadLineLog(Constants.InsLoadRequestPHP);
//                                logFile.generateKeyValueLog("response", response);
//                                logFile.generateKeyValueLog("exception", e.toString());
//                            }
//
//                        }
//                    }
//                    break;
//
//                default:
//                    break;
//            }
//        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }


    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
//        switch (String.valueOf(tag)) {
//            case Constants.InsLoadRequestTag: {
//                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
//                if(logFile != null){
//                    logFile.generateHeadLineLog( Constants.InsLoadRequestPHP);
//                    logFile.generateKeyValueLog("Response", errorMessage);
//                }
//                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
//                    progressBar.dismiss();
//                }
//            }
//            break;
//        }
    }


    @Override
    public void SaveData(String Comment, String isPage, String date) {
//        try {
//            CheckNetworkStatus status = new CheckNetworkStatus(this);
//            if (status.isConnected() != null) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//                if (isPage.equals("draft")) {
//                    headerNmeber = HeaderId;
//                } else {
//                    headerNmeber = "LR" + LoginSharedPref.getRouteCode() + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
//                }
//
//                insertLoadRequestCall(Comment, date);
//            } else {
//
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "Constants.InsLoadRequestTag", null);
//
//            }
//        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }

    }

    @Override
    public void PlusPressed(int pos) {
        try {
            int itemExist = TempOffTakeSalesDetailTableAdapter.IsItemExistsInDb(loadRequestList.get(pos).getItemId());

            // for (int i = 0; i < loadRequestList.size(); i++) {
            if (itemExist > 0) {
//                    if (!(loadRequestList.get(i).getCaseQty().equals("0") && loadRequestList.get(i).getPieceQty().equals("0"))
//                            || !(loadRequestList.get(i).getCurrentHqty().equals("0") && loadRequestList.get(i).getCurrentLqty().equals("0")))
//            if(!(loadRequestList.get(i).getCaseQty().equals("0") && loadRequestList.get(i).getPieceQty().equals("0")))
                TempOffTakeSalesDetailTableAdapter.insertAllLoadRequestDetailofftake(loadRequestList.get(pos),transaction_id);
            } else if (!(loadRequestList.get(pos).getCaseQty().equals("0") && loadRequestList.get(pos).getPieceQty().equals("0"))
                    || !(loadRequestList.get(pos).getCurrentHqty().equals("0") && loadRequestList.get(pos).getCurrentLqty().equals("0"))) {
                TempOffTakeSalesDetailTableAdapter.insertAllLoadRequestDetailofftake(loadRequestList.get(pos),transaction_id);

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

            //}
      //  loadRequestDetailAdapter.notifyItemChanged(pos);
        }
    @Override
    public void PlusPressedDouble(int pos) {
        try {
            int itemExist = TempOffTakeSalesDetailTableAdapter.IsItemExistsInDb(loadRequestList.get(pos).getItemId());

            // for (int i = 0; i < loadRequestList.size(); i++) {
            if (itemExist > 0) {
//                    if (!(loadRequestList.get(i).getCaseQty().equals("0") && loadRequestList.get(i).getPieceQty().equals("0"))
//                            || !(loadRequestList.get(i).getCurrentHqty().equals("0") && loadRequestList.get(i).getCurrentLqty().equals("0")))
//            if(!(loadRequestList.get(i).getCaseQty().equals("0") && loadRequestList.get(i).getPieceQty().equals("0")))
                TempOffTakeSalesDetailTableAdapter.insertAllLoadRequestDetailofftake(loadRequestList.get(pos),transaction_id);
            } else if (!(loadRequestList.get(pos).getCaseQty().equals("0") && loadRequestList.get(pos).getPieceQty().equals("0"))
                    || !(loadRequestList.get(pos).getCurrentHqty().equals("0") && loadRequestList.get(pos).getCurrentLqty().equals("0"))) {
                TempOffTakeSalesDetailTableAdapter.insertAllLoadRequestDetailofftake(loadRequestList.get(pos),transaction_id);

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

            //}
      //  loadRequestDetailAdapter.notifyItemChanged(pos);
        }



    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);
        try {

            if (requestCode == 1) {
                if (resultCode == RESULT_OK) {
                    String Huom = data.getStringExtra("Huom");
                    String HuomVal = data.getStringExtra("HuomVal");
                    String Luom = data.getStringExtra("Luom");
                    String LuomVal = data.getStringExtra("LuomVal");
                    String AdjHuom = data.getStringExtra("AdjHuom");
                    String AdjHuomVal = data.getStringExtra("AdjHuomVal");
                    String AdjLuom = data.getStringExtra("AdjLuom");
                    String AdjLuomVal = data.getStringExtra("AdjLuomVal");
                    String Index = data.getStringExtra("Index");
                    String TotQty = data.getStringExtra("TotQty");
                    confirm(Huom, Luom, HuomVal, LuomVal, AdjHuomVal, AdjLuomVal, Integer.parseInt(Index), TotQty);


//
//                Intent intent = new Intent();
//                intent.putExtra("Huom", HigherUOMnameId);
//                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                intent.putExtra("Luom", LowerUOMnameId);
//                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
//                intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
//                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
//                intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
//                intent.putExtra("Index", String.valueOf(Index));
//
//                Log.d("tempTable", tempTable);
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public void confirm(String Huom,String Luom,String HuomVal, String LuomVal, String balHQty, String balLQty, int pos, String TotQty) {
        try {
            loadRequestList.get(pos).setCaseQty(HuomVal);
            loadRequestList.get(pos).setPieceQty(LuomVal);
            loadRequestList.get(pos).setOdd_TotalQty(TotQty);
            loadRequestList.get(pos).setSelectedHigherUom(Huom);
            loadRequestList.get(pos).setSelectedLowerUom(Luom);
            loadRequestList.get(pos).setHuomName(ItemsUOMTableAdapter.getSingleUomName(Huom));
            loadRequestList.get(pos).setLuomName(ItemsUOMTableAdapter.getSingleUomName(Luom));

//        TrInDetailLIst.get(index).setAdjQty(tranLHQty);
//        TrInDetailLIst.get(index).setLAdjQty(tranLQty);
//        TrInDetailLIst.get(index).setCsQty(balHQty);
//        TrInDetailLIst.get(index).setPcQty(balLQty);

            loadRequestDetailAdapter.notifyItemChanged(pos);
            PlusPressed(pos);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    @Override
    public void OpenPopup(int pos, int index) {
//        if (page.equals("addNew")) {
          //  if (!item_list.get(index).getSpec().equals("Y")) {
        try {
            OffTakeSalesFragment dialog = new OffTakeSalesFragment();
            Bundle bundle = new Bundle();
            bundle.putString("ItemCode", loadRequestList.get(pos).getItemCode());
            bundle.putString("ItemID", loadRequestList.get(pos).getItemId());
            bundle.putString("ItemName", loadRequestList.get(pos).getItemName());
//                bundle.putString("currHQty", loadRequestList.get(index).getCurrStkHUomQty());
//                bundle.putString("currLQty", loadRequestList.get(index).getCurrStkLUomQty());
//                bundle.putString("currHUom", loadRequestList.get(index).getCurrStkHUom());
//                bundle.putString("currLUom", loadRequestList.get(index).getCurrStkLUom());
            bundle.putString("trnOutHQty", loadRequestList.get(pos).getCaseQty());
            bundle.putString("trnOutLQty", loadRequestList.get(pos).getPieceQty());
            bundle.putString("trnOutHUom", loadRequestList.get(pos).getSelectedHigherUom());
            bundle.putString("trnOutLUom", loadRequestList.get(pos).getSelectedLowerUom());
            bundle.putString("weighingItem", loadRequestList.get(pos).getWeighingItem());
//                bundle.putString("balHQty", loadRequestList.get(index).getBalHUomQty());
//                bundle.putString("balLQty", loadRequestList.get(index).getBalLUomQty());
//                bundle.putString("balHUom", loadRequestList.get(index).getBalHUom());
//                bundle.putString("balLUom", loadRequestList.get(index).getBalLUom());
            bundle.putString("index", String.valueOf(index));
            bundle.putString("pos", String.valueOf(pos));
            dialog.setArguments(bundle);
            dialog.show(getSupportFragmentManager(), "AddItemDetail");
//            }
//            else{
//                Intent intent = new Intent(this, TransferOutBatchActivity.class);
//                intent.putExtra("page", "addNew");
//
//                intent.putExtra("ItemCode", item_list.get(index).getItemCode());
//                intent.putExtra("ItemID", item_list.get(index).getItmId());
//                intent.putExtra("ItemName", item_list.get(index).getItemName());
//                intent.putExtra("currHQty", item_list.get(index).getCurrStkHUomQty());
//                intent.putExtra("currLQty", item_list.get(index).getCurrStkLUomQty());
//                intent.putExtra("currHUom", item_list.get(index).getCurrStkHUom());
//                intent.putExtra("currLUom", item_list.get(index).getCurrStkLUom());
//                intent.putExtra("trnOutHQty", item_list.get(index).getTrnOutHUomQty());
//                intent.putExtra("trnOutLQty", item_list.get(index).getTrnOutLUomQty());
//                intent.putExtra("trnOutHUom", item_list.get(index).getTrnOutHUom());
//                intent.putExtra("trnOutLUom", item_list.get(index).getTrnOutLUom());
//                intent.putExtra("balHQty", item_list.get(index).getBalHUomQty());
//                intent.putExtra("balLQty", item_list.get(index).getBalLUomQty());
//                intent.putExtra("balHUom", item_list.get(index).getBalHUom());
//                intent.putExtra("balLUom", item_list.get(index).getBalLUom());
//                intent.putExtra("index", String.valueOf(index));
//                intent.putExtra("transferID","");
//                intent.putExtra("transDate", "");
//                intent.putExtra("transStatus","");
//                intent.putExtra("routeName","");
//                //  startActivity(intent);
//
//                startActivityForResult(intent,1);
//            }
//        } else {
//            if (item_list.get(index).getSpec().equals("Y")){
//                Intent intent = new Intent(this, TransferOutBatchActivity.class);
//                intent.putExtra("page", "addNew");
//
//                intent.putExtra("ItemCode", item_list.get(index).getItemCode());
//                intent.putExtra("ItemID", item_list.get(index).getItmId());
//                intent.putExtra("ItemName", item_list.get(index).getItemName());
//                intent.putExtra("currHQty", item_list.get(index).getCurrStkHUomQty());
//                intent.putExtra("currLQty", item_list.get(index).getCurrStkLUomQty());
//                intent.putExtra("currHUom", item_list.get(index).getCurrStkHUom());
//                intent.putExtra("currLUom", item_list.get(index).getCurrStkLUom());
//                intent.putExtra("trnOutHQty", item_list.get(index).getTrnOutHUomQty());
//                intent.putExtra("trnOutLQty", item_list.get(index).getTrnOutLUomQty());
//                intent.putExtra("trnOutHUom", item_list.get(index).getTrnOutHUom());
//                intent.putExtra("trnOutLUom", item_list.get(index).getTrnOutLUom());
//                intent.putExtra("balHQty", item_list.get(index).getBalHUomQty());
//                intent.putExtra("balLQty", item_list.get(index).getBalLUomQty());
//                intent.putExtra("balHUom", item_list.get(index).getBalHUom());
//                intent.putExtra("balLUom", item_list.get(index).getBalLUom());
//                intent.putExtra("index", String.valueOf(index));
//                intent.putExtra("transferID", transferID);
//                intent.putExtra("transDate", "");
//                intent.putExtra("transStatus", transStatus);
//                intent.putExtra("routeName", "");
//                //  startActivity(intent);
//
//                startActivityForResult(intent, 1);
//            }
//        }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void confirm(String tranHUom, String tranLUom, String tranHQty, String tranLQty, int pos, int index, String TotQty, String ItemID) {
        try {
            loadRequestList.get(pos).setCaseQty(tranHQty);
            loadRequestList.get(pos).setPieceQty(tranLQty);
            loadRequestList.get(pos).setOdd_TotalQty(TotQty);
            loadRequestList.get(pos).setSelectedHigherUom(tranHUom);
            loadRequestList.get(pos).setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(ItemID, tranHUom));
            loadRequestList.get(pos).setSelectedLowerUom(tranLUom);
            loadRequestList.get(pos).setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(ItemID, tranLUom));
            loadRequestList.get(pos).sethUomName(ItemsUOMTableAdapter.getSingleUomName(tranHUom));
            loadRequestList.get(pos).setlUomName(ItemsUOMTableAdapter.getSingleUomName(tranLUom));
            loadRequestDetailAdapter.notifyItemChanged(pos);
            loadRequestDetailAdapter.notifyDataSetChanged();

            PlusPressed(pos);
            loadRequestDetailAdapter.notifyDataSetChanged();
            loadRequestDetailAdapter.notifyItemChanged(pos);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
//        getRouteItemsNew("", 1, "normal","","","");
    }

}