package com.product.sfa.inventory.vanstock.Vanstocknew.badstock;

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
import com.product.sfa.inventory.vanstock.Vanstocknew.goodstock.NewVanGoodStockAdapter;
import com.product.sfa.inventory.vanstock.Vanstocknew.stockhistory.BadNonBatchItemStockHistoryFragment;
import com.product.sfa.inventory.vanstock.Vanstocknew.stockhistory.NonBatchItemStockHistoryFragment;
import com.product.sfa.inventory.vanstock.badstock.VanBadStockAdapter;
import com.product.sfa.inventory.vanstock.badstock.VanBadStockArrayList;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockListener;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.multilanguage.FragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

public class NewVanBadStockFragment extends FragmentChild implements VanGoodStockListener{

    private ArrayList<VanBadStockArrayList> itemList = new ArrayList<>();
    private RecyclerView rvItems;

    ImageView ivSearch, ivClear;
    EditText etSearch;
    ImageView ivDot, ivFilter;
    Button btnConfirm;
    TextView tvNoData,tvTotalitemCount;
    public ProgressBar progressBar;
    Handler handler = new Handler();
    View view;
    private ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
    LanguageManager languageManager;
    private Spinner categorySpinner, subCatSpinner, brandSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter, brandAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    private ArrayList<SpinnerDataModel> brandList;



    private NewVanBadStockAdapter vanBadStockAdapter;
    Context mContext;
    RelativeLayout rlFilter,rlClear;
    LinearLayout ll_cancel,liFilter;
    String filter = "N";

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(mContext);

    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try{
            BadStockTableAdapter.init(mContext);
            RouteItemsTableAdapter.init(mContext);
            InvoiceDetailTableAdapter.init(mContext);
            LoadDetailsTableAdapter.init(mContext);
            FilterTableAdapter.init(mContext);
            CategoryTableAdapter.init(mContext);
            SubCategoryTableAdapter.init(mContext);
            BrandTableAdapter.init(mContext);
            view = inflater.inflate(R.layout.fragment_van_bad_stock_new, container, false);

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
        try{
            super.onResume();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // loadItemMasterData();
                    filteredData();
                }
            }, 1);

            LocalBroadcastManager.getInstance(mContext).registerReceiver(badReceiver,
                    new IntentFilter("bad"));
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }

    @Override
    public void onPause() {
        try{
            LocalBroadcastManager.getInstance(mContext).unregisterReceiver(badReceiver);
            super.onPause();
            // Unregister since the activity is about to be closed.
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }



    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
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
        String[] returnArray = {"0", "0", "0","0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0 ) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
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

    private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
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

    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0 ) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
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
    }

    private void getcustomerdata() {
        try{
            itemList.clear();
            BadStockList.clear();
            BadStockList = BadStockTableAdapter.getAllItems();
            int k=BadStockList.size();
            ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
            int higheruom=1;
            int loweruom=1;
            for (int i = 0; i < BadStockList.size(); i++) {
                VanBadStockArrayList model = new VanBadStockArrayList();
                //StockDataModel model = new StockDataModel();
                //model.setItemName(StockList.get(i).getItem_id());
                if(languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(BadStockList.get(i).getItem_id()));
                }else {
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName( BadStockList.get(i).getItem_id()));}
                model.setArabicItemName(RouteItemsTableAdapter.getSingleArabicItemName( BadStockList.get(i).getItem_id()));
                model.setItemCode(BadStockList.get(i).getItem_code());
                model.setEnableorderhold(BadStockList.get(i).getEnableorderhold());
                model.setEnablesaleshold(BadStockList.get(i).getEnablesaleshold());
                model.setEnablereturnhold(BadStockList.get(i).getEnablereturnhold());
                model.setItem_id(BadStockList.get(i).getItem_id());
                model.setWeighingItem(BadStockList.get(i).getWeighingItem());
                model.setSpec(RouteItemsTableAdapter.getSpecValue(BadStockList.get(i).getItem_id()));


                if(BadStockList.get(i).getWeighingItem().equals("Y")){
                    double stockqty = Double.parseDouble(BadStockList.get(i).getQuantity());

                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(BadStockList.get(i).getItem_id()));

                    String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(BadStockList.get(i).getQuantity()));
                    double higheruomqty = Double.parseDouble(returnArrayH[1]);
                    String HigherUOMname = returnArrayH[3];
                    int HUOMid = Integer.parseInt(returnArrayH[0]);


                    String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                    double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                    String LowerUOMname = returnArrayL[3];
                    int LUOMid = Integer.parseInt(returnArrayL[0]);


                    model.setHuomQty(String.valueOf(higheruomqty));
                    model.setLuomQty(String.valueOf(hloweruomqty));
                    model.setHuomid(String.valueOf(HUOMid));
                    model.setLuomid(String.valueOf(LUOMid));
                    model.setHuomname(HigherUOMname);
                    model.setLuomname(LowerUOMname);
                    model.setTotalpcs("(" + String.valueOf(stockqty) + " " + RouteItemsSelUOMTableAdapter.getMinUomName(BadStockList.get(i).getItem_id()) + ")");
                }
                else {
                    //model.setUpc(BadStockList.get(i).getUpc());
                    int stockqty = Integer.parseInt(BadStockList.get(i).getQuantity());


                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(BadStockList.get(i).getItem_id()));

                    String[] returnArrayH = getQtyDistribution(uomList, BadStockList.get(i).getQuantity());
                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
                    String HigherUOMname = returnArrayH[3];
                    int HigherUomid = Integer.parseInt(returnArrayH[0]);

                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                    String LowerUOMname = returnArrayL[3];
                    int loweruomid = Integer.parseInt(returnArrayL[0]);


                    model.setHuomQty(String.valueOf(higheruomqty));
                    model.setLuomQty(String.valueOf(hloweruomqty));
                    model.setHuomname(HigherUOMname);
                    model.setLuomname(LowerUOMname);
                    model.setHuomid(String.valueOf(HigherUomid));
                    model.setLuomid(String.valueOf(loweruomid));


                    model.setTotalpcs("(" + String.valueOf(stockqty) + " " + RouteItemsSelUOMTableAdapter.getMinUomName(BadStockList.get(i).getItem_id()) + ")");
                }


                model.setTotalAdjQty("0");

                model.setCatId(BadStockList.get(i).getCatId());
                model.setSubCatId(BadStockList.get(i).getSubCatId());
                model.setBrandId(BadStockList.get(i).getBrandId());
                itemList.add(model);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            tvTotalitemCount.setText(String.valueOf(itemList.size()));
            vanBadStockAdapter.notifyDataSetChanged();
            if (categorySpinner != null) {
            setCategorySpinner();
        }
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }


    private void cast() {

        ivSearch = view.findViewById(R.id.iv_search_loadin_details);
        etSearch = view.findViewById(R.id.et_search_loadin_details);
        ivClear = view.findViewById(R.id.iv_clear_loadin_details);
        ivDot = view.findViewById(R.id.iv_greendot_load_in_details);
        ivFilter = view.findViewById(R.id.iv_filter_load_in_details);
        tvNoData = view.findViewById(R.id.tv_nodata_vanstock_gs);
        tvTotalitemCount = view.findViewById(R.id.tv_total_count);
        categorySpinner = view.findViewById(R.id.sp_categories);
        subCatSpinner = view.findViewById(R.id.sp_sub_categories);
        ll_cancel = view.findViewById(R.id.ll_cancel);
        rlFilter = view.findViewById(R.id.rl_filtering_section);
        liFilter = view.findViewById(R.id.ll_dropdown);
        brandSpinner = view.findViewById(R.id.sp_brand);

        progressBar = new ProgressBar(getContext());

        new DismissKeyboard(getActivity(), view.findViewById(R.id.rl_bad_stock_fragment));
    }

    private void initCustomerRecyclerView() {
        try{
            rvItems = view.findViewById(R.id.rv_items_bad_stock_fragment);
            setCustomerLayoutManager();
            vanBadStockAdapter = new NewVanBadStockAdapter(mContext, itemList, this);
            rvItems.setAdapter(vanBadStockAdapter);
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
        itemList.clear();
        vanBadStockAdapter.notifyDataSetChanged();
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
                    ArrayList<VanBadStockArrayList> filteredList = filter(editable.toString().toLowerCase());
                    vanBadStockAdapter.updateList(filteredList);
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
    private BroadcastReceiver badReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            // perform action here.
            if(itemList.size()>0){
                Intent badIntent = new Intent(mContext, PdfCreatorActivity.class);
                badIntent.putExtra("pkey","0");
                badIntent.putExtra("custid","0");
                badIntent.putExtra("pageFlag","vanstockb");
                startActivity(badIntent);
            }
            else {
                Toast.makeText(mContext,getResources().getString(R.string.There_is_no_item_found),Toast.LENGTH_SHORT).show();
            }

        }
    };

    public ArrayList<VanBadStockArrayList> filter (String searchKey){
        ArrayList<VanBadStockArrayList> list = new ArrayList<>();
        if (searchKey == null) searchKey = "";
        searchKey = searchKey.toLowerCase();

        for (int i = 0; i < itemList.size(); i++) {
            VanBadStockArrayList model = itemList.get(i);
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

        if (FilterTableAdapter.getAllFiltersForPage("VanStockBs", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("VanStockBs", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<VanBadStockArrayList> list = new ArrayList<>();
//                list.clear();
            for (int i = 0; i < itemList.size(); i++) {
                VanBadStockArrayList model = itemList.get(i);
                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            tvTotalitemCount.setText(String.valueOf(list.size()));
            vanBadStockAdapter.updateList(list);
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            ivDot.setVisibility(View.VISIBLE);
        }
        else {
            vanBadStockAdapter.updateList(itemList);
            if(itemList.size() == 0){
                tvNoData.setVisibility(View.VISIBLE);
            }else{
                tvNoData.setVisibility(View.GONE);
            }
            ivDot.setVisibility(View.INVISIBLE);

        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("VanStockBs", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("VanStockBs", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }
    private void spinnerFilter(String catId, String subCatId, String brandId) {
        ArrayList<VanBadStockArrayList> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            VanBadStockArrayList model = itemList.get(i);
            boolean catMatch = catId.equals("0") || catId.equals(model.getCatId());
            boolean subCatMatch = subCatId.equals("0") || subCatId.equals("") || subCatId.equals(model.getSubCatId());
            boolean brandMatch = brandId.equals("0") || brandId.equals("") || brandId.equals(model.getBrandId());

            if (catMatch && subCatMatch && brandMatch) {
                list.add(model);
            }
        }
        vanBadStockAdapter.updateList(list);
        tvTotalitemCount.setText(String.valueOf(list.size()));
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if(Integer.parseInt(catId) > 0||Integer.parseInt(brandId) > 0) {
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

    @Override
    public void Popup(VanGoodStockArrayList model) {

    }

    @Override
    public void PopupBadStk(VanBadStockArrayList model) {
        BadNonBatchItemStockHistoryFragment itemDialog = new BadNonBatchItemStockHistoryFragment();
        Bundle bundle = new Bundle();
        bundle.putString("ItemId", model.getItem_id());
        bundle.putString("ItemCode", model.getItemCode());
        bundle.putString("ItemName", model.getItemName());
        bundle.putString("Totalpiece", model.getTotalpcs());
        bundle.putString("pageType", "BadStock");
        itemDialog.setArguments(bundle);
        itemDialog.show(getChildFragmentManager(), "AddItemDetail");
    }
}
