package com.product.sfa.lmd.kpi.loadOut;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.lmd.action_history.AHLoadOut.AHLoadOutDetailAdapter;
import com.product.sfa.lmd.customer.customeroperation.Return.BatchArrayList;
import com.product.sfa.lmd.customer.customeroperation.Return.ReturnDataModel;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.AHScheduleReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AHScheduleReturnSerialTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetLoadoutDetBatchKeys;
import static com.product.sfa.utils.volley.Constants.GetLoadoutDetBatchPHP;
import static com.product.sfa.utils.volley.Constants.GetLoadoutDetBatchTag;

public class KPILoadOutDetailActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    RelativeLayout rl_Back;
    RecyclerView rvReturn;
    TextView tvActivityTittle, tvReturnNumber, tvDate, tvInvoiceNumber,tvInvoiceText,tvNoData;
    View inventView;
    EditText etSearch;
    ImageView ivClear;
    CustomerDataModel cusData = new CustomerDataModel();
    private ArrayList<ReturnDataModel> loadout_List = new ArrayList<>();
    private AHLoadOutDetailAdapter loadout_Adapter;
    ImageView ivMenu;
    Button btn_confirm;
    public ProgressBar progressBar;
    String returnNumber,isType,customerId,invoiceId,invoiceDate,requestId,dspId,isPage,status,customerName,customerCode;
    private LogFile logFile;
    String[] itemCode = {"123","456","567"};
    String[] itemName = {"Apple Juice","cooked Prawns","hgfhg"};
    Spinner sp_categories, sp_sub_categories;
    private ArrayList<SpinnerDataModel> spinnerCatList, spinnerSubCatList;
    SpinnerAdapter spinnerCatAdapter, spinnerSubCatAdapter;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        AHScheduleReturnBatchTableAdapter.init(this);
        AHScheduleReturnSerialTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpiload_out_detail);
        cast();
        getIntentValues();
        initValuesToViews();
        initItemsRecyclerView();
        getLoadOutCompleteData();
        lisners();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private void getLoadOutCompleteData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetLoadoutDetBatchPHP)
                    .setTag(GetLoadoutDetBatchTag)
                    .setListener(this)
                    .setKeys(GetLoadoutDetBatchKeys)
                    .setValues(new String[]{requestId})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
    @Override
    public void onBackPressed() {
        finish();
    }
    private void getIntentValues() {

        if (getIntent().hasExtra("return_number")) {
            returnNumber = getIntent().getStringExtra("return_number");
            dspId = getIntent().getStringExtra("dspId");
            requestId = getIntent().getStringExtra("requestId");
            isPage = getIntent().getStringExtra("isPage");
            status = getIntent().getStringExtra("status");
            invoiceDate = getIntent().getStringExtra("invoiceDate");


        } else {
            throw new RuntimeException("No return_number has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        returnNumber = savedInstanceState.getString("return_number");
        dspId = savedInstanceState.getString("dspId");
        isPage = savedInstanceState.getString("isPage");
        status = savedInstanceState.getString("status");
        invoiceDate = savedInstanceState.getString("invoiceDate");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("return_number", returnNumber);
        outState.putString("dspId", dspId);
        outState.putString("isPage", isPage);
        outState.putString("status", status);
        outState.putString("invoiceDate", invoiceDate);

    }

    private void cast() {
        inventView = findViewById(R.id.rl_return_details);
        rl_Back = inventView.findViewById(R.id.rl_back);
        tvActivityTittle = inventView.findViewById(R.id.tv_activity_title);
        ivMenu = inventView.findViewById(R.id.iv_menu);
        tvReturnNumber = findViewById(R.id.tv_return_id);
        tvInvoiceNumber = findViewById(R.id.tv_return_invoice_number);
        tvDate = findViewById(R.id.tv_date);
        btn_confirm = findViewById(R.id.btn_confirm_loadin);
        sp_categories = findViewById(R.id.sp_categories);
        sp_sub_categories = findViewById(R.id.sp_sub_categories);
        etSearch = findViewById(R.id.et_search);
        ivClear = findViewById(R.id.iv_clear);
        tvInvoiceText = findViewById(R.id.tv_return_invoice);
        tvNoData = findViewById(R.id.tv_nodata_loadin_details);
        spinnerCatList = new ArrayList<>();
        spinnerSubCatList = new ArrayList<>();
        progressBar = new ProgressBar(this);
        languageManager=new LanguageManager(this);

    }
    private void initValuesToViews() {
        ivMenu.setVisibility(View.INVISIBLE);
        tvActivityTittle.setText(R.string.lodout_detail);
        tvReturnNumber.setText(returnNumber);
        tvDate.setText(invoiceDate);
        tvInvoiceText.setVisibility(View.VISIBLE);
        tvInvoiceNumber.setText(status);
    }
    private void lisners() {
        try{
        rl_Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        sp_categories.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                setSpinnerSubCategory();

                spinnerFilter(spinnerCatList.get(position).getId(), "");
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        sp_sub_categories.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                spinnerFilter(spinnerCatList.get(sp_categories.getSelectedItemPosition()).getId(), spinnerSubCatList.get(position).getId());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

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
                    loadout_Adapter.updateList(filter(editable.toString().toLowerCase()));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    loadout_Adapter.updateList(loadout_List);
                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    public ArrayList<ReturnDataModel> filter(String searchKey) {
        ArrayList<ReturnDataModel> list = new ArrayList<>();
        for (int i = 0; i < loadout_List.size(); i++) {
            ReturnDataModel model = loadout_List.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey)||model.getItemCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    private void setSpinnerCategory() {
        try{
        spinnerCatList = new ArrayList<>();
        ArrayList<CategoryDataModel> cateList = CategoryTableAdapter.getAllCategoryItems();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.all_category));
        spinnerCatList.add(dataModel);
        for (int i = 0; i < cateList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(cateList.get(i).getId());
            if(languageManager.getLang().equals("en")) {
                data.setName(cateList.get(i).getName());
            }else{
                data.setName(cateList.get(i).getCatArabicName());

            }
            spinnerCatList.add(data);
        }
        spinnerCatAdapter = new SpinnerAdapter(KPILoadOutDetailActivity.this, spinnerCatList);
        sp_categories.setAdapter(spinnerCatAdapter);

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void setSpinnerSubCategory() {
        try{
        spinnerSubCatList = new ArrayList<>();
        ArrayList<SubCategoryDataModel> subCateList = SubCategoryTableAdapter.getAllSubCatWithCatID(spinnerCatList.get(sp_categories.getSelectedItemPosition()).getId());
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.all_Subcategory));
        spinnerSubCatList.add(dataModel);
        for (int i = 0; i < subCateList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(subCateList.get(i).getId());
            if(languageManager.getLang().equals("en")) {
                data.setName(subCateList.get(i).getName());
            }else
            {
                data.setName(subCateList.get(i).getSubArabicName());

            }
            spinnerSubCatList.add(data);
        }

        spinnerSubCatAdapter = new SpinnerAdapter(KPILoadOutDetailActivity.this, spinnerSubCatList);
        sp_sub_categories.setAdapter(spinnerSubCatAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }


    private void initItemsRecyclerView() {
        try{
        rvReturn = findViewById(R.id.rv_return_deatils);
        setCustomerLayoutManager();
        loadout_Adapter = new AHLoadOutDetailAdapter( this, loadout_List,isPage,status,requestId);
        rvReturn.setAdapter(loadout_Adapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private void setCustomerLayoutManager() {
        rvReturn.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }


    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<ReturnDataModel> list = new ArrayList<>();
        for (int i = 0; i < loadout_List.size(); i++) {
            ReturnDataModel model = loadout_List.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            } else if (!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))) {
                if (catId.equals(model.getCatId())) {
                    list.add(model);
                }
            }
            else if(catId.equals("0") && !subCatId.equals("0")){
                if (subCatId.equals(model.getSubCatId())) {
                    list.add(model);
                }
            }
            else if (!(catId.equals("0") && subCatId.equals("0"))) {
                if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatId())) {
                    list.add(model);
                }
            }
        }
        loadout_Adapter.updateList(list);

    }
    private void handleResponseLoadoutDetail(String response) {
        try {
            int i;
            loadout_List.clear();
            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetLoadoutDetBatchJson,
                    Constants.JSON_ARRAY_RESULT);
            for (i = 0; i < res.length; i++) {
                ReturnDataModel model = new ReturnDataModel();
                model.setRrdID(res[i][0]);
                model.setItemId(res[i][1]);
                if(languageManager.getLang().equals("en")) {
                    model.setItemName(res[i][2]);
                    model.setItemDesc(res[i][5]);

                }
                else{
                    model.setItemName(res[i][11]);
                    model.setItemDesc(res[i][12]);
                }
                model.setItemCode(res[i][3]);
                model.setIsBatch(res[i][4]);
                model.setCatId(res[i][8]);
                model.setSubCatId(res[i][9]);
                model.setBrandId(res[i][10]);
                model.setBaseUom(res[i][13]);
                model.setReq_h_uom_name(res[i][14]);
                model.setReq_h_qty(res[i][15]);
                model.setReq_l_uom_name(res[i][16]);
                model.setReq_l_qty(res[i][17]);
                model.setFin_h_qty(res[i][18]);
                model.setFin_l_qty(res[i][19]);
                model.setAdj_h_qty(res[i][20]);
                model.setAdj_l_qty(res[i][21]);
                model.setFin_h_uom_id(res[i][22]);
                model.setFin_l_uom_id(res[i][23]);
                model.setAdj_h_uom_id(res[i][24]);
                model.setAdj_l_uom_id(res[i][25]);
                model.setExcessQty(res[i][26]);
                model.setReasonId(res[i][27]);
                model.setReasonName(res[i][28]);


                loadout_List.add(model);
            }

            for (String[] re : res) {
                String batchJson = "{\"BatchSerial\":" + re[29] + "}";
                if (re[4].equals("S") || re[4].equals("Y")) {
                    ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                    String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.GetLoadoutDetBatchKPIJson,
                            Constants.JSON_ARRAY_BATCH);
                    for (int j = 0; j < resNew.length; j++) {
                        BatchArrayList model1 = new BatchArrayList();
                        model1.setDspSerialId(resNew[j][0]);
                        model1.setDspDetailId(resNew[j][1]);
                        model1.setBatch_Code(resNew[j][2]);
                        model1.setBatch_Date(resNew[j][3]);
                        model1.setBatch_Uom(resNew[j][4]);
                        model1.setOrderedQty(resNew[j][5]);
                        model1.setAdjQty(resNew[j][6]);
                        model1.setLiQty(resNew[j][7]);
                        model1.setRrhId(requestId);
                        model1.setDspId(requestId);
                        model1.setItemId(resNew[j][8]);
                        batchArray.add(model1);

                    }
                    if(re[4].equals("Y")) {
                        AHScheduleReturnBatchTableAdapter.insertAllReturnBatchData(batchArray,"R");
                    }
                    else if(re[4].equals("S")) {
                        AHScheduleReturnSerialTableAdapter.insertAllSerialData(batchArray,"R");
                    }
                }
            }
            loadout_Adapter.notifyDataSetChanged();
            progressBar.dismiss();


            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");

        }

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetLoadoutDetBatchTag: {

                try {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        tvNoData.setVisibility(View.VISIBLE);
                        loadout_List.clear();
                        loadout_Adapter.notifyDataSetChanged();
                        setSpinnerCategory();
                    } else {
                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        setSpinnerCategory();
                        tvNoData.setVisibility(View.GONE);
                        handleResponseLoadoutDetail(response);

                    }
                }catch (Exception e){
                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
                }

            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetLoadoutDetBatchTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
        }
    }
}