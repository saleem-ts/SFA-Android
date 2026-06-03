package com.product.sfa.lmd.customer.customeroperation.delivery.summary;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.DeliveryDetailArrayList;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import java.util.ArrayList;

public class DeliverySummaryActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners{
    View ablView;
    RelativeLayout rl_back;
    LanguageManager languageManager;
    ProgressBar progressBar;
    private LogFile logFile;
    TextView tvActivityTitle,tvNoData;
    RecyclerView rvItems;
    EditText etSearch;
    ImageView ivClear;

    private DeliverySummaryAdapter summaryAdapter;
    private ArrayList<DeliveryDetailArrayList> itemList= new ArrayList<>();

    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;

    String[] Spec = {"Batch","Serial","Batch"};
    String[] ItemCode = {"40018456","40085456"};
    String[] ItemName = {"Divella Farfalle Pasta 500g Offer Pack","Divella Farfalle Pasta 500g Offer Pack"};
    String[] TotalAmount = {"AED 126.00","AED 126.00"};
    String[] Type = {"SL","FG"};
    String[] Huom = {"Cs","Cs"};
    String[] Luom = {"Pc","Pc"};
    String[] Hprice = {"80.40","80.40"};
    String[] Lprice = {"3.60","3.60"};
    String[] Hqty = {"3","3"};
    String[] Lqty = {"0","0"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delivery_summary);
        cast();
        getIntentValues();
        initValuesToViews();
        initItemsRecylerView();
        listners();
        getItemData();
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
        ablView = findViewById(R.id.abl_customer_selection);
        rl_back = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        tvNoData = findViewById(R.id.tv_nodata);
        etSearch = findViewById(R.id.et_search);
        ivClear = findViewById(R.id.iv_clear);
        progressBar = new ProgressBar(this);
        logFile = new LogFile(this);
        languageManager=new LanguageManager(this);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getIntentValues() {
    }

    private void initValuesToViews() {
        tvActivityTitle.setText("Delivery Summary");
    }

    private void initItemsRecylerView() {
        try{
        rvItems = findViewById(R.id.rv_items);
        rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        summaryAdapter = new DeliverySummaryAdapter(this, itemList);
        rvItems.setAdapter(summaryAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void listners() {
        try{
        rl_back.setOnClickListener(view -> {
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
                    summaryAdapter.updateList(filter(editable.toString().trim()));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    summaryAdapter.updateList(itemList);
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getItemData() {
        try{
        for(int i=0;i< ItemCode.length;i++)
        {
            DeliveryDetailArrayList model = new DeliveryDetailArrayList();
            model.setSpec(Spec[i]);
            model.setItemCode(ItemCode[i]);
            model.setItemName(ItemName[i]);
            model.setAmount(TotalAmount[i]);
            model.setType(Type[i]);
            model.setHuom(Huom[i]);
            model.setLuom(Luom[i]);
            model.setHprice(Hprice[i]);
            model.setLprice(Lprice[i]);
            model.setHqty(Hqty[i]);
            model.setLqty(Lqty[i]);
            itemList.add(model); //saving data into arraylist
        }
        summaryAdapter.notifyDataSetChanged();
//        setCategorySpinner();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    public ArrayList<DeliveryDetailArrayList> filter(String searchKey) {
        ArrayList<DeliveryDetailArrayList> list = new ArrayList<>();
        try {
            for (int i = 0; i < itemList.size(); i++) {
                DeliveryDetailArrayList model = itemList.get(i);
                if (model.getItemCode().toLowerCase().contains(searchKey) || model.getItemName().toLowerCase().contains(searchKey)) {
                    list.add(model);
                }
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
        return list;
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

        categoryAdapter = new SpinnerAdapter(DeliverySummaryActivity.this, categoryList);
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

        subCatAdapter = new SpinnerAdapter(DeliverySummaryActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }
//    private void spinnerFilter(String catId, String subCatId) {
//        ArrayList<DeliveryDetailArrayList> list = new ArrayList<>();
//        for (int i = 0; i < itemList.size(); i++) {
//            DeliveryDetailArrayList model = itemList.get(i);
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
//        summaryAdapter.updateList(list);
//        if (progressBar.isShowing()) {
//            progressBar.dismiss();
//        }
//        if (list.size() == 0) {
//            tvNoData.setVisibility(View.VISIBLE);
//        } else {
//            tvNoData.setVisibility(View.GONE);
//        }
//    }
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
}