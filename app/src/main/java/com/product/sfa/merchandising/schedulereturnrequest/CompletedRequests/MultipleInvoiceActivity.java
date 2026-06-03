package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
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
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.Volley;
import com.product.sfa.R;
import com.product.sfa.creditNoteRequest.creditNoteRequestComplete.CreditNoteNewRequestDataModel;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.CreditNoteNewRequestImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestMultipleInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.PlanogramImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.TransactionIdDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.VolleyMultipartRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetMultipleInvoiceItemDetailKeys;
import static com.product.sfa.utils.volley.Constants.GetMultipleInvoiceItemDetailPHP;
import static com.product.sfa.utils.volley.Constants.GetMultipleInvoiceItemDetailTag;
import static com.product.sfa.utils.volley.Constants.InsMultipleInvReturnReqKeys;
import static com.product.sfa.utils.volley.Constants.InsMultipleInvReturnReqPHP;
import static com.product.sfa.utils.volley.Constants.InsMultipleInvReturnReqTag;
import static com.product.sfa.utils.volley.Constants.PostCreditNoteReqImagePHP;
import static com.product.sfa.utils.volley.Constants.PostPlanogramImagePHP;
import static com.product.sfa.utils.volley.Constants.uploadReturnPHP;

public class MultipleInvoiceActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,InvoiceListMulListener,RequestListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    View intentView;
    ProgressBar progressBar;
    TextView tvTitle,tvNoData,tvCs,tvCsNo,tvPc,tvPcNo,tvSoldValue,tvSoldCount,tvCreditNoteQty,tvCs1,tvpc1,tvItem;
    TextView tvinvoice,tvQty,tvAmount,tvItemView,tvSubTotal,tvVat,tvSubtotVal,tvVatVal,tvTotalAmount,tvSubTotalcoll;
    TextView tvInvoiceNo,tvItemName,tvTotalReturn;
    Button btAddItem,btProceed,btAddBatch;
    RelativeLayout rlBack,rlElgible,rlRtrn,rlAmt,rlRecyclerItem,rlConstTotal,rl_pcdetails;
    CardView cvSpinner1,cvSpinner2,cvSpinner3;
    ImageView ivMinusCs,ivPlusCs,ivMinusPc,ivPlusPc,ivArrow;
    EditText etPcNo,etCsNo;
    RecyclerView rvItem;
    LinearLayout llViewAllItem;
    String customer_id,transaction_id,fromPage,RetReqSeq;
    String huom,luom,hQty,lQty, phyHQty, phyLQty;
    String SelInvoiceId="0",SelInvoiceNo,ProductId="0",ProductCode,ProductName,ProductSpec,ReqID;
    BroadcastReceiver broadcast_reciever;
    Double subTotal = 0.00;
    Double totalAmount=0.00;
    String amount,type ;
    String Huom,HuomVal,Luom,LuomVal;
    Double vat=0.0;
    String flag="N";
    private Spinner spinnerRet;
    ArrayList<SpinnerDataModel> spinnerRetList;
    SpinnerAdapter SpinnerRetAdapter;
    private MultipleInvoiceAdapter multipleInvoiceAdapter;
    private ArrayList<ItemListDataModel> itemList = new ArrayList<>() ;
    private ArrayList<ItemListDataModel> itemList1 = new ArrayList<>() ;
    private ArrayList<ItemListDataModel> itemList2 = new ArrayList<>() ;
    private RequestQueue rQueue;
    Boolean alertFlag = false;
    Context context;
    String caseprice, pieceprice;
    String returnRequestBatchValue;
    private LogFile logFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            ReturnRequestMultipleInvoiceBatchTableAdapter.init(this);
            setContentView(R.layout.activity_multiple_invoice);
            getIntentValues();
            cast();
            listener();
            initItemRecyclerView();
            initValuesToViews();
            setSpinnerRet();

            RouteItemsTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            ReturnItemsTableAdapter.init(this);
            CreditNoteNewRequestImageTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    protected void onResume() {
        try {
            super.onResume();
            this.registerReceiver(broadcast_reciever, new IntentFilter("selectedInvoice"));
            this.registerReceiver(broadcast_reciever, new IntentFilter("SelectedItem"));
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
            progressBar = new ProgressBar(this);
            intentView = findViewById(R.id.abl_title);
            tvTitle = intentView.findViewById(R.id.tv_activity_title);
            rlBack = intentView.findViewById(R.id.rl_back);
            tvNoData = findViewById(R.id.tv_nodata_return_retuest);
            cvSpinner1 = findViewById(R.id.cv_spinner1);
            cvSpinner2 = findViewById(R.id.cv_spinner2);
            cvSpinner3 = findViewById(R.id.cv_spinner3);
            tvCs = findViewById(R.id.tv_cs1);
            tvCsNo = findViewById(R.id.cs_value);
            tvPc = findViewById(R.id.tv_pc1);
            tvPcNo = findViewById(R.id.tv_pc_value);
            tvSoldValue = findViewById(R.id.tv_sold_value);
            tvSoldCount = findViewById(R.id.tv_sold_count);
            tvCreditNoteQty = findViewById(R.id.tv_credit_note_qty);
            tvCreditNoteQty = findViewById(R.id.tv_credit_note_qty);
            tvCs1 = findViewById(R.id.tv_cs);
            tvpc1 = findViewById(R.id.tv_Pc);
            tvItem = findViewById(R.id.tv_item);
            tvinvoice = findViewById(R.id.tv_invoice);
            tvQty = findViewById(R.id.tv_qty);
            tvAmount = findViewById(R.id.tv_amount);
            tvTotalReturn = findViewById(R.id.tv_total_return);
            tvItemView = findViewById(R.id.tv_item_view);
            tvSubTotal = findViewById(R.id.tv_sub_total_return);
            tvVat = findViewById(R.id.tv_vat_return);
            tvSubtotVal = findViewById(R.id.tv_sub_total_val_return);
            tvVatVal = findViewById(R.id.tv_vat_val_return);
            tvTotalAmount = findViewById(R.id.tv_total_label_return);
            tvSubTotalcoll = findViewById(R.id.tv_total_val_return_detail);
            rlElgible = findViewById(R.id.rl_sold_details);
            rlRtrn = findViewById(R.id.rl_credit_note_qty);
            rlAmt = findViewById(R.id.rl_credit_note_value);

            btAddItem = findViewById(R.id.btn_add_item_return);
            btAddBatch = findViewById(R.id.btn_add_item_batch_return);
            btProceed = findViewById(R.id.btn_proceed_return);

            ivMinusCs = findViewById(R.id.iv_minus_cs);
            ivPlusCs = findViewById(R.id.iv_plus_cs);
            ivMinusPc = findViewById(R.id.iv_minus_pc);
            ivPlusPc = findViewById(R.id.iv_plus_pc);
            ivArrow = findViewById(R.id.iv_arrow);


            etPcNo = findViewById(R.id.et_pc_number);
            etCsNo = findViewById(R.id.et_cs_number);
            tvInvoiceNo = findViewById(R.id.sp_select_item_return);
            tvItemName = findViewById(R.id.tv_selected_item_name);
            spinnerRet = findViewById(R.id.sp_ret_type);
            spinnerRetList = new ArrayList<>();

            llViewAllItem = findViewById(R.id.li_expanded_return);
            new DismissKeyboard(this, findViewById(R.id.rl_parent));
            if (logFile == null)
                logFile = new LogFile(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void setSpinnerRet() {
        try {
            String[] sections = {getResources().getString(R.string.Select_Return_Type), getResources().getString(R.string.Good_Return), getResources().getString(R.string.Bad_Return)};
            String[] value = {getResources().getString(R.string.Select_Return_Type), getResources().getString(R.string.GR), getResources().getString(R.string.BR)};
            spinnerRetList.clear();
            ;
            for (int i = 0; i < 3; i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setName(sections[i]);
                model.setValue(value[i]);
                model.setId(String.valueOf(i));
                spinnerRetList.add(model);
            }
            SpinnerRetAdapter = new SpinnerAdapter(MultipleInvoiceActivity.this, spinnerRetList);
            spinnerRet.setAdapter(SpinnerRetAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void initItemRecyclerView() {
        rvItem=findViewById(R.id.rv_items_credit_note);
        setCustomerLayoutManager();
        multipleInvoiceAdapter = new MultipleInvoiceAdapter( this, itemList,customer_id);
        rvItem.setAdapter(multipleInvoiceAdapter);

    }

    private void setCustomerLayoutManager() {
        rvItem.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    @Override
    public void onBackPressed() {
        try {
            if (llViewAllItem.getVisibility() == View.VISIBLE) {
                //finish();
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
            } else {
                cvSpinner1.setVisibility(View.VISIBLE);
                cvSpinner2.setVisibility(View.VISIBLE);
                cvSpinner3.setVisibility(View.VISIBLE);
                rlRtrn.setVisibility(View.VISIBLE);
                rlAmt.setVisibility(View.VISIBLE);
                rlElgible.setVisibility(View.VISIBLE);
                llViewAllItem.setVisibility(View.VISIBLE);

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                if (llViewAllItem.getVisibility() == View.VISIBLE) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
                } else {
                    cvSpinner1.setVisibility(View.VISIBLE);
                    cvSpinner2.setVisibility(View.VISIBLE);
                    cvSpinner3.setVisibility(View.VISIBLE);
                    rlRtrn.setVisibility(View.VISIBLE);
                    rlAmt.setVisibility(View.VISIBLE);
                    rlElgible.setVisibility(View.VISIBLE);
                    llViewAllItem.setVisibility(View.VISIBLE);

                }
            });
            btProceed.setOnClickListener(view -> {
                if (itemList.size() > 0) {
                    showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");

                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_some_items), getResources().getString(R.string.ok), "", "alert");
                }
            });
            spinnerRet.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    type = spinnerRetList.get(spinnerRet.getSelectedItemPosition()).getValue();
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            cvSpinner1.setOnClickListener(view -> {
                if (!ProductId.equals("0")) {

                    InvoiceListMulFragment invoiceFragment = new InvoiceListMulFragment();
                    invoiceFragment.setCancelable(true);
                    Bundle bundle = new Bundle();
                    bundle.putString("customer_id", customer_id);
                    bundle.putString("product_id", ProductId);

                    invoiceFragment.setArguments(bundle);
                    invoiceFragment.show(getSupportFragmentManager(), "invoiceFragment");
                }


            });
            cvSpinner2.setOnClickListener(view -> {
                ItemListMulFragment itemFragment = new ItemListMulFragment();
                itemFragment.setCancelable(true);
                Bundle bundle = new Bundle();
                bundle.putString("customer_id", customer_id);
                bundle.putString("sel_inv_id", SelInvoiceId);
                itemFragment.setArguments(bundle);
                itemFragment.show(getSupportFragmentManager(), "itemFragment");
                etPcNo.clearFocus();
                etCsNo.clearFocus();
                spinnerRet.setEnabled(false);
                Toast.makeText(MultipleInvoiceActivity.this, getResources().getString(R.string.Once_item_selected_Cant_edit_return_type), Toast.LENGTH_SHORT).show();

            });
            broadcast_reciever = new BroadcastReceiver() {
                @Override
                public void onReceive(Context arg0, Intent intent) {
                    String action = intent.getAction();
                    if (action.equals("selectedInvoice")) {
                        SelInvoiceId = intent.getStringExtra("inv_id");
                        SelInvoiceNo = intent.getStringExtra("inv_no");
                        tvInvoiceNo.setText(SelInvoiceNo);
                        getInvoiceItemsData(SelInvoiceId, ProductId);
//                    caseprice = ReturnItemsTableAdapter.getHUomPrice(SelInvoiceNo, ProductId);
//                    pieceprice = ReturnItemsTableAdapter.getLUomPrice(SelInvoiceNo, ProductId);
                    }
                    if (action.equals("SelectedItem")) {

                        ProductId = intent.getStringExtra("prd_id");
                        ProductCode = intent.getStringExtra("prd_code");
                        ProductName = intent.getStringExtra("prd_name");
                        ProductSpec = intent.getStringExtra("spec");
                        if (ProductSpec.equals("Y") || ProductSpec.equals("S")) {
                            etCsNo.setInputType(InputType.TYPE_NULL);
                            etPcNo.setInputType(InputType.TYPE_NULL);

                        }
                        tvItemName.setText(ProductCode + " - " + ProductName);
                        resetValues();
                    }
                }
            };

            ivPlusCs.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (!ProductId.equals("0") && !SelInvoiceId.equals("0")) {

                            if (ProductSpec.equals("Y") && returnRequestBatchValue.equals("Y")) {
                                Intent intent;
                                intent = new Intent(MultipleInvoiceActivity.this, MultipleInvoiceBatchActivity.class);
                                intent.putExtra("ItemId", ProductId);
                                intent.putExtra("ItemCode", ProductCode);
                                intent.putExtra("ItemName", ProductName);
                                intent.putExtra("Hqty", etCsNo.getText().toString());
                                intent.putExtra("Lqty", etPcNo.getText().toString());
                                intent.putExtra("sysHQty", hQty);
                                intent.putExtra("sysLQty", lQty);
                                intent.putExtra("Huom", huom);
                                intent.putExtra("Luom", luom);
                                intent.putExtra("hprice", caseprice);
                                intent.putExtra("lprice", pieceprice);
                                intent.putExtra("SelInvoiceId", SelInvoiceId);
//                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                                startActivityForResult(intent, 4);
                            } else if (ProductSpec.equals("S") && returnRequestBatchValue.equals("Y")) {
                                Intent intent;
                                intent = new Intent(MultipleInvoiceActivity.this, MultipleInvoiceSerialActivity.class);
                                intent.putExtra("ItemId", ProductId);
                                intent.putExtra("ItemCode", ProductCode);
                                intent.putExtra("ItemName", ProductName);
                                intent.putExtra("Hqty", etCsNo.getText().toString());
                                intent.putExtra("Lqty", etPcNo.getText().toString());
                                intent.putExtra("sysHQty", hQty);
                                intent.putExtra("sysLQty", lQty);
                                intent.putExtra("Huom", huom);
                                intent.putExtra("Luom", luom);
                                intent.putExtra("hprice", caseprice);
                                intent.putExtra("lprice", pieceprice);
                                intent.putExtra("SelInvoiceId", SelInvoiceId);
//                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                                startActivityForResult(intent, 4);
                            } else {
                                if (etCsNo.getText().length() > 0) {
                                    int val = Integer.parseInt(etCsNo.getText().toString());

                                    if (val + 1 <= Integer.parseInt(tvCsNo.getText().toString())) {
                                        val = val + 1;
                                        etCsNo.setText(String.valueOf(val));
                                        etCsNo.setSelection(etCsNo.getText().length());
                                    }

                                } else {
                                    etCsNo.setText("0");
                                }
                            }
                        }


                    }
                }
            });
            ivMinusCs.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (!ProductId.equals("0") && !SelInvoiceId.equals("0")) {

                            if (ProductSpec.equals("Y") && returnRequestBatchValue.equals("Y")) {
                                Intent intent;
                                intent = new Intent(MultipleInvoiceActivity.this, MultipleInvoiceBatchActivity.class);
                                intent.putExtra("ItemId", ProductId);
                                intent.putExtra("ItemCode", ProductCode);
                                intent.putExtra("ItemName", ProductName);
                                intent.putExtra("Hqty", etCsNo.getText().toString());
                                intent.putExtra("Lqty", etPcNo.getText().toString());
                                intent.putExtra("sysHQty", hQty);
                                intent.putExtra("sysLQty", lQty);
                                intent.putExtra("Huom", huom);
                                intent.putExtra("Luom", luom);
                                intent.putExtra("hprice", caseprice);
                                intent.putExtra("lprice", pieceprice);
                                intent.putExtra("SelInvoiceId", SelInvoiceId);
//                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                                startActivityForResult(intent, 4);
                            } else if (ProductSpec.equals("S") && returnRequestBatchValue.equals("Y")) {
                                Intent intent;
                                intent = new Intent(MultipleInvoiceActivity.this, MultipleInvoiceSerialActivity.class);
                                intent.putExtra("ItemId", ProductId);
                                intent.putExtra("ItemCode", ProductCode);
                                intent.putExtra("ItemName", ProductName);
                                intent.putExtra("Hqty", etCsNo.getText().toString());
                                intent.putExtra("Lqty", etPcNo.getText().toString());
                                intent.putExtra("sysHQty", hQty);
                                intent.putExtra("sysLQty", lQty);
                                intent.putExtra("Huom", huom);
                                intent.putExtra("Luom", luom);
                                intent.putExtra("hprice", caseprice);
                                intent.putExtra("lprice", pieceprice);
                                intent.putExtra("SelInvoiceId", SelInvoiceId);
//                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                                startActivityForResult(intent, 4);
                            } else {
                                if (etCsNo.getText().length() > 0) {
                                    if (Integer.parseInt(etCsNo.getText().toString().trim()) != 0) {
                                        int val = Integer.parseInt(etCsNo.getText().toString());
                                        val = val - 1;
                                        etCsNo.setText(String.valueOf(val));
                                        etCsNo.setSelection(etCsNo.getText().length());

                                    }
                                } else {
                                    etCsNo.setText("");
                                }
                            }
                        }
                    }
                }
            });
            ivPlusPc.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (!ProductId.equals("0") && !SelInvoiceId.equals("0")) {

                            if (ProductSpec.equals("Y") && returnRequestBatchValue.equals("Y")) {
                                Intent intent;
                                intent = new Intent(MultipleInvoiceActivity.this, MultipleInvoiceBatchActivity.class);
                                intent.putExtra("ItemId", ProductId);
                                intent.putExtra("ItemCode", ProductCode);
                                intent.putExtra("ItemName", ProductName);
                                intent.putExtra("Hqty", etCsNo.getText().toString());
                                intent.putExtra("Lqty", etPcNo.getText().toString());
                                intent.putExtra("sysHQty", hQty);
                                intent.putExtra("sysLQty", lQty);
                                intent.putExtra("Huom", huom);
                                intent.putExtra("Luom", luom);
                                intent.putExtra("hprice", caseprice);
                                intent.putExtra("lprice", pieceprice);
                                intent.putExtra("SelInvoiceId", SelInvoiceId);
//                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                                startActivityForResult(intent, 4);
                            } else if (ProductSpec.equals("S") && returnRequestBatchValue.equals("Y")) {
                                Intent intent;
                                intent = new Intent(MultipleInvoiceActivity.this, MultipleInvoiceSerialActivity.class);
                                intent.putExtra("ItemId", ProductId);
                                intent.putExtra("ItemCode", ProductCode);
                                intent.putExtra("ItemName", ProductName);
                                intent.putExtra("Hqty", etCsNo.getText().toString());
                                intent.putExtra("Lqty", etPcNo.getText().toString());
                                intent.putExtra("sysHQty", hQty);
                                intent.putExtra("sysLQty", lQty);
                                intent.putExtra("Huom", huom);
                                intent.putExtra("Luom", luom);
                                intent.putExtra("hprice", caseprice);
                                intent.putExtra("lprice", pieceprice);
                                intent.putExtra("SelInvoiceId", SelInvoiceId);
//                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                                startActivityForResult(intent, 4);
                            } else {
                                if (etPcNo.getText().length() > 0) {
                                    int val = Integer.parseInt(etPcNo.getText().toString());

                                    if (val + 1 <= Integer.parseInt(tvPcNo.getText().toString())) {
                                        val = val + 1;
                                        etPcNo.setText(String.valueOf(val));
                                        etPcNo.setSelection(etPcNo.getText().length());
                                    }

                                } else {
                                    etPcNo.setText("0");

                                }
                            }
                        }
                    }
                }
            });
            ivMinusPc.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (!ProductId.equals("0") && !SelInvoiceId.equals("0")) {

                            if (ProductSpec.equals("Y") && returnRequestBatchValue.equals("Y")) {
                                Intent intent;
                                intent = new Intent(MultipleInvoiceActivity.this, MultipleInvoiceBatchActivity.class);
                                intent.putExtra("ItemId", ProductId);
                                intent.putExtra("ItemCode", ProductCode);
                                intent.putExtra("ItemName", ProductName);
                                intent.putExtra("Hqty", etCsNo.getText().toString());
                                intent.putExtra("Lqty", etPcNo.getText().toString());
                                intent.putExtra("sysHQty", hQty);
                                intent.putExtra("sysLQty", lQty);
                                intent.putExtra("Huom", huom);
                                intent.putExtra("Luom", luom);
                                intent.putExtra("hprice", caseprice);
                                intent.putExtra("lprice", pieceprice);
                                intent.putExtra("SelInvoiceId", SelInvoiceId);
//                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                                startActivityForResult(intent, 4);
                            } else if (ProductSpec.equals("S") && returnRequestBatchValue.equals("Y")) {
                                Intent intent;
                                intent = new Intent(MultipleInvoiceActivity.this, MultipleInvoiceSerialActivity.class);
                                intent.putExtra("ItemId", ProductId);
                                intent.putExtra("ItemCode", ProductCode);
                                intent.putExtra("ItemName", ProductName);
                                intent.putExtra("Hqty", etCsNo.getText().toString());
                                intent.putExtra("Lqty", etPcNo.getText().toString());
                                intent.putExtra("sysHQty", hQty);
                                intent.putExtra("sysLQty", lQty);
                                intent.putExtra("Huom", huom);
                                intent.putExtra("Luom", luom);
                                intent.putExtra("hprice", caseprice);
                                intent.putExtra("lprice", pieceprice);
                                intent.putExtra("SelInvoiceId", SelInvoiceId);
//                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                                startActivityForResult(intent, 4);
                            } else {
                                if (etPcNo.getText().length() > 0) {
                                    if (Integer.parseInt(etPcNo.getText().toString().trim()) != 0) {
                                        int val = Integer.parseInt(etPcNo.getText().toString());
                                        val = val - 1;
                                        etPcNo.setText(String.valueOf(val));
                                        etPcNo.setSelection(etPcNo.getText().length());

                                    }
                                } else {
                                    etPcNo.setText("");
                                }
                            }
                        }
                    }
                }
            });
            llViewAllItem.setOnClickListener(v -> {
                cvSpinner1.setVisibility(View.GONE);
                cvSpinner2.setVisibility(View.GONE);
                cvSpinner3.setVisibility(View.GONE);
                rlRtrn.setVisibility(View.GONE);
                rlAmt.setVisibility(View.GONE);
                rlElgible.setVisibility(View.GONE);
                llViewAllItem.setVisibility(View.GONE);
            });
            btAddItem.setOnClickListener(v -> {
                if (!ProductId.equals("0") && !SelInvoiceId.equals("0")) {

//                if (ProductSpec.equals("Y")) {
//                    if ((etCsNo.equals("0") && etPcNo.equals("0"))) {
//                        showAlertDialog(getResources().getString(R.string.alert), "Please add quantity", getResources().getString(R.string.ok), "", "");
//                    }

//                }
                    if (etCsNo.getText().toString().trim().equals("")) {
                        etCsNo.setText("0");
                    }
                    if (etPcNo.getText().toString().trim().equals("")) {
                        etPcNo.setText("0");
                    }

                    if (validating()) {

                        AddImageFragment imageFragment = new AddImageFragment();
                        imageFragment.setCancelable(true);
                        Bundle bundle = new Bundle();
                        bundle.putString("inv_id", SelInvoiceId);
                        bundle.putString("inv_number", SelInvoiceNo);
                        bundle.putString("product_id", ProductId);
                        bundle.putString("product_code", ProductCode);
                        bundle.putString("product_name", ProductName);
                        bundle.putString("product_spec", ProductSpec);
                        bundle.putString("r_type", type);
                        bundle.putString("h_uom", huom);
//                    bundle.putString("h_uom", HuomVal);
                        bundle.putString("h_qty", etCsNo.getText().toString().trim());
                        bundle.putString("l_uom", luom);
//                    bundle.putString("l_uom", LuomVal);
                        bundle.putString("l_qty", etPcNo.getText().toString().trim());
                        bundle.putString("caseprice", caseprice);
                        bundle.putString("pieceprice", pieceprice);
                        Double subTotal = 0.0;
                        try {


                            subTotal = Double.parseDouble(etCsNo.getText().toString()) * Double.parseDouble(caseprice) +
                                    Double.parseDouble(etPcNo.getText().toString()) * Double.parseDouble(pieceprice);
                        } catch (Exception ex) {
                            subTotal = 0.0;
                        }
                        bundle.putString("Amount", String.valueOf(subTotal));
                        bundle.putString("flag", "addNew");
                        imageFragment.setArguments(bundle);
                        imageFragment.show(getSupportFragmentManager(), "imageFragment");
                        etPcNo.clearFocus();
                        etCsNo.clearFocus();
                    }
                }
            });
            etCsNo.setOnClickListener(v -> {
                if (!ProductId.equals("0") && !SelInvoiceId.equals("0")) {
                    if (ProductSpec.equals("Y") && returnRequestBatchValue.equals("Y")) {
                        Intent intent;
                        intent = new Intent(MultipleInvoiceActivity.this, MultipleInvoiceBatchActivity.class);
                        intent.putExtra("ItemId", ProductId);
                        intent.putExtra("ItemCode", ProductCode);
                        intent.putExtra("ItemName", ProductName);
                        intent.putExtra("Hqty", etCsNo.getText().toString());
                        intent.putExtra("Lqty", etPcNo.getText().toString());
                        intent.putExtra("sysHQty", hQty);
                        intent.putExtra("sysLQty", lQty);
                        intent.putExtra("Huom", huom);
                        intent.putExtra("Luom", luom);
                        intent.putExtra("hprice", caseprice);
                        intent.putExtra("lprice", pieceprice);
                        intent.putExtra("SelInvoiceId", SelInvoiceId);
//                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        startActivityForResult(intent, 4);
                    } else if (ProductSpec.equals("S") && returnRequestBatchValue.equals("Y")) {
                        Intent intent;
                        intent = new Intent(MultipleInvoiceActivity.this, MultipleInvoiceSerialActivity.class);
                        intent.putExtra("ItemId", ProductId);
                        intent.putExtra("ItemCode", ProductCode);
                        intent.putExtra("ItemName", ProductName);
                        intent.putExtra("Hqty", etCsNo.getText().toString());
                        intent.putExtra("Lqty", etPcNo.getText().toString());
                        intent.putExtra("sysHQty", hQty);
                        intent.putExtra("sysLQty", lQty);
                        intent.putExtra("Huom", huom);
                        intent.putExtra("Luom", luom);
                        intent.putExtra("hprice", caseprice);
                        intent.putExtra("lprice", pieceprice);
                        intent.putExtra("SelInvoiceId", SelInvoiceId);
//                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        startActivityForResult(intent, 4);
                    }
                }
            });
            etPcNo.setOnClickListener(v -> {
                if (!ProductId.equals("0") && !SelInvoiceId.equals("0")) {
                    if (ProductSpec.equals("Y") && returnRequestBatchValue.equals("Y")) {
                        Intent intent;
                        intent = new Intent(MultipleInvoiceActivity.this, MultipleInvoiceBatchActivity.class);
                        intent.putExtra("ItemId", ProductId);
                        intent.putExtra("ItemCode", ProductCode);
                        intent.putExtra("ItemName", ProductName);
                        intent.putExtra("Hqty", etCsNo.getText().toString());
                        intent.putExtra("Lqty", etPcNo.getText().toString());
                        intent.putExtra("sysHQty", hQty);
                        intent.putExtra("sysLQty", lQty);
                        intent.putExtra("Huom", huom);
                        intent.putExtra("Luom", luom);
                        intent.putExtra("hprice", caseprice);
                        intent.putExtra("lprice", pieceprice);
                        intent.putExtra("SelInvoiceId", SelInvoiceId);
//                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        startActivityForResult(intent, 4);
                    } else if (ProductSpec.equals("S") && returnRequestBatchValue.equals("Y")) {
                        Intent intent;
                        intent = new Intent(MultipleInvoiceActivity.this, MultipleInvoiceSerialActivity.class);
                        intent.putExtra("ItemId", ProductId);
                        intent.putExtra("ItemCode", ProductCode);
                        intent.putExtra("ItemName", ProductName);
                        intent.putExtra("Hqty", etCsNo.getText().toString());
                        intent.putExtra("Lqty", etPcNo.getText().toString());
                        intent.putExtra("sysHQty", hQty);
                        intent.putExtra("sysLQty", lQty);
                        intent.putExtra("Huom", huom);
                        intent.putExtra("Luom", luom);
                        intent.putExtra("hprice", caseprice);
                        intent.putExtra("lprice", pieceprice);
                        intent.putExtra("SelInvoiceId", SelInvoiceId);
//                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        startActivityForResult(intent, 4);
                    }
                } else {

                }
            });

            etCsNo.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    if (!(etCsNo.getText().toString().equals(""))) {
                        if (!(Integer.parseInt(etCsNo.getText().toString()) <= Integer.parseInt(tvCsNo.getText().toString()))) {
                            etCsNo.setText(tvCsNo.getText().toString());
                            etCsNo.setSelection(etCsNo.getText().length());
                        }

                    }
                    if (!(etCsNo.getText().toString().equals(""))) {
                        String caseprice1, pieceprice1;

                        caseprice1 = caseprice;
                        pieceprice1 = pieceprice;

                        Double subTotal = 0.0;
                        try {


                            subTotal = Double.parseDouble(etCsNo.getText().toString()) * Double.parseDouble(caseprice1) +
                                    Double.parseDouble(etPcNo.getText().toString()) * Double.parseDouble(pieceprice1);
                        } catch (Exception ex) {
                            subTotal = 0.0;
                        }
                        String SubTot = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                        tvTotalReturn.setText(" " + SubTot);
                        amount = SubTot;

                    }
                }
            });

            etPcNo.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    if (!(etPcNo.getText().toString().equals(""))) {
                        if (!(Integer.parseInt(etPcNo.getText().toString()) <= Integer.parseInt(tvPcNo.getText().toString()))) {
                            etPcNo.setText(tvPcNo.getText().toString());
                            etPcNo.setSelection(etPcNo.getText().length());
                        }

                    }

                    if (!(etPcNo.getText().toString().equals("")) && !(etPcNo.getText().toString().equals(""))) {

                        String caseprice2, pieceprice2;

                        caseprice2 = caseprice;
                        pieceprice2 = pieceprice;

                        Double subTotal = 0.0;
                        try {


                            subTotal = Double.parseDouble(etCsNo.getText().toString()) * Double.parseDouble(caseprice2) +
                                    Double.parseDouble(etPcNo.getText().toString()) * Double.parseDouble(pieceprice2);
                        } catch (Exception ex) {
                            subTotal = 0.0;
                        }
                        String SubTot = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                        tvTotalReturn.setText(" " + SubTot);

                    }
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
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
            RetReqSeq = getIntent().getStringExtra("RetReqSeq");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.multiple_invoice));
        returnRequestBatchValue= CustomerTableAdapter.getReturnRequestBatch(customer_id);
    }
    private void getInvoiceItemsData(String invID,String itemID) {
        Log.d("item",itemID);
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetMultipleInvoiceItemDetailPHP)
                    .setTag(GetMultipleInvoiceItemDetailTag)
                    .setListener((CustomVolleyRequest.OnCustomVolleyRequestCallBack) this)
                    .setKeys(GetMultipleInvoiceItemDetailKeys)
                    .setValues(new String[]{invID,itemID})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
    private void resetValues() {
        try {
            tvInvoiceNo.setText(getResources().getString(R.string.select_invoice));
            etPcNo.setText("0");
            tvPcNo.setText("0");
            etCsNo.setText("0");
            tvCsNo.setText("0");
//        tvSoldCount.setText("0.00");
            tvCs.setText("Cs");
            tvPc.setText("Pc");
            tvCs1.setText("Cs");
            tvpc1.setText("Pc");
//        amount.setText("0.00");
            tvPc.setVisibility(View.VISIBLE);
            tvpc1.setVisibility(View.VISIBLE);
            etPcNo.setVisibility(View.VISIBLE);
            ivMinusPc.setVisibility(View.VISIBLE);
            ivPlusPc.setVisibility(View.VISIBLE);
            tvPcNo.setVisibility(View.VISIBLE);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void InvoiceSelected(int pos, String invId) {
        SelInvoiceId=invId;

    }
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            if (requestCode == 4) {
                if (resultCode == RESULT_OK) {
                    Huom = data.getStringExtra("Huom");
                    HuomVal = data.getStringExtra("HuomVal");
                    Luom = data.getStringExtra("Luom");
                    LuomVal = data.getStringExtra("LuomVal");
                    etCsNo.setText(HuomVal);
                    etPcNo.setText(LuomVal);
//                PrdId = data.getStringExtra("PrdId");
//                HUomName = data.getStringExtra("HUomName");
//                LUomName = data.getStringExtra("LUomName");
//                Index = data.getStringExtra("Index");
//                retRqList.get(Integer.parseInt(Index)).setCaseQty(HuomVal);
//                retRqList.get(Integer.parseInt(Index)).setPieceQty(LuomVal);
//                returnRequestDetailAdapter.notifyDataSetChanged();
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
    public Boolean validating() {


        if (etCsNo.getText().toString().equals("") && etPcNo.getText().toString().equals("")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Enter_return_case_piece_quantity), getResources().getString(R.string.ok), "", "alert");
            return false;
        } else if (etCsNo.getText().toString().equals("0") && etPcNo.getText().toString().equals("0")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Return_case_piece_quantity_should_be_greater_than_zero), getResources().getString(R.string.ok), "", "alert");
            return false;
        }  else if (Integer.parseInt(etCsNo.getText().toString()) > Integer.parseInt(tvCsNo.getText().toString())) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_Hihgher_Uom_qty_is_greater_than_Eligibile_Hihgher_Uom_qty), getResources().getString(R.string.ok), "", "alert");
            return false;
        }
        else if (Integer.parseInt(etPcNo.getText().toString()) > Integer.parseInt(tvPcNo.getText().toString())) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_Lower_Uom_qty_is_greater_than_Eligibile_Lower_Uom_qty), getResources().getString(R.string.ok), "", "alert");
            return false;
        }
        else {
            return true;
        }


    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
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
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case GetMultipleInvoiceItemDetailTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }

                    } else {
                        //tvNodata.setVisibility(View.GONE);
                        try {
                            itemList1.clear();
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetMultipleInvoiceItemDetailJson,
                                    Constants.JSON_ARRAY_RESULT);
                            for (int i = 0; i < res.length; i++) {
                                ItemListDataModel model = new ItemListDataModel();
                                model.setRrd_HUOM(res[i][3]);
                                model.setRrd_HQty(res[i][4]);
                                model.setRrd_LUOM(res[i][5]);
                                model.setRrd_LQty(res[i][6]);
                                model.setRrd_HigherPrice(res[i][7]);
                                model.setRrd_LowerPrice(res[i][8]);
                                model.setSpec(res[i][12]);
                                itemList1.add(model);
                                tvCs.setText(ItemsUOMTableAdapter.getSingleUomName(res[i][3]));
                                tvCs1.setText(ItemsUOMTableAdapter.getSingleUomName(res[i][3]));
                                huom = res[i][3];
                                hQty = res[i][4];
                                caseprice = res[i][7];
                                pieceprice = res[i][8];
                                tvCsNo.setText(res[i][4]);
//                        if (res[i][4].equals("")||res[i][4].equals("0")) {
//                            tvPc.setVisibility(View.GONE);
//                            tvpc1.setVisibility(View.GONE);
//                            etPcNo.setVisibility(View.GONE);
//                            ivMinusPc.setVisibility(View.GONE);
//                            ivPlusPc.setVisibility(View.GONE);
//                            tvPcNo.setVisibility(View.GONE);
//                        }

                                tvPc.setText(ItemsUOMTableAdapter.getSingleUomName(res[i][5]));
                                tvpc1.setText(ItemsUOMTableAdapter.getSingleUomName(res[i][5]));
                                luom = res[i][5];
                                lQty = res[i][6];
                                tvPcNo.setText(res[i][6]);
                            }
                            for (String[] re : res) {
                                String batchJson = "{\"BatchSerial\":" + re[13] + "}";
                                if (re[12].equals("Y") || re[12].equals("S")) {
                                    ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                                    String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.GetMultipleInvoiceItemDetaileBatchJson,
                                            Constants.JSON_PRD_SCHEDULE_RTN_DETAIL);
                                    for (int j = 0; j < resNew.length; j++) {
                                        BatchArrayList model1 = new BatchArrayList();
                                        model1.setBatch_Code(resNew[j][0]);
                                        model1.setBatch_Date(resNew[j][1]);
                                        model1.setBatch_Uom(resNew[j][2]);
                                        model1.setSysQty(resNew[j][3]);
                                        model1.setItemId(resNew[j][6]);
                                        model1.setSalId(resNew[j][7]);
                                        batchArray.add(model1);
                                    }
                                    ReturnRequestMultipleInvoiceBatchTableAdapter.insertReturnAllBatchDatas(batchArray);

                                }
                            }
//                    returnRequestDetailAdapter.notifyDataSetChanged();

                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetMultipleInvoiceItemDetailPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                }
                break;
                case Constants.InsMultipleInvReturnReqTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                                getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.PostScheduledReturnRequestTag, null);
                    } else {
//                    try {
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsMultipleInvReturnReqJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
//                                Toast.makeText(this, getResources().getString(R.string.return_request_added), Toast.LENGTH_SHORT).show();
                                ReqID = res[0][2];
                                if (flag.equals("Y"))
                                    creditReqImageUpload(ReqID);

//                                TransactionIdDataModel model = new TransactionIdDataModel();
//                                model.setTransactionId(transaction_id);
//                                model.setType("SHWI");
//                                TransactionIDTableAdapter.insertTransaction(model);

                                finish();
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Invoice) + " " + res[0][1], getResources().getString(R.string.ok), "", "", null);
                            }
                        }
//                    }catch (Exception e) {
//                        e.printStackTrace();
//                        if (logFile != null) {
//                            logFile.generateHeadLineLog(Constants.PostScheduledReturnRequestPHP);
//                            logFile.generateKeyValueLog("response", response);
//                            logFile.generateKeyValueLog("exception", e.toString());
//                        }

//                    }
                    }
                    break;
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

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag ==GetMultipleInvoiceItemDetailTag ) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }

            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetMultipleInvoiceItemDetailPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMultipleInvoiceItemDetailTag);
        }
        if (tag ==InsMultipleInvReturnReqTag ) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }

            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsMultipleInvReturnReqPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), InsMultipleInvReturnReqTag);
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("proceed")) {

                save();
            }
            if (String.valueOf(tag).equals("back")) {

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
    private void save() {
        try {
            for (int i = 0; i < itemList.size(); i++) {
                byte[] Array = (itemList.get(i).getItem_img());
                if (Array != null && Array.length > 0) {
                    flag = "Y";
                    break;
                }

            }
            itemList2.clear();
            itemList2.addAll(itemList);
            getInsMultiInvoice();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void getInsMultiInvoice() {

        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
        String value =CustomerTableAdapter.getReturnRequestBatch(customer_id);

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + InsMultipleInvReturnReqPHP)
                    .setTag(InsMultipleInvReturnReqTag)
                    .setListener(this)
                    .setKeys(InsMultipleInvReturnReqKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id,Double.toString(subTotal),Double.toString(totalAmount),LoginSharedPref.getUsrId(),Detaildata(),cseID,StartEndDayProcessSharedPref.getUdpId(),type,SelInvoiceId,getBatchJson(),LoginSharedPref.getRotCompanyCode(),value})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
        finish();
    }
    private String Detaildata() {


        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < itemList.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("itmid", itemList.get(i).getPrdId());
                obj.put("huom", itemList.get(i).getRrd_HUOM());

                obj.put("hqty", itemList.get(i).getRrd_HQty());
                obj.put("luom", itemList.get(i).getRrd_LUOM());

                obj.put("lqty", itemList.get(i).getRrd_LQty());
                obj.put("amount", itemList.get(i).getAmount());
                obj.put("rsnid", itemList.get(i).getReasonCode());
                obj.put("InvId", itemList.get(i).getInvID());

            } catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
            }
            jsonArray.put(obj);
        }
        Loggable.d("json: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }
    private String getBatchJson() {
        JSONArray jsonArray = new JSONArray();//null;
//        try {
        ArrayList<BatchArrayList> data = ReturnRequestMultipleInvoiceBatchTableAdapter.getAllBatchDataForUpload();
        JSONObject obj;
        jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("BatchNumber", data.get(i).getBatchNumber());
                obj.put("ExpiryDate", data.get(i).getBatch_Date());
                obj.put("BaseUOM", data.get(i).getBatch_Uom());
                obj.put("OrderedQty", "");
                obj.put("AdjustedQty", "");
                obj.put("LoadInQty", data.get(i).getBatchQty());
                obj.put("itm_ID", data.get(i).getItemId());
                obj.put("inv_ID", data.get(i).getSalId());
            } catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
            }
            jsonArray.put(obj);
        }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }
        return String.valueOf(jsonArray);
    }

    public void creditReqImageUpload(String ReqID) {
        ArrayList<CreditNoteNewRequestDataModel> imageData = CreditNoteNewRequestImageTableAdapter.getAllListByImageNotUploaded();
        if (imageData.size() != 0) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
            Calendar toCalendar = Calendar.getInstance();
            String date = dateFormat.format(toCalendar.getTime());

            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + uploadReturnPHP,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            String resultResponse = new String(response.data);

                            if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(resultResponse);
                                Loggable.d("resultResponse", resultResponse);


                            } else {
                                CreditNoteNewRequestImageTableAdapter.updateUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                creditReqImageUpload(ReqID);
                            }

                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            Alert(error.getLocalizedMessage());
                            Loggable.d("onErrorResponse", error.getLocalizedMessage());

                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("prdID",imageData.get(0).getItemId());
                    params.put("TransID",ReqID);

                    Loggable.d("prdID", imageData.get(0).getItemId());
                    Loggable.d("TransID",ReqID);

                    return params;
                }

                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();
                    byte[] byteArray = imageData.get(0).getItem_img();

                    if (byteArray == null) {
                        Log.e("Error", "Image byte array is null.");
                        return params; // Return an empty map if the byte array is null
                    }

                    String imgBase64 = Base64.encodeToString(byteArray, Base64.DEFAULT);
                    params.put("img", new DataPart("imgCapture" + date + ".jpg", base64ToByteArray(imgBase64)));
                    Loggable.d("img", String.valueOf(base64ToByteArray(imgBase64)));

                    return params;

                }
            };

            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                    0,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            rQueue = Volley.newRequestQueue(this);
            rQueue.add(volleyMultipartRequest);

        }
        else{
            Toast.makeText(this, getResources().getString(R.string.return_request_added), Toast.LENGTH_SHORT).show();
            finish();
        }

    }
    public byte[] base64ToByteArray(String base64Data) {
        return Base64.decode(base64Data, Base64.DEFAULT);
    }

    private void Alert(String response) {
        if (alertFlag) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(context.getResources().getString(R.string.alert));
            builder.setMessage(response);
            builder.setCancelable(true);
            builder.setNegativeButton(context.getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    dialog.cancel();
                }
            });
            builder.setPositiveButton(context.getResources().getString(R.string.Retry), new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    // callAllOfflineData();
                }
            });
            AlertDialog alert = builder.create();
            alert.show();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void PopUp(int pos) {
        try {
            FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
            Fragment prev = getSupportFragmentManager().findFragmentByTag("loadIn");
            if (prev != null) {
                ft.remove(prev);
            }
            ft.addToBackStack(null);
            AddImageFragment dialogFragment = new AddImageFragment();
            Bundle bundle = new Bundle();
            bundle.putString("product_code", RouteItemsTableAdapter.getSingleItemCode(itemList.get(pos).getPrdId()));
            bundle.putString("product_name", RouteItemsTableAdapter.getSingleItemName(itemList.get(pos).getPrdId()));
            bundle.putString("h_uom", itemList.get(pos).getRrd_HUOM());
            bundle.putString("h_qty", itemList.get(pos).getRrd_HQty());
            bundle.putString("l_uom", itemList.get(pos).getRrd_LUOM());
            bundle.putString("l_qty", itemList.get(pos).getRrd_LQty());
            bundle.putString("amount", itemList.get(pos).getAmount());
            bundle.putString("r_type", itemList.get(pos).getReturn_Type());
            bundle.putByteArray("itemImg", itemList.get(pos).getItem_img());
            bundle.putString("invoiceId", itemList.get(pos).getInvNumber());
            bundle.putString("reasonCode", itemList.get(pos).getReasonCode());
            bundle.putString("itemId", itemList.get(pos).getPrdId());
            bundle.putString("invoiceNo", itemList.get(pos).getInvNumber());
            bundle.putString("pos", String.valueOf(pos));
            bundle.putString("flag", "showConfirm");
            dialogFragment.setArguments(bundle);
            dialogFragment.show(getSupportFragmentManager(), "serialDispatch");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void cancel(int position) {
        try {
            ReturnRequestMultipleInvoiceBatchTableAdapter.deleteBatchData(itemList.get(position).getPrdId(), itemList.get(position).getInvID());
            itemList.remove(position);
            multipleInvoiceAdapter.notifyItemRemoved(position);
            multipleInvoiceAdapter.notifyItemRangeChanged(position, itemList.size());
            subTotal = 0.00;
            if (itemList.size() == 0) {
                tvSubtotVal.setText("0.00");
                tvSubTotalcoll.setText("0.00");
            } else {
                for (int i = 0; i < itemList.size(); i++) {
                    subTotal = subTotal + Double.parseDouble(itemList.get(i).getAmount().toString());
                    tvSubtotVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal));
                    totalAmount = subTotal + vat;
                    tvSubTotalcoll.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalAmount));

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




    public void confirm1(byte[] byteArray, String reasonId, String itemId, String invoice_Id, String invNo, String prd_Code, String Prd_Name,String Prd_Spec, String type, String Huom, String Luom, String HQty, String LQty, String casePrice, String piecePrice,String Amount) {
        try {

            String exists = "N";
            for (int i = 0; i < itemList.size(); i++) {
                if (itemList.get(i).getInvID().equals(invoice_Id) && itemList.get(i).getPrdId().equals(itemId)) {
                    exists = "Y";
                }
            }
            if (exists.equals("Y")) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.item_already_added), getResources().getString(R.string.ok), "", "alert");

            } else {
                ItemListDataModel model = new ItemListDataModel();

                model.setItem_img(byteArray);
                model.setReasonCode(reasonId);
                model.setPrdId(itemId);
                model.setInvID(invoice_Id);
                model.setInvNumber(invNo);
                model.setPrdCode(prd_Code);
                model.setPrdName(Prd_Name);
                model.setSpec(Prd_Spec);
                model.setReturn_Type(type);
                model.setRrd_HUOM(Huom);
                model.setRrd_LUOM(Luom);
                model.setRrd_HQty(HQty);
                model.setRrd_LQty(LQty);
                model.setRrd_HigherPrice(casePrice);
                model.setRrd_LowerPrice(piecePrice);
                model.setAmount(Amount);
                itemList.add(model);

                multipleInvoiceAdapter.notifyDataSetChanged();

                CreditNoteNewRequestImageTableAdapter.insertAllCaptureImages(model);
                subTotal = 0.00;
                for (int i = 0; i < itemList.size(); i++) {

                    subTotal = subTotal + Double.parseDouble(itemList.get(i).getAmount().toString());
                    tvSubtotVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal));
                    totalAmount = subTotal + vat;
                    tvSubTotalcoll.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalAmount));
                }
            }
            resetValues();
            tvInvoiceNo.setText(getResources().getString(R.string.select_invoice));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
}