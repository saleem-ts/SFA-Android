package com.product.sfa.inventory.loadin.loadindetails;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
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
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;
import com.product.sfa.FilterActivity;
import com.product.sfa.customer.customeroperation.NoTransactionReasonFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.inventory.EmployeeCodeFragment;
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
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;

import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.LoadDetailsDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashSet;

import static com.product.sfa.utils.MyApplication.URL;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.customerItemPHP;
import static com.product.sfa.utils.volley.Constants.customerItemRequestKeys;
import static com.product.sfa.utils.volley.Constants.customerItemTag;

import static com.product.sfa.utils.volley.Constants.routeCustomerPHP;
import static com.product.sfa.utils.volley.Constants.routeCustomerRequestKeys;
import static com.product.sfa.utils.volley.Constants.routeCustomerTag;

public class LoadInDetailsActivity extends AppCompact implements LoadInConfirmFragmentListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners, LoadInDetailsListener, CustomerStartListener {
    public ProgressBar progressBar;
    ImageView ivBack, ivSearch, ivClear;
    ImageView ivDot, ivFilter;
    Button btnConfirm,btnReject;
    RelativeLayout rlTitle, rlBack;
    EditText etSearch;
    String NeedDownload;
    ProgressBar pbDownload;
    String geoCodeNew="";
    String comment1;
    Bitmap SignImageBitmap;
    TextView tvTransactionId, tvActivityTitle, tvDate, tvTime, tv_cs_phone, tvNoData;
    View albView, albView2;
    Handler handler = new Handler();

    private static final int REQUEST_CODE =121;
    private FusedLocationProviderClient fusedLocationClient;

    LoadInHomeIntentParcelable loadInHomeIntentParcelable;
    LanguageManager languageManager;
    int fragmentCount = 0;
    LoadInDetailFragment dialogFragment;
    private ArrayList<LoadInDetailsArrayList> item_list = new ArrayList<>();
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    private RecyclerView rvItems;
    private LoadInDetailsAdapter loadInItemsAdapter;
    private LogFile logFile;
    private String transactionId, date, time, status, status1, lih_ID, emp_ID,loadStatusManualUpdateFlag;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    Animation fadeInAnimation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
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
            TempSerialAdjustTableAdapter.init(this);
            fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_load_in_details);
            TempSerialAdjustTableAdapter.deleteDetail();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();

            TempLoadInDetailTableAdapter.deleteDetail();
            getLocation();
            loadInDetailPhpCall();
//        setCategorySpinner();
            //  getCustomerData();
//        lin_contact.setOnClickListener(view -> {
//            expandableLayout.toggle();
//        });
            listener();
            //setSpinnerCategory();
            //setSpinnerItems();
//        fontSizeAssign(screenTextSize);
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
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

//        if (!(isFinishing()) && !progressBar.isShowing()) {
//            progressBar.setCancelable(false);
//            progressBar.show();
//        }
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                // loadItemMasterData();
//                filteredData();
            }
        }, 1);
    }
//    private void getCustomerData() {
//        for (int i = 0; i < item_name.length; i++) {
//            LoadInItemsArrayList model = new LoadInItemsArrayList();
//            model.setItem_name(item_name[i]);
//            model.setCslo_qty(cslo_qty[i]);
//            model.setCsadj_qty(csadj_qty[i]);
//            model.setCsfin_qty(csfin_qty[i]);
//            model.setOrdered_case_no(ordered_case_no[i]);
//            item_list.add(model);
//
//        }
//        loadInItemsAdapter.notifyDataSetChanged();
//
//    }

    private void getLocation() {

        try {


            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, REQUEST_CODE);
                return;
            }

            fusedLocationClient.getLastLocation()
                    .addOnSuccessListener(this, new OnSuccessListener<Location>() {
                        @Override
                        public void onSuccess(Location location) {
                            if (location != null) {
                                double latitude = location.getLatitude();
                                double longitude = location.getLongitude();
                                Log.d("Location", "Latitude: " + latitude + ", Longitude: " + longitude);
                                geoCodeNew = "" + latitude + "," + longitude;
                                // Do something with the location
                            }
                        }
                    });
        }
        catch (Exception ex)
        {
            geoCodeNew = "";
        }
    }



    @Override
    protected void onPause() {
        super.onPause();
//        if (progressBar != null && progressBar.isShowing()){
//            progressBar.dismiss();
//        }
    }


    @Override
    public void onBackPressed() {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit", null);

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
//        if (progressBar != null && progressBar.isShowing()){
//            progressBar.dismiss();
//        }
        FilterTableAdapter.clearAllFiltersForPage("LoadIn");
    }

    private void setCategorySpinner() {
        categoryList = new ArrayList<>();
        ArrayList<CategoryDataModel> cateList = CategoryTableAdapter.getAllCategoryItems();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.all_category));
        categoryList.add(dataModel);
        for (int i = 0; i < cateList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(cateList.get(i).getId());
            if (languageManager.getLang().equals("en")) {
                data.setName(cateList.get(i).getName());
            } else if (languageManager.getLang().equals("ar")) {
                data.setName(cateList.get(i).getCatArabicName());
            }
            categoryList.add(data);
        }

        categoryAdapter = new SpinnerAdapter(LoadInDetailsActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);

    }

    private void setsubCatSpinner() {
        subCatList = new ArrayList<>();
        ArrayList<SubCategoryDataModel> subCateList = SubCategoryTableAdapter.getAllSubCatWithCatID(categoryList.get(categorySpinner.getSelectedItemPosition()).getId());
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.all_Subcategory));
        subCatList.add(dataModel);
        for (int i = 0; i < subCateList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(subCateList.get(i).getId());
            if (languageManager.getLang().equals("en")) {
                data.setName(subCateList.get(i).getName());
            } else if (languageManager.getLang().equals("ar")) {
                data.setName(subCateList.get(i).getSubArabicName());
            }
            subCatList.add(data);
        }

        subCatAdapter = new SpinnerAdapter(LoadInDetailsActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }

    private void cast() {
        try {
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
        lih_ID = loadInHomeIntentParcelable.getLih_ID();
        emp_ID = loadInHomeIntentParcelable.getEmpID();
        loadStatusManualUpdateFlag = loadInHomeIntentParcelable.getLoadStatusManualUpdateFlag();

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
        } else if (loadInHomeIntentParcelable.getStatus().equals("LD")) {
            btnConfirm.setVisibility(View.GONE);
            btnReject.setVisibility(View.GONE);
        } else {

            if (loadInHomeIntentParcelable.getLoadStatusManualUpdateFlag().equals("Y")) {
                btnConfirm.setVisibility(View.GONE);
                btnReject.setVisibility(View.GONE);
            }
            else {
                btnConfirm.setVisibility(View.GONE);
                btnReject.setVisibility(View.GONE);
                btnConfirm.setVisibility(View.VISIBLE);
                btnConfirm.setText(R.string.confirm);
                if (LoginSharedPref.getEnableLoadRejection().equals("Y")) {
                    btnReject.setVisibility(View.VISIBLE);
                } else {
                    btnReject.setVisibility(View.INVISIBLE);
                }
            }
        }
}catch (Exception ex) {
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
        rvItems = findViewById(R.id.rv_items_loadin_details);
        setCustomerLayoutManager();
        loadInItemsAdapter = new LoadInDetailsAdapter(this, item_list);
        rvItems.setAdapter(loadInItemsAdapter);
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

//        rl_customer_details.setOnClickListener(view -> {
//            expandableLayout.toggle();
//        });
        /*
        ivFilter.setOnClickListener(v -> {
            FilterFragment menuDialog = new FilterFragment();
            menuDialog.show(getSupportFragmentManager(), "MenuAlert");
        });
         */
        rlBack.setOnClickListener(view -> {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit", null);

        });
//        rlTitle.setOnClickListener(view -> {
//            LoadInDetailFragment menuDialog = new LoadInDetailFragment();
//            menuDialog.show(getSupportFragmentManager(), "MenuAlert");
//        });

        btnConfirm.setOnClickListener(view -> {
            btnConfirm.startAnimation(fadeInAnimation);

            String itemNullFlag = "0",itemUomNullFlag = "0";
            boolean hasZeroQtyItem = false;
            for(int i=0;i<item_list.size();i++) {
                if (String.valueOf(RouteItemsTableAdapter.IsItemExistsInDb(item_list.get(i).getLid_prd_ID())).equals("0")) {
                    itemNullFlag = "1";

                }
                if((!(item_list.get(i).getLI_H_UOM().equals("0"))) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(item_list.get(i).getLI_H_UOM(),item_list.get(i).getLid_prd_ID())).equals("0") || ((!(item_list.get(i).getLI_L_UOM().equals("0"))) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(item_list.get(i).getLI_L_UOM(),item_list.get(i).getLid_prd_ID())).equals("0"))){
                    itemUomNullFlag = "1";

                }
                if((!(Double.parseDouble(item_list.get(i).getLI_H_Qty())==0) && item_list.get(i).getLI_H_UOM().equals("0")) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(item_list.get(i).getLI_H_UOM(),item_list.get(i).getLid_prd_ID())).equals("0") || ((!(Double.parseDouble(item_list.get(i).getLI_L_Qty())==0) && item_list.get(i).getLI_L_UOM().equals("0")) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(item_list.get(i).getLI_L_UOM(),item_list.get(i).getLid_prd_ID())).equals("0"))){
                    itemUomNullFlag = "1";

                }
                if((!(Double.parseDouble(item_list.get(i).getLI_H_Qty())==0) && item_list.get(i).getLI_H_UOM().equals("0")) && !(String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(item_list.get(i).getLI_H_UOM(),item_list.get(i).getLid_prd_ID()))).equals("0") || ((!(Double.parseDouble(item_list.get(i).getLI_L_Qty())==0) && item_list.get(i).getLI_L_UOM().equals("0")) && !(String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(item_list.get(i).getLI_L_UOM(),item_list.get(i).getLid_prd_ID()))).equals("0"))){
                    itemUomNullFlag = "1";

                }
                // quantity check
                String hQty = String.valueOf(item_list.get(i).getLI_H_Qty()).trim();
                String lQty = String.valueOf(item_list.get(i).getLI_L_Qty()).trim();

                if ((Double.parseDouble(hQty)<=0 || hQty.isEmpty()) && (Double.parseDouble(lQty)==0 || lQty.isEmpty())) {
                    hasZeroQtyItem = true;
                    break;
                }
            }
            if (hasZeroQtyItem) {
                showAlertDialog("",
                        getResources().getString(R.string.An_item_with_a_quantity_of_zero_was_found_Please_review_the_red_colored_items_in_the_list_and_coordinate_with_the_backend_team),
                        getResources().getString(R.string.ok), "", "error", null);
            }
            else if(itemNullFlag.equals("1") && itemUomNullFlag.equals("1")){

                showAlertDialog("", getResources().getString(R.string.Item_and_uom_not_exist), getResources().getString(R.string.ok), "", "error", null);
            }
            else if(itemNullFlag.equals("1")) {

                showAlertDialog("", getResources().getString(R.string.Item_not_exist), getResources().getString(R.string.ok), "", "error", null);
            }
            else if(itemUomNullFlag.equals("1")) {

                showAlertDialog("", getResources().getString(R.string.Item_uom_not_exist), getResources().getString(R.string.ok), "", "error", null);
            }
            else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_complete_loadin), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm", null);
            }

        });
        btnReject.setOnClickListener(view -> {
            btnReject.startAnimation(fadeInAnimation);
             showAlertDialog(getResources().getString(R.string.Alert), getResources().getString(R.string.Do_you_want_to_reject_loadin), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Reject", null);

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
        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                setsubCatSpinner();

                spinnerFilter(categoryList.get(position).getId(), "");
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
                    ActivityCompat.requestPermissions(LoadInDetailsActivity.this, new String[]{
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
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            String id = LoginSharedPref.getRouteId();
//            new CustomVolleyRequest.Builder()
//                    .with(this)
//                    .setUrl(URL + Constants.LoadInDetailPHP)
//                    .setTag(Constants.LoadInDetailTag)
//                    .setKeys(Constants.LoadInDetailRequestKeys)
//                    .setValues(new String[]{lih_ID, "", LoginSharedPref.getRouteId(), getString(R.string.datakey)})
//                    // .setValues(new String[]{"557", "", "1", getString(R.string.datakey)})
//                    .setListener(this)
//                    .setLogfile(true)
//                    .start();

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.LoadInDetailWebSerivcePHP)
                    .setTag(Constants.LoadInDetailWebSerivceTag)
                    .setKeys(Constants.LoadInDetailWebSerivceRequestKeys)
                    .setValues(new String[]{lih_ID,LoginSharedPref.getRouteId()})
                    // .setValues(new String[]{"557", "", "1", getString(R.string.datakey)})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
    } else {
            setCategorySpinner();
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", Constants.UserListTag, null);
        }

    }


//    private void handleResponseLoadInDetail(String response) {
//        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadInDetailJson, Constants.JSON_ARRAY_RESULT);
//
//        if (res.length > 0) {
//            clearData();
//            int i = 0;
//  //          for (String[] re : res) {
//
//                try {
//
//                    JSONObject jsonObject = new JSONObject(response);
//                    JSONArray resultArray = jsonObject.getJSONArray("result");
//                    TempLoadInDetailTableAdapter.insertData(String.valueOf(resultArray));
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }
//
////                LoadInDetailsArrayList model = new LoadInDetailsArrayList();
////                model.setLid_prd_ID(re[0]);
////                model.setPrd_Name(re[1]);
////                model.setPrd_NameArabic(re[2]);
////                model.setPrd_Code(re[3]);
////                model.setLid_ID(re[4]);
////                model.setEndStock_H_UOM(re[5]);
////                model.setLod_EndStock_H_Qty(re[6]);
////                model.setEndStock_L_UOM(re[7]);
////                model.setLod_EndStock_L_Qty(re[8]);
////                model.setFresh_H_UOM(re[9]);
////                model.setFresh_HigherQty(re[10]);
////                model.setFresh_L_UOM(re[11]);
////                model.setFresh_LowerQty(re[12]);
////                model.setFinal_H_UOM(re[13]);
////                model.setFinal_H_Qty(re[14]);
////                model.setFinal_L_UOM(re[15]);
////                model.setFinal_L_Qty(re[16]);
////                model.setAdj_H_UOM(re[17]);
////                model.setAdj_L_UOM(re[18]);
////                model.setLid_AdjHigherQty(re[19]);
////                model.setLid_AdjLowerQty(re[20]);
////                model.setLI_H_UOM(re[21]);
////                model.setLI_H_Qty(re[22]);
////                model.setLI_L_UOM(re[23]);
////                model.setLI_L_Qty(re[24]);
////                model.setCatId(re[25]);
////                model.setSubCatId(re[26]);
////                model.setIndex(String.valueOf(i));
////                i++;
////                item_list.add(model);
//
//
////            }
//
//            try {
//
//
//                item_list.addAll(TempLoadInDetailTableAdapter.getAllBatchData());
//            }
//            catch (Exception ex)
//            {
//
//            }
//
//            loadInItemsAdapter.notifyDataSetChanged();
//            loadInItemsAdapter.updateList(item_list);
//
//            if (item_list.size() == 0) {
//                tvNoData.setVisibility(View.VISIBLE);
//            } else {
//                tvNoData.setVisibility(View.GONE);
//            }
//            if (progressBar != null && progressBar.isShowing()){
//                progressBar.dismiss();
//            }
//        } else {
//            if (logFile != null) {
//                logFile.generateHeadLineLog(Constants.LoadInDetailTag);
//                logFile.generateKeyValueLog("Response", response);
//
//            }
//            if (progressBar != null && progressBar.isShowing()){
//                progressBar.dismiss();
//            }
//        }
//    }

    private void handleResponseLoadInDetail(String response) {
        try {
            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadInDetailWebSerivceJson, Constants.JSON_ARRAY_RESULT);
            if (res.length > 0) {
                clearData();
                int i = 0;
                for (String[] re : res) {
                    LoadInDetailsArrayList model = new LoadInDetailsArrayList();
                    model.setLid_prd_ID(re[0]);
                    model.setPrd_Name(re[1]);
                    model.setPrd_NameArabic(re[2]);
                    model.setPrd_Code(re[3]);
                    model.setLid_ID(re[4]);
                    model.setEndStock_H_UOM(re[5]);
                    model.setLod_EndStock_H_Qty(re[6]);
                    model.setEndStock_L_UOM(re[7]);
                    model.setLod_EndStock_L_Qty(re[8]);
                    model.setFresh_H_UOM(re[9]);
                    model.setFresh_HigherQty(re[10]);
                    model.setFresh_L_UOM(re[11]);
                    model.setFresh_LowerQty(re[12]);
                    model.setFinal_H_UOM(re[13]);
                    model.setFinal_H_Qty(re[14]);
                    model.setFinal_L_UOM(re[15]);
                    model.setFinal_L_Qty(re[16]);
                    model.setAdj_H_UOM(re[17]);
                    model.setAdj_L_UOM(re[18]);
                    model.setLid_AdjHigherQty(re[19]);
                    model.setLid_AdjLowerQty(re[20]);
                    model.setLI_H_UOM(re[21]);
                    model.setLI_H_Qty(re[22]);
                    model.setLI_L_UOM(re[23]);
                    model.setLI_L_Qty(re[24]);
                    model.setCatId(re[25]);
                    model.setSubCatId(re[26]);
                    model.setIndex(String.valueOf(i));
                    model.setSpec(re[28]);
                    model.setWeighingItem(re[29]);
                    model.setLih_id(lih_ID);
                    model.setStatus(status);
                    i++;
                    item_list.add(model);


                }
                loadInItemsAdapter.notifyDataSetChanged();

                if (item_list.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
                    btnConfirm.setVisibility(View.INVISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                }
                ArrayList<BatchArrayList> globalBatchArray = new ArrayList<>();
                for (String[] re : res) {
                    String batchJson = "{\"BatchSerial\":" + re[27] + "}";
//                    if (re[28].equals("Y")) {
                        ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                        String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.SelBatchJson,
                                Constants.JSON_ARRAY_BATCH);
                        for (int j = 0; j < resNew.length; j++) {
                            BatchArrayList model1 = new BatchArrayList();
                            model1.setDspSerialId(resNew[j][9]);
                            model1.setDspDetailId(resNew[j][1]);
                            model1.setItemId(re[0]);
                            model1.setBatch_Code(resNew[j][2]);
                            model1.setBatch_Date(resNew[j][3]);
                            model1.setBatch_Uom(resNew[j][4]);
                            model1.setSysQty(resNew[j][5]);
                            model1.setAdjQty(resNew[j][6]);
                            model1.setLiQty(resNew[j][7]);
                            model1.setLih_id(lih_ID);
                            model1.setSpec(re[28]);
                            model1.setWeighingItem(re[29]);
                            //model1.setLineNumber(re[23]);
                            batchArray.add(model1);

                        }
                        if (re[28].equals("Y") || re[28].equals("S")) {
                            globalBatchArray.addAll(batchArray);
                        }
//                        else if (re[28].equals("S")) {
//                            LoadInSerialTableAdapter.insertAllSerialData(batchArray);
//                        }
//                    }

                }
                if (globalBatchArray.size() > 0) {
                    LoadInBatchTableAdapter.insertAllBatchData(globalBatchArray);
                }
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
        }catch (Exception e) {
            e.printStackTrace();
            if (logFile != null) {
                logFile.generateHeadLineLog("Load in batch details php : " + Constants.LoadInDetailWebSerivcePHP);
                logFile.generateKeyValueLog("response", response);
                logFile.generateKeyValueLog("exception", e.toString());
            }

        }
    }


    public void insertVanStockPhp() {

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
                .setUrl(URL + Constants.InsLoadInPHP)
                .setTag(Constants.InsLoadInTag)
                .setKeys(Constants.InsLoadInRequestKeys)
                .setValues(new String[]{lih_ID, getLoadInItemsJson(), loadInHomeIntentParcelable.empID, getStatus(), LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(),sign,commnt,getItemBatchInfo(),geoCodeNew,getString(R.string.datakey)})
                .setListener(this)
                .setLogfile(true)
                .setFullResponsePrint(true)
                .setExcludePrinting("Signature")
                .start();


    }

    public void RejectLoadIn(String reasonId) {


        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.InsloadInRejectPHP)
                .setTag(Constants.InsloadInRejectTag)
                .setKeys(Constants.InsloadInRejectRequestKeys)
                .setValues(new String[]{lih_ID,reasonId,getString(R.string.datakey)})
                .setListener(this)
                .setLogfile(true)
                .start();


    }


    private String getLoadInItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < item_list.size(); i++) {
            obj = new JSONObject();
            try {

                obj.put("Adj_H_UOM", item_list.get(i).getAdj_H_UOM());
                obj.put("Adj_H_Qty", item_list.get(i).getLid_AdjHigherQty());
                obj.put("Adj_L_UOM", item_list.get(i).getAdj_L_UOM());
                obj.put("Adj_L_Qty", item_list.get(i).getLid_AdjLowerQty());
                obj.put("LI_H_UOM", item_list.get(i).getLI_H_UOM());
                obj.put("LI_H_Qty", item_list.get(i).getLI_H_Qty());
                obj.put("LI_L_UOM", item_list.get(i).getLI_L_UOM());
                obj.put("LI_L_Qty", item_list.get(i).getLI_L_Qty());
                obj.put("Final_H_UOM", item_list.get(i).getFinal_H_UOM());
                obj.put("Final_L_UOM", item_list.get(i).getFinal_L_UOM());
                obj.put("Final_H_Qty", item_list.get(i).getFinal_H_Qty());
                obj.put("Final_L_Qty", item_list.get(i).getFinal_L_Qty());
                obj.put("lidID", item_list.get(i).getLid_ID());
                obj.put("prdID", item_list.get(i).getLid_prd_ID());
                obj.put("Opn_HUOM", item_list.get(i).getEndStock_H_UOM());
                obj.put("Opn_HQty", item_list.get(i).getLod_EndStock_H_Qty());
                obj.put("Opn_LUOM", item_list.get(i).getEndStock_L_UOM());
                obj.put("Opn_LQty", item_list.get(i).getLod_EndStock_L_Qty());
                obj.put("HigherPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(item_list.get(i).getLid_prd_ID(),item_list.get(i).getFinal_H_UOM()));
                obj.put("LowerPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(item_list.get(i).getLid_prd_ID(),item_list.get(i).getFinal_L_UOM()));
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
            if(item_list.get(i).getWeighingItem().equals("Y")){
                if ((((Double.parseDouble(item_list.get(i).getLid_AdjHigherQty())) > 0 && !loadInHomeIntentParcelable.getStatus().equals("D")) ||
                        ((Double.parseDouble(item_list.get(i).getLid_AdjLowerQty())) > 0 && !loadInHomeIntentParcelable.getStatus().equals("D")))) {
                    flag = "D";
                }
            }
            else {
                if ((((Integer.parseInt(item_list.get(i).getLid_AdjHigherQty())) > 0 && !loadInHomeIntentParcelable.getStatus().equals("D")) ||
                        ((Integer.parseInt(item_list.get(i).getLid_AdjLowerQty())) > 0 && !loadInHomeIntentParcelable.getStatus().equals("D")))) {
                    flag = "D";
                }
            }
        }
        return flag;
    }

    private String getItemBatchInfo() {
        JSONArray jsonArray = new JSONArray();//null;
        try {
            ArrayList<BatchArrayList> data = LoadInBatchTableAdapter.getAllBatchDataForUpload(lih_ID);


            JSONObject obj;
            jsonArray = new JSONArray();
            for (int i = 0; i < data.size(); i++) {
                obj = new JSONObject();
                try {

                    obj.put("DisDetailId", data.get(i).getDspDetailId());
                    obj.put("Number", data.get(i).getBatch_Code());
                    obj.put("AdjustedQty", data.get(i).getAdjQty());
                    obj.put("LoadInQty", data.get(i).getLiQty());
                    obj.put("prdID", data.get(i).getItemId());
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
        if (String.valueOf(tag).equals("Confirm")) {
            if (loadInHomeIntentParcelable.getStatus().equals("D")) {
                Bundle bundle = new Bundle();
                bundle.putString("pageType", Variables.LOAD_IN_DISCREPANCY);
                bundle.putString("NeedDownload", NeedDownload);
                EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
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
                        getLocation();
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
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("ConfirmA")) {
            if (loadInHomeIntentParcelable.getStatus().equals("D")) {
                Bundle bundle = new Bundle();
                bundle.putString("pageType", Variables.LOAD_IN_DISCREPANCY);
                bundle.putString("NeedDownload", NeedDownload);
                EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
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
                        getLocation();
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
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.LoadInDetailWebSerivceTag: {

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.LoadInDetailWebSerivceTag);
                        logFile.generateKeyValueLog("Response", response);

                    }

                    tvNoData.setVisibility(View.VISIBLE);
                    clearData();
                    loadInItemsAdapter.notifyDataSetChanged();
                    setCategorySpinner();
                    btnConfirm.setVisibility(View.INVISIBLE);
                    btnReject.setVisibility(View.INVISIBLE);

                }
                else {
                    setCategorySpinner();
                    tvNoData.setVisibility(View.GONE);

                    clearData();

                    loadInItemsAdapter.notifyDataSetChanged();
                    handleResponseLoadInDetail(response);
                }
                if (FilterTableAdapter.getAllFiltersForPage("LoadIn", getString(R.string.flt_type_cat)).size() > 0 ||
                        FilterTableAdapter.getAllFiltersForPage("LoadIn", getString(R.string.flt_type_subcat)).size() > 0) {

                    ivDot.setVisibility(View.VISIBLE);
                } else {
                    ivDot.setVisibility(View.INVISIBLE);
                }
                break;
            }
            case Constants.LoadInDetailTag: {

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.LoadInDetailTag);
                        logFile.generateKeyValueLog("Response", response);

                    }

                    tvNoData.setVisibility(View.VISIBLE);
                    clearData();
                    loadInItemsAdapter.notifyDataSetChanged();
                    setCategorySpinner();

                }
                else {
                    setCategorySpinner();
                    tvNoData.setVisibility(View.GONE);

                    clearData();

                    loadInItemsAdapter.notifyDataSetChanged();

                    handleResponseLoadInDetail(response);
                }
                if (FilterTableAdapter.getAllFiltersForPage("LoadIn", getString(R.string.flt_type_cat)).size() > 0 ||
                        FilterTableAdapter.getAllFiltersForPage("LoadIn", getString(R.string.flt_type_subcat)).size() > 0) {

                    ivDot.setVisibility(View.VISIBLE);
                } else {
                    ivDot.setVisibility(View.INVISIBLE);
                }
                break;
            }
            case Constants.InsLoadInTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }

                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadInTag, null);

                }
                else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsLoadInJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {

                            if (res[0][1].contains("Success")) {

                            /*
                            if(NeedDownload.equals("Y")){
                                pbDownload.show();
                                pbDownload.setDescription("Downloading details...");
                                downloadCustomer();
                            }

                            else{
                                pbDownload.show();
                                pbDownload.setDescription("Downloading  details...");
                                downloadDeliveryHeader();
                            }

                             */
                                if ((status.equals("DD") && (!getStatus().equals("D"))) || status.equals("D")) {

                                    LoadHeaderDataModel model = new LoadHeaderDataModel();
                                    model.setLih_TransID(transactionId);
                                    model.setDate(date);
                                    model.setTime(time);
                                    model.setStatus("LD");
                                    model.setLih_ID(lih_ID);
                                    if (LoginSharedPref.getEnableLoadinSign().equals("Y")) {
                                        if (SignImageBitmap == null) {
                                            model.setSignature(null);
                                        } else {
                                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
                                            SignImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                                            byte[] byteArray2 = stream.toByteArray();
                                            SignImageBitmap = null;
                                            String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                                            model.setSignature(encoded2);
                                        }

                                        model.setComment(comment1);

                                    } else {
                                        model.setSignature(null);
                                        model.setComment("");
                                    }
                                    int lih_head_ID = LoadHeaderTableAdapter.IsLoadAlreadyAdded(model.getLih_ID());
                                    if (lih_head_ID == 0) {
                                        int pkey = LoadHeaderTableAdapter.insertAllLoadHeaderDetails(model);
                                        if (pkey > 0) {
                                            //DeliveryHeaderTableAdapter.updateIsUpdateStatus(dsp_id, "Y");
                                            ArrayList<LoadDetailsDataModel> Dmodel = new ArrayList<>();
                                            for (int i = 0; i < item_list.size(); i++) {
                                                LoadDetailsDataModel list = new LoadDetailsDataModel();
                                                list.setLoad_header_id(String.valueOf(pkey));
                                                list.setLoad_id(item_list.get(i).getLid_ID());
                                                list.setItem_id(item_list.get(i).getLid_prd_ID());
                                                list.setSys_hi_qty(item_list.get(i).getFinal_H_Qty());
                                                list.setSys_lo_qty(item_list.get(i).getFinal_L_Qty());
                                                list.setSys_hi_uom(item_list.get(i).getFinal_H_UOM());
                                                list.setSys_lo_uom(item_list.get(i).getFinal_L_UOM());
                                                list.setAdj_hi_qty(item_list.get(i).getLid_AdjHigherQty());
                                                list.setAdj_lo_qty(item_list.get(i).getLid_AdjLowerQty());
                                                list.setAdj_hi_uom(item_list.get(i).getAdj_H_UOM());
                                                list.setAdj_lo_uom(item_list.get(i).getAdj_L_UOM());
                                                list.setLoadin_hi_qty(item_list.get(i).getLI_H_Qty());
                                                list.setLoadin_lo_qty(item_list.get(i).getLI_L_Qty());
                                                list.setLoadin_hi_uom(item_list.get(i).getLI_H_UOM());
                                                list.setLoadin_lo_uom(item_list.get(i).getLI_L_UOM());
                                                if(item_list.get(i).getWeighingItem().equals("Y")){
                                                    double Hloadinqty = Double.parseDouble(item_list.get(i).getLI_H_Qty());
                                                    double Lloadinqty = Double.parseDouble(item_list.get(i).getLI_L_Qty());
                                                    double HloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_H_UOM()));
                                                    double LloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_L_UOM()));
                                                    double totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
                                                    list.setLoadin_total_qty(String.valueOf(totLoadinQty));
                                                }else {
                                                    int Hloadinqty = Integer.parseInt(item_list.get(i).getLI_H_Qty());
                                                    int Lloadinqty = Integer.parseInt(item_list.get(i).getLI_L_Qty());
                                                    int HloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_H_UOM()));
                                                    int LloadinqtyUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_L_UOM()));
                                                    int totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);
                                                    list.setLoadin_total_qty(String.valueOf(totLoadinQty));
                                                }

                                                list.setOpen_hi_qty(item_list.get(i).getLod_EndStock_H_Qty());
                                                list.setOpen_lo_qty(item_list.get(i).getLod_EndStock_L_Qty());
                                                list.setOpen_hi_uom(item_list.get(i).getEndStock_H_UOM());
                                                list.setOpen_lo_uom(item_list.get(i).getEndStock_L_UOM());
                                                list.setFresh_hi_qty(item_list.get(i).getFresh_HigherQty());
                                                list.setFresh_lo_qty(item_list.get(i).getFresh_LowerQty());
                                                list.setFresh_hi_uom(item_list.get(i).getFresh_H_UOM());
                                                list.setFresh_lo_uom(item_list.get(i).getFresh_L_UOM());
                                                //int upc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId()));
                                                //Loggable.d("upc", "" + upc);
                                                //list.setUpc(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId()));
//                                        int qty = (Integer.parseInt(item_list.get(i).getCsLiQty()) * Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId())))
//                                                + Integer.parseInt(item_list.get(i).getPcLiQty());
//                                        list.setLoadin_total_qty(String.valueOf(qty));
//                                        int openqty = (Integer.parseInt(item_list.get(i).getCsOpnQty()) * Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId())))
//                                                + Integer.parseInt(item_list.get(i).getPcOpnQty());
//                                        list.setOpen_qty(String.valueOf(openqty));
//                                        int freshqty = (Integer.parseInt(item_list.get(i).getCsFreshQty()) * Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId())))
//                                                + Integer.parseInt(item_list.get(i).getPcFreshQty());
//                                        list.setFresh_qty(String.valueOf(freshqty));
                                                Dmodel.add(list);
                                            }

                                            LoadDetailsTableAdapter.insertAllLoadItemDetails(Dmodel);
                                            //ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                                            ArrayList<StockDataModel> Smodel = new ArrayList<>();
                                            for (int i = 0; i < item_list.size(); i++) {
                                                StockDataModel list = new StockDataModel();
                                                list.setItem_id(item_list.get(i).getLid_prd_ID());
                                                list.setWeighingItem(item_list.get(i).getWeighingItem());
                                                if(item_list.get(i).getWeighingItem().equals("Y")){
                                                    double higherupc = 0;
                                                    double lowwerupc = 0;

                                                    //uomList.clear();
                                                    higherupc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_H_UOM()));
                                                    lowwerupc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_L_UOM()));
                                                    //list.setCase_qty(item_list.get(i).getCsLiQty());
                                                    //list.setPiece_qty(item_list.get(i).getPcLiQty());
                                                    //int upc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId()));
                                                    //Loggable.d("upc", "" + upc);
                                                    //list.setUpc(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId()));
                                                    double qty = (Double.parseDouble(item_list.get(i).getLI_H_Qty()) * higherupc)
                                                            + (Double.parseDouble(item_list.get(i).getLI_L_Qty()) * lowwerupc);
                                                    list.setQuantity(String.valueOf(qty));
                                                }
                                                else {
                                                    int higherupc = 0;
                                                    int lowwerupc = 0;
                                                    //uomList.clear();
                                                    higherupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_H_UOM()));
                                                    lowwerupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_L_UOM()));
                                                    //list.setCase_qty(item_list.get(i).getCsLiQty());
                                                    //list.setPiece_qty(item_list.get(i).getPcLiQty());
                                                    //int upc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId()));
                                                    //Loggable.d("upc", "" + upc);
                                                    //list.setUpc(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getItemId()));
                                                    int qty = (Integer.parseInt(item_list.get(i).getLI_H_Qty()) * higherupc)
                                                            + (Integer.parseInt(item_list.get(i).getLI_L_Qty()) * lowwerupc);
                                                    list.setQuantity(String.valueOf(qty));
                                                }

                                                Smodel.add(list);
                                            }
                                            StockTableAdapter.insertAllStockDetails(Smodel);

                                            for (int i = 0; i < item_list.size(); i++) {
                                                if(item_list.get(i).getSpec().equals("Y")) {
                                                    ArrayList<BatchArrayList> model1 = LoadInBatchTableAdapter.getAllBatchData(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLih_id(),"Y");
                                                    StockBatchTableAdapter.insertAllBatchData(model1);
                                                  }
                                                else if(item_list.get(i).getSpec().equals("S")){
                                                    ArrayList<BatchArrayList> model2 = LoadInBatchTableAdapter.getAllSerialData(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLih_id());
                                                    StockBatchTableAdapter.insertAllBatchData(model2);

                                                }
////                                                else if(item_li  }st.get(i).getSpec().equals("S")){
//                                                    ArrayList<BatchArrayList> model1 = LoadInSerialTableAdapter.getAllSerialData(item_list.get(i).getLid_prd_ID(), item_list.get(i).getLih_id());
//                                                    StockSerialTableAdapter.insertAllSerialData(model1);
//                                                }
                                                // ArrayList<BatchArrayList> model1 = LoadInBatchTableAdapter.getAllBatchData(ItemId, dspId);


                                            }
                                        CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
                                        if (statusnew.isConnected() != null) {
                                            insertVanStockPhp();
                                        }

//                                    if (logFile != null) {
//
//                                    }

                                        } else {
                                            finish();
                                        }
                                    } else {
                                        finish();
                                    }
                                } else {

                                    finish();
                                }

                            } else {

                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                            }
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Load in data insertion" + Constants.InsLoadInPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }
                }
                break;
            }

            case Constants.InsloadInRejectTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadInTag, null);
                }
                else {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsloadInRejectJson, Constants.JSON_ARRAY_RESULT);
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
                            logFile.generateHeadLineLog("Load in reject php call : " + Constants.InsloadInRejectPHP);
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

            case routeCustomerTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        CustomerTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Route customer php" + Constants.routeCustomerPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }
                    }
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

            default:
                break;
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
    }

    @Override
    public void MinusPressed(int pos, int index, String val, String flag) {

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
    }


    @Override
    public void OpenPopup(int pos, int index) {
        if (!loadInHomeIntentParcelable.getStatus().equals("LD")) {
            FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
            Fragment prev = getSupportFragmentManager().findFragmentByTag("loadIn");
            if (prev != null) {
                ft.remove(prev);
            }
            ft.addToBackStack(null);
            dialogFragment = new LoadInDetailFragment();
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
            bundle.putString("Final_H_UOM", item_list.get(index).getFinal_H_UOM());
            bundle.putString("Final_H_Qty", item_list.get(index).getFinal_H_Qty());
            bundle.putString("Final_L_UOM", item_list.get(index).getFinal_L_UOM());
            bundle.putString("Final_L_Qty", item_list.get(index).getFinal_L_Qty());

            bundle.putString("Adj_H_UOM",  item_list.get(index).getLI_H_UOM());
            bundle.putString("Adj_L_UOM", item_list.get(index).getLI_L_UOM());
            bundle.putString("lid_AdjHigherQty", item_list.get(index).getLI_H_Qty());
            bundle.putString("lid_AdjLowerQty", item_list.get(index).getLI_L_Qty());
            bundle.putString("LI_H_UOM", item_list.get(index).getAdj_H_UOM());
            bundle.putString("LI_H_Qty", item_list.get(index).getLid_AdjHigherQty());
            bundle.putString("LI_L_UOM", item_list.get(index).getAdj_L_UOM());
            bundle.putString("LI_L_Qty", item_list.get(index).getLid_AdjLowerQty());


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
            bundle.putString("weighing_item", item_list.get(index).getWeighingItem());
            dialogFragment.setArguments(bundle);
            dialogFragment.show(getSupportFragmentManager(), "loadIn");
        }
    }

    @Override
    public void confirm(String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom,
                        String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos, int index) {
        item_list.get(index).setAdj_H_UOM(LoadInHUom);
        item_list.get(index).setAdj_L_UOM(LoadInLUom);
        item_list.get(index).setLid_AdjHigherQty(LoadInHQty);
        item_list.get(index).setLid_AdjLowerQty(LoadInLQty);
        item_list.get(index).setLI_H_UOM(adjHUom);
        item_list.get(index).setLI_L_UOM(adjLUom);
        item_list.get(index).setLI_H_Qty(adjHQty);
        item_list.get(index).setLI_L_Qty(adjLQty);
        item_list.get(index).setAdj_H_UOM_Name(ItemsUOMTableAdapter.getSingleUomName(adjHUom) );
        item_list.get(index).setAdj_L_UOM_Name(ItemsUOMTableAdapter.getSingleUomName(adjLUom) );


//        item_list.get(index).setAdj_H_UOM(adjHUom);
//        item_list.get(index).setAdj_L_UOM(adjLUom);
//        item_list.get(index).setLid_AdjHigherQty(adjHQty);
//        item_list.get(index).setLid_AdjLowerQty(adjLQty);
//        item_list.get(index).setLI_H_UOM(LoadInHUom);
//        item_list.get(index).setLI_L_UOM(LoadInLUom);
//        item_list.get(index).setLI_H_Qty(LoadInHQty);
//        item_list.get(index).setLI_L_Qty(LoadInLQty);

        loadInItemsAdapter.notifyItemChanged(pos);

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
        pbDownload.setDescription("Downloading customers...");
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + routeCustomerPHP)
                .setListener(this)
                .setKeys(routeCustomerRequestKeys)
                .setValues(new String[]{
                        LoginSharedPref.getRouteId(),
                        getString(R.string.datakey)
                })
                .setTag(routeCustomerTag)
                .setExcludePrinting("rcs_Signature,rcs_IsSignatureInvoice,rcs_IsSignatureAR")
                .setLogfile(true)
                .start();
    }

    public void downloadCustomerItems() {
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
        if (!(isFinishing()) && !progressBar.isShowing()) {
            progressBar.setCancelable(false);
            progressBar.show();
        }
        getLocation();
        insertLoadInCall(comment, img);
    }

    @Override
    public void StartSuccessful(String cus_id, String transaction_Id, String startType, ArrayList<ReasonModel> reasonModel, String key, String pass,ArrayList<ReasonModel> reasonModel2) {

    }

    @Override
    public void ExitSuccessful(String cus_id, String transaction_Id) {

    }

    @Override
    public void RejectSuccessful(ArrayList<ReasonModel> reasonModel) {
        if (!(isFinishing()) && !progressBar.isShowing()) {
            progressBar.setCancelable(false);
            progressBar.show();
        }
        RejectLoadIn(reasonModel.get(0).getId());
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

                    String Huom, HuomVal, Luom, LuomVal, AdjHuom, AdjHuomVal, AdjLuom, AdjLuomVal, reasonId;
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
                    confirmData(AdjHuom, AdjLuom, AdjHuomVal, AdjLuomVal, Huom, Luom, HuomVal, LuomVal, Integer.parseInt(Index), Integer.parseInt(Index), reasonId);
                }
                catch (Exception e){
                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
                }
                //   confirmData(adjh, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos, int index) {
                //  confirmData(Huom,Luom,HuomVal,LuomVal,AdjHuom,AdjLuom,AdjHuomVal,AdjLuomVal,Integer.parseInt(Index),Integer.parseInt(Index));
            }
        }
    }

    private void confirmData(String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos, int index,String reasonId) {
        try {
            item_list.get(index).setAdj_H_UOM(adjHUom);
            item_list.get(index).setAdj_L_UOM(adjLUom);
//            int adjHqty =  Math.abs(Integer.parseInt(item_list.get(index).getFinal_H_Qty()) -Integer.parseInt(LoadInHQty));
//            int adjLqty =  Math.abs(Integer.parseInt(item_list.get(index).getFinal_L_Qty()) -Integer.parseInt(LoadInLQty));
            item_list.get(index).setLid_AdjHigherQty(String.valueOf(adjHQty));
            item_list.get(index).setLid_AdjLowerQty(String.valueOf(adjLQty));
//            item_list.get(index).setFinal_H_UOM(LoadInHUom);
//            item_list.get(index).setFinal_L_UOM(LoadInLUom);
//            item_list.get(index).setFinal_H_Qty(LoadInHQty);
//            item_list.get(index).setFinal_L_Qty(LoadInLQty);
            item_list.get(index).setLI_H_UOM(LoadInHUom);
            item_list.get(index).setLI_L_UOM(LoadInLUom);
            item_list.get(index).setLI_H_Qty(LoadInHQty);
            item_list.get(index).setLI_L_Qty(LoadInLQty);

            loadInItemsAdapter.notifyDataSetChanged();
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
        // finalQtyChcking();
    }


}