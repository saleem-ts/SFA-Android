package com.product.sfa.actionhistory.ahCouponRedeem;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.salesjob.AHSalesJobListener;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragment;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragmentNew;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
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
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.InventoryHeaderDataModel;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookSalesLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailCouponTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderCouponTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.StockDataModel;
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
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedHeaderKeys;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedHeaderPhp;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedHeaderTag;
import static com.product.sfa.utils.volley.Constants.InsAHVoidDataKeys;
import static com.product.sfa.utils.volley.Constants.InsAHVoidPHP;
import static com.product.sfa.utils.volley.Constants.InsAHVoidTag;
import static com.product.sfa.utils.volley.Constants.InsVanStockTag;
import static com.product.sfa.utils.volley.ConstantsNew.voidCouponReqKeys;
import static com.product.sfa.utils.volley.ConstantsNew.voidCouponTag;

public class CouponRedeemAhHeaderActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack, AHSalesJobListener, VoidListener {
    private String customer_id, transaction_id;
    private RecyclerView rvRedeemCouponList;
    ImageView ivBack;
    TextView tvActivityTitle,tvRedeemCouponCount;
    RelativeLayout rl_title, relAddNew,rlBack;
    View albView;
    LanguageManager languageManager;
    ProgressBar progressBar;
    RecyclerView.LayoutManager layoutManager;
    private LogFile logFile;
    private ArrayList<CouponRedeemDataModel> coupon_collection_list = new ArrayList<>();
    private CouponRedeemAHAdapter RedeemCouponAdapter;
    Animation fadeInAnimation;
    String frompage;
    int indexValue;
    private ArrayList<SalesDetailDataModel> item_list = new ArrayList<>();
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    String salno="",VoidID = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try{
            setContentView(R.layout.activity_coupon_redeem_ah_header);
            BookCustomerDetailsTableAdapter.init(this);
            BookLeafCustomerDetailsTableAdapter.init(this);
            BookSalesCustomerDetailsTableAdapter.init(this);
            BookSalesLeafCustomerDetailsTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            InvoiceDetailCouponTableAdapter.init(this);
            InvoiceHeaderCouponTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            StockTableAdapter.init(this);

            getIntentValue();
            cast();
            initValuesToViews();
            initRedeemCouponRecyclerView();
            getCouponData();
            listeners();
        }
        catch (Exception ex) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(ex), "OK", "", "","");
        }
    }

    private void getCouponData() {
        try{
            if(frompage.equals("ah"))
            {
                getcouponredeem();

            }else
            {
                getItemData();
            }
        }
        catch (Exception ex) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(ex), "OK", "", "","");
        }
    }
    private void getIntentValue() {
        if (getIntent().hasExtra("transaction_id")) {

            transaction_id = getIntent().getStringExtra("transaction_id");
            customer_id = getIntent().getStringExtra("customer_id");
            frompage = getIntent().getStringExtra("fromPage");

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }
    private void getcouponredeem() {
        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + AHSelCouponRedeemedHeaderPhp)
                    .setListener(this)
                    .setKeys(AHSelCouponRedeemedHeaderKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),customer_id,cseID})
                    .setTag(AHSelCouponRedeemedHeaderTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    private void getItemData() {
        String cseId ="";


        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + AHSelCouponRedeemedHeaderPhp)
                    .setListener(this)
                    .setKeys(AHSelCouponRedeemedHeaderKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),"",""})
                    .setTag(AHSelCouponRedeemedHeaderTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }

    private void cast() {
        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
        tvRedeemCouponCount = findViewById(R.id.tv_redeem_coupon_sales_job_home);
        rvRedeemCouponList = findViewById(R.id.rv_redeem_coupon_list_home);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Redeem_Coupons));

    }
    private void initRedeemCouponRecyclerView() {
        setCustomerLayoutManager();
        RedeemCouponAdapter = new CouponRedeemAHAdapter(this,coupon_collection_list,frompage,customer_id);
        rvRedeemCouponList.setAdapter(RedeemCouponAdapter);
    }
    private void setCustomerLayoutManager() {
        rvRedeemCouponList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });}

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("delete")) {
            String cusEnforce = CustomerTableAdapter.getCusEnforcVoid(coupon_collection_list.get(Integer.parseInt((String) supplementaryValues)).getCusId());

            if (cusEnforce.equals("Y")) {
                if(LoginSharedPref.getrot_OverrideOnline().equals("Y")){
                    sendahvoidApprovalPhp(Integer.parseInt((String) supplementaryValues));
                }else {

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

                }else {
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }
            }
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void sendahvoidApprovalPhp(int indx) {


        salno = coupon_collection_list.get(indx).getInvoiceID();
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
                    .setValues(new String[]{coupon_collection_list.get(indx).getInvoiceID(),StartEndDayProcessSharedPref.getUdpId(),"CP",LoginSharedPref.getUsrId(),customer_id,LoginSharedPref.getRotCompanyCode()})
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
                .setUrl(URLNEW + ConstantsNew.voidCouponPHP)
                .setKeys(voidCouponReqKeys)
                .setValues(new String[]{
                        coupon_collection_list.get(pos).getInvoiceID(),
                        StartEndDayProcessSharedPref.getUdpId(),
                        LoginSharedPref.getUsrId(),"Online","App",LoginSharedPref.getRotCompanyCode()
                })
                .setTag(voidCouponTag)
                .setListener(this)
                .setSupplementary(pos)
                .start();
    }
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        if (tag == AHSelCouponRedeemedHeaderTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
//                    tvNodata.setVisibility(View.VISIBLE);
            } else {
                try {
//                        tvNodata.setVisibility(View.GONE);
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    coupon_collection_list.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponRedeemedHeaderJson, Constants.JSON_ARRAY_RESULT);

                    for (int i = 0; i < res.length; i++) {
                        CouponRedeemDataModel model = new CouponRedeemDataModel();
                        model.setInvoiceID(res[i][0]);
                        model.setCurrentSecurityDeposit(res[i][1]);
                        model.setCreatedDate(res[i][2]);
                        model.setLeafCount(res[i][3]);
                        model.setCpmName(res[i][4]);
                        model.setVoidFlag(res[i][5]);
                        model.setCusId(res[i][6]);

                        coupon_collection_list.add(model);
                    }
                    RedeemCouponAdapter.notifyDataSetChanged();
//                        tvcount.setText(String.valueOf(expiryAlertDataModels.size()));
                    progressBar.dismiss();
                } catch (Exception e) {
                    e.printStackTrace();

                }

            }
        }
        else if (tag == voidCouponTag) {
            int sup = (int) supplementary;
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                showAlertDialog(getResources().getString(R.string.alert), response,
                        getResources().getString(R.string.ok), "", "", "");
            } else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.voidCouponJson,
                            Constants.JSON_ARRAY_RESULT);

                    if (Integer.parseInt(res[0][0]) > 0) {
                        int pkey = InvoiceHeaderCouponTableAdapter.getPrimaryKeyBySalesNumber(coupon_collection_list.get(sup).getInvoiceID());
                        item_list.clear();
                        item_list = InvoiceDetailCouponTableAdapter.getSalesDetails(String.valueOf(pkey));
                        for (int i = 0; i < item_list.size(); i++) {
                            int qty = 0;
                            qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                            qty = -qty;
                            StockTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);

                            ArrayList<SerialLeafArrayList> dataSerialLeaf = new ArrayList<>();
                            dataSerialLeaf = BookSalesLeafCustomerDetailsTableAdapter.getAllBatchUploadData(String.valueOf(pkey));
                            BookLeafCustomerDetailsTableAdapter.insertAllSerialLeaf(dataSerialLeaf, transaction_id);

                            ArrayList<SerialArrayList> dataSerial = new ArrayList<>();
                            InventoryHeaderDataModel chmodel = new InventoryHeaderDataModel();

                            dataSerial = BookSalesCustomerDetailsTableAdapter.getCouponBookData(String.valueOf(pkey));
                            for (int j = 0; j < dataSerialLeaf.size(); j++) {
                                int bookCount = BookCustomerDetailsTableAdapter.getBookCount(dataSerialLeaf.get(j).getCbl_Cpb_ID());
                                if(bookCount <= 0){
                                    BookCustomerDetailsTableAdapter.insertAllSerialBook(dataSerial,transaction_id);
                                }
                            }

                        }
                        InvoiceHeaderCouponTableAdapter.updatevoidflagAH(pkey);

//                            coupon_collection_list.get(sup).setVoidFlag("Y");

                        insertVanStockPhp(sup);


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
                        logFile.generateHeadLineLog(ConstantsNew.voidCouponPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }

            }
        }else if (tag == InsVanStockTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadInTag, null);
            } else {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsVanStockJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (res[0][1].contains("Success")) {
                        int sup = (int) supplementary;
//                            RedeemCouponAdapter.notifyItemChanged(sup);

                        getcouponredeem();
                    } else {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                    }
                }
            }
        }
        else if(tag ==  InsAHVoidTag){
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
//                        AHvoidApprovalFragment newDialogFragment = new AHvoidApprovalFragment();
                        AHvoidApprovalFragmentNew newDialogFragment = new AHvoidApprovalFragmentNew();
                        Bundle bundle1 = new Bundle();
                        bundle1.putString("cusId",customer_id);
                        bundle1.putString("TrnNumber",salno);
                        bundle1.putString("index",String.valueOf(sup));
                        newDialogFragment.setArguments(bundle1);
                        FragmentTransaction transaction =this.getSupportFragmentManager().beginTransaction();
                        newDialogFragment.show(transaction, "New_Dialog_Fragment");

                    } else {
                        showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                    }
                }
            }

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

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (tag == voidCouponTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok), "", "", "");
        }
        else if(tag == InsVanStockTag){
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok), "", "", "");
        }
        else if(tag == InsAHVoidTag){
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok), "", "", "");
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

    public void insertVanStockPhp(int pos) {
        progressBar.setCancelable(false);
        progressBar.show();
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.InsVanStockPHP)
                .setTag(InsVanStockTag)
                .setKeys(Constants.InsVanStockRequestKeys)
                .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getVanStockItemsJson(), LoginSharedPref.getRouteId(), getString(R.string.datakey),getVanStockBatchJson(),LoginSharedPref.getRotCompanyCode()})
                .setListener(this)
                .setLogfile(true)
                .setSupplementary(pos)
                .start();

    }
    private String getVanStockItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
//        ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
//        vanStock_list = StockTableAdapter.getAllItemsGRBR();
        vanStock_list = StockTableAdapter.getAllItemsGRBR();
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

    @Override
    public void callVoidPhpNew(int pos, String key, String pass) {
        progressBar.setCancelable(false);
        progressBar.show();
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + ConstantsNew.voidCouponPHP)
                .setKeys(voidCouponReqKeys)
                .setValues(new String[]{
                        coupon_collection_list.get(pos).getInvoiceID(),
                        StartEndDayProcessSharedPref.getUdpId(),
                        LoginSharedPref.getUsrId(),"Online","App",LoginSharedPref.getRotCompanyCode()
                })
                .setTag(voidCouponTag)
                .setListener(this)
                .setSupplementary(pos)
                .start();
    }

    @Override
    public void callback(String salno, String index) {
        int sup=Integer.parseInt(index);
        int pkey = InvoiceHeaderCouponTableAdapter.getPrimaryKeyBySalesNumber(coupon_collection_list.get(sup).getInvoiceID());

        item_list.clear();
        item_list = InvoiceDetailCouponTableAdapter.getSalesDetails(String.valueOf(pkey));
        for (int i = 0; i < item_list.size(); i++) {
            int qty = 0;
            qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
            qty = -qty;
            StockTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);

            ArrayList<SerialLeafArrayList> dataSerialLeaf = new ArrayList<>();
            dataSerialLeaf = BookSalesLeafCustomerDetailsTableAdapter.getAllBatchUploadData(String.valueOf(pkey));
            BookLeafCustomerDetailsTableAdapter.insertAllSerialLeaf(dataSerialLeaf, transaction_id);

            ArrayList<SerialArrayList> dataSerial = new ArrayList<>();
            InventoryHeaderDataModel chmodel = new InventoryHeaderDataModel();

            dataSerial = BookSalesCustomerDetailsTableAdapter.getCouponBookData(String.valueOf(pkey));
            for (int j = 0; j < dataSerialLeaf.size(); j++) {
                int bookCount = BookCustomerDetailsTableAdapter.getBookCount(dataSerialLeaf.get(j).getCbl_Cpb_ID());
                if(bookCount <= 0){
                    BookCustomerDetailsTableAdapter.insertAllSerialBook(dataSerial,transaction_id);
                }
            }

        }
        InvoiceHeaderCouponTableAdapter.updatevoidflagAH(pkey);

//        coupon_collection_list.get(sup).setVoidFlag("Y");

        insertVanStockPhp(sup);
    }
}