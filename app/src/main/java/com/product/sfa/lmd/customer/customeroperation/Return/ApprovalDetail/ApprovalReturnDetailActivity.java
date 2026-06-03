package com.product.sfa.lmd.customer.customeroperation.Return.ApprovalDetail;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.ReturnDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.NewPreviousReturnListener;
import com.product.sfa.lmd.customer.customeroperation.Return.ApprovalListener;
import com.product.sfa.lmd.customer.customeroperation.Return.NewPreviousReturnListenerLMD;
import com.product.sfa.lmd.customer.customeroperation.Return.PreviousReturnConfirmDialogFragment;
import com.product.sfa.lmd.customer.customeroperation.Return.ReturnApprovalFragment;
import com.product.sfa.lmd.customer.customeroperation.Return.ReturnApprovalMsgFragment;
import com.product.sfa.lmd.customer.customeroperation.Return.ReturnListener;
import com.product.sfa.lmd.customer.customeroperation.Return.ReturnNoBatchFragment;
import com.product.sfa.lmd.customer.customeroperation.Return.VoidDialogFragment;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetialLmdTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderLMDTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewPreviousReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewPreviousReturnHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PendingReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PendingReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnApprovalStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchLMDDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.PreviousReturnDetailsDataModel;
import com.product.sfa.utils.sqlite.model.PreviousReturnHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashSet;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetReturnApprovalHeaderStatusTag;
import static com.product.sfa.utils.volley.Constants.GetReturnApprovalStatusDetailPHP;
import static com.product.sfa.utils.volley.Constants.GetReturnApprovalStatusDetailTag;
import static com.product.sfa.utils.volley.Constants.PreDeliveryReturnRequestApprovalTag;
import static com.product.sfa.utils.volley.Constants.SelReturnApprovalHeaderPHP;
import static com.product.sfa.utils.volley.Constants.SelReturnApprovalHeaderTag;

public class ApprovalReturnDetailActivity extends AppCompatActivity implements ReturnListener, NewPreviousReturnListenerLMD,
        CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack, ApprovalListener, ReturnNoBatchFragment.ReturnDetailsFragmentListener {

    RelativeLayout rl_Back;
    RecyclerView rvReturn;
    TextView tvActivityTittle, tvReturnNumber, tvDate, tvInvoiceNumber, tvInvoiceText;
    View inventView;
    EditText etSearch;
    ImageView ivClear;
    String rah_ID,req_number,approval_trans_id,payment_type,return_type;
    CustomerDataModel cusData = new CustomerDataModel();
    private ArrayList<ReturnDataModel> return_List = new ArrayList<>();
    private ArrayList<BatchArrayListInvoice> vanStockBatchList = new ArrayList<>();

    private ApprovalReturnDetailAdapter return_Adapter;
    ImageView ivMenu;
    Button btn_confirm;
    public ProgressBar progressBar;
    LanguageManager languageManager;
    String returnNumber, isType, transactionId, customerId, invoiceId, invoiceDate, requestId, isPage,sal_id;
    private LogFile logFile;
    String[] itemCode = {"123", "456", "567"};
    String[] itemName = {"Apple Juice", "cooked Prawns", "hgfhg"};
    Spinner sp_categories, sp_sub_categories;
    private ArrayList<SpinnerDataModel> spinnerCatList, spinnerSubCatList;
    SpinnerAdapter spinnerCatAdapter, spinnerSubCatAdapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        ScheduledReturnDetailTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
//        ItemsTableAdapter.init(this);
        NewPreviousReturnHeaderTableAdapter.init(this);
        NewPreviousReturnDetailTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        TransactionIDTableAdapter.init(this);
        PendingReturnDetailTableAdapter.init(this);
        PendingReturnTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        ReturnApprovalStatusTableAdapter.init(this);
        LocationTableAdapter.init(this);
        RouteTableAdapter.init(this);
        ScheduledReturnTableAdapter.init(this);
        InvoiceDetialLmdTableAdapter.init(this);
        InvoiceHeaderLMDTableAdapter.init(this);
        ReturnBatchLMDDataTableAdapter.init(this);
        TransactionIDTableAdapter.init(this);
        setContentView(R.layout.activity_return_detail_approval);
        cast();
        getIntentValues();

        initValuesToViews();
        lisners();
        initItemsRecyclerView();
//        if (isPage.equals("pending") || isPage.equals("approved")) {
//            getApprovalStatus();
//        } else {
//            getRequestHeaderData();
//        }


        if(isPage.equals("approved") || isPage.equals("pending"))
        {
            btn_confirm.setEnabled(false);
            btn_confirm.setVisibility(View.GONE);
            ivMenu.setVisibility(View.GONE);
        }
        else
        {
            btn_confirm.setEnabled(true);
            btn_confirm.setVisibility(View.VISIBLE);
            ivMenu.setVisibility(View.GONE);
            if(isPage.equals("rejected")) {
                ivMenu.setVisibility(View.GONE);
            }
//            if(isPage.equals("rejected")) {
//                ivMenu.setVisibility(View.VISIBLE);
//            }
        }
        if(isPage.equals("pending") || isPage.equals("approved")||  isPage.equals("rejected")){

            getApprovalStatus();

        }
        else {

            getRequestHeaderData();
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void getApprovalData() {
        try {
            return_List.clear();
            spinnerCatList.clear();
            spinnerSubCatList.clear();
            ArrayList<ReturnDataModel> list = PendingReturnDetailTableAdapter.getAllReturnDetails(returnNumber, customerId);
            for (int i = 0; i < list.size(); i++) {
                ReturnDataModel model = new ReturnDataModel();
                model.setItemId(list.get(i).getItemId());
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItemId()));
                model.setItemDesc(RouteItemsTableAdapter.getSingleItemDesc(list.get(i).getItemId()));
                if (languageManager.getLang().equals("en"))
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItemId()));
                else
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItemId()));
                model.setReq_h_qty(list.get(i).getReq_h_qty());
                model.setReq_h_uom_id(list.get(i).getReq_h_uom_id());
                model.setRet_id(list.get(i).getRet_id());
                String hUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), list.get(i).getReq_h_uom_id());
                String retHUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), list.get(i).getRet_h_uom_id());
                String lUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), list.get(i).getReq_l_uom_id());
                String adhHUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), list.get(i).getAdj_h_uom_id());
                model.setReq_h_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_h_uom_id()));
                model.setReq_l_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_l_uom_id()));
                model.setReq_h_uom_upc(hUomUpc);
                model.setReq_l_uom_upc(lUomUpc);
                model.setRet_l_uom_upc(retHUomUpc);
                model.setRet_h_uom_upc(retHUomUpc);
                model.setReq_l_qty(list.get(i).getReq_l_qty());
                model.setReq_l_uom_id(list.get(i).getReq_l_uom_id());
                model.setRet_h_qty(list.get(i).getRet_h_qty());
                model.setRet_h_uom_id(list.get(i).getRet_h_uom_id());
                model.setRet_h_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getRet_h_uom_id()));
                model.setRet_l_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_l_uom_id()));
                model.setSpec(list.get(i).getSpec());
                model.setCatId(RouteItemsTableAdapter.getCatIdByPrdId(list.get(i).getItemId()));
                model.setSubCatId(RouteItemsTableAdapter.getSubCatIdByPrdId(list.get(i).getItemId()));
                model.setRet_l_qty(list.get(i).getRet_l_qty());
                model.setRet_l_uom_id(list.get(i).getReq_l_uom_id());
                model.setAdj_h_qty(list.get(i).getAdj_h_qty());
                model.setAdj_h_uom_id(list.get(i).getAdj_h_uom_id());
                model.setAdj_h_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_h_uom_id()));
                model.setAdj_l_uom_name("-");
                model.setAdj_l_qty("0");
                model.setAdj_l_uom_id("0");
                model.setAdj_h_uom_upc(adhHUomUpc);
                model.setAdj_l_uom_upc("0");
                model.setWeighing_item(list.get(i).getWeighing_item());
                model.setRequestNumber(req_number);
                model.setReturnNumber(returnNumber);
                model.setInvoiceNumber(invoiceId);
                model.setReasonId(list.get(i).getReasonId());
                model.setExcessQty(list.get(i).getExcessQty());
                model.setSpec(list.get(i).getSpec());
                model.setTransType(list.get(i).getTransType());
                model.setIndex(String.valueOf(i));
                if (isPage.equals("approved")) {
                    model.setApprovalRemark(ReturnApprovalStatusTableAdapter.getRemark(returnNumber, list.get(i).getItemId()));
                    model.setApprovalStatus(ReturnApprovalStatusTableAdapter.getApprovalStatusReturn(returnNumber, list.get(i).getItemId()));
                    if(model.getApprovalStatus().equals("R")){

                    }
                } else {
                    model.setApprovalRemark("");
                    model.setApprovalStatus("");
                }
                model.setVatPercentage(RouteItemsTableAdapter.getvatpercentage(customerId, list.get(i).getItemId()));

                return_List.add(model);
                SpinnerDataModel data1 = new SpinnerDataModel();
                data1.setId((return_List.get(i).getCatId()));
                if (languageManager.getLang().equals("en"))
                    data1.setName(CategoryTableAdapter.getCatNameFromID(return_List.get(i).getCatId()));
                else
                    data1.setName(CategoryTableAdapter.getCatNameArabicFromID(return_List.get(i).getCatId()));
                spinnerCatList.add(data1);
                SpinnerDataModel data2 = new SpinnerDataModel();
                data2.setId((return_List.get(i).getSubCatId()));
                if (languageManager.getLang().equals("en"))
                    data2.setName(SubCategoryTableAdapter.getSingleSubCategoryName(return_List.get(i).getSubCatId(),return_List.get(i).getCatId()));
                else
                    data2.setName(SubCategoryTableAdapter.getSubCatNameArabicFromID(return_List.get(i).getSubCatId()));

                spinnerSubCatList.add(data2);
            }

            return_Adapter.notifyDataSetChanged();
            setSpinnerCategory();
            setSpinnerSubCategory();

        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");

        }
    }

    @Override
    public void onBackPressed() {
        try {
            if (isPage.equals("pending") || isPage.equals("approved")) {
                finish();
            } else {
                ReturnBatchLMDDataTableAdapter.deleteTempTable(returnNumber);
                finish();
            }
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }
    }

    private void getIntentValues() {
        try{
        if (getIntent().hasExtra("return_number")) {
            returnNumber = getIntent().getStringExtra("return_number");
            req_number = getIntent().getStringExtra("req_number");
            approval_trans_id = getIntent().getStringExtra("approval_trans_id");
            isType = getIntent().getStringExtra("isType");
            transactionId = getIntent().getStringExtra("transactionId");
            customerId = getIntent().getStringExtra("customerId");
            invoiceId = getIntent().getStringExtra("invoiceId");
            invoiceDate = getIntent().getStringExtra("invoiceDate");
            requestId = getIntent().getStringExtra("requestId");
            sal_id = getIntent().getStringExtra("sal_id");
            isPage = getIntent().getStringExtra("isPage");
            payment_type = getIntent().getStringExtra("payment_type");
            return_type = getIntent().getStringExtra("return_type");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        returnNumber = savedInstanceState.getString("return_number");
        isType = savedInstanceState.getString("isType");
        transactionId = savedInstanceState.getString("transactionId");
        customerId = savedInstanceState.getString("customerId");
        invoiceId = savedInstanceState.getString("invoiceId");
        sal_id = savedInstanceState.getString("sal_id");
        isPage = savedInstanceState.getString("isPage");
        payment_type = savedInstanceState.getString("payment_type");
        return_type = savedInstanceState.getString("return_type");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("return_number", returnNumber);
        outState.putString("isType", isType);
        outState.putString("transactionId", transactionId);
        outState.putString("customerId", customerId);
        outState.putString("invoiceId", invoiceId);
        outState.putString("sal_id", sal_id);
        outState.putString("isPage", isPage);
        outState.putString("payment_type", payment_type);
        outState.putString("return_type", return_type);
    }

    private void cast() {
        try {
            inventView = findViewById(R.id.rl_return_details);
            rl_Back = inventView.findViewById(R.id.rl_back);
            tvActivityTittle = inventView.findViewById(R.id.tv_activity_title);
            ivMenu = inventView.findViewById(R.id.iv_menu);
            tvReturnNumber = findViewById(R.id.tv_return_id);
            tvInvoiceNumber = findViewById(R.id.tv_return_invoice_number);
            tvDate = findViewById(R.id.tv_date);
            btn_confirm = findViewById(R.id.btn_confirm_loadin);
            sp_categories = findViewById(R.id.sp_categories);
            sp_sub_categories = findViewById(R.id.sp_sub_categories);
            etSearch = findViewById(R.id.et_search);
            ivClear = findViewById(R.id.iv_clear);
            tvInvoiceText = findViewById(R.id.tv_return_invoice);
            spinnerCatList = new ArrayList<>();
            spinnerSubCatList = new ArrayList<>();
            languageManager = new LanguageManager(this);
            progressBar = new ProgressBar(this);
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }


    }

    private void initValuesToViews() {
        try {
            tvActivityTittle.setText(getResources().getString(R.string.Scheduled_Return));
            ivMenu.setVisibility(View.GONE);
            tvReturnNumber.setText(returnNumber);
            tvDate.setText(invoiceDate);
            if (invoiceId != null && !(invoiceId.equals("") || invoiceId.equals("0"))) {
                tvInvoiceText.setVisibility(View.VISIBLE);
                tvInvoiceNumber.setVisibility(View.VISIBLE);
                tvInvoiceNumber.setText(invoiceId);
            } else {
                tvInvoiceText.setVisibility(View.GONE);
                tvInvoiceNumber.setVisibility(View.GONE);
            }
//            if (isPage.equals("pending")) {
//                btn_confirm.setVisibility(View.GONE);
//            } else {
//                btn_confirm.setVisibility(View.VISIBLE);
//            }
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }

    }

    private void lisners() {
        try {
            rl_Back.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (isPage.equals("pending") || isPage.equals("approved")) {
                        finish();
                    } else {
                        ReturnBatchLMDDataTableAdapter.deleteTempTable(returnNumber);
                        finish();
                    }
                }
            });
            sp_categories.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    //setSpinnerSubCategory();

                    spinnerFilter(spinnerCatList.get(position).getId(), spinnerSubCatList.get(sp_sub_categories.getSelectedItemPosition()).getId());
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            sp_sub_categories.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    spinnerFilter(spinnerCatList.get(sp_categories.getSelectedItemPosition()).getId(), spinnerSubCatList.get(position).getId());
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            btn_confirm.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (isItemsFullyAdjustedForall() && !(isPage.equals("approved"))) {
                        showAlertDialog("", getString(R.string.all_items_are_fuuly_adjusted), getString(R.string.ok), "", "");
                    } else {
                        if (isPage.equals("approved")) {

                                if (isNoExcessData()) {
                                    showAlertDialog("", getString(R.string.you_cannot_proceed), getString(R.string.ok), "", "zeroDelivery");
                                } else {
                                    showAlertDialog("", getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");

                                }

                        } else {
                            if (isExcessData2()) {
                                CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customerId);
                                CheckNetworkStatus status2 = new CheckNetworkStatus(getApplicationContext());
                                if (status2.isConnected() != null) {
                                    sendReturnDataForApproval();

                                } else {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                            getResources().getString(R.string.ok), "", "");
                                    if (cusData.getCus_enforce_void().equals("Y")) {
                                        VoidDialogFragment voidDialog = new VoidDialogFragment();
                                        Bundle bundle = new Bundle();
                                        bundle.putString("customer_id", customerId);
                                        bundle.putString("feature_name", "PartialDelivery");
                                        bundle.putString("index", String.valueOf(0));
                                        voidDialog.setArguments(bundle);
                                        voidDialog.show(getSupportFragmentManager(), "Void");
                                        return;

                                    }
                                }

                            } else {
                                showAlertDialog("", getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                            }
                        }
                    }


//                        ReturnCommentDialogFragment confirmDialog = new ReturnCommentDialogFragment();
//                        confirmDialog.show(getSupportFragmentManager(), "loadIn");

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
                        ivClear.setVisibility(View.VISIBLE);
                        return_Adapter.updateList(filter(editable.toString().toLowerCase()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        return_Adapter.updateList(return_List);
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }
    }

    public Boolean isItemsFullyAdjustedForall() {
        int flag = 0;
        try {
            for (int i = 0; i < return_List.size(); i++) {
                // if(Double.parseDouble(deliveryDetailList.get(i).getFinHQty()) > 0){

//                if (return_List.get(i).getRet_h_qty().equals("0") && return_List.get(i).getRet_l_qty().equals("0")) {
                if((Float.parseFloat(return_List.get(i).getRet_h_qty()) == 0f)&&(Float.parseFloat(return_List.get(i).getRet_l_qty()) == 0f)){
                    flag = 1;
                } else {
                    flag = 0;
                    break;
                }

            }
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }
        if (flag == 1) {
            return true;
        } else {
            return false;
        }
    }

    public ArrayList<ReturnDataModel> filter(String searchKey) {

        ArrayList<ReturnDataModel> list = new ArrayList<>();
        try {
            for (int i = 0; i < return_List.size(); i++) {
                ReturnDataModel model = return_List.get(i);
                if (model.getItemName().toLowerCase().contains(searchKey)||model.getItemCode().toLowerCase().contains(searchKey)) {
                    list.add(model);
                }
            }
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }
        return list;
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    private void getRequestHeaderData() {
        try {
            return_List.clear();
            spinnerCatList.clear();
            spinnerSubCatList.clear();
            ArrayList<ReturnDataModel> list = ScheduledReturnDetailTableAdapter.getAllReturnDetails(returnNumber, customerId);
            for (int i = 0; i < list.size(); i++) {
                ReturnDataModel model = new ReturnDataModel();
                model.setItemId(list.get(i).getItemId());
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItemId()));
                model.setItemDesc(RouteItemsTableAdapter.getSingleItemDesc(list.get(i).getItemId()));
                if (languageManager.getLang().equals("en"))
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItemId()));
                else
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItemId()));
                model.setReq_h_qty(list.get(i).getReq_h_qty());
                model.setReq_h_uom_id(list.get(i).getReq_h_uom_id());
                model.setRet_id(list.get(i).getRet_id());
                String hUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), list.get(i).getReq_h_uom_id());
                String lUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), list.get(i).getReq_l_uom_id());
                model.setReq_h_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_h_uom_id()));
                model.setReq_l_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_l_uom_id()));
                model.setReq_h_uom_upc(hUomUpc);
                model.setReq_l_uom_upc(lUomUpc);
                model.setRet_l_uom_upc(lUomUpc);
                model.setRet_h_uom_upc(hUomUpc);
                model.setReq_l_qty(list.get(i).getReq_l_qty());
                model.setReq_l_uom_id(list.get(i).getReq_l_uom_id());
                model.setRet_h_qty("0");
                model.setRet_l_qty("0");
                model.setExcessQty("0");
                model.setRet_h_uom_id(list.get(i).getReq_h_uom_id());
                model.setRet_h_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_h_uom_id()));
                model.setRet_l_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_l_uom_id()));
                model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getItemId()));
                model.setCatId(RouteItemsTableAdapter.getCatIdByPrdId(list.get(i).getItemId()));
                model.setSubCatId(RouteItemsTableAdapter.getSubCatIdByPrdId(list.get(i).getItemId()));
//                model.setRet_l_qty(list.get(i).getReq_l_qty());
                model.setRet_l_uom_id(list.get(i).getReq_l_uom_id());
                model.setAdj_h_qty("0");
                model.setAdj_h_uom_id("0");
                model.setAdj_h_uom_name("-");
                model.setAdj_l_uom_name("-");
                model.setAdj_l_qty("0");
                model.setAdj_l_uom_id("0");
                model.setAdj_h_uom_upc("0");
                model.setAdj_l_uom_upc("0");
                model.setWeighing_item(list.get(i).getWeighing_item());
                model.setRequestNumber(returnNumber);
                model.setInvoiceNumber(invoiceId);
                model.setReasonId("0");
                model.setTransType(list.get(i).getTransType());
                model.setIndex(String.valueOf(i));
                model.setVatPercentage(RouteItemsTableAdapter.getvatpercentage(customerId, list.get(i).getItemId()));
                model.setWeighing_item(RouteItemsTableAdapter.getWeighingItem(list.get(i).getItemId()));

                return_List.add(model);
                SpinnerDataModel data1 = new SpinnerDataModel();
                String catId = return_List.get(i).getCatId();
                boolean exists = false;
                for (SpinnerDataModel item : spinnerCatList) {
                    if (item.getId().equals(catId)) {
                        exists = true;
                        break;
                    }
                }
                if (!exists) {
                    data1.setId(catId);
                    if (languageManager.getLang().equals("en"))
                        data1.setName(CategoryTableAdapter.getCatNameFromID(catId));
                    else
                        data1.setName(CategoryTableAdapter.getCatNameArabicFromID(catId));

                    spinnerCatList.add(data1);
                }
                SpinnerDataModel data2 = new SpinnerDataModel();
                String subcatId = return_List.get(i).getSubCatId();
                boolean subexists = false;
                for (SpinnerDataModel item : spinnerSubCatList) {
                    if (item.getId().equals(subcatId)) {
                        subexists = true;
                        break;
                    }
                }
                if (!subexists) {
                    data2.setId(subcatId);
                    if (languageManager.getLang().equals("en"))
                        data2.setName(SubCategoryTableAdapter.getSingleSubCategoryName(subcatId,catId));
                    else
                        data2.setName(SubCategoryTableAdapter.getSubCatNameArabicFromID(subcatId));

                    spinnerSubCatList.add(data2);
                }
            }

            return_Adapter.notifyDataSetChanged();
            setSpinnerCategory();
            setSpinnerSubCategory();
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }
    }

    private void setSpinnerCategory() {
        //  spinnerCatList.clear();
//        spinnerCatList = new ArrayList<>();
//        ArrayList<CategoryDataModel> cateList = CategoryTableAdapter.getAllCategoryItems();
//        SpinnerDataModel dataModel = new SpinnerDataModel();
//        dataModel.setId("0");
//        dataModel.setName(getResources().getString(R.string.all_category));
//        spinnerCatList.add(dataModel);
//        for (int i = 0; i < cateList.size(); i++) {
//            SpinnerDataModel data = new SpinnerDataModel();
//            data.setId(cateList.get(i).getId());
//            data.setName(cateList.get(i).getName());
//            spinnerCatList.add(data);
//        }
//
//        spinnerCatAdapter = new SpinnerAdapter(ApprovalReturnDetailActivity.this, spinnerCatList);
//        sp_categories.setAdapter(spinnerCatAdapter);
        try {
            HashSet<SpinnerDataModel> set2 = new HashSet<>(spinnerCatList);
            ArrayList<SpinnerDataModel> newList2 = new ArrayList<>(set2);
            spinnerCatList.clear();
            spinnerCatList.addAll(newList2);
            SpinnerDataModel dataModel2 = new SpinnerDataModel();
            dataModel2.setId("0");
            dataModel2.setName(getResources().getString(R.string.all_category));
            spinnerCatList.add(0, dataModel2);
            spinnerCatAdapter = new SpinnerAdapter(ApprovalReturnDetailActivity.this, spinnerCatList);
            sp_categories.setAdapter(spinnerCatAdapter);
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }


    }

    private void setSpinnerSubCategory() {
        //spinnerSubCatList.clear();
//        spinnerSubCatList = new ArrayList<>();
//        ArrayList<SubCategoryDataModel> subCateList = SubCategoryTableAdapter.getAllSubCatWithCatID(spinnerCatList.get(sp_categories.getSelectedItemPosition()).getId());
//        SpinnerDataModel dataModel = new SpinnerDataModel();
//        dataModel.setId("0");
//        dataModel.setName(getResources().getString(R.string.all_Subcategory));
//        spinnerSubCatList.add(dataModel);
//        for (int i = 0; i < subCateList.size(); i++) {
//            SpinnerDataModel data = new SpinnerDataModel();
//            data.setId(subCateList.get(i).getId());
//            data.setName(subCateList.get(i).getName());
//            spinnerSubCatList.add(data);
//        }
//
//        spinnerSubCatAdapter = new SpinnerAdapter(ApprovalReturnDetailActivity.this, spinnerSubCatList);
//        sp_sub_categories.setAdapter(spinnerSubCatAdapter);
        try {
            HashSet<SpinnerDataModel> set2 = new HashSet<>(spinnerSubCatList);
            ArrayList<SpinnerDataModel> newList2 = new ArrayList<>(set2);
            spinnerSubCatList.clear();
            spinnerSubCatList.addAll(newList2);
            SpinnerDataModel dataModel2 = new SpinnerDataModel();
            dataModel2.setId("0");
            dataModel2.setName(getResources().getString(R.string.all_Subcategory));
            spinnerSubCatList.add(0, dataModel2);
            spinnerSubCatAdapter = new SpinnerAdapter(ApprovalReturnDetailActivity.this, spinnerSubCatList);
            sp_sub_categories.setAdapter(spinnerSubCatAdapter);
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }
    }


    private void initItemsRecyclerView() {
        try{
        rvReturn = findViewById(R.id.rv_return_deatils);
        setCustomerLayoutManager();
        return_Adapter = new ApprovalReturnDetailAdapter(this, return_List, isType, customerId, isPage);
        rvReturn.setAdapter(return_Adapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void setCustomerLayoutManager() {
        rvReturn.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    @Override
    public void OpenPopup(int index) {
        try {
            FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
            Fragment prev = getSupportFragmentManager().findFragmentByTag("loadIn");
            if (prev != null) {
                ft.remove(prev);
            }
            ft.addToBackStack(null);
            ReturnNoBatchFragment dialogFragment = new ReturnNoBatchFragment();
            Bundle bundle = new Bundle();
            bundle.putString("prd_Name", return_List.get(index).getItemName());
            bundle.putString("prd_ID", return_List.get(index).getItemId());
            bundle.putString("prd_Code", return_List.get(index).getItemCode());
            bundle.putString("req_qty", return_List.get(index).getReq_h_qty());
            bundle.putString("ret_qty", return_List.get(index).getRet_h_qty());
            bundle.putString("reqLQty", return_List.get(index).getReq_l_qty());
            bundle.putString("retLQty", return_List.get(index).getRet_l_qty());
            bundle.putString("reqHUomId", return_List.get(index).getReq_h_uom_id());
            bundle.putString("reqLUomId", return_List.get(index).getReq_l_uom_id());
            bundle.putString("reqLUom", return_List.get(index).getReq_l_uom_name());
            bundle.putString("uom", return_List.get(index).getReq_h_uom_name());
            bundle.putString("reasonId", return_List.get(index).getReasonId());
            bundle.putByteArray("itemImg", return_List.get(index).getItem_img());
            bundle.putString("WeighingItem", return_List.get(index).getWeighing_item());
            bundle.putString("invoiceId", invoiceId);
            bundle.putString("PageName", "");
            bundle.putString("pos", String.valueOf(index));

            dialogFragment.setArguments(bundle);
            dialogFragment.show(getSupportFragmentManager(), "serialDispatch");
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }
    }

    @Override
    public void confirm(String prd_ID, String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHUomName, String LoadInLUomName, String LoadInHQty, String LoadInLQty, int pos, int index, String reasonId) {

    }


    @Override
    public void confirm1(String prd_ID, String finQty, int pos, String finLQty, String reasonId) {
        return_List.get(pos).setRet_h_qty(finQty);
        return_List.get(pos).setRet_l_qty(finLQty);
        return_List.get(pos).setReasonId(reasonId);

        String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, return_List.get(pos).getRet_h_uom_id());
        String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, return_List.get(pos).getRet_l_uom_id());

        String batchUomReqHUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, return_List.get(pos).getReq_h_uom_id());
        String batchUomReqLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, return_List.get(pos).getReq_l_uom_id());
if (return_List.get(pos).getWeighing_item().equals("Y")) {
    double totalRtnQty = (Double.parseDouble(return_List.get(pos).getRet_h_qty()) * Double.parseDouble(batchUomUpc)) + (Double.parseDouble(return_List.get(pos).getRet_l_qty()) * Double.parseDouble(batchUomLUpc));
    double totalReqQty = (Double.parseDouble(return_List.get(pos).getReq_h_qty()) * Double.parseDouble(batchUomReqHUpc)) + (Double.parseDouble(return_List.get(pos).getReq_l_qty()) * Double.parseDouble(batchUomReqLUpc));
    double excessQty = totalRtnQty - totalReqQty;
    if (totalRtnQty > totalReqQty)
        return_List.get(pos).setExcessQty(String.valueOf(excessQty));
    else
        return_List.get(pos).setExcessQty("0.0");
}
else
{
    int totalRtnQty = (Integer.parseInt(return_List.get(pos).getRet_h_qty()) * Integer.parseInt(batchUomUpc)) + (Integer.parseInt(return_List.get(pos).getRet_l_qty()) * Integer.parseInt(batchUomLUpc));
    int totalReqQty = (Integer.parseInt(return_List.get(pos).getReq_h_qty()) * Integer.parseInt(batchUomReqHUpc)) + (Integer.parseInt(return_List.get(pos).getReq_l_qty()) * Integer.parseInt(batchUomReqLUpc));
    int excessQty = totalRtnQty - totalReqQty;
    if (totalRtnQty > totalReqQty)
        return_List.get(pos).setExcessQty(String.valueOf(excessQty));
    else
        return_List.get(pos).setExcessQty("0");
    }
        return_Adapter.notifyDataSetChanged();

        if(isPage.equals("approved")){
            btn_confirm.setText(R.string.confirm);
        }else {
            if (isExcessData()) {
                btn_confirm.setText(R.string.send_for_approval);
            } else {
                btn_confirm.setText(R.string.confirm);
            }
        }
    }


    private void confirmDetailData(String prd_ID, String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHUomName, String LoadInLUomName, String LoadInHQty, String LoadInLQty, int pos, int index, String reasonId) {


        try {
        return_List.get(index).setAdj_h_uom_name(ItemsUOMTableAdapter.getUomNameFromID(adjHUom));
        return_List.get(index).setAdj_h_uom_id(adjHUom);
        return_List.get(index).setAdj_l_uom_name(adjLUom);
        return_List.get(index).setAdj_l_uom_id(ItemsUOMTableAdapter.getUomNameFromID(adjLUom));

        return_List.get(index).setAdj_h_qty(adjHQty);
        return_List.get(index).setAdj_l_qty(adjLQty);
        return_List.get(index).setAdj_l_uom_upc(adjLQty);
        return_List.get(index).setRet_h_uom_id(LoadInHUom);
        return_List.get(index).setRet_l_uom_id(LoadInLUom);
        return_List.get(index).setRet_h_qty(LoadInHQty);
        return_List.get(index).setRet_l_qty(LoadInLQty);
        return_List.get(index).setReasonId(reasonId);
        return_List.get(index).setRet_h_uom_name(ItemsUOMTableAdapter.getUomNameFromID(LoadInHUom) + " ");
        return_List.get(index).setRet_l_uom_name(ItemsUOMTableAdapter.getUomNameFromID(LoadInLUom) + " ");

        String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, LoadInHUom);
        String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, LoadInLUom);

        String batchUomReqHUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, return_List.get(index).getReq_h_uom_id());
        String batchUomReqLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, return_List.get(index).getReq_l_uom_id());
        String retHQty = return_List.get(index).getRet_h_qty();
        String retLQty = return_List.get(index).getRet_l_qty();
        String reqHQty = return_List.get(index).getReq_h_qty();
        String reqLQty = return_List.get(index).getReq_l_qty();

        retHQty = (retHQty != null && !retHQty.isEmpty()) ? retHQty : "0";
        retLQty = (retLQty != null && !retLQty.isEmpty()) ? retLQty : "0";
        batchUomUpc = (batchUomUpc != null && !batchUomUpc.isEmpty()) ? batchUomUpc : "1";  // Default to "1" to prevent multiplication by 0
        batchUomLUpc = (batchUomLUpc != null && !batchUomLUpc.isEmpty()) ? batchUomLUpc : "1";

        if (return_List.get(index).getWeighing_item().equals("Y")){

            double totalRtnQty = (Double.parseDouble(retHQty) * Double.parseDouble(batchUomUpc)) + (Double.parseDouble(retLQty) * Double.parseDouble(batchUomLUpc));
            double totalReqQty = (Double.parseDouble(reqHQty) * Double.parseDouble(batchUomReqHUpc)) + (Double.parseDouble(reqLQty) * Double.parseDouble(batchUomReqLUpc));
            double excessQty = totalRtnQty - totalReqQty;
            if(totalRtnQty > totalReqQty)
                return_List.get(index).setExcessQty(String.valueOf(excessQty));
            else
                return_List.get(index).setExcessQty("0");

        }

        else
        {
        int totalRtnQty = (Integer.parseInt(retHQty) * Integer.parseInt(batchUomUpc)) + (Integer.parseInt(retLQty) * Integer.parseInt(batchUomLUpc));
        int totalReqQty = (Integer.parseInt(reqHQty) * Integer.parseInt(batchUomReqHUpc)) + (Integer.parseInt(reqLQty) * Integer.parseInt(batchUomReqLUpc));
        int excessQty = totalRtnQty - totalReqQty;
        if (totalRtnQty > totalReqQty)
            return_List.get(index).setExcessQty(String.valueOf(excessQty));
        else
            return_List.get(index).setExcessQty("0");
    }
//            return_Adapter.notifyDataSetChanged();
            return_Adapter.notifyItemChanged(index);

            if(isPage.equals("approved")){
                btn_confirm.setText(R.string.confirm);
            }else {

                    if (isExcessData()) {
                        btn_confirm.setText(R.string.send_for_approval);
                    } else {
                        btn_confirm.setText(R.string.confirm);
                    }
                }

        }
        catch (Exception e){
            showAlertDialog(getString(R.string.alert), String.valueOf(e), getString(R.string.ok), "", "");
        }

    }


    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (resultCode == RESULT_OK) {
                try {

                    String Huom, HuomVal, Luom, LuomVal, AdjHuom, AdjHuomVal, AdjLuom, AdjLuomVal, prdId, delHUomName, delLUomName;
                    String Index, reasonId;

                    Huom = data.getStringExtra("Huom");
                    HuomVal = data.getStringExtra("HuomVal");
                    Luom = data.getStringExtra("Luom");
                    LuomVal = data.getStringExtra("LuomVal");
                    AdjHuom = data.getStringExtra("AdjHuom");
                    AdjHuomVal = data.getStringExtra("AdjHuomVal");
                    AdjLuom = data.getStringExtra("AdjLuom");
                    AdjLuomVal = data.getStringExtra("AdjLuomVal");
                    prdId = data.getStringExtra("PrdId");
                    Index = data.getStringExtra("Index");
                    delHUomName = data.getStringExtra("DelHUomName");
                    delLUomName = data.getStringExtra("DelLUomName");
                    reasonId = data.getStringExtra("reasonId");
                    // Ensure LoadInHUom and LoadInLUom are not null
                    String safeLoadInHUom = (Huom != null) ? Huom : "";
                    String safeLoadInLUom = (Luom != null) ? Luom : "";
                if (HuomVal == null || HuomVal.isEmpty()) {
                    HuomVal = "0";
                }

                if (LuomVal == null || LuomVal.isEmpty()) {
                    LuomVal = "0";
                }
                    confirmDetailData(prdId, AdjHuom, AdjLuom, AdjHuomVal, AdjLuomVal, safeLoadInHUom, safeLoadInLUom, delHUomName, delLUomName, HuomVal, LuomVal, Integer.parseInt(Index), Integer.parseInt(Index), reasonId);
                } catch (Exception e) {
                    showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                            getResources().getString(R.string.ok),"", "");
                }
                //   confirmData(adjh, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos, int index) {
                //  confirmData(Huom,Luom,HuomVal,LuomVal,AdjHuom,AdjLuom,AdjHuomVal,AdjLuomVal,Integer.parseInt(Index),Integer.parseInt(Index));
            }
        }
    }

    //    @Override
    public void Save(String Comment, String amount, Bitmap img) {
        try {
            String returnRequestNumber;
            String invseq = RouteTableAdapter.GetNextInvSequence();
            if(return_type.equals("GR")) {
                returnRequestNumber = "GCR_" + LoginSharedPref.getRouteCode() + "_" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
            }else{
                returnRequestNumber = "BCR_" + LoginSharedPref.getRouteCode() + "_" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
            }
            PreviousReturnHeaderDataModel model = new PreviousReturnHeaderDataModel();
            model.setTransaction_id(transactionId);
            model.setReturnRequestNumber(returnRequestNumber);
            model.setCus_id(customerId);
            model.setType("SHWOI");
            LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
            model.setGeo_code(geoData.getLatLong());
            model.setGeo_name(geoData.getAddress());
            model.setRemarks(Comment);
//            Double subtotamt = -Double.parseDouble("0");
//            model.setTotal_AmountRtn(subtotamt);

            model.setReturn_number(req_number);
            model.setInvoiceId(invoiceId);
            model.setCreate_date_time(invoiceDate);
            model.setRequestNumber(requestId);
            model.setSalID(sal_id);
            model.setRetInvoiceType("INV");
//            model.setVatRtn(0.00);
            Double subtotal = 0.0;
            double vatNew = 0.00;
            for (int i = 0; i < return_List.size(); i++) {
                if (!((return_List.get(i).getRet_h_qty().equals("0")) & (return_List.get(i).getRet_l_qty().equals("0")))) {
                    String lower = RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_l_uom_id(), customerId, payment_type);
                    String higher = RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_h_uom_id(), customerId, payment_type);
                    Double linetotal = (Double.parseDouble(return_List.get(i).getRet_h_qty().toString()) * Double.parseDouble(higher)
                            + (Double.parseDouble(return_List.get(i).getRet_l_qty().toString()) * (Double.parseDouble(lower))));
                    subtotal = subtotal + linetotal;
                    String enabled = CustomerTableAdapter.getVatEnabled(customerId);
                    if (enabled.equals("Y")) {
                        double vat = (Double.parseDouble(return_List.get(i).getVatPercentage()) / 100) * linetotal;
                        vatNew = vatNew + vat;
                    }
                }
            }
            Double subtotamt = -subtotal;
            Double vatTotamt = -vatNew;
            model.setSubTotalRtn(subtotamt);
            model.setVatRtn(vatTotamt);
            // String s=tvTotalAmt.getText().toString().trim();
            subtotal = subtotamt;
            Double vat = Double.parseDouble("0.00");
            Double tot = subtotal + vat;
            model.setTotal_AmountRtn(tot);
            model.setTotal_AmountRtn(0.00);
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            img.compress(Bitmap.CompressFormat.JPEG, 90, stream);
            byte[] byteArray = stream.toByteArray();
            img.recycle();
            model.setSignature(byteArray);
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                model.setMode(Variables.ONLINE);
            } else {
                model.setMode(Variables.OFFLINE);
            }
            cusData = CustomerTableAdapter.getSingleCustomerType(customerId);
            if (cusData.getRcs_CusType().equals("CS")) {
                model.setPayment_type("HC");
            } else {
                model.setPayment_type("CR");
            }
            TransactionIDTableAdapter.insertTransactionLmd(model);
            InvoiceHeaderLMDTableAdapter.insertNewPreviousReturnHeader(model);
            int pkey = NewPreviousReturnHeaderTableAdapter.insertNewPreviousReturnHeader(model);
//
            String returnNum = "";
//
            String rtnSeq = RouteTableAdapter.GetNextRtnSequence();
            returnNum = "SC_" + LoginSharedPref.getRouteCode() + "_" + rtnSeq;
            NewPreviousReturnHeaderTableAdapter.updateReturnNumber(pkey, returnNum);
            RouteTableAdapter.UpdateRtnSequence();

//
            if (pkey > 0) {
                ScheduledReturnTableAdapter.update_status(req_number, "Y", customerId);
                if (PendingReturnTableAdapter.IsItemExistsInDb(returnNumber) > 0) {
                    PendingReturnTableAdapter.updateActionDoneStatus(returnNumber, "Y");
                }

                if (isPage.equals("approved")) {
                    PendingReturnTableAdapter.updateActionDoneStatus(returnNumber, "Y");
                }
                ArrayList<PreviousReturnDetailsDataModel> chmodel = new ArrayList<>();
                Double totdiscnew = 0.0;
                for (int i = 0; i < return_List.size(); i++) {
                    if (isPage.equals("approved")) {
                        if (!return_List.get(i).getApprovalStatus().equals("R")) {
                            if (!((return_List.get(i).getRet_h_qty().equals("0")) & (return_List.get(i).getRet_l_qty().equals("0")))) {
                                PreviousReturnDetailsDataModel list = new PreviousReturnDetailsDataModel();

                                list.setHead_id(String.valueOf(pkey));
                                list.setItem_id(return_List.get(i).getItemId());
                                list.setRsn_id(return_List.get(i).getReasonId());
                                list.setDln_delivery_no("");
                                list.setDld_h_price("");
                                list.setSpec(return_List.get(i).getSpec());

                                list.setPrm_trn_id("");
                                list.setDld_l_price("");
                                list.setDld_h_qty("0");
                                list.setDld_l_qty("0");
                                list.setReqHQTy(return_List.get(i).getReq_h_qty());
                                list.setReqHuomid(return_List.get(i).getReq_h_uom_id());
                                list.setDld_l_qty(return_List.get(i).getRet_l_qty());
                                list.setH_uom_upc("");
                                list.setL_uom_upc("");
                                list.setDld_h_uom_id(return_List.get(i).getRet_h_uom_id());
                                list.setDld_l_uom_id(return_List.get(i).getRet_l_uom_id());

                                list.setDln_id("");
                                list.setPrm_id("");
                                list.setCaseprice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_h_uom_id(), customerId, payment_type));
                                list.setPieceprice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_l_uom_id(), customerId, payment_type));
                                list.setEcaseqty(return_List.get(i).getReq_h_qty());
                                list.setEpieceqty(return_List.get(i).getReq_l_qty());
                                list.setRcaseqty("0");
                                list.setRpieceqty("0");
                                list.setRet_id(return_List.get(i).getRet_id());

                                Double linetotal = (Double.parseDouble(return_List.get(i).getRet_h_qty().toString()) *
                                        Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_h_uom_id(), customerId, payment_type)))
                                        + (Double.parseDouble(return_List.get(i).getRet_l_qty().toString()) *
                                        Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_l_uom_id(), customerId, payment_type)));
                                list.setLineTotal(String.valueOf(linetotal));

                                if (return_List.get(i).getWeighing_item().equals("Y"))
                                list.setOdd_TotalQty(String.valueOf(Double.parseDouble(return_List.get(i).getRet_h_qty()) * Double.parseDouble(return_List.get(i).getRet_h_uom_upc()) + Double.parseDouble(return_List.get(i).getRet_l_qty()) * Double.parseDouble(return_List.get(i).getRet_l_uom_upc())));
                                else
                                list.setOdd_TotalQty(String.valueOf(Integer.parseInt(return_List.get(i).getRet_h_qty()) * Integer.parseInt(return_List.get(i).getRet_h_uom_upc()) + Integer.parseInt(return_List.get(i).getRet_l_qty()) * Integer.parseInt(return_List.get(i).getRet_l_uom_upc())));
                                list.setUpc("");
                                String enabled = CustomerTableAdapter.getVatEnabled(customerId);
                                String vatpercent;
                                if (enabled.equals("Y")) {
                                    list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customerId, return_List.get(i).getItemId()));
                                    vatpercent = RouteItemsTableAdapter.getvatpercentage(customerId, return_List.get(i).getItemId());
                                } else {
                                    list.setVatPercent("0.00");
                                    vatpercent = "0.00";
                                }
                                list.setVatPercent(vatpercent);
                                Double vatAmt = (Double.parseDouble(vatpercent) / 100) * linetotal;
                                list.setVatamt(String.valueOf(vatAmt));
                                list.setDiscount("0");
                                list.setInvoiceId(invoiceId);
                                list.setRequestNumber(returnNumber);
                                list.setCusId(customerId);
                                list.setWeighing_item(return_List.get(i).getWeighing_item());
                                list.setAdj_h_qty(return_List.get(i).getAdj_h_qty());
                                list.setAdj_h_uom_id(return_List.get(i).getAdj_h_uom_id());
                                list.setReturnType(return_type);
                                list.setTranstype(return_List.get(i).getTransType());
                                chmodel.add(list);
                            }else{ PreviousReturnDetailsDataModel list = new PreviousReturnDetailsDataModel();

                                list.setHead_id(String.valueOf(pkey));
                                list.setItem_id(return_List.get(i).getItemId());
                                list.setRsn_id(return_List.get(i).getReasonId());
                                list.setDln_delivery_no("");
                                list.setDld_h_price("");
                                list.setSpec(return_List.get(i).getSpec());

                                list.setPrm_trn_id("");
                                list.setDld_l_price("");
                                list.setDld_h_qty(return_List.get(i).getRet_h_qty());
                                list.setDld_l_qty(return_List.get(i).getRet_l_qty());
                                list.setReqHQTy(return_List.get(i).getReq_h_qty());
                                list.setReqHuomid(return_List.get(i).getReq_h_uom_id());
                                list.setDld_l_qty(return_List.get(i).getRet_l_qty());
                                list.setH_uom_upc("");
                                list.setL_uom_upc("");
                                list.setDld_h_uom_id(return_List.get(i).getRet_h_uom_id());
                                list.setDld_l_uom_id(return_List.get(i).getRet_l_uom_id());

                                list.setDln_id("");
                                list.setPrm_id("");
                                list.setCaseprice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_h_uom_id(), customerId, payment_type));
                                list.setPieceprice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_l_uom_id(), customerId, payment_type));
                                list.setEcaseqty(return_List.get(i).getReq_h_qty());
                                list.setEpieceqty(return_List.get(i).getReq_l_qty());
                                list.setRcaseqty(return_List.get(i).getRet_h_qty());
                                list.setRpieceqty(return_List.get(i).getRet_l_qty());
                                list.setRet_id(return_List.get(i).getRet_id());

                                Double linetotal = (Double.parseDouble(return_List.get(i).getRet_h_qty().toString()) *
                                        Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_h_uom_id(), customerId, payment_type)))
                                        + (Double.parseDouble(return_List.get(i).getRet_l_qty().toString()) *
                                        Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_l_uom_id(), customerId, payment_type)));
                                list.setLineTotal(String.valueOf(linetotal));

                                if (return_List.get(i).getWeighing_item().equals("Y"))
                                list.setOdd_TotalQty(String.valueOf(Double.parseDouble(return_List.get(i).getRet_h_qty()) * Double.parseDouble(return_List.get(i).getRet_h_uom_upc()) + Double.parseDouble(return_List.get(i).getRet_l_qty()) * Double.parseDouble(return_List.get(i).getRet_l_uom_upc())));
                                else
                                list.setOdd_TotalQty(String.valueOf(Integer.parseInt(return_List.get(i).getRet_h_qty()) * Integer.parseInt(return_List.get(i).getRet_h_uom_upc()) + Integer.parseInt(return_List.get(i).getRet_l_qty()) * Integer.parseInt(return_List.get(i).getRet_l_uom_upc())));
                                list.setUpc("");
                                String enabled = CustomerTableAdapter.getVatEnabled(customerId);
                                String vatpercent;
                                if (enabled.equals("Y")) {
                                    list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customerId, return_List.get(i).getItemId()));
                                    vatpercent = RouteItemsTableAdapter.getvatpercentage(customerId, return_List.get(i).getItemId());
                                } else {
                                    list.setVatPercent("0.00");
                                    vatpercent = "0.00";
                                }
                                list.setVatPercent(vatpercent);
                                Double vatAmt = (Double.parseDouble(vatpercent) / 100) * linetotal;
                                list.setVatamt(String.valueOf(vatAmt));
                                list.setDiscount("0");
                                list.setInvoiceId(invoiceId);
                                list.setRequestNumber(returnNumber);
                                list.setCusId(customerId);
                                list.setWeighing_item(return_List.get(i).getWeighing_item());
                                list.setAdj_h_qty(return_List.get(i).getAdj_h_qty());
                                list.setAdj_h_uom_id(return_List.get(i).getAdj_h_uom_id());
                                list.setReturnType(return_type);
                                list.setTranstype(return_List.get(i).getTransType());
                                chmodel.add(list);}
                        }
                    }else{
                        if (!((return_List.get(i).getRet_h_qty().equals("0")) & (return_List.get(i).getRet_l_qty().equals("0")))) {
                            PreviousReturnDetailsDataModel list = new PreviousReturnDetailsDataModel();

                            list.setHead_id(String.valueOf(pkey));
                            list.setItem_id(return_List.get(i).getItemId());
                            list.setRsn_id(return_List.get(i).getReasonId());
                            list.setDln_delivery_no("");
                            list.setDld_h_price("");
                            list.setSpec(return_List.get(i).getSpec());

                            list.setPrm_trn_id("");
                            list.setDld_l_price("");
                            list.setDld_h_qty(return_List.get(i).getRet_h_qty());
                            list.setDld_l_qty(return_List.get(i).getRet_l_qty());
                            list.setReqHQTy(return_List.get(i).getReq_h_qty());
                            list.setReqHuomid(return_List.get(i).getReq_h_uom_id());
                            list.setDld_l_qty(return_List.get(i).getRet_l_qty());
                            list.setH_uom_upc("");
                            list.setL_uom_upc("");
                            list.setDld_h_uom_id(return_List.get(i).getRet_h_uom_id());
                            list.setDld_l_uom_id(return_List.get(i).getRet_l_uom_id());

                            list.setDln_id("");
                            list.setPrm_id("");
                            list.setCaseprice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_h_uom_id(), customerId, payment_type));
                            list.setPieceprice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_l_uom_id(), customerId, payment_type));
                            list.setEcaseqty(return_List.get(i).getReq_h_qty());
                            list.setEpieceqty(return_List.get(i).getReq_l_qty());
                            list.setRcaseqty(return_List.get(i).getRet_h_qty());
                            list.setRpieceqty(return_List.get(i).getRet_l_qty());
                            list.setRet_id(return_List.get(i).getRet_id());

                            Double linetotal = (Double.parseDouble(return_List.get(i).getRet_h_qty().toString()) *
                                    Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_h_uom_id(), customerId, payment_type)))
                                    + (Double.parseDouble(return_List.get(i).getRet_l_qty().toString()) *
                                    Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_l_uom_id(), customerId, payment_type)));
                            list.setLineTotal(String.valueOf(linetotal));
                            if (return_List.get(i).getWeighing_item().equals("Y"))
                            list.setOdd_TotalQty(String.valueOf(Double.parseDouble(return_List.get(i).getRet_h_qty()) * Double.parseDouble(return_List.get(i).getRet_h_uom_upc()) + Double.parseDouble(return_List.get(i).getRet_l_qty()) * Double.parseDouble(return_List.get(i).getRet_l_uom_upc())));
                            else
                            list.setOdd_TotalQty(String.valueOf(Integer.parseInt(return_List.get(i).getRet_h_qty()) * Integer.parseInt(return_List.get(i).getRet_h_uom_upc()) + Integer.parseInt(return_List.get(i).getRet_l_qty()) * Integer.parseInt(return_List.get(i).getRet_l_uom_upc())));
                            list.setUpc("");
                            String enabled = CustomerTableAdapter.getVatEnabled(customerId);
                            String vatpercent;
                            if (enabled.equals("Y")) {
                                list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customerId, return_List.get(i).getItemId()));
                                vatpercent = RouteItemsTableAdapter.getvatpercentage(customerId, return_List.get(i).getItemId());
                            } else {
                                list.setVatPercent("0.00");
                                vatpercent = "0.00";
                            }
                            list.setVatPercent(vatpercent);
                            Double vatAmt = (Double.parseDouble(vatpercent) / 100) * linetotal;
                            list.setVatamt(String.valueOf(vatAmt));
                            list.setDiscount("0");
                            list.setInvoiceId(invoiceId);
                            list.setRequestNumber(returnNumber);
                            list.setCusId(customerId);
                            list.setReturnType(return_type);
                            list.setTranstype(return_List.get(i).getTransType());
                            list.setWeighing_item(return_List.get(i).getWeighing_item());
                            list.setAdj_h_qty(return_List.get(i).getAdj_h_qty());
                            list.setAdj_h_uom_id(return_List.get(i).getAdj_h_uom_id());
                            chmodel.add(list);
                        }

                    }
                }

                NewPreviousReturnDetailTableAdapter.insertAllPreviousReturnDetails(chmodel);
                InvoiceDetialLmdTableAdapter.insertAllPreviousReturnDetails(chmodel);
//                ScheduledReturnTableAdapter.updateStatusForTransaction(customerId);

                if (logFile != null) {
                    logFile.generateHeadLineLog("Good Return data");
                    logFile.generateKeyValueLog("CustomerID", customerId);
                    logFile.generateKeyValueLog("TransactionID", transactionId);
//                    logFile.generateKeyValueLog("Remark", remark);
//                logFile.generateKeyValueLog("Subtotal", "");
//                logFile.generateKeyValueLog("Vat", tvVat.getText().toString().tri);
//                // logFile.generateKeyValueLog("Total", tvHeaderTotalAmount.getText().toString().trim());
//                logFile.generateKeyValueLog("Total", headerTotalAmount.trim());
                    logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                    logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                    logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                    logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                    logFile.generateKeyValueLog("Status", "success");

                    String head = "\n\t" + "ItemId" + "\t" + "salId" + "\t" + "ReasonID" + "\t"
                            + "casePrice" + "\t" + "piecePrice" + "\t" + "EQty" + "\t" + "RQty";
                    logFile.generateValueLog(head);
                    for (int i = 0; i < return_List.size(); i++) {
                        String value = " " + return_List.get(i).getItemId() + "\t      " +
                                "" + "\t         " +
                                return_List.get(i).getReasonId() + "\t          " +
                                "" + "\t        " +
                                "" + "\t        " +
                                return_List.get(i).getRet_h_qty() + "\t         " +
                                return_List.get(i).getRet_l_qty();
                        logFile.generateValueLog(value);
                    }

                }
                //nwPeviousReturnAdapter.notifyDataSetChanged();
//            for (int i = 0; i < return_List.size(); i++) {
//                if(return_List.get(i).getWeighing_item().equals("N")) {
//
//                    int caseqty = Integer.parseInt(return_List.get(i).getReq_h_qty()) - Integer.parseInt(return_List.get(i).getRet_h_qty());
//                    int pieceqty = 0;
//                    ScheduledReturnDetailTableAdapter.updateQty(String.valueOf(caseqty), String.valueOf(pieceqty), return_List.get(i).getItemId(),
//                            returnNumber);
//                }
//
//            }
//            new CustomAlertDialog.Builder()
//                    .with(this)
//                    .setTitle("")
//                    .setDescription(getString(R.string.Do_you_want_to_continue))
//                    .setPositiveButtonText(getString(R.string.yes))
//                    .setNegativeButtonText(getString(R.string.no))
//                    .setTag("share")
//                    .setSupplementValues(new String[]{String.valueOf(pkey), customerId})
//                    .setListener(this)
//                    .isCancelable(false)
//                    .show();

                Toast.makeText(this, getResources().getString(R.string.Successfully_added), Toast.LENGTH_SHORT).show();
                this.finish();

            }
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }

    }

    @Override
    public void TextChange(int pos, int index, String val) {

    }

    @Override
    public void cancel(int pos, String prmtrnid, int type) {

    }

    @Override
    public void PopUp(int pos) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("proceed")) {
                PreviousReturnConfirmDialogFragment newDialogFragment = new PreviousReturnConfirmDialogFragment();
                Bundle bundle = new Bundle();
                bundle.putString("amount", "0.00");
                newDialogFragment.setArguments(bundle);
                FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                newDialogFragment.show(transaction, "New_Dialog_Fragment");
            }
           else if (String.valueOf(tag).equals("returnApproval")) {
                finish();
            }
            else if (String.valueOf(tag).equals("zeroDelivery")) {
                return_List.clear();
                ReturnBatchLMDDataTableAdapter.deleteTempTable(req_number);
                PendingReturnTableAdapter.deleteTempTable(returnNumber);
                ScheduledReturnTableAdapter.update_status(req_number, "N", customerId);
                finish();
            }

        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("share")) {
                Toast.makeText(this, getResources().getString(R.string.Successfully_added), Toast.LENGTH_SHORT).show();
                this.finish();
            }
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }
    }


    private void spinnerFilter(String catId, String subCatId) {
        try {
            ArrayList<ReturnDataModel> list = new ArrayList<>();
            for (int i = 0; i < return_List.size(); i++) {
                ReturnDataModel model = return_List.get(i);
                if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                    list.add(model);
                } else if (!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))) {
                    if (catId.equals(model.getCatId())) {
                        list.add(model);
                    }
                } else if (catId.equals("0") && !subCatId.equals("0")) {
                    if (subCatId.equals(model.getSubCatId())) {
                        list.add(model);
                    }
                } else if (!(catId.equals("0") && subCatId.equals("0"))) {
                    if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatId())) {
                        list.add(model);
                    }
                }
            }
            return_Adapter.updateList(list);
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }
//        if (list.size() == 0) {
//            tvNoData.setVisibility(View.VISIBLE);
//        } else {
//            tvNoData.setVisibility(View.GONE);
//        }
    }

    public Boolean isExcessData() {
        try {

            for (int i = 0; i < return_List.size(); i++) {
                if (!((return_List.get(i).getExcessQty().equals("0")) || return_List.get(i).getExcessQty().equals("0.000")|| return_List.get(i).getExcessQty().equals("0.00")|| return_List.get(i).getExcessQty().equals("0.0"))) {
                    return true;
                }
//            if (deliveryDetailList.get(i).getQtychanged().equals("1")) {
//                return true;
//            }
            }
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }
        return false;
    }
    public Boolean isExcessData2() {

        try {
            for (int i = 0; i < return_List.size(); i++) {
                String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(return_List.get(i).getItemId(), return_List.get(i).getRet_h_uom_id());
                String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(return_List.get(i).getItemId(), return_List.get(i).getRet_l_uom_id());

                String batchUomReqHUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(return_List.get(i).getItemId(), return_List.get(i).getReq_h_uom_id());
                String batchUomReqLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(return_List.get(i).getItemId(), return_List.get(i).getReq_l_uom_id());
if (return_List.get(i).getWeighing_item().equals("Y")){
                double totalRtnQty = (Double.parseDouble(return_List.get(i).getRet_h_qty()) * Double.parseDouble(batchUomUpc)) + (Double.parseDouble(return_List.get(i).getRet_l_qty()) * Double.parseDouble(batchUomLUpc));
                double totalReqQty = (Double.parseDouble(return_List.get(i).getReq_h_qty()) * Double.parseDouble(batchUomReqHUpc)) + (Double.parseDouble(return_List.get(i).getReq_l_qty()) * Double.parseDouble(batchUomReqLUpc));

                if(totalRtnQty > totalReqQty)
                    return true;
            }
else{
    int totalRtnQty = (Integer.parseInt(return_List.get(i).getRet_h_qty()) * Integer.parseInt(batchUomUpc)) + (Integer.parseInt(return_List.get(i).getRet_l_qty()) * Integer.parseInt(batchUomLUpc));
    int totalReqQty = (Integer.parseInt(return_List.get(i).getReq_h_qty()) * Integer.parseInt(batchUomReqHUpc)) + (Integer.parseInt(return_List.get(i).getReq_l_qty()) * Integer.parseInt(batchUomReqLUpc));

    if(totalRtnQty > totalReqQty)
        return true;

}
            }
            return false;
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }
       return false;
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == PreDeliveryReturnRequestApprovalTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    //masterdatanotification( String.valueOf(supplementary));
                    progressBar.dismiss();

                } else {
                    progressBar.dismiss();
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.PreDeliveryReturnRequestApprovalJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
//                        if (res[0][1].contains("Return Request for approval submitted successfully")) {
                        if (res[0][1].contains("Success")) {
                            saveApprovalData(res[0][2]);
                            ReturnApprovalMsgFragment newDialogFragment = new ReturnApprovalMsgFragment();
                            FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                            newDialogFragment.show(transaction, "New_Dialog_Fragment");
                        } else {
                            showAlertDialog(res[0][0], res[0][1],
                                    getResources().getString(R.string.ok), "", "returnApproval");
                        }

                    } else {

                    }
                }


            }

        if (tag == SelReturnApprovalHeaderTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                progressBar.dismiss();
                //getcustomerdata();
                getApprovalData();
            } else {

                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SelReturnApprovalHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {

                    ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                    for (int i = 0; i < res.length; i++) {
                        ApprovalStatusList model = new ApprovalStatusList();
                        model.setStatus(res[i][0]);
//                        model.setRemark(res[i][1]);
                        model.setReasonCode(res[i][1]);
                        model.setReasonName(res[i][2]);
                        model.setItemCode(res[i][3]);
                        model.setItemName(res[i][4]);
                        model.setItemId(res[i][5]);

                        model.setReqId(returnNumber);
                        approvalList.add(model);
                    }
                    ReturnApprovalStatusTableAdapter.insertAllApprovalData(approvalList);
                    getApprovalData();

                    btn_confirm.setEnabled(true);
                    btn_confirm.setVisibility(View.VISIBLE);
                    ivMenu.setVisibility(View.GONE);
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }

                } else {
                    if (logFile != null) {
//                           logFile.generateHeadLineLog(Constants.LoadInDetailNewTag);
                        logFile.generateKeyValueLog("Response", response);

                    }
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    // getcustomerdata();
                }
                getApprovalData();

            }
        }

        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    private void saveApprovalData(String approvedTransId) {
        try {
            PreviousReturnHeaderDataModel model = new PreviousReturnHeaderDataModel();
            model.setTransaction_id(transactionId);
            model.setCus_id(customerId);
            model.setType("SC");
            LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
            model.setGeo_code(geoData.getLatLong());
            model.setGeo_name(geoData.getAddress());
            Double subtotamt = -Double.parseDouble("0");
            model.setTotal_AmountRtn(subtotamt);
            model.setRequestNumber(returnNumber);
            model.setReturn_number(returnNumber);
            model.setInvoiceId(invoiceId);
            model.setRtnId(requestId);
            model.setReturnType(return_type);

//            model.setVatRtn(0.00);
            Double subtotal = subtotamt;
            Double vat = Double.parseDouble("0");
            model.setTotal_AmountRtn(0.00);
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                model.setMode(Variables.ONLINE);
            } else {
                model.setMode(Variables.OFFLINE);
            }
            cusData = CustomerTableAdapter.getSingleCustomerType(customerId);
            if (cusData.getRcs_CusType().equals("CS")) {
                model.setPayment_type("HC");
            } else {
                model.setPayment_type("CR");
            }
            int pkey = PendingReturnTableAdapter.insertNewPreviousReturnHeader(model,approvedTransId);

            String returnNum = "";

            String rtnSeq = RouteTableAdapter.GetNextRtnSequence();
            returnNum = "SC_" + LoginSharedPref.getRouteCode() + "_" + rtnSeq;
            PendingReturnTableAdapter.updateReturnNumber(pkey, returnNum);
            RouteTableAdapter.UpdateRtnSequence();
            ScheduledReturnTableAdapter.update_status(req_number, "P", customerId);

//        ScheduledReturnTableAdapter.update_status(returnNumber, "PE", customerId);
            if (pkey > 0) {
                ArrayList<PreviousReturnDetailsDataModel> chmodel = new ArrayList<>();
                Double totdiscnew = 0.0;
                for (int i = 0; i < return_List.size(); i++) {
                    if (!((return_List.get(i).getRet_h_qty().equals("0")) & (return_List.get(i).getRet_l_qty().equals("0")))) {
                        PreviousReturnDetailsDataModel list = new PreviousReturnDetailsDataModel();
                        list.setHead_id(String.valueOf(pkey));
                        list.setItem_id(return_List.get(i).getItemId());
                        list.setRsn_id(return_List.get(i).getReasonId());
                        list.setDln_delivery_no("");
                        list.setDld_h_price("");
                        list.setSpec(return_List.get(i).getSpec());
                        list.setPrm_trn_id("");
                        list.setDld_l_price("");
                        list.setDld_h_qty(return_List.get(i).getRet_h_qty());
                        list.setDld_l_qty(return_List.get(i).getRet_l_qty());
                        list.setAdj_h_qty(return_List.get(i).getAdj_h_qty());
                        list.setReqHQTy(return_List.get(i).getReq_h_qty());
                        list.setReqHuomid(return_List.get(i).getReq_h_uom_id());
                        list.setAdj_h_uom_id(return_List.get(i).getAdj_h_uom_id());
                        list.setAdj_h_upc("");
                        list.setH_uom_upc("");
                        list.setL_uom_upc("");
                        list.setDld_h_uom_id(return_List.get(i).getRet_h_uom_id());
                        list.setDld_l_uom_id(return_List.get(i).getRet_l_uom_id());

                        list.setDln_id("");
                        list.setPrm_id("");

                        list.setEcaseqty(return_List.get(i).getReq_h_qty());
                        list.setEpieceqty(return_List.get(i).getReq_l_qty());
                        list.setLineTotal("");
                        list.setVatPercent("");
                        list.setVatamt("");
                        list.setOdd_totalQty("");
                        list.setUpc("");
                        list.setDiscount("");
                        list.setInvoiceId(invoiceId);
                        list.setReturnNumber(returnNum);
                        list.setSpec(return_List.get(i).getSpec());
                        list.setCusId(customerId);
                        list.setWeighing_item(return_List.get(i).getWeighing_item());
                        list.setRet_id(return_List.get(i).getRet_id());
                        list.setExcessQty(return_List.get(i).getExcessQty());
                        list.setTranstype(return_List.get(i).getTransType());
                        chmodel.add(list);
                    }
                }
                PendingReturnDetailTableAdapter.insertAllPreviousReturnDetails(chmodel);

                if (logFile != null) {
                    logFile.generateHeadLineLog("Good Return data");
                    logFile.generateKeyValueLog("CustomerID", customerId);
                    logFile.generateKeyValueLog("TransactionID", transactionId);
//
                    logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                    logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                    logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                    logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                    logFile.generateKeyValueLog("Status", "success");

                    String head = "\n\t" + "ItemId" + "\t" + "salId" + "\t" + "ReasonID" + "\t"
                            + "casePrice" + "\t" + "piecePrice" + "\t" + "EQty" + "\t" + "RQty";
                    logFile.generateValueLog(head);
                    for (int i = 0; i < return_List.size(); i++) {
                        String value = " " + return_List.get(i).getItemId() + "\t      " +
                                "" + "\t         " +
                                return_List.get(i).getReasonId() + "\t          " +
                                "" + "\t        " +
                                "" + "\t        " +
                                return_List.get(i).getRet_h_qty() + "\t         " +
                                return_List.get(i).getRet_l_qty();
                        logFile.generateValueLog(value);
                    }

                }
            }
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }

    }

    @Override
    public void deliveryApproval() {
        finish();
    }
    private void sendReturnDataForApproval() {
        try {
//        String routeId="";
//        if(LoginSharedPref.getIsHelperRoute().equals("Y")){
//            routeId = LoginSharedPref.getParentRoute();
//        }
//        else
//        {
//            routeId = LoginSharedPref.getRouteId();
//        }
        Log.d("ReturnID",requestId);
        Log.d("UserId",LoginSharedPref.getUsrId());
        Log.d("Status","P");
        Log.d("udpID",StartEndDayProcessSharedPref.getUdpId());
        Log.d("rotID",LoginSharedPref.getRouteId());
        Log.d("ReqID","");
        Log.d("ReturnType","BR");
        Log.d("ReturnMode","WOI");
        Log.d("cus_ID",customerId);
        Log.d("CompanyCode",LoginSharedPref.getRotCompanyCode());
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transactionId);
            if (cseID.length() == 0) {
                cseID = "0";
            }

            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.PreDeliveryReturnRequestApprovalPHP)
                        .setTag(PreDeliveryReturnRequestApprovalTag)
                        .setKeys(Constants.PreDeliveryReturnRequestApprovalKeys)
//                        .setValues(new String[]{requestId, LoginSharedPref.getUsrId(), "PD", StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(), getApprovalItemsJson()})
                        .setValues(new String[]{requestId, LoginSharedPref.getUsrId(),"P",getApprovalItemsJson(), StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(),"","BR","WOI",customerId,getItemBatchJson(),LoginSharedPref.getRotCompanyCode(),cseID})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", Constants.UserListTag);
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }
    }
    private String getItemBatchJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        vanStockBatchList= ReturnBatchLMDDataTableAdapter.getAllBatchItems();
        for (int i = 0; i < vanStockBatchList.size(); i++) {
            obj = new JSONObject();
            try {
                DateTimeModel model2 = new DateTimeModel();
                model2.setValue(vanStockBatchList.get(i).getBatch_Date());
                model2.setFromFormat(DateTimeModel.DDMMMYYYY);
                model2.setToFormat(DateTimeModel.YYYYMMDD);
                String date = DateTimeUtils.parseTwoDateFormats(model2);
                obj.put("PrdID", vanStockBatchList.get(i).getItemId());
                obj.put("BatchNum", vanStockBatchList.get(i).getBatch_Code());
                obj.put("BatchExpiry", date);
                obj.put("BatchQty", vanStockBatchList.get(i).getBatchQty());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInBatchJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }
    private void getApprovalStatus() {
        try {
            if (isPage.equals("approved")) {
                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {
                    if (!progressBar.isShowing()) {
                        progressBar.setCancelable(false);
                        progressBar.show();
                    }
                    new CustomVolleyRequest.Builder()
                            .with(this)
                            .setUrl(URLNEW + SelReturnApprovalHeaderPHP)
                            .setTag(SelReturnApprovalHeaderTag)
                            .setKeys(Constants.SelReturnApprovalHeaderKeys)
                            .setValues(new String[]{approval_trans_id})
                            .setListener(this)
                            .setLogfile(true)
                            .start();
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                            getResources().getString(R.string.ok), "", Constants.UserListTag);
                    getApprovalData();
                    //  getcustomerdata();

                }
            } else {
                getApprovalData();
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                    getResources().getString(R.string.ok),"", "");
        }
    }

    private String getApprovalItemsJson() {
        JSONObject obj;
        JSONArray jsonArray1 = new JSONArray();
        double vatNew = 0.00;
        double subtotal = 0.00;

        for (int i = 0; i < return_List.size(); i++) {
            double linetotal = 0.00;
            if (!((return_List.get(i).getRet_h_qty().equals("0")) || (return_List.get(i).getRet_l_qty().equals("0")))) {
                String lower = RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_l_uom_id(), customerId, cusData.getRcs_CusType());
                String higher = RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_h_uom_id(), customerId, cusData.getRcs_CusType());
                linetotal = (Double.parseDouble(return_List.get(i).getRet_h_qty()) * Double.parseDouble(higher)
                        + (Double.parseDouble(return_List.get(i).getRet_l_qty()) * Double.parseDouble(lower)));
                subtotal += linetotal;

                String enabled = CustomerTableAdapter.getVatEnabled(customerId);
                if (enabled.equals("Y")) {
                    double vat = (Double.parseDouble(return_List.get(i).getVatPercentage()) / 100) * linetotal;
                    vatNew += vat;
                }
            }
            obj = new JSONObject();
            try {
                obj.put("ItemId", return_List.get(i).getItemId());
                obj.put("HigherUOM", return_List.get(i).getRet_h_uom_id());
                obj.put("HigherQty", return_List.get(i).getRet_h_qty());
                obj.put("LowerUOM", return_List.get(i).getRet_l_uom_id());
                obj.put("LowerQty", return_List.get(i).getRet_l_qty());
                obj.put("ReasonId", return_List.get(i).getReasonId());
                obj.put("invid", "0");
                obj.put("Type",  "");
                obj.put("rad_VAT", vatNew);
                obj.put("rad_GrandTotal", subtotal);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray1.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray1));
        return String.valueOf(jsonArray1);

    }

    public Boolean isNoExcessData() {
        int flag = 0;
        for (int i = 0; i < return_List.size(); i++) {
           try {
                if (return_List.get(i).getApprovalStatus().equals("R")) {
                    if ((return_List.get(i).getExcessQty().equals("0") || return_List.get(i).getExcessQty().contains("0.000"))) {
                        flag = 1;
                    } else {
                        flag = 0;
                        break;
                    }
                } else {
                    flag = 0;
                    break;
                }
            }
            catch (Exception e){
                showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e),
                        getResources().getString(R.string.ok),"", "");
            }
        }
        if(flag == 1){
            return true;
        }
        else {
            return false;
        }
    }
}