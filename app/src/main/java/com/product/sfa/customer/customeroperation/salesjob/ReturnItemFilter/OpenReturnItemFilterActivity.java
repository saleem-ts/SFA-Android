package com.product.sfa.customer.customeroperation.salesjob.ReturnItemFilter;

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

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnNewActivity;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import java.util.ArrayList;

public class OpenReturnItemFilterActivity extends AppCompact implements OpenReturnItemFilterListener , CustomAlertDialogOld.OnAlertButtonClickListeners{
    ProgressBar progressBar;
    View albView;
    Spinner Spinner1,spinner2;
    CardView cvSpinner1,cvSpinner2,CvSearch;
    RecyclerView rvItemInvoice;
    ImageView ivSearchInvoice,ivBack,ivClear;
    EditText etSearchInvoice;
    TextView tvItem,tvActivityTitle,tvNoData;
    RelativeLayout rlBack;
    LanguageManager languageManager;
    String customer_id,isPage;


    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList= new ArrayList<>();;
    private ArrayList<SpinnerDataModel> subCatList= new ArrayList<>();;

    String[] itemcode={"101","102"};
    String[] itemName={"UECOF Honey leam Fla Her Candy","UECOF Honey leam Fla Her Can"};
    private ArrayList<OpenReturnItemFilterDataModel> summaryList = new ArrayList<>() ;
    private OpenReturnItemFilterAdapter returnItemFilterAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            RouteItemsTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);

            setContentView(R.layout.activity_open_return_item_filter);
            cast();
            getIntentValues();
            initValuesToView();
            initItemRecyclerView();
//        getItemData();
            getcustomerdata("", "", "");
            listener();
            setCategorySpinner();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }



    private void initValuesToView() {
            tvActivityTitle.setText(getResources().getString(R.string.select_item));

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");

            isPage = getIntent().getStringExtra("PageName");
        } else {
            throw new RuntimeException(getResources().getString(R.string.NoPage_Name_has_been_send_via_intent));
        }
    }

    private void getcustomerdata(String catId , String subCatId, String prdName) {
        try {
            summaryList.clear();
            String id = "0";
            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }

            String query = "";
            if (!prdName.equals("")) {
                query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
            }
            if (!catId.equals("0")) {
                query = query + " and a.prd_cat_id = " + catId;
            }
            if (Integer.parseInt(subCatId) > 0) {
                query = query + " and a.prd_sct_id = " + subCatId;
            }

            int totcount = 0, Selectedcount = 0;
            // product_list.addAll(RouteItemsTableAdapter.getAllCustomerProducts3(customer_id,transaction_id));
//        ArrayList<RouteItemDataModel> list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeOrderForReturn(customer_id);
//        ArrayList<RouteItemDataModel> list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeOrderForReturn(customer_id);
            ArrayList<RouteItemDataModel> list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeOrderForReturnnew(customer_id, query);


            for (int i = 0; i < list.size(); i++) {
//            for (int j = 0; j<item_list.size();j++){
//                if(item_list.get(j).getDld_itm_ID().equals(list.get(i).getPrd_id())){
//                    id = list.get(i).getPrd_id();
//                }
//            }
//            if(id.equals("0")){
                OpenReturnItemFilterDataModel model = new OpenReturnItemFilterDataModel();
                model.setDld_itm_ID(list.get(i).getPrd_id());
                if (languageManager.getLang().equals("en")) {
                    model.setItemName(list.get(i).getItm_name());
                } else if (languageManager.getLang().equals("ar")) {
                    model.setItemName(list.get(i).getPrd_nameArabic());
                }
                model.setItemcode(list.get(i).getPrd_code());
                model.setCatId(list.get(i).getCatID());
                model.setSubCatId(list.get(i).getPrd_sct_id());
                model.setSpec(list.get(i).getSpec());
                model.setWeighingItem(list.get(i).getWeighingItem());
                summaryList.add(model);
//            }else{
//                id = "0";
//            }

            }
            returnItemFilterAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }

    private void getItemData() {
        for (int i = 0; i < itemcode.length; i++) {
            OpenReturnItemFilterDataModel model = new OpenReturnItemFilterDataModel();

            model.setItemcode(itemcode[i]);
            model.setItemName(itemName[i]);

            summaryList.add(model); //saving data into arraylist

        }
        returnItemFilterAdapter.notifyDataSetChanged(); //notify to the adapater
    }

    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    setsubCatSpinner();
//                spinnerFilter(categoryList.get(position).getId(), "");
                    getcustomerdata(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearchInvoice.getText().toString());

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId());
                    getcustomerdata(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearchInvoice.getText().toString());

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
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        getcustomerdata(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearchInvoice.getText().toString());

                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearchInvoice.setText("");
                getcustomerdata(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearchInvoice.getText().toString());

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void initItemRecyclerView() {
        try {
            rvItemInvoice = findViewById(R.id.rv_items_invoice_summary);
            setCustomerLayoutManager();
            returnItemFilterAdapter = new OpenReturnItemFilterAdapter(this, summaryList);
            rvItemInvoice.setAdapter(returnItemFilterAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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
    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<OpenReturnItemFilterDataModel> list = new ArrayList<>();
        for (int i = 0; i < summaryList.size(); i++) {
            OpenReturnItemFilterDataModel model = summaryList.get(i);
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
            tvNoData.setVisibility(View.VISIBLE);
//            clFooter.setVisibility(View.GONE);
        } else {
            tvNoData.setVisibility(View.GONE);
//            clFooter.setVisibility(View.VISIBLE);
        }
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

            categoryAdapter = new SpinnerAdapter(OpenReturnItemFilterActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private void setsubCatSpinner() {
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

            subCatAdapter = new SpinnerAdapter(OpenReturnItemFilterActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    public ArrayList<OpenReturnItemFilterDataModel> filter(String searchKey) {
        ArrayList<OpenReturnItemFilterDataModel> list = new ArrayList<>();
        for (int i = 0; i < summaryList.size(); i++) {
            OpenReturnItemFilterDataModel model = summaryList.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) || model.getItemcode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }



    private void cast() {
        try {
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);

            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            cvSpinner1 = findViewById(R.id.cv_spinner1);
            cvSpinner2 = findViewById(R.id.cv_spinner2);
            CvSearch = findViewById(R.id.cv_search_invoice_summary);
            ivSearchInvoice = findViewById(R.id.iv_search_invoice_summary);
            etSearchInvoice = findViewById(R.id.et_search_invoice_summary);
            tvItem = findViewById(R.id.tv_item);
            tvNoData = findViewById(R.id.tv_nodata_invoice_summary);
            ivClear = findViewById(R.id.iv_clear_invoice_summary);
            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override

    public void SelectItem(int pos, String ItemCode, String ItemName,String spec,String weighingItem) {
        try {
            int uomExist = RouteItemsSelUOMTableAdapter.IsUomExistsInItem(ItemCode);
            if (String.valueOf(uomExist).equals("0")) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.there_is_no_uom_assigned_to_this_item), getResources().getString(R.string.ok), "", "alert");
            } else {
                Intent intent = new Intent(this, ReturnNewActivity.class);
                intent.putExtra("ItemCode", ItemCode);
                intent.putExtra("ItemName", ItemName);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("spec", spec);
                intent.putExtra("weighingItem", weighingItem);
                setResult(RESULT_OK, intent);
                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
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
}