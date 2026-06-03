package com.product.sfa.customer.customeroperation.salesjob.ReturnItemFilter;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnNewActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch.ResReturnSelectBatchActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SalesPromoAssignItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;

import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.ReturnItemsDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;


import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestHeaderAHTag;
import static com.product.sfa.utils.volley.Constants.SalesPromoAssignItemPHP;
import static com.product.sfa.utils.volley.Constants.SalesPromoAssignItemRequestKeys;
import static com.product.sfa.utils.volley.Constants.SalesPromoAssignItemTag;
import static com.product.sfa.utils.volley.Constants.SelectReturnItemsTag;
import static com.product.sfa.utils.volley.Constants.returnItemsPHP;
import static com.product.sfa.utils.volley.Constants.returnItemsRequestKeys;
import static com.product.sfa.utils.volley.Constants.returnItemsTag;

public class ReturnItemFilterActivity extends AppCompact implements  CustomAlertDialogOld.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack,ReturnItemFilterListener {
    View albView;
    Spinner Spinner1,spinner2;
    CardView cvSpinner1,cvSpinner2,CvSearch;
    RecyclerView rvItemInvoice;
    ImageView ivSearchInvoice,ivBack,ivClear;
    EditText etSearchInvoice;
    TextView tvItem,tvActivityTitle,tvnodata;
    RelativeLayout rlBack;
    private Spinner spinnerCat;
    ArrayList<SpinnerDataModel> spinnerCatList;
    SpinnerAdapter SpinnerCatAdapter;
    Context mContext;
    ProgressBar progressBar;
    private LogFile logFile;

    LanguageManager languageManager;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList= new ArrayList<>();;
    private ArrayList<SpinnerDataModel> subCatList= new ArrayList<>();;
    String PrdId = "";


    String customer_id, oty_id,isPage, type,PageName,retType,payment_type;
    String[] itemcode={"101","102"};
    String[] itemName={"UECOF Honey leam Fla Her Candy","UECOF Honey leam Fla Her Can"};
    private ArrayList<ReturnItemsDataModel> summaryList = new ArrayList<>() ;
    private ReturnItemFilterAdapter returnItemFilterAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            ReturnItemsTableAdapter.init(this);
            SalesPromoAssignItemsTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            setContentView(R.layout.activity_return_item_filter);
            getIntentItem();
            cast();
            initItemRecyclerView();
            initValuesToView();
//        getItemData();
            callItemPhp();
            listener();
            setCategorySpinner();
//        getreturnData("","","");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }


    @Override
    protected void onResume() {
        super.onResume();
       // getItemData();

    }

    private void initValuesToView() {
        tvActivityTitle.setText(getResources().getString(R.string.select_item));

//        if (String.valueOf(isPage).equals("GR")) {
//            tvActivityTitle.setText(getText(R.string.good_return));
//
//        } else {
//            tvActivityTitle.setText("Bad Return");
//
//        }
    }

    private void setSubCategorySpinner() {
        try {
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

            subCatAdapter = new SpinnerAdapter(ReturnItemFilterActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public ArrayList<ReturnItemsDataModel> filter(String searchKey) {
        ArrayList<ReturnItemsDataModel> list = new ArrayList<>();
        for (int i = 0; i < summaryList.size(); i++) {
            ReturnItemsDataModel model = summaryList.get(i);
            if (RouteItemsTableAdapter.getSingleItemCode(model.getDld_itm_ID()).toLowerCase().contains(searchKey) ||RouteItemsTableAdapter.getSingleItemName(model.getDld_itm_ID()).toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }


    private void setCategorySpinner() {
        try {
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

            categoryAdapter = new SpinnerAdapter(ReturnItemFilterActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void getIntentItem() {

        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            PageName = getIntent().getStringExtra("PageName");
            type = getIntent().getStringExtra("type");
            retType = getIntent().getStringExtra("retType");
            isPage = getIntent().getStringExtra("isPage");
            payment_type = getIntent().getStringExtra("payment_type");
        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent)
            );
        }
    }

    private void callItemPhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.SelectReturnItemsPHP)
                    .setTag(SelectReturnItemsTag)
                    .setListener(this)
                    .setKeys(Constants.SelectReturnItemsRequestKeys)
                    .setValues(new String[]{customer_id,LoginSharedPref.getRouteId(),payment_type})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            setCategorySpinner();
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

    }

    private void getItemData(String prdId,String spec) {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + returnItemsPHP)
                    .setTag(returnItemsTag)
                    .setListener(this)
                    .setKeys(returnItemsRequestKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId(), customer_id,prdId,payment_type, getString(R.string.datakey)
                    })
                    .setSupplementary(spec)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });

            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    setSubCategorySpinner();
//                getreturnData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "", etSearchInvoice.getText().toString());

//                if (categoryList.get(categorySpinner.getSelectedItemPosition()).getId().equals("0") && subCatList.get(position).getId().equals("0"))
//                    getreturnData();
//                else
                    spinnerFilter(categoryList.get(position).getId(), "");
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                getreturnData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearchInvoice.getText().toString());

//                if (categoryList.get(categorySpinner.getSelectedItemPosition()).getId().equals("0") && subCatList.get(position).getId().equals("0"))
//                    getreturnData();
//                else
                    spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId());
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            etSearchInvoice.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    if (etSearchInvoice.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    returnItemFilterAdapter.updateList(filter(editable.toString().toLowerCase()));
                    if (etSearchInvoice.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
//                    getreturnData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearchInvoice.getText().toString());

                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
//                    getreturnData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearchInvoice.getText().toString());

                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearchInvoice.setText("");

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void spinnerFilter(String catId, String subCatId) {
        try {
            ArrayList<ReturnItemsDataModel> list = new ArrayList<>();
            for (int i = 0; i < summaryList.size(); i++) {
                ReturnItemsDataModel model = summaryList.get(i);
                if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                    list.add(model);
                } else if (!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))) {
                    if (catId.equals(model.getCatId())) {
                        list.add(model);
                    }
                } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                    if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatId())) {
                        list.add(model);
                    }
                }
            }
            returnItemFilterAdapter.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvnodata.setVisibility(View.VISIBLE);
            } else {
                tvnodata.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

//    private void spinnerFilter(String catId, String subCatId) {
//        ArrayList<ReturnItemsDataModel> list = new ArrayList<>();
//        for (int i = 0; i < summaryList.size(); i++) {
//            ReturnItemsDataModel model = summaryList.get(i);
//            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
//                list.add(model);
//            } else if (!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))) {
//                if (catId.equals(model.getCatId())) {
//                    list.add(model);
//                }
//            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
//                if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatId())) {
//                    list.add(model);
//                }
//            }
//        }
//        returnItemFilterAdapter.updateList(list);
//        returnItemFilterAdapter.notifyDataSetChanged();
//        if (progressBar.isShowing()) {
//            progressBar.dismiss();
//        }
//        if (list.size() == 0) {
//            tvnodata.setVisibility(View.VISIBLE);
////            clFooter.setVisibility(View.GONE);
//        } else {
//            tvnodata.setVisibility(View.GONE);
////            clFooter.setVisibility(View.VISIBLE);
//        }
//    }


    private void initItemRecyclerView() {
        try {
            rvItemInvoice = findViewById(R.id.rv_items_invoice_summary);
            setCustomerLayoutManager();
            returnItemFilterAdapter = new ReturnItemFilterAdapter(this, summaryList);
            rvItemInvoice.setAdapter(returnItemFilterAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setCustomerLayoutManager() {
        rvItemInvoice.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }



    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);

            cvSpinner1 = findViewById(R.id.cv_spinner1);
            cvSpinner2 = findViewById(R.id.cv_spinner2);
            CvSearch = findViewById(R.id.cv_search_invoice_summary);
            ivSearchInvoice = findViewById(R.id.iv_search_invoice_summary);
            ivClear = findViewById(R.id.iv_clear_invoice_summary);
            etSearchInvoice = findViewById(R.id.et_search_invoice_summary);
            tvItem = findViewById(R.id.tv_item);
            tvnodata = findViewById(R.id.tv_nodata);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
            if (logFile == null)
                logFile = new LogFile(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
        try {
            switch (String.valueOf(tag)) {
                case SelectReturnItemsTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        tvnodata.setVisibility(View.VISIBLE);
                        summaryList.clear();
                        returnItemFilterAdapter.notifyDataSetChanged();
                        setCategorySpinner();

                    } else {
                        try {
//                        tvnodata.setVisibility(View.GONE);
                            //summaryList.clear();


//                        try {
//                            JSONObject jsonObject = new JSONObject(response);
//                            JSONArray resultArray = jsonObject.getJSONArray("result");
//                            ReturnItemsTableAdapter.insertData(String.valueOf(resultArray));
//
//                        } catch (JSONException e) {
//                            e.printStackTrace();
//                        }

                            //returnItemFilterAdapter.notifyDataSetChanged();
//                    tvServicejobCount.setText(String.valueOf(summaryList.size()));
                            setCategorySpinner();

                            tvnodata.setVisibility(View.GONE);
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelectReturnItemsJson,
                                    Constants.JSON_ARRAY_RESULT);

                            summaryList.clear();
                            for (int i = 0; i < res.length; i++) {
                                ReturnItemsDataModel model = new ReturnItemsDataModel();
                                model.setDld_itm_ID(res[i][0]);
                                model.setItemCode(res[i][1]);
                                if (languageManager.getLang().equals("en")) {
                                    model.setItm_Name(res[i][2]);
                                } else if (languageManager.getLang().equals("ar")) {
                                    model.setItm_Name(res[i][3]);
                                }
                                model.setSpec(RouteItemsTableAdapter.getSpec(res[i][0]));
                                model.setCatId(RouteItemsTableAdapter.getCatIdByPrdId(res[i][0]));
                                model.setSubCatId(RouteItemsTableAdapter.getSubCatIdByPrdId(res[i][0]));
//                                model.setSpec(res[i][5]);
//                                model.setCatId(res[i][6]);
//                                model.setSubCatId(res[i][7]);

                                summaryList.add(model);
                            }
                            returnItemFilterAdapter.notifyDataSetChanged();


                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }

//                        getControlledDataFg();
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.SelectReturnItemsPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                }
                break;
                case returnItemsTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        tvnodata.setVisibility(View.VISIBLE);
                        returnItemFilterAdapter.notifyDataSetChanged();

                    } else {
                        try {
                            tvnodata.setVisibility(View.GONE);
                            //summaryList.clear();
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.returnItemsJson,
                                    Constants.JSON_ARRAY_RESULT);


                            try {
                                JSONObject jsonObject = new JSONObject(response);
                                JSONArray resultArray = jsonObject.getJSONArray("result");
                                ReturnItemsTableAdapter.insertData(String.valueOf(resultArray));

                            } catch (JSONException e) {
                                e.printStackTrace();
                            }

                            //                   returnItemFilterAdapter.notifyDataSetChanged();
//                    tvServicejobCount.setText(String.valueOf(summaryList.size()));
//                        if (progressBar.isShowing() && !isFinishing()) {
//                            progressBar.dismiss();
//                        }
                            getControlledDataFg(String.valueOf(supplementary));
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.returnItemsPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                }
                break;
                case SalesPromoAssignItemTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } else {
                        //ReturnItemsTableAdapter.deleteReturnItemsData();
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
                            SalesPromoAssignItemsTableAdapter.insertData(String.valueOf(resultArray));
                        } catch (JSONException e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.SalesPromoAssignItemPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }
                    String subcatid = "";
//                if(subCatList.size()>0)
//                {
//                    subcatid=subCatList.get(subCatSpinner.getSelectedItemPosition()).getId();
//                }
//                getreturnData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subcatid, etSearchInvoice.getText().toString());
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    if (String.valueOf(supplementary).equals("Y")) {
                        Intent intent = new Intent(this, ResReturnSelectBatchActivity.class);
                        intent.putExtra("ItemId", PrdId);
                        if (languageManager.getLang().equals("en"))
                            intent.putExtra("ItemName", RouteItemsTableAdapter.getSingleItemName(PrdId));
                        else
                            intent.putExtra("ItemName", RouteItemsTableAdapter.getSingleArabicItemName(PrdId));
                        intent.putExtra("prdCode", RouteItemsTableAdapter.getSingleItemCode(PrdId));
                        intent.putExtra("weighingItem", RouteItemsTableAdapter.getWeighingItem(PrdId));
                        intent.putExtra("PageName", PageName);
                        intent.putExtra("spec", String.valueOf(supplementary));
                        intent.putExtra("page", "returnHome");
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("retType", retType);
                        intent.putExtra("isPage", isPage);
                        startActivity(intent);
                        finish();

                    } else {
                        Intent intent = new Intent(this, ReturnActivity.class);
                        intent.putExtra("ItemCode", PrdId);
                        if (languageManager.getLang().equals("en"))
                            intent.putExtra("ItemName", RouteItemsTableAdapter.getSingleItemName(PrdId));
                        else
                            intent.putExtra("ItemName", RouteItemsTableAdapter.getSingleArabicItemName(PrdId));
                        intent.putExtra("prdCode", RouteItemsTableAdapter.getSingleItemCode(PrdId));
                        intent.putExtra("weighingItem", RouteItemsTableAdapter.getWeighingItem(PrdId));
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("spec", String.valueOf(supplementary));
                        setResult(RESULT_OK, intent);
                        finish();
                    }
                    PrdId = "";

                }
                break;

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getControlledDataFg(String spec) {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + SalesPromoAssignItemPHP)
                    .setListener(this)
                    .setKeys(SalesPromoAssignItemRequestKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId(), customer_id})
                    .setTag(SalesPromoAssignItemTag)
                    .setSupplementary(spec)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }





    private void getreturnData(String catId, String subCatId,String prdName) {
        summaryList.clear();

        if (subCatId.equals("")) {
            subCatId = "0";
        }
        if (catId.equals("")) {
            catId = "0";
        }
        String query ="";
        if (!prdName.equals("")) {
            query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
        }
        if (!catId.equals("0")) {
            query = query + " and im.prd_cat_id = " + catId;
        }
        if (Integer.parseInt(subCatId) > 0) {
            query = query + " and im.prd_sct_id = " + subCatId;
        }

        String id = "0";
        ArrayList<ReturnItemsDataModel> list = ReturnItemsTableAdapter.getAllReturnItems2(customer_id,query);
        for(int i = 0; i < list.size(); i++){
            for (int j = 0; j<summaryList.size();j++){
                if(summaryList.get(j).getDld_itm_ID().equals(list.get(i).getDld_itm_ID())){
                    id = list.get(i).getDld_itm_ID();
                }
            }
            if(id.equals("0")){
                ReturnItemsDataModel model = new ReturnItemsDataModel();
                model.setDld_itm_ID(list.get(i).getDld_itm_ID());
                model.setCatId(list.get(i).getCatId());
                model.setSubCatId(list.get(i).getSubCatId());
                model.setSpec(list.get(i).getSpec());
                if(languageManager.getLang().equals("en")) {
                    model.setItm_Name(list.get(i).getItm_Name());//(RouteItemsTableAdapter.getSingleItemName(list.get(i).getDld_itm_ID()));
                }else if(languageManager.getLang().equals("ar")) {
                    model.setItm_Name(list.get(i).getArabicName());//(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getDld_itm_ID()));
                }
                model.setItemCode(list.get(i).getItemCode());//(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getDld_itm_ID()));
                summaryList.add(model);
            }else{
                id = "0";
            }

        }
        returnItemFilterAdapter.notifyDataSetChanged();
    }


    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == returnItemsTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.returnItemsPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), returnItemsTag);
        }
        if (tag == SalesPromoAssignItemTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.SalesPromoAssignItemPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SalesPromoAssignItemTag);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }

    @Override
    public void SelectItem(int pos, String ItemCode, String ItemName,String Spec) {
        try {
            PrdId = ItemCode;
            getItemData(ItemCode, Spec);
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
}