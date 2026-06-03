package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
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

import com.product.sfa.R;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryDetailTableAdapter;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DispatchDetailArrayList;
import com.product.sfa.merchandising.ItemPricing.PriceChangeDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class PriceUpdateActivity extends AppCompatActivity implements FragmentListner,PriceUpdateListener, CustomAlertDialog.OnAlertButtonClickListeners {


    private Spinner spCategory, spSubCategory,spReason;
    SpinnerAdapter spinnerCategoryAdapter, spinnerSubCategoryAdapter,spReasonAdapter;
    private ArrayList<SpinnerDataModel> spinnerCategory;
    private ArrayList<SpinnerDataModel> spinnerSubCategory;
    private ArrayList<SpinnerDataModel> spReasonList;
    private ArrayList<DispatchDetailArrayList> dispatchList = new ArrayList<>();


    EditText etSearch;
    LanguageManager languageManager;
    public ProgressBar progressBar;
    String Checked  = "N";
    ImageView ivClear;
    View inventView;
    RelativeLayout rl1;
    TextView tvTitle,tvNodata;
    private ArrayList<PriceUpdateDataModel> pro_list = new ArrayList<>();
    private PriceUpdateAdapter PromoAdapter;
    RecyclerView rvItems;
    ImageView ivUnckecked;
    Button btUpdate,btnClear;
    String delNumber,dspId,dlnId;
    String customer_id, oty_id, transaction_id, isPage, sub_total = "", vat = "", total = "", head_id = "", deliveryNumber = "";
    String comments = "", deliveryType = "", deliveryTypeName = "", isPartial = "";




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RouteItemsSelUOMTableAdapter.init(this);
        DeliveryDetailTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        PriceChangeDeliveryTempTableAdapter.init(this);
        setContentView(R.layout.activity_price_update);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        setCategorySpinner();
        setReasonSpinner();
        getItemData();
        listner();

    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent("backPriceClick");
        intent.putExtra("isPrice", "Y");
        sendBroadcast(intent);
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("dsp_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            dspId = getIntent().getStringExtra("dsp_id");
            isPage = getIntent().getStringExtra("isPage");
            isPage = getIntent().getStringExtra("isPage");
            transaction_id = getIntent().getStringExtra("transaction_id");
            dlnId = getIntent().getStringExtra("dlnId");

        } else {
            throw new RuntimeException("No deliveryNumber has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id= savedInstanceState.getString("customer_id");
        dspId= savedInstanceState.getString("dsp_id");
        isPage= savedInstanceState.getString("isPage");
        transaction_id= savedInstanceState.getString("transaction_id");
        dlnId= savedInstanceState.getString("dlnId");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("dsp_id", dspId);
        outState.putString("isPage", isPage);
        outState.putString("transaction_id", transaction_id);
        outState.putString("dlnId", dlnId);
    }


    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        rl1 = inventView.findViewById(R.id.rl_back);
        languageManager= new LanguageManager(this);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        tvNodata = findViewById(R.id.tv_nodata_promotion_review);
        ivUnckecked = findViewById(R.id.iv_check_box_del_note_adapter);
        btUpdate = findViewById(R.id.btn_confirm_rework_detail);
        spCategory = findViewById(R.id.sp_categories);
        spSubCategory = findViewById(R.id.sp_sub_categories);
        spReason = findViewById(R.id.sp_reason_price_update);
        etSearch = findViewById(R.id.et_search_fully_Delivered);
        ivClear = findViewById(R.id.iv_clear_fully_delivered);
        btnClear = findViewById(R.id.btn_cancel_price_change);
        spinnerCategory = new ArrayList<>();
        spinnerSubCategory = new ArrayList<>();
        spReasonList = new ArrayList<>();

    }


    private void initValuesToViews() {
        tvTitle.setText(R.string.Price_change);
        ivClear.setVisibility(View.GONE);
    }

    private void initItemsRecylerView() {
        rvItems= findViewById(R.id.rv_items_fully_delivered);
        setCustomerLayoutManager();
        PromoAdapter= new PriceUpdateAdapter( this, pro_list);
        rvItems.setAdapter( PromoAdapter);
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

    private void getItemData() {


        ArrayList<DeliveryDetailNewDataModel> list = DeliveryDetailTableAdapter.getAllDeliverDetailsForPriceUpdate(dspId);
        String flag="0";
        for (int i = 0; i < list.size(); i++) {
            PriceUpdateDataModel model = new PriceUpdateDataModel();
            model.setItm_code(list.get(i).getItemCode());
            if (languageManager.getLang().equals("en")) {
                model.setItm_name(list.get(i).getItm_name());
            } else {
                model.setItm_name(list.get(i).getItmNameArabic());
            }
            model.setSortOrder(list.get(i).getSortOrder());
            model.setItemDesc(list.get(i).getItemDesc());
            model.setItm_id(list.get(i).getItem_id());
            model.setLineNumber(list.get(i).getLineNumber());
            model.setCat_id(list.get(i).getCat_id());
            model.setSub_id(list.get(i).getSub_id());
            if(PriceChangeDeliveryTempTableAdapter.IsItemExistsInDb(list.get(i).getItem_id(),dspId) > 0){
                model.setUpdatedUomPrice(PriceChangeDeliveryTempTableAdapter.getNewPrice(list.get(i).getItem_id(),list.get(i).getLineNumber(),list.get(i).getFinal_h_uom(),dspId,list.get(i).getTrans_type()));
                model.setReasonId(PriceChangeDeliveryTempTableAdapter.getReasonId(list.get(i).getItem_id(),list.get(i).getLineNumber(),list.get(i).getFinal_h_uom(),dspId));
                flag="1";
            }
            else {
                model.setUpdatedUomPrice("0.00");
                model.setReasonId("0");
            }
            model.setCurrentUomPrice(list.get(i).getHigherPrice());
            model.setSortOrder(list.get(i).getSortOrder());
            model.setUomId(list.get(i).getFinal_h_uom());
            model.setUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getItem_id(), list.get(i).getFinal_h_uom()));
            model.setTransType(list.get(i).getTrans_type());
            pro_list.add(model);
        }
        if(flag.equals("1"))
            btnClear.setVisibility(View.VISIBLE);
        else
            btnClear.setVisibility(View.GONE);

        Collections.sort(pro_list, new Comparator<PriceUpdateDataModel>() {
            @Override
            public int compare(PriceUpdateDataModel lhs, PriceUpdateDataModel rhs) {
                return lhs.getSortOrder() - rhs.getSortOrder();
            }
        });


        PromoAdapter.notifyDataSetChanged(); //notify to the adapater

    }

    private void listner() {
        ivUnckecked.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (Checked.equals("N")) {
                    Checked = "Y";
                    ivUnckecked.setImageDrawable(getDrawable(R.drawable.checked));
                    ArrayList<PriceUpdateDataModel> list = new ArrayList<>();
                    for (int i = 0; i < pro_list.size(); i++) {
                        PriceUpdateDataModel model = pro_list.get(i);
                        model.setChecked("Y");
                    }
                    PromoAdapter.notifyDataSetChanged();
                }
                else{
                    Checked = "N";

                    ivUnckecked.setImageDrawable(getDrawable(R.drawable.unselected));
                    ArrayList<PriceUpdateDataModel> list = new ArrayList<>();
                    for (int i = 0; i < pro_list.size(); i++) {
                        PriceUpdateDataModel model = pro_list.get(i);
                        model.setChecked("N");
                    }
                    PromoAdapter.notifyDataSetChanged();

                }
            }
        });

        rl1.setOnClickListener(view -> {
            Intent intent = new Intent("backPriceClick");
            intent.putExtra("isPrice", "Y");
            intent.setPackage(getPackageName());
            sendBroadcast(intent);
            finish();
        });
//

        spCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                setsubCatSpinner();

                spinnerFilter(spinnerCategory.get(position).getId(), "");
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        spSubCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                spinnerFilter(spinnerCategory.get(spCategory.getSelectedItemPosition()).getId(), spinnerSubCategory.get(position).getId());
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
                    PromoAdapter.updateList(filter(editable.toString().toLowerCase()));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    PromoAdapter.updateList(pro_list);
                }
            }

        });
        btUpdate.setOnClickListener(v -> {
            int flag = 0;
            for(int i=0;i<pro_list.size();i++){
                // if(Double.parseDouble(priceList.get(i).getUpdatePrice()) >0){
                if(!pro_list.get(i).getUpdatedUomPrice().equals("0.00")){
                    flag = 1;
                }
            }
            if ((flag ==0)) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_price), getResources().getString(R.string.ok), "", "");
            }
            else {
                showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "confirm");
            }

        });
        btnClear.setOnClickListener(v -> {
            showAlertDialog("", getResources().getString(R.string.do_you_want_to_cancel_price_change_request), getResources().getString(R.string.yes), getResources().getString(R.string.no), "cancel");

        });
    }

    private void setCategorySpinner() {
        spinnerCategory = new ArrayList<>();
        ArrayList<CategoryDataModel> cateList = CategoryTableAdapter.getAllCategoryItems();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.all_category));
        spinnerCategory.add(dataModel);
        for (int i = 0; i < cateList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(cateList.get(i).getId());
            if (languageManager.getLang().equals("en")) {
                data.setName(cateList.get(i).getName());
            } else if (languageManager.getLang().equals("ar")) {
                data.setName(cateList.get(i).getCatArabicName());
            }
            spinnerCategory.add(data);
        }

        spinnerCategoryAdapter = new SpinnerAdapter(PriceUpdateActivity.this, spinnerCategory);
        spCategory.setAdapter(spinnerCategoryAdapter);

    }

    private void setsubCatSpinner() {
        spinnerSubCategory = new ArrayList<>();
        ArrayList<SubCategoryDataModel> subCateList = SubCategoryTableAdapter.getAllSubCatWithCatID(spinnerCategory.get(spCategory.getSelectedItemPosition()).getId());
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.all_Subcategory));
        spinnerSubCategory.add(dataModel);
        for (int i = 0; i < subCateList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(subCateList.get(i).getId());
            if (languageManager.getLang().equals("en")) {
                data.setName(subCateList.get(i).getName());
            } else if (languageManager.getLang().equals("ar")) {
                data.setName(subCateList.get(i).getSubcatArabicName());
            }
            spinnerSubCategory.add(data);
        }

        spinnerSubCategoryAdapter = new SpinnerAdapter(PriceUpdateActivity.this, spinnerSubCategory);
        spSubCategory.setAdapter(spinnerSubCategoryAdapter);
    }

    private void setReasonSpinner() {
        spReasonList = new ArrayList<>();

        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.Select_reason));

        spReasonList.add(dataModel);
        SpinnerDataModel dataModel1 = new SpinnerDataModel();
        dataModel1.setId("1");
        dataModel1.setName(getResources().getString(R.string.Price_changed));
        spReasonList.add(dataModel1);


        spReasonAdapter = new SpinnerAdapter(PriceUpdateActivity.this, spReasonList);
        spReason.setAdapter(spReasonAdapter);

    }

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<PriceUpdateDataModel> list = new ArrayList<>();
        for (int i = 0; i < pro_list.size(); i++) {
            PriceUpdateDataModel model = pro_list.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            } else if (!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))) {
                if (catId.equals(model.getCat_id())) {
                    list.add(model);
                }
            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getCat_id()) && subCatId.equals(model.getSub_id())) {
                    list.add(model);
                }
            }
        }
        PromoAdapter.updateList(list);

    }


    public ArrayList<PriceUpdateDataModel> filter(String searchKey) {
        ArrayList<PriceUpdateDataModel> list = new ArrayList<>();
        for (int i = 0; i < pro_list.size(); i++) {
            PriceUpdateDataModel model = pro_list.get(i);
            if (model.getItm_name().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }



    @Override
    public void popUp(int pos) {
        Bundle bundle = new Bundle();
        UpdatPriceFragment batchDialogFragment = new UpdatPriceFragment();
        batchDialogFragment.setArguments(bundle);

        bundle.putString("itemCode",pro_list.get(pos).getItm_code());
        bundle.putString("itemName",pro_list.get(pos).getItm_name());
        bundle.putString("itemDesc",pro_list.get(pos).getItemDesc());
        bundle.putString("Uom",pro_list.get(pos).getUomName());
        bundle.putString("price",pro_list.get(pos).getCurrentUomPrice());
        bundle.putString("updatedPrice",pro_list.get(pos).getUpdatedUomPrice());
        bundle.putString("itemId",pro_list.get(pos).getItm_id());
        bundle.putString("index",String.valueOf(pos));
        bundle.putString("reasonId",pro_list.get(pos).getReasonId());
        batchDialogFragment.show(getSupportFragmentManager(),"batch");
    }

    @Override
    public void updatePrice(String price, String itemId, String reasonId,String index) {
        int pos = Integer.parseInt(index);
        pro_list.get(pos).setUpdatedUomPrice(String.format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(price)));
        pro_list.get(pos).setReasonId(reasonId);
        PromoAdapter.notifyItemChanged(pos);
    }
    @Override
    public void clearPriceChange(String itemId,String index) {
        int pos = Integer.parseInt(index);
        pro_list.get(pos).setUpdatedUomPrice("0.00");
        pro_list.get(pos).setReasonId("0");
        PromoAdapter.notifyItemChanged(pos);

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("confirm")) {
            saveData();
        }
        else if (String.valueOf(tag).equals("cancel")) {
            PriceChangeDeliveryTempTableAdapter.deletePriceChangeData();
            Intent intent = new Intent();
            intent.putExtra("isPrice", "Y");
            setResult(RESULT_OK, intent);
            finish();
        }
    }

    private void saveData() {
        ArrayList<PriceChangeDataModel> model = new ArrayList<>();
        for (int i = 0; i < pro_list.size(); i++) {
            PriceChangeDataModel data = new PriceChangeDataModel();
            data.setItemId(pro_list.get(i).getItm_id());
            data.setUomId(pro_list.get(i).getUomId());
            data.setUomName(pro_list.get(i).getUomName());
            data.setCurrentHPrice(pro_list.get(i).getCurrentUomPrice());
            data.setUpdatedHPrice(pro_list.get(i).getUpdatedUomPrice());
            data.setTransType(pro_list.get(i).getTransType());
            data.setReasonId(pro_list.get(i).getReasonId());
            data.setDspId(dspId);
            data.setDlnID(dlnId);
            model.add(data);

        }
        PriceChangeDeliveryTempTableAdapter.insertPriceChange(model);
        Intent intent = new Intent();
        intent.putExtra("isPrice", "Y");
        setResult(RESULT_OK, intent);
        finish();
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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
}