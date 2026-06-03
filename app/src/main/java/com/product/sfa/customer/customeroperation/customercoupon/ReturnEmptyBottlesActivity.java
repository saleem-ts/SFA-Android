package com.product.sfa.customer.customeroperation.customercoupon;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.loadindetails.LoadInHomeIntentParcelable;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleLoadTransfer;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleTemTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RBCouponCountTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.CouponReturnEmptyBottlesTag;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityDetailsKeys;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityDetailsPHP;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityDetailsTag;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderTag;

public class ReturnEmptyBottlesActivity extends AppCompact implements ReturnEmptyBottlesListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    ImageView ivBack;
    RelativeLayout rlTitle, rlBack;
    TextView tvCouponName, tvActivityTitle, tvCouponCount, tvNoData,tvCollectedQty,tvCurrentRbStockValue;
    View albView;
    Button btnDone;
    String customer_id,transaction_id;
    LoadInHomeIntentParcelable loadInHomeIntentParcelable;
    private ArrayList<CustomerCouponDatamodel> item_list = new ArrayList<>();
    private ArrayList<CustomerCouponDatamodel> couponitem_list = new ArrayList<>();
    private ReturnEmptyBottlesAdapter customerCouponSalesAdapter;
    private RecyclerView rvItems;
    private String couponName, count;
    Animation fadeInAnimation;
    public ProgressBar progressBar;
    private LogFile logFile;

    LanguageManager languageManager;
    String TransactionNumber = "";



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            ReturnEmptyBottleTemTableAdapter.init(this);
            ReturnEmptyBottleStockTableAdapter.init(this);
            ReturnEmptyBottleHeaderTableAdapter.init(this);
            ReturnEmptyBottleDetailTableAdapter.init(this);
            ReturnEmptyBottleLoadTransfer.init(this);
            CouponVanStockTableAdapter.init(this);
            RBCouponCountTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            CouponSecurityDetailTableAdapter.init(this);
            CouponSecurityHeaderTableAdapter.init(this);
            setContentView(R.layout.activity_return_empty_bottles);
            getIntentValue();
            cast();
            initValuesToViews();
            listener();
            initCouponSalesRecyclerView();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
     //   GetReturnItemDetails();

    }
    @Override
    protected void onResume() {
        try {
            super.onResume();

            setInitHeaderData();
            setInitDetailData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void setInitHeaderData() {
//        String[] name = {"OF3CVP"};
//        String[] id = {"1"};
//        String[] desc = {"Romana Water - 5 Gallon"};
//        String[] vanstock = {"190"};
//        String[] count = {"6"};
//        item_list.clear();
//        for (int i = 0; i < id.length; i++) {
//            CustomerCouponDatamodel list = new CustomerCouponDatamodel();
//            list.setCouponName(name[i]);
//            list.setSalesID(id[i]);
//            list.setDesc(desc[i]);
//            list.setVanStock(vanstock[i]);
//            list.setCouponCount(count[i]);
//            item_list.add(list);
//        }
//        customerCouponSalesAdapter.notifyDataSetChanged();
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetCouponSecurityHeaderPHP)
                    .setTag(GetCouponSecurityHeaderTag)
                    .setListener(this)
                    .setKeys(GetCouponSecurityHeaderKeys)
                    .setValues(new String[]{
                            "0"
                    })
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
    private void setInitDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetCouponSecurityDetailsPHP)
                    .setTag(GetCouponSecurityDetailsTag)
                    .setListener(this)
                    .setKeys(GetCouponSecurityDetailsKeys)
                    .setValues(new String[]{
                            "0"
                    })
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
    private void getIntentValue() {
        if (getIntent().hasExtra("transaction_id")) {
            transaction_id = getIntent().getStringExtra("transaction_id");
            customer_id = getIntent().getStringExtra("customer_id");
        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent)
            );
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }
     private void GetReturnItemDetails(){
        try {
            item_list.clear();
            couponitem_list.clear();
            couponitem_list.addAll(CouponVanStockTableAdapter.getAllVanStockCouponRTNCountEmptyBottle(customer_id));
            for (int i = 0; i < couponitem_list.size(); i++) {
                CustomerCouponDatamodel model = new CustomerCouponDatamodel();
                if (languageManager.getLang().equals("en")) {
                    model.setPrd_Name(couponitem_list.get(i).getPrd_Name());
                } else {
                    model.setPrd_Name(couponitem_list.get(i).getPrd_NameArabic());
                }
                model.setQty("0");
                model.setLineTotal("0");
                model.setPrd_ID(couponitem_list.get(i).getPrd_ID());
                model.setPrdCode(couponitem_list.get(i).getPrdCode());
                if (languageManager.getLang().equals("en")) {
                    model.setCouponName(couponitem_list.get(i).getCpm_Name());
                } else {
                    model.setCouponName(couponitem_list.get(i).getCpm_ArName());
                }

                model.setRbCount(couponitem_list.get(i).getRbCount());
                model.setDepositValue(couponitem_list.get(i).getDepositValue());
                model.setCes_Inv_ID(couponitem_list.get(i).getCes_Inv_ID());
                model.setInv_InvoiceID(couponitem_list.get(i).getInv_InvoiceID());
                item_list.add(model);
            }
            customerCouponSalesAdapter.notifyDataSetChanged();
            updatePicQty();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void setInitData() {
        String[] name = {"OF3CVP","OF$CVP"};
        String[] id = {"1","2"};
        String[] desc = {"Romana Water - 5 Gallon","Romana Water - 10 Gallon"};
        String[] vanstock = {"190","200"};
        String[] count = {"6","8"};
        item_list.clear();
        for (int i = 0; i < id.length; i++) {
            CustomerCouponDatamodel list = new CustomerCouponDatamodel();
            list.setCouponName(name[i]);
            list.setSalesID(id[i]);
            list.setDesc(desc[i]);
            list.setVanStock(vanstock[i]);
            list.setCouponCount(count[i]);
            item_list.add(list);
        }
        customerCouponSalesAdapter.notifyDataSetChanged();
    }


    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            btnDone.setOnClickListener(view -> {
                String qtyText = tvCollectedQty.getText().toString();
                if (!qtyText.isEmpty() && Integer.parseInt(qtyText) > 0) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "confirm", null);
                } else {
                    showAlertDialog(getResources().getString(R.string.Alert), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_enter_atleast_one_bottle),
                            getResources().getString(R.string.ok), "", "", null);
                }

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void initCouponSalesRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items_loadin_details);
            setCustomerLayoutManager();
            customerCouponSalesAdapter = new ReturnEmptyBottlesAdapter(this, item_list);
            rvItems.setAdapter(customerCouponSalesAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
            tvActivityTitle.setText(R.string.Return_Empty_Bottles);
            Intent intent = getIntent();
            loadInHomeIntentParcelable = intent.getParcelableExtra("data");
            if (loadInHomeIntentParcelable != null) {
                couponName = loadInHomeIntentParcelable.getTransactionId();
                count = loadInHomeIntentParcelable.getDate();
                tvCouponName.setText(couponName);
                // tvCouponCount.setText(count);
            } else {
                Log.e("CouponCollection", "LoadInHomeIntentParcelable is null");
            }
            tvCouponCount.setText(CouponSecurityHeaderTableAdapter.getTotCurrRBStockCount(customer_id));
            tvCurrentRbStockValue.setText(CouponSecurityHeaderTableAdapter.getRBStockValue(customer_id));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvCouponName = findViewById(R.id.tv_coupon_name);
            tvCouponCount = findViewById(R.id.tv_coupon_count);
            tvNoData = findViewById(R.id.tv_nodata_loadin_details);
            btnDone = findViewById(R.id.btn_confirm_loadin_details);
            tvCollectedQty = findViewById(R.id.coll_qty);
            tvCurrentRbStockValue = findViewById(R.id.tv_rbStock_value);
            rlTitle = albView.findViewById(R.id.rl_title);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
            languageManager = new LanguageManager(this);

            progressBar = new ProgressBar(this);
            if (logFile == null)
                logFile = new LogFile(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void PlusMinus(int pos, String id, String value) {
        try {

            updatePicQty();
            int itemExist = ReturnEmptyBottleTemTableAdapter.IsItemExistsInDb(id);

            if (itemExist > 0) {
                ReturnEmptyBottleTemTableAdapter.insertAllDetail(id, value);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    public void updatePicQty() {
        try {
            int total = 0;
            for (int i = 0; i < item_list.size(); i++) {
                total = total + Integer.parseInt(item_list.get(i).getQty());

            }
            tvCollectedQty.setText(String.valueOf(total));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void getInsertion() {
        String cseId = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            TransactionNumber = "RE"+"-"+ DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);

            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.CouponReturnEmptyBottlesPHP)
                    .setKeys(Constants.CouponReturnEmptyBottlesRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id,LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId(),cseId,getItemDetail(),LoginSharedPref.getRotCompanyCode(),TransactionNumber})
                    .setTag(CouponReturnEmptyBottlesTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "", null);
        }
    }
    private String getItemDetail() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < item_list.size(); i++) {
            if (!item_list.get(i).getQty().equals("0")) {

                obj = new JSONObject();
                try {

                    obj.put("itmID", item_list.get(i).getPrd_ID());
                    obj.put("Qty", item_list.get(i).getQty());
                    obj.put("prd_SecurityDepositAmount", item_list.get(i).getDepositValue());
                    obj.put("inv_ID", item_list.get(i).getCes_Inv_ID());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }
    public void saveToDB(){
        try {
            for (int i = 0; i < item_list.size(); i++) {

                if (!item_list.get(i).getQty().equals("0")) {
                    //     ReturnEmptyBottleStockTableAdapter.insertReturnBottleStock(item_list.get(i).getPrd_ID(), item_list.get(i).getPrd_Name(),item_list.get(i).getPrdCode(), item_list.get(i).getQty());
                    ReturnEmptyBottleLoadTransfer.insertReturnBottleStock(item_list.get(i).getPrd_ID(), item_list.get(i).getPrd_Name(), item_list.get(i).getPrdCode(), item_list.get(i).getQty());
                    int rbQty = Integer.parseInt(item_list.get(i).getRbCount());
                    int rtnQty = Integer.parseInt(item_list.get(i).getQty());
                    int netQty = rbQty - rtnQty;
                    RBCouponCountTableAdapter.update_Total_qty(item_list.get(i).getPrd_ID(), customer_id, String.valueOf(netQty));
                }


            }
//        String header = "RE"+"-"+ DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
            String createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);

            CustomerCouponDatamodel model = new CustomerCouponDatamodel();
            model.setRetTransNumber(TransactionNumber);
            model.setCusId(customer_id);
            model.setTransactionId(transaction_id);
            model.setDate(createdDate);

            int pkey = ReturnEmptyBottleHeaderTableAdapter.insertAllHeaderData(model);
            if (pkey > 0) {
                ArrayList<CustomerCouponDatamodel> Dmodel = new ArrayList<>();
                for (int i = 0; i < item_list.size(); i++) {
                    CustomerCouponDatamodel list = new CustomerCouponDatamodel();
                    list.setHeaderId(String.valueOf(pkey));
                    list.setCusId(customer_id);
                    list.setPrd_ID(item_list.get(i).getPrd_ID());
                    list.setPrdCode(item_list.get(i).getPrdCode());
                    list.setPrd_Name(item_list.get(i).getPrd_Name());
                    list.setQty(item_list.get(i).getQty());
                    Dmodel.add(list);
                }
                ReturnEmptyBottleDetailTableAdapter.insertAllDetailsData(Dmodel);


            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("confirm")) {

                getInsertion();
                for (int i = 0; i < item_list.size(); i++) {

                    if (!item_list.get(i).getQty().equals("0")) {
                        // ReturnEmptyBottleStockTableAdapter.deleteCusMapHeader();
                        ReturnEmptyBottleStockTableAdapter.insertReturnBottleStock(item_list.get(i).getPrd_ID(), item_list.get(i).getPrd_Name(), item_list.get(i).getPrdCode(), item_list.get(i).getQty(), item_list.get(i).getRbCount());
                        int rbQty = Integer.parseInt(item_list.get(i).getRbCount());
                        int rtnQty = Integer.parseInt(item_list.get(i).getQty());
                        int netQty = rbQty - rtnQty;
                        RBCouponCountTableAdapter.update_Total_qty(item_list.get(i).getPrd_ID(), customer_id, String.valueOf(netQty));

                    }
                }
            }
        }
        catch (Exception ex) {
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
        try {
            if (String.valueOf(tag).equals(CouponReturnEmptyBottlesTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }

                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                } else {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.CouponReturnEmptyBottlesJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        try {
                            if (res[0][1].contains("Success")) {
                                saveToDB();
                                Toast.makeText(ReturnEmptyBottlesActivity.this, getResources().getString(R.string.successfully_updated), Toast.LENGTH_SHORT).show();
                                finish();

                            } else {
                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                            }
                        } catch (Exception e) {
                            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.CouponReturnEmptyBottlesPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                }
            } else if (String.valueOf(tag).equals(GetCouponSecurityHeaderTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    CouponSecurityHeaderTableAdapter.deleteCustomerData();

                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CouponSecurityHeaderTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            } else if (String.valueOf(tag).equals(GetCouponSecurityDetailsTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    CouponSecurityDetailTableAdapter.deleteCustomerData();

                } else {
                    CouponSecurityDetailTableAdapter.deleteCustomerData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CouponSecurityDetailTableAdapter.insertData(String.valueOf(resultArray));
                        GetReturnItemDetails();
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }

            }


            tvCouponCount.setText(CouponSecurityHeaderTableAdapter.getTotCurrRBStockCount(customer_id));
            tvCurrentRbStockValue.setText(CouponSecurityHeaderTableAdapter.getRBStockValue(customer_id));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case CouponReturnEmptyBottlesTag:
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", "");
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.CouponReturnEmptyBottlesPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                break;
        }
    }
}