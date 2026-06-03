package com.product.sfa.creditNoteRequest.creditNoteRequestComplete;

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
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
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
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;

import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import com.product.sfa.utils.sqlite.adapter.CreditNoteNewRequestImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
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
import static com.product.sfa.utils.volley.Constants.GetInvItemsDataPHP;
import static com.product.sfa.utils.volley.Constants.GetInvItemsDataRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetInvItemsDataTag;

import static com.product.sfa.utils.volley.Constants.InsCreditNoteReqKeys;
import static com.product.sfa.utils.volley.Constants.InsCreditNoteReqPHP;
import static com.product.sfa.utils.volley.Constants.InsCreditNoteReqTag;
import static com.product.sfa.utils.volley.Constants.PostCreditNoteReqImagePHP;

public class CreditNoteNewRequestActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack, CreditNoteRequestListener,InvoiceListListener{

    View intentView;
    ProgressBar progressBar;
    RelativeLayout rlBack,rlSoldDetail,rlCrediNoteQty,rlCreditNoteValue,rlRecyclerItem,rlConstTotal,rl_pcdetails;
    LinearLayout llViewAllItem;
    EditText etPcNo,etCsNo,etCreditNoteValue;
    TextView amount,tvInvoiceNo,tvItemName;
    TextView tvSoldQty,tvTitle,tvCs,tvCsNo,tvPc,tvPcNo,tvSoldValue,tvSoldCount,tvCreditNoteQty,tvCs1,tvpc1,tvCreditNoteValue,tvItem,tvinvoice,tvQty,tvAmount,tvItemView,tvSubTotal,tvVat,tvSubtotVal,tvVatVal,tvSubTotalcoll,tvTotalAmount;
    TextView tvNoData;
    Button btAddItem,btProceed;
    CardView cvSpinner1,cvSpinner2;
    ImageView ivMinusCs,ivPlusCs,ivMinusPc,ivPlusPc,ivArrow;
    RecyclerView rvItem;
    String customerId,transaction_id;
    String flag="N",ReqID;
    String huom,luom,hQty,lQty,soldValue="0", phyHQty, phyLQty;
    Double subTotal = 0.00, totalAmount=0.00;
    Double vat=0.0;
    private RequestQueue rQueue;
    Boolean alertFlag = false;
    Context context;
    String SelInvoiceId="0",SelInvoiceNo,ProductId="0",ProductCode,ProductName,isWeighingItem="";
    BroadcastReceiver broadcast_reciever;
    private LogFile logFile;


    Handler handler = new Handler();
    long last_text_edit_time = 0;
    long delay = 700;
    boolean runOneTime = false;
    boolean isEditing = false;
    String editTextFlag = "";

    String[] itemNumber = {"4305787","4305787"};
    String[] ItemName = {"Divella Farfalle Farfalle pasta 500g Offer Pack","Divella Farfalle Farfalle pasta 500g Offer Pack"};
    String[] InvoiceNumber={"INV1001","INV1001"};
    String[] csValue={"1","1"};
    String[] pcValue={"1","1"};
    String[] Amount={"120.00","120.00"};

    private ArrayList<CreditNoteNewRequestDataModel> credList = new ArrayList<>() ;
    private ArrayList<CreditNoteNewRequestDataModel> credList1 = new ArrayList<>() ;
    private ArrayList<CreditNoteNewRequestDataModel> itemList = new ArrayList<>() ;
    ArrayList<CreditNoteNewRequestDataModel> list = new ArrayList<>();
    private CreditNoteNewRequestAdapter creditNoteNewRequestAdapter;


    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            CreditNoteNewRequestImageTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            TransactionIDTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            setContentView(R.layout.activity_credit_note_new_request);
            getIntentValues();
            cast();
            initItemRecyclerView();
            initValuesToViews();
            listener();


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

        IntentFilter filter1 = new IntentFilter("selectedInvoice");
        IntentFilter filter2 = new IntentFilter("SelectedItem");

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(broadcast_reciever, filter1, Context.RECEIVER_NOT_EXPORTED);
            registerReceiver(broadcast_reciever, filter2, Context.RECEIVER_NOT_EXPORTED);
        } else {
            registerReceiver(broadcast_reciever, filter1);
            registerReceiver(broadcast_reciever, filter2);
        }
    }

    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.credit_note_request));

    }
    public void onBackPressed() {
        super.onBackPressed();
        try {
            if (llViewAllItem.getVisibility() == View.VISIBLE) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
            } else {
                cvSpinner1.setVisibility(View.VISIBLE);
                cvSpinner2.setVisibility(View.VISIBLE);
                rlSoldDetail.setVisibility(View.VISIBLE);
                rlCrediNoteQty.setVisibility(View.VISIBLE);
                rlCreditNoteValue.setVisibility(View.VISIBLE);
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

    private void getIntentValues() {
        if (getIntent().hasExtra("customerId")) {
            customerId = getIntent().getStringExtra("customerId");
            transaction_id = getIntent().getStringExtra("transaction_id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    public void showSoftKeyboard(View view) {
        if (view.requestFocus()) {
            InputMethodManager imm = (InputMethodManager)
                    getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT);
        }
    }

    private String addCurrencySign(String digits) {

        int minussign=0;
        String string = ""; // Your currency
        if(digits.toString().contains("-"))
        {
            digits= digits.toString().replace("-","");
            minussign=1;

        }



        if (digits.length() == 0) {
            string += "0.00";

        }
        // Amount length greater than 2 means we need to add a decimal point
        if (digits.length() > 2) {
            String pound = digits.substring(0, digits.length() - 2); // Pound
            // part
            String pence = digits.substring(digits.length() - 2); // Pence part
            string += pound + "." + pence;
        } else if (digits.length() == 1) {
            string += "0.0" + digits;
            Log.d("TextWatcher", "length 1 " + string);
        } else if (digits.length() == 2) {
            string += "0." + digits;
            Log.d("TextWatcher", "length 2 " + string);
        }


        if( minussign==1)
        {
            string="-"+string;
        }
        return string;
    }

    private String addCurrencySignfor3decimalplaces(String digits) {

        int minussign = 0;
        String string = ""; // Your currency
        if (digits.toString().contains("-")) {
            digits = digits.toString().replace("-", "");
            minussign = 1;

        }


        if (digits.length() == 0) {
            string += "0.000";

        }
        // Amount length greater than 2 means we need to add a decimal point
        if (digits.length() > 3) {
            String pound = digits.substring(0, digits.length() - 3); // Pound
            // part
            String pence = digits.substring(digits.length() - 3); // Pence part
            string += pound + "." + pence;
        } else if (digits.length() == 1) {
            string += "0.00" + digits;
            Log.d("TextWatcher", "length 1 " + string);
        } else if (digits.length() == 2) {
            string += "0.0" + digits;
            Log.d("TextWatcher", "length 2 " + string);
        }
        else if (digits.length() == 3) {
            string += "0." + digits;
            Log.d("TextWatcher", "length 3 " + string);
        }


        if (minussign == 1) {
            string = "-" + string;
        }
        return string;
    }

    @RequiresApi(api = Build.VERSION_CODES.M)
    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                if (llViewAllItem.getVisibility() == View.VISIBLE) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
                } else {
                    cvSpinner1.setVisibility(View.VISIBLE);
                    cvSpinner2.setVisibility(View.VISIBLE);
                    rlSoldDetail.setVisibility(View.VISIBLE);
                    rlCrediNoteQty.setVisibility(View.VISIBLE);
                    rlCreditNoteValue.setVisibility(View.VISIBLE);
                    llViewAllItem.setVisibility(View.VISIBLE);
                }
            });
            cvSpinner1.setOnClickListener(view -> {
                if (!ProductId.equals("0")) {

                    InvoiceListFragment invoiceFragment = new InvoiceListFragment();
                    invoiceFragment.setCancelable(true);
                    Bundle bundle = new Bundle();
                    bundle.putString("customer_id", customerId);
                    bundle.putString("product_id", ProductId);

                    invoiceFragment.setArguments(bundle);
                    invoiceFragment.show(getSupportFragmentManager(), "invoiceFragment");
                }


            });
            cvSpinner2.setOnClickListener(view -> {
                ItemListFragment itemFragment = new ItemListFragment();
                itemFragment.setCancelable(true);
                Bundle bundle = new Bundle();
                bundle.putString("customer_id", customerId);
                bundle.putString("sel_inv_id", SelInvoiceId);
                itemFragment.setArguments(bundle);
                itemFragment.show(getSupportFragmentManager(), "itemFragment");
                etPcNo.clearFocus();
                etCsNo.clearFocus();
//            else{
//                showAlertDialog("Alert", "Pleae select a  Invoice", "Ok", "", "alert");
//            }
            });
            btProceed.setOnClickListener(view -> {
                if (itemList.size() > 0) {
                    showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");

                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.add_some_items), getResources().getString(R.string.ok), "", "alert");
                }
            });

            ivPlusCs.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        if (etCsNo.getText().length() > 0) {
                            if(isWeighingItem.equals("Y")){
                            double val = safeParseDouble(etCsNo.getText().toString());

                            if (val + 1 <= safeParseDouble(tvCsNo.getText().toString())) {
                                val = val + 1;
                                etCsNo.setText(String.valueOf(val));
                                etCsNo.setSelection(etCsNo.getText().length());
                            }
                            }else{
                                int val = Integer.parseInt(etCsNo.getText().toString());

                                if (val + 1 <= Integer.parseInt(tvCsNo.getText().toString())) {
                                    val = val + 1;
                                    etCsNo.setText(String.valueOf(val));
                                    etCsNo.setSelection(etCsNo.getText().length());
                                }
                            }


                        } else {
                            etCsNo.setText("0");
                        }


                    }
                }
            });
            ivMinusCs.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        if (etCsNo.getText().length() > 0) {
                            if(isWeighingItem.equals("Y")){

//                                if (safeParseDouble(etCsNo.getText().toString().trim()) != 0) {
                                    double val = safeParseDouble(etCsNo.getText().toString());
                                    if (val >= 1) {
                                        val = val - 1;
                                        etCsNo.setText(String.valueOf(val));
                                        etCsNo.setSelection(etCsNo.getText().length());
                                    }
//                                }

                            }
                            else{
                                if (Integer.parseInt(etCsNo.getText().toString().trim()) != 0) {
                                    int val = Integer.parseInt(etCsNo.getText().toString());
                                    val = val - 1;
                                    etCsNo.setText(String.valueOf(val));
                                    etCsNo.setSelection(etCsNo.getText().length());
                                }
                            }
                        } else {
                            etCsNo.setText("");
                        }

                    }
                }
            });
            ivPlusPc.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        if (etPcNo.getText().length() > 0) {
                            if(isWeighingItem.equals("Y")) {
                                double val = safeParseDouble(etPcNo.getText().toString());
                                if (val + 1 <= safeParseDouble(tvPcNo.getText().toString())) {
                                    val = val + 1;
                                    etPcNo.setText(String.valueOf(val));
                                    etPcNo.setSelection(etPcNo.getText().length());
                                }
                            }
                            else{
                                int val = Integer.parseInt(etPcNo.getText().toString());
                                if (val + 1 <= Integer.parseInt(tvPcNo.getText().toString())) {
                                    val = val + 1;
                                    etPcNo.setText(String.valueOf(val));
                                    etPcNo.setSelection(etPcNo.getText().length());
                                }
                            }

                        } else {
                            etPcNo.setText("0");

                        }
                    }
                }
            });
            ivMinusPc.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        if (etPcNo.getText().length() > 0) {
                            if(isWeighingItem.equals("Y")) {
//                                if (safeParseDouble(etPcNo.getText().toString().trim()) != 0) {
                                    double val = safeParseDouble(etPcNo.getText().toString());
                                    if (val >= 1) {
                                        val = val - 1;
                                        etPcNo.setText(String.valueOf(val));
                                        etPcNo.setSelection(etPcNo.getText().length());
                                    }

//                                }
                            }
                            else{
                                if (Integer.parseInt(etPcNo.getText().toString().trim()) != 0) {
                                    int val = Integer.parseInt(etPcNo.getText().toString());
                                    val = val - 1;
                                    etPcNo.setText(String.valueOf(val));
                                    etPcNo.setSelection(etPcNo.getText().length());

                                }
                            }
                        } else {
                            etPcNo.setText("");
                        }
                    }
                }
            });

            btAddItem.setOnClickListener(v -> {

                if (etCsNo.getText().toString().trim().equals("")) {
                    etCsNo.setText("0");
                }
                if (etPcNo.getText().toString().trim().equals("")) {
                    etPcNo.setText("0");
                }
                if (etCreditNoteValue.getText().toString().trim().equals("")) {
                    etCreditNoteValue.setText("0");
                }
                if (validating()) {

                    CreditNoteAddImageFragment imageFragment = new CreditNoteAddImageFragment();
                    imageFragment.setCancelable(true);
                    Bundle bundle = new Bundle();
                    bundle.putString("inv_id", SelInvoiceId);
                    bundle.putString("inv_number", SelInvoiceNo);
                    bundle.putString("product_id", ProductId);
                    bundle.putString("product_code", ProductCode);
                    bundle.putString("product_name", ProductName);
                    bundle.putString("h_uom", huom);
                    bundle.putString("h_qty", etCsNo.getText().toString());
                    bundle.putString("l_uom", luom);
                    bundle.putString("l_qty", etPcNo.getText().toString());
                    bundle.putString("sold_value", soldValue);
                    bundle.putString("flag", "addNew");
                    bundle.putDouble("credit_note_value", Double.parseDouble(amount.getText().toString()));
                    imageFragment.setArguments(bundle);
                    imageFragment.show(getSupportFragmentManager(), "imageFragment");
                    etPcNo.clearFocus();
                    etCsNo.clearFocus();
                }
                tvItemName.setText(getResources().getString(R.string.select_item));
                tvInvoiceNo.setText(getResources().getString(R.string.select_invoice));
            });
            llViewAllItem.setOnClickListener(v -> {

                cvSpinner1.setVisibility(View.GONE);
                cvSpinner2.setVisibility(View.GONE);
                rlSoldDetail.setVisibility(View.GONE);
                rlCrediNoteQty.setVisibility(View.GONE);
                rlCreditNoteValue.setVisibility(View.GONE);
                llViewAllItem.setVisibility(View.GONE);
            });


            amount.setOnClickListener(v -> {
                if (!soldValue.equals("0")) {
                    etCreditNoteValue.requestFocus();
                    showSoftKeyboard(etCreditNoteValue);
                }

            });
            etCreditNoteValue.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    //etPayableAmt.setSelection(etPayableAmt.getText().length());

                    if (StartEndDayProcessSharedPref.getDecimalcount().equals("2")) {
                        amount.setText(addCurrencySign(s.toString()));
                    } else {
                        amount.setText(addCurrencySignfor3decimalplaces(s.toString()));
                    }
                    // amount.setText(addCurrencySign(s.toString()));
                    if (!(amount.getText().toString().equals(""))) {
                        String test = amount.toString();
                        char first = test.charAt(0);
                        if (amount.getText().length() != 0) {
                            if (String.valueOf(first).equals(".")) {
                                etCreditNoteValue.setError(getResources().getString(R.string.Amount_should_start_with_a_digit));
                            } else {
                                Log.d("count", tvSoldCount.getText().toString());
                                double enteredValue = safeParseDouble(amount.getText().toString());
                                if (enteredValue > safeParseDouble(tvSoldCount.getText().toString())) {
                                    // customToastCall("Amount cannot be higher than total amount to pay", false, 0);
                                    etCreditNoteValue.setError(getResources().getString(R.string.Credit_note_value_should_not_be_greater_than_sold_value));
                                }
                                // ar_adapter.notifyDataSetChanged();
                            }

                        }

                    }
                }

                @Override
                public void afterTextChanged(Editable s) {

                }
            });

            broadcast_reciever = new BroadcastReceiver() {
                @Override
                public void onReceive(Context arg0, Intent intent) {
                    String action = intent.getAction();
                    if (action.equals("selectedInvoice")) {

                        SelInvoiceId = intent.getStringExtra("inv_id");
                        SelInvoiceNo = intent.getStringExtra("inv_no");
                        tvInvoiceNo.setText(SelInvoiceNo);
                        getInvoiceItemsData(ProductId, SelInvoiceId);


                    }
                    if (action.equals("SelectedItem")) {

                        ProductId = intent.getStringExtra("prd_id");
                        ProductCode = intent.getStringExtra("prd_code");
                        ProductName = intent.getStringExtra("prd_name");
                        tvItemName.setText(ProductCode + " - " + ProductName);
                        resetValues();


                    }

                }
            };


            etCsNo.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View v, boolean hasFocus) {
                    if (hasFocus) {
                        etCsNo.getText().clear();
                        isEditing = true;
                        runOneTime = true;
                        editTextFlag = "etAdjHQty";
                    } else {
                        isEditing = false;
                        editTextFlag = "";
                        if (etCsNo.getText().length() == 0) {
                            phyHQty = "0";
                            etCsNo.setText(phyHQty);
                        }

                    }
                }
            });
            etCsNo.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    handler.removeCallbacks(input_finish_checker);
                }

                @Override
                public void afterTextChanged(Editable s) {
                    // if(runOneTime){
                    if (isEditing) {

                        String strText = s.toString().trim();
                        // if(strText.length() > 0){
                        handler.postDelayed(input_finish_checker, delay);
                        //   }
                    }
                }
                // }
            });

            etPcNo.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View v, boolean hasFocus) {
                    if (hasFocus) {
                        etPcNo.getText().clear();
                        isEditing = true;
                        runOneTime = true;
                        editTextFlag = "etAdjLQty";
                    } else {
                        isEditing = false;
                        editTextFlag = "";
                        if (etPcNo.getText().length() == 0) {
                            phyLQty = "0";
                            etPcNo.setText(phyLQty);
                        }


                    }
                }
            });
            etPcNo.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    handler.removeCallbacks(input_finish_checker);
                }

                @Override
                public void afterTextChanged(Editable s) {
                    // if(runOneTime){
                    if (isEditing) {
                        String strText = s.toString().trim();
                        // if(strText.length() > 0){
                        handler.postDelayed(input_finish_checker, delay);
                        //   }
                    }
                }
                // }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private double safeParseDouble(String s) {
        if (s == null) return 0.0;        // fixes NullPointerException
        s = s.trim();
        if (s.isEmpty() || s.equals(".")) return 0.0;  // fixes NumberFormatException
        try {
            return Double.parseDouble(s);
        } catch (Exception e) {
            return 0.0;
        }
    }

    private Runnable input_finish_checker = new Runnable() {
        public void run() {
            if (System.currentTimeMillis() > (last_text_edit_time + delay - 500)) {
                switch (editTextFlag) {
                    case "etAdjHQty": {
                        if (etCsNo.getText().length() > 0) {

                            {
                               if (safeParseDouble(etCsNo.getText().toString().trim()) > safeParseDouble(hQty)) {
                                    phyHQty = String.valueOf(hQty);
                                   etCsNo.setText(phyHQty);
                                } else {
                                    phyHQty = etCsNo.getText().toString().trim();
                                   etCsNo.setText(phyHQty);
                                }
                            }
                        } else {
                            phyHQty = "0";
                            etCsNo.setText(phyHQty);
                        }
                        etCsNo.setSelection(etCsNo.getText().length());


                        break;
                    }
                    case "etAdjLQty": {
                        if (etPcNo.getText().length() > 0) {

                            {
                                if (safeParseDouble(etPcNo.getText().toString().trim()) > safeParseDouble(lQty)) {
                                    phyLQty = String.valueOf(lQty);
                                    etPcNo.setText(phyLQty);
                                } else {
                                    phyLQty = etPcNo.getText().toString().trim();
                                    etPcNo.setText(phyLQty);
                                }
                            }
                        } else {
                            phyLQty = "0";
                            etPcNo.setText(phyLQty);
                        }
                        etPcNo.setSelection(etPcNo.getText().length());

                        break;
                    }

                }

            }
        }
    };
    private void initItemRecyclerView() {
        try {
            rvItem = findViewById(R.id.rv_items_credit_note);
            setCustomerLayoutManager();
            creditNoteNewRequestAdapter = new CreditNoteNewRequestAdapter(this, itemList);
            rvItem.setAdapter(creditNoteNewRequestAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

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

    private void getInvoiceItemsData(String itemID,String invID ) {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetInvItemsDataPHP)
                    .setTag(GetInvItemsDataTag)
                    .setListener(this)
                    .setKeys(GetInvItemsDataRequestKeys)
                    .setValues(new String[]{itemID,invID})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
    private void getInsCreditNotReq() {

        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + InsCreditNoteReqPHP)
                    .setTag(InsCreditNoteReqTag)
                    .setListener(this)
                    .setKeys(InsCreditNoteReqKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customerId,Double.toString(subTotal),Double.toString(totalAmount),LoginSharedPref.getUsrId(),Detaildata(),cseID,StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
    private String Detaildata() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < itemList.size(); i++) {
            obj = new JSONObject();
            try {
                // if (!retRqList.get(i).getPrd_id().equals("0") || !retRqList.get(i).getTrnOutLUomQty().equals("0")) {
                obj.put("invid", itemList.get(i).getInvId());
                obj.put("itmid", itemList.get(i).getItemId());
                obj.put("huom", ItemsUOMTableAdapter.getUomIDFromCode(itemList.get(i).getHuom()));
//                obj.put("huom", itemList.get(i).getHuom());

                obj.put("hqty", itemList.get(i).getHQty());
//                obj.put("luom", itemList.get(i).getLuom());
                obj.put("luom", ItemsUOMTableAdapter.getUomIDFromCode(itemList.get(i).getLuom()));

                obj.put("lqty", itemList.get(i).getLQty());
                obj.put("amount", itemList.get(i).getCreditNoteValue());
                obj.put("rsnid", itemList.get(i).getReasonCode());
                //   }

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("json: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }


    private void cast() {
        try {
            progressBar = new ProgressBar(this);
            intentView = findViewById(R.id.abl_title);
            tvTitle = intentView.findViewById(R.id.tv_activity_title);
            rlBack = intentView.findViewById(R.id.rl_back);
            cvSpinner1 = findViewById(R.id.cv_spinner1);
            cvSpinner2 = findViewById(R.id.cv_spinner2);
            rlSoldDetail = findViewById(R.id.rl_sold_details);
            rlCrediNoteQty = findViewById(R.id.rl_credit_note_qty);
            rlCreditNoteValue = findViewById(R.id.rl_credit_note_value);
            rlRecyclerItem = findViewById(R.id.rl_recycler_items);
            rlConstTotal = findViewById(R.id.const_total);
            if (logFile == null)
                logFile = new LogFile(this);


            llViewAllItem = findViewById(R.id.li_expanded_return);
            tvSoldQty = findViewById(R.id.sold_qty);
            tvNoData = findViewById(R.id.tv_nodata_return_retuest);


            tvCs = findViewById(R.id.tv_cs1);
            tvCsNo = findViewById(R.id.cs_value);
            tvPc = findViewById(R.id.tv_pc1);
            tvPcNo = findViewById(R.id.tv_pc_value);
            tvSoldValue = findViewById(R.id.tv_sold_value);
            tvSoldCount = findViewById(R.id.tv_sold_count);
            tvCreditNoteQty = findViewById(R.id.tv_credit_note_qty);
            tvCs1 = findViewById(R.id.tv_cs);
            tvpc1 = findViewById(R.id.tv_Pc);
            tvCreditNoteValue = findViewById(R.id.tv_add_new_credit_note);
            tvItem = findViewById(R.id.tv_item);
            tvinvoice = findViewById(R.id.tv_invoice);
            tvQty = findViewById(R.id.tv_qty);
            tvAmount = findViewById(R.id.tv_amount);
            tvSoldQty = findViewById(R.id.sold_qty);
            tvItemView = findViewById(R.id.tv_item_view);
            tvSubTotal = findViewById(R.id.tv_sub_total_return);
            tvVat = findViewById(R.id.tv_vat_return);
            tvSubtotVal = findViewById(R.id.tv_sub_total_val_return);
            tvVatVal = findViewById(R.id.tv_vat_val_return);
            tvTotalAmount = findViewById(R.id.tv_total_label_return);
            tvSubTotalcoll = findViewById(R.id.tv_total_val_return_detail);

            btAddItem = findViewById(R.id.btn_add_item_return);
            btProceed = findViewById(R.id.btn_proceed_return);

            ivMinusCs = findViewById(R.id.iv_minus_cs);
            ivPlusCs = findViewById(R.id.iv_plus_cs);
            ivMinusPc = findViewById(R.id.iv_minus_pc);
            ivPlusPc = findViewById(R.id.iv_plus_pc);
            ivArrow = findViewById(R.id.iv_arrow);


            etPcNo = findViewById(R.id.et_pc_number);
            etCsNo = findViewById(R.id.et_cs_number);
            etCreditNoteValue = findViewById(R.id.et_payable_amt_ar_detail);
            amount = findViewById(R.id.amount_ar_detail);
            tvInvoiceNo = findViewById(R.id.sp_select_item_return);
            tvItemName = findViewById(R.id.tv_selected_item_name);
            new DismissKeyboard(this, findViewById(R.id.rl_parent));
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
            } else if (amount.getText().toString().equals("0") || amount.getText().toString().equals("0.00")) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.credit_note_value_should_be_greater_than_zero), getResources().getString(R.string.ok), "", "alert");
                return false;
            } else if (Double.parseDouble(amount.getText().toString()) > Double.parseDouble(tvSoldCount.getText().toString())) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Credit_note_value_should_not_be_greater_than_sold_value), "OK", "", "alert");
                return false;
            } else if (Double.parseDouble(etCsNo.getText().toString()) > Double.parseDouble(tvCsNo.getText().toString())) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_Hihgher_Uom_qty_is_greater_than_Eligibile_Hihgher_Uom_qty), getResources().getString(R.string.ok), "", "alert");
                return false;
            } else if (Double.parseDouble(etPcNo.getText().toString()) > Double.parseDouble(tvPcNo.getText().toString())) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_Lower_Uom_qty_is_greater_than_Eligibile_Lower_Uom_qty), getResources().getString(R.string.ok), "", "alert");
                return false;
            }
            else {
                return true;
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
            credList1.clear();
            credList1.addAll(itemList);
            getInsCreditNotReq();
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

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case GetInvItemsDataTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }

                    } else {
                        //tvNodata.setVisibility(View.GONE);
                        credList.clear();
                        try {
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetInvItemsDataJson,
                                    Constants.JSON_ARRAY_RESULT);
                            for (int i = 0; i < res.length; i++) {
                                CreditNoteNewRequestDataModel model = new CreditNoteNewRequestDataModel();
                                model.setHuom(res[i][0]);
                                model.setHQty(res[i][1]);
                                model.setLuom(res[i][2]);
                                model.setLQty(res[i][3]);
                                model.setGrandTotal(res[i][4]);
                                credList.add(model);
                                tvCs.setText(res[i][0]);
                                tvCs1.setText(res[i][0]);
                                huom = res[i][0];
                                hQty = res[i][1];
                                tvCsNo.setText(res[i][1]);
                                if (res[i][2].equals("")) {
                                    tvPc.setVisibility(View.GONE);
                                    tvpc1.setVisibility(View.GONE);
                                    etPcNo.setVisibility(View.GONE);
                                    ivMinusPc.setVisibility(View.GONE);
                                    ivPlusPc.setVisibility(View.GONE);
                                    tvPcNo.setVisibility(View.GONE);
                                }
                                tvPc.setText(res[i][2]);
                                tvpc1.setText(res[i][2]);
                                luom = res[i][2];
                                lQty = res[i][3];
                                soldValue = res[i][4];
                                tvPcNo.setText(res[i][3]);
                                tvSoldCount.setText(res[i][4]);
                            }
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetInvItemsDataPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                }
                break;
                case Constants.InsCreditNoteReqTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                                getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsCreditNoteReqTag, null);
                    } else {
                        try {
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsCreditNoteReqJson, Constants.JSON_ARRAY_RESULT);
                            if (res.length > 0) {
                                if (res[0][1].contains("Success")) {
                                    Toast.makeText(this, getResources().getString(R.string.credit_note_request_added), Toast.LENGTH_SHORT).show();
                                    ReqID = res[0][2];
                                    if (flag.equals("Y"))
                                        creditReqImageUpload(ReqID);
//                            Intent intent = new Intent(this, ReturnRequestHeaderActivity.class);
//                            intent.putExtra("customer_id", cusID);
//                            intent.putExtra("transaction_id", transaction_id);
//                            startActivity(intent);
                                    TransactionIdDataModel model = new TransactionIdDataModel();
                                    model.setTransactionId(transaction_id);
                                    model.setType("CRN");
                                    TransactionIDTableAdapter.insertTransaction(model);
                                    finish();
                                } else {
                                    showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.InsCreditNoteReqPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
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
    public void creditReqImageUpload(String ReqID) {
        ArrayList<CreditNoteNewRequestDataModel> imageData = CreditNoteNewRequestImageTableAdapter.getAllListByImageNotUploaded();
        if (imageData.size() != 0) {
            byte[] byteArray;
            if ((imageData.get(0).getItem_img() !=null) &&(imageData.get(0).getItem_img().length>0)){
                String imgBase64 = Base64.encodeToString(imageData.get(0).getItem_img(), Base64.DEFAULT);
                byteArray = base64ToByteArray(imgBase64);//imageData.get(0).getImageArray());
            } else {
                byteArray = new byte[0];

            }

            SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
            Calendar toCalendar = Calendar.getInstance();
            String date = dateFormat.format(toCalendar.getTime());
            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URLNEW + PostCreditNoteReqImagePHP,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            String resultResponse = new String(response.data);
                            try {
                            if (resultResponse.contains(Constants.JSON_NO_DATA)) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Alert(resultResponse);
                            } else {
                                if (!isFinishing()) {
                                    progressBar.dismiss();
                                }
                                CreditNoteNewRequestImageTableAdapter.updateUploadStatus("Y", Integer.valueOf(imageData.get(0).getId()));
                                creditReqImageUpload(ReqID);
                            }

                            }catch (Exception e){
                                showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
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
                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("prdID",imageData.get(0).getItemId());
                    params.put("ReqID",ReqID);

                    return params;
                }

                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();

                    params.put("img", new DataPart("imgCapture" + date + ".jpg", byteArray));//imageData.get(0).getImage()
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
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        if (tag ==InsCreditNoteReqTag ) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsCreditNoteReqPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), InsCreditNoteReqTag);
        }
        else if (tag == GetInvItemsDataTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetInvItemsDataPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetInvItemsDataTag);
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
    public void PopUp(int pos) {
        try {
            FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
            Fragment prev = getSupportFragmentManager().findFragmentByTag("loadIn");
            if (prev != null) {
                ft.remove(prev);
            }
            ft.addToBackStack(null);
            CreditNoteAddImageFragment dialogFragment = new CreditNoteAddImageFragment();
            Bundle bundle = new Bundle();
            bundle.putString("product_code", RouteItemsTableAdapter.getSingleItemCode(itemList.get(pos).getItemId()));
            bundle.putString("product_name", RouteItemsTableAdapter.getSingleItemName(itemList.get(pos).getItemId()));
            bundle.putString("h_uom", itemList.get(pos).getHuom());
            bundle.putString("h_qty", itemList.get(pos).getCsValue());
            bundle.putString("l_uom", itemList.get(pos).getLuom());
            bundle.putString("l_qty", itemList.get(pos).getPcValue());
            bundle.putString("sold_value", itemList.get(pos).getAmount());
            bundle.putByteArray("itemImg", itemList.get(pos).getItem_img());
            bundle.putString("invoiceId", itemList.get(pos).getInvoiceNumber());
            bundle.putString("reasonCode", itemList.get(pos).getReasonCode());
            bundle.putString("itemId", itemList.get(pos).getItemId());
            bundle.putString("invoiceNo", itemList.get(pos).getInvoiceNumber());
            bundle.putString("credit_note_value", itemList.get(pos).getCreditNoteValue().toString());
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
            itemList.remove(position);
            creditNoteNewRequestAdapter.notifyItemRemoved(position);
            creditNoteNewRequestAdapter.notifyItemRangeChanged(position, itemList.size());
            subTotal = 0.00;
            if (itemList.size() == 0) {
                tvSubtotVal.setText("0.00");
                tvSubTotalcoll.setText("0.00");
            } else {
                for (int i = 0; i < itemList.size(); i++) {
                    subTotal = subTotal + safeParseDouble(itemList.get(i).getCreditNoteValue().toString());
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

    @Override
    public void confirm1(byte[] byteArray, String reasonId,String itemId,String invoice_Id,String invNo,String prd_Code,String Prd_Name,String Huom,String Luom,String HQty,String LQty,Double CreditAmount,String SoldValue) {
        try {
            String exists = "N";
            for (int i = 0; i < itemList.size(); i++) {
                if (itemList.get(i).getInvId().equals(invoice_Id) && itemList.get(i).getItemId().equals(itemId)) {
                    exists = "Y";
                }
            }
            if (exists.equals("Y")) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.item_already_added), getResources().getString(R.string.ok), "", "alert");

            } else {
                CreditNoteNewRequestDataModel model = new CreditNoteNewRequestDataModel();

                model.setItem_img(byteArray);
                model.setReasonCode(reasonId);
                model.setItemId(itemId);
                model.setInvId(invoice_Id);
                model.setInvoiceNumber(invNo);
                model.setItemCode(prd_Code);
                model.setItemName(Prd_Name);
                model.setHuom(Huom);
                model.setLuom(Luom);
                model.setHQty(HQty);
                model.setLQty(LQty);
                model.setCreditNoteValue(CreditAmount);
                model.setAmount(SoldValue);
                itemList.add(model);

                creditNoteNewRequestAdapter.notifyDataSetChanged();

                CreditNoteNewRequestImageTableAdapter.insertAllCaptureImage(model);
                subTotal = 0.00;
                for (int i = 0; i < itemList.size(); i++) {

                    subTotal = subTotal + safeParseDouble(itemList.get(i).getCreditNoteValue().toString());
                    tvSubtotVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal));
                    totalAmount = subTotal + vat;
//                tvSubTotalcoll.setText(String.valueOf(totalAmount));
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

    private void resetValues() {
        tvInvoiceNo.setText(getResources().getString(R.string.select_invoice));
        etPcNo.setText("0");
        tvPcNo.setText("0");
        etCsNo.setText("0");
        tvCsNo.setText("0");
        tvSoldCount.setText("0.00");
        tvCs.setText("Cs");
        tvPc.setText("Pc");
        tvCs1.setText("Cs");
        tvpc1.setText("Pc");
        amount.setText("0.00");
        tvPc.setVisibility(View.VISIBLE);
        tvpc1.setVisibility(View.VISIBLE);
        etPcNo.setVisibility(View.VISIBLE);
        ivMinusPc.setVisibility(View.VISIBLE);
        ivPlusPc.setVisibility(View.VISIBLE);
        tvPcNo.setVisibility(View.VISIBLE);
        etCreditNoteValue.setText("");
    }

    @Override
    public void InvoiceSelected(String invid, String invno) {
        SelInvoiceId = invid;
        SelInvoiceNo = invno;
        tvInvoiceNo.setText(SelInvoiceNo);
        getInvoiceItemsData(ProductId, SelInvoiceId);
    }

    @Override
    public void onItemSelected(String prdId, String prdCode, String prdName,String IsweighingItem) {

        ProductId = prdId;
        ProductCode = prdCode;
        ProductName = prdName;
        isWeighingItem = IsweighingItem;

        tvItemName.setText(ProductCode + " - " + ProductName);
        int decimalCount = 2;
        try {
            decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount());
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        if (isWeighingItem.equals("Y")){
            etCsNo.setInputType(
                    InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL
            );
            etCsNo.setFilters(new InputFilter[]{
                    new DecimalDigitsInputFilter(true, decimalCount)
            });
        } else {
            etPcNo.setInputType(
                    InputType.TYPE_CLASS_NUMBER
            );
            etPcNo.setFilters(new InputFilter[]{
                    new InputFilter.LengthFilter(10),
                    new DecimalDigitsInputFilter(false, 0)
            });
        }

        resetValues();
    }
}