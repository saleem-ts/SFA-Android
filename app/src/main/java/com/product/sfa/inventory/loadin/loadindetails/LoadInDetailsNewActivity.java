package com.product.sfa.inventory.loadin.loadindetails;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.customerItemPHP;
import static com.product.sfa.utils.volley.Constants.customerItemRequestKeys;
import static com.product.sfa.utils.volley.Constants.customerItemTag;
import static com.product.sfa.utils.volley.Constants.routeCustomerPHP;
import static com.product.sfa.utils.volley.Constants.routeCustomerRequestKeys;
import static com.product.sfa.utils.volley.Constants.routeCustomerTag;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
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
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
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
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.NoTransactionReasonCusNewFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.EmployeeCodeFragment;
import com.product.sfa.inventory.NewEmployeeFragmentCodeDesign;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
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

public class LoadInDetailsNewActivity extends AppCompatActivity implements LoadInConfirmFragmentListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners, LoadInDetailsListener, CustomerStartListener {
    public ProgressBar progressBar;
    ImageView ivBack, ivSearch, ivClear;
    ImageView ivDot, ivFilter;
    Button btnConfirm,btnReject;
    RelativeLayout rlTitle, rlBack,rlFilter,rlFilterDetail;
    LinearLayout ll_cancel,liFilter;
    EditText etSearch;
    String NeedDownload;
    ProgressBar pbDownload;
    String geoCodeNew="";
    String comment1;
    Bitmap SignImageBitmap;
    TextView tvTransactionId, tvActivityTitle, tvDate, tvTime, tv_cs_phone, tvNoData,tvItemCount;
    View albView, footerWidget,headerWidget;
    Handler handler = new Handler();

    private static final int REQUEST_CODE =121;
    private FusedLocationProviderClient fusedLocationClient;

    LoadInHomeIntentParcelable loadInHomeIntentParcelable;
    LanguageManager languageManager;
    int fragmentCount = 0;
    LoadInDetailFragmentNew dialogFragment;
    private ArrayList<LoadInDetailsArrayList> item_list = new ArrayList<>();
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    private RecyclerView rvItems;
    private LoadInDetailsNewAdapter loadInItemsAdapter;
//    private LoadInDetailsAdapter loadInItemsAdapter;
    private LogFile logFile;
    private String transactionId, date, time, status, status1, lih_ID, emp_ID,loadStatusManualUpdateFlag;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    Animation fadeInAnimation;
    String filter = "N";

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
            setContentView(R.layout.activity_load_in_details_new);
            TempSerialAdjustTableAdapter.deleteDetail();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();

            TempLoadInDetailTableAdapter.deleteDetail();
            getLocation();
            loadInDetailPhpCall();
            listener();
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
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
//                filteredData();
            }
        }, 1);
    }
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
    }


    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
//        if (languageManager.getLang().equals("en")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit", null);
//        } else {
//            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.no), getResources().getString(R.string.yes), "ExitA", null);
//        }
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        FilterTableAdapter.clearAllFiltersForPage("LoadIn");
    }
    private void setCategorySpinner() {
        categoryList = new ArrayList<>();
        ArrayList<CategoryDataModel> cateList = CategoryTableAdapter.getAllCategoryItems();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.Category));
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

        categoryAdapter = new SpinnerAdapter(LoadInDetailsNewActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);

    }

    private void setsubCatSpinner() {
        subCatList = new ArrayList<>();
        ArrayList<SubCategoryDataModel> subCateList = SubCategoryTableAdapter.getAllSubCatWithCatID(categoryList.get(categorySpinner.getSelectedItemPosition()).getId());
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.SubCategory));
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

        subCatAdapter = new SpinnerAdapter(LoadInDetailsNewActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rlTitle = albView.findViewById(R.id.rl_title);
            footerWidget = findViewById(R.id.footerLayout);
            btnConfirm = footerWidget.findViewById(R.id.btn_confirm_loadin_details);
            btnReject = footerWidget.findViewById(R.id.btn_reject_loadin_details);
            headerWidget = findViewById(R.id.loadin_header);
            tvTransactionId = headerWidget.findViewById(R.id.tv_transaction_id);
            tvTime = headerWidget.findViewById(R.id.tv_time);
            tvDate = headerWidget.findViewById(R.id.tv_date);
            tvNoData = findViewById(R.id.tv_nodata_loadin_details);
            ivSearch = findViewById(R.id.iv_search_loadin_details);
            etSearch = findViewById(R.id.et_search_loadin_details);
            ivClear = findViewById(R.id.iv_clear_loadin_details);
            ivDot = findViewById(R.id.iv_greendot_load_in_details);
            ivFilter = findViewById(R.id.iv_filter_load_in_details);
            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
            tvItemCount = findViewById(R.id.tv_item_count);
            ll_cancel = findViewById(R.id.ll_cancel);
            rlFilter = findViewById(R.id.rl_filter);
            rlFilterDetail = findViewById(R.id.rl_filtering_section);
            liFilter = findViewById(R.id.ll_dropdown);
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
            if (etSearch.getText().length() > 0) {
                ivClear.setVisibility(View.VISIBLE);
                rlFilter.setVisibility(View.GONE);
            } else {
                ivClear.setVisibility(View.INVISIBLE);
                rlFilter.setVisibility(View.VISIBLE);
            }
            rlFilterDetail.setVisibility(View.GONE);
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
    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_loadin_details);
        setCustomerLayoutManager();
        loadInItemsAdapter = new LoadInDetailsNewAdapter(this, item_list);
//        loadInItemsAdapter = new LoadInDetailsAdapter(this, item_list);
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
        rlBack.setOnClickListener(view -> {
//            if(languageManager.getLang().equals("en")) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit", null);
//            }else {
//                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit_loadin), getResources().getString(R.string.no), getResources().getString(R.string.yes), "ExitA", null);
//            }

        });
        btnConfirm.setOnClickListener(view -> {
            btnConfirm.startAnimation(fadeInAnimation);

            if(item_list.size() > 0) {
                String itemNullFlag = "0", itemUomNullFlag = "0";
                boolean hasZeroQtyItem = false;
                for (int i = 0; i < item_list.size(); i++) {
                    if (String.valueOf(RouteItemsTableAdapter.IsItemExistsInDb(item_list.get(i).getLid_prd_ID())).equals("0")) {
                        Log.d("uom_issue1", item_list.get(i).getLid_prd_ID());
                        itemNullFlag = "1";

                    }
                    if ((!(item_list.get(i).getLI_H_UOM().equals("0"))) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(item_list.get(i).getLI_H_UOM(), item_list.get(i).getLid_prd_ID())).equals("0") || ((!(item_list.get(i).getLI_L_UOM().equals("0"))) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(item_list.get(i).getLI_L_UOM(), item_list.get(i).getLid_prd_ID())).equals("0"))) {
                        Log.d("uom_issue2", item_list.get(i).getLid_prd_ID());
                        itemUomNullFlag = "1";

                    }
                    if ((!(Double.parseDouble(item_list.get(i).getLI_H_Qty()) == 0) && item_list.get(i).getLI_H_UOM().equals("0")) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(item_list.get(i).getLI_H_UOM(), item_list.get(i).getLid_prd_ID())).equals("0") || ((!(Double.parseDouble(item_list.get(i).getLI_L_Qty()) == 0) && item_list.get(i).getLI_L_UOM().equals("0")) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(item_list.get(i).getLI_L_UOM(), item_list.get(i).getLid_prd_ID())).equals("0"))) {
                        Log.d("uom_issue3", item_list.get(i).getLid_prd_ID());
                        itemUomNullFlag = "1";

                    }
                    if ((!(Double.parseDouble(item_list.get(i).getLI_H_Qty()) == 0) && item_list.get(i).getLI_H_UOM().equals("0")) && !(String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(item_list.get(i).getLI_H_UOM(), item_list.get(i).getLid_prd_ID()))).equals("0") || ((!(Double.parseDouble(item_list.get(i).getLI_L_Qty()) == 0) && item_list.get(i).getLI_L_UOM().equals("0")) && !(String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(item_list.get(i).getLI_L_UOM(), item_list.get(i).getLid_prd_ID()))).equals("0"))) {
                        Log.d("uom_issue4", item_list.get(i).getLid_prd_ID());
                        itemUomNullFlag = "1";

                    }
                    // quantity check
                    String hQty = String.valueOf(item_list.get(i).getLI_H_Qty()).trim();
                    String lQty = String.valueOf(item_list.get(i).getLI_L_Qty()).trim();

                    if ((Double.parseDouble(hQty) <= 0 || hQty.isEmpty()) && (Double.parseDouble(lQty) == 0 || lQty.isEmpty())) {
                        hasZeroQtyItem = true;
                        break;
                    }
                }
                if (hasZeroQtyItem) {
                    showAlertDialog(getResources().getString(R.string.alert),
                            getResources().getString(R.string.An_item_with_a_quantity_of_zero_was_found_Please_review_the_red_colored_items_in_the_list_and_coordinate_with_the_backend_team),
                            getResources().getString(R.string.ok), "", "error", null);
                } else if (itemNullFlag.equals("1") && itemUomNullFlag.equals("1")) {

                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Item_and_uom_not_exist), getResources().getString(R.string.ok), "", "error", null);
                } else if (itemNullFlag.equals("1")) {

                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Item_not_exist), getResources().getString(R.string.ok), "", "error", null);
                } else if (itemUomNullFlag.equals("1")) {

                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Item_uom_not_exist), getResources().getString(R.string.ok), "", "error", null);
                } else {
//                if(languageManager.getLang().equals("en")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_complete_loadin), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm", null);
//                }else {
//                    showAlertDialog("", getResources().getString(R.string.Do_you_want_to_complete_loadin), getResources().getString(R.string.no), getResources().getString(R.string.yes),"ConfirmA", null);
//                }
                }
            }else {
                showAlertDialog(getResources().getString(R.string.Alert), getResources().getString(R.string.There_is_no_detail_data_in_transaction) +" "+ transactionId +""+getResources().getString(R.string.Kindly_contact_the_supervisor_to_proceed_further), getResources().getString(R.string.ok), "", "", null);
            }

        });
        btnReject.setOnClickListener(view -> {
            btnReject.startAnimation(fadeInAnimation);

//            if(languageManager.getLang().equals("en")) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_reject_loadin), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Reject", null);
//            }else {
//                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_reject_loadin), getResources().getString(R.string.no), getResources().getString(R.string.yes),"RejectA", null);
//            }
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
        ivFilter.setOnClickListener(v -> {
            if(filter.equals("N")) {
                filter = "Y";
                liFilter.setVisibility(View.VISIBLE);
                rlFilterDetail.setVisibility(View.VISIBLE);
                ll_cancel.setVisibility(View.GONE);
            }else {
                filter = "N";
                liFilter.setVisibility(View.GONE);
                ll_cancel.setVisibility(View.GONE);
                rlFilterDetail.setVisibility(View.GONE);

            }

        });
        rlFilter.setOnClickListener(view -> {
            if (rlFilterDetail.getVisibility() == View.VISIBLE) {
                rlFilterDetail.setVisibility(View.GONE);
            } else {
                rlFilterDetail.setVisibility(View.VISIBLE);
            }
        });
        ll_cancel.setOnClickListener(view -> {
            spinnerFilter("0", "0");
            categoryList.clear();
            subCatList.clear();
            setCategorySpinner();
            setsubCatSpinner();
            filter = "N";
            rlFilterDetail.setVisibility(View.GONE);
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
                    ActivityCompat.requestPermissions(LoadInDetailsNewActivity.this, new String[]{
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

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.LoadInDetailWebSerivcePHP)
                    .setTag(Constants.LoadInDetailWebSerivceTag)
                    .setKeys(Constants.LoadInDetailWebSerivceRequestKeys)
                    .setValues(new String[]{lih_ID,LoginSharedPref.getRouteId()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            setCategorySpinner();
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", Constants.UserListTag, null);
        }

    }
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
                    if (re[30] == null || re[30].trim().isEmpty()) {
                        model.setLI_H_UomUpc("0");
                    } else {
                        model.setLI_H_UomUpc(re[30]);
                    }
                    if (re[31] == null || re[31].trim().isEmpty()) {
                        model.setLI_L_UomUpc("0");
                    } else {
                        model.setLI_L_UomUpc(re[31]);
                    }
                    model.setLih_id(lih_ID);
                    model.setStatus(status);
                    i++;
                    item_list.add(model);


                }
                tvItemCount.setText(String.valueOf(item_list.size()));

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
        if (!(isFinishing()) && !progressBar.isShowing()) {
            progressBar.setCancelable(false);
            progressBar.show();
        }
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
        if (LoginSharedPref.getEnableLoadinSign().equals("Y"))
        {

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
    public void StartSuccessful(String cus_id, String transaction_Id, String startType, ArrayList<ReasonModel> reasonModel, String key, String pass, ArrayList<ReasonModel> reasonModel2) {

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
            if (prev != null && prev.isVisible()) {
                return; // Already open → don't open again
            }
            if (prev != null) {
                ft.remove(prev);
            }
            ft.addToBackStack(null);
            dialogFragment = new LoadInDetailFragmentNew();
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
    public void confirm(String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos, int index) {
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
        loadInItemsAdapter.notifyItemChanged(pos);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Confirm")) {
            if (loadInHomeIntentParcelable.getStatus().equals("D")) {
                Bundle bundle = new Bundle();
                bundle.putString("pageType", Variables.LOAD_IN_DISCREPANCY);
                bundle.putString("NeedDownload", NeedDownload);
                NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                employeeDialog.setArguments(bundle);
                //employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
            } else {
                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {
                    status1 = loadInHomeIntentParcelable.getStatus();
                    if (LoginSharedPref.getEnableLoadinSign().equals("Y") &&
                            ((status1.equals("DD") && (!getStatus().equals("D"))) || status1.equals("D"))) {
                        LoadInConfirmNewFragment confirmDialog = new LoadInConfirmNewFragment();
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

            NoTransactionReasonCusNewFragment manualStartFragment = new NoTransactionReasonCusNewFragment();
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
                NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                employeeDialog.setArguments(bundle);
                //employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
            } else {
                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {
                    status1 = loadInHomeIntentParcelable.getStatus();
                    if (LoginSharedPref.getEnableLoadinSign().equals("Y") &&
                            ((status1.equals("DD") && (!getStatus().equals("D"))) || status1.equals("D"))) {
                        LoadInConfirmNewFragment confirmDialog = new LoadInConfirmNewFragment();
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
            NoTransactionReasonCusNewFragment manualStartFragment = new NoTransactionReasonCusNewFragment();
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

                                    boolean shouldFinish = false;
                                    int batchinsert = 0;
                                    int stockInsert = 0;
                                    // ✅ NEW FLAG
                                    boolean isAllN = true;
                                    android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(getApplicationContext()).getWritableDatabase();
                                    dbOuter.beginTransaction();
                                    try
                                    {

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
                                    int lih_head_ID = LoadHeaderTableAdapter.IsLoadAlreadyAdded(dbOuter,model.getLih_ID());
                                    if (lih_head_ID == 0) {
                                        int pkey = LoadHeaderTableAdapter.insertAllLoadHeaderDetails(dbOuter,model);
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
                                                if (item_list.get(i).getWeighingItem().equals("Y")) {
                                                    double Hloadinqty = Double.parseDouble(item_list.get(i).getLI_H_Qty());
                                                    double Lloadinqty = Double.parseDouble(item_list.get(i).getLI_L_Qty());
//                                                    double HloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpcLoad(dbOuter,item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_H_UOM()));
//                                                    double LloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpcLoad(dbOuter,item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_L_UOM()));
                                                    double HloadinqtyUpc = Double.parseDouble(item_list.get(i).getLI_H_UomUpc());
                                                    double LloadinqtyUpc = Double.parseDouble(item_list.get(i).getLI_L_UomUpc());
                                                    double totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);

                                                    list.setLoadin_total_qty(String.valueOf(totLoadinQty));
                                                    list.setQuantity(String.valueOf(totLoadinQty));
                                                }else {
                                                    int Hloadinqty = Integer.parseInt(item_list.get(i).getLI_H_Qty());
                                                    int Lloadinqty = Integer.parseInt(item_list.get(i).getLI_L_Qty());
//                                                    double HloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpcLoad(dbOuter,item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_H_UOM()));
//                                                    double LloadinqtyUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpcLoad(dbOuter,item_list.get(i).getLid_prd_ID(), item_list.get(i).getLI_L_UOM()));
                                                    int HloadinqtyUpc = Integer.parseInt(item_list.get(i).getLI_H_UomUpc());
                                                    int LloadinqtyUpc = Integer.parseInt(item_list.get(i).getLI_L_UomUpc());
                                                    int totLoadinQty = (Hloadinqty * HloadinqtyUpc) + (Lloadinqty * LloadinqtyUpc);

                                                    list.setLoadin_total_qty(String.valueOf(totLoadinQty));
                                                    list.setQuantity(String.valueOf(totLoadinQty));
                                                }
                                                list.setOpen_hi_qty(item_list.get(i).getLod_EndStock_H_Qty());
                                                list.setOpen_lo_qty(item_list.get(i).getLod_EndStock_L_Qty());
                                                list.setOpen_hi_uom(item_list.get(i).getEndStock_H_UOM());
                                                list.setOpen_lo_uom(item_list.get(i).getEndStock_L_UOM());
                                                list.setFresh_hi_qty(item_list.get(i).getFresh_HigherQty());
                                                list.setFresh_lo_qty(item_list.get(i).getFresh_LowerQty());
                                                list.setFresh_hi_uom(item_list.get(i).getFresh_H_UOM());
                                                list.setFresh_lo_uom(item_list.get(i).getFresh_L_UOM());
                                                list.setSpec(item_list.get(i).getSpec());
                                                list.setWeighingItem(item_list.get(i).getWeighingItem());
                                                if (item_list.get(i).getSpec() == null || item_list.get(i).getSpec().equals("N")) {
                                                    // still N → do nothing
                                                } else {
                                                    isAllN = false; // found Y or S
                                                }
                                                Dmodel.add(list);
                                            }
                                            stockInsert = StockTableAdapter.insertAllStockDetailsNew(dbOuter,Dmodel);

//                                            if (stockInsert > 0) {
                                                for (int i = 0; i < item_list.size(); i++) {
                                                    if (item_list.get(i).getSpec().equals("Y")) {
                                                        ArrayList<BatchArrayList> model1 = LoadInBatchTableAdapter.getAllBatchData(dbOuter,item_list.get(i).getLid_prd_ID(), item_list.get(i).getLih_id(), "Y");
                                                        batchinsert = StockBatchTableAdapter.insertAllBatchData(dbOuter,model1);
                                                    } else if (item_list.get(i).getSpec().equals("S")) {
                                                        ArrayList<BatchArrayList> model2 = LoadInBatchTableAdapter.getAllSerialData(dbOuter,item_list.get(i).getLid_prd_ID(), item_list.get(i).getLih_id());
                                                        batchinsert = StockBatchTableAdapter.insertAllBatchData(dbOuter,model2);
                                                    }

                                                }
//                                        }
                                            LoadDetailsTableAdapter.insertAllLoadItemDetails(dbOuter,Dmodel);

//                                    if (logFile != null) {
//
//                                    }

                                        } else {
                                            finish();
                                        }
                                    }
                                    else {
                                        finish();
                                    }
                                        dbOuter.setTransactionSuccessful();
                                        shouldFinish = true;
                                    }
                                    catch (Exception e) {
                                        e.printStackTrace();
                                        if (logFile != null) {
                                            logFile.generateHeadLineLog("Transaction failed: " + e.getLocalizedMessage());
                                        }
                                    } finally {
                                        if (dbOuter.inTransaction()) {
                                            dbOuter.endTransaction();
                                        }
                                    }

                                    CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
                                    if (statusnew.isConnected() != null) {
//                                        insertVanStockPhp();
                                        if (shouldFinish) {
                                            insertVanStockPhp();
                                        }else{
                                            logFile.generateHeadLineLog("Loadin stock update failure");
                                            logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                                            logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                                            if (progressBar != null && progressBar.isShowing()){
                                                progressBar.dismiss();
                                            }
                                            finish();
                                        }
                                    }else {
                                        logFile.generateHeadLineLog("Loadin stock batch update failure - No Internet Connection");
                                        logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                                        logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                                        if (progressBar != null && progressBar.isShowing()){
                                            progressBar.dismiss();
                                        }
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

            ivDot.setVisibility(View.VISIBLE);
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
        if(Integer.parseInt(catId) > 0) {
            ivDot.setVisibility(View.VISIBLE);
            ll_cancel.setVisibility(View.VISIBLE);
        }
        else {
            ivDot.setVisibility(View.GONE);
            ll_cancel.setVisibility(View.GONE);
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
            }
        }
    }
    private void confirmData(String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos, int index,String reasonId) {
        try {
            item_list.get(index).setAdj_H_UOM(adjHUom);
            item_list.get(index).setAdj_L_UOM(adjLUom);
            item_list.get(index).setLid_AdjHigherQty(String.valueOf(adjHQty));
            item_list.get(index).setLid_AdjLowerQty(String.valueOf(adjLQty));
            item_list.get(index).setLI_H_UOM(LoadInHUom);
            item_list.get(index).setLI_L_UOM(LoadInLUom);
            item_list.get(index).setLI_H_Qty(LoadInHQty);
            item_list.get(index).setLI_L_Qty(LoadInLQty);

            loadInItemsAdapter.notifyDataSetChanged();
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }
}