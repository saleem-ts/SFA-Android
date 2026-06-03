package com.product.sfa.inventory.vanstock.badstock;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;

import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.FilterActivity;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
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
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;


public class VanBadStockFragment extends FragmentChild {

    private ArrayList<VanBadStockArrayList> itemList = new ArrayList<>();
    private RecyclerView rvItems;

    ImageView ivSearch, ivClear;
    EditText etSearch;
    ImageView ivDot, ivFilter;
    Button btnConfirm;
    TextView tvNoData;
    public ProgressBar progressBar;
    Handler handler = new Handler();
    View view;
    private ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
    LanguageManager languageManager;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;

//    String[] itemName = {"Stork Toffifee 400g","Divella Pasta 500g"};
//    String[] upc = {"10","10"};
//    String[] csBrQty = {"10","10"};
//    String[] pcBrQty = {"0","0"};
//    String[] csOffload = {"-8","-10"};
//    String[] pcOffload = {"0","0"};
//    String[] csAdjQty = {"-1","0"};
//    String[] pcAdjQty = {"0","0"};
//    String[] csBalance = {"1","0"};
//    String[] pcBalance = {"0","0"};

    private VanBadStockAdapter vanBadStockAdapter;
    Context mContext;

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
        view = inflater.inflate(R.layout.fragment_van_bad_stock, container, false);

        cast();
        initCustomerRecyclerView ();
        getcustomerdata();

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
        progressBar.setCancelable(false);
        progressBar.show();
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

    /*
        private void getcustomerdata1() {

            itemList.clear();
            for (int i = 0; i < itemName.length; i++) {
                VanBadStockArrayList model = new VanBadStockArrayList();
                model.setItemName(itemName[i]);
                model.setUpc(upc[i]);
                model.setCsBrQty(csBrQty[i]);
                model.setPcBrQty(pcBrQty[i]);
                model.setCsOffload(csOffload[i]);
                model.setPcOffload(pcOffload[i]);
                model.setCsAdjQty(csAdjQty[i]);
                model.setPcAdjQty(pcAdjQty[i]);
                model.setCsBalance(csBalance[i]);
                model.setPcBalance(pcBalance[i]);
                itemList.add(model);
            }

            vanBadStockAdapter.notifyDataSetChanged();
        }
        */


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
                model.setTotalpcs("(" + String.valueOf(stockqty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(BadStockList.get(i).getItem_id()) + ")");
            }
            else {
                //model.setUpc(BadStockList.get(i).getUpc());
                int stockqty = Integer.parseInt(BadStockList.get(i).getQuantity());

//            higheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(BadStockList.get(i).getItem_id(), stockqty);
//            String HigherUOMname = higheruomlist.get(0).getUomName();
//            higheruom = Integer.parseInt(higheruomlist.get(0).getUpc());
//            int higheruomqty = Integer.parseInt(higheruomlist.get(0).getReminder());
//            loweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(BadStockList.get(i).getItem_id(), stockqty-Integer.parseInt(higheruomlist.get(0).getUsedtotqty()));
//            String LowerUOMname = loweruomlist.get(0).getUomName();
//            loweruom = Integer.parseInt(loweruomlist.get(0).getUpc());
//            int hloweruomqty = Integer.parseInt(loweruomlist.get(0).getUsedtotqty());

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


                model.setTotalpcs("(" + String.valueOf(stockqty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(BadStockList.get(i).getItem_id()) + ")");
            }


            model.setTotalAdjQty("0");

//            model.setCsGrQty(String.valueOf(cQty));
//            model.setPcGrQty(String.valueOf(pQty));
//            model.setCsOffload("0");
//            model.setPcOffload("0");
//            model.setCsAdjQty("0");
//            model.setPcAdjQty("0");
//            model.setCsBalance(String.valueOf(cQty));
//            model.setPcBalance(String.valueOf(pQty));
            model.setCatId(BadStockList.get(i).getCatId());
            model.setSubCatId(BadStockList.get(i).getSubCatId());
            itemList.add(model);
        }
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        vanBadStockAdapter.notifyDataSetChanged();
        setCategorySpinner();
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }


    private void cast() {

        ivSearch = view.findViewById(R.id.iv_search_bad_stock_fragment);
        etSearch = view.findViewById(R.id.et_search_bad_stock_fragment);
        ivClear = view.findViewById(R.id.iv_clear_bad_stock_fragment);
        btnConfirm = view.findViewById(R.id.btn_confirm_bad_stock_fragment);
        ivDot = view.findViewById(R.id.iv_greendot_bad_stock_fragment);
        ivFilter = view.findViewById(R.id.iv_filter_bad_stock_fragment);
        tvNoData = view.findViewById(R.id.tv_nodata_vanstock_bs);
        categorySpinner = view.findViewById(R.id.sp_categories);
        subCatSpinner = view.findViewById(R.id.sp_sub_categories);

        progressBar = new ProgressBar(getContext());

        new DismissKeyboard(getActivity(), view.findViewById(R.id.rl_bad_stock_fragment));
    }

    private void initCustomerRecyclerView() {
        try{
        rvItems = view.findViewById(R.id.rv_items_bad_stock_fragment);
        setCustomerLayoutManager();
        vanBadStockAdapter = new VanBadStockAdapter(mContext, itemList);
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
                vanBadStockAdapter.updateList(filter(editable.toString().toLowerCase()));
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

//        btnConfirm.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(mContext, PdfCreatorActivity.class);
//                intent.putExtra("pkey","0");
//                intent.putExtra("custid","0");
//                intent.putExtra("pageFlag","vanstockb");
//                startActivity(intent);
//            }
//        });

        ivFilter.setOnClickListener(v -> {
            //dl_filter.openDrawer(GravityCompat.END);
            Intent intent = new Intent(mContext, FilterActivity.class);
            intent.putExtra("fromPage","VanStockBs");
            intent.putExtra("customer_id","0");
            intent.putExtra("transaction_id","0");
            startActivity(intent);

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
        for (int i = 0; i < itemList.size(); i++) {
            VanBadStockArrayList model = itemList.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) || model.getArabicItemName().toLowerCase().contains(searchKey) || model.getItemCode().toLowerCase().contains(searchKey)) {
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
            vanBadStockAdapter.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            ivDot.setVisibility(View.VISIBLE);
        }
        else {
            vanBadStockAdapter.updateList(itemList);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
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
    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<VanBadStockArrayList> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            VanBadStockArrayList model = itemList.get(i);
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
        vanBadStockAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
    }
}