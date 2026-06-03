package com.product.sfa.inventory.inventoryreconfirmation.inventoryreconnew;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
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

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutListener;
import com.product.sfa.inventory.inventoryreconfirmation.Approval.InvReconfirmationDetailApprovalActivity;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvRTemporaryBatchTableAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmBatchTableAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadtransfer.ItemApprovalStatusTableAdapter;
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
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationApprovalAdapter;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationNewItemAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;

public class InvReconfirmationDetailNewActivity extends AppCompatActivity implements TransferOutListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {
    public ProgressBar progressBar;
    RecyclerView rvItems;
    View inventView,footerWidget;
    TextView tvAppBarTitle,tvNoData,tv_btn_name,tvItemCount;
    Button tv_add_non_van_stk;
    InvReconfirmationDetailNewAdapter invReconfirmationAdapter;
    EditText etSearch;
    ImageView ivFilter, ivClear,ivDot;
    Button btnConfirm;
    RelativeLayout rl_Back,rlFilter,rlFilterDetail,rlClear;
    LinearLayout ll_cancel,liFilter;
    LanguageManager languageManager;
    String transferIdG = "", createdDate = "";
    String page,headerId;
    private ArrayList<InvReconfirmDataModel> item_list = new ArrayList<>();
    private ArrayList<InvReconfirmDataModel> item_list1 = new ArrayList<>();
    private ArrayList<StockDataModel> StockList = new ArrayList<>();
    private LogFile logFile;
    Handler handler = new Handler();

    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();

    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    ArrayList<InvReconfirmDataModel> selectedCustomers = new ArrayList<>();
    Animation fadeInAnimation;
    String filter = "N";
    boolean isSuccess = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            StockTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            InvReconfirmationHeaderTableAdapter.init(this);
            InvReconfirmationDetailTableAdapter.init(this);
            InvReconfirmationApprovalAdapter.init(this);
            InvReconfirmationNewItemAdapter.init(this);
            InvRTemporaryBatchTableAdapter.init(this);
            ItemApprovalStatusTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteDetailsTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            FilterTableAdapter.init(this);
            RouteTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            TempSerialAdjustTableAdapter.init(this);
            setContentView(R.layout.activity_inv_reconfirmation_detail_new);
            TempSerialAdjustTableAdapter.deleteDetail();
            getIntentValues();
            cast();
            initValuestoviews();
            initItemsRecylerView();
            lisners();
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }

    }
    @Override
    public void onResume() {
        super.onResume();
        if (!(isFinishing()) && !progressBar.isShowing()) {
            progressBar.setCancelable(false);
            progressBar.show();
        }
        getItemData();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                filteredData();
            }
        }, 1);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("page")) {
            page = getIntent().getStringExtra("page");
            headerId = getIntent().getStringExtra("headerId");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }

    }

    private void getItemData() {
        try {
            if (page.equals("addNew")) {
                getAddNewData();
                if (item_list.size() == 0) {
                    if(page.equals("header")){
                        btnConfirm.setEnabled(true);
                        btnConfirm.setAlpha(1.0f);
                    }
                    else {
                        btnConfirm.setEnabled(false);
                        btnConfirm.setAlpha(0.5f);
                    }
                } else {
                    btnConfirm.setEnabled(true);
                    btnConfirm.setAlpha(1.0f);
                }
            } else {
                getConfirmData();
            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }
    public Boolean isDataChangeInAddNew() {

        for (int i = 0; i < item_list.size(); i++) {
            try {
                if (item_list.get(i).getWeighing_item().equals("Y")) {
                    double phyqty = (Double.parseDouble(item_list.get(i).getPhyHQty()) *
                            Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getPhyHUom()))) +
                            (Double.parseDouble(item_list.get(i).getPhyLQty()) *
                                    Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getPhyLUom())));
                    double descqty = (Double.parseDouble(item_list.get(i).getDescHQty()) *
                            Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getDescHUom()))) +
                            (Double.parseDouble(item_list.get(i).getDescLQty()) *
                                    Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getDescLUom())));

                    if (!(phyqty == 0) || !(descqty == 0)) {
                        return true;
                    }
                }else{
                    int phyqty = (Integer.parseInt(item_list.get(i).getPhyHQty()) *
                            Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getPhyHUom()))) +
                            (Integer.parseInt(item_list.get(i).getPhyLQty()) *
                                    Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getPhyLUom())));
                    int descqty = (Integer.parseInt(item_list.get(i).getDescHQty()) *
                            Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getDescHUom()))) +
                            (Integer.parseInt(item_list.get(i).getDescLQty()) *
                                    Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getDescLUom())));

                    if (!(phyqty == 0) || !(descqty == 0)) {
                        return true;
                    }
                }
            }
            catch (Exception e){
                showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
            }

        }
        return false;
    }

    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        rl_Back = inventView.findViewById(R.id.rl_back);
        tvNoData = findViewById(R.id.tv_nodata_inv_reconfirmation);
        etSearch = findViewById(R.id.et_search_inv_reconfirmation);
        ivFilter = findViewById(R.id.iv_filter_inv_reconfirmation);
        ivDot = findViewById(R.id.iv_greendot_inv_reconfirmation);
        footerWidget = findViewById(R.id.footerLayout);
        btnConfirm = footerWidget.findViewById(R.id.btn_confirm_inv_reconfirmation);
        tv_btn_name = findViewById(R.id.tv_btn_name);
        ivClear = findViewById(R.id.iv_clear_inv_reconfirmation);
        tv_add_non_van_stk = footerWidget.findViewById(R.id.cv_addprt);
        tvItemCount = findViewById(R.id.tv_item_count);
        ll_cancel = findViewById(R.id.ll_cancel);
        rlFilter = findViewById(R.id.rl_filter_load_transfer);
        rlFilterDetail = findViewById(R.id.rl_filtering_section);
        liFilter = findViewById(R.id.ll_dropdown);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        new DismissKeyboard(this, findViewById(R.id.rl_inv_reconfirmation));
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        if (logFile == null)
            logFile = new LogFile(this);

    }


    private void initValuestoviews() {
        try {

        if (etSearch.getText().length() > 0) {
            ivClear.setVisibility(View.VISIBLE);
            rlFilter.setVisibility(View.GONE);
        } else {
            ivClear.setVisibility(View.INVISIBLE);
            rlFilter.setVisibility(View.VISIBLE);
        }
        rlFilterDetail.setVisibility(View.GONE);
            if (StartEndDayProcessSharedPref.getRot_EnableInvReconfApproval().equals("Y"))
                btnConfirm.setText(getResources().getString(R.string.send_approval));
            else
                btnConfirm.setText(getResources().getString(R.string.confirm));
            tvAppBarTitle.setText(getResources().getString(R.string.inv_reconfirmation));
            btnConfirm.setEnabled(true);
            btnConfirm.setAlpha(0.5f);
            if (page.equals("addNew")) {
                if (LoginSharedPref.getNonVanStockAllow().equals("Y") && LoginSharedPref.getVanStockExcessAllow().equals("Y"))
                    tv_add_non_van_stk.setVisibility(View.VISIBLE);
                else
                    tv_add_non_van_stk.setVisibility(View.INVISIBLE);

            } else
                tv_add_non_van_stk.setVisibility(View.INVISIBLE);
            if (page.equals("addNew")) {
                btnConfirm.setVisibility(View.VISIBLE);
            } else {
                btnConfirm.setVisibility(View.VISIBLE);
                btnConfirm.setText(getResources().getString(R.string.done));
                btnConfirm.setEnabled(true);
                btnConfirm.setAlpha(1.0f);

            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }


    private void initItemsRecylerView() {
        try {
            rvItems = findViewById(R.id.rv_items_inv_reconfirmation);
            setCustomerLayoutManager();
            invReconfirmationAdapter = new InvReconfirmationDetailNewAdapter(this, item_list, page, headerId);
            rvItems.setAdapter(invReconfirmationAdapter);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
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
    public void getConfirmData() {
        try {
            item_list.clear();
            ArrayList<InvReconfirmDataModel> list = new ArrayList<>();
            list = InvReconfirmationDetailTableAdapter.getAllInvReconfirmationDetails(String.valueOf(headerId));
            for (int i = 0; i < list.size(); i++) {
                InvReconfirmDataModel model = new InvReconfirmDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItmId()));
                } else {
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItmId()));
                }
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItmId()));
                model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getItmId()));
                model.setItmId(list.get(i).getItmId());
                model.setCurrStkHUom(list.get(i).getCurrStkHUom());
                model.setCurrStkLUom(list.get(i).getCurrStkLUom());
                model.setCurrStkHUomQty(list.get(i).getCurrStkHUomQty());
                model.setCurrStkLUomQty(list.get(i).getCurrStkLUomQty());
                model.setPhyHUom(list.get(i).getPhyHUom());
                model.setPhyLUom(list.get(i).getPhyLUom());
                model.setPhyHQty(list.get(i).getPhyHQty());
                model.setPhyLQty(list.get(i).getPhyLQty());
                model.setDescHUom(list.get(i).getDescHUom());
                model.setDescLUom(list.get(i).getDescLUom());
                model.setDescHQty(list.get(i).getDescHQty());
                model.setDescLQty(list.get(i).getDescLQty());
                model.setCatId(list.get(i).getCatId());
                model.setSubCatId(list.get(i).getSubCatId());
                model.setNewlyAdded(list.get(i).getNewlyAdded());
                model.setWeighing_item(list.get(i).getWeighing_item());
                item_list.add(model);
            }
            tvItemCount.setText(String.valueOf(item_list.size()));
            invReconfirmationAdapter.notifyDataSetChanged();
            setCategorySpinner();
        } catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }

    private void getAddNewData() {
        try {
            selectedCustomers.clear();
            item_list.clear();
            StockList.clear();

            item_list1.clear();
            item_list1=InvReconfirmationNewItemAdapter.getAllInvReconfirmationDetails();
            for (int i = 0; i < item_list1.size(); i++) {
                InvReconfirmDataModel model = new InvReconfirmDataModel();
                model.setItmId(item_list1.get(i).getItmId());

                if (languageManager.getLang().equals("en")) {
                    model.setItemName(item_list1.get(i).getItemName());
                } else {
                    model.setItemName(item_list1.get(i).getItemNameArabic());
                }
                model.setItemCode(item_list1.get(i).getItemCode());
                model.setCatId(item_list1.get(i).getCatId());
                model.setSubCatId(item_list1.get(i).getSubCatId());

                model.setCurrStkHUom(item_list1.get(i).getCurrStkHUom());
                model.setCurrStkLUom(item_list1.get(i).getCurrStkLUom());
                model.setCurrStkHUomQty(item_list1.get(i).getCurrStkHUomQty());
                model.setCurrStkLUomQty(item_list1.get(i).getCurrStkLUomQty());

                model.setDescHUom(item_list1.get(i).getDescHUom());
                model.setDescLUom(item_list1.get(i).getDescLUom());
                model.setDescLQty(item_list1.get(i).getDescLQty());
                model.setDescHQty(item_list1.get(i).getDescHQty());

                model.setPhyHQty(item_list1.get(i).getPhyHQty());
                model.setPhyLQty(item_list1.get(i).getPhyLQty());
                model.setPhyHUom(item_list1.get(i).getPhyHUom());
                model.setPhyLUom(item_list1.get(i).getPhyLUom());
                model.setNewlyAdded(item_list1.get(i).getNewlyAdded());//isVanStock
                model.setExcessOrShortage(item_list1.get(i).getExcessOrShortage());

                model.setIndex(String.valueOf(i));
                model.setSpec(RouteItemsTableAdapter.getSpec(item_list1.get(i).getItmId()));
                model.setWeighing_item(item_list1.get(i).getWeighing_item());

                selectedCustomers.add(model);
            }

            item_list.addAll(selectedCustomers);
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            tvItemCount.setText(String.valueOf(item_list.size()));
            invReconfirmationAdapter.notifyDataSetChanged();
            setCategorySpinner();

            if (item_list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
        } catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }
    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed()
    {
        try {

            FilterTableAdapter.clearAllFiltersForPage("InvReconfirm");
            if (page.equals("addNew")) {
                if (isDataChangeInAddNew()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes), getResources().getString(R.string.Discard), getResources().getString(R.string.no), "back", "");
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
                }
            }else {
                Intent intent = new Intent(InvReconfirmationDetailNewActivity.this, InventoryReconfirmationNewActivity.class);
                startActivity(intent);
                finish();
            }

        } catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }

    }
    private void lisners() {
        try {

            ll_cancel.setOnClickListener(view -> {
                spinnerFilter("0", "0");
                categoryList.clear();
                setCategorySpinner();
                filter = "N";
                rlFilterDetail.setVisibility(View.GONE);

            });
            rlFilter.setOnClickListener(view -> {
                if (rlFilterDetail.getVisibility() == View.VISIBLE) {
                    rlFilterDetail.setVisibility(View.GONE);
                } else {
                    rlFilterDetail.setVisibility(View.VISIBLE);
                }
            });
            rl_Back.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    FilterTableAdapter.clearAllFiltersForPage("InvReconfirm");
                    try {
                        finish();
                    } catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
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
                    invReconfirmationAdapter.updateList(filter(editable.toString().toLowerCase()));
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

            btnConfirm.setOnClickListener(view -> {
                btnConfirm.startAnimation(fadeInAnimation);
                if(page.equals("header")){
                    finish();
                }else {
                    if (!isData()) {
                        btnConfirm.setEnabled(true);
                        btnConfirm.setAlpha(0.5f);
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.kindly_confirm_all_the_items_to_continue), getResources().getString(R.string.ok), "", "", "");
                    } else {
                        btnConfirm.setEnabled(true);
                        btnConfirm.setAlpha(1.0f);
                        showAlertDialog("", getResources().getString(R.string.Do_you_want_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm", null);

                    }
                }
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

            tv_add_non_van_stk.setOnClickListener(v -> {
                tv_add_non_van_stk.startAnimation(fadeInAnimation);


                String id = "";
                for (int i = 0; i < item_list.size(); i++) {
                    id = id + item_list.get(i).getItmId();

                    if (i != item_list.size() - 1) {
                        id = id + ",";
                    }
                }
                Intent intent = new Intent(this, AddNonVanStkNewActivity.class);
                intent.putExtra("id", id);
                intent.putExtra("count", String.valueOf(item_list.size()));
                startActivityForResult(intent, 1);
                // finish();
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
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }


    }


    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if(resultCode == RESULT_OK) {

                page="addNew";
                getItemData();

            }
        }
    }
    public Boolean isData() {
        try {
            for (int i = 0; i < item_list.size(); i++) {
                if (item_list.get(i).getPhyHQty().equals("0") && item_list.get(i).getPhyLQty().equals("0") && item_list.get(i).getDescHQty().equals("0") && item_list.get(i).getDescHQty().equals("0")) {
                    return false;
                }
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
        return true;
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

            categoryAdapter = new SpinnerAdapter(InvReconfirmationDetailNewActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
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

            subCatAdapter = new SpinnerAdapter(InvReconfirmationDetailNewActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }

    private void spinnerFilter(String catId, String subCatId) {
        try {
            ArrayList<InvReconfirmDataModel> list = new ArrayList<>();
            for (int i = 0; i < item_list.size(); i++) {
                InvReconfirmDataModel model = item_list.get(i);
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
            invReconfirmationAdapter.updateList(list);
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }


    private void filteredData() {
        try {

            if (FilterTableAdapter.getAllFiltersForPage("InvReconfirm", getString(R.string.flt_type_cat)).size() > 0 ||
                    FilterTableAdapter.getAllFiltersForPage("InvReconfirm", getString(R.string.flt_type_subcat)).size() > 0) {
                ArrayList<InvReconfirmDataModel> list = new ArrayList<>();
                for (int i = 0; i < item_list.size(); i++) {
                    InvReconfirmDataModel model = item_list.get(i);
                    if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
                        list.add(model);
                    }
                }
                invReconfirmationAdapter.updateList(list);
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                if (list.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                }
                ivDot.setVisibility(View.VISIBLE);
            } else {
                invReconfirmationAdapter.updateList(item_list);
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                if (item_list.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                }
                ivDot.setVisibility(View.INVISIBLE);
            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("InvReconfirm", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("InvReconfirm", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<InvReconfirmDataModel> filter(String searchKey) {
        ArrayList<InvReconfirmDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            InvReconfirmDataModel model = item_list.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) || model.getItemCode().toLowerCase().contains(searchKey)) {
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

    @Override
    public void OpenPopup(int pos, int index) {
        try {
            if (page.equals("addNew")) {
                InvReconfirmNewFragment dialog = new InvReconfirmNewFragment();
                Bundle bundle = new Bundle();
                bundle.putString("ItemCode", item_list.get(index).getItemCode());
                bundle.putString("ItemID", item_list.get(index).getItmId());
                bundle.putString("ItemName", item_list.get(index).getItemName());
                bundle.putString("currHQty", item_list.get(index).getCurrStkHUomQty());
                bundle.putString("currLQty", item_list.get(index).getCurrStkLUomQty());
                bundle.putString("currHUom", item_list.get(index).getCurrStkHUom());
                bundle.putString("currLUom", item_list.get(index).getCurrStkLUom());
                bundle.putString("phyHQty", item_list.get(index).getPhyHQty());
                bundle.putString("phyLQty", item_list.get(index).getPhyLQty());
                bundle.putString("phyHUom", item_list.get(index).getPhyHUom());
                bundle.putString("phyLUom", item_list.get(index).getPhyLUom());
                bundle.putString("descHQty", item_list.get(index).getDescHQty());
                bundle.putString("descLQty", item_list.get(index).getDescLQty());
                bundle.putString("descHUom", item_list.get(index).getDescHUom());
                bundle.putString("descLUom", item_list.get(index).getDescLUom());
                bundle.putString("NewlyAdded", item_list.get(index).getNewlyAdded());
                bundle.putString("weighingItem", item_list.get(index).getWeighing_item());
                bundle.putString("index", String.valueOf(index));
                bundle.putString("pos", String.valueOf(pos));
                dialog.setArguments(bundle);
                dialog.show(getSupportFragmentManager(), "AddItemDetail");
            } else {

            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void confirm(String tranHUom, String tranLUom, String tranLHQty, String tranLQty, String balHUom, String balLUom, String balHQty, String balLQty, int pos, int index, String excess) {
        try {
            item_list.get(index).setPhyHUom(tranHUom);
            item_list.get(index).setPhyLUom(tranLUom);
            item_list.get(index).setPhyHQty(tranLHQty);
            item_list.get(index).setPhyLQty(tranLQty);
            item_list.get(index).setDescHUom(balHUom);
            item_list.get(index).setDescLUom(balLUom);
            item_list.get(index).setDescHQty(balHQty);
            item_list.get(index).setDescLQty(balLQty);
            item_list.get(index).setExcessOrShortage(excess);


            invReconfirmationAdapter.notifyItemChanged(pos);
            setCategorySpinner();
            if (!isData()) {
                btnConfirm.setEnabled(true);
                btnConfirm.setAlpha(0.5f);
            } else {
                btnConfirm.setEnabled(true);
                btnConfirm.setAlpha(1.0f);
            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Confirm")) {

            if (StartEndDayProcessSharedPref.getRot_EnableInvReconfApproval().equals("Y"))
                insertReconfirmationApproval();
            else
                insertReconfirmationPhpCall();

        }
        else if (String.valueOf(tag).equals("back")) {
            InvReconfirmationNewItemAdapter.deleteStockItemsData();
            FilterTableAdapter.clearAllFiltersForPage("InvReconfirm");
            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    public void insertReconfirmationPhpCall() {
        try {

            transferIdG = "TRN_" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);

            createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.InsInventoryReconfirmationPHP)
                    .setTag(Constants.InsInventoryReconfirmationTag)
                    .setKeys(Constants.InsInventoryReconfirmationRequestKeys)
                    .setValues(new String[]{transferIdG, createdDate, LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), getInvReconfirmJson(), getInvReconfirmBatchJson(), LoginSharedPref.getRotCompanyCode()})
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .start();
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }

    }
    public void insertReconfirmationApproval() {
        try {

            transferIdG = "TRN_" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);

            createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.PostInvReconfApprovalPHP)
                    .setTag(Constants.PostInvReconfApprovalTag)
                    .setKeys(Constants.PostInvReconfApprovalKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId(), createdDate, "", getInvReconfirmJson(), LoginSharedPref.getRotCompanyCode(), getInvReconfirmBatchJson()})
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .start();
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }

    }
    private String getInvReconfirmBatchJson() {
        JSONArray jsonArray = new JSONArray();//null;
        try {
            ArrayList<BatchArrayList> data = InvReconfirmBatchTableAdapter.getAllBatchDataForUpload();
            JSONObject obj;
            jsonArray = new JSONArray();
            for (int i = 0; i < data.size(); i++) {
                obj = new JSONObject();
                try {
                    obj.put("PrdID", data.get(i).getItemId());
                    obj.put("BatchNum", data.get(i).getBatchNumber());
                    obj.put("BatchQty", data.get(i).getBatchQty());
                    obj.put("AdjQty", data.get(i).getAdjQty());
                    obj.put("PhyStk", data.get(i).getPhy_stk());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
        return String.valueOf(jsonArray);
    }

    private String getInvReconfirmJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < item_list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("PrdID", item_list.get(i).getItmId());
                obj.put("HUOM", item_list.get(i).getCurrStkHUom());
                obj.put("HQTY", item_list.get(i).getCurrStkHUomQty());
                obj.put("LUOM", item_list.get(i).getCurrStkLUom());
                obj.put("LQTY", item_list.get(i).getCurrStkLUomQty());
                obj.put("PhyHUOM", item_list.get(i).getPhyHUom());
                obj.put("PhyHQTY", item_list.get(i).getPhyHQty());
                obj.put("PhyLUOM", item_list.get(i).getPhyLUom());
                obj.put("PhyLQTY", item_list.get(i).getPhyLQty());
                obj.put("DescHUOM", item_list.get(i).getDescHUom());
                obj.put("DescHQTY", item_list.get(i).getDescHQty());
                obj.put("DescLUOM", item_list.get(i).getDescLUom());
                obj.put("DescLQTY", item_list.get(i).getDescLQty());
                obj.put("Isvanstockitms", item_list.get(i).getNewlyAdded());
                obj.put("IsExcessOrShortage", item_list.get(i).getExcessOrShortage());
                obj.put("HeaderID", "");


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("TransferOutItemsJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }



    public void saveToDB() {

        android.database.sqlite.SQLiteDatabase dbOuter = DatabaseHelper.getInstance(this).getWritableDatabase();
        dbOuter.beginTransaction();
        try {
            int i = 0;
            InvReconfirmDataModel model = new InvReconfirmDataModel();
            model.setTransferCode(transferIdG);
            model.setDate(createdDate);
;
            int pkey = InvReconfirmationHeaderTableAdapter.insertAllHeaderData(dbOuter,model);
            if (pkey > 0) {
                StockBatchTableAdapter.deleteTempTable(dbOuter);
                StockTableAdapter.deleteStockItemsData(dbOuter);
                ArrayList<InvReconfirmDataModel> Dmodel = new ArrayList<>();
                for (i = 0; i < item_list.size(); i++) {
                    InvReconfirmDataModel list = new InvReconfirmDataModel();
                    list.setTrnOut_header_id(String.valueOf(pkey));
                    list.setTransferCode(transferIdG);
                    list.setCurrStkHUomQty(item_list.get(i).getCurrStkHUomQty());
                    list.setCurrStkLUomQty(item_list.get(i).getCurrStkLUomQty());
                    list.setCurrStkHUom(item_list.get(i).getCurrStkHUom());
                    list.setCurrStkLUom(item_list.get(i).getCurrStkLUom());
                    list.setPhyHQty(item_list.get(i).getPhyHQty());
                    list.setPhyLQty(item_list.get(i).getPhyLQty());
                    list.setPhyHUom(item_list.get(i).getPhyHUom());
                    list.setPhyLUom(item_list.get(i).getPhyLUom());
                    list.setDescHQty(item_list.get(i).getDescHQty());
                    list.setDescLQty(item_list.get(i).getDescLQty());
                    list.setDescHUom(item_list.get(i).getDescHUom());
                    list.setDescLUom(item_list.get(i).getDescLUom());
                    list.setItmId(item_list.get(i).getItmId());
                    list.setCatId(item_list.get(i).getCatId());
                    list.setSubCatId(item_list.get(i).getSubCatId());
                    list.setNewlyAdded(item_list.get(i).getNewlyAdded());
                    list.setExcessOrShortage(item_list.get(i).getExcessOrShortage());
                    list.setWeighing_item(item_list.get(i).getWeighing_item());

                    if (item_list.get(i).getWeighing_item().equals("Y")) {
                        double tranOutqty = (Double.parseDouble(item_list.get(i).getDescHQty()) *
                                Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter, item_list.get(i).getItmId(), item_list.get(i).getDescHUom()))) +
                                (Double.parseDouble(item_list.get(i).getDescLQty()) *
                                        Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter, item_list.get(i).getItmId(), item_list.get(i).getDescLUom())));

                        list.setTotalDesc(String.valueOf(tranOutqty));
                        Dmodel.add(list);

                        double phyQty = (Double.parseDouble(item_list.get(i).getPhyHQty()) *
                                Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter, item_list.get(i).getItmId(), item_list.get(i).getPhyHUom()))) +
                                (Double.parseDouble(item_list.get(i).getPhyLQty()) *
                                        Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter, item_list.get(i).getItmId(), item_list.get(i).getPhyLUom())));

                        StockTableAdapter.InsertTransferInDb(dbOuter, item_list.get(i).getItmId(), phyQty);
                    } else {
                        int tranOutqty = (Integer.parseInt(item_list.get(i).getDescHQty()) *
                                Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter, item_list.get(i).getItmId(), item_list.get(i).getDescHUom()))) +
                                (Integer.parseInt(item_list.get(i).getDescLQty()) *
                                        Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter, item_list.get(i).getItmId(), item_list.get(i).getDescLUom())));

                        list.setTotalDesc(String.valueOf(tranOutqty));
                        Dmodel.add(list);

                        int phyQty = (Integer.parseInt(item_list.get(i).getPhyHQty()) *
                                Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter, item_list.get(i).getItmId(), item_list.get(i).getPhyHUom()))) +
                                (Integer.parseInt(item_list.get(i).getPhyLQty()) *
                                        Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter, item_list.get(i).getItmId(), item_list.get(i).getPhyLUom())));

                        StockTableAdapter.InsertTransferIn(dbOuter, item_list.get(i).getItmId(), phyQty);
                    }

                    ArrayList<BatchArrayList> model2 = InvReconfirmBatchTableAdapter.getAllBatchDataLoad(dbOuter, item_list.get(i).getItmId());
                    for (int j = 0; j < model2.size(); j++) {

                        StockBatchTableAdapter.InsertTransferIn(dbOuter, item_list.get(i).getItmId(), model2.get(j).getBatchNumber(), model2.get(j).getPhy_stk(), model2.get(j).getBatch_Date(), model2.get(j).getBatch_Uom(), model2.get(j).getDsp_serial_id(), item_list.get(i).getSpec(), item_list.get(i).getWeighing_item());
                    }
                }

                InvReconfirmationDetailTableAdapter.insertAllDetailsData(dbOuter, Dmodel);
                InvReconfirmationNewItemAdapter.deleteStockItemsData(dbOuter);

                ArrayList<BatchArrayList> list = InvReconfirmBatchTableAdapter.getAllBatchDataToSave(dbOuter);
                InvRTemporaryBatchTableAdapter.insertAllDetailsData(dbOuter, list, pkey);
                dbOuter.setTransactionSuccessful();
                isSuccess= true;
            }
//


        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        } finally {
            if (dbOuter.inTransaction()) {
                dbOuter.endTransaction();
            }
        }
        if (isSuccess) {
            insertVanStockPhp();  // ✅ SAFE
        }
    }
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.InsInventoryReconfirmationTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }

                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadTransferGoodTag, null);
                } else {

                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsInventoryReconfirmationJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][0].equals("1")) {
                                saveToDB();

                            } else {
                                if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                                    progressBar.dismiss();
                                }
                                if (logFile != null) {
                                    logFile.generateHeadLineLog(Constants.InsTransferOutTag);
                                    logFile.generateKeyValueLog("Response", res[0][2]);
                                }
                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                            }
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Inv reconfirmation insertion php : " + Constants.InsInventoryReconfirmationPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                break;
            }
            case Constants.InsVanStockTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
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
                        if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsVanStockJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            Loggable.d(res[0][1]);
                            if (res[0][1].contains("Success")) {

                                if (logFile != null) {
                                    logFile.generateHeadLineLog(Constants.InsVanStockTag);
                                    logFile.generateKeyValueLog("Response", res[0][1]);
                                }
                                Intent intent = new Intent(InvReconfirmationDetailNewActivity.this, InventoryReconfirmationNewActivity.class);
                                startActivity(intent);
                                finish();

                            } else {

                                if (logFile != null) {
                                    logFile.generateHeadLineLog(Constants.InsVanStockTag);
                                    logFile.generateKeyValueLog("Response", res[0][2]);
                                }
                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                            }
                        }

                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Van stock insertion php : " + Constants.InsVanStockPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                break;
            }

            case Constants.PostInvReconfApprovalTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }

                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadTransferGoodTag, null);
                }
                else {

                    try {
                        if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.PostInvReconfApprovalJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][0].equals("1")) {
                                String TransID=res[0][3];

                                ArrayList<InvReconfirmDataModel> Dmodel = new ArrayList<>();
                                for (int i = 0; i < item_list.size(); i++) {
                                    InvReconfirmDataModel list = new InvReconfirmDataModel();
                                    // list.setTrnOut_header_id(String.valueOf(pkey));
                                    list.setTransferCode(transferIdG);
                                    list.setCurrStkHUomQty(item_list.get(i).getCurrStkHUomQty());
                                    list.setCurrStkLUomQty(item_list.get(i).getCurrStkLUomQty());
                                    list.setCurrStkHUom(item_list.get(i).getCurrStkHUom());
                                    list.setCurrStkLUom(item_list.get(i).getCurrStkLUom());
                                    list.setPhyHQty(item_list.get(i).getPhyHQty());
                                    list.setPhyLQty(item_list.get(i).getPhyLQty());
                                    list.setPhyHUom(item_list.get(i).getPhyHUom());
                                    list.setPhyLUom(item_list.get(i).getPhyLUom());
                                    list.setDescHQty(item_list.get(i).getDescHQty());
                                    list.setDescLQty(item_list.get(i).getDescLQty());
                                    list.setDescHUom(item_list.get(i).getDescHUom());
                                    list.setDescLUom(item_list.get(i).getDescLUom());
                                    list.setItmId(item_list.get(i).getItmId());
                                    list.setCatId(item_list.get(i).getCatId());
                                    list.setSubCatId(item_list.get(i).getSubCatId());
                                    list.setNewlyAdded(item_list.get(i).getNewlyAdded());
                                    list.setSpec(item_list.get(i).getSpec());
                                    list.setWeighing_item(item_list1.get(i).getWeighing_item());
                                    if(item_list1.get(i).getWeighing_item().equals("Y")) {
                                        double phyStck = (Double.parseDouble(item_list.get(i).getPhyHQty()) *
                                                Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getPhyHUom()))) +
                                                (Double.parseDouble(item_list.get(i).getPhyLQty()) *
                                                        Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getPhyLUom())));

                                        double currStk = (Double.parseDouble(item_list.get(i).getCurrStkHUomQty()) *
                                                Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getCurrStkHUom()))) +
                                                (Double.parseDouble(item_list.get(i).getCurrStkLUomQty()) *
                                                        Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getCurrStkLUom())));
                                        if (currStk < phyStck) {
                                            list.setExcessOrShortage("E");
                                        } else {
                                            list.setExcessOrShortage("S");
                                        }
                                        if (currStk < phyStck) {
                                            list.setExcessOrShortage("E");
                                        }
                                        double tranOutqty = (Double.parseDouble(item_list.get(i).getDescHQty()) *
                                                Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getDescHUom()))) +
                                                (Double.parseDouble(item_list.get(i).getDescLQty()) *
                                                        Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getDescLUom())));

                                        list.setTotalDesc(String.valueOf(tranOutqty));
                                        Dmodel.add(list);
                                    }
                                    else{
                                        int phyStck = (Integer.parseInt(item_list.get(i).getPhyHQty()) *
                                                Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getPhyHUom()))) +
                                                (Integer.parseInt(item_list.get(i).getPhyLQty()) *
                                                        Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getPhyLUom())));

                                        int currStk = (Integer.parseInt(item_list.get(i).getCurrStkHUomQty()) *
                                                Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getCurrStkHUom()))) +
                                                (Integer.parseInt(item_list.get(i).getCurrStkLUomQty()) *
                                                        Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getCurrStkLUom())));
                                        if (currStk < phyStck) {
                                            list.setExcessOrShortage("E");
                                        } else {
                                            list.setExcessOrShortage("S");
                                        }
                                        if (currStk < phyStck) {
                                            list.setExcessOrShortage("E");
                                        }
                                        int tranOutqty = (Integer.parseInt(item_list.get(i).getDescHQty()) *
                                                Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getDescHUom()))) +
                                                (Integer.parseInt(item_list.get(i).getDescLQty()) *
                                                        Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getDescLUom())));

                                        list.setTotalDesc(String.valueOf(tranOutqty));
                                        Dmodel.add(list);
                                    }
                                }
                                InvReconfirmationApprovalAdapter.insertAllDetailsData(Dmodel);


                                ItemApprovalStatusTableAdapter.deleteApprovalTable();
                                Intent intent = new Intent(this, InventoryReconfirmationDetailApprovalNewActivity.class);

                                intent.putExtra("headerId", transferIdG);
                                intent.putExtra("TransID", TransID);
                                intent.putExtra("page", "Approvel");
                                // intent.putExtra("type", "Good");
                                startActivity(intent);
                                finish();
                            }
                            finish();

                        } else {

                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.InsTransferOutTag);
                                logFile.generateKeyValueLog("Response", res[0][2]);
                            }
                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Inv reconfirmation approval php :" + Constants.PostInvReconfApprovalPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }



            default:
                break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.InsInventoryReconfirmationTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsInventoryReconfirmationPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
            case Constants.InsVanStockTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "PostInvReconfApprovalPHP", null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsVanStockPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
            case Constants.PostInvReconfApprovalTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.PostInvReconfApprovalPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
        }
    }
    public void insertVanStockPhp() {
        try {
            progressBar.setCancelable(false);
            progressBar.setTitle(getResources().getString(R.string.Please_wait));
            progressBar.setDescription(getResources().getString(R.string.Sync_VanStock));

            if (!(isFinishing()) && !progressBar.isShowing()) {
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
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getVanStockItemsJson(), LoginSharedPref.getRouteId(), getString(R.string.datakey), getVanStockBatchJson(), LoginSharedPref.getRotCompanyCode()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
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
                String newDateString = "";
                BatchArrayList batch = vanStockList.get(j);
                String d = batch.getBatch_Date();

                // Log the value of d before parsing
//                Log.d("DateDebug", "Batch Date: " + d);

                // Use the correct input format matching the logged date
                SimpleDateFormat inputFormat = new SimpleDateFormat("dd MMM yy", Locale.ENGLISH);
                SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);

                try {
                    if (d != null && !d.isEmpty()) {
                        Date date = inputFormat.parse(d);
                        newDateString = outputFormat.format(date);
                        Log.d("DateDebug", "Formatted Date: " + newDateString);
                    }
                } catch (ParseException e) {
                    Log.e("DateParsingError", "Error parsing date: " + d, e);
                    newDateString = "0000-00-00";  // Assign a default or handle gracefully
                }



                String uniqueKey = batch.getBatch_Code() + newDateString + batch.getItemId() + batch.getLiQty();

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
}