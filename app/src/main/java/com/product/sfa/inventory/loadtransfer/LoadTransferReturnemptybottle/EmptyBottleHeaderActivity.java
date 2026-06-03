package com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadtransfer.LoadTransferGdFragment;

import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;

import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutCouponDetailTableAdapter;

import com.product.sfa.utils.sqlite.adapter.LoaoutCouponHeaderTable;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleLoadTransfer;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;

import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.net.URL;
import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetLodTransReqApprovalHeaderStatusTag;
import static com.product.sfa.utils.volley.Constants.InsLoadTransferEmptyBottlesTAG;

public class EmptyBottleHeaderActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners{
    ImageView ivBack, ivSearch, ivClear;
    ImageView ivDot, ivFilter;
    Button btnConfirm,btnApproval;
    RelativeLayout rlTitle,rlBack;
    EditText etSearch;
    String isPage, Id;
    TextView tvTitle, tvNoData;
    View albView, albView2;
    CardView cv_spinner1,cv_spinner2,cv_search_load_transfer;
    private LogFile logFile;
    String comment1;
    Bitmap SignImageBitmap;
    private EmptyBottleHeaderAdapter emptyBottleHeaderAdapter;
    public ProgressBar progressBar;
    Handler handler = new Handler();
    LanguageManager languageManager;
    LoadTransferGdFragment loadTransferGdFragment;
    private ArrayList<EmptyBottleReturnDataModel> ret_list = new ArrayList<>();
    private ArrayList<VanGoodStockArrayList> van_list = new ArrayList<>();
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    RecyclerView rvItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emptybottle_load_transfer_header);
        ReturnEmptyBottleStockTableAdapter.init(this);
        ReturnEmptyBottleLoadTransfer.init(this);
        LoaoutCouponHeaderTable.init(this);
        LoadOutCouponDetailTableAdapter.init(this);
        FilterTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
//        ReturnEmptyBottleStockTableAdapter.insertManualData();
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
//        getConfirmData();
        getItemData();
//        updateTotal();
        listner();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    protected void onResume() {
        super.onResume();
//        progressBar.setCancelable(false);
//        progressBar.show();
//        getItemData();


    }

//    @Override
//    public void onBackPressed() {
//
//        FilterTableAdapter.clearAllFiltersForPage("LoadTransfer");
//        finish();
//    }
//
//
//
//    @Override
//    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
//        super.onRestoreInstanceState(savedInstanceState);
//        isPage = savedInstanceState.getString("isPage");
//        Id = savedInstanceState.getString("Id");
//    }
//
//    @Override
//    public void onSaveInstanceState(@NonNull Bundle outState) {
//        super.onSaveInstanceState(outState);
//        outState.putString("isPage", isPage);
//        outState.putString("Id", Id);
//    }

    private void listner() {
        rlBack.setOnClickListener(view -> {
            finish();
        });

        if (isPage.equals("addNew")) {
            cv_spinner1.setVisibility(View.GONE);
            cv_spinner2.setVisibility(View.GONE);

        }

         if (isPage.equals("header")) {
            btnConfirm.setText(R.string.done);
            btnConfirm.setOnClickListener(view -> {
                finish();
            });
            cv_spinner1.setVisibility(View.GONE);
            cv_spinner2.setVisibility(View.GONE);
            cv_search_load_transfer.setVisibility(View.GONE);

        }else{
             btnConfirm.setOnClickListener(view -> {
                 showAlertDialog("", getResources().getString(R.string.Do_you_want_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm", null);
             });
         }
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
                emptyBottleHeaderAdapter.updateList(filter(editable.toString().toLowerCase()));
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
//

    }
    public ArrayList<EmptyBottleReturnDataModel> filter(String searchKey) {
        ArrayList<EmptyBottleReturnDataModel> list = new ArrayList<>();
        for (int i = 0; i < ret_list.size(); i++) {
            EmptyBottleReturnDataModel model = ret_list.get(i);
            if (model.getItemname().toLowerCase().contains(searchKey) || model.getItemCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
//    private void spinnerFilter(String catId, String subCatId) {
//        ArrayList<EmptyBottleReturnDataModel> list = new ArrayList<>();
//        for (int i = 0; i < ret_list.size(); i++) {
//            EmptyBottleReturnDataModel model = ret_list.get(i);
//            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
//                list.add(model);
//            }else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
//                if (catId.equals(model.getCatId())) {
//                    list.add(model);
//                }
//            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
//                if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatId())) {
//                    list.add(model);
//                }
//            }
//        }
//        emptyBottleHeaderAdapter.updateList(list);
//        if (progressBar.isShowing()) {
//            progressBar.dismiss();
//        }
//        if (list.size() == 0) {
//            tvNoData.setVisibility(View.VISIBLE);
//        } else {
//            tvNoData.setVisibility(View.GONE);
//        }
//    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("LoadTransfer", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("LoadTransfer", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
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

        subCatAdapter = new SpinnerAdapter(EmptyBottleHeaderActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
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
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("isPage", isPage);
        outState.putString("Id", Id);
    }



    private void getItemData() {
        try{
        if (isPage.equals("addNew")) {
            getConfirmData();

        } else if (isPage.equals("header")) {
            getItemdataAddnew();

        }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    private void getConfirmData() {
        try{
        ArrayList<EmptyBottleReturnDataModel> model = ReturnEmptyBottleStockTableAdapter.getAllRetDataLoadLT();
        for (int i = 0; i < model.size(); i++) {
            EmptyBottleReturnDataModel data = new EmptyBottleReturnDataModel();
            data.setItemCode(model.get(i).getItemCode());
            data.setReturn_qty(model.get(i).getReturn_qty());
            data.setReturn_qty_du(model.get(i).getReturn_qty_du());
            data.setItemID(model.get(i).getItemID());
            data.setItemname(model.get(i).getItemname());
            data.setBal_Qty(model.get(i).getBal_Qty());
            data.setCatid(model.get(i).getBal_Qty());
            data.setBal_Qty(model.get(i).getBal_Qty());
            data.setIndex(String.valueOf(i));

            ret_list.add(data);
        }
        ReturnEmptyBottleLoadTransfer.insertAllDetailsData(model);

        emptyBottleHeaderAdapter.notifyDataSetChanged();  // Notify adapter of data change

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void getItemdataAddnew() {
        try{
        ArrayList<EmptyBottleReturnDataModel> model = LoadOutCouponDetailTableAdapter.getConfirmData(Id);
        for (int i = 0; i < model.size(); i++) {
            EmptyBottleReturnDataModel data = new EmptyBottleReturnDataModel();
            data.setItemCode(model.get(i).getItemCode());
            data.setReturn_qty(model.get(i).getReturn_qty());
            data.setReturn_qty_du(model.get(i).getReturn_qty_du());
            data.setItemname(model.get(i).getItemname());
            data.setBal_Qty(model.get(i).getBal_Qty());
            data.setSys_qty(model.get(i).getSys_qty());

            ret_list.add(data);
        }
        emptyBottleHeaderAdapter.notifyDataSetChanged();  // Notify adapter of data change
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void initItemsRecylerView() {
        try{
        rvItems = findViewById(R.id.rv_items_load_transfer);
        setCustomerLayoutManager();
        emptyBottleHeaderAdapter = new EmptyBottleHeaderAdapter(this, ret_list,isPage);
        rvItems.setAdapter(emptyBottleHeaderAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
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
        tvTitle.setText(getResources().getString(R.string.load_transfer_empty_bottles));

    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_customer_selection);
        albView2 = findViewById(R.id.rl_transaction_details);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = findViewById(R.id.iv_search_load_transfer);
        etSearch = findViewById(R.id.et_search_load_transfer);
        ivClear = findViewById(R.id.iv_clear_load_transfer);
        btnConfirm = findViewById(R.id.btn_confirm_load_transfer);
        btnApproval = findViewById(R.id.btn_Send_load_transfer);
        ivDot = findViewById(R.id.iv_greendot_load_transfer);
        tvNoData = findViewById(R.id.tv_nodata_load_transfer);
        ivFilter = findViewById(R.id.iv_filter_load_transfer);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        cv_spinner1 = findViewById(R.id.cv_spinner1);
        cv_spinner2 = findViewById(R.id.cv_spinner2);
        cv_search_load_transfer = findViewById(R.id.cv_search_load_transfer);
        rlTitle = albView.findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);


        new DismissKeyboard(this, findViewById(R.id.dl_load_transfer));
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("isPage")) {
            isPage = getIntent().getStringExtra("isPage");
            Id = getIntent().getStringExtra("Id");
//
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Confirm")) {
            int chkbal = 0;
            for (int i = 0; i < ret_list.size(); i++) {
                if (!ret_list.get(i).getBal_Qty().equals("0")) {
                    chkbal = 1;
                    break;
                }
            }

            if (chkbal == 1) {
                saveToDB();
            } else {
                showAlertDialog(
                        getResources().getString(R.string.alert),
                        getResources().getString(R.string.Enter_offload_Qty_for_atleast_one_item),
                        getResources().getString(R.string.ok),
                        null,
                        null,
                        null
                );
            }

//            if (chkbal == 1) {
//
//                CheckNetworkStatus status = new CheckNetworkStatus(this);
//                if (status.isConnected() != null) {
//                    if(LoginSharedPref.getEnableLoadtransferSign().equals("Y"))
//                    {
//                        LoadTransferGDConfirmFragment confirmDialog = new LoadTransferGDConfirmFragment();
//                        confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
//                    }
//                    else {
//                        progressBar.setCancelable(false);
//                        progressBar.show();
//                        insertLoadOutCall("",null);
//                    }
//                } else {
//
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                            getResources().getString(R.string.Try_Again), getResources().getString(R.string.Discard), "Constants.InsLoadInTag", null);
//
//                }
            }

            //    if (StartEndDayProcessSharedPref.getRot_EnableInvReconfApproval().equals("Y"))


        }

    private void saveToDB() {
        try{
        insertEmptybottleReturnLt();

        String headerId = "LTC-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
        int pkey = LoaoutCouponHeaderTable.insertAllLoadOutHeaderDetails(headerId);
        if (pkey > 0) {
            ArrayList<EmptyBottleReturnDataModel> Dmodel = new ArrayList<>();
            for (int i = 0; i < ret_list.size(); i++) {
                if (!ret_list.get(i).getBal_Qty().equals("0")) {
                    EmptyBottleReturnDataModel list = new EmptyBottleReturnDataModel();
                    list.setLoad_out_header_id(String.valueOf((pkey)));
                    list.setItemCode(ret_list.get(i).getItemCode());
                    list.setItemname(ret_list.get(i).getItemname());
                    list.setBal_Qty(ret_list.get(i).getBal_Qty());
                    list.setReturn_qty(ret_list.get(i).getReturn_qty());
                    list.setSys_qty(ret_list.get(i).getSys_qty());

                    Dmodel.add(list);
                }

            }

            int id1 = LoadOutCouponDetailTableAdapter.insertAllDetailsDataLoadOut(Dmodel);
            for (int i = 0; i < ret_list.size(); i++) {

                ReturnEmptyBottleStockTableAdapter.update_Total_qty(ret_list.get(i).getItemCode(), ret_list.get(i).getReturn_qty(), ret_list.get(i).getBal_Qty());

            }

        }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }


    private void insertEmptybottleReturnLt() {
        try{
        new CustomVolleyRequest.Builder()
                .with(this)

                .setUrl(URLNEW+Constants.InsLoadTransferEmptyBottlesPHP)
                .setTag(InsLoadTransferEmptyBottlesTAG)
                .setKeys(Constants.InsLoadTransferEmptyBottlesKey)
                .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId(),ReturnItemJson(),LoginSharedPref.getRotCompanyCode()})
                .setListener(this)
                .setLogfile(true)
                .setFullResponsePrint(true)
                .start();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private String ReturnItemJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i <ret_list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("itmID", ret_list.get(i).getItemCode());
                obj.put("Qty", ret_list.get(i).getBal_Qty());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("TransferOutItemsJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
       try{
        switch (String.valueOf(tag)) {
            case InsLoadTransferEmptyBottlesTAG: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }

                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), InsLoadTransferEmptyBottlesTAG, null);
                } else {
                    try {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsLoadTransferEmptyBottlesJSON, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {


                            if (res[0][0].equals("1")) {
                                finish();
                            }
                            //   finish();

                            else {

                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                            }
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Empty bottle load transfer insertion php : " + Constants.InsLoadTransferEmptyBottlesPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                break;
            }
        }
       } catch (Exception ex) {
           ex.printStackTrace();
       }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if(tag == InsLoadTransferEmptyBottlesTAG) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsLoadTransferEmptyBottlesPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
    }
    @SuppressLint("LongLogTag")
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        try{
        super.onActivityResult(requestCode, resultCode, data);

        // Define TAG for logging
        final String TAG = "EmptyBottleHeaderActivity";

        if (requestCode == 1) {
            if (resultCode == RESULT_OK) {
                String  Sys_qty, Bal_qty, Ret_qty,Index;
                Sys_qty = data.getStringExtra("pcval");
                Bal_qty = data.getStringExtra("bal_qty");
                Ret_qty = data.getStringExtra("ret_qty");
                Index = data.getStringExtra("index");
//                Index = data.getStringExtra("Index");
                int indexValue = -1;
                if (Index != null) {
                    try {
                        indexValue = Integer.parseInt(Index);
                    } catch (NumberFormatException e) {
                        Log.e(TAG, "Failed to parse index: " + Index, e);
                        // Handle the error, maybe set indexValue to a default value or show an error message
                    }
                } else {
                    Log.w(TAG, "Index is null");
                    // Handle the case where Index is null, maybe set indexValue to a default value
                }


                confirmData(Sys_qty, Bal_qty, Ret_qty,indexValue);
            }
        }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    private void confirmData(String Sys_qty, String Bal_qty, String Ret_qty,int Index) {
       try{


        ret_list.get(Index).setBal_Qty(String.valueOf(Ret_qty));
        ret_list.get(Index).setReturn_qty(String.valueOf(Bal_qty));
        ret_list.get(Index).setSys_qty(String.valueOf(Sys_qty));


        emptyBottleHeaderAdapter.notifyDataSetChanged();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
    }

}