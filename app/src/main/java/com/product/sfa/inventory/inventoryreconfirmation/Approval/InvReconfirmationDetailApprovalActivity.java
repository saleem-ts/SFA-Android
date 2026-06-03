package com.product.sfa.inventory.inventoryreconfirmation.Approval;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutListener;
import com.product.sfa.inventory.inventoryreconfirmation.AddNonVanStkActivity;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvRTemporaryBatchTableAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmBatchTableAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmFragment;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.NonVanStkBatchTemporaryTableAdapter;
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
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationApprovalAdapter;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationNewItemAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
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

import java.util.ArrayList;
import java.util.HashSet;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetInvReconfApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetInvReconfApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.GetInvTransReqApprovalHeaderStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetInvTransReqApprovalHeaderStatusTag;
import static com.product.sfa.utils.volley.Constants.GetLodTransReqApprovalHeaderStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetLodTransReqApprovalHeaderStatusTag;
import static com.product.sfa.utils.volley.Constants.GetLodtransRequestApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetLodtransRequestApprovalStatusTag;

public class InvReconfirmationDetailApprovalActivity extends AppCompatActivity  implements TransferOutListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {

    public ProgressBar progressBar;
    RecyclerView rvItems;
    View inventView;
    TextView tvAppBarTitle,tvNoData,tv_currstock,fin_qty,tv_status;
    CardView tv_add_non_van_stk;
    InvReconfirmationDetailApprovalAdapter invReconfirmationAdapter;
    EditText etSearch;
    ImageView ivFilter, ivClear,ivDot;
    Button btnProceed;

    RelativeLayout rl_Back,rl_refresh;
    LanguageManager languageManager;
    String transferIdG = "", createdDate = "";
    String page,headerId,TransID;
    private ArrayList<InvReconfirmDataModel> item_list = new ArrayList<>();
    private ArrayList<InvReconfirmDataModel> item_list1 = new ArrayList<>();
    private ArrayList<BatchArrayList> item_list3 = new ArrayList<>();

    private ArrayList<StockDataModel> StockList = new ArrayList<>();
    private LogFile logFile;
    Handler handler = new Handler();
    String status ="";

    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    String prd_ID,prd_Name,prd_Code,catId,SubCatId;
    ArrayList<InvReconfirmDataModel> selectedCustomers = new ArrayList<>();
    Animation fadeInAnimation;

    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        StockTableAdapter.init(this);
        NonVanStkBatchTemporaryTableAdapter.init(this);
        InvReconfirmationHeaderTableAdapter.init(this);
        InvReconfirmationDetailTableAdapter.init(this);
        ItemApprovalStatusTableAdapter.init(this);
        InvReconfirmationApprovalAdapter.init(this);
        InvReconfirmationNewItemAdapter.init(this);
        InvRTemporaryBatchTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        RouteDetailsTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        FilterTableAdapter.init(this);
        RouteTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        setContentView(R.layout.activity_inv_reconfirmation_detail_approval);
        getIntentValues();
        cast();
        initValuestoviews();
        initItemsRecylerView();
        lisners();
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("page")) {
            page = getIntent().getStringExtra("page");
            headerId = getIntent().getStringExtra("headerId");
            TransID = getIntent().getStringExtra("TransID");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent)
            );
        }

    }

    private void getItemData() {
        getConfirmData();
    }

    @Override
    public void onBackPressed()
    {
        try {
            if (page.equals("addNew")) {
                if (isDataChangeInAddNew()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes), getResources().getString(R.string.Discard), getResources().getString(R.string.no), "back", "");
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
                }
            }else {
                finish();
            }

        }catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

    }

    public Boolean isDataChangeInAddNew() {

        for (int i = 0; i < item_list.size(); i++) {
            try {
                if(item_list.get(i).getWeighing_item().equals("Y")) {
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
                }
                else{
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
            }catch (Exception e){
                showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
            }

        }
        return false;
    }

    private void cast() {
        try{
        inventView = findViewById(R.id.abl_customer_selection);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        rl_Back = inventView.findViewById(R.id.rl_back);
        tvNoData = findViewById(R.id.tv_nodata_inv_reconfirmation);
        etSearch = findViewById(R.id.et_search_inv_reconfirmation);
        ivFilter = findViewById(R.id.iv_filter_inv_reconfirmation);
        ivDot = findViewById(R.id.iv_greendot_inv_reconfirmation);
        ivClear = findViewById(R.id.iv_clear_inv_reconfirmation);
        tv_add_non_van_stk = findViewById(R.id.cv_addprt);
        tv_currstock = findViewById(R.id.tv_currstock);
        fin_qty = findViewById(R.id.fin_qty);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        new DismissKeyboard(this, findViewById(R.id.rl_inv_reconfirmation));
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        btnProceed = findViewById(R.id.btn_proceed_return_detail);
        if (logFile == null)
            logFile = new LogFile(this);
        rl_refresh = findViewById(R.id.rl_refresh);
        tv_status = findViewById(R.id.tv_pending_approval);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }


    private void initValuestoviews() {
        tvAppBarTitle.setText(getResources().getString(R.string.inv_reconfirmation));

        if (LoginSharedPref.getIsSystemStkEnable().equals("N")){
            tv_currstock.setVisibility(View.INVISIBLE);
            fin_qty.setVisibility(View.INVISIBLE);
        }
        else{
            tv_currstock.setVisibility(View.VISIBLE);
            fin_qty.setVisibility(View.VISIBLE);
         }
    }


    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_items_inv_reconfirmation);
        setCustomerLayoutManager();
        invReconfirmationAdapter = new InvReconfirmationDetailApprovalAdapter(this, item_list,page);
        rvItems.setAdapter(invReconfirmationAdapter);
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
            list = InvReconfirmationApprovalAdapter.getAllInvReconfirmationDetails(String.valueOf(headerId));
            for (int i = 0; i < list.size(); i++) {
                InvReconfirmDataModel model = new InvReconfirmDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItmId()));
                } else {
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItmId()));
                }
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItmId()));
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
                model.setSpec(list.get(i).getSpec());
                model.setApproval_status("");
                model.setHeaderId("");
                model.setWeighing_item(list.get(i).getWeighing_item());
                if (ItemApprovalStatusTableAdapter.IsItemExistsInDbSales(list.get(i).getItmId())>0) {
                    String priceChangeStatus = ItemApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getItmId());
                    String headerID = ItemApprovalStatusTableAdapter.getHeaderID(list.get(i).getItmId());
                    if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                        model.setApproval_status("");
                        model.setHeaderId(headerID);

                    } else {
                        model.setApproval_status(priceChangeStatus);
                        model.setHeaderId(headerID);

                    }
                }

                if(list.get(i).getWeighing_item().equals("Y")) {
                    double phyStck = (Double.parseDouble(list.get(i).getPhyHQty()) *
                            Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItmId(), list.get(i).getPhyHUom()))) +
                            (Double.parseDouble(list.get(i).getPhyLQty()) *
                                    Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItmId(), list.get(i).getPhyLUom())));

                    double currStk = (Double.parseDouble(list.get(i).getCurrStkHUomQty()) *
                            Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItmId(), list.get(i).getCurrStkHUom()))) +
                            (Double.parseDouble(list.get(i).getCurrStkLUomQty()) *
                                    Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItmId(), list.get(i).getCurrStkLUom())));
                    if (currStk<phyStck){
                        model.setExcessOrShortage("E");
                    }
                    else {
                        model.setExcessOrShortage("S");
                    }
                }
                else{
                    int phyStck = (Integer.parseInt(list.get(i).getPhyHQty()) *
                            Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItmId(), list.get(i).getPhyHUom()))) +
                            (Integer.parseInt(list.get(i).getPhyLQty()) *
                                    Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItmId(), list.get(i).getPhyLUom())));

                    int currStk = (Integer.parseInt(list.get(i).getCurrStkHUomQty()) *
                            Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItmId(), list.get(i).getCurrStkHUom()))) +
                            (Integer.parseInt(list.get(i).getCurrStkLUomQty()) *
                                    Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItmId(), list.get(i).getCurrStkLUom())));
                    if (currStk<phyStck){
                        model.setExcessOrShortage("E");
                    }
                    else {
                        model.setExcessOrShortage("S");
                    }
                }

                item_list.add(model);
            }
            invReconfirmationAdapter.notifyDataSetChanged();
            setCategorySpinner();
        }catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");

        }
    }

    private void lisners() {
        try{
        rl_Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                try {
                    if (page.equals("addNew")) {
                        if (isDataChangeInAddNew()) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes), getResources().getString(R.string.Discard), getResources().getString(R.string.no), "back", "");
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
                        }
                    }else {
                        finish();
                    }
                }catch (Exception e){
                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
                }
            }

        });
        rl_refresh.setOnClickListener(view -> {
            getApprovalStatus();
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

        btnProceed.setOnClickListener(view -> {
            btnProceed.startAnimation(fadeInAnimation);

            if (!isData()) {
                btnProceed.setEnabled(true);
                btnProceed.setAlpha(0.5f);
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.all_items_are_rejected), getResources().getString(R.string.ok), "", "","");
            }else {
                btnProceed.setEnabled(true);
                btnProceed.setAlpha(1.0f);
                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm", null);

            }
        });

        ivFilter.setOnClickListener(v -> {
            //dl_filter.openDrawer(GravityCompat.END);
            Intent intent = new Intent(this, FilterActivity.class);
            intent.putExtra("fromPage", "InvReconfirm");
            intent.putExtra("customer_id", "0");
            intent.putExtra("transaction_id", "0");
            startActivity(intent);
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void getApprovalStatus() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(getApplicationContext())
                    .setUrl(URLNEW + GetInvTransReqApprovalHeaderStatusPHP)
                    .setTag(GetInvTransReqApprovalHeaderStatusTag)
                    .setKeys(Constants.GetInvTransReqApprovalHeaderStatusKeys)
                    .setValues(new String[]{TransID, LoginSharedPref.getUsrId()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", Constants.UserListTag,"");
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
        int x=0;
            for (int i = 0; i < item_list.size(); i++) {
                if (item_list.get(i).getApproval_status().equals("Rejected") ) {
                    x++;
                }
            }
        if (x==item_list.size()){
            return false;
        }
        else
            return true;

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

        categoryAdapter = new SpinnerAdapter(InvReconfirmationDetailApprovalActivity.this, categoryList);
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

        subCatAdapter = new SpinnerAdapter(InvReconfirmationDetailApprovalActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<InvReconfirmDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            InvReconfirmDataModel model = item_list.get(i);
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
        invReconfirmationAdapter.updateList(list);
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
        try{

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
            invReconfirmationAdapter.updateList(item_list);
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try{
        if (String.valueOf(tag).equals("Confirm")) {
            insertReconfirmationPhpCall();

        } else if (String.valueOf(tag).equals("back")) {
            InvReconfirmationNewItemAdapter.deleteStockItemsData();
            FilterTableAdapter.clearAllFiltersForPage("InvReconfirm");
            finish();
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

    public void insertReconfirmationPhpCall() {
        try{

//        String vanToVanseq= RouteTableAdapter.GetNextVanToVanSequence();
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
                .setValues(new String[]{headerId,createdDate,LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId(),getInvReconfirmJson(),getInvReconfirmBatchJson(),LoginSharedPref.getRotCompanyCode()})
                .setListener(this)
                .setLogfile(true)
                .setFullResponsePrint(true)
                .start();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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

        ArrayList<InvReconfirmDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            InvReconfirmDataModel model = item_list.get(i);
            if (model.getApproval_status().equals("Rejected"))
            {}
            else {
                list.add(model);}
            }

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
        //    if (!item_list.get(i).getApproval_status().equals("Rejected")){
            try {
                    obj.put("PrdID", list.get(i).getItmId());
                    obj.put("HUOM", list.get(i).getCurrStkHUom());
                    obj.put("HQTY", list.get(i).getCurrStkHUomQty());
                    obj.put("LUOM", list.get(i).getCurrStkLUom());
                    obj.put("LQTY", list.get(i).getCurrStkLUomQty());
                    obj.put("PhyHUOM", list.get(i).getPhyHUom());
                    obj.put("PhyHQTY", list.get(i).getPhyHQty());
                    obj.put("PhyLUOM", list.get(i).getPhyLUom());
                    obj.put("PhyLQTY", list.get(i).getPhyLQty());
                    obj.put("DescHUOM", list.get(i).getDescHUom());
                    obj.put("DescHQTY", list.get(i).getDescHQty());
                    obj.put("DescLUOM", list.get(i).getDescLUom());
                    obj.put("DescLQTY", list.get(i).getDescLQty());
                    obj.put("Isvanstockitms", list.get(i).getNewlyAdded());
                    obj.put("IsExcessOrShortage", list.get(i).getExcessOrShortage());
                    obj.put("HeaderID", list.get(i).getHeaderId());


            } catch (JSONException e) {
                e.printStackTrace();
            }
          //  }
            jsonArray.put(obj);
        }
        Loggable.d("TransferOutItemsJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }



    public void saveToDB() {
        try {
            InvReconfirmDataModel model = new InvReconfirmDataModel();
            model.setTransferCode(headerId);
            model.setDate(createdDate);

            int pkey = InvReconfirmationHeaderTableAdapter.insertAllHeaderData(model);
            if (pkey > 0) {
                ArrayList<InvReconfirmDataModel> Dmodel = new ArrayList<>();
                for (int i = 0; i < item_list.size(); i++) {
                    InvReconfirmDataModel list = new InvReconfirmDataModel();
                    list.setTrnOut_header_id(String.valueOf(pkey));
                    list.setTransferCode(headerId);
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
                    list.setWeighing_item(item_list.get(i).getWeighing_item());

                    if(item_list.get(i).getWeighing_item().equals("Y")) {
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
                                Double.parseDouble(item_list.get(i).getDescLQty()) *
                                        Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getDescLUom())));
                        list.setTotalDesc(String.valueOf(tranOutqty));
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
                    }

                    if (item_list.get(i).getApproval_status().equals("Rejected")) {

                    } else {
                        Dmodel.add(list);
                    }

                    ArrayList<BatchArrayList> model2 = InvReconfirmBatchTableAdapter.getAllBatchDataLoad(item_list.get(i).getItmId());


                    for (int j = 0; j < model2.size(); j++) {
                        int batchExist = StockBatchTableAdapter.IsItemExits(model2.get(j).getItemId(), model2.get(j).getBatchNumber());

                        if (!item_list.get(i).getApproval_status().equals("Rejected")) {

                            if (batchExist == 0) {
                                StockBatchTableAdapter.InsertTransferIn(item_list.get(i).getItmId(), model2.get(j).getBatchNumber(), model2.get(j).getPhy_stk(), model2.get(j).getBatch_Date(), ItemsUOMTableAdapter.getUomIDFromName(model2.get(j).getBatch_Uom()), model2.get(j).getDsp_serial_id(), model2.get(j).getSpec(),item_list.get(i).getWeighing_item());
                            } else {
                                StockBatchTableAdapter.update_Batch_qty((item_list.get(i).getItmId()), model2.get(j).getPhy_stk(), model2.get(j).getBatchNumber());
                            }
                        }
                    }
                }

                InvReconfirmationDetailTableAdapter.insertAllDetailsData(Dmodel);
                InvReconfirmationNewItemAdapter.deleteStockItemsData();

                ArrayList<BatchArrayList> list = InvReconfirmBatchTableAdapter.getAllBatchDataToSave();
                InvRTemporaryBatchTableAdapter.insertAllDetailsData(list, pkey);

            }
        }catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }

    }
    private void getApprovalItemLevelStatus() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//            if (!progressBar.isShowing()) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//            }
            progressBar.setCancelable(false);
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(getApplicationContext())
                    .setUrl(URLNEW + GetInvReconfApprovalStatusPHP)
                    .setTag(GetInvReconfApprovalStatusTag)
                    .setKeys(Constants.GetInvReconfApprovalStatusKeys)
                    .setValues(new String[]{TransID,LoginSharedPref.getUsrId()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", Constants.UserListTag,"");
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
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
try{
        switch (String.valueOf(tag)) {
            case Constants.GetInvReconfApprovalStatusTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();
                    getConfirmData();
                }
                else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetInvReconfApprovalStatusJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {

                            ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                            for (int i = 0; i < res.length; i++) {
                                ApprovalStatusList model = new ApprovalStatusList();
                                model.setStatus(res[i][0]);
                                model.setItemId(res[i][1]);
                                model.setReasonId(res[i][2]);
                                try {
                                    String headerId = res[i][3];
                                    model.setHeaderId(headerId != null ? headerId : "");
                                } catch (Exception e) {
                                    model.setHeaderId("");
                                }

                                approvalList.add(model);

                            }
                            ItemApprovalStatusTableAdapter.insertAllApprovalData(approvalList);
                            progressBar.dismiss();
                            btnProceed.setText(getString(R.string.Proceed));
                            btnProceed.setVisibility(View.VISIBLE);

                        } else {

                            if (progressBar != null && progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                        }
                        getConfirmData();
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Inv reconfirmation approval status php :" + GetInvReconfApprovalStatusPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }


                }
            }
            break;
            case Constants.GetInvTransReqApprovalHeaderStatusTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetLodTransReqApprovalHeaderStatusJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {

                            if (res[0][1].equals("Action Taken")) {
                                btnProceed.setVisibility(View.INVISIBLE);
                                tv_status.setText(getResources().getString(R.string.action_taken));

                                getApprovalItemLevelStatus();
                                rl_refresh.setVisibility(View.GONE);
                            } else {
                                tv_status.setText(getResources().getString(R.string.pending));
                                btnProceed.setVisibility(View.INVISIBLE);

                            }
                        }
                        if (progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Inv reconfirmation approval status php :" + GetInvTransReqApprovalHeaderStatusPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }
                    }

                }
            }
            break;
            case Constants.InsInventoryReconfirmationTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }

                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadTransferGoodTag, null);
                }
                else {

                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsInventoryReconfirmationJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][0].equals("1")) {
                                saveToDB();
                                int i = 0;
                                for (i = 0; i < item_list.size(); i++) {
//                                if (!item_list.get(i).getPhyHQty().equals("0") || !item_list.get(i).getPhyLQty().equals("0")) {

                                    if (!item_list.get(i).getApproval_status().equals("Rejected")) {
                                        if(item_list.get(i).getWeighing_item().equals("Y")) {

                                            double phyQty = (Double.parseDouble(item_list.get(i).getPhyHQty()) *
                                                    Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getPhyHUom()))) +
                                                    (Double.parseDouble(item_list.get(i).getPhyLQty()) *
                                                            Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getPhyLUom())));
                                            int itmid = StockTableAdapter.IsItemExits(item_list.get(i).getItmId());
                                            if (itmid == 0) {
                                                StockTableAdapter.InsertTransferInDb(item_list.get(i).getItmId(), phyQty);
                                            } else {
                                                StockTableAdapter.updateInvReconfirmStockQtyDb(Integer.parseInt(item_list.get(i).getItmId()), phyQty);
                                            }
                                        }
                                        else{
                                            int phyQty = (Integer.parseInt(item_list.get(i).getPhyHQty()) *
                                                    Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getPhyHUom()))) +
                                                    (Integer.parseInt(item_list.get(i).getPhyLQty()) *
                                                            Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getPhyLUom())));
                                            int itmid = StockTableAdapter.IsItemExits(item_list.get(i).getItmId());
                                            if (itmid == 0) {
                                                StockTableAdapter.InsertTransferIn(item_list.get(i).getItmId(), phyQty);
                                            } else {
                                                StockTableAdapter.updateInvReconfirmStockQty(Integer.parseInt(item_list.get(i).getItmId()), phyQty);
                                            }
                                        }
                                    }
                                }
                                item_list3 = NonVanStkBatchTemporaryTableAdapter.getAllBatchDataForUpload();
                                int j;
                                for (j = 0; j < item_list3.size(); j++) {
                                    String approvalStatus = item_list.get(j).getApproval_status();

                                    if (!approvalStatus.equals("Rejected")) {


                                        int itmid2 = StockBatchTableAdapter.IsItemExits(item_list3.get(j).getItemId(), item_list3.get(j).getBatchNumber());
                                        if (itmid2 == 0) {
                                            StockBatchTableAdapter.InsertTransferIn(item_list.get(j).getItmId(), item_list3.get(j).getBatchNumber(), item_list3.get(j).getPhy_stk(), item_list3.get(j).getBatch_Date(), ItemsUOMTableAdapter.getUomIDFromName(item_list3.get(j).getBatch_Uom()), item_list3.get(j).getDsp_serial_id(),item_list3.get(j).getSpec(),item_list.get(i).getWeighing_item());
                                        } else {
                                            StockBatchTableAdapter.updateInvReconfirmStockQty(Integer.parseInt(item_list.get(j).getItmId()), item_list3.get(j).getBatchNumber(), item_list3.get(j).getPhy_stk());
                                        }
                                    }

                                }

                                if (i == item_list.size() && j == item_list3.size()) {
                                    CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
                                    if (statusnew.isConnected() != null) {
                                        insertVanStockPhp();
                                    }
                                }
                                CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
                                if (statusnew.isConnected() != null) {
                                    insertVanStockPhp();
                                }
                                //finish();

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
                            logFile.generateHeadLineLog("Inv reconfirmation insertion php :" + Constants.InsInventoryReconfirmationPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case Constants.PostInvReconfApprovalPHP: {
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
                                saveToDB();
                                int i = 0;
                                for (i = 0; i < item_list.size(); i++) {
//                                if (!item_list.get(i).getPhyHQty().equals("0") || !item_list.get(i).getPhyLQty().equals("0")) {
                                    if (!item_list.get(i).getApproval_status().equals("Rejected")) {
                                        if(item_list.get(i).getWeighing_item().equals("Y")) {
                                            double phyQty = (Double.parseDouble(item_list.get(i).getPhyHQty()) *
                                                    Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getPhyHUom()))) +
                                                    (Double.parseDouble(item_list.get(i).getPhyLQty()) *
                                                            Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getPhyLUom())));
                                            int itmid = StockTableAdapter.IsItemExits(item_list.get(i).getItmId());
                                            if (itmid == 0) {
                                                StockTableAdapter.InsertTransferInDb(item_list.get(i).getItmId(), phyQty);
                                            } else {
                                                StockTableAdapter.updateInvReconfirmStockQtyDb(Integer.parseInt(item_list.get(i).getItmId()), phyQty);
                                            }
                                        }
                                        else {
                                            int phyQty = (Integer.parseInt(item_list.get(i).getPhyHQty()) *
                                                    Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getPhyHUom()))) +
                                                    (Integer.parseInt(item_list.get(i).getPhyLQty()) *
                                                            Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getItmId(), item_list.get(i).getPhyLUom())));
                                            int itmid = StockTableAdapter.IsItemExits(item_list.get(i).getItmId());
                                            if (itmid == 0) {
                                                StockTableAdapter.InsertTransferIn(item_list.get(i).getItmId(), phyQty);
                                            } else {
                                                StockTableAdapter.updateInvReconfirmStockQty(Integer.parseInt(item_list.get(i).getItmId()), phyQty);
                                            }
                                        }
                                    }
                                }
                                if (i == item_list.size()) {
                                    CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
                                    if (statusnew.isConnected() != null) {
                                        insertVanStockPhp();
                                    }
                                }
                                CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
                                if (statusnew.isConnected() != null) {
                                    insertVanStockPhp();
                                }
                                //finish();

                            } else {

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
                            logFile.generateHeadLineLog("inv reconfirmation approval insertion" + Constants.PostInvReconfApprovalPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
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
                }
                else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsVanStockJson, Constants.JSON_ARRAY_RESULT);
                        if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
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

                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("vanstock insertion php : " + Constants.InsVanStockPHP);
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
            case Constants.InsInventoryReconfirmationTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsInventoryReconfirmationPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
            case Constants.PostInvReconfApprovalPHP: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "PostInvReconfApprovalPHP", null);
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.PostInvReconfApprovalPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
            case Constants.GetInvReconfApprovalStatusTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.GetInvReconfApprovalStatusPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "GetInvReconfApprovalStatusTag", null);

                if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
            case Constants.GetInvTransReqApprovalHeaderStatusTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.GetInvTransReqApprovalHeaderStatusPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "GetInvTransReqApprovalHeaderStatusTag", null);

                if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
        }
    }

    @Override
    public void OpenPopup(int pos, int index) {
        try{
        if (page.equals("addNew")) {
            InvReconfirmFragment dialog = new InvReconfirmFragment();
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
            bundle.putString("index", String.valueOf(index));
            bundle.putString("pos", String.valueOf(pos));
            dialog.setArguments(bundle);
            dialog.show(getSupportFragmentManager(), "AddItemDetail");
        } else {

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
    public void confirm(String tranHUom, String tranLUom, String tranLHQty, String tranLQty, String balHUom, String balLUom, String balHQty, String balLQty, int pos, int index,String excess) {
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

    }

    public void insertVanStockPhp() {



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
                .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getVanStockItemsJson(), LoginSharedPref.getRouteId(), getString(R.string.datakey),getVanStockBatchJson(),LoginSharedPref.getRotCompanyCode()})
                .setListener(this)
                .setLogfile(true)
                .start();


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


}