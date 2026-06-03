package com.product.sfa.inventory.vanstock.Vanstocknew.goodstock;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.FilterActivity;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
import com.product.sfa.inventory.NewEmployeeFragmentCodeDesign;
import com.product.sfa.inventory.vanstock.Vanstocknew.stockhistory.NonBatchItemStockHistoryFragment;
import com.product.sfa.inventory.vanstock.badstock.VanBadStockArrayList;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockAdapter;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockListener;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.multilanguage.FragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

public class NewVanGoodStockFragment extends FragmentChild implements VanGoodStockListener{
    private ArrayList<VanGoodStockArrayList> itemList = new ArrayList<>();
    private ArrayList<StockDataModel> StockList = new ArrayList<>();
    private RecyclerView rvItems;

    ImageView ivSearch, ivClear;
    EditText etSearch;
    ImageView ivDot, ivFilter;
    Button btnConfirm;
    TextView tvTotalitemCount,tvNoData;
    View view;
    public ProgressBar progressBar;
    Handler handler = new Handler();
    LanguageManager languageManager;

    private Spinner categorySpinner, subCatSpinner, brandSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter, brandAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    private ArrayList<SpinnerDataModel> brandList;

    private NewVanGoodStockAdapter vanGoodStockAdapter;
    Context mContext;
    RelativeLayout rlFilter,rlClear;
  LinearLayout ll_cancel,liFilter;
    String filter = "N";

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(context);
    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try{
            StockTableAdapter.init(mContext);
            RouteItemsTableAdapter.init(mContext);
            InvoiceDetailTableAdapter.init(mContext);
            LoadDetailsTableAdapter.init(mContext);
            FilterTableAdapter.init(mContext);
            CategoryTableAdapter.init(mContext);
            SubCategoryTableAdapter.init(mContext);
            BrandTableAdapter.init(mContext);
            RouteItemsSelUOMTableAdapter.init(mContext);
            view = inflater.inflate(R.layout.new_fragment_van_good_stock_design, container, false);

            cast();
            if (etSearch.getText().length() > 0) {
                ivClear.setVisibility(View.VISIBLE);
                rlFilter.setVisibility(View.GONE);
            } else {
                ivClear.setVisibility(View.INVISIBLE);
                rlFilter.setVisibility(View.VISIBLE);
            }
            rlFilter.setVisibility(View.GONE);
            initCustomerRecyclerView ();
            getcustomerdata();

            setCategorySpinner();
            setBrandSpinner();
            listeners();
        } catch (Exception ex) {
            ex.printStackTrace();

        }
        return view;
    }

    @Override
    public void onResume() {
        try
        {
            super.onResume();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // loadItemMasterData();
                    filteredData();
                }
            }, 1);

            LocalBroadcastManager.getInstance(mContext).registerReceiver(goodReceiver,
                    new IntentFilter("good"));
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }
    @Override
    public void onPause() {
        try{
            LocalBroadcastManager.getInstance(mContext).unregisterReceiver(goodReceiver);
            super.onPause();
            // Unregister since the activity is about to be closed.
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }


    private void getcustomerdata() {
        try{
            itemList.clear();
            StockList.clear();
            StockList = StockTableAdapter.getAllItems();
            int k=StockList.size();
            ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
            int higheruom=1;
            int loweruom=1;
            for (int i = 0; i < StockList.size(); i++) {
                VanGoodStockArrayList model = new VanGoodStockArrayList();
                //StockDataModel model = new StockDataModel();
                if(languageManager.getLang().equals("en")) {
                    model.setItemName(StockList.get(i).getItemName());
                }else {
                    model.setItemName(StockList.get(i).getArabicItemName());
                }
                model.setArabicItemName(StockList.get(i).getArabicItemName());
                model.setItemCode(StockList.get(i).getItemCode());
                model.setEnableorderhold(StockList.get(i).getEnableorderhold());
                model.setEnablesaleshold(StockList.get(i).getEnablesaleshold());
                model.setEnablereturnhold(StockList.get(i).getEnablereturnhold());
                model.setItem_id(StockList.get(i).getItem_id());
                model.setSpec(RouteItemsTableAdapter.getSpecValue(StockList.get(i).getItem_id()));
                model.setWeighingItem(StockList.get(i).getWeighingItem());

                if(StockList.get(i).getWeighingItem().equals("Y")){
                    double stockqty = Double.parseDouble(StockList.get(i).getQuantity());

                    model.setTotalpcs("(" + String.valueOf(stockqty) + " " + RouteItemsSelUOMTableAdapter.getMinUomName(StockList.get(i).getItem_id()) + ")");
                }
                else {
                    int stockqty = Integer.parseInt(StockList.get(i).getQuantity());
      model.setTotalpcs("(" + String.valueOf(stockqty) + " " + RouteItemsSelUOMTableAdapter.getMinUomName(StockList.get(i).getItem_id()) + ")");
                }
                model.setTotalLoadinQty(StockList.get(i).getLoadinqty());
                model.setTotalGrQty(StockList.get(i).getGrqty());
                model.setTotalSlQty(StockList.get(i).getSlqty());
                model.setTotalOffloadQty(StockList.get(i).getOffloadqty());
                model.setTotalAdjQty(StockList.get(i).getAdjqty());
                model.setTotalEndStkQty(StockList.get(i).getEnstk());
                model.setTr_in_qty(StockList.get(i).getTr_in_qty());
                model.setTr_out_qty(StockList.get(i).getTr_out_qty());
                model.setCatId(StockList.get(i).getCatID());
                model.setSubCatId(StockList.get(i).getSubCatID());
                model.setBrandId(StockList.get(i).getBrandID());
                model.setInvExcess(StockList.get(i).getInvExcess());
                model.setInvShort(StockList.get(i).getInvShort());




                itemList.add(model);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            tvTotalitemCount.setText(String.valueOf(itemList.size()));
            vanGoodStockAdapter.notifyDataSetChanged();
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }

    private void cast() {

        btnConfirm = view.findViewById(R.id.btn_confirm_good_stock_fragment);
        tvNoData = view.findViewById(R.id.tv_nodata_vanstock_gs);
        ivSearch = view.findViewById(R.id.iv_search_loadin_details);
        etSearch = view.findViewById(R.id.et_search_loadin_details);
        ivClear = view.findViewById(R.id.iv_clear_loadin_details);
        ivDot = view.findViewById(R.id.iv_greendot_load_in_details);
        ivFilter = view.findViewById(R.id.iv_filter_load_in_details);
        tvTotalitemCount = view.findViewById(R.id.tv_total_count);
        categorySpinner = view.findViewById(R.id.sp_categories);
        subCatSpinner = view.findViewById(R.id.sp_sub_categories);
        ll_cancel = view.findViewById(R.id.ll_cancel);
        rlFilter = view.findViewById(R.id.rl_filtering_section);
        liFilter = view.findViewById(R.id.ll_dropdown);
        brandSpinner = view.findViewById(R.id.sp_brand);

        progressBar = new ProgressBar(getContext());
        new DismissKeyboard(getActivity(), view.findViewById(R.id.rl_good_stock_fragment));

    }

    private void initCustomerRecyclerView() {
        try{
            rvItems = view.findViewById(R.id.rv_items_good_stock_fragment);
            setCustomerLayoutManager();
            vanGoodStockAdapter = new NewVanGoodStockAdapter(mContext, itemList, this);
            rvItems.setAdapter(vanGoodStockAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }


    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        getContext(),
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }


    private void clearData() {
        StockList.clear();
        vanGoodStockAdapter.notifyDataSetChanged();
    }

    private void listeners(){
        try{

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
                    ArrayList<VanGoodStockArrayList> filteredList = filter(editable.toString().toLowerCase());
                    vanGoodStockAdapter.updateList(filteredList);
                    tvTotalitemCount.setText(String.valueOf(filteredList.size()));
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
                    rlFilter.setVisibility(View.VISIBLE);
                }else {
                    filter = "N";
                    liFilter.setVisibility(View.GONE);
                    rlFilter.setVisibility(View.GONE);

                }

            });

            ll_cancel.setOnClickListener(view -> {
                spinnerFilter("0", "0","0");
                categoryList.clear();
                etSearch.setText("");
                subCatList.clear();
                brandList.clear();
                setCategorySpinner();
                setsubCatSpinner();
                setBrandSpinner();
                filter = "N";
                rlFilter.setVisibility(View.GONE);

            });



            if (categorySpinner != null) {
                categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                        setsubCatSpinner();
                        applyFilters();
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {

                    }
                });
            }
            if (subCatSpinner != null) {
                subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                        applyFilters();
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {

                    }
                });
            }

        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }

    private BroadcastReceiver goodReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            if(itemList.size()>0){
                // perform action here.
                Intent goodIntent = new Intent(mContext, PdfCreatorActivity.class);
                goodIntent.putExtra("pkey","0");
                goodIntent.putExtra("custid","0");
                goodIntent.putExtra("pageFlag","vanstockg");
                startActivity(goodIntent);
            }
            else {
                Toast.makeText(mContext,getResources().getString(R.string.There_is_no_item_found),Toast.LENGTH_SHORT).show();
            }

        }
    };

    public ArrayList<VanGoodStockArrayList> filter (String searchKey){
        ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
        if (searchKey == null) searchKey = "";
        searchKey = searchKey.toLowerCase();

        for (int i = 0; i < itemList.size(); i++) {
            VanGoodStockArrayList model = itemList.get(i);
            String itemName = model.getItemName() != null ? model.getItemName().toLowerCase() : "";
            String arabicName = model.getArabicItemName() != null ? model.getArabicItemName().toLowerCase() : "";
            String itemCode = model.getItemCode() != null ? model.getItemCode().toLowerCase() : "";

            if (itemName.contains(searchKey) || arabicName.contains(searchKey) || itemCode.contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void filteredData() {

        if (FilterTableAdapter.getAllFiltersForPage("VanStockGs", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("VanStockGs", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
//                list.clear();
            for (int i = 0; i < itemList.size(); i++) {
                VanGoodStockArrayList model = itemList.get(i);
                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            vanGoodStockAdapter.updateList(list);
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            ivDot.setVisibility(View.VISIBLE);
        }
        else {
            vanGoodStockAdapter.updateList(itemList);
            if(itemList.size() == 0){
                tvNoData.setVisibility(View.VISIBLE);
            }else{
                tvNoData.setVisibility(View.GONE);
            }
            ivDot.setVisibility(View.INVISIBLE);

        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("VanStockGs", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("VanStockGs", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void Popup(VanGoodStockArrayList model) {


        NonBatchItemStockHistoryFragment itemDialog = new NonBatchItemStockHistoryFragment();
        Bundle bundle = new Bundle();
        bundle.putString("ItemId",model.getItem_id());
        bundle.putString("ItemCode",model.getItemCode());
        bundle.putString("ItemName",model.getItemName());
        bundle.putString("Totalpiece",model.getTotalpcs());
        bundle.putString("pageType", "GoodStock");
        itemDialog.setArguments(bundle);
        itemDialog.show(getChildFragmentManager(), "AddItemDetail");



    }

    @Override
    public void PopupBadStk(VanBadStockArrayList model) {

    }

    private void spinnerFilter(String catId, String subCatId, String brandId) {
        ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            VanGoodStockArrayList model = itemList.get(i);
            boolean catMatch = catId.equals("0") || catId.equals(model.getCatId());
            boolean subCatMatch = subCatId.equals("0") || subCatId.equals("") || subCatId.equals(model.getSubCatId());
            boolean brandMatch = brandId.equals("0") || brandId.equals("") || brandId.equals(model.getBrandId());

            if (catMatch && subCatMatch && brandMatch) {
                list.add(model);
            }
        }
        vanGoodStockAdapter.updateList(list);
        tvTotalitemCount.setText(String.valueOf(list.size()));
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if(Integer.parseInt(catId) > 0||Integer.parseInt(brandId)>0) {
            ivDot.setVisibility(View.VISIBLE);
            ll_cancel.setVisibility(View.VISIBLE);
        }
        else {
            ivDot.setVisibility(View.GONE);
            ll_cancel.setVisibility(View.GONE);
        }

        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
    }

    private void setBrandSpinner() {
        try {
            brandList = new ArrayList<>();
            ArrayList<BrandDataModel> bndList = BrandTableAdapter.getAllBrands();
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.Brand));
            brandList.add(dataModel);
            for (int i = 0; i < bndList.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(bndList.get(i).getBrd_id());
                if (languageManager.getLang().equals("en")) {
                    data.setName(bndList.get(i).getBrd_name());
                } else if (languageManager.getLang().equals("ar")) {
                    data.setName(bndList.get(i).getBrd_name_arabic());
                }
                brandList.add(data);
            }

            brandAdapter = new SpinnerAdapter(mContext, brandList);
            brandSpinner.setAdapter(brandAdapter);
            brandSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    applyFilters();
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void applyFilters() {
        String catId = categoryList.get(categorySpinner.getSelectedItemPosition()).getId();
        String subCatId = "0";
        if (subCatSpinner != null && subCatList != null && subCatList.size() > 0) {
            subCatId = subCatList.get(subCatSpinner.getSelectedItemPosition()).getId();
        }
        String brandId = "0";
        if (brandSpinner != null && brandList != null && brandList.size() > 0) {
            brandId = brandList.get(brandSpinner.getSelectedItemPosition()).getId();
        }
        spinnerFilter(catId, subCatId, brandId);
    }

    private void setCategorySpinner() {
        try{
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

            categoryAdapter = new SpinnerAdapter(mContext, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();

        }

    }

    private void setsubCatSpinner() {
        try {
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

            subCatAdapter = new SpinnerAdapter(mContext, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
