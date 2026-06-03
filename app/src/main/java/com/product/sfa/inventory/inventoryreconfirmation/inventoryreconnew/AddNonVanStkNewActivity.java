package com.product.sfa.inventory.inventoryreconfirmation.inventoryreconnew;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutListener;
import com.product.sfa.inventory.inventoryreconfirmation.AddNonVanStkAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.NewItem;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmFragment;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import java.util.ArrayList;
import java.util.Arrays;

public class AddNonVanStkNewActivity extends AppCompatActivity implements TransferOutListener, NewItem, CustomAlertDialog.OnAlertButtonClickListeners{
    TextView tvActivityTitle,tv_Non_count;
    View albView;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    private RecyclerView rvItems;
    private AddNonVanStkNewAdapter loadInItemsAdapter;
    private ArrayList<RouteItemDataModel> vanStock_list = new ArrayList<>();
    private ArrayList<RouteItemDataModel> vanStock_list1 = new ArrayList<>();
    LanguageManager languageManager;
    RelativeLayout rlBack;
    String [] id;
    String val,count;
    EditText et_search_loadin_details;
    RelativeLayout rl_Back,rlFilter,rlFilterDetail,rlClear;
    LinearLayout ll_cancel,liFilter;
    ImageView ivFilter, ivClear,ivDot;
    ImageView iv_clear_loadin_details;
    String PhyHuom,PhyLuom,PhyHqty,PhyLqty,AdjHuom,AdjLuom,AdjHqty,AdjLqty,Index,Excess,pos,page;
    String filter = "N";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            RouteItemsTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            setContentView(R.layout.activity_add_non_van_stk_new);
            cast();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
            getitemdata();
            setCategorySpinner();
            listners();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("id")) {
            val = getIntent().getStringExtra("id");
            count = getIntent().getStringExtra("count");
            id = val.split(",");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }

    }
    public ArrayList<RouteItemDataModel> filter(String searchKey) {
        ArrayList<RouteItemDataModel> list = new ArrayList<>();
        for (int i = 0; i < vanStock_list.size(); i++) {
            RouteItemDataModel model = vanStock_list.get(i);
            if (model.getItm_name().toLowerCase().contains(searchKey) || model.getPrd_code().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void listners() {
        try{
            ll_cancel.setOnClickListener(view -> {
                spinnerFilter("0", "0");
                categoryList.clear();
                setCategorySpinner();
                filter = "N";
                rlFilterDetail.setVisibility(View.GONE);
            });
            rlFilter.setOnClickListener(view -> {
                if (rlFilterDetail.getVisibility() == View.VISIBLE) {
                    rlFilterDetail.setVisibility(View.GONE);
                } else {
                    rlFilterDetail.setVisibility(View.VISIBLE);
                }
            });
            ivFilter.setOnClickListener(v -> {
                if(filter.equals("N")) {
                    filter = "Y";
                    liFilter.setVisibility(View.VISIBLE);
                    rlFilterDetail.setVisibility(View.VISIBLE);
                }else {
                    filter = "N";
                    liFilter.setVisibility(View.GONE);
                    rlFilterDetail.setVisibility(View.GONE);

                }

            });
            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });
            et_search_loadin_details.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    if (et_search_loadin_details.getText().length() > 0) {
                        iv_clear_loadin_details.setVisibility(View.VISIBLE);
                    } else {
                        iv_clear_loadin_details.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    loadInItemsAdapter.updateList(filter(editable.toString().toLowerCase()));
                    if (et_search_loadin_details.getText().length() > 0) {
                        iv_clear_loadin_details.setVisibility(View.VISIBLE);
                    } else {
                        iv_clear_loadin_details.setVisibility(View.INVISIBLE);
                    }
                }

            });
            iv_clear_loadin_details.setOnClickListener(view -> {
                et_search_loadin_details.setText("");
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

    private void getitemdata() {
        try{
            vanStock_list.clear();
            vanStock_list1.clear();
            vanStock_list1.addAll(RouteItemsTableAdapter.getAllRouteItemDataInvReconfirmation());
            for (RouteItemDataModel item : vanStock_list1) {
                if (!Arrays.asList(id).contains(item.getPrd_id())) {
                    vanStock_list.add(item);
                }
            }
            tv_Non_count.setText(String.valueOf(vanStock_list.size()));
            loadInItemsAdapter.notifyDataSetChanged();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
                if(languageManager.getLang().equals("en"))
                    data.setName(cateList.get(i).getName());
                else
                    data.setName(cateList.get(i).getCatArabicName());

                categoryList.add(data);
            }

            categoryAdapter = new SpinnerAdapter(AddNonVanStkNewActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
            if(languageManager.getLang().equals("en"))
                data.setName(subCateList.get(i).getName());
            else
                data.setName(subCateList.get(i).getSubArabicName());
            subCatList.add(data);
        }

        subCatAdapter = new SpinnerAdapter(AddNonVanStkNewActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<RouteItemDataModel> list = new ArrayList<>();
        for (int i = 0; i < vanStock_list.size(); i++) {
            RouteItemDataModel  model = vanStock_list.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            }else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
                if (catId.equals(model.getCatID())) {
                    list.add(model);
                }
            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getCatID()) && subCatId.equals(model.getSubCatID())) {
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

    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_picking_starts);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
            tv_Non_count = findViewById(R.id.tv_Non_count);
            rlBack = findViewById(R.id.rl_back);
            et_search_loadin_details = findViewById(R.id.et_search_loadin_details);
            iv_clear_loadin_details = findViewById(R.id.iv_clear_loadin_details);
            ll_cancel = findViewById(R.id.ll_cancel);
            rlFilter = findViewById(R.id.rl_filter_load_transfer);
            rlFilterDetail = findViewById(R.id.rl_filtering_section);
            liFilter = findViewById(R.id.ll_dropdown);
            ivFilter = findViewById(R.id.iv_filter_inv_reconfirmation);
            ivDot = findViewById(R.id.iv_greendot_inv_reconfirmation);
            languageManager = new LanguageManager(this);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initValuesToViews() {

        tvActivityTitle.setText(getResources().getString(R.string.inv_reconfirmation));
        rlFilterDetail.setVisibility(View.GONE);

    }
    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_start_picking_activity);
        setCustomerLayoutManager();
        loadInItemsAdapter = new AddNonVanStkNewAdapter(this, vanStock_list,count);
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
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        try{
            super.onActivityResult(requestCode, resultCode, data);
            if (requestCode == 1) {
                if(resultCode == RESULT_OK) {
                    PhyHuom = data.getStringExtra("Huom");
                    PhyHqty = data.getStringExtra("HuomVal");
                    PhyLuom = data.getStringExtra("Luom");
                    PhyLqty = data.getStringExtra("LuomVal");
                    AdjHuom = data.getStringExtra("AdjHuom");
                    AdjHqty = data.getStringExtra("AdjHuomVal");
                    AdjLuom = data.getStringExtra("AdjLuom");
                    AdjLqty = data.getStringExtra("AdjLuomVal");
                    Index = data.getStringExtra("Index");
                    Excess = data.getStringExtra("excess");
                    pos = data.getStringExtra("pos");

                    page="addNew";


                    Intent intent = new Intent();
                    intent.putExtra("Huom", PhyHuom);
                    intent.putExtra("HuomVal", PhyHqty);
                    intent.putExtra("Luom", PhyLuom);
                    intent.putExtra("LuomVal", PhyLqty);
                    intent.putExtra("AdjHuom", AdjHuom);
                    intent.putExtra("AdjHuomVal", AdjHqty);
                    intent.putExtra("AdjLuom", AdjLuom);
                    intent.putExtra("AdjLuomVal", AdjLqty);
                    intent.putExtra("Index", Index);
                    intent.putExtra("pos", pos);

                    setResult(RESULT_OK, intent);
                    finish();

                }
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
    public void OpenPopup(int pos, int index) {
        InvReconfirmNewFragment dialog = new InvReconfirmNewFragment();
        Bundle bundle = new Bundle();
        bundle.putString("ItemCode", RouteItemsTableAdapter.getSingleItemCode(vanStock_list1.get(index).getPrd_id()));
        bundle.putString("ItemID", vanStock_list1.get(index).getPrd_id());
        if(languageManager.getLang().equals("en"))
            bundle.putString("ItemName", RouteItemsTableAdapter.getSingleItemName(vanStock_list1.get(index).getPrd_id()));
        else
            bundle.putString("ItemName", RouteItemsTableAdapter.getSingleArabicItemName(vanStock_list1.get(index).getPrd_id()));

        bundle.putString("currHQty", "0");
        bundle.putString("currLQty", "0");
        bundle.putString("currHUom", "0");
        bundle.putString("currLUom", "0");
        bundle.putString("phyHQty", "0");
        bundle.putString("phyLQty", "0");
        bundle.putString("phyHUom", "0");
        bundle.putString("phyLUom", "0");
        bundle.putString("descHQty", "0");
        bundle.putString("descLQty", "0");
        bundle.putString("descHUom", "0");
        bundle.putString("descLUom", "0");
        bundle.putString("index", count);
        bundle.putString("type", "New");
        bundle.putString("NonVanStk", "yes");
        bundle.putString("pos", String.valueOf(count));
        bundle.putString("spec", vanStock_list1.get(index).getSpec());
        bundle.putString("NewlyAdded", "");
        bundle.putString("weighingItem",vanStock_list1.get(index).getWeighingItem());
        dialog.setArguments(bundle);
        dialog.show(getSupportFragmentManager(), "AddItemDetail");
    }

    @Override
    public void confirm(String tranHUom, String tranLUom, String tranLHQty, String tranLQty, String balHUom, String balLUom, String balHQty, String balLQty, int pos, int index, String excess) {
        finish();
    }

    @Override
    public void add(String id, String catId, String SubCatId) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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
}