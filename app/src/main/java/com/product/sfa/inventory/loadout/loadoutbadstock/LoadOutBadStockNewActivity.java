package com.product.sfa.inventory.loadout.loadoutbadstock;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.SelupdateLoadOutStatusKeys;
import static com.product.sfa.utils.volley.Constants.SelupdateLoadOutStatusPHP;
import static com.product.sfa.utils.volley.Constants.SelupdateLoadOutStatusTag;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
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

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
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
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadout.batch.LoadOutBadBatchTableAdapter;
import com.product.sfa.inventory.loadout.batch.LoadOutBatchActivity;
import com.product.sfa.inventory.loadout.batch.LoadOutBatchNewActivity;
import com.product.sfa.inventory.loadout.batch.TempLoadOutBatchTableAdapter;
import com.product.sfa.inventory.loadout.serial.LoadOutSerailActivity;
import com.product.sfa.inventory.loadout.serial.LoadOutSerialBRNewActivity;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustLoadOutTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.LoadOutBadDetailsDataModel;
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

public class LoadOutBadStockNewActivity extends AppCompact implements BadStockConfirmFragmentListenerNew, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners, BadStockListenerNew {

    private ArrayList<VanGoodStockArrayList> itemList = new ArrayList<>();
    private ArrayList<BadStockDataModel> StockList = new ArrayList<>();
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack, ivSearch, ivClear;
    ImageView ivDot, ivFilter;

    LinearLayout liCancel,liFilter;

    Button btnConfirm;
    private LogFile logFile;
    RelativeLayout rlTitle,rlBack,rlFilter;
    EditText etSearch;
    TextView tvActivityTitle, tvNoData,tvItemCount;
    View albView, albView2;
    Handler handler = new Handler();
    String comment1;
    Bitmap SignImageBitmap;
    private LoadOutBadStockNewAdapter goodStockAdapter;
    public ProgressBar progressBar;
    LanguageManager languageManager;
    LoadOutBadNonBatchNewFragment loadOutGoodFragmentnew;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    private FusedLocationProviderClient fusedLocationClient;
    String geoCodeNew="";
    String filter = "N";

    private static final int REQUEST_CODE =121;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {


        try{
            StockTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            LoadOutBadHeaderTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            LoadDetailsTableAdapter.init(this);
            LoadDetailsTableAdapter.init(this);
            LoadOutBadDetailsTableAdapter.init(this);
            FilterTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            LoadOutHeaderTableAdapter.init(this);
            LoadHeaderTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            TempSerialAdjustLoadOutTableAdapter.init(this);
            LoadOutBadBatchTableAdapter.init(this);
            fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_load_out_bad_stock_new);
            TempSerialAdjustLoadOutTableAdapter.deleteTempTable();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getcustomerdata();
            getLocation();

            listener();
            progressBar = new ProgressBar(this);

            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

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
                                // Do something with the location
                            }
                        }
                    });
        }
        catch (Exception ex)
        {

        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        progressBar.setCancelable(false);
        progressBar.show();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                // loadItemMasterData();
                filteredData();
            }
        }, 1);


    }

    @Override
    public void onBackPressed() {
        FilterTableAdapter.clearAllFiltersForPage("LoadOutGs");
        finish();
//        showAlertDialog("Alert", "Do you want to exit", "Yes", "No", "back");
    }

    /*
        private void getCustomerData1() {
            for (int i = 0; i < itemName.length; i++) {
                GoodStockArrayList model = new GoodStockArrayList();
                model.setItemName(itemName[i]);
                model.setUpc(upc[i]);
                model.setLineTotal(lineTotal[i]);
                model.setCaseCurrStock(caseCurrStock[i]);
                model.setPieceCurrStock(pieceCurrStock[i]);
                model.setCaseOffloadQty(caseOffloadQty[i]);
                model.setPieceOffloadQty(pieceOffloadQty[i]);
                model.setCaseAdjQty(caseAdjQty[i]);
                model.setPieceAdjQty(pieceAdjQty[i]);
                model.setCaseBalance(caseBalance[i]);
                model.setPieceBalance(pieceBalance[i]);
                itemList.add(model);

            }
            goodStockAdapter.notifyDataSetChanged();

        }
    */
    private void setCategorySpinner() {
        categoryList = new ArrayList<>();
        ArrayList<CategoryDataModel> cateList = CategoryTableAdapter.getAllCategoryItems();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.categoryy));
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

        categoryAdapter = new SpinnerAdapter(LoadOutBadStockNewActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);

    }

    private void setsubCatSpinner() {
        subCatList = new ArrayList<>();
        ArrayList<SubCategoryDataModel> subCateList = SubCategoryTableAdapter.getAllSubCatWithCatID(categoryList.get(categorySpinner.getSelectedItemPosition()).getId());
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.Subcategoryy));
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

        subCatAdapter = new SpinnerAdapter(LoadOutBadStockNewActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }
    private void getcustomerdata() {
        try{
            String isunload = LoginSharedPref.getBadReturnUnload();

            itemList.clear();
            StockList.clear();
            StockList = BadStockTableAdapter.getAllItems();
            int k = StockList.size();
            for (int i = 0; i < StockList.size(); i++) {
                VanGoodStockArrayList model = new VanGoodStockArrayList();
                if (languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(StockList.get(i).getItem_id()));
                } else {
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(StockList.get(i).getItem_id()));
                }
                model.setArabicItemName(RouteItemsTableAdapter.getSingleArabicItemName(StockList.get(i).getItem_id()));
                model.setItem_id(StockList.get(i).getItem_id());
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(StockList.get(i).getItem_id()));
                model.setCatId(StockList.get(i).getCatId());
                model.setSubCatId(StockList.get(i).getSubCatId());
                model.setQuantity(StockList.get(i).getQuantity());
                model.setWeighingItem(StockList.get(i).getWeighingItem());
                model.setSpec(RouteItemsTableAdapter.getSpecValue(StockList.get(i).getItem_id()));
                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(StockList.get(i).getItem_id()));
                if(model.getWeighingItem().equals("Y")) {

                    String[] returnArrayH = getQtyDistributionD(uomList, StockList.get(i).getQuantity());
                    model.setCase_qty(returnArrayH[1]);
                    model.setCase_uom(returnArrayH[0]);

                    String[] returnArrayL = getLQtyDistributionD(uomList, returnArrayH[2]);
                    model.setPiece_qty(returnArrayL[1]);
                    model.setPiece_uom(returnArrayL[0]);

                    if (isunload.equals("Y")) {
                        model.setCsEndStock(returnArrayH[1]);
                        model.setCsEndStockUom(returnArrayH[0]);
                        model.setPcEndStock(returnArrayL[1]);
                        model.setPcEndStockUom(returnArrayL[0]);
                        model.setCsOffload("0");
                        model.setCsOffloadUom("0");
                        model.setPcOffload("0");
                        model.setPcOffloadUom("0");
                        model.setCsBalance("0");
                        model.setPcBalance("0");
                    } else {
                        model.setCsEndStock("0");
                        model.setCsEndStockUom("0");
                        model.setPcEndStock("0");
                        model.setPcEndStockUom("0");
                        model.setCsOffload(returnArrayH[1]);
                        model.setCsOffloadUom(returnArrayH[0]);
                        model.setPcOffload(returnArrayL[1]);
                        model.setPcOffloadUom(returnArrayL[0]);
                        model.setCsBalance("0");
                        model.setPcBalance("0");
                    }
                    model.setCsAdjQty("0");
                    model.setCsAdjQtyUom("0");
                    model.setPcAdjQty("0");
                    model.setPcAdjQtyUom("0");
                    model.setExcessQty("0");
                    model.setIndex(String.valueOf(i));
                }else
                {
                    String[] returnArrayH = getQtyDistribution(uomList, StockList.get(i).getQuantity());
                    model.setCase_qty(returnArrayH[1]);
                    model.setCase_uom(returnArrayH[0]);

                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                    model.setPiece_qty(returnArrayL[1]);
                    model.setPiece_uom(returnArrayL[0]);

                    if (isunload.equals("Y")) {
                        model.setCsEndStock(returnArrayH[1]);
                        model.setCsEndStockUom(returnArrayH[0]);
                        model.setPcEndStock(returnArrayL[1]);
                        model.setPcEndStockUom(returnArrayL[0]);
                        model.setCsOffload("0");
                        model.setCsOffloadUom("0");
                        model.setPcOffload("0");
                        model.setPcOffloadUom("0");
                        model.setCsBalance("0");
                        model.setPcBalance("0");
                    } else {
                        model.setCsEndStock("0");
                        model.setCsEndStockUom("0");
                        model.setPcEndStock("0");
                        model.setPcEndStockUom("0");
                        model.setCsOffload(returnArrayH[1]);
                        model.setCsOffloadUom(returnArrayH[0]);
                        model.setPcOffload(returnArrayL[1]);
                        model.setPcOffloadUom(returnArrayL[0]);
                        model.setCsBalance("0");
                        model.setPcBalance("0");
                    }
                    model.setCsAdjQty("0");
                    model.setCsAdjQtyUom("0");
                    model.setPcAdjQty("0");
                    model.setPcAdjQtyUom("0");
                    model.setExcessQty("0");
                    model.setIndex(String.valueOf(i));
                }
                itemList.add(model);
            }

            goodStockAdapter.notifyDataSetChanged();
            tvItemCount.setText(String.valueOf(itemList.size()));
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            setCategorySpinner();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < itemList.size(); i++) {
            if (!((itemList.get(i).getPcEndStock().equals("0")) & (itemList.get(i).getCsEndStock().equals("0")))) {
                return true;
            }
        }
        return false;
    }

    private void cast() {
        try{
            albView = findViewById(R.id.abl_customer_selection);
            albView2 = findViewById(R.id.rl_transaction_details);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivSearch = findViewById(R.id.iv_search_good_stock);
            etSearch = findViewById(R.id.et_search_good_stock);
            ivClear = findViewById(R.id.iv_clear_good_stock);
            btnConfirm = findViewById(R.id.btn_confirm_good_stock);
            ivDot = findViewById(R.id.iv_greendot_inv_reconfirmation);
            ivFilter = findViewById(R.id.iv_filter_inv_reconfirmation);
            rlTitle = albView.findViewById(R.id.rl_title);
            tvNoData = findViewById(R.id.tv_nodata_loadout_gs);
            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
            liFilter = findViewById(R.id.ll_dropdown);
            rlFilter = findViewById(R.id.rl_filtering_section);
            liCancel = findViewById(R.id.ll_cancel);
            tvItemCount = findViewById(R.id.tv_item_count);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
            logFile = new LogFile(this);

            new DismissKeyboard(this, findViewById(R.id.rl_transaction_selection_good_stock));
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initValuesToViews() {

        tvActivityTitle.setText(String.format(getText(R.string.load_out) + " - " + getText(R.string.bad_stock)));
    }

    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_good_stock);
        setCustomerLayoutManager();
        goodStockAdapter = new LoadOutBadStockNewAdapter(this, itemList);
        rvItems.setAdapter(goodStockAdapter);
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
        itemList.clear();
        goodStockAdapter.notifyDataSetChanged();
    }

    private void listener() {
        try{

            rlBack.setOnClickListener(view -> {
                finish();
            });
            btnConfirm.setOnClickListener(view -> {

                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.only_one_time_loadout_is_possible_do_you_want_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "onetime", null);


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
                    goodStockAdapter.updateList(filter(editable.toString().toLowerCase()));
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
//                //dl_filter.openDrawer(GravityCompat.END);
//                Intent intent = new Intent(this, FilterActivity.class);
//                intent.putExtra("fromPage", "LoadOutGs");
//                intent.putExtra("customer_id", "0");
//                intent.putExtra("transaction_id", "0");
//                startActivity(intent);
                if(filter.equals("N")) {
                    filter = "Y";
                    liFilter.setVisibility(View.VISIBLE);
                    rlFilter.setVisibility(View.VISIBLE);
//                    liCancel.setVisibility(View.GONE);
                }else {
                    filter = "N";
                    liFilter.setVisibility(View.GONE);
//                    liCancel.setVisibility(View.GONE);
                    rlFilter.setVisibility(View.GONE);

                }

            });
            liCancel.setOnClickListener(view -> {
                spinnerFilter("0", "0");
                categoryList.clear();
                setCategorySpinner();
                subCatList.clear();
                setsubCatSpinner();
                filter = "N";
                rlFilter.setVisibility(View.GONE);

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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            VanGoodStockArrayList model = itemList.get(i);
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

        goodStockAdapter.updateList(list);

        if(Integer.parseInt(catId) > 0) {
            ivDot.setVisibility(View.VISIBLE);
            liCancel.setVisibility(View.VISIBLE);
        }
        else {
            ivDot.setVisibility(View.GONE);
            liCancel.setVisibility(View.GONE);
        }
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
    }

    public ArrayList<VanGoodStockArrayList> filter(String searchKey) {
        ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            VanGoodStockArrayList model = itemList.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) ||  model.getArabicItemName().toLowerCase().contains(searchKey) || model.getItemCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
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

    public void insertLoadOutCall(String comment, Bitmap img) {
        try{
            String sign = "", commnt = "";
            if (LoginSharedPref.getEnableLoadoutSign().equals("Y")) {
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray2 = stream.toByteArray();
//        img = null;
                String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                sign = encoded2;
                commnt = comment;
                SignImageBitmap = img;
                comment1 = comment;
            }else {
                sign = "";
                commnt = "";
            }
            String headerId = "LOG-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
            String userID = LoginSharedPref.getUsrId();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.InsLoadoutBadPHP)
                    .setTag(Constants.InsLoadoutBadTag)
                    .setKeys(Constants.InsLoadoutBadRequestKeys)
                    .setValues(new String[]{userID, StartEndDayProcessSharedPref.getUdpId(), getLoadOutBadItemsJson(), sign, commnt, getString(R.string.datakey),getTransferOutBatchJson(),LoginSharedPref.getRotCompanyCode(),geoCodeNew,headerId})//, LoginSharedPref.getRouteId()
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setExcludePrinting("loh_Signature")
                    .start();

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private String getTransferOutBatchJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();

        ArrayList<com.product.sfa.inventory.loadout.batch.BatchArrayList> vanStock_list = new ArrayList<>();
        vanStock_list = TempLoadOutBatchTableAdapter.getAllBatchData();
        for (int i = 0; i < vanStock_list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prdID", vanStock_list.get(i).getItemId());
                obj.put("BatchNo", vanStock_list.get(i).getBatch_Code());
                obj.put("Qty", vanStock_list.get(i).getLiQty());
                obj.put("BatchDate", vanStock_list.get(i).getBatch_Date());
                // obj.put("BaseUOM", RouteItemsTableAdapter.getBaseUom(vanStock_list.get(i).getItemId()));


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInBatchJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);
    }


    private String getLoadOutBadItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < itemList.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("lod_loh_ID", "0");
                obj.put("lod_itm_ID", itemList.get(i).getItem_id());

                obj.put("lod_CurrentStockHUOM", itemList.get(i).getCase_uom());
                obj.put("lod_CurrentStockLUOM", itemList.get(i).getPiece_uom());
                obj.put("lod_CurrentStockHQty", itemList.get(i).getCase_qty());
                obj.put("lod_CurrentStockLQty", itemList.get(i).getPiece_qty());
                obj.put("lod_OffloadHUOM", itemList.get(i).getCsOffloadUom());
                obj.put("lod_OffloadLUOM", itemList.get(i).getPcOffloadUom());
                obj.put("lod_OffloadHQty", itemList.get(i).getCsOffload());
                obj.put("lod_OffloadLQty", itemList.get(i).getPcOffload());


                obj.put("lod_AdjHUOM", itemList.get(i).getCsAdjQtyUom());
                obj.put("lod_AdjLUOM", itemList.get(i).getPcAdjQtyUom());
                obj.put("lod_AdjHQty", itemList.get(i).getCsAdjQty());
                obj.put("lod_AdjLQty", itemList.get(i).getPcAdjQty());

                obj.put("lod_EndStockHUOM", itemList.get(i).getCsEndStockUom());
                obj.put("lod_EndStockLUOM", itemList.get(i).getPcEndStockUom());
                obj.put("lod_EndStockHQty", itemList.get(i).getCsEndStock());
                obj.put("lod_EndStockLQty", itemList.get(i).getPcEndStock());

                obj.put("lod_BalanceHUOM", "0");
                obj.put("lod_BalanceLUOM", "0");
                obj.put("lod_BalanceHQty", itemList.get(i).getCsBalance());
                obj.put("lod_BalanceLQty", itemList.get(i).getPcBalance());





                obj.put("lod_ExcessTotalQty", itemList.get(i).getExcessQty());

                String higher =RouteItemsSelUOMTableAdapter.getUOMPrice(itemList.get(i).getItem_id(),itemList.get(i).getCase_uom());
                if (higher.equals("")){
                    obj.put("HigherPrice", "0");
                } else {
                    obj.put("HigherPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(itemList.get(i).getItem_id(), itemList.get(i).getCase_uom()));
                }

                String lower = RouteItemsSelUOMTableAdapter.getUOMPrice(itemList.get(i).getItem_id(),itemList.get(i).getPiece_uom());
                if (lower.equals("")){
                    obj.put("LowerPrice", "0");
                } else {
                    obj.put("LowerPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(itemList.get(i).getItem_id(), itemList.get(i).getPiece_uom()));
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
//        if (String.valueOf(tag).equals("Confirm")) {
//            int chkbal=0;
//            for (int i = 0; i < itemList.size(); i++) {
//                if(!itemList.get(i).getCsBalance().equals("0") ||  !itemList.get(i).getPcBalance().equals("0"))
//                {
//                    chkbal=1;
//                    break;
//                }
//
//            }
//            String s=LoginSharedPref.getRotIsunload();
//            if(chkbal==1 && LoginSharedPref.getRotIsunload().equals("Y"))
//            {
//                showAlertDialog("Alert", "balance qty should be zero",
//                        "ok", null, "balance", null);
//            }
//            else{
//                if (isDataChangeInAddNew()) {
//                    showAlertDialog("Alert", "You entered end stock quantity Do you want to continue?", "Yes", "No", "continue",null);
//                }
//                else if (!(isDataChangeInAddNew())){
//                    showAlertDialog("Alert", "Only one time loadout is possible, Do you want to continue?", "Yes", "No", "onetime",null);
//                }
//                else {
//                    CheckNetworkStatus status = new CheckNetworkStatus(this);
//                    if (status.isConnected() != null) {
//                        progressBar.show();
//                        insertLoadOutCall();
//                    } else {
//
//                        showAlertDialog("Alert", "No internet connection",
//                                "Try again", "Discard", "Constants.InsLoadInTag", null);
//
//                    }
//
//                }
//            }
//            else {
//                CheckNetworkStatus status = new CheckNetworkStatus(this);
//                if (status.isConnected() != null) {
//                    progressBar.show();
//                    insertLoadOutCall();
//                } else {
//
//                    showAlertDialog("Alert", "No internet connection",
//                            "Try again", "Discard", "Constants.InsLoadInTag", null);
//
//                }
//
//
//            }
//        else if(!(String.valueOf(tag).equals("balance"))) {
//            if (isDataChangeInAddNew()) {
//                showAlertDialog("Alert", "Do you want to discard changes?", "Yes", "No", "continue",null);
//            } else {
//                CheckNetworkStatus status = new CheckNetworkStatus(this);
//                if (status.isConnected() != null) {
//                    progressBar.show();
//                    insertLoadOutCall();
//                } else {
//
//                    showAlertDialog("Alert", "No internet connection",
//                            "Try again", "Discard", "Constants.InsLoadInTag", null);
//
//                }
//
//            }
//        }
        try{
            if (String.valueOf(tag).equals("onetime")) {
                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {
                    if(LoginSharedPref.getEnableLoadoutSign().equals("Y"))
                    {
                        BadStockConfirmFragmentNew confirmDialog = new BadStockConfirmFragmentNew();
                        confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                    }
                    else {
                        progressBar.setCancelable(false);
                        progressBar.show();
                        getLocation();
                        insertLoadOutCall("",null);
                    }
                } else {

                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "Constants.InsLoadInTag", null);

                }
            }
            if (String.valueOf(tag).equals("back")) {
                finish();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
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
        try{
            switch (String.valueOf(tag)) {
                case Constants.InsLoadoutBadTag:{
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.InsLoadoutGoodTag);
                            logFile.generateKeyValueLog("Response", response);
                        }
                        showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                                getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadoutGoodTag, null);
                    } else {
                        try {
                            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsLoadoutBadJson, Constants.JSON_ARRAY_RESULT);
                            boolean shouldFinish = false;
                            boolean Finishflag = false;
                            android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(getApplicationContext()).getWritableDatabase();
                            dbOuter.beginTransaction();
                            try {
                            if (res.length > 0) {
                                Loggable.d(res[0][1]);
                                if (res[0][1].contains("Success"))
                                {
                                    if (logFile != null) {
                                        logFile.generateHeadLineLog(Constants.InsLoadoutBadTag);
                                        logFile.generateKeyValueLog("Response", res[0][1]);
                                    }
                                    int stkupdate = 0;
                                    for (int i = 0; i < itemList.size(); i++) {
                                        if(itemList.get(i).getWeighingItem().equals("Y"))
                                        {
                                            Double offloadqty = (Double.parseDouble(itemList.get(i).getCsOffload()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getCsOffloadUom()))) +
                                                    (Double.parseDouble(itemList.get(i).getPcOffload()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getPcOffloadUom())));

                                            Double adjqty = (Double.parseDouble(itemList.get(i).getCsAdjQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getCsAdjQtyUom()))) +
                                                    (Double.parseDouble(itemList.get(i).getPcAdjQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getPcAdjQtyUom())));

                                            Double endstk = (Double.parseDouble(itemList.get(i).getCsEndStock()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getCsEndStockUom()))) +
                                                    (Double.parseDouble(itemList.get(i).getPcEndStock()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getPcEndStockUom())));
                                            BadStockTableAdapter.updateoffloadqty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), offloadqty);
                                            BadStockTableAdapter.updateadjqty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), adjqty);
                                            BadStockTableAdapter.updateEndStk(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), endstk);
                                            BadStockTableAdapter.updateStockQty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), adjqty + offloadqty + endstk);
                                            stkupdate = 1;
                                        }
                                        else {
                                            int offloadqty = (Integer.parseInt(itemList.get(i).getCsOffload()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getCsOffloadUom()))) +
                                                    (Integer.parseInt(itemList.get(i).getPcOffload()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getPcOffloadUom())));

                                            int adjqty = (Integer.parseInt(itemList.get(i).getCsAdjQty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getCsAdjQtyUom()))) +
                                                    (Integer.parseInt(itemList.get(i).getPcAdjQty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getPcAdjQtyUom())));

                                            int endstk = (Integer.parseInt(itemList.get(i).getCsEndStock()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getCsEndStockUom()))) +
                                                    (Integer.parseInt(itemList.get(i).getPcEndStock()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getPcEndStockUom())));
                                            BadStockTableAdapter.updateoffloadqty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), offloadqty);
                                            BadStockTableAdapter.updateadjqty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), adjqty);
                                            BadStockTableAdapter.updateEndStk(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), endstk);
                                            BadStockTableAdapter.updateStockQty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), adjqty + offloadqty + endstk);
                                            stkupdate = 1;
                                        }
                                    }
                                    if (stkupdate == 1) {
                                        String headerId = "LOG-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
                                        String sig = "", comm = "";
                                        if (LoginSharedPref.getEnableLoadoutSign().equals("Y")) {
                                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
                                            SignImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                                            byte[] byteArray2 = stream.toByteArray();
                                            SignImageBitmap = null;
                                            String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                                            sig = encoded2;
                                            comm = comment1;

                                        } else {
                                            sig = null;
                                            comm = "";
                                        }

                                        int pkey = LoadOutBadHeaderTableAdapter.insertAllLoadOutBadHeaderDetails(dbOuter,"Y", "LO", headerId, sig, comm);
                                        if (pkey > 0) {
                                            ArrayList<LoadOutBadDetailsDataModel> Dmodel = new ArrayList<>();
                                            for (int i = 0; i < itemList.size(); i++) {
                                                LoadOutBadDetailsDataModel list = new LoadOutBadDetailsDataModel();
                                                list.setLoad_out_header_id(String.valueOf(pkey));
                                                list.setItem_id(itemList.get(i).getItem_id());
                                                list.setCurr_stk_case_qty(itemList.get(i).getCase_qty());
                                                list.setCurr_stk_case_uom(itemList.get(i).getCase_uom());
                                                list.setCurr_stk_piece_qty(itemList.get(i).getPiece_qty());
                                                list.setCurr_stk_piece_uom(itemList.get(i).getPiece_uom());
                                                list.setAdj_case_qty(itemList.get(i).getCsAdjQty());
                                                list.setAdj_case_uom(itemList.get(i).getCsAdjQtyUom());
                                                list.setAdj_piece_qty(itemList.get(i).getPcAdjQty());
                                                list.setAdj_piece_uom(itemList.get(i).getPcAdjQtyUom());
                                                list.setOffload_case_qty(itemList.get(i).getCsOffload());
                                                list.setOffload_case_uom(itemList.get(i).getCsOffloadUom());
                                                list.setOffload_piece_qty(itemList.get(i).getPcOffload());
                                                list.setOffload_piece_uom(itemList.get(i).getPcOffloadUom());
                                                list.setEnd_Stk_case_qty(itemList.get(i).getCsEndStock());
                                                list.setEnd_Stk_case_uom(itemList.get(i).getCsEndStockUom());
                                                list.setEnd_Stk_piece_qty(itemList.get(i).getPcEndStock());
                                                list.setEnd_Stk_piece_uom(itemList.get(i).getPcEndStockUom());
                                                list.setBal_stk_case_qty(itemList.get(i).getCsBalance());
                                                list.setBal_stk_case_uom("0");
                                                list.setBal_stk_piece_qty(itemList.get(i).getPcBalance());
                                                list.setBal_stk_piece_uom("0");
                                                list.setExcessQty(itemList.get(i).getExcessQty());
                                                Dmodel.add(list);
                                            }

                                            int id1 = LoadOutBadDetailsTableAdapter.insertAllLoadOutBadItemDetails(dbOuter,Dmodel);
                                            ArrayList<com.product.sfa.inventory.loadout.batch.BatchArrayList> model = TempLoadOutBatchTableAdapter.getAllBatchData(dbOuter);
                                            LoadOutBadBatchTableAdapter.insertAllDetailsData(dbOuter,model,pkey);



                                        }
                                    }
                                    //StockTableAdapter.deleteStockItemsData();

                                    CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
                                    if (statusnew.isConnected() != null) {
//commented this line by Minsha     insertVanStockPhp();
                                        String pKeyGR = "0", pKeyBR = "0";
                                        pKeyGR = LoadOutHeaderTableAdapter.getStatus(dbOuter);
                                        pKeyBR = LoadOutBadHeaderTableAdapter.getStatus(dbOuter);
                                        ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
                                        BadStockList = BadStockTableAdapter.getAllItems(dbOuter);
                                        ArrayList<StockDataModel> StockList = new ArrayList<>();
                                        //StockList = StockTableAdapter.getAllItems();
                                        StockList = StockTableAdapter.getAllItemstock(dbOuter);
                                        ArrayList<LoadHeaderDataModel> LoadList = new ArrayList<>();
                                        LoadList = LoadHeaderTableAdapter.getAllLoadHeaderData(dbOuter);

                                        if ((Integer.parseInt(pKeyGR) > 0 && Integer.parseInt(pKeyBR) > 0) ||
                                                (Integer.parseInt(pKeyGR) > 0 && BadStockList.size() <= 0) ||
                                                (Integer.parseInt(pKeyBR) > 0 && StockList.size() <= 0)
                                        ) {
                                            //UpdateLoadOutStatus();
                                            dbOuter.setTransactionSuccessful();
                                            shouldFinish = true;
                                        } else {
                                            //finish();
                                            shouldFinish = true;
                                            Finishflag = true;
                                            dbOuter.setTransactionSuccessful();

                                        }
                                    }

                                } else
                                {

                                    if (res[0][2].contains("Already")) {
                                        if (logFile != null) {
                                            logFile.generateHeadLineLog(Constants.InsLoadoutBadTag);
                                            logFile.generateKeyValueLog("Response", res[0][1]);
                                        }
                                        int stkupdate = 0;
                                        for (int i = 0; i < itemList.size(); i++) {
                                            if(itemList.get(i).getWeighingItem().equals("Y"))
                                            {
                                                Double offloadqty = (Double.parseDouble(itemList.get(i).getCsOffload()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getCsOffloadUom()))) +
                                                        (Double.parseDouble(itemList.get(i).getPcOffload()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getPcOffloadUom())));

                                                Double adjqty = (Double.parseDouble(itemList.get(i).getCsAdjQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getCsAdjQtyUom()))) +
                                                        (Double.parseDouble(itemList.get(i).getPcAdjQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getPcAdjQtyUom())));

                                                Double endstk = (Double.parseDouble(itemList.get(i).getCsEndStock()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getCsEndStockUom()))) +
                                                        (Double.parseDouble(itemList.get(i).getPcEndStock()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getPcEndStockUom())));
                                                BadStockTableAdapter.updateoffloadqty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), offloadqty);
                                                BadStockTableAdapter.updateadjqty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), adjqty);
                                                BadStockTableAdapter.updateEndStk(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), endstk);
                                                BadStockTableAdapter.updateStockQty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), adjqty + offloadqty + endstk);
                                                stkupdate = 1;
                                            }

                                            else{
                                                int offloadqty = (Integer.parseInt(itemList.get(i).getCsOffload()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getCsOffloadUom()))) +
                                                        (Integer.parseInt(itemList.get(i).getPcOffload()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getPcOffloadUom())));


                                                int adjqty = (Integer.parseInt(itemList.get(i).getCsAdjQty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getCsAdjQtyUom()))) +
                                                        (Integer.parseInt(itemList.get(i).getPcAdjQty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getPcAdjQtyUom())));

                                                int endstk = (Integer.parseInt(itemList.get(i).getCsEndStock()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getCsEndStockUom()))) +
                                                        (Integer.parseInt(itemList.get(i).getPcEndStock()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getPcEndStockUom())));
                                                BadStockTableAdapter.updateoffloadqty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), offloadqty);
                                                BadStockTableAdapter.updateadjqty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), adjqty);
                                                BadStockTableAdapter.updateEndStk(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), endstk);
                                                BadStockTableAdapter.updateStockQty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), adjqty + offloadqty + endstk);
                                                stkupdate = 1;
                                            }
                                        }
                                        if (stkupdate == 1) {
                                            String headerId = "LOG-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
                                            String sig = "", comm = "";
                                            if (LoginSharedPref.getEnableLoadoutSign().equals("Y")) {
                                                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                                                SignImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                                                byte[] byteArray2 = stream.toByteArray();
                                                SignImageBitmap = null;
                                                String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                                                sig = encoded2;
                                                comm = comment1;

                                            } else {
                                                sig = null;
                                                comm = "";
                                            }
                                            int pkey = LoadOutBadHeaderTableAdapter.insertAllLoadOutBadHeaderDetails(dbOuter,"Y", "LO", headerId, sig, comm);
                                            if (pkey > 0) {
                                                ArrayList<LoadOutBadDetailsDataModel> Dmodel = new ArrayList<>();
                                                for (int i = 0; i < itemList.size(); i++) {
                                                    LoadOutBadDetailsDataModel list = new LoadOutBadDetailsDataModel();
                                                    list.setLoad_out_header_id(String.valueOf(pkey));
                                                    list.setItem_id(itemList.get(i).getItem_id());
                                                    list.setCurr_stk_case_qty(itemList.get(i).getCase_qty());
                                                    list.setCurr_stk_case_uom(itemList.get(i).getCase_uom());
                                                    list.setCurr_stk_piece_qty(itemList.get(i).getPiece_qty());
                                                    list.setCurr_stk_piece_uom(itemList.get(i).getPiece_uom());
                                                    list.setAdj_case_qty(itemList.get(i).getCsAdjQty());
                                                    list.setAdj_case_uom(itemList.get(i).getCsAdjQtyUom());
                                                    list.setAdj_piece_qty(itemList.get(i).getPcAdjQty());
                                                    list.setAdj_piece_uom(itemList.get(i).getPcAdjQtyUom());
                                                    list.setOffload_case_qty(itemList.get(i).getCsOffload());
                                                    list.setOffload_case_uom(itemList.get(i).getCsOffloadUom());
                                                    list.setOffload_piece_qty(itemList.get(i).getPcOffload());
                                                    list.setOffload_piece_uom(itemList.get(i).getPcOffloadUom());
                                                    list.setEnd_Stk_case_qty(itemList.get(i).getCsEndStock());
                                                    list.setEnd_Stk_case_uom(itemList.get(i).getCsEndStockUom());
                                                    list.setEnd_Stk_piece_qty(itemList.get(i).getPcEndStock());
                                                    list.setEnd_Stk_piece_uom(itemList.get(i).getPcEndStockUom());
                                                    list.setBal_stk_case_qty(itemList.get(i).getCsBalance());
                                                    list.setBal_stk_case_uom("0");
                                                    list.setBal_stk_piece_qty(itemList.get(i).getPcBalance());
                                                    list.setBal_stk_piece_uom("0");
                                                    list.setExcessQty(itemList.get(i).getExcessQty());
                                                    Dmodel.add(list);
                                                }


                                                int id1 = LoadOutBadDetailsTableAdapter.insertAllLoadOutBadItemDetails(dbOuter,Dmodel);
                                                ArrayList<com.product.sfa.inventory.loadout.batch.BatchArrayList> model = TempLoadOutBatchTableAdapter.getAllBatchData(dbOuter);
                                                LoadOutBadBatchTableAdapter.insertAllDetailsData(dbOuter,model,pkey);

                                            }
                                        }
                                        //StockTableAdapter.deleteStockItemsData();

                                        CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
                                        if (statusnew.isConnected() != null) {
//commented this line by Minsha         insertVanStockPhp();
                                            String pKeyGR = "0", pKeyBR = "0";
                                            pKeyGR = LoadOutHeaderTableAdapter.getStatus(dbOuter);
                                            pKeyBR = LoadOutBadHeaderTableAdapter.getStatus(dbOuter);
                                            ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
                                            BadStockList = BadStockTableAdapter.getAllItems(dbOuter);
                                            ArrayList<StockDataModel> StockList = new ArrayList<>();
                                            //StockList = StockTableAdapter.getAllItems();
                                            StockList = StockTableAdapter.getAllItemstock(dbOuter);
                                            ArrayList<LoadHeaderDataModel> LoadList = new ArrayList<>();
                                            LoadList = LoadHeaderTableAdapter.getAllLoadHeaderData(dbOuter);

                                            if ((Integer.parseInt(pKeyGR) > 0 && Integer.parseInt(pKeyBR) > 0) ||
                                                    (Integer.parseInt(pKeyGR) > 0 && BadStockList.size() <= 0) ||
                                                    (Integer.parseInt(pKeyBR) > 0 && StockList.size() <= 0)
                                            ) {
                                                //UpdateLoadOutStatus();
                                                dbOuter.setTransactionSuccessful();
                                                shouldFinish = true;
                                            } else {
                                                //finish();
                                                shouldFinish = true;
                                                Finishflag = true;
                                                dbOuter.setTransactionSuccessful();

                                            }
                                        }
                                    } else {
                                        if (logFile != null) {
                                            logFile.generateHeadLineLog(Constants.InsLoadoutBadTag);
                                            logFile.generateKeyValueLog("Response", res[0][2]);
                                        }
                                        showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);

                                    }
                                }
                            }
                            }
                            catch (Exception e) {
                                    e.printStackTrace();
                                    android.util.Log.e("InvoiceConfirmation", "Transaction failed", e);
                                } finally {
                                    if (dbOuter.inTransaction()) {
                                        dbOuter.endTransaction();
                                    }
                                }
                                if (shouldFinish) {
                                    if(Finishflag)
                                    {
                                        finish();
                                    }
                                    else {
                                        UpdateLoadOutStatus();
                                    }
                                }
                                else
                                {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.try_again), getResources().getString(R.string.ok), "", "","");
                                }
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.InsLoadoutBadPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                    break;
                }

                case Constants.InsVanStockTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.InsVanStockTag);
                            logFile.generateKeyValueLog("Response", response);
                        }
                        showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                                getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadInTag, null);
                    } else {
                        try {
                            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsVanStockJson, Constants.JSON_ARRAY_RESULT);
                            if (res.length > 0) {
                                Loggable.d(res[0][1]);
                                if (res[0][1].contains("Success")) {
                                    if (logFile != null) {
                                        logFile.generateHeadLineLog(Constants.InsVanStockTag);
                                        logFile.generateKeyValueLog("Response", res[0][1]);
                                    }


                                    String pKeyGR = "0", pKeyBR = "0";
                                    pKeyGR = LoadOutHeaderTableAdapter.getStatus();
                                    pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();
                                    ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
                                    BadStockList = BadStockTableAdapter.getAllItems();
                                    ArrayList<StockDataModel> StockList = new ArrayList<>();
                                    //StockList = StockTableAdapter.getAllItems();
                                    StockList = StockTableAdapter.getAllItemstock();
                                    ArrayList<LoadHeaderDataModel> LoadList = new ArrayList<>();
                                    LoadList = LoadHeaderTableAdapter.getAllLoadHeaderData();

                                    if ((Integer.parseInt(pKeyGR) > 0 && Integer.parseInt(pKeyBR) > 0) ||
                                            (Integer.parseInt(pKeyGR) > 0 && BadStockList.size() <= 0) ||
                                            (Integer.parseInt(pKeyBR) > 0 && StockList.size() <= 0)
                                    ) {
                                        UpdateLoadOutStatus();
                                    } else {
                                        finish();
                                    }

                                } else {

                                    if (logFile != null) {
                                        logFile.generateHeadLineLog(Constants.InsVanStockTag);
                                        logFile.generateKeyValueLog("Response", res[0][2]);
                                    }
                                    showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                                }
                            }
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.InsVanStockPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                    break;
                }


                case SelupdateLoadOutStatusTag:

                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    if (response.contains(Constants.JSON_NO_DATA)) {

                    } else {
                        try {
                            String[][] res = CustomVolleyRequest.returnResponse(response,
                                    Constants.SelupdateLoadOutStatusJson, Constants.JSON_ARRAY_RESULT);
                            if (res.length > 0) {
                                StartEndDayProcessSharedPref.setAppProcessComplete(true);
                                // if (res[0][0].contains("Success") || res[0][1].contains("Success")){
                                finish();
                            }
                        }catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.SelupdateLoadOutStatusPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                default:
                    break;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void UpdateLoadOutStatus() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + SelupdateLoadOutStatusPHP)
                        .setListener(this)
                        .setKeys(SelupdateLoadOutStatusKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getString(R.string.datakey)})
                        .setTag(SelupdateLoadOutStatusTag)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "","");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.InsLoadoutBadTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsLoadoutBadPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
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
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;

            case Constants.SelupdateLoadOutStatusTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.SelupdateLoadOutStatusPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
        }
    }

    private void filteredData() {
        try{

            if (FilterTableAdapter.getAllFiltersForPage("LoadOutGs", getString(R.string.flt_type_cat)).size() > 0 ||
                    FilterTableAdapter.getAllFiltersForPage("LoadOutGs", getString(R.string.flt_type_subcat)).size() > 0) {
                ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
//                list.clear();
                for (int i = 0; i < itemList.size(); i++) {
                    VanGoodStockArrayList model = itemList.get(i);
                    if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
                        list.add(model);
                    }
                }
                goodStockAdapter.updateList(list);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (list.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                }
                ivDot.setVisibility(View.VISIBLE);
            } else {
                goodStockAdapter.updateList(itemList);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (itemList.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
                    btnConfirm.setVisibility(View.INVISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                    btnConfirm.setVisibility(View.VISIBLE);
                }
                ivDot.setVisibility(View.INVISIBLE);

            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("LoadOutGs", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("LoadOutGs", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }

    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0 ) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }
    private String[] getQtyDistributionD(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }

    private String[] getLQtyDistributionD(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0 ) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }

    @Override
    public void OpenPopup(int pos, int index) {
        try{
            if (RouteItemsTableAdapter.getSpec(itemList.get(index).getItem_id()).equals("Y")){
                Intent intent = new Intent(this, LoadOutBatchNewActivity.class);
                intent.putExtra("page", "addNew");

                intent.putExtra("itemId", itemList.get(index).getItem_id());
                intent.putExtra("itemCode", itemList.get(index).getItemCode());
                intent.putExtra("itemName", itemList.get(index).getItemName());
                intent.putExtra("vanStkTotal", itemList.get(index).getQuantity());
                intent.putExtra("vanStkHUom", itemList.get(index).getCase_uom());
                intent.putExtra("vanStkHQty", itemList.get(index).getCase_qty());
                intent.putExtra("vanStkLUom", itemList.get(index).getPiece_uom());
                intent.putExtra("vanStkLQty", itemList.get(index).getPiece_qty());

                intent.putExtra("endStkHUom", itemList.get(index).getCsEndStockUom());
                intent.putExtra("endStkLUom", itemList.get(index).getPcEndStockUom());
                intent.putExtra("endStkHQty", itemList.get(index).getCsEndStock());
                intent.putExtra("endStkLQty", itemList.get(index).getPcEndStock());

                intent.putExtra("offloadHUom", itemList.get(index).getCsOffloadUom());
                intent.putExtra("offloadLUom", itemList.get(index).getPcOffloadUom());
                intent.putExtra("offloadHQty", itemList.get(index).getCsOffload());
                intent.putExtra("offloadLQty", itemList.get(index).getPcOffload());

                intent.putExtra("adjHUom", itemList.get(index).getCsAdjQtyUom());
                intent.putExtra("adjLUom", itemList.get(index).getPcAdjQtyUom());
                intent.putExtra("adjHQty", itemList.get(index).getCsAdjQty());
                intent.putExtra("adjLQty", itemList.get(index).getPcAdjQty());

                intent.putExtra("excessQty", itemList.get(index).getExcessQty());
                intent.putExtra("weighingItem", itemList.get(index).getWeighingItem());
                intent.putExtra("index", String.valueOf(index));
                intent.putExtra("pos", String.valueOf(pos));


                intent.putExtra("transferID","");
                intent.putExtra("transDate", "");
                intent.putExtra("transStatus","");
                intent.putExtra("routeName","");
                startActivityForResult(intent,1);

            }
            else  if (RouteItemsTableAdapter.getSpec(itemList.get(index).getItem_id()).equals("S")){
                Intent intent = new Intent(this, LoadOutSerialBRNewActivity.class);
                intent.putExtra("page", "addNew");

                intent.putExtra("itemId", itemList.get(index).getItem_id());
                intent.putExtra("itemCode", itemList.get(index).getItemCode());
                intent.putExtra("itemName", itemList.get(index).getItemName());
                intent.putExtra("vanStkTotal", itemList.get(index).getQuantity());
                intent.putExtra("vanStkHUom", itemList.get(index).getCase_uom());
                intent.putExtra("vanStkHQty", itemList.get(index).getCase_qty());
                intent.putExtra("vanStkLUom", itemList.get(index).getPiece_uom());
                intent.putExtra("vanStkLQty", itemList.get(index).getPiece_qty());

                intent.putExtra("endStkHUom", itemList.get(index).getCsEndStockUom());
                intent.putExtra("endStkLUom", itemList.get(index).getPcEndStockUom());
                intent.putExtra("endStkHQty", itemList.get(index).getCsEndStock());
                intent.putExtra("endStkLQty", itemList.get(index).getPcEndStock());

                intent.putExtra("offloadHUom", itemList.get(index).getCsOffloadUom());
                intent.putExtra("offloadLUom", itemList.get(index).getPcOffloadUom());
                intent.putExtra("offloadHQty", itemList.get(index).getCsOffload());
                intent.putExtra("offloadLQty", itemList.get(index).getPcOffload());

                intent.putExtra("adjHUom", itemList.get(index).getCsAdjQtyUom());
                intent.putExtra("adjLUom", itemList.get(index).getPcAdjQtyUom());
                intent.putExtra("adjHQty", itemList.get(index).getCsAdjQty());
                intent.putExtra("adjLQty", itemList.get(index).getPcAdjQty());

                intent.putExtra("excessQty", itemList.get(index).getExcessQty());
                intent.putExtra("index", String.valueOf(index));
                intent.putExtra("pos", String.valueOf(pos));


                intent.putExtra("transferID","");
                intent.putExtra("transDate", "");
                intent.putExtra("transStatus","");
                intent.putExtra("routeName","");
                startActivityForResult(intent,1);

            }
            else {
                FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                Fragment prev = getSupportFragmentManager().findFragmentByTag("loadOutBad");
                if (prev != null) {
                    ft.remove(prev);
                }
                ft.addToBackStack(null);
                loadOutGoodFragmentnew = new LoadOutBadNonBatchNewFragment();
                Bundle bundle = new Bundle();
                bundle.putString("itemId", itemList.get(index).getItem_id());
                bundle.putString("itemCode", itemList.get(index).getItemCode());
                bundle.putString("itemName", itemList.get(index).getItemName());
                bundle.putString("vanStkTotal", itemList.get(index).getQuantity());
                bundle.putString("vanStkHUom", itemList.get(index).getCase_uom());
                bundle.putString("vanStkHQty", itemList.get(index).getCase_qty());
                bundle.putString("vanStkLUom", itemList.get(index).getPiece_uom());
                bundle.putString("vanStkLQty", itemList.get(index).getPiece_qty());

                bundle.putString("endStkHUom", itemList.get(index).getCsEndStockUom());
                bundle.putString("endStkLUom", itemList.get(index).getPcEndStockUom());
                bundle.putString("endStkHQty", itemList.get(index).getCsEndStock());
                bundle.putString("endStkLQty", itemList.get(index).getPcEndStock());

                bundle.putString("offloadHUom", itemList.get(index).getCsOffloadUom());
                bundle.putString("offloadLUom", itemList.get(index).getPcOffloadUom());
                bundle.putString("offloadHQty", itemList.get(index).getCsOffload());
                bundle.putString("offloadLQty", itemList.get(index).getPcOffload());

                bundle.putString("adjHUom", itemList.get(index).getCsAdjQtyUom());
                bundle.putString("adjLUom", itemList.get(index).getPcAdjQtyUom());
                bundle.putString("adjHQty", itemList.get(index).getCsAdjQty());
                bundle.putString("adjLQty", itemList.get(index).getPcAdjQty());

                bundle.putString("excessQty", itemList.get(index).getExcessQty());
                bundle.putString("is_weighing", itemList.get(index).getWeighingItem());
                bundle.putString("index", String.valueOf(index));
                bundle.putString("pos", String.valueOf(pos));

                loadOutGoodFragmentnew.setArguments(bundle);
                loadOutGoodFragmentnew.show(getSupportFragmentManager(), "loadBadGood");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void Confirm(String endStkHUom, String endStkLUom, String endStkHQty, String endStkLQty,
                        String offloadHUom, String offloadLUom, String offloadHQty, String offloadLQty,
                        String adjHUom, String adjLUom, String adjHQty, String adjLQty,String excessQty, int pos, int index) {
        itemList.get(index).setCsEndStockUom(endStkHUom);
        itemList.get(index).setPcEndStockUom(endStkLUom);
        itemList.get(index).setCsEndStock(endStkHQty);
        itemList.get(index).setPcEndStock(endStkLQty);
        itemList.get(index).setCsOffloadUom(offloadHUom);
        itemList.get(index).setPcOffloadUom(offloadLUom);
        itemList.get(index).setCsOffload(offloadHQty);
        itemList.get(index).setPcOffload(offloadLQty);
        itemList.get(index).setCsAdjQtyUom(adjHUom);
        itemList.get(index).setPcAdjQtyUom(adjLUom);
        itemList.get(index).setCsAdjQty(adjHQty);
        itemList.get(index).setPcAdjQty(adjLQty);
        itemList.get(index).setExcessQty(excessQty);
        goodStockAdapter.notifyItemChanged(pos);

    }

    @Override
    public void GoodStockConfirm(String comment, Bitmap img) {
        progressBar.setCancelable(false);
        progressBar.show();
        insertLoadOutCall(comment,img);
    }


    public void insertVanStockPhp() {


        progressBar.setCancelable(false);
        progressBar.setTitle(getResources().getString(R.string.Please_wait));
        progressBar.setDescription(getResources().getString(R.string.Sync_VanStock));

        if (!progressBar.isShowing()) {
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

        Loggable.d("VanStockBatchJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);
    }

    private String getVanStockItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        vanStock_list= StockTableAdapter.getAllItemsGRBR();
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
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1) {
            if (resultCode == RESULT_OK) {




                String endStkHUom = data.getStringExtra("endStkHUom");
                String endStkLUom = data.getStringExtra("endStkLUom");
                String endStkHQty = data.getStringExtra("endStkHQty");
                String endStkLQty = data.getStringExtra("endStkLQty");
                String offloadHUom = data.getStringExtra("offloadHUom");
                String offloadLUom = data.getStringExtra("offloadLUom");
                String offloadHQty = data.getStringExtra("offloadHQty");
                String offloadLQty = data.getStringExtra("offloadLQty");

                String adjHUom = data.getStringExtra("adjHUom");
                String adjLUom = data.getStringExtra("adjLUom");
                String adjHQty = data.getStringExtra("adjHQty");
                String adjLQty = data.getStringExtra("adjLQty");
                String Index = data.getStringExtra("Index");
                Confirm(endStkHUom,endStkLUom,endStkHQty,endStkLQty,
                        offloadHUom,offloadLUom,offloadHQty,offloadLQty,adjHUom,adjLUom,adjHQty,adjLQty,"0",
                        Integer.parseInt(Index),Integer.parseInt(Index));


//
//                Intent intent = new Intent();
//                intent.putExtra("Huom", HigherUOMnameId);
//                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                intent.putExtra("Luom", LowerUOMnameId);
//                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
//                intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
//                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
//                intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
//                intent.putExtra("Index", String.valueOf(Index));
//
//                Log.d("tempTable", tempTable);
            }
        }
    }
}