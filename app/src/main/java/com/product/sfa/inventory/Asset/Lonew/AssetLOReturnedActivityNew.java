package com.product.sfa.inventory.Asset.Lonew;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetAssetLoadOutDataTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetAssetLoadOutStatusTag;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLOReturnedAdapter;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLoadOutArrayList;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLoadOutFragment;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

public class AssetLOReturnedActivityNew extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners, AssetLoadOutFragmentNew.OnAssetLoadInActionListener {
    private ArrayList<AssetLoadOutArrayList> customer_list = new ArrayList<>();
    private AssetLOReturnedAdapterNew loadoutAdapter;
    private RecyclerView rvCustomer;

    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle,tvNoData,tv_completedcount,tv_pendingcount,tv_total_label;
    TextView tvtotal;
    EditText etSearch;
    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    View albView;
    SwipeRefreshLayout loadInSwipeRefresh;
    private LogFile logFile;
    LanguageManager languageManager;

    String[] ItemCode = {"40047977","40047977","40047977","40047977"};
    String[] ItemName = {"Two door cooler","Two door cooler","Two door cooler","Two door cooler"};
    String[] LQty = {"A2002","A2003","A20022","A20028"};
    String[] HQty = {"JW Marriot Marquis Hotel","JW Marriot Marquis Hotel","JW Marriot Marquis Hotel","JW Marriot Marquis Hotel"};
    String[] Reason = {"Customer rejected","Customer rejected","Customer rejected","Customer rejected"};



    @Override
    protected void onCreate(Bundle savedInstanceState) {
//        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asset_load_out_returned_new);
        cast();
        listeners();
        initValuesToViews();
        initCustomerRecyclerView();
        getCountData();
        //getCustomerData();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());}
//        }
//
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
    }

    private void getCountData() {
//        try{

            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + ConstantsNew.GetAssetLoadOutStatusPHP)
                        .setTag(GetAssetLoadOutStatusTag)
                        .setListener(this)
                        .setKeys(ConstantsNew.GetAssetLoadOutStatusKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),"RTN"})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.UserListTag, null);
            }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
    }

    private void cast() {
//        try
//        {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search);
        etSearch = findViewById(R.id.tv_search);
        ivClear = findViewById(R.id.iv_clear);
        tvNoData = findViewById(R.id.tv_nodata_loadin_home);
        rl_title = albView.findViewById(R.id.rl_title);
        tv_completedcount = findViewById(R.id.tv_completed_count);
        tv_pendingcount = findViewById(R.id.tv_pending_count);
        tv_total_label = findViewById(R.id.tv_total_label);
        tvtotal = findViewById(R.id.tv_total_count);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.const_customer_selection_parent));
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
    }
    @Override
    public void onBackPressed() {
        finish();
    }


    @Override
    protected void onResume() {
        super.onResume();

        callLoadInDataPhp();
        getCountData();
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getString(R.string.Load_outReturn));
        tv_total_label.setText(getResources().getString(R.string.assetloret));
    }


    private void initCustomerRecyclerView() {
        rvCustomer = findViewById(R.id.rv_customers);
        setCustomerLayoutManager();
        loadoutAdapter = new AssetLOReturnedAdapterNew(this, customer_list,getSupportFragmentManager(),this);
        rvCustomer.setAdapter(loadoutAdapter);
    }


    private void setCustomerLayoutManager() {
        rvCustomer.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );


    }

    private void clearData() {
        customer_list.clear();
        loadoutAdapter.notifyDataSetChanged();
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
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
                    loadoutAdapter.updateList(filter(editable.toString().toLowerCase()));
                } else {
                    loadoutAdapter.updateList(customer_list);
                    ivClear.setVisibility(View.INVISIBLE);

                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });

    }

    public ArrayList<AssetLoadOutArrayList> filter(String searchKey) {
        ArrayList<AssetLoadOutArrayList> list = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            AssetLoadOutArrayList model = customer_list.get(i);
            //if (model.getDisPatchRefId().toLowerCase().contains(searchKey) || model.getOrderID().toLowerCase().contains(searchKey)) {
            if ( model.getAst_Code().toLowerCase().contains(searchKey)||model.getAst_Name().toLowerCase().contains(searchKey)||model.getAtm_SerialNo().toLowerCase().contains(searchKey)) {

                list.add(model);
            }
        }
        return list;
    }


    private void callLoadInDataPhp(){
//        try{

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetAssetLoadOutDataPHP)
                    .setTag(GetAssetLoadOutDataTag)
                    .setListener(this)
                    .setKeys(Constants.GetAssetLoadOutDataKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),"RTN"})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.UserListTag, null);
        }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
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

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values,
                                             Object tag, Object supplementary, String url) {
//        try {

            if (GetAssetLoadOutDataTag.equals(String.valueOf(tag))) {

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    customer_list.clear();
                    loadoutAdapter.notifyDataSetChanged();
                    tvNoData.setVisibility(View.VISIBLE);

                } else {

                    tvNoData.setVisibility(View.GONE);

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    String res[][] = CustomVolleyRequest.returnResponse(
                            response,
                            Constants.GetAssetLoadOutDataJson,
                            Constants.JSON_ARRAY_RESULT
                    );

                    if (res.length > 0) {
                        customer_list.clear();

                        for (int i = 0; i < res.length; i++) {

                            AssetLoadOutArrayList model = new AssetLoadOutArrayList();

                            model.setAdh_DispatchNo(res[i][0]);

                            if (languageManager.getLang().equals("en")) {
                                model.setCus_Name(res[i][3]);
                                model.setAst_Name(res[i][15]);
                            } else {
                                model.setCus_Name(res[i][20]);
                                model.setAst_Name(res[i][21]);
                            }

                            model.setAdh_ID(res[i][1]);
                            model.setAdh_ast_ID(res[i][2]);
                            model.setAdh_udp_ID(res[i][4]);
                            model.setAdh_rot_ID(res[i][5]);
                            model.setAdh_DispatchDate(res[i][6]);
                            model.setAdh_Remarks(res[i][7]);
                            model.setStatus(res[i][8]);
                            model.setAdh_cus_ID(res[i][9]);
                            model.setAdh_Signature(res[i][10]);
                            model.setDsp_IsRotChanged(res[i][11]);
                            model.setAdh_LOStatus(res[i][12]);
                            model.setCus_Code(res[i][13]);
                            model.setAst_Code(res[i][14]);
                            model.setAah_SerialNumber(res[i][17]);
                            model.setAtm_ID(res[i][18]);
                            model.setAtm_SerialNo(res[i][19]);

                            customer_list.add(model);
                        }

                        loadoutAdapter.notifyDataSetChanged();
                    }
                }
            }
            if (GetAssetLoadOutStatusTag.equals(String.valueOf(tag))) {

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }



                } else {


                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    String res[][] = CustomVolleyRequest.returnResponse(
                            response,
                            ConstantsNew.GetAssetLoadOutStatusJson,
                            Constants.JSON_ARRAY_RESULT
                    );

                    if (res.length > 0) {
                        for (int i = 0; i < res.length; i++) {
                            int completed = Integer.parseInt(res[i][0]);
                            int pending = Integer.parseInt(res[i][1]);

                            int total = completed + pending;

                            tv_completedcount.setText(res[i][0]);
                            tv_pendingcount.setText(res[i][1]);
                            tvtotal.setText(String.valueOf(total));
                        }
                    }
                }}
//            }}catch (Exception ex) {
//            ex.printStackTrace();
//
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() +
//                    " (Line " + element.getLineNumber() + ")";
//
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//
//            showAlertDialog(
//                    getResources().getString(R.string.alert),
//                    fullMessage,
//                    getResources().getString(R.string.ok),
//                    "", "", ""
//            );
//        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
    @Override
    public void onAssetLoadInActionCompleted() {
        callLoadInDataPhp();
        getCountData();
    }

}