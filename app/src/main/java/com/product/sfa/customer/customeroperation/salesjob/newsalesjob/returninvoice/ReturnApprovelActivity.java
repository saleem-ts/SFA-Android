package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.dynamic.NewSalesJobDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.ReturnApprovalStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;

import com.product.sfa.utils.sqlite.model.PreviousReturnDetailsDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetReturnApprovalItemStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetReturnApprovalItemStatusTag;
import static com.product.sfa.utils.volley.Constants.GetReturnApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetReturnApprovalStatusTag;

public class ReturnApprovelActivity extends AppCompact implements  CustomAlertDialogOld.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack,ApprovalListener{
    private RecyclerView rvItems;
    private Spinner rtnTypeSpinner;
    SpinnerAdapter rtnTypeAdapter;
    private ArrayList<PreviousReturnDetailsDataModel> item_list = new ArrayList<>();
    private ArrayList<SpinnerDataModel> returnList;

    ImageView ivBack;
    TextView tv_status,tvActivityTitle,tvSubTotal,tvVat,tvTotalAmount,tvSubTotalAmt,tvVatAmt,tvInvoiceNo,tvRetNo,tvDate,tvTime;
    Button btnProceed,iconimg;
    String PageNameNew;
    LanguageManager languageManager;
    String cusId,transactionId,payment_type,isPage,PageName,Subtotal,Vat,Total,transId,retType;

    RelativeLayout rl_title,rlBack,rl_refresh;
    View albView;
    private ArrayList<ReturnArrayList> itemList = new ArrayList<>();
    String type, oty_id, headId, customer_id,comments,retno,datetime;
    String[] itemName = {"Shirt","Shirt","Shirt","Shirt","Shirt","Shirt","Shirt","Shirt"};
    String[] orderType = {"G","B","B","G","G","B","B","G"};
    String[] invoiceNo = {"123456123456","123456123456","123456123456","123456123456","123456123456","123456123456","123456123456","123456123456"};
    String[] reason = {"ECS","EXP","EXP","EXP","EXP","EXP","EXP","EXP"};
    String[] caseQty = {"1","1","1","1","1","1","1","1"};
    String[] pieceQty = {"1","1","1","1","1","1","1","1"};
    String[] amount = {"120.00","120.00","120.00","120.00","120.00","120.00","120.00","120.00"};
    ProgressBar progressBar;
    private LogFile logFile;
    public  String GROpenReturn_ApprovalId,BROpenReturn_ApprovalId;

    String headerid;
    private ReturnApprovelAdapter returnDetailAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            SalesTransactionHeaderTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            ReturnApprovalStatusTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            RouteTableAdapter.init(this);
            setContentView(R.layout.activity_return_approvel);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getItemdata();
            listeners();
            btnProceed.setVisibility(View.GONE);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }



    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            cusId = getIntent().getStringExtra("customer_id");
            transactionId = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
            isPage = getIntent().getStringExtra("isPage");
            PageName = getIntent().getStringExtra("PageName");
            Subtotal = getIntent().getStringExtra("Subtotal");
            Vat = getIntent().getStringExtra("Vat");
            Total = getIntent().getStringExtra("Total");
            transId = getIntent().getStringExtra("transId");
            retType = getIntent().getStringExtra("retType");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cusId = savedInstanceState.getString("customer_id");
        transactionId = savedInstanceState.getString("transaction_id");
        payment_type = savedInstanceState.getString("payment_type");
        isPage = savedInstanceState.getString("isPage");
        PageName = savedInstanceState.getString("PageName");
        Subtotal = savedInstanceState.getString("Subtotal");
        Vat = savedInstanceState.getString("Vat");
        Total = savedInstanceState.getString("Total");
        transId = savedInstanceState.getString("transId");
        retType = savedInstanceState.getString("retType");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", cusId);
        outState.putString("transaction_id", transactionId);
        outState.putString("payment_type", payment_type);
        outState.putString("isPage", isPage);

        outState.putString("PageName", PageName);
        outState.putString("Subtotal", Subtotal);
        outState.putString("Vat", Vat);
        outState.putString("Total", Total);
        outState.putString("transId", transId);
        outState.putString("retType", retType);

    }

    private void initCustomerRecyclerView() {
        try {

            rvItems = findViewById(R.id.rv_items_return_detail);
            setCustomerLayoutManager();
            returnDetailAdapter = new ReturnApprovelAdapter(this, itemList, PageName);
            rvItems.setAdapter(returnDetailAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }
    private void listeners(){
        try {

            rlBack.setOnClickListener(view -> {
                //Toast.makeText(this, getResources().getString(R.string.Successfully_added), Toast.LENGTH_SHORT).show();
                // intent = new Intent(ReturnNewActivity.this, NewSalesJobActivity.class);
                ReturnApprovalStatusTableAdapter.deleteApprovalTable();

                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_cancel_this_approval), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
            });

            rl_refresh.setOnClickListener(view -> {

                //tv_status.setText("Approved");
                getApprovalStatus();
            });
            btnProceed.setOnClickListener(view -> {
                if (!isData()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.There_is_no_return_quantity), getResources().getString(R.string.ok), "", "");
                } else {
                    Double subtotal = 0.0;
                    Double vatNew = 0.0;
                    for (int i = 0; i < itemList.size(); i++) {
                        if (itemList.get(i).getApprovalStatus().equals("R")) {
                            String HUomPrice = SalesTransactionDetailTableAdapter.GetHigherPrice(itemList.get(i).getItemId(), PageName, retType, "R");
                            String HUomQty = SalesTransactionDetailTableAdapter.GetHigherQty(itemList.get(i).getItemId(), PageName, retType, "R");
                            String LUomPrice = SalesTransactionDetailTableAdapter.GetLowerPrice(itemList.get(i).getItemId(), PageName, retType, "R");
                            String LUomQty = SalesTransactionDetailTableAdapter.GetLowerQty(itemList.get(i).getItemId(), PageName, retType, "R");
                            Double linetotal = (Double.parseDouble(HUomQty) * Double.parseDouble(HUomPrice)
                                    + (Double.parseDouble(LUomQty) * (Double.parseDouble(LUomPrice))));
                            subtotal = subtotal + linetotal;
                            String enabled = CustomerTableAdapter.getVatEnabled(cusId);
                            if (enabled.equals("Y")) {
                                String vatPercent = RouteItemsTableAdapter.getvatpercentage(cusId, itemList.get(i).getItemId());
                                double vat = (Double.parseDouble(vatPercent) / 100) * linetotal;
                                vatNew = vatNew + vat;

                            }
                        }
                    }

                    if (String.valueOf(PageName).toString().trim().equals("GR")) {
                        // String ret = SalesTransactionHeaderTableAdapter.GoodReturnAmount();
                        SalesTransactionHeaderTableAdapter.updateOpenReturnApprovalId(GROpenReturn_ApprovalId);

                        SalesTransactionHeaderTableAdapter.updateGoodReturnAmountReduce(subtotal);
                        SalesTransactionHeaderTableAdapter.updateGoodReturnVatReduce(vatNew);
                    } else {
                        SalesTransactionHeaderTableAdapter.updateBROpenReturnApprovalId(BROpenReturn_ApprovalId);

                        SalesTransactionHeaderTableAdapter.updateBadReturnAmountReduce(subtotal);
                        SalesTransactionHeaderTableAdapter.updateBadReturnVatReduce(vatNew);
                    }

                    for (int i = 0; i < itemList.size(); i++) {
                        if (itemList.get(i).getApprovalStatus().equals("R")) {
                            SalesTransactionDetailTableAdapter.deleteForReturn(itemList.get(i).getItemId(), PageName, retType, "R");
                        }
                    }

                    Toast.makeText(this, getResources().getString(R.string.Successfully_added), Toast.LENGTH_SHORT).show();
                    // intent = new Intent(ReturnNewActivity.this, NewSalesJobActivity.class);
                    Intent intent = new Intent(ReturnApprovelActivity.this, NewSalesJobDynamicActivity.class);
                    intent.putExtra("customer_id", cusId);
                    intent.putExtra("transaction_id", transactionId);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("isPage", "salesNew");
                    startActivity(intent);
                    this.finish();
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onBackPressed() {
        try {
            ReturnApprovalStatusTableAdapter.deleteApprovalTable();
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_cancel_this_approval), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void getApprovalStatus() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//            if (!progressBar.isShowing()) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//            }
            progressBar.setCancelable(false);
            if (!progressBar.isShowing()) {
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(getApplicationContext())
                    .setUrl(URLNEW + GetReturnApprovalStatusPHP)
                    .setTag(GetReturnApprovalStatusTag)
                    .setKeys(Constants.GetReturnApprovalStatusKeys)
                    .setValues(new String[]{transId,LoginSharedPref.getUsrId()})
                    .setListener(this)
                    .setLogfile(true)
                    //.setSupplementary(i)
                    .start();
        } else {
            //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
            //        getResources().getString(R.string.ok), "", Constants.UserListTag);
        }
    }

    private void getApprovalItemLevelStatus() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//            if (!progressBar.isShowing()) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//            }
            progressBar.setCancelable(false);
            if (!progressBar.isShowing()) {
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(getApplicationContext())
                    .setUrl(URLNEW + GetReturnApprovalItemStatusPHP)
                    .setTag(GetReturnApprovalItemStatusTag)
                    .setKeys(Constants.GetReturnApprovalItemStatusKeys)
                    .setValues(new String[]{transId,LoginSharedPref.getUsrId()})
                    .setListener(this)
                    .setLogfile(true)
                    //.setSupplementary(i)
                    .start();
        } else {
            //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
            //        getResources().getString(R.string.ok), "", Constants.UserListTag);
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
    private void initValuesToViews() {
        try {

            if (retType.equals("OP")) {
                tvInvoiceNo.setVisibility(View.INVISIBLE);
            } else {
                tvInvoiceNo.setVisibility(View.VISIBLE);

            }

            if (retType.equals("OP") && PageName.equals("GR")) {
                tvActivityTitle.setText(getResources().getString(R.string.Good_Return_Open));
            } else if (retType.equals("OP") && PageName.equals("BR")) {
                tvActivityTitle.setText(getResources().getString(R.string.bad_Return_Open));
            } else if (retType.equals("RE") && PageName.equals("BR")) {
                tvActivityTitle.setText(getResources().getString(R.string.bad_Return_Restricted));
            } else if (retType.equals("RE") && PageName.equals("GR")) {
                tvActivityTitle.setText(getResources().getString(R.string.good_Return_Restricted));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }
    private void cast() {
        try {

            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvSubTotalAmt = findViewById(R.id.tv_sub_total_val_return_detail);
            tvVatAmt = findViewById(R.id.tv_vat_val_return_detail);
            tvTotalAmount = findViewById(R.id.tv_total_val_return_detail);
            btnProceed = findViewById(R.id.btn_proceed_return_detail);
            rl_title = albView.findViewById(R.id.rl_title);
            rl_refresh = findViewById(R.id.rl_refresh);
            tv_status = findViewById(R.id.tv_pending_approval);
            tvInvoiceNo = findViewById(R.id.tv_delno_return);
            if (logFile == null)
                logFile = new LogFile(this);

//        iconimg = findViewById(R.id.btn_customer_icon_profile);
//        tvRetNo=findViewById(R.id.tv_request_code_previous_return_home_adapter);
//        tvRetType=findViewById(R.id.tv_category_previous_return_home_adapter);
//        tvDate=findViewById(R.id.tv_date_previous_return_home_adapter);
//        tvTime=findViewById(R.id.tv_time_previous_return_home_adapter);
            // rtnTypeSpinner = findViewById(R.id.sp_select_type_Previous_return_detail);
//        returnList = new ArrayList<>();


            //ivSearch = findViewById(R.id.iv_search_rework_detail_return);
            //etSearch = findViewById(R.id.et_search_rework_detail_return);
            //ivClear = findViewById(R.id.iv_clear_rework_detail_return);
            //itemSpinner = findViewById(R.id.sp_completed_items__rework_detail_return);
            //tvRemark = findViewById(R.id.tv_remarks_rework_details);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);

            new DismissKeyboard(this, findViewById(R.id.rl_return_detail));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void getItemdata(){
        try {

            itemList.clear();
            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            String PageNameNew = "";
            if (PageName.equals("GR")) {
                PageNameNew = "'GR','BBFGR'";
            } else {
                PageNameNew = "'BR','BBFBR'";
            }

            list = SalesTransactionDetailTableAdapter.getSalesDetailsReturnApproval(PageNameNew);
            for (int i = 0; i < list.size(); i++) {

                ReturnArrayList model = new ReturnArrayList();
                //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
                model.setTransType(list.get(i).getTransactionType());
                if (languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getCld_itm_id()));
                } else {
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getCld_itm_id()));

                }
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getCld_itm_id()));
                model.setItemId(list.get(i).getCld_itm_id());
                if (languageManager.getLang().equals("en")) {

                    model.setReason(ReasonTableAdapter.getSingleReasonName(list.get(i).getRsn_id()));
                } else {
                    model.setReason(ReasonTableAdapter.getSingleArabicReasonName(list.get(i).getRsn_id()));

                }
                model.setApprovalReasonId(list.get(i).getApprovalReasonId());
                //} else {
                //    model.setArabicName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getCld_itm_id()));
                //    model.setReason(ReasonTableAdapter.getSingleArabicReasonName(list.get(i).getRsn_id()));
                //}

                model.setApprovalStatus(list.get(i).getApprovalStatus());
                model.setCaseQty(list.get(i).getH_uom_qty());
                Log.d("case", list.get(i).getH_uom_qty());
                model.setPieceQty(list.get(i).getL_uom_qty());
                model.setInvoiceNo(list.get(i).getRet_Invoice_No());
                //model.setMode(list.get(i).getMode());
                model.setMode("Offline");
                model.setCasePrice(list.get(i).getH_uom_price());
                model.setPiecePrice(list.get(i).getL_uom_price());
                // model.setH_uom_name(list.get(i).getH_uom_name());
                // model.setL_uom_name(list.get(i).getL_uom_name());

                Double subTotal = (Double.parseDouble(list.get(i).getH_uom_qty()) * Double.parseDouble(list.get(i).getH_uom_price()) +
                        Double.parseDouble(list.get(i).getL_uom_qty()) * Double.parseDouble(list.get(i).getL_uom_price()))
                        - Double.parseDouble(list.get(i).getDiscount());
                String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                String enabled = CustomerTableAdapter.getVatEnabled(cusId);


                model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getH_uom_id()));
                model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getL_uom_id()));

                model.setH_uom_id(list.get(i).getH_uom_id());
                model.setL_uom_id(list.get(i).getL_uom_id());
                model.setH_uom_upc(list.get(i).getH_uom_upc());
                model.setL_uom_upc(list.get(i).getL_uom_upc());
                model.setPrn_trn_id(list.get(i).getPrm_trn_id());
                model.setPrm_id(list.get(i).getPrm_id());
                model.setRetType(list.get(i).getRetType());
                model.setSpec(list.get(i).getSpec());
                model.setRet_Invoice_No(list.get(i).getRet_Invoice_No());

                //Double subTotal = Double.parseDouble(list.get(i).getCaseQty()) * Double.parseDouble(list.get(i).getCasePrice()) +
                //        Double.parseDouble(list.get(i).getPieceQty()) * Double.parseDouble(list.get(i).getPiecePrice());
                //String SubTot = String.format("%.2f", subTotal);
                model.setAmount(SubTot);

                if (enabled.equals("")) {
                    model.setIsVatEnabled("Y");
                } else {
                    model.setIsVatEnabled(enabled);
                }
                //model.setVatPercentage(CustomerItemsTableAdapter.getSingleVatPercent(customer_id, list.get(i).getCld_itm_id()));
                model.setVatPercentage(RouteItemsTableAdapter.getvatpercentage(cusId, list.get(i).getCld_itm_id()));
                itemList.add(model);

            }
            returnDetailAdapter.notifyDataSetChanged();
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }

    public void priceCalculation() {
        try {

            double subTotalNew = 0.0;
            double vatNew = 0.00;


            for (int i = 0; i < itemList.size(); i++) {

                double lineTotal = (Double.parseDouble(itemList.get(i).getCaseQty()) *
                        Float.parseFloat(itemList.get(i).getCasePrice()) + Double.parseDouble(itemList.get(i).getPieceQty()) *
                        Float.parseFloat(itemList.get(i).getPiecePrice()));
                subTotalNew = subTotalNew + lineTotal;
                String enabled = CustomerTableAdapter.getVatEnabled(cusId);
                if (enabled.equals("Y")) {
                    double vat = (Double.parseDouble(itemList.get(i).getVatPercentage()) / 100) * lineTotal;
                    vatNew = vatNew + vat;
                }

            }


            double subTotalNewR = 0.0;
            double vatNewR = 0.00;


            for (int i = 0; i < itemList.size(); i++) {
                if (itemList.get(i).getApprovalStatus().equals("R")) {
                    double lineTotal = (Integer.parseInt(itemList.get(i).getCaseQty()) *
                            Float.parseFloat(itemList.get(i).getCasePrice()) + Integer.parseInt(itemList.get(i).getPieceQty()) *
                            Float.parseFloat(itemList.get(i).getPiecePrice()));
                    subTotalNewR = subTotalNewR + lineTotal;
                    String enabled = CustomerTableAdapter.getVatEnabled(cusId);
                    if (enabled.equals("Y")) {
                        double vat = (Double.parseDouble(itemList.get(i).getVatPercentage()) / 100) * lineTotal;
                        vatNewR = vatNewR + vat;
                    }
                }

            }

            double subTotal = subTotalNew - subTotalNewR;
            double vat = vatNew - vatNewR;


            tvSubTotalAmt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            tvVatAmt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat) + " ");
            tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " -" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vat) + " ");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == GetReturnApprovalStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {

                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetReturnApprovalStatusJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
//                    if(res[0][0].equals("P")){
//                        tv_status.setText("Pending");
//                    }
//                    else {
                            String approvalId = (res[0].length > 1 && res[0][1] != null) ? res[0][1] : "";

                            if (res[0][0].equals("AT")) {
                                btnProceed.setVisibility(View.INVISIBLE);
                                tv_status.setText(getResources().getString(R.string.action_taken));
                                if(PageName.equals("GR")) {
                                    GROpenReturn_ApprovalId = approvalId;
                                }else
                                {
                                    BROpenReturn_ApprovalId = approvalId;
                                }
                                getApprovalItemLevelStatus();
                                rl_refresh.setVisibility(View.GONE);
                            } else {
                                tv_status.setText(getResources().getString(R.string.pending));
                                btnProceed.setVisibility(View.INVISIBLE);

                            }
//                    }


                        }
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetReturnApprovalStatusPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            } else if (tag == GetReturnApprovalItemStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();
                    getItemdata();
                } else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetReturnApprovalItemStatusJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {

                            ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                            for (int i = 0; i < res.length; i++) {
                                ApprovalStatusList model = new ApprovalStatusList();
                                model.setStatus(res[i][0]);
                                model.setItemId(res[i][1]);
                                model.setReasonId(res[i][2]);
                                model.setInvoiceNo(res[i][3]);
                                if (retType.equals("OP")) {
                                    if(isPage.equals("GR")) {
                                        SalesTransactionHeaderTableAdapter.updateOpenReturnApprovalId(GROpenReturn_ApprovalId);
                                    }
                                    else{
                                        SalesTransactionHeaderTableAdapter.updateBROpenReturnApprovalId(BROpenReturn_ApprovalId);

                                    }
                                    SalesTransactionDetailTableAdapter.updateQtyWithReason(res[i][1], res[i][0], res[i][2], PageName, retType);
                                } else if (retType.equals("RE")) {
                                    SalesTransactionDetailTableAdapter.updateQtyWithReasonInvoice(res[i][1], res[i][3], res[i][0], res[i][2], PageName, retType);
                                }

                                RouteTableAdapter.UpdateOpnRetSequence();
                                approvalList.add(model);
                                if (String.valueOf(PageName).equals("GR")) {
                                    LoginSharedPref.setIsapprovedReturnGr("Y");
                                } else if (String.valueOf(PageName).equals("BR")) {
                                    LoginSharedPref.setIsapprovedReturnBr("Y");

                                }
                            }
                            progressBar.dismiss();
                            getItemdata();
                            btnProceed.setText(getString(R.string.proceed));
                            btnProceed.setVisibility(View.VISIBLE);

                        } else {

                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetReturnApprovalItemStatusPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                    getItemdata();


                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if(tag == GetReturnApprovalStatusTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetReturnApprovalStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }else if(tag == GetReturnApprovalItemStatusTag){
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetReturnApprovalItemStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("back")) {
                if (String.valueOf(PageName).equals("GR")) {
                    SalesTransactionHeaderTableAdapter.updateGoodReturnAmountNew(0.0);
                    SalesTransactionHeaderTableAdapter.updateGoodReturnVatAmountNew(0.0);
                } else {
                    SalesTransactionHeaderTableAdapter.updateBadReturnAmountNew(0.0);
                    SalesTransactionHeaderTableAdapter.updateBadReturnVatAmountNew(0.0);
                }
                if (String.valueOf(PageName).equals("GR")) {
                    LoginSharedPref.setIsapprovedReturnGr("N");
                } else if (String.valueOf(PageName).equals("BR")) {
                    LoginSharedPref.setIsapprovedReturnBr("N");

                }
                RouteTableAdapter.UpdateOpnRetSequence();
                SalesTransactionDetailTableAdapter.deletetrxndetailwithType(PageName);
                Intent intent = new Intent(ReturnApprovelActivity.this, NewSalesJobDynamicActivity.class);
                intent.putExtra("customer_id", cusId);
                intent.putExtra("transaction_id", transactionId);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("isPage", "salesNew");
                startActivity(intent);
                this.finish();

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void ApprovalData(int pos) {

//        itemList.get(pos).setCaseQty("0");
//        itemList.get(pos).setPieceQty("0");
//        itemList.get(pos).setCasePrice("0.0");
//        itemList.get(pos).setPiecePrice("0.0");
//        itemList.get(pos).setVatPercentage("0.0");
//        returnDetailAdapter.notifyDataSetChanged();
//        priceCalculation();
//        ReturnApprovalFragment batchDialogFragment = new ReturnApprovalFragment();
//        Bundle bundle = new Bundle();
//        bundle.putString("prdName", itemList.get(pos).getItemName());
//        bundle.putString("prdId", itemList.get(pos).getItemId());
//        bundle.putInt("pos", pos);
//        bundle.putString("ordHUom", itemList.get(pos).getH_uom_name());
//        bundle.putString("ordLUom", itemList.get(pos).getH_uom_name());
//        bundle.putString("ordHQty", itemList.get(pos).getCaseQty());
//        bundle.putString("ordLQty", itemList.get(pos).getPieceQty());
//        batchDialogFragment.setArguments(bundle);
//        batchDialogFragment.show(getSupportFragmentManager(), "batch");
    }

    @Override
    public void confirm(String hQty, String lQty, int pos,String reasonId) {
//        itemList.get(pos).setCaseQty(hQty);
//        itemList.get(pos).setPieceQty(lQty);
//        returnDetailAdapter.notifyDataSetChanged();
//
//        for (int i = 0; i < itemList.size(); i++) {
//            if ((Integer.parseInt(itemList.get(i).getCaseQty()) > 0) || (Integer.parseInt(itemList.get(i).getPieceQty()) > 0)) {
//                btnProceed.setText(getString(R.string.Proceed));
//                btnProceed.setVisibility(View.VISIBLE);
//                break;
//            } else {
//                btnProceed.setVisibility(View.GONE);
//
//            }
//        }

    }
    public Boolean isData() {
            for (int i = 0; i < itemList.size(); i++) {
                if (!(itemList.get(i).getCaseQty().equals("0")) || !(itemList.get(i).getPieceQty().equals("0"))) {
                    return true;
                }
            }
            return false;
    }

}