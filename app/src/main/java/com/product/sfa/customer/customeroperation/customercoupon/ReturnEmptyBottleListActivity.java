package com.product.sfa.customer.customeroperation.customercoupon;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.salesjob.AHSalesJobListener;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragment;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragmentNew;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidListener;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.InventoryHeaderDataModel;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailCouponTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderCouponTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashSet;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsAHVoidDataKeys;
import static com.product.sfa.utils.volley.Constants.InsAHVoidPHP;
import static com.product.sfa.utils.volley.Constants.InsAHVoidTag;
import static com.product.sfa.utils.volley.Constants.InsVanStockTag;
import static com.product.sfa.utils.volley.ConstantsNew.voidCouponReqKeys;
import static com.product.sfa.utils.volley.ConstantsNew.voidCouponTag;
import static com.product.sfa.utils.volley.ConstantsNew.voidRetEmptyCouponReqKeys;
import static com.product.sfa.utils.volley.ConstantsNew.voidRetEmptyCouponTag;

public class ReturnEmptyBottleListActivity extends AppCompact implements  CustomAlertDialog.OnAlertButtonClickListeners, AHSalesJobListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack, VoidListener {
    private RecyclerView rvReturnBottleList;
    ImageView ivBack;
    TextView tvActivityTitle,tvReturnBottleCount;
    RelativeLayout rl_title, relAddNew,rlBack;
    View albView;
    private String customer_id,transaction_id;
    LanguageManager languageManager;
    ProgressBar progressBar;
    RecyclerView.LayoutManager layoutManager;
    private ArrayList<CustomerCouponDatamodel> coupon_collection_list = new ArrayList<>();
    private com.product.sfa.customer.customeroperation.customercoupon.ReturnEmptyBottleListAdapter ReturnBottleAdapter;
    Animation fadeInAnimation;
    private LogFile logFile;
    int indexValue;
    String salno="",VoidID = "";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            ReturnEmptyBottleHeaderTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_return_empty_bottle_list);
            getIntentValue();
            cast();
            initReturnBottleRecyclerView();
            listeners();
            initValuesToViews();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    protected void onResume() {
        try {
            super.onResume();
            getReturnBottlesData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
    private void cast() {
        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
        tvReturnBottleCount = findViewById(R.id.tv_return_bottle_sales_job_home);
        rvReturnBottleList = findViewById(R.id.rv_return_bottle_list_home);
        relAddNew = findViewById(R.id.rl_add_new_return_bottle_home);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.Return_Empty_Bottles);

    }
    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
//                if (languageManager.getLang().equals("en")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit", null);
//                } else {
//                    showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit), getResources().getString(R.string.no), getResources().getString(R.string.yes), "ExitA", null);
//                }
            });
            relAddNew.setOnClickListener(v -> {
                relAddNew.startAnimation(fadeInAnimation);
                Intent intent = new Intent(ReturnEmptyBottleListActivity.this, ReturnEmptyBottlesActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void getReturnBottlesData() {
        try {
            coupon_collection_list.clear();
            ArrayList<CustomerCouponDatamodel> itemlist = new ArrayList<>();
            itemlist = ReturnEmptyBottleHeaderTableAdapter.getAllHeaderDataByID(customer_id, transaction_id);
            for (int i = 0; i < itemlist.size(); i++) {
                CustomerCouponDatamodel model = new CustomerCouponDatamodel();
                model.setRetTransNumber(itemlist.get(i).getRetTransNumber());
                model.setDate(itemlist.get(i).getDate());
                model.setHeaderId(itemlist.get(i).getHeaderId());
                model.setVoidFlag(itemlist.get(i).getVoidFlag());
                coupon_collection_list.add(model);
            }
            tvReturnBottleCount.setText(String.valueOf(itemlist.size()));
            ReturnBottleAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void initReturnBottleRecyclerView() {
        try {
            setCustomerLayoutManager();

            ReturnBottleAdapter = new ReturnEmptyBottleListAdapter(this, coupon_collection_list, customer_id);
            rvReturnBottleList.setAdapter(ReturnBottleAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void setCustomerLayoutManager() {
        rvReturnBottleList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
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
        try {
            if (String.valueOf(tag).equals("Exit")) {
                finish();
            } else if (String.valueOf(tag).equals("delete")) {
                String cusEnforce = CustomerTableAdapter.getCusEnforcVoid(customer_id);

                if (cusEnforce.equals("Y")) {
                    if (LoginSharedPref.getrot_OverrideOnline().equals("Y")) {
                        sendahvoidApprovalPhp(Integer.parseInt((String) supplementaryValues));
                    } else {

                        VoidDialogFragment voidDialog = new VoidDialogFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("customer_id", customer_id);
                        bundle.putString("feature_name", "Void");
                        bundle.putString("index", (String) supplementaryValues);
                        voidDialog.setArguments(bundle);
                        voidDialog.show(getSupportFragmentManager(), "Void");
                        return;
                    }
                    //return;

                } else {

                    CheckNetworkStatus status = new CheckNetworkStatus(this);
                    if (status.isConnected() != null) {
                        callVoidPhp(Integer.parseInt((String) supplementaryValues));

                    } else {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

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
        if (String.valueOf(tag).equals("ExitA")) {
            finish();
        }

    }

    @Override
    public void viewPDFInvoice(int pos, String invNo, String viewPDFInvoice) {

    }

    @Override
    public void delete(int pos) {
        indexValue = pos;

        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
                getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete",String.valueOf(indexValue));
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == voidRetEmptyCouponTag) {
                int sup = (int) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.alert), response,
                            getResources().getString(R.string.ok), "", "", "");
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.voidRetEmptyCouponJson,
                                Constants.JSON_ARRAY_RESULT);

                        if (Integer.parseInt(res[0][0]) > 0) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            ReturnEmptyBottleHeaderTableAdapter.updatevoidflagAH(coupon_collection_list.get(sup).getRetTransNumber());


                            coupon_collection_list.get(sup).setVoidFlag("1");
                            ReturnBottleAdapter.notifyItemChanged(sup);

                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            showAlertDialog(res[0][1], res[0][2],
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    } catch (Exception e) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(ConstantsNew.voidRetEmptyCouponPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            } else if (tag == InsAHVoidTag) {
                int sup = (int) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsAHVoidTag, null);
                } else {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsAHVoidJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            //int sup = (int) supplementary;
                            //invoiceListAdapter.notifyItemChanged(sup);
//                            AHvoidApprovalFragment newDialogFragment = new AHvoidApprovalFragment();
                            AHvoidApprovalFragmentNew newDialogFragment = new AHvoidApprovalFragmentNew();
                            Bundle bundle1 = new Bundle();
                            bundle1.putString("cusId", customer_id);
                            bundle1.putString("TrnNumber", salno);
                            bundle1.putString("index", String.valueOf(sup));
                            newDialogFragment.setArguments(bundle1);
                            FragmentTransaction transaction = this.getSupportFragmentManager().beginTransaction();
                            newDialogFragment.show(transaction, "New_Dialog_Fragment");

                        } else {
                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                        }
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
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (tag == voidRetEmptyCouponTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok), "", "", "");
        }

        else if(tag == InsAHVoidTag){
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void sendahvoidApprovalPhp(int indx) {


        salno = coupon_collection_list.get(indx).getRetTransNumber();
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + InsAHVoidPHP)
                    .setTag(InsAHVoidTag)
                    .setKeys(InsAHVoidDataKeys)
                    .setValues(new String[]{coupon_collection_list.get(indx).getRetTransNumber(),StartEndDayProcessSharedPref.getUdpId(),"RB",LoginSharedPref.getUsrId(),customer_id,LoginSharedPref.getRotCompanyCode()})
                    .setListener(this)
                    .setLogfile(true)
                    .setSupplementary(indx)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", InsAHVoidTag,"");
        }
    }
    public void callVoidPhp(int pos) {
        progressBar.setCancelable(false);
        progressBar.show();
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + ConstantsNew.voidRetEmptyCouponPHP)
                .setKeys(voidRetEmptyCouponReqKeys)
                .setValues(new String[]{
                        coupon_collection_list.get(pos).getRetTransNumber(),
                        StartEndDayProcessSharedPref.getUdpId(),
                        LoginSharedPref.getUsrId(),"Online","App",LoginSharedPref.getRotCompanyCode()
                })
                .setTag(voidRetEmptyCouponTag)
                .setListener(this)
                .setLogfile(true)
                .setSupplementary(pos)
                .start();
    }
    @Override
    public void callVoidPhpNew(int pos, String key, String pass) {
        progressBar.setCancelable(false);
        progressBar.show();
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + ConstantsNew.voidRetEmptyCouponPHP)
                .setKeys(voidRetEmptyCouponReqKeys)
                .setValues(new String[]{
                        coupon_collection_list.get(pos).getRetTransNumber(),
                        StartEndDayProcessSharedPref.getUdpId(),
                        LoginSharedPref.getUsrId(),"Online","App",LoginSharedPref.getRotCompanyCode()
                })
                .setTag(voidRetEmptyCouponTag)
                .setListener(this)
                .setLogfile(true)
                .setSupplementary(pos)
                .start();
    }

    @Override
    public void callback(String salno, String index) {
        try {
            int sup = Integer.parseInt(index);

            ReturnEmptyBottleHeaderTableAdapter.updatevoidflagAH(coupon_collection_list.get(sup).getRetTransNumber());


            coupon_collection_list.get(sup).setVoidFlag("1");
            ReturnBottleAdapter.notifyItemChanged(sup);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
}