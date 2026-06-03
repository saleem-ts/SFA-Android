package com.product.sfa.lmd.Inventory.lmdloadout.good;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.view.Gravity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.lmd.Inventory.lmdloadout.badreturn.LoadInDetailsDataModel;
import com.product.sfa.lmd.Inventory.lmdloadout.badreturn.LoadInHeaderDataModel;
import com.product.sfa.lmd.Inventory.lmdloadout.notprocessed.NDNoBatchFragment;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.partiallydelivereddetail.PartiallyDeliveredDetailArrayList;
import com.product.sfa.lmd.Inventory.loadin.LoadInDetailsLMDListener;
import com.product.sfa.lmd.customer.customeroperation.Return.SignatureDialogFragment;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutDetailsTableLMDAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableLMDAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadoutSerialTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;


public class GoodReturnDetailActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, DamageDetailAdapter.BadReturnDetailAdapterListener,
        LoadInDetailsLMDListener, SignatureDialogFragment.SignatureCallBackListener {

    private ArrayList<PartiallyDeliveredDetailArrayList> item_list = new ArrayList<>();
    private RecyclerView rvItems;
    private Spinner categorySpinnerr, itemSpinner;
    SpinnerAdapter categoryAdapterr, itemAdapter;
    private ArrayList<SpinnerDataModel> categoryListt, itemList;
    ImageView ivBack, ivSearch, ivClear, ivFilter, ivDot;
    Button btnAlphabet, btnConfirm;
    RelativeLayout rl_title,rlBack;
    EditText etSearch;
    private LogFile logFile;
    TextView tvActivityTitle, tvCustomerId, tvName, tvReturnRefId, tvDate, tvDivider, tvTime, tvNoData,tvCusCode;
    View albView;
    LanguageManager languageManager;
    NDNoBatchFragment dialogFragment;
    public ProgressBar progressBar;
    private String rtnID,retID,rrh_ID, customerName, date, rtnRefNo, shortCusName, intentFlag, otyName, loadOutType, driverID, customerID,time;
    private DamageDetailAdapter damage_adapter;
    private static String FilterFlag = "badReturn";
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    ArrayList<BatchArrayList> batchArray = new ArrayList<>();
    String comment1,reasonId;
    Bitmap SignImageBitmap;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        FilterTableAdapter.init(this);
        LoadOutHeaderTableAdapter.init(this);
        LoadOutBatchTableAdapter.init(this);
        LoadOutDetailsTableAdapter.init(this);
        LoadoutSerialTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        LoadOutHeaderTableLMDAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        LoadOutDetailsTableLMDAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_damage_detail);
        cast();
        getIntentValues();
        initValuesToViews();
        initCustomerRecyclerView();
        damageDetailPhpCall();
        setCategorySpinner();
//        FilterTableAdapter.clearAllFiltersForPage(FilterFlag);
        // getcustomerdata();
        listener();
        setSpinnerCategory();
        setSpinnerItems();
        // fontSizeAssign(screenTextSize);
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
    public void onBackPressed() {
        finish();
    }

    //    private void getcustomerdata() {
//        for(int i=0;i< item_name.length;i++)
//        {
//            PartiallyDeliveredDetailArrayList model = new PartiallyDeliveredDetailArrayList();
//            model.setItemName(item_name[i]);
//            model.setFinQty(fin_qty[i]);
//            model.setRtnQty(rtn_qty[i]);
//            model.setAdjQty(adj_qty[i]);
//            item_list.add(model);
//
//        }
//        damage_adapter.notifyDataSetChanged();
//
//    }
    @Override
    protected void onResume() {
        super.onResume();

//m        filteredData();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        FilterTableAdapter.clearAllFiltersForPage(FilterFlag);
    }

    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        intentFlag = savedInstanceState.getString("intentFlag");
        rtnID = savedInstanceState.getString("rtnID");
        rrh_ID = savedInstanceState.getString("rrh_ID");
        retID = savedInstanceState.getString("retID");
        customerName = savedInstanceState.getString("cusName");
        shortCusName = savedInstanceState.getString("cusShortName");
        date = savedInstanceState.getString("createdDate");
        rtnRefNo = savedInstanceState.getString("rtnNum");
        loadOutType = savedInstanceState.getString("loadOutType");
        customerID = savedInstanceState.getString("customerID");
        time = savedInstanceState.getString("time");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("intentFlag", intentFlag);
        outState.putString("rtnID", rtnID);
        outState.putString("rrh_ID", rrh_ID);
        outState.putString("retID", retID);
        outState.putString("cusName", customerName);
        outState.putString("cusShortName", shortCusName);
        outState.putString("createdDate", date);
        outState.putString("rtnNum", rtnRefNo);
        outState.putString("loadOutType", loadOutType);
        outState.putString("customerID", customerID);
        outState.putString("time", time);
    }

    private void getIntentValues() {
        try{
        if (getIntent().hasExtra("intentFlag")) {
            intentFlag = getIntent().getStringExtra("intentFlag");
            rtnID = getIntent().getStringExtra("rtnID");
            rrh_ID = getIntent().getStringExtra("rrh_ID");
            retID = getIntent().getStringExtra("retID");
            customerName = getIntent().getStringExtra("cusName");
            shortCusName = getIntent().getStringExtra("cusShortName");
            date = getIntent().getStringExtra("createdDate");
            rtnRefNo = getIntent().getStringExtra("rtnNum");
            loadOutType = getIntent().getStringExtra("loadOutType");
            customerID = getIntent().getStringExtra("customerID");
            time = getIntent().getStringExtra("time");
        } else {
            throw new RuntimeException("No intentFlag has been send via intent");
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlBack = albView.findViewById(R.id.rl_back);
        ivSearch = findViewById(R.id.iv_search_damage_detail);
        ivFilter = findViewById(R.id.iv_filter_damage_detail);
        ivDot = findViewById(R.id.iv_greendot_damage_detail);
        etSearch = findViewById(R.id.et_search_damage_detail);
        ivClear = findViewById(R.id.iv_clear_damage_detail);
        tvCustomerId = findViewById(R.id.tv_customer_id_fully_container);
        tvName = findViewById(R.id.tv_customer_name_fully_container);
        tvCusCode = findViewById(R.id.tv_customer_code_fully_container);
//        tvReturnRefId = findViewById(R.id.tv_dispatch_id_fully_container);
        tvDivider = findViewById(R.id.tv_divider_fully_container);
        tvDate = findViewById(R.id.tv_dispatch_id_fully_container);
        tvTime = findViewById(R.id.tv_customer_time_fully_container);
        btnConfirm = findViewById(R.id.btn_confirm_damage_detail);
        tvNoData = findViewById(R.id.tv_nodata_damage_loadout_details);
        btnAlphabet = findViewById(R.id.btn_customer_icon_fully_container);
        rl_title = albView.findViewById(R.id.rl_back);
        languageManager = new LanguageManager(this);
        categorySpinnerr = findViewById(R.id.sp_categories_damage_detail);
        itemSpinner = findViewById(R.id.sp_completed_items_damage_detail);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        categoryListt = new ArrayList<>();
        itemList = new ArrayList<>();
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.rl_damage_detail));
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void fontSizeAssign(float i) {
//        tvActivityTitle.setTextSize(i + 2);
        tvCustomerId.setTextSize(i);
        tvName.setTextSize(i - 2);
        tvCusCode.setTextSize(i - 2);
//        tvReturnRefId.setTextSize(i);
        tvDate.setTextSize(i - 2);
        tvTime.setTextSize(i);
        tvDivider.setTextSize(i);

    }

    private void initValuesToViews() {
        try{

        tvActivityTitle.setText(R.string.Lgood_return);
        if (languageManager.getLang().equals("en"))
        tvName.setText( " - "+ customerName);
        else
            tvName.setText(  customerName +" - ");
        tvCustomerId.setText(rtnRefNo);
        tvDate.setText(date);
        tvTime.setText("");
        tvCusCode.setText(shortCusName );
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
//        tvReturnRefId.setText("");
    }

    private void setSpinnerCategory() {
        String[] sections = {otyName};
        for (int i = 0; i < sections.length; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            categoryListt.add(model);
        }
        categoryAdapterr = new SpinnerAdapter(GoodReturnDetailActivity.this, categoryListt);
        categorySpinnerr.setAdapter(categoryAdapterr);
    }

    private void setSpinnerItems() {
        try{
        String[] sections = {getString(R.string.items), getString(R.string.Shirt), getString(R.string.Trousers), getString(R.string.Neck_Tie)};
        for (int i = 0; i < 4; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            itemList.add(model);
        }
        itemAdapter = new SpinnerAdapter(GoodReturnDetailActivity.this, itemList);
        itemSpinner.setAdapter(itemAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private void initCustomerRecyclerView() {
        try{
        rvItems = findViewById(R.id.rv_items_good_detail);
        setCustomerLayoutManager();
        damage_adapter = new DamageDetailAdapter(this, item_list);
        rvItems.setAdapter(damage_adapter);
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
        damage_adapter.notifyDataSetChanged();
    }

    private void listener() {
        try{
        ivFilter.setOnClickListener(v -> {
            Intent intent = new Intent(GoodReturnDetailActivity.this, FilterActivity.class);
            intent.putExtra("fromPage", FilterFlag);
            intent.putExtra("customer_id", customerID);
            startActivity(intent);
        });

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
                damage_adapter.updateList(filter(editable.toString().toLowerCase()));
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

        btnConfirm.setOnClickListener(view -> {
            showAlertDialog("", getString(R.string.Do_you_want_to_update_this_good_damaged), getString(R.string.yes), getString(R.string.no), "Confirm", null);
//            customToastCall("LoadOut has been done successfully", false, 2);
//            Intent intent = new Intent(getApplicationContext(), DamageHomeActivity.class);
//            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//            intent.putExtra("EXIT", true);
//            startActivity(intent);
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void setCategorySpinner() {
        try{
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

        categoryAdapter = new SpinnerAdapter(GoodReturnDetailActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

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

        subCatAdapter = new SpinnerAdapter(GoodReturnDetailActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }
    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<PartiallyDeliveredDetailArrayList> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            PartiallyDeliveredDetailArrayList model = item_list.get(i);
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
        damage_adapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
    }

    //m    private void damageDetailPhpCall(String query) {
//        new CustomVolleyRequest.Builder()
//                .with(this)
//                .setUrl(URL + Constants.LoReworkDetailPHP)
//                .setTag(Constants.LoReworkDetailTag)
//                .setKeys(Constants.LoReworkDetailRequestKeys)
//                .setValues(new String[]{rtnID, query, getString(R.string.datakey)})
//                .setListener(this)
//                .setLogfile(true)
//                .start();
//m    }
    private void damageDetailPhpCall() {
        try{
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(MyApplication.URLNEW + Constants.LoReworkDetailPHP)
                .setTag(Constants.LoReworkDetailTag)
                .setKeys(Constants.LoReworkDetailRequestKeys)
//            .setValues(new String[]{retID})
                .setValues(new String[]{rrh_ID,rtnID})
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


    private void handleResponseDamageDetail(String response) {
        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoReworkDetailJson, Constants.JSON_ARRAY_RESULT);
        if (res.length > 0) {
            try {
                clearData();
                int i = 0;
                for (String[] re : res) {
                    PartiallyDeliveredDetailArrayList model = new PartiallyDeliveredDetailArrayList();
                    model.setItmId(re[1]);
                    if (languageManager.getLang().equals("en")){
                        model.setItemName(re[2]);}
                    else{
                        model.setItemName(re[11]);
                    }
                    model.setDelId(rtnID);
                    model.setItemCode(re[3]);
                    model.setSpec(re[4]);
                    model.setReasonId(re[28]);
                    model.setUom((re[17].length() == 0)? "0" : re[17]);
                    model.setRtnCsQty((re[19].length() == 0)? "0" : re[19]);
                    model.setRtnCsUom((re[18].length() == 0)? "0" : re[18]);
                    model.setRtnPcQty((re[21].length() == 0)? "0" : re[21]);
                    model.setRtnPcUom((re[20].length() == 0)? "0" : re[20]);

                    model.setAdjCsQty("0");
                    model.setAdjCsUom((re[18].length() == 0)? "0" : re[18]);
                    model.setAdjPcQty("0");
                    model.setAdjPcUom((re[20].length() == 0)? "0" : re[20]);

                    model.setFinCsQty((re[19].length() == 0)? "0" : re[19]);
                    model.setFinCsUom((re[18].length() == 0)? "0" : re[18]);
                    model.setFinPcQty((re[21].length() == 0)? "0" : re[21]);
                    model.setFinPcUom((re[20].length() == 0)? "0" : re[20]);

                    model.setCatId((re[8].length() == 0) ? "0" : re[8]);
                    model.setSubCatId((re[9].length() == 0) ? "0" : re[9]);
                    model.setDsd_TransType((re[31].length() == 0) ? "0" : re[31]);
                    model.setWeighingItem(re[32]);
                    model.setExcessQty("0");
                    model.setIndex(String.valueOf(i));
                    i++;
                    item_list.add(model);
                }
                for (String[] re : res) {
                    String batchJson = "{\"BatchSerial\":" + re[30] + "}";
                    if (re[4].equals("S") || re[4].equals("Y")) {

                        String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.SelRetunBatchJson,
                                Constants.JSON_ARRAY_BATCH_SERIAL);
                        batchArray.clear();
                        for (int j = 0; j < resNew.length; j++) {
                            BatchArrayList model1 = new BatchArrayList();
                            model1.setDspSerialId(resNew[j][0]);
                            model1.setDspDetailId(resNew[j][1]);
                            model1.setItemId(re[1]);
                            model1.setBatch_Code(resNew[j][2]);
                            model1.setBatchNumber(resNew[j][2]);
                            model1.setBatch_Date(resNew[j][3]);
                            model1.setBatch_Uom(resNew[j][4]);
                            model1.setAdjQty("0");
                            model1.setLiQty(resNew[j][5]);
                            model1.setSysQty(resNew[j][5]);
//                            model1.setBatch_lineNo(resNew[j][7]);
                            model1.setDspId(rtnID);
                            model1.setTransType(re[31]);
                            batchArray.add(model1);
                        }
                        if(re[4].equals("Y")) {
                            LoadOutBatchTableAdapter.insertAllReturnBatchData(batchArray,"R",re[1],rtnID,re[31]);
                        }
                        else if(re[4].equals("S")) {
                            LoadoutSerialTableAdapter.insertAllSerialData(batchArray,"R",re[1],rtnID,re[31]);
                        }
                    }
                }
                damage_adapter.notifyDataSetChanged();
                damage_adapter.updateList(item_list);
                if (item_list.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                }
            }
            catch (Exception ex)
            {
                showAlertDialog("Error occurred", ex.toString(), getString(R.string.ok), "", "", null);

            }

        } else {

        }
    }

    private void insDamagePhpCall() {


    }

    private String getBadReturnItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < item_list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("lod_prd_ID", item_list.get(i).getItmId());
                obj.put("lod_HigherUOM",item_list.get(i).getRtnCsUom());
                obj.put("lod_LowerUOM",item_list.get(i).getRtnPcUom());
                obj.put("lod_HigherQty", item_list.get(i).getRtnCsQty());
                obj.put("lod_LowerQty", item_list.get(i).getRtnPcQty());
                obj.put("lod_FinalHigherQty",item_list.get(i).getFinCsQty());
                obj.put("lod_FinalLowerQty",item_list.get(i).getFinPcQty());
                obj.put("lod_AdjHigherQty",item_list.get(i).getAdjCsQty());
                obj.put("lod_AdjLowerQty",item_list.get(i).getAdjPcQty());
                obj.put("lod_FinalHigherUOM",item_list.get(i).getFinCsUom());
                obj.put("lod_FinalLowerUOM",item_list.get(i).getFinPcUom());
                obj.put("lod_AdjHigherUOM",item_list.get(i).getAdjCsUom());
                obj.put("lod_AdjLowerUOM",item_list.get(i).getAdjPcUom());
                obj.put("lod_ExcessTotalQty",item_list.get(i).getExcessQty());
                obj.put("lod_ExcessTotalQty",item_list.get(i).getExcessQty());
                obj.put("lod_rsn_ID",item_list.get(i).getReasonId());
//                obj.put("lod_LoadOutReason",item_list.get(i).getReason());
                obj.put("lod_LoadOutReason","");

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
//        if (String.valueOf(tag).equals(Constants.LoReworkDetailTag)) {
//            CheckNetworkStatus status = new CheckNetworkStatus(this);
//            if (status.isConnected() != null) {
//                progressBar.show();
//                handleResponseDamageDetail();
//            } else {
//                showAlertDialog("Alert", "No internet connection",
//                        "Try again", "Discard", Constants.LoReworkDetailTag, null);
//            }
//           filteredData();
//        }


        try{
        if (String.valueOf(tag).equals("Confirm")) {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (LoginSharedPref.getEnableLoadoutSign().equals("Y")) {
                    SignatureDialogFragment confirmDialog = new SignatureDialogFragment();
                    confirmDialog.show(getSupportFragmentManager(), "GR");
                } else {
                    progressBar.setCancelable(false);
                    progressBar.show();
                    getSignatureData("", null);
                }
            } else {

                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "Constants.InsLoReworkTag", null);

            }
        }
//        if (String.valueOf(tag).equals("Confirm")) {
//            SignatureDialogFragment confirmDialog = new SignatureDialogFragment();
//            confirmDialog.show(getSupportFragmentManager(), "loadIn");
//        }
        if (String.valueOf(tag).equals("Nodata")) {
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

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
       try{
        switch (String.valueOf(tag)) {
            case Constants.LoReworkDetailTag:

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.LoReworkDetailPHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                    clearData();
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    handleResponseDamageDetail(response);
                }
                break;
            case Constants.InsLoReworkTag:
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.InsLoReworkPHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                    showAlertDialog(getString(R.string.Failed), getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getString(R.string.try_again), getString(R.string.Discard), "Confirm", null);
                } else {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsLoReworkJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        Loggable.d(res[0][1]);
                        if (res[0][1].contains("Success")) {
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.InsLoReworkPHP);
                                logFile.generateKeyValueLog("Response", res[0][1]);

                            }
                            LoadInHeaderDataModel model = new LoadInHeaderDataModel();
                            model.setDelId(rtnRefNo);
                            if (date != null && !date.isEmpty()) {
                                model.setDate(date);
                            } else {
                                String todayDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                                model.setDate(todayDate);
                            }

//                            model.setTime(time);
                            model.setCusId(customerID);
                            if (LoginSharedPref.getEnableLoadoutSign().equals("Y")) {
                                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                                SignImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                                byte[] byteArray2 = stream.toByteArray();
                                SignImageBitmap = null;
                                String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                                model.setSignature(encoded2);
                                model.setComment(comment1);

                            } else {
                                model.setSignature(null);
                                model.setComment("");
                            }
                            int pkey = LoadOutHeaderTableLMDAdapter.insertAllLoadOutHeaderDetails(model,"R", customerID);
                            if (pkey > 0) {
                                ArrayList<LoadInDetailsDataModel> Dmodel = new ArrayList<>();
                                for (int i = 0; i < item_list.size(); i++) {
                                    LoadInDetailsDataModel list = new LoadInDetailsDataModel();
                                    list.setLoadOut_header_id(String.valueOf(pkey));
                                    list.setDel_hi_qty(item_list.get(i).getRtnCsQty());
                                    list.setDel_lo_qty(item_list.get(i).getRtnPcQty());
                                    list.setDel_hi_uom(item_list.get(i).getRtnCsUom());
                                    list.setDel_lo_uom(item_list.get(i).getRtnPcUom());
                                    list.setAdj_hi_qty(item_list.get(i).getAdjCsQty());
                                    list.setAdj_lo_qty(item_list.get(i).getAdjPcQty());
                                    list.setAdj_hi_uom(item_list.get(i).getAdjCsUom());
                                    list.setAdj_lo_uom(item_list.get(i).getAdjPcUom());
                                    list.setLoadOut_hi_qty(item_list.get(i).getFinCsQty());
                                    list.setLoadOut_lo_qty(item_list.get(i).getFinPcQty());
                                    list.setLoadOut_hi_uom(item_list.get(i).getFinCsUom());
                                    list.setLoadOut_lo_uom(item_list.get(i).getFinPcUom());
                                    list.setItemId(item_list.get(i).getItmId());
                                    list.setExcessQty(item_list.get(i).getExcessQty());
                                    list.setCatId(item_list.get(i).getCatId());
                                    list.setSubCatId(item_list.get(i).getSubCatId());

                                    Dmodel.add(list);
                                }

                                LoadOutDetailsTableLMDAdapter.insertAllLoadOutItemDetails(Dmodel);
                            }
                            //  DeliveryHeaderTableAdapter.updateIsLoadOutStatusPD(rtnRefNo,"Y");//***Arya
                            customToastCall(getString(R.string.Good_Return_updated), false, 0);
                            finish();
                        } else {
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.InsLoReworkPHP);
                                logFile.generateKeyValueLog("Response", res[0][2]);

                            }
                            showAlertDialog(res[0][1], res[0][2], getString(R.string.Ok), "", "", null);
                        }
                    }
                }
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
            case Constants.LoReworkDetailTag:

                showAlertDialog(getString(R.string.alert), errorMessage, getString(R.string.Try_again), getString(R.string.Discard), Constants.LoReworkDetailTag, null);
            case Constants.InsLoReworkTag:

                showAlertDialog(getString(R.string.alert), errorMessage, getString(R.string.Try_again), getString(R.string.Discard), "Confirm", null);

        }
    }

    public ArrayList<PartiallyDeliveredDetailArrayList> filter(String searchKey) {
        ArrayList<PartiallyDeliveredDetailArrayList> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            PartiallyDeliveredDetailArrayList model = item_list.get(i);
            if (model.getItemCode().toLowerCase().contains(searchKey) ||model.getItemName().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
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




    private void filteredData() {

        if (getCategoryQuery().length() > 0 || getSubCategoryQuery().length() > 0) {
            //  String query = "cust_id in (" + customerId + ")";
            String query = "";

            if (getCategoryQuery().length() != 0) {
                query = query + " and " + getCategoryQuery();
            }
            if (getSubCategoryQuery().length() != 0) {
                query = query + " and " + getSubCategoryQuery();
            }

            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
//m                damageDetailPhpCall(query);
            } else {
                showAlertDialog(getString(R.string.alert), getString(R.string.No_internet_connection),
                        getString(R.string.Try_again), getString(R.string.Discard), Constants.LoadInDetailTag, null);
            }
            ivDot.setVisibility(View.VISIBLE);

        } else {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
//m                damageDetailPhpCall("");
            } else {
                showAlertDialog(getString(R.string.alert), getString(R.string.No_internet_connection),
                        getString(R.string.Try_again), getString(R.string.Discard), Constants.LoadInDetailTag, null);
            }
            ivDot.setVisibility(View.INVISIBLE);
        }
    }

    private String getCategoryQuery() {
        String query = "";
        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter
                .getAllFiltersForPage(FilterFlag, getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            //if (filterByCategoryArrayLists.get(i).getSelect()) {
            if (query.length() == 0) {
                query = String.format("%s%s", query, filterCatData.get(i).getFltID());
            } else {
                query = query + "," + filterCatData.get(i).getFltID();
            }
            //  }
        }

        if (query.length() == 0) {
            return "";
        } else {
            return "itm_cat_ID in (" + query + ")";
        }

    }

    private String getSubCategoryQuery() {
        String query = "";
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter
                .getAllFiltersForPage(FilterFlag, getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            //  if (filterBySubCategoryArrayLists.get(i).getSelect()) {
            if (query.length() == 0) {
                query = String.format("%s%s", query, filterSubCatData.get(i).getFltID());
            } else {
                query = query + "," + filterSubCatData.get(i).getFltID();
            }
            //   }
        }

        if (query.length() == 0) {
            return "";
        } else {
            return "itm_sub_ID in (" + query + ")";
        }

    }

    @Override
    public void PlusPressed(int pos, int index, String val, String flag) {

    }

    @Override
    public void MinusPressed(int pos, int index, String val, String flag) {

    }

    @Override
    public void OpenPopup(int pos, int index) {
//        FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
//        Fragment prev = getSupportFragmentManager().findFragmentByTag("badReturn");
//        if (prev != null) {
//            ft.remove(prev);
//        }
//        ft.addToBackStack(null);
//        dialogFragment = new LoadOutNDFragment();
//        Bundle bundle = new Bundle();
//        bundle.putString("itemId", item_list.get(index).getItmId());
//        bundle.putString("itemCode", item_list.get(index).getItemCode());
//        bundle.putString("itemName", item_list.get(index).getItemName());
//        bundle.putString("sysStkTotal", "");
//        bundle.putString("sysStkHUom", item_list.get(index).getRtnCsUom());
//        bundle.putString("sysStkHQty", item_list.get(index).getRtnCsQty());
//        bundle.putString("sysStkLUom", item_list.get(index).getRtnPcUom());
//        bundle.putString("sysStkLQty", item_list.get(index).getRtnPcQty());
//
//        bundle.putString("s1HUom", item_list.get(index).getAdjCsUom());
//        bundle.putString("s1LUom", item_list.get(index).getAdjPcUom());
//        bundle.putString("s1HQty", item_list.get(index).getAdjCsQty());
//        bundle.putString("s1LQty", item_list.get(index).getAdjPcQty());
//
//        bundle.putString("s2HUom", item_list.get(index).getFinCsUom());
//        bundle.putString("s2LUom", item_list.get(index).getFinPcUom());
//        bundle.putString("s2HQty", item_list.get(index).getFinCsQty());
//        bundle.putString("s2LQty", item_list.get(index).getFinPcQty());
//
//
//        bundle.putString("index", String.valueOf(index));
//        bundle.putString("pos", String.valueOf(pos));
//        bundle.putString("weighing_item", "N");
//        bundle.putString("page", "GR");
//        bundle.putString("excessQty", item_list.get(index).getExcessQty());
//        bundle.putString("isExcessQty", LoginSharedPref.getIsLoadoutExcessallow());//changed******
//        dialogFragment.setArguments(bundle);
//        dialogFragment.show(getSupportFragmentManager(), "badReturn");

        //////////////////////

        FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
        Fragment prev = getSupportFragmentManager().findFragmentByTag("loadIn");
        if (prev != null) {
            ft.remove(prev);
        }
        ft.addToBackStack(null);
        dialogFragment = new NDNoBatchFragment();
        Bundle bundle = new Bundle();
        bundle.putString("lid_prd_ID", item_list.get(index).getItmId());
        bundle.putString("prd_Name", item_list.get(index).getItemName());
        bundle.putString("prd_NameArabic", item_list.get(index).getPrd_NameArabic());
        bundle.putString("prd_Code", item_list.get(index).getItemCode());
        bundle.putString("lid_ID", "");

        bundle.putString("EndStock_H_UOM", "");
        bundle.putString("lod_EndStock_H_Qty", "");
        bundle.putString("EndStock_L_UOM", "");
        bundle.putString("lod_EndStock_L_Qty", "");

        bundle.putString("Fresh_H_UOM", "");
        bundle.putString("lid_HigherQty", "");
        bundle.putString("Fresh_L_UOM", "");
        bundle.putString("lid_LowerQty", "");
        bundle.putString("Final_H_UOM", item_list.get(index).getRtnCsUom());
        bundle.putString("Final_H_Qty", item_list.get(index).getRtnCsQty());
        bundle.putString("Final_L_UOM", item_list.get(index).getRtnPcUom());
        bundle.putString("Final_L_Qty", item_list.get(index).getRtnPcQty());

        bundle.putString("Adj_H_UOM",  item_list.get(index).getFinCsUom());
        bundle.putString("Adj_L_UOM", item_list.get(index).getFinPcUom());
        bundle.putString("lid_AdjHigherQty", item_list.get(index).getFinCsQty());
        bundle.putString("lid_AdjLowerQty", item_list.get(index).getFinPcQty());

        bundle.putString("LI_H_UOM", item_list.get(index).getAdjCsUom());
        bundle.putString("LI_H_Qty", item_list.get(index).getAdjCsQty());
        bundle.putString("LI_L_UOM", item_list.get(index).getAdjPcUom());
        bundle.putString("LI_L_Qty", item_list.get(index).getAdjPcQty());
        bundle.putString("reasonId", item_list.get(index).getReasonId());
        bundle.putString("weighingItem", item_list.get(index).getWeighingItem());
        bundle.putString("index", String.valueOf(index));
        bundle.putString("pos", String.valueOf(pos));
        bundle.putString("page", "GR");
        dialogFragment.setArguments(bundle);
        dialogFragment.show(getSupportFragmentManager(), "loadIn");
    }

    @Override
    public void confirm(String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, String ReasonId, int pos, int index) {
        confirmData(LoadInHUom, LoadInLUom, LoadInHQty, LoadInLQty, adjHUom, adjLUom, adjHQty, adjLQty,  pos, index,ReasonId);

    }

//    @Override
//    public void Confirm(String s1HUom, String s1LUom, String s1HQty, String s1LQty, String s2HUom, String s2LUom,
//                        String s2HQty, String s2LQty,String excessQty, int pos, int index, String reasonId) {
//
//        confirmData(s1HUom, s1LUom, s1HQty, s1LQty, s2HUom, s2LUom, s2HQty, s2LQty,  pos, index,reasonId);
//
//
//    }
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if(resultCode == RESULT_OK) {

                String Huom,HuomVal,Luom,LuomVal,AdjHuom,AdjHuomVal,AdjLuom,AdjLuomVal;
                String Index;
                Huom = data.getStringExtra("Huom");
                HuomVal = data.getStringExtra("HuomVal");
                Luom = data.getStringExtra("Luom");
                LuomVal = data.getStringExtra("LuomVal");
                AdjHuom = data.getStringExtra("AdjHuom");
                AdjHuomVal = data.getStringExtra("AdjHuomVal");
                AdjLuom = data.getStringExtra("AdjLuom");
                AdjLuomVal = data.getStringExtra("AdjLuomVal");
                Index = data.getStringExtra("Index");;
                reasonId = data.getStringExtra("reasonId");
                confirmDataNew(AdjHuom, AdjLuom, AdjHuomVal, AdjLuomVal, Huom, Luom, HuomVal, LuomVal, Integer.parseInt(Index), Integer.parseInt(Index),reasonId);

            }
        }
    }
    private void confirmDataNew(String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos, int index, String reasonId) {

        try{
//            item_list.get(index).setAdjCsUom(LoadInHUom);
//            item_list.get(index).setAdjPcUom(LoadInLUom);
//            item_list.get(index).setAdjCsQty(LoadInHQty);
//            item_list.get(index).setAdjPcQty(LoadInLQty);
//            item_list.get(index).setFinCsUom(adjHUom);
//            item_list.get(index).setFinPcUom(adjLUom);
//            item_list.get(index).setFinCsQty(adjHQty);
//            item_list.get(index).setFinPcQty(adjLQty);
            item_list.get(index).setAdjCsUom(adjHUom);
            item_list.get(index).setAdjPcUom(adjLUom);
            item_list.get(index).setAdjCsQty(adjHQty);
            item_list.get(index).setAdjPcQty(adjLQty);
            item_list.get(index).setFinCsUom(LoadInHUom);
            item_list.get(index).setFinPcUom(LoadInLUom);
            item_list.get(index).setFinCsQty(LoadInHQty);
            item_list.get(index).setFinPcQty(LoadInLQty);
            item_list.get(index).setReasonId(reasonId);
            damage_adapter.notifyItemChanged(pos);
            // finalQtyChcking();
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }
    private void confirmData(String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos, int index, String reasonId) {

        try{
            item_list.get(index).setAdjCsUom(adjHUom);
            item_list.get(index).setAdjPcUom(adjLUom);
            item_list.get(index).setAdjCsQty(adjHQty);
            item_list.get(index).setAdjPcQty(adjLQty);
            item_list.get(index).setFinCsUom(LoadInHUom);
            item_list.get(index).setFinPcUom(LoadInLUom);
            item_list.get(index).setFinCsQty(LoadInHQty);
            item_list.get(index).setFinPcQty(LoadInLQty);
            item_list.get(index).setReasonId(reasonId);
            damage_adapter.notifyItemChanged(pos);
            // finalQtyChcking();
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }

    @Override
    public void getSignatureData(String comment, Bitmap img) {
        if(logFile != null){
            logFile.generateHeadLineLog(Constants.InsLoReworkTag);
        }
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
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + Constants.InsLoReworkPHP)
                    .setTag(Constants.InsLoReworkTag)
                    .setKeys(Constants.InsLoReworkRequestKeys)
                    .setValues(new String[]{
                            rrh_ID, LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),
                            "GR", "", getBadReturnItemsJson(),commnt,sign,"",getBatchInfoJson(),customerID, "GR",LoginSharedPref.getRotCompanyCode(),customerID,rtnID}
                    )
                    .setListener(this)
                    .setLogfile(true)
                    .setExcludePrinting("loh_Signature")
                    .start();
        } else {
            showAlertDialog(getString(R.string.alert), getString(R.string.No_internet_connection),
                    getString(R.string.Try_again), getString(R.string.Discard), "Confirm", null);
        }
    }

    private String getBatchInfoJson() {
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();

        ArrayList<BatchArrayList> list = LoadOutBatchTableAdapter.getAllBatchDataForUpload(rtnID);
        ArrayList<BatchArrayList> dataSerial = LoadoutSerialTableAdapter.getAllSerialDataForLoadin(rtnID);
        list.addAll(dataSerial);

        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
                DateTimeModel model2 = new DateTimeModel();
                model2.setValue(list.get(i).getBatch_Date());
                model2.setFromFormat(DateTimeModel.DD_MM_YYYY);
                model2.setToFormat(DateTimeModel.YYYYMMDD);
                String date = DateTimeUtils.parseTwoDateFormats(model2);
                if (!list.get(i).getItemId().equals("")) {
                    obj.put("prdID", list.get(i).getItemId());
                    obj.put("lbs_Number", list.get(i).getBatch_Code());
                    obj.put("lbs_ExpiryDate", list.get(i).getBatch_Date());
                    obj.put("lbs_OrderedQty", "");
//                    obj.put("lbs_OrderedQty", list.get(i).getOrderedQty());
                    obj.put("lbs_BaseUOM", "");
//                    obj.put("lbs_BaseUOM", list.get(i).getBatch_Uom());
                    obj.put("lbs_AdjustedQty", list.get(i).getAdjQty());
                    obj.put("lbs_LoadInQty", list.get(i).getLiQty());

                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("ItemsJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }


}
