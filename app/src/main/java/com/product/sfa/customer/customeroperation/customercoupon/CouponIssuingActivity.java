package com.product.sfa.customer.customeroperation.customercoupon;


import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.CashCustomerCouponIssuingFragment;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.CashInvoiceCouponSummaryListener;
import com.product.sfa.inventory.coupons.CouponIssuingDataModel;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponIssuingTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerCouponIssuingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetConfirmCouponIssueKeys;
import static com.product.sfa.utils.volley.Constants.GetConfirmCouponIssueTag;

public class CouponIssuingActivity extends AppCompact implements CashInvoiceCouponSummaryListener,CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    private CouponIssuingAdapter couponIssuingAdapter;
    private ArrayList<CouponIssuingDataModel> coupon_issue_list=new ArrayList<>();

    ImageView ivBack,ivClear;
    TextView tvActivityTitle,tvNoData;
    TextView tvTotAmountValue,tvTotAmount;
    EditText etSearch;
    Button btProceed;
    RecyclerView rvCoupon;
    private String payment_type,customer_id, transaction_id;
    public ProgressBar progressBar;
    private LogFile logFile;
    RelativeLayout rlBack,rlTitle;
    View albView;
    LanguageManager languageManager;
    private static final int REQUEST_CODE_COUPON_DETAIL = 1;
    ArrayList<CouponCollectionDataModel> coupon_listtable = new ArrayList<>();

    String[] CouponName = {"5 Gallon Coupon", "10 Gallon Coupon","15 Gallon Coupon"};
    String[] Price = {"500.00", "200.00","100.00"};
    String[] Qty = {"2","1","0"};
    String[] CouponInHand = {"2","1","0"};
    String[] totAmount = {"1000.00","200.00","100.00"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            CouponVanStockTableAdapter.init(this);
            BookLeafDetailsTableAdapter.init(this);
            CouponIssuingTempTableAdapter.init(this);
            BookDetailsTableAdapter.init(this);
            BookLeafTempCustomerDetailsTableAdapter.init(this);
            BookTempCustomerDetailsTableAdapter.init(this);
            BookLeafCustomerDetailsTableAdapter.init(this);
            BookCustomerDetailsTableAdapter.init(this);
            CustomerCouponIssuingTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);


            setContentView(R.layout.activity_coupon_issuing);
            getIntentValues();
            cast();
            listeners();
            initValuesToViews();
            initRecyclerView();
            setCouponData();
            tvTotAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0.00")) + " ");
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
            payment_type = getIntent().getStringExtra("payment_type");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        payment_type = savedInstanceState.getString("payment_type");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("payment_type", payment_type);

    }

    @Override
    public void onBackPressed() {
        finish();
    }



    @Override
    protected void onResume() {
        super.onResume();

    }
    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            rlTitle = albView.findViewById(R.id.rl_title);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            etSearch = findViewById(R.id.et_search);
            ivClear = findViewById(R.id.iv_clear);
            btProceed = findViewById(R.id.btn_proceed);
            tvTotAmount = findViewById(R.id.tv_total_amt_coupon);
            tvTotAmountValue = findViewById(R.id.tv_total_amt_coupon_value);
            tvNoData = findViewById(R.id.tv_nodata_coupon);
            rvCoupon = findViewById(R.id.rv_customers);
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
    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {

                finish();
            });
            btProceed.setOnClickListener(view -> {

                if (!isData()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_enter_qty), getResources().getString(R.string.yes), getResources().getString(R.string.no), "", null);

                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_complete), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm", null);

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
                        couponIssuingAdapter.updateList(filterSearch(editable.toString().toLowerCase()));
                    } else {
                        couponIssuingAdapter.updateList(coupon_issue_list);
                        ivClear.setVisibility(View.INVISIBLE);

                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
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

    private void initValuesToViews() {
        tvActivityTitle.setText(getString(R.string.coupon_issuing));
    }
    public ArrayList<CouponIssuingDataModel> filterSearch(String searchKey) {
        ArrayList<CouponIssuingDataModel> list = new ArrayList<>();
        for (int i = 0; i < coupon_issue_list.size(); i++) {
            CouponIssuingDataModel model = coupon_issue_list.get(i);
            if (model.getCouponName().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void initRecyclerView() {
        try {
            rvCoupon = findViewById(R.id.rv_customers);
            setCustomerLayoutManager();
            couponIssuingAdapter = new CouponIssuingAdapter(this, coupon_issue_list);
            rvCoupon.setAdapter(couponIssuingAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    public Boolean isData() {
        for (int i = 0; i < coupon_issue_list.size(); i++) {
            if (!(coupon_issue_list.get(i).getEnteredQty().equals("0"))) {
                return true;
            }
        }
        return false;
    }
    private void setCustomerLayoutManager() {
        rvCoupon.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );


    }

    private void setCouponData() {
        try {
            coupon_listtable.clear();
            coupon_issue_list.clear();
            coupon_listtable.addAll(CouponVanStockTableAdapter.getAllVanStockDetailslistData());
            for (int i = 0; i < coupon_listtable.size(); i++) {
                CouponIssuingDataModel model = new CouponIssuingDataModel();
                model.setQty(coupon_listtable.get(i).getQty());
                model.setPrice(coupon_listtable.get(i).getCpm_Price());
                model.setEnteredQty("0");
                model.setTotAmount("0.00");
                model.setCus_ID(customer_id);
                model.setCpm_id(coupon_listtable.get(i).getCpb_Cpm_ID());
                if (languageManager.getLang().equals("en")) {
                    model.setCouponName(coupon_listtable.get(i).getCpm_Name());
                } else {
                    model.setCouponName(coupon_listtable.get(i).getCpm_ArName());
                }
                model.setCpm_Image(coupon_listtable.get(i).getCpm_Image());
                coupon_issue_list.add(model);
            }


            ArrayList<SerialArrayList> dataSerial = new ArrayList<>();
            ArrayList<SerialLeafArrayList> dataSerialLeaf = new ArrayList<>();

            dataSerialLeaf = BookLeafDetailsTableAdapter.getAllBookDetailsDataList();
            dataSerial = BookDetailsTableAdapter.getAllBookDetailsDataList();
            BookLeafTempCustomerDetailsTableAdapter.insertAllSerialLeaf(dataSerialLeaf, customer_id);
            BookTempCustomerDetailsTableAdapter.insertAllSerial(dataSerial, customer_id);


            couponIssuingAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("Confirm")) {
                CouponIssuingTempTableAdapter.deleteStockItemsData();
                ArrayList<StockDataModel> Smodel = new ArrayList<>();
                for (CouponIssuingDataModel item : coupon_issue_list) {
                    StockDataModel list = new StockDataModel();
                    list.setItem_id(item.getCpm_id());
                    list.setQuantity(item.getEnteredQty());
                    Smodel.add(list);
                }
                CouponIssuingTempTableAdapter.insertAllCouponVanStock(Smodel);


                CashCustomerCouponIssuingFragment customerDialog = new CashCustomerCouponIssuingFragment();
                Bundle bundle = new Bundle();
                Double d = 0.00;
                for (int i = 0; i < coupon_issue_list.size(); i++) {
                    d = d + Double.parseDouble(coupon_issue_list.get(i).getTotAmount());
                }
                bundle.putString("total", String.valueOf(d));
                bundle.putString("customer_id", customer_id);
                bundle.putString("payment_type", payment_type);
                bundle.putString("transaction_id", transaction_id);
                customerDialog.setArguments(bundle);
                customerDialog.show(getSupportFragmentManager(), "flag");

            } else if (String.valueOf(tag).equals("Exit")) {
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

    public void insertCustomerCouponIssuing(  String imgReceipt, String imgReceipt2) {

//        if(logFile != null){
//            logFile.generateHeadLineLog(Constants.GetConfirmCouponCollectionTag);
//        }

        try {
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetConfirmCouponIssuePHP)
                        .setTag(Constants.GetConfirmCouponIssueTag)
                        .setKeys(GetConfirmCouponIssueKeys)
                        .setValues(new String[]{customer_id, StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getUsrId(),getCouponItemsSerialJson(), imgReceipt, imgReceipt2,LoginSharedPref.getRotCompanyCode(),LoginSharedPref.getRouteId(),cseID})
                        .setListener(this)
                        .setLogfile(true)
                        .setFullResponsePrint(true)
                        .setExcludePrinting("")
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "", null);
            }





        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private String getCouponItemsSerialJson() {
        JSONArray jsonArray = new JSONArray();//null;
        try {

            ArrayList<SerialArrayList> dataSerial = BookTempCustomerDetailsTableAdapter.getAllBookDetailsDatawithchecked();


            JSONObject obj;
            jsonArray = new JSONArray();
            for (int i = 0; i < dataSerial.size(); i++) {
                obj = new JSONObject();
                try {
                    obj.put("cpm_ID", dataSerial.get(i).getCpb_Cpm_ID()); //coupon id
                    obj.put("cpb_ID", dataSerial.get(i).getCpb_ID());  //bookid

                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
                // }
                //return String.valueOf(jsonArray);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


        return String.valueOf(jsonArray);
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case GetConfirmCouponIssueTag: {
                    Log.d("VolleyResponse", response);
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } else {
                        try {
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetConfirmCouponIssueJson, Constants.JSON_ARRAY_RESULT);
                            Log.d("ParsedResponse", Arrays.deepToString(res));
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                            if (res.length > 0) {
                                try {

                                    ArrayList<StockDataModel> list = CouponIssuingTempTableAdapter.getAllVanstocknew();
                                    ArrayList<StockDataModel> Smodel = new ArrayList<>();
                                    for (StockDataModel item : list) {
                                        StockDataModel list1 = new StockDataModel();
                                        list1.setItem_id(item.getItem_id());
                                        list1.setQuantity(item.getQuantity());
                                        Smodel.add(list1);
                                    }
                                    CouponVanStockTableAdapter.updateCouponVanStockReduce(Smodel);


                                    ArrayList<SerialArrayList> dataSerial = new ArrayList<>();
                                    ArrayList<SerialLeafArrayList> dataSerialLeaf = new ArrayList<>();

                                    dataSerialLeaf = BookLeafTempCustomerDetailsTableAdapter.getAllBookDetailsDataWithchecked();
                                    dataSerial = BookTempCustomerDetailsTableAdapter.getAllBookDetailsDatawithchecked();
                                    BookLeafCustomerDetailsTableAdapter.insertAllSerialLeaf(dataSerialLeaf, transaction_id);
                                    BookCustomerDetailsTableAdapter.insertAllSerial(dataSerial, transaction_id);
                                    CustomerCouponIssuingTableAdapter.insertAllSerial(customer_id, transaction_id);
                                    BookDetailsTableAdapter.deletedata(dataSerial);
                                    BookLeafDetailsTableAdapter.deletedata(dataSerialLeaf);


                                    BookTempCustomerDetailsTableAdapter.deleteStockItemsData();
                                    BookLeafTempCustomerDetailsTableAdapter.deleteStockItemsData();

                                    if (payment_type.equals("POS")) {

                                    } else {
                                        Toast.makeText(this, getResources().getString(R.string.Coupon_Issuing_has_been_done_successfully), Toast.LENGTH_SHORT).show();
                                    }
                                    finish();

                                } catch (Exception e) {
                                    Log.e("Error", "Exception in processing response: " + e.getMessage());
                                }
                            } else {
                                Log.d("LoopCheck", "No data found in res array");
                            }
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetConfirmCouponIssuePHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                    break;
                }//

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
        switch (String.valueOf(tag)) {
            case GetConfirmCouponIssueTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.LoadInDetailTag, null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.GetConfirmCouponIssuePHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing() && !isFinishing()){
                    progressBar.dismiss();
                }
            }
            break;
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            if (requestCode == REQUEST_CODE_COUPON_DETAIL && resultCode == RESULT_OK && data != null) {
                String customer_id = data.getStringExtra("customer_id");
                String cpmId = data.getStringExtra("CpmID");
                String cpmName = data.getStringExtra("CpmName");
                String index = data.getStringExtra("Index");
                String issuedqty = data.getStringExtra("Issuedqty");
                String amt = data.getStringExtra("Amt");


                updateCouponCollectionDetails(customer_id, cpmId, cpmName, index, issuedqty, amt);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void updateCouponCollectionDetails(String customer_id, String cpmId, String cpmName, String index, String issuedqty, String amt) {
        try {


            coupon_issue_list.get(Integer.parseInt(index)).setEnteredQty(issuedqty);
            double totprice = Double.parseDouble(coupon_issue_list.get(Integer.parseInt(index)).getPrice()) * Double.parseDouble(issuedqty);
            //coupon_issue_list.get(Integer.parseInt(index)).setTotAmount(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totprice));
            coupon_issue_list.get(Integer.parseInt(index)).setTotAmount(String.valueOf(totprice));
            couponIssuingAdapter.notifyDataSetChanged();
            setTotal();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void setTotal() {
        try {
            ArrayList<SerialArrayList> list = new ArrayList<>();
            Double d=0.00;
            for (int i = 0; i < coupon_issue_list.size(); i++) {
                d=d+Double.parseDouble(coupon_issue_list.get(i).getTotAmount());
            }
            //tvTotAmount.setText(String.valueOf(d));
            tvTotAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", d) + " ");

        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    @Override
    public void SaveData(String amount, String cusid, String transid, String imgReceipt, String imgReceipt2) {
        try {

            insertCustomerCouponIssuing(imgReceipt, imgReceipt2);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private Bitmap decodeBase64ToBitmap(String encodedImage) {
        byte[] decodedBytes = Base64.decode(encodedImage, Base64.DEFAULT);
        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
    }
}