package com.product.sfa.lmd.Inventory.loadin.loadinDetail;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.view.Gravity;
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
import android.widget.Toast;

import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.customer.customeroperation.NoTransactionReasonFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.loadindetails.LoadInConfirmFragment;
import com.product.sfa.inventory.loadin.loadindetails.LoadInConfirmFragmentListener;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsArrayList;
import com.product.sfa.inventory.loadin.loadindetails.LoadInHomeIntentParcelable;
import com.product.sfa.inventory.loadin.loadindetails.LoadInSerialTableAdapter;
import com.product.sfa.inventory.loadin.loadindetails.StockSerialTableAdapter;
import com.product.sfa.lmd.Inventory.loadin.LoadInDetailsLMDListener;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.DeliverySerialTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;

import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempLoadInDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerSequenceTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;

import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerSequenceDataModel;
import com.product.sfa.utils.sqlite.model.DeliveryDetailsDataModel;
import com.product.sfa.utils.sqlite.model.DeliveryHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.CustomerMasterPHP;
import static com.product.sfa.utils.volley.Constants.CustomerMasterRequestKeys;
import static com.product.sfa.utils.volley.Constants.CustomerMasterTag;
import static com.product.sfa.utils.volley.Constants.SelectRouteItemUOMTag;
import static com.product.sfa.utils.volley.Constants.customerItemPHP;
import static com.product.sfa.utils.volley.Constants.customerItemRequestKeys;
import static com.product.sfa.utils.volley.Constants.customerItemTag;

import static com.product.sfa.utils.volley.Constants.routeCustomerTag;

public class LoadinDetailLmdActivity extends AppCompact implements LoadInConfirmFragmentListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners, LoadInDetailsLMDListener, CustomerStartListener {
    public ProgressBar progressBar;
    ImageView ivBack, ivSearch, ivClear;
    ImageView ivDot, ivFilter;
    Button btnConfirm,btnReject;
    RelativeLayout rlTitle, rlBack;
    EditText etSearch;
    String NeedDownload;
    ProgressBar pbDownload;
    String comment1;
    Bitmap SignImageBitmap;
    TextView tvTransactionId, tvActivityTitle, tvDate, tvTime, tv_cs_phone, tvNoData;
    View albView, albView2;
    Handler handler = new Handler();
    LoadInHomeIntentParcelable loadInHomeIntentParcelable;
    LanguageManager languageManager;
    int fragmentCount = 0;
    LoadInDetailLMDFragment dialogFragment;
    private ArrayList<LoadInDetailsArrayList> item_list = new ArrayList<>();
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    private RecyclerView rvItems;
    private LoadInDetailsLmdAdapter loadInItemsAdapter;
    private LogFile logFile;
    private String transactionId, date,salId,invoiceId, time,dspOrdId, status, status1, dspId,payment_type, emp_ID,loadStatusManualUpdateFlag,cusId,dispatchNo,cusName;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    Animation fadeInAnimation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        TempLoadInDetailTableAdapter.init(this);
        LoadInBatchTableAdapter.init(this);
        LoadHeaderTableAdapter.init(this);
        LoadDetailsTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        StockTableAdapter.init(this);
        FilterTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        CustomerItemsTableAdapter.init(this);
        StockBatchTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        LoadInSerialTableAdapter.init(this);
        StockSerialTableAdapter.init(this);
        DeliveryHeaderTableAdapter.init(this);
        DeliveryDetailTableAdapter.init(this);
        DeliverySerialTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loadin_detail_lmd);
        cast();
        initValuesToViews();
        initCustomerRecyclerView();

        TempLoadInDetailTableAdapter.deleteDetail();
        loadInDetailPhpCall();
        listener();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    @Override
    protected void onResume() {
        super.onResume();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {

            }
        }, 1);
    }


    @Override
    protected void onPause() {
        super.onPause();

    }


    @Override
    public void onBackPressed() {
        if (languageManager.getLang().equals("en")) {
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit", null);
        } else {
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.no), getResources().getString(R.string.yes), "ExitA", null);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        FilterTableAdapter.clearAllFiltersForPage("LoadIn");
    }

    private void setCategorySpinner() {
//        try {
            HashSet<SpinnerDataModel> set2 = new HashSet<>(categoryList);
            ArrayList<SpinnerDataModel> newList2 = new ArrayList<>(set2);
            categoryList.clear();
            categoryList.addAll(newList2);
            SpinnerDataModel dataModel2 = new SpinnerDataModel();
            dataModel2.setId("0");
            dataModel2.setName(getResources().getString(R.string.all_category));
            categoryList.add(0, dataModel2);
            categoryAdapter = new SpinnerAdapter(LoadinDetailLmdActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
//        } catch (Exception e) {
//            showAlertDialog("Alert9", String.valueOf(e), "OK", "", "");
//        }
//        categoryList = new ArrayList<>();
//        ArrayList<CategoryDataModel> cateList = CategoryTableAdapter.getAllCategoryItems();
//        SpinnerDataModel dataModel = new SpinnerDataModel();
//        dataModel.setId("0");
//        dataModel.setName(getResources().getString(R.string.all_category));
//        categoryList.add(dataModel);
//        for (int i = 0; i < cateList.size(); i++) {
//            SpinnerDataModel data = new SpinnerDataModel();
//            data.setId(cateList.get(i).getId());
//            if (languageManager.getLang().equals("en")) {
//                data.setName(cateList.get(i).getName());
//            } else if (languageManager.getLang().equals("ar")) {
//                data.setName(cateList.get(i).getCatArabicName());
//            }
//            categoryList.add(data);
//        }
//
//        categoryAdapter = new SpinnerAdapter(LoadinDetailLmdActivity.this, categoryList);
//        categorySpinner.setAdapter(categoryAdapter);

    }

    private void setsubCatSpinner() {
        HashSet<SpinnerDataModel> set2 = new HashSet<>(subCatList);
        ArrayList<SpinnerDataModel> newList2 = new ArrayList<>(set2);
        subCatList.clear();
        subCatList.addAll(newList2);
        SpinnerDataModel dataModel2 = new SpinnerDataModel();
        dataModel2.setId("0");
        dataModel2.setName(getResources().getString(R.string.all_Subcategory));
        subCatList.add(0, dataModel2);
        subCatAdapter = new SpinnerAdapter(LoadinDetailLmdActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
//        subCatList = new ArrayList<>();
//        ArrayList<SubCategoryDataModel> subCateList = SubCategoryTableAdapter.getAllSubCatWithCatID(categoryList.get(categorySpinner.getSelectedItemPosition()).getId());
//        SpinnerDataModel dataModel = new SpinnerDataModel();
//        dataModel.setId("0");
//        dataModel.setName(getResources().getString(R.string.all_Subcategory));
//        subCatList.add(dataModel);
//        for (int i = 0; i < subCateList.size(); i++) {
//            SpinnerDataModel data = new SpinnerDataModel();
//            data.setId(subCateList.get(i).getId());
//            if (languageManager.getLang().equals("en")) {
//                data.setName(subCateList.get(i).getName());
//            } else if (languageManager.getLang().equals("ar")) {
//                data.setName(subCateList.get(i).getSubArabicName());
//            }
//            subCatList.add(data);
//        }
//
//        subCatAdapter = new SpinnerAdapter(LoadinDetailLmdActivity.this, subCatList);
//        subCatSpinner.setAdapter(subCatAdapter);
    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_customer_selection);
        albView2 = findViewById(R.id.rl_transaction_details);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvTransactionId = findViewById(R.id.tv_transaction_id);
        tvTime = findViewById(R.id.tv_time);
        tvDate = findViewById(R.id.tv_date);
        tvNoData = findViewById(R.id.tv_nodata_loadin_details);
        ivSearch = findViewById(R.id.iv_search_loadin_details);
        etSearch = findViewById(R.id.et_search_loadin_details);
        ivClear = findViewById(R.id.iv_clear_loadin_details);
        btnConfirm = findViewById(R.id.btn_confirm_loadin_details);
        btnReject = findViewById(R.id.btn_reject_loadin_details);
        ivDot = findViewById(R.id.iv_greendot_load_in_details);
        ivFilter = findViewById(R.id.iv_filter_load_in_details);
        rlTitle = albView.findViewById(R.id.rl_title);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        categoryList = new ArrayList<>();
        subCatList = new ArrayList<>();
        pbDownload = new ProgressBar(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);

        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.transaction_selection_loadin_details));
        languageManager = new LanguageManager(this);

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }


    private void initValuesToViews() {

try{
        tvActivityTitle.setText(R.string.load_in);
        Intent intent = getIntent();
        loadInHomeIntentParcelable = intent.getParcelableExtra("data");
        transactionId = loadInHomeIntentParcelable.getTransactionId();
        time = loadInHomeIntentParcelable.getTime();
        date = loadInHomeIntentParcelable.getDate();
        status = loadInHomeIntentParcelable.getStatus();
        dspId = loadInHomeIntentParcelable.getLih_ID();
        emp_ID = loadInHomeIntentParcelable.getEmpID();
        cusId = loadInHomeIntentParcelable.getCusId();
        dispatchNo = loadInHomeIntentParcelable.getDispatchNo();
        cusName = loadInHomeIntentParcelable.getCusName();
        loadStatusManualUpdateFlag = loadInHomeIntentParcelable.getLoadStatusManualUpdateFlag();
        payment_type = loadInHomeIntentParcelable.getPayment_type();
        dspOrdId = loadInHomeIntentParcelable.getDspOrdId();
        salId = loadInHomeIntentParcelable.getSalId();
        invoiceId = loadInHomeIntentParcelable.getInvoiceId();

        tvTransactionId.setText(transactionId);
        tvTime.setText(time);
        tvDate.setText(date);
        if (loadInHomeIntentParcelable.getStatus().equals("D")) {
            btnConfirm.setText(R.string.approve);
            btnConfirm.setVisibility(View.VISIBLE);
            if(LoginSharedPref.getEnableLoadRejection().equals("Y"))
            {
                btnReject.setVisibility(View.VISIBLE);
            }else {
                btnReject.setVisibility(View.INVISIBLE);
            }
        }
        else if (loadInHomeIntentParcelable.getStatus().equals("LD")) {
            btnConfirm.setVisibility(View.GONE);
            btnReject.setVisibility(View.GONE);
        }  else if (loadInHomeIntentParcelable.getStatus().equals("ND")) {
            btnConfirm.setVisibility(View.GONE);
            btnReject.setVisibility(View.GONE);
        }
        else {
            if (loadInHomeIntentParcelable.getLoadStatusManualUpdateFlag().equals("Y")) {
                btnConfirm.setVisibility(View.GONE);
                btnReject.setVisibility(View.GONE);
            } else {
                btnConfirm.setVisibility(View.VISIBLE);
                btnConfirm.setText(R.string.confirm);
                if (LoginSharedPref.getEnableLoadRejection().equals("Y")) {
                    btnReject.setVisibility(View.VISIBLE);
                } else {
                    btnReject.setVisibility(View.INVISIBLE);
                }
            }
        }

} catch (Exception ex) {
    ex.printStackTrace();
    StackTraceElement element = ex.getStackTrace()[0];
    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
    String fullMessage = String.valueOf(ex) + "\n" + location;
    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
}

    }

    /*
    private void setSpinnerCategory() {
        String[] sections = {loadInHomeIntentParcelable.getOtyName()};
        for (int i = 0; i < sections.length; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            categoryList.add(model);
        }
        categoryAdapter = new SpinnerAdapter(LoadInDetailsActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);
    }

     */

//    private void setSpinnerItems() {
//        String[] sections = {"Items", "Shirt", "Trousers", "Neck Tie"};
//        for (int i = 0; i < 4; i++) {
//            SpinnerDataModel model = new SpinnerDataModel();
//            model.setName(sections[i]);
//            model.setId(String.valueOf(i));
//            itemList.add(model);
//        }
//        itemAdapter = new SpinnerAdapter(LoadInDetailsActivity.this, itemList);
//        itemSpinner.setAdapter(itemAdapter);
//    }


    private void initCustomerRecyclerView() {
        try{
        rvItems = findViewById(R.id.rv_items_loadin_details);
        setCustomerLayoutManager();
        loadInItemsAdapter = new LoadInDetailsLmdAdapter(this, item_list);
        rvItems.setAdapter(loadInItemsAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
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

    private void clearData() {
        item_list.clear();
        loadInItemsAdapter.notifyDataSetChanged();
    }

    private void listener() {
        try{
        rlBack.setOnClickListener(view -> {
            if(languageManager.getLang().equals("en")) {
                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit", null);
            }else {
                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.no), getResources().getString(R.string.yes), "ExitA", null);
            }

        });
        btnConfirm.setOnClickListener(view -> {
            btnConfirm.startAnimation(fadeInAnimation);

                if(languageManager.getLang().equals("en")) {
                    showAlertDialog("", getResources().getString(R.string.Do_you_want_to_complete_loadin), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm", null);
                }else {
                    showAlertDialog("", getResources().getString(R.string.Do_you_want_to_complete_loadin), getResources().getString(R.string.no), getResources().getString(R.string.yes),"ConfirmA", null);
                }
        });
        btnReject.setOnClickListener(view -> {
            btnReject.startAnimation(fadeInAnimation);

            if(languageManager.getLang().equals("en")) {
                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_reject_loadin), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Reject", null);
            }else {
                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_reject_loadin), getResources().getString(R.string.no), getResources().getString(R.string.yes),"RejectA", null);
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
                loadInItemsAdapter.updateList(filter(editable.toString().toLowerCase()));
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
        /*
        iv_sendmail.setOnClickListener(view -> {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("message/rfc822");
            intent.putExtra(Intent.EXTRA_EMAIL, new String[]{"support@ecosoft.ae"});
            intent.putExtra(Intent.EXTRA_SUBJECT, "Any subject if you want");
            intent.setPackage("com.google.android.gm");
            if (intent.resolveActivity(getPackageManager()) != null)
                startActivity(intent);
            else
                Toast.makeText(this, "Gmail App is not installed", Toast.LENGTH_SHORT).show();
        });
        iv_call.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                callPhoneNumber();
            }
        });
        iv_locate.setOnClickListener(view -> {
            String uri = String.format(Locale.ENGLISH, "geo:0,0?q=Danat Al Ain Resort al salam street abu dhabi", tv_cs_address1);
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
            startActivity(intent);
        });

         */
        ivFilter.setOnClickListener(v -> {
            //dl_filter.openDrawer(GravityCompat.END);
            Intent intent = new Intent(this, FilterActivity.class);
            intent.putExtra("fromPage", "LoadIn");
            intent.putExtra("customer_id", "0");
            intent.putExtra("transaction_id", "0");
            startActivity(intent);

        });
//        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                setsubCatSpinner();
//
//                spinnerFilter(categoryList.get(position).getId(), "");
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//
//            }
//        });
        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                //setSpinnerSubCategory();

                spinnerFilter(categoryList.get(position).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId());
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
//        subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId());
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//
//            }
//        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void customToastCall(String msg, Boolean isError, int time) {
        new CustomToast.Builder()
                .with(this)
                .isError(isError)
                .setDescription(msg)
                .setGravity(Gravity.CENTER)
                .setDuration(time)
                .show();
    }

    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 101) {
            if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                callPhoneNumber();
            }
        }
    }

    public void callPhoneNumber() {
        try {
            if (Build.VERSION.SDK_INT > 22) {
                if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(LoadinDetailLmdActivity.this, new String[]{
                            Manifest.permission.CALL_PHONE}, 101);
                    return;
                }
                Intent callIntent = new Intent(Intent.ACTION_CALL);
                callIntent.setData(Uri.parse("tel:" + tv_cs_phone.getText().toString()));
                startActivity(callIntent);
            } else {
                Intent callIntent = new Intent(Intent.ACTION_CALL);
                callIntent.setData(Uri.parse("tel:" + tv_cs_phone.getText().toString()));
                startActivity(callIntent);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    public ArrayList<LoadInDetailsArrayList> filter(String searchKey) {
        ArrayList<LoadInDetailsArrayList> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            LoadInDetailsArrayList model = item_list.get(i);
            if (model.getPrd_Name().toLowerCase().contains(searchKey) || model.getPrd_NameArabic().toLowerCase().contains(searchKey) || model.getPrd_Code().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void loadInDetailPhpCall() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.LoadInPostDeliveryInvoiceDetailPHP)
                    .setTag(Constants.LoadInPostDeliveryInvoiceDetailTag)
                    .setKeys(Constants.LoadInPostDeliveryInvoiceDetailRequestKeys)
                    .setValues(new String[]{dspId})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
//            setCategorySpinner();
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", Constants.UserListTag, null);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void handleResponseLoadInDetail(String response) {
        try {
//        categoryList.clear();
//        subCatList.clear();
            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadInPostDeliveryInvoiceDetailJson, Constants.JSON_ARRAY_RESULT);
            if (res.length > 0) {
                clearData();
                int i = 0;
                for (String[] re : res) {
                    LoadInDetailsArrayList model = new LoadInDetailsArrayList();
                    model.setLid_prd_ID(re[0]);
                    if(languageManager.getLang().equals("en"))
                        model.setPrd_Name(re[2]);
                    else
                         model.setPrd_Name(re[18]);
                    model.setPrd_Code(re[1]);
                    model.setFinal_H_UOM(re[11]);
                    model.setFinal_H_Qty(re[12]);
                    model.setFinal_L_UOM(re[13]);
                    model.setFinal_L_Qty(re[14]);
                    model.setAdj_H_UOM(re[7]);
                    model.setAdj_L_UOM(re[9]);
                    model.setLid_AdjHigherQty(re[8]);
                    model.setLid_AdjLowerQty(re[10]);
                    model.setLI_H_UOM(re[3]);
                    model.setLI_H_Qty(re[4]);
                    model.setLI_L_UOM(re[5]);
                    model.setLI_L_Qty(re[6]);
                   model.setCatId(re[20]);
                   model.setSubCatId(re[21]);
                    model.setIndex(String.valueOf(i));
                  //  model.setSpec(re[28]);
                    model.setSpec(re[19]);
                    model.setDsdId(re[16]);
                    model.setEnableOrderHold(re[22]);
                    model.setEnableReturnHold(re[23]);
                    model.setEnableDeliveryHold(re[24]);
                    model.setVatPercent(re[25]);
                    model.setBaseUom(re[27]);
                    model.setHigherPrice(re[28]);
                    model.setLowerPrice(re[29]);
                    model.setLih_id(dspId);
                    model.setStatus(status);
                    model.setReasonId(re[30]);
                    model.setTransType(re[31]);
                    model.setDiscPercent(re[32]);
                    model.setWeighingItem(re[33]);
                    model.setPromoFlag(re[34]);
                    i++;
                    item_list.add(model);
                    SpinnerDataModel data1 = new SpinnerDataModel();
                    String catId = model.getCatId();
                    boolean exists = false;
                    for (SpinnerDataModel item : categoryList) {
                        if (item.getId().equals(catId)) {
                            exists = true;
                            break;
                        }
                    }
                    if (!exists) {
                        data1.setId(catId);
                        data1.setName(CategoryTableAdapter.getCatNameFromID(catId));
                        categoryList.add(data1);
                    }
                    SpinnerDataModel data2 = new SpinnerDataModel();
                    String subcatId = model.getSubCatId();
                    boolean subexists = false;
                    for (SpinnerDataModel item : subCatList) {
                        if (item.getId().equals(subcatId)) {
                            subexists = true;
                            break;
                        }
                    }
                    if (!subexists) {
                        data2.setId(subcatId);
                        data2.setName(SubCategoryTableAdapter.getSingleSubCategoryName(subcatId));
                        subCatList.add(data2);
                    }

                }
                loadInItemsAdapter.notifyDataSetChanged();
                setCategorySpinner();
                setsubCatSpinner();
                if (item_list.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
                    btnConfirm.setVisibility(View.INVISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                }
                String itmid = "";
                ArrayList<ItemDataList> itemmodel = new ArrayList<>();
                for (int j = 0; j < item_list.size(); j++) {
                    ItemDataList listitem = new ItemDataList();
                    listitem.setPrd_ID(item_list.get(j).getLid_prd_ID());
                    listitem.setPrd_Name(item_list.get(j).getPrd_Name());
                    listitem.setPrd_code(item_list.get(j).getPrd_Code());
                    listitem.setPrd_Desc(item_list.get(j).getPrd_Name());
                    listitem.setPrd_long_Desc(item_list.get(j).getPrd_Name());
                    listitem.setPrd_cat_id(item_list.get(j).getCatId());
                    listitem.setPrd_sct_id(item_list.get(j).getSubCatId());
                    listitem.setEnableOrderHold(item_list.get(j).getEnableOrderHold());
                    listitem.setEnableReturnHold(item_list.get(j).getEnableReturnHold());
                    listitem.setEnableDeliveryHold(item_list.get(j).getEnableDeliveryHold());
                    listitem.setPrdNameArabic(item_list.get(j).getPrd_NameArabic());
                    listitem.setItm_DescArabic(item_list.get(j).getPrd_NameArabic());
                    listitem.setHigherPrice(item_list.get(j).getHigherPrice());
                    listitem.setLowerPrice(item_list.get(j).getLowerPrice());
                   // listitem.setItmImage(item_list.get(j).getPrd_Image());
                    listitem.setBaseUom(item_list.get(j).getBaseUom());
                    int sortOrderInteger = (int) (Double.parseDouble(item_list.get(j).getVatPercent()));
                    listitem.setSortOrder(sortOrderInteger);
                    listitem.setVat_percentage(item_list.get(j).getVatPercent());

                    if (itmid.length() > 0) {
                        itmid = itmid + "," + item_list.get(j).getLid_prd_ID();
                    } else {
                        itmid = item_list.get(j).getLid_prd_ID();
                    }
                    itemmodel.add(listitem);

                }
                RouteItemsTableAdapter.insertAllRouteItemsFromLoadin(itemmodel);

                for (String[] re : res) {
                    String batchJson = "{\"DispatchBatch\":" + re[26] + "}";
//                    if (re[28].equals("Y")) {
                    ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                    String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.SelBatchLmdLoadinJson,
                            Constants.JSON_ARRAY_DISPATCH_BATCH);

                    for (int j = 0; j < resNew.length; j++) {
                        BatchArrayList model1 = new BatchArrayList();
                       // model1.setDspSerialId(resNew[j][9]);
                        model1.setDspSerialId(resNew[j][0]);
                        model1.setDspDetailId(resNew[j][2]);
                        model1.setItemId(re[0]);
                        model1.setBatch_Code(resNew[j][3]);
                        model1.setBatch_Date(resNew[j][4]);
                        model1.setBatch_Uom(resNew[j][5]);
                        model1.setSysQty(resNew[j][6]);
                        model1.setAdjQty(resNew[j][7]);
                        model1.setLiQty(resNew[j][8]);
                        model1.setLih_id(dspId);
                        model1.setSpec(re[19]);
                        model1.setTransType(re[31]);
                      //  model1.setSpec("Y");
                        //model1.setLineNumber(re[23]);
                        batchArray.add(model1);

                    }
                    if (re[19].equals("Y") || re[19].equals("S")) {
                        LoadInBatchTableAdapter.insertAllBatchData(batchArray);
                    }

//                    if(re[19].equals("S")){
//                        LoadInSerialTableAdapter.insertAllSerialData(batchArray);
//
//                    }
//                    }
                }
                String itmID1 = "";
//                try {
                    ArrayList<ItemDataList> itmmdl = new ArrayList<>();
                    ;
                    itmmdl = RouteItemsTableAdapter.getAllRouteItemsforloadinnew();
                    for (int k = 0; k < itmmdl.size(); k++) {
                        if (!itmID1.equals("")) {
                            itmID1 = itmID1 + "," + itmmdl.get(k).getPrd_ID();
                        } else {
                            itmID1 = itmmdl.get(k).getPrd_ID();
                        }
                    }
//                } catch (Exception e){
//                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//                }
                SelectItemUomPhpCall(itmID1);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }

            } else {
                btnConfirm.setVisibility(View.INVISIBLE);
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoadInDetailTag);
                    logFile.generateKeyValueLog("Response", response);

                }
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }



    }
    private void SelectItemUomPhpCall(String itemID) {
        try {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.SelectRouteItemUOMPHP)
                        .setTag(SelectRouteItemUOMTag)
                        .setKeys(Constants.SelectRouteItemUOMRequestKeys)
                        .setValues(new String[]{itemID})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", Constants.SelectRouteItemUOMTag, null);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }


    public void insertVanStockPhp() {
try{
        //progressBar.setTitle("Please wait");
        //progressBar.setDescription("Sync VanStock...");

        if (!(isFinishing()) && !progressBar.isShowing()) {
            progressBar.setCancelable(false);
            progressBar.show();
        }

//         try {
//
//         }
//        catch (Exception ex)
//        {
//
//        }

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.InsVanStockPHP)
                .setTag(Constants.InsVanStockTag)
                .setKeys(Constants.InsVanStockRequestKeys)
                .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getVanStockItemsJson(), LoginSharedPref.getRouteId(), getString(R.string.datakey),getVanStockBatchJson(),LoginSharedPref.getRotCompanyCode()})
                .setListener(this)
                .setLogfile(true)
                .start();

} catch (Exception ex) {
    ex.printStackTrace();
    StackTraceElement element = ex.getStackTrace()[0];
    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
    String fullMessage = String.valueOf(ex) + "\n" + location;
    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
}

    }

    private String getVanStockItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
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

    public void insertLoadInCall(String comment, Bitmap img) {
        try{

        if(logFile != null){
            logFile.generateHeadLineLog(Constants.InsLoadInTag);
        }
        String sign = "", commnt = "";
        if (LoginSharedPref.getEnableLoadinSign().equals("Y")) {

            if(img == null){
                sign = "";
            }else{
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray2 = stream.toByteArray();
                String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                sign = encoded2;

            }
            commnt = comment;
            SignImageBitmap = img;
            comment1 = comment;

        }else {
            sign = "";
            commnt = "";
        }
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + Constants.InsPostDeliveryInvoicePHP)
                .setTag(Constants.InsPostDeliveryInvoiceTag)
                .setKeys(Constants.InsPostDeliveryInvoiceRequestKeys)
                .setValues(new String[]{dspId,getLoadInItemsJson(),getItemBatchInfo(),LoginSharedPref.getRouteId(),getStatus(),commnt,sign,StartEndDayProcessSharedPref.getUdpId()})
                .setListener(this)
                .setLogfile(true)
                .setFullResponsePrint(true)
                .setExcludePrinting("dsp_Signature")
                .start();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    public void RejectLoadIn(String reasonId) {
        try{
//        new CustomVolleyRequest.Builder()
//                .with(this)
//                .setUrl(URL + Constants.InsloadInRejectPHP)
//                .setTag(Constants.InsloadInRejectTag)
//                .setKeys(Constants.InsloadInRejectRequestKeys)
//                .setValues(new String[]{dspId,reasonId,getString(R.string.datakey)})
//                .setListener(this)
//                .setLogfile(true)
//                .start();
        String jsonArray = createJson(reasonId);
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + Constants.InsUpdateDeliveryStatusPHP)
                .setTag(Constants.InsUpdateDeliveryStatusTag)
                .setKeys(Constants.InsUpdateDeliveryStatusRequestKeys)
//                .setValues(new String[]{dspId,"R",reasonId})
                .setValues(new String[]{jsonArray,"R",LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId()})
                .setListener(this)
                .setLogfile(true)
                .start();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private String createJson(String reason) {
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        try {
                obj = new JSONObject();
                try {
                    obj.put("dsp_ID",dspId );
                    obj.put("ReasonID", reason);

                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
        return String.valueOf(jsonArray);
    }

    private String getLoadInItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < item_list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("dsd_ID", item_list.get(i).getDsdId());
                obj.put("dsd_HigherQty", item_list.get(i).getLI_H_Qty());
                obj.put("dsd_LowerQty", item_list.get(i).getLI_L_Qty());
                obj.put("dsd_AdjustedHigherQty", item_list.get(i).getLid_AdjHigherQty());
                obj.put("dsd_AdjustedLowerQty", item_list.get(i).getLid_AdjLowerQty());
                obj.put("dsd_FinalHigherQty", item_list.get(i).getFinal_H_Qty());
                obj.put("dsd_FinalLowerQty", item_list.get(i).getFinal_L_Qty());
                obj.put("dsd_TotalQty", "");
                obj.put("dsd_prd_ID", item_list.get(i).getLid_prd_ID());
                obj.put("dsd_HigherUOM", item_list.get(i).getLI_H_UOM());
                obj.put("dsd_LowerUOM", item_list.get(i).getLI_L_UOM());
                obj.put("dsd_AdjustedHigherUOM", item_list.get(i).getAdj_H_UOM());
                obj.put("dsd_AdjustedLowerUOM", item_list.get(i).getAdj_L_UOM());
                obj.put("dsd_FinalHigherUOM", item_list.get(i).getFinal_H_UOM());
                obj.put("dsd_FinalLowerUOM", item_list.get(i).getFinal_L_UOM());
                obj.put("dsd_rsn_ID", item_list.get(i).getReasonId());
//
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);
    }

    //[{"Adj_H_UOM":"0","Adj_H_Qty":"0","Adj_L_UOM":"0","Adj_L_Qty":"0","LI_H_UOM":"2","LI_H_Qty":"0","LI_L_UOM":"0","LI_L_Qty":"0","Final_H_UOM":"","Final_L_UOM":"0","Final_H_Qty":"","Final_L_Qty":"0","lidID":"1191","prdID":"1"},{"Adj_H_UOM":"2","Adj_H_Qty":"0","Adj_L_UOM":"3","Adj_L_Qty":"1","LI_H_UOM":"3","LI_H_Qty":"1","LI_L_UOM":"5","LI_L_Qty":"10","Final_H_UOM":"2","Final_L_UOM":"5","Final_H_Qty":"1","Final_L_Qty":"10","lidID":"1189","prdID":"4"},{"Adj_H_UOM":"2","Adj_H_Qty":"1","Adj_L_UOM":"3","Adj_L_Qty":"1","LI_H_UOM":"3","LI_H_Qty":"1","LI_L_UOM":"4","LI_L_Qty":"2","Final_H_UOM":"2","Final_L_UOM":"4","Final_H_Qty":"2","Final_L_Qty":"2","lidID":"1190","prdID":"7"}]
    private String getStatus() {
        // if qty is adjusted status should be 'D', if no qty is altered status should be 'LD'
        String flag = "LD";
        for (int i = 0; i < item_list.size(); i++) {
            if ((((Double.parseDouble(item_list.get(i).getLid_AdjHigherQty())) > 0 && !loadInHomeIntentParcelable.getStatus().equals("D")) ||
                    ((Double.parseDouble(item_list.get(i).getLid_AdjLowerQty())) > 0 && !loadInHomeIntentParcelable.getStatus().equals("D")))) {
                flag = "D";
            }
        }
        return flag;
    }

    private String getItemBatchInfo() {
        JSONArray jsonArray = new JSONArray();//null;
        try {
            ArrayList<BatchArrayList> data = LoadInBatchTableAdapter.getAllBatchDataForUpload(dspId);

            JSONObject obj;
            jsonArray = new JSONArray();
            for (int i = 0; i < data.size(); i++) {
                obj = new JSONObject();
                try {

                    obj.put("dbs_ID", data.get(i).getDspSerialId());
                    obj.put("dsd_ID",  data.get(i).getDspDetailId());
                    obj.put("dbs_Number", data.get(i).getBatch_Code());
                    obj.put("dbs_BaseUOM", data.get(i).getBatch_Uom());
                    obj.put("dbs_OrderedQty", data.get(i).getSysQty());
                    obj.put("dbs_AdjustedQty", data.get(i).getAdjQty());
                    obj.put("dbs_LoadInQty", data.get(i).getLiQty());
                    obj.put("dsd_prd_ID", data.get(i).getItemId());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
                // }
                //return String.valueOf(jsonArray);
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }


        return String.valueOf(jsonArray);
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
            if (loadInHomeIntentParcelable.getStatus().equals("D")) {
                Bundle bundle = new Bundle();
                bundle.putString("pageType", Variables.LOAD_IN_DISCREPANCY);
                bundle.putString("NeedDownload", NeedDownload);
                EmployeecodeLmdFragment employeeDialog = new EmployeecodeLmdFragment();
                employeeDialog.setArguments(bundle);
                //employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
            } else {
                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {
                    status1 = loadInHomeIntentParcelable.getStatus();
                    if (LoginSharedPref.getEnableLoadinSign().equals("Y") &&
                            ((status1.equals("DD") && (!getStatus().equals("D"))) || status1.equals("D"))) {
                        LoadInConfirmFragment confirmDialog = new LoadInConfirmFragment();
                        confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                    } else {
                        if (!(isFinishing()) && !progressBar.isShowing()) {
                            progressBar.setCancelable(false);
                            progressBar.show();
                        }
                        insertLoadInCall("", null);
                    }
                } else {

                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "Constants.InsLoadInTag", null);

                }

            }
        }
        else if (String.valueOf(tag).equals("Reject")) {

            NoTransactionReasonFragment manualStartFragment = new NoTransactionReasonFragment();
            Bundle bundle = new Bundle();
            bundle.putString("customer_id", "");
            bundle.putString("customer_name", "");
            bundle.putString("customer_code", "");
            bundle.putString("customer_arabic", "");
            bundle.putString("transaction_count", "");
            bundle.putString("message", getResources().getString(R.string.Please_select_a_reason_for_rejection));
            bundle.putString("reasonType", "LR");
            bundle.putString("Type", "LR");
            bundle.putString("isSch", "");
            manualStartFragment.setArguments(bundle);
            manualStartFragment.show(getSupportFragmentManager(), "LoadinReject");

        }
        else if (String.valueOf(tag).equals("Exit")) {
            FilterTableAdapter.clearAllFiltersForPage("LoadIn");
            finish();
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        try{
        if (String.valueOf(tag).equals("ConfirmA")) {
            if (loadInHomeIntentParcelable.getStatus().equals("D")) {
                Bundle bundle = new Bundle();
                bundle.putString("pageType", Variables.LOAD_IN_DISCREPANCY);
                bundle.putString("NeedDownload", NeedDownload);
                EmployeecodeLmdFragment employeeDialog = new EmployeecodeLmdFragment();
                employeeDialog.setArguments(bundle);
                //employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
            } else {
                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {
                    status1 = loadInHomeIntentParcelable.getStatus();
                    if (LoginSharedPref.getEnableLoadinSign().equals("Y") &&
                            ((status1.equals("DD") && (!getStatus().equals("D"))) || status1.equals("D"))) {
                        LoadInConfirmFragment confirmDialog = new LoadInConfirmFragment();
                        confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                    } else {
                        if (!(isFinishing()) && !progressBar.isShowing()) {
                            progressBar.setCancelable(false);
                            progressBar.show();
                        }
                        insertLoadInCall("", null);
                    }
                } else {

                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "Constants.InsLoadInTag", null);

                }

            }

        }else if (String.valueOf(tag).equals("RejectA")) {
            NoTransactionReasonFragment manualStartFragment = new NoTransactionReasonFragment();
            Bundle bundle = new Bundle();
            bundle.putString("customer_id", "");
            bundle.putString("customer_name", "");
            bundle.putString("customer_code", "");
            bundle.putString("customer_arabic", "");
            bundle.putString("transaction_count", "");
            bundle.putString("message", getResources().getString(R.string.Please_select_a_reason_for_rejection));
            bundle.putString("reasonType", "LR");
            bundle.putString("Type", "LR");
            bundle.putString("isSch", "");
            manualStartFragment.setArguments(bundle);
            manualStartFragment.show(getSupportFragmentManager(), "LoadinReject");
        } else if (String.valueOf(tag).equals("ExitA")) {
            FilterTableAdapter.clearAllFiltersForPage("LoadIn");
            finish();
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
      try{
        switch (String.valueOf(tag)) {
            case Constants.LoadInPostDeliveryInvoiceDetailTag: {

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.LoadInPostDeliveryInvoiceDetailTag);
                        logFile.generateKeyValueLog("Response", response);

                    }

                    tvNoData.setVisibility(View.VISIBLE);
                    clearData();
                    loadInItemsAdapter.notifyDataSetChanged();
//                    setCategorySpinner();
                    btnConfirm.setVisibility(View.INVISIBLE);
                    btnReject.setVisibility(View.INVISIBLE);

                }
                else {
//                    setCategorySpinner();
                    tvNoData.setVisibility(View.GONE);

                    clearData();

                    loadInItemsAdapter.notifyDataSetChanged();
                    handleResponseLoadInDetail(response);
                }

                break;
            }
            case Constants.InsPostDeliveryInvoiceTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.InsPostDeliveryInvoiceTag);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    showAlertDialog(getString(R.string.Failed), getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getString(R.string.try_again), getString(R.string.Discard), Constants.InsPostDeliveryInvoiceTag, null);
                } else {
//                    if (progressBar != null && progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsPostDeliveryInvoiceJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        Loggable.d(res[0][1]);
                        if (res[0][0].contains("Success")) {
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.InsPostDeliveryInvoiceTag);
                                logFile.generateKeyValueLog("Response", res[0][0]);
                            }
//
                            int custId = CustomerTableAdapter.IsCustomerExitsLoadin(cusId);
//                            if (custId == 0) {
//                                downloadCustomer();
//                            }
//
                            if ((status.equals("DD") && (!getStatus().equals("D"))) || status.equals("D") || status.equals("P") || status.equals("CF")) {

                                DeliveryHeaderDataModel delModel = new DeliveryHeaderDataModel();
                                delModel.setDsp_dispatch_id(dispatchNo);
//                                delModel.setDeliveryNumberLoadIn(res[0][2]);
                                delModel.setOrder_id(transactionId);
                                delModel.setDate(date);
                                delModel.setTime(time);
                                delModel.setCus_name(cusName);
//                                delModel.setCus_short_name(customerName);
                                delModel.setCus_id(cusId);
//                                delModel.setDepartmentId(departmentId);
//                                delModel.setIsCashPaidStatus(isCashPaidStatus);
//                                delModel.setLpoNumber(loadInHomeIntentParcelable.getOrd_Lpo_number());
//                                delModel.setIsPickupOrder(loadInHomeIntentParcelable.getIsPickupOrder());
//                                delModel.setIsCashPaid(loadInHomeIntentParcelable.getIsCashPaid());
                                delModel.setDsp_id(dspId);
                                delModel.setInvoiceId("0");
                                delModel.setPaymentType(payment_type);
                                delModel.setDsp_ord_id(dspOrdId);
                                delModel.setSalesId(salId);
//                                delModel.setTotalamount(totalamount);
//                                delModel.setPaymentType(paymentMode);
//                                delModel.setType(loadInHomeIntentParcelable.getType());
//                                if (status.equals("D")) {
//                                    delModel.setQtychanged("1");
//                                } else {
//                                    delModel.setQtychanged("0");
//                                }
                                int pkey1 = DeliveryHeaderTableAdapter.insertAllDeliveryHeader(delModel);
                                if (pkey1 > 0) {
                                    ArrayList<DeliveryDetailsDataModel> Dmodel = new ArrayList<>();
                                    for (int i = 0; i < item_list.size(); i++) {
                                        DeliveryDetailsDataModel list = new DeliveryDetailsDataModel();
                                            if (Double.parseDouble(item_list.get(i).getFinal_H_Qty()) > 0 || Double.parseDouble(item_list.get(i).getFinal_L_Qty())>0) {
                                                list.setDsp_ID(dspId);
                                                list.setItem_id(item_list.get(i).getLid_prd_ID());
                                                list.setFinal_qty(item_list.get(i).getFinal_H_Qty());
                                                list.setFinal_qty_Piece(item_list.get(i).getFinal_L_Qty());
                                                list.setFinalHuom(item_list.get(i).getFinal_H_UOM());
                                                list.setFinalLuom(item_list.get(i).getFinal_L_UOM());
                                                list.setHigherPrice(item_list.get(i).getHigherPrice());
                                                list.setLowerPrice(item_list.get(i).getLowerPrice());
                                                list.setTrans_type(item_list.get(i).getTransType());
                                                list.setDiscPercent(item_list.get(i).getDiscPercent());
                                                //list.setTran("LD");
                                                list.setSpec(item_list.get(i).getSpec());
                                               // list.setItemPrice(item_list.get(i).getItemPrice());
                                                list.setVat_percentage(item_list.get(i).getVatPercent());
                                                list.setWeighingItem(item_list.get(i).getWeighingItem());
                                                list.setPromoFlag(item_list.get(i).getPromoFlag());
                                                Dmodel.add(list);
                                            }

                                    }
                                    DeliveryDetailTableAdapter.insertAllDeliveryDetails(Dmodel);
                                }
//                                finish();
                                if (custId == 0) {
                                    downloadCustomer();
                                }
                                else {
                                    finish();
                                }

                            } else {
                               finish();
                            }
//                            finish();
//                            if (custId == 0) {
//                                downloadCustomer();
//                            }
//                            else {
//                                finish();
//                            }

                        } else {

                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.InsPostDeliveryInvoiceTag);
                                logFile.generateKeyValueLog("Response", res[0][0]);
                            }
                            showAlertDialog(res[0][0], "", getString(R.string.ok), "", "", null);
                        }

                    }
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }

            }
            break;

            case Constants.InsUpdateDeliveryStatusTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsUpdateDeliveryStatusTag, null);
                }
                else {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsUpdateDeliveryStatusJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                Toast.makeText(this, getResources().getString(R.string.LoadIn_has_been_rejected_successfully), Toast.LENGTH_SHORT).show();
                                finish();
                            } else {
                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                            }
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Load in reject php call : " + Constants.InsUpdateDeliveryStatusPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                break;
            }



            case Constants.InsVanStockTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }

                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadInTag, null);
                }
                else {
                    if (progressBar != null && progressBar.isShowing()){
                        progressBar.dismiss();
                    }
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsVanStockJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {

                                Toast.makeText(this, getResources().getString(R.string.LoadIn_has_been_done_successfully), Toast.LENGTH_SHORT).show();
                                finish();
                            } else {

                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                            }
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("vanstock insertion php" + Constants.InsVanStockPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
                break;
            }

            case CustomerMasterTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }
                    finish();
                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CustomerTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Route customer php" + Constants.CustomerMasterPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }
                    }
                    customersequenceinsertion();

                }
                //downloadCustomerOrderType();
            }
            break;

            case customerItemTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        CustomerItemsTableAdapter.insertAllCustomerItems(
                                CustomVolleyRequest.returnResponse(
                                        response,
                                        Constants.customerItemJson,
                                        Constants.JSON_ARRAY_RESULT
                                )
                        );
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Customer item php " + Constants.customerItemPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }
                    }
                }
                //downloadDeliveryHeader();
            }
            break;
            case SelectRouteItemUOMTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(SelectRouteItemUOMTag);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    progressBar.dismiss();
                } else {

                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        RouteItemsSelUOMTableAdapter.insertDataFromLoadin(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    progressBar.dismiss();
                }
                // downloadCustomerOrderType();
            }
            break;

            default:
                break;
        }
      } catch (Exception ex) {
          ex.printStackTrace();
          StackTraceElement element = ex.getStackTrace()[0];
          String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
          String fullMessage = String.valueOf(ex) + "\n" + location;
          showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
      }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.LoadInDetailTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.LoadInDetailTag, null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.LoadInDetailPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }
            }
            break;

            case Constants.InsLoadInTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsLoadInPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }
            }
            break;

            case Constants.InsloadInRejectTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsloadInRejectPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }
            }
            break;

            case Constants.InsVanStockTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsVanStockPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }
            }
            break;


            case routeCustomerTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.routeCustomerPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }
                //downloadCustomerOrderType();
            }
            break;

            case customerItemTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.customerItemPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }
                //downloadDeliveryHeader();
            }
            break;

        }

    }

    @Override
    public void PlusPressed(int pos, int index, String val, String flag) {
        try{

        if (flag == "case") {

            int csFinalQty = Integer.parseInt(item_list.get(index).getCsSysQty()) - Integer.parseInt(val);
            item_list.get(index).setCsAdjQty(val);
            item_list.get(index).setCsLiQty(String.valueOf(csFinalQty));

        } else {

            int pcFinalQty = Integer.parseInt(item_list.get(index).getPcSysQty()) - Integer.parseInt(val);
            item_list.get(index).setPcAdjQty(val);
            item_list.get(index).setPcLiQty(String.valueOf(pcFinalQty));
        }
        loadInItemsAdapter.notifyItemChanged(pos);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void MinusPressed(int pos, int index, String val, String flag) {
        try{

        if (flag == "case") {
            int csFinalQty = Integer.parseInt(item_list.get(index).getCsSysQty()) - Integer.parseInt(val);
            item_list.get(index).setCsLiQty(val);
            item_list.get(index).setCsLiQty(String.valueOf(csFinalQty));
        } else {
            int pcFinalQty = Integer.parseInt(item_list.get(index).getPcSysQty()) - Integer.parseInt(val);
            item_list.get(index).setPcAdjQty(val);
            item_list.get(index).setPcLiQty(String.valueOf(pcFinalQty));
        }

        loadInItemsAdapter.notifyItemChanged(pos);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }


    @Override
    public void OpenPopup(int pos, int index) {
        try{
        if (!loadInHomeIntentParcelable.getStatus().equals("LD") && loadInHomeIntentParcelable.getInvoiceId().equals("0")) {
            FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
            Fragment prev = getSupportFragmentManager().findFragmentByTag("loadIn");
            if (prev != null) {
                ft.remove(prev);
            }
            ft.addToBackStack(null);
            dialogFragment = new LoadInDetailLMDFragment();
            Bundle bundle = new Bundle();
            bundle.putString("lid_prd_ID", item_list.get(index).getLid_prd_ID());
            bundle.putString("prd_Name", item_list.get(index).getPrd_Name());
            bundle.putString("prd_NameArabic", item_list.get(index).getPrd_NameArabic());
            bundle.putString("prd_Code", item_list.get(index).getPrd_Code());
            bundle.putString("lid_ID", item_list.get(index).getLid_ID());

            bundle.putString("EndStock_H_UOM", item_list.get(index).getEndStock_H_UOM());
            bundle.putString("lod_EndStock_H_Qty", item_list.get(index).getLod_EndStock_H_Qty());
            bundle.putString("EndStock_L_UOM", item_list.get(index).getEndStock_L_UOM());
            bundle.putString("lod_EndStock_L_Qty", item_list.get(index).getLod_EndStock_L_Qty());

            bundle.putString("Fresh_H_UOM", item_list.get(index).getFresh_H_UOM());
            bundle.putString("lid_HigherQty", item_list.get(index).getFresh_HigherQty());
            bundle.putString("Fresh_L_UOM", item_list.get(index).getFresh_L_UOM());
            bundle.putString("lid_LowerQty", item_list.get(index).getFresh_LowerQty());
//            bundle.putString("Final_H_UOM", item_list.get(index).getFinal_H_UOM());
//            bundle.putString("Final_H_Qty", item_list.get(index).getFinal_H_Qty());
//            bundle.putString("Final_L_UOM", item_list.get(index).getFinal_L_UOM());
//            bundle.putString("Final_L_Qty", item_list.get(index).getFinal_L_Qty());
            bundle.putString("Final_H_UOM", item_list.get(index).getLI_H_UOM());
            if (item_list.get(index).getWeighingItem().equals("Y")) {
                bundle.putString("Final_H_Qty", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(item_list.get(index).getLI_H_Qty())));
                bundle.putString("lid_AdjHigherQty", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(item_list.get(index).getFinal_H_Qty())));
            }else{
                bundle.putString("Final_H_Qty", item_list.get(index).getLI_H_Qty());
            bundle.putString("lid_AdjHigherQty", item_list.get(index).getFinal_H_Qty());}
            bundle.putString("Final_L_UOM", item_list.get(index).getLI_L_UOM());
            bundle.putString("Final_L_Qty", item_list.get(index).getLI_L_Qty());

//            bundle.putString("Adj_H_UOM",  item_list.get(index).getLI_H_UOM());
//            bundle.putString("Adj_L_UOM", item_list.get(index).getLI_L_UOM());
//            bundle.putString("lid_AdjHigherQty", item_list.get(index).getLI_H_Qty());
//            bundle.putString("lid_AdjLowerQty", item_list.get(index).getLI_L_Qty());
            bundle.putString("Adj_H_UOM",  item_list.get(index).getFinal_H_UOM());
            bundle.putString("Adj_L_UOM", item_list.get(index).getFinal_L_UOM());
            bundle.putString("lid_AdjLowerQty", item_list.get(index).getFinal_L_Qty());

            bundle.putString("LI_H_UOM", item_list.get(index).getAdj_H_UOM());
            bundle.putString("LI_H_Qty", item_list.get(index).getLid_AdjHigherQty());
            bundle.putString("LI_L_UOM", item_list.get(index).getAdj_L_UOM());
            bundle.putString("LI_L_Qty", item_list.get(index).getLid_AdjLowerQty());
            bundle.putString("reasonId", item_list.get(index).getReasonId());


//            bundle.putString("Adj_H_UOM", item_list.get(index).getAdj_H_UOM());
//            bundle.putString("Adj_L_UOM", item_list.get(index).getAdj_L_UOM());
//            bundle.putString("lid_AdjHigherQty", item_list.get(index).getLid_AdjHigherQty());
//            bundle.putString("lid_AdjLowerQty", item_list.get(index).getLid_AdjLowerQty());
//            bundle.putString("LI_H_UOM", item_list.get(index).getLI_H_UOM());
//            bundle.putString("LI_H_Qty", item_list.get(index).getLI_H_Qty());
//            bundle.putString("LI_L_UOM", item_list.get(index).getLI_L_UOM());
//            bundle.putString("LI_L_Qty", item_list.get(index).getLI_L_Qty());
            bundle.putString("index", String.valueOf(index));
            bundle.putString("pos", String.valueOf(pos));
            bundle.putString("weighingItem", item_list.get(index).getWeighingItem());
            dialogFragment.setArguments(bundle);
            dialogFragment.show(getSupportFragmentManager(), "loadIn");
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void confirm(String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom,
                        String LoadInLUom, String LoadInHQty, String LoadInLQty,String ReasonId, int pos, int index) {
//        item_list.get(index).setAdj_H_UOM(LoadInHUom);
//        item_list.get(index).setAdj_L_UOM(LoadInLUom);
//        item_list.get(index).setLid_AdjHigherQty(LoadInHQty);
//        item_list.get(index).setLid_AdjLowerQty(LoadInLQty);
//        item_list.get(index).setLI_H_UOM(adjHUom);
//        item_list.get(index).setLI_L_UOM(adjLUom);
//        item_list.get(index).setLI_H_Qty(adjHQty);
//        item_list.get(index).setLI_L_Qty(adjLQty);
//        item_list.get(index).setReasonId(ReasonId);
//        item_list.get(index).setAdj_H_UOM_Name(ItemsUOMTableAdapter.getSingleUomName(adjHUom) );
//        item_list.get(index).setAdj_L_UOM_Name(ItemsUOMTableAdapter.getSingleUomName(adjLUom) );


//        item_list.get(index).setAdj_H_UOM(adjHUom);
//        item_list.get(index).setAdj_L_UOM(adjLUom);
//        item_list.get(index).setLid_AdjHigherQty(adjHQty);
//        item_list.get(index).setLid_AdjLowerQty(adjLQty);
//        item_list.get(index).setLI_H_UOM(LoadInHUom);
//        item_list.get(index).setLI_L_UOM(LoadInLUom);
//        item_list.get(index).setLI_H_Qty(LoadInHQty);
//        item_list.get(index).setLI_L_Qty(LoadInLQty);


        item_list.get(index).setAdj_H_UOM(LoadInHUom);
        item_list.get(index).setAdj_L_UOM(LoadInLUom);
        item_list.get(index).setLid_AdjHigherQty(LoadInHQty);
        item_list.get(index).setLid_AdjLowerQty(LoadInLQty);
//
        item_list.get(index).setFinal_H_UOM(adjHUom);
        item_list.get(index).setFinal_L_UOM(adjLUom);
        item_list.get(index).setFinal_H_Qty(adjHQty);
        item_list.get(index).setFinal_L_Qty(adjLQty);
//            item_list.get(index).setLI_H_UOM(LoadInHUom);
//            item_list.get(index).setLI_L_UOM(LoadInLUom);
//            item_list.get(index).setLI_H_Qty(LoadInHQty);
//            item_list.get(index).setLI_L_Qty(LoadInLQty);
        item_list.get(index).setReasonId(ReasonId);

        loadInItemsAdapter.notifyDataSetChanged();

    }


//    @Override
//    public void TextChange(int pos,String flag,int index, String val) {
//        int finalCaseQty;
//        int finalPieceQty;
//        if (!val.isEmpty()) {
//            if(flag.equals("case")) {
//                if(Integer.parseInt(val) <= Integer.parseInt(item_list.get(pos).getDsdQty())) {
//                    finalCaseQty = Integer.parseInt(item_list.get(index).getDsdQty()) - Integer.parseInt(val);
//                    item_list.get(index).setCsadj_qty(val);
//                    item_list.get(index).setCsfin_qty(String.valueOf(finalCaseQty));
//                }
//                else
//                {
//                    item_list.get(index).setCsadj_qty(item_list.get(index).getDsdQty());
//                    item_list.get(index).setCsfin_qty("0");
//                }
////                loadInItemsAdapter.notifyItemChanged(pos);
//            }
//            else
//            {
//                if(Integer.parseInt(val) <= Integer.parseInt(item_list.get(pos).getPclo_qty())) {
//                    finalPieceQty = Integer.parseInt(item_list.get(index).getPclo_qty()) - Integer.parseInt(val);
//                    item_list.get(index).setPcadj_qty(val);
//                    item_list.get(index).setPcfin_qty(String.valueOf(finalPieceQty));
//
//
//                }
//                else
//                {
//                    item_list.get(index).setPcadj_qty(item_list.get(index).getPclo_qty());
//                    item_list.get(index).setPcfin_qty("0");
//
//
//                }
////                loadInItemsAdapter.notifyItemChanged(pos);
//            }
//
//        }
//        rvItems.post(new Runnable()
//        {
//            @Override
//            public void run() {
//                loadInItemsAdapter.notifyItemChanged(pos);
//            }
//        });
////        else {
////            if(flag.equals("case")) {
////                finalCaseQty = Integer.parseInt(item_list.get(index).getDsdQty());
//////                item_list.get(index).setCsadj_qty("0");
////                item_list.get(index).setCsfin_qty(String.valueOf(finalCaseQty));
////
////
////            }
////            else
////            {
////                finalPieceQty = Integer.parseInt(item_list.get(index).getPclo_qty());
//////                item_list.get(index).setPcadj_qty("0");
////                item_list.get(index).setPcfin_qty(String.valueOf(finalPieceQty));
////
////
////            }
////            loadInItemsAdapter.notifyItemChanged(pos);
////        }
//    }
//
//    @Override
//    public void SaveData(String Comment, String isPage) {
//
//    }


    public void downloadCustomer() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            pbDownload.setDescription("Downloading customers...");
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + CustomerMasterPHP)
                    .setListener(this)
                    .setKeys(CustomerMasterRequestKeys)
                    .setValues(new String[]{
                            createCustIDJson(cusId),LoginSharedPref.getUsrId()
                    })
                    .setTag(CustomerMasterTag)
                    .setExcludePrinting("rcs_Signature,rcs_IsSignatureInvoice,rcs_IsSignatureAR")
                    .setLogfile(true)
                    .start();
        } else {

            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "Constants.InsLoadInTag", null);

        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }
    private String createCustIDJson(String cusid) {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();

        //for (int i = 0; i < data.size(); i++) {
        obj = new JSONObject();
        try {

            obj.put("CusID", cusid);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        jsonArray.put(obj);
        //}
        return String.valueOf(jsonArray);
    }

    public void downloadCustomerItems() {
        try{
        pbDownload.setDescription("Downloading customer items...");
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + customerItemPHP)
                .setListener(this)
                .setKeys(customerItemRequestKeys)
                .setValues(new String[]{
                        LoginSharedPref.getRouteId(),
                        getString(R.string.datakey)
                })
                .setTag(customerItemTag)
                .setLogfile(true)
                .start();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    //    private void filteredData() {
//        if (getCategoryQuery().length() > 0 || getSubCategoryQuery().length() > 0) {
//            String query = " and ";
//
//            if (getCategoryQuery().length() != 0) {
//                query = query + getCategoryQuery();
//            }
//            if (getSubCategoryQuery().length() != 0) {
//                if (getCategoryQuery().length() != 0) {
//                    query = query + " and " + getSubCategoryQuery();
//                } else {
//                    query = query + getSubCategoryQuery();
//                }
//            }
//            CheckNetworkStatus status = new CheckNetworkStatus(this);
//            if (status.isConnected() != null) {
//                progressBar.show();
//                new CustomVolleyRequest.Builder()
//                        .with(this)
//                        .setUrl(URL + Constants.LoadInDetailPHP)
//                        .setTag(Constants.LoadInDetailTag)
//                        .setKeys(Constants.LoadInDetailRequestKeys)
//                        .setValues(new String[]{lih_ID, query,LoginSharedPref.getRouteId(),getString(R.string.datakey)})
//                        .setListener(this)
//                        .start();
//            } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.LoadInDetailTag, null);
//            }
//        }
//        else{
//            CheckNetworkStatus status = new CheckNetworkStatus(this);
//            if (status.isConnected() != null) {
//                progressBar.show();
//                loadInDetailPhpCall();
//            } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.LoadInDetailTag, null);
//            }
//        }
//    }
//    private String getCategoryQuery() {
//        String query = "";
//        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("LoadIn", getString(R.string.flt_type_cat));
//        for (int i = 0; i < filterCatData.size(); i++) {
//            //if (filterByCategoryArrayLists.get(i).getSelect()) {
//            if (query.length() == 0) {
//                query = String.format("%s%s", query, filterCatData.get(i).getFltID());
//            } else {
//                query = query + "," + filterCatData.get(i).getFltID();
//            }
//            //  }
//        }
//
//        if (query.length() == 0) {
//            return "";
//        } else {
//            return "prd_cat_ID in (" + query + ")";
//        }
//    }
//    private String getSubCategoryQuery() {
//        String query = "";
//        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("LoadIn", getString(R.string.flt_type_subcat));
//        for (int i = 0; i < filterSubCatData.size(); i++) {
//            //  if (filterBySubCategoryArrayLists.get(i).getSelect()) {
//            if (query.length() == 0) {
//                query = String.format("%s%s", query, filterSubCatData.get(i).getFltID());
//            } else {
//                query = query + "," + filterSubCatData.get(i).getFltID();
//            }
//            //   }
//        }
//
//        if (query.length() == 0) {
//            return "";
//        } else {
//            return "prd_sct_ID in (" + query + ")";
//        }
//
//    }
    private void filteredData() {

        if (FilterTableAdapter.getAllFiltersForPage("LoadIn", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("LoadIn", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<LoadInDetailsArrayList> list = new ArrayList<>();
            for (int i = 0; i < item_list.size(); i++) {
                LoadInDetailsArrayList model = item_list.get(i);
                if (isCategoryExists(model.getCatId()) || isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            loadInItemsAdapter.updateList(list);
            if (progressBar != null && progressBar.isShowing()){
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            if (FilterTableAdapter.getAllFiltersForPage("LoadIn", getString(R.string.flt_type_cat)).size() > 0 ||
                    FilterTableAdapter.getAllFiltersForPage("LoadIn", getString(R.string.flt_type_subcat)).size() > 0) {
                ivDot.setVisibility(View.VISIBLE);
            }
        } else {

            loadInDetailPhpCall();


            loadInItemsAdapter.updateList(item_list);
            if (item_list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            ivDot.setVisibility(View.INVISIBLE);


        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("LoadIn", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("LoadIn", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }


    @Override
    public void LoadInConfirm(String comment, Bitmap img) {
        try{
        if (!(isFinishing()) && !progressBar.isShowing()) {
            progressBar.setCancelable(false);
            progressBar.show();
        }
        insertLoadInCall(comment, img);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void StartSuccessful(String cus_id, String transaction_Id, String startType, ArrayList<ReasonModel> reasonModel, String key, String pass,ArrayList<ReasonModel> reasonModel2) {

    }

    @Override
    public void ExitSuccessful(String cus_id, String transaction_Id) {

    }

    @Override
    public void RejectSuccessful(ArrayList<ReasonModel> reasonModel) {
        try{
        if (!(isFinishing()) && !progressBar.isShowing()) {
            progressBar.setCancelable(false);
            progressBar.show();
        }
        RejectLoadIn(reasonModel.get(0).getId());
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void unScheduleData(String cus_id, String transaction_Id, String startType, ArrayList<ReasonModel> reasonModel) {

    }

    @Override
    public void sequenceapprovalpage(String custid, String custcode, String cusname, String cusnamearb, String transcount, String trnid) {

    }

    @Override
    public void unScheduleDataApproval(String cus_id, String transaction_Id, String startType) {

    }

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<LoadInDetailsArrayList> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            LoadInDetailsArrayList model = item_list.get(i);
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
        loadInItemsAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
    }
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if(resultCode == RESULT_OK) {
                try {

                    String Huom, HuomVal, Luom, LuomVal, AdjHuom, AdjHuomVal, AdjLuom, AdjLuomVal, reasonId,hPrice,lPrice;
                    String Index;
                    Huom = data.getStringExtra("Huom");
                    HuomVal = data.getStringExtra("HuomVal");
                    Luom = data.getStringExtra("Luom");
                    LuomVal = data.getStringExtra("LuomVal");
                    AdjHuom = data.getStringExtra("AdjHuom");
                    AdjHuomVal = data.getStringExtra("AdjHuomVal");
                    AdjLuom = data.getStringExtra("AdjLuom");
                    AdjLuomVal = data.getStringExtra("AdjLuomVal");
                    Index = data.getStringExtra("Index");
                    reasonId = data.getStringExtra("reasonId");
                    hPrice = data.getStringExtra("higher_price");
                    lPrice = data.getStringExtra("lower_price");
                    confirmData(AdjHuom, AdjLuom, AdjHuomVal, AdjLuomVal, Huom, Luom, HuomVal, LuomVal, Integer.parseInt(Index), Integer.parseInt(Index), reasonId,hPrice,lPrice);
                } catch (Exception ex) {
                    ex.printStackTrace();
                    StackTraceElement element = ex.getStackTrace()[0];
                    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                    String fullMessage = String.valueOf(ex) + "\n" + location;
                    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
                }

                //   confirmData(adjh, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos, int index) {
                //  confirmData(Huom,Luom,HuomVal,LuomVal,AdjHuom,AdjLuom,AdjHuomVal,AdjLuomVal,Integer.parseInt(Index),Integer.parseInt(Index));
            }
        }
    }

    private void confirmData(String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom,
                             String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos,
                             int index,String reasonId,String hPrice,String lPrice) {
        try {
            item_list.get(index).setAdj_H_UOM(adjHUom);
            item_list.get(index).setAdj_L_UOM(adjLUom);
//            int adjHqty =  Math.abs(Integer.parseInt(item_list.get(index).getFinal_H_Qty()) -Integer.parseInt(LoadInHQty));
//            int adjLqty =  Math.abs(Integer.parseInt(item_list.get(index).getFinal_L_Qty()) -Integer.parseInt(LoadInLQty));
            item_list.get(index).setLid_AdjHigherQty(String.valueOf(adjHQty));
            item_list.get(index).setLid_AdjLowerQty(String.valueOf(adjLQty));
            item_list.get(index).setFinal_H_UOM(LoadInHUom);
            item_list.get(index).setFinal_L_UOM(LoadInLUom);
            item_list.get(index).setFinal_H_Qty(LoadInHQty);
            item_list.get(index).setFinal_L_Qty(LoadInLQty);
//            item_list.get(index).setHigherPrice(hPrice);
//            item_list.get(index).setLowerPrice(lPrice);
//            item_list.get(index).setLI_H_UOM(LoadInHUom);
//            item_list.get(index).setLI_L_UOM(LoadInLUom);
//            item_list.get(index).setLI_H_Qty(LoadInHQty);
//            item_list.get(index).setLI_L_Qty(LoadInLQty);
            item_list.get(index).setReasonId(reasonId);

            loadInItemsAdapter.notifyDataSetChanged();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

        // finalQtyChcking();
    }
    public void customersequenceinsertion() {
        try{

        ArrayList<CustomerDataModel> list = CustomerTableAdapter.getAllRouteCustomersforseq();
        if (list.size() != 0) {
            ArrayList<CustomerSequenceDataModel> seqmodel = new ArrayList<>();
            int j=0;
            for (int i = 0; i < list.size(); i++) {
                CustomerSequenceDataModel model = new CustomerSequenceDataModel();
                model.setCusID(list.get(i).getCus_ID());
                if(list.get(i).getIsScheduled().equals("Y")) {
                    model.setSeqno(j + 1);
                    j=j+1;
                }
                else
                {
                    model.setSeqno(0);
                }
                seqmodel.add(model);

            }
            long k= CustomerSequenceTableAdapter.insertCustomerSequence(seqmodel);
        }
        finish();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

}