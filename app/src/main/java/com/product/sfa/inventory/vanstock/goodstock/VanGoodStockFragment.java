package com.product.sfa.inventory.vanstock.goodstock;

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
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;

import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;

import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;


public class VanGoodStockFragment extends FragmentChild  {

    private ArrayList<VanGoodStockArrayList> itemList = new ArrayList<>();
    private ArrayList<StockDataModel> StockList = new ArrayList<>();
    private RecyclerView rvItems;

    ImageView ivSearch, ivClear;
    EditText etSearch;
    ImageView ivDot, ivFilter;
    Button btnConfirm;
    TextView tvActivityTitle,tvNoData;
    View view;
    public ProgressBar progressBar;
    Handler handler = new Handler();
    LanguageManager languageManager;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;

    private VanGoodStockAdapter vanGoodStockAdapter;
    Context mContext;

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
        RouteItemsSelUOMTableAdapter.init(mContext);
        view = inflater.inflate(R.layout.fragment_van_good_stock, container, false);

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
        try
        {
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
    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0 ) {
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
            //model.setArabicItemName(StockList.get(i).getArabicItemName());
            //model.setItemName(RouteItemsTableAdapter.getSingleItemName( StockList.get(i).getItem_id()));
            //model.setUpc(StockList.get(i).getUpc());
            if(StockList.get(i).getWeighingItem().equals("Y")){
                double stockqty = Double.parseDouble(StockList.get(i).getQuantity());

                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(StockList.get(i).getItem_id()));

                String[] returnArrayH = getQtyDistributionDb(uomList, StockList.get(i).getQuantity());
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
                model.setTotalpcs("(" + String.valueOf(stockqty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(StockList.get(i).getItem_id()) + ")");
            }
            else {
                int stockqty = Integer.parseInt(StockList.get(i).getQuantity());

                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(StockList.get(i).getItem_id()));

                String[] returnArrayH = getQtyDistribution(uomList, StockList.get(i).getQuantity());
                int higheruomqty = Integer.parseInt(returnArrayH[1]);
                String HigherUOMname = returnArrayH[3];
                int HUOMid = Integer.parseInt(returnArrayH[0]);


                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                String LowerUOMname = returnArrayL[3];
                int LUOMid = Integer.parseInt(returnArrayL[0]);


                model.setHuomQty(String.valueOf(higheruomqty));
                model.setLuomQty(String.valueOf(hloweruomqty));
                model.setHuomid(String.valueOf(HUOMid));
                model.setLuomid(String.valueOf(LUOMid));
                model.setHuomname(HigherUOMname);
                model.setLuomname(LowerUOMname);
                model.setTotalpcs("(" + String.valueOf(stockqty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(StockList.get(i).getItem_id()) + ")");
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
            model.setInvExcess(StockList.get(i).getInvExcess());
            model.setInvShort(StockList.get(i).getInvShort());



            /*

            int LicQty=0;
            int LipQty=0;
            int upc=1;//Integer.parseInt( StockList.get(i).getUpc());
                int LiQty=Integer.parseInt( StockList.get(i).getLoadinqty());
                LicQty=LiQty/upc;
                 LipQty=LiQty%upc;

            int SQty= Integer.parseInt(StockList.get(i).getQuantity());
            int cQty= SQty/upc;
            int pQty= SQty%upc;
            model.setCsLiQty(String.valueOf(LicQty));
            model.setPcLiQty(String.valueOf(LipQty));
            int GrQty=Integer.parseInt(StockList.get(i).getGrqty());
            int cGrQty=GrQty/upc;
            int pGrQty=GrQty%upc;
            model.setCsGrQty(String.valueOf(cGrQty));
            model.setPcGrQty(String.valueOf(pGrQty));
            int SalesQty=Integer.parseInt(StockList.get(i).getSlqty());
            int cSalesQty=SalesQty/upc;
            int pSalesQty=SalesQty%upc;
            model.setCsSaleQty(String.valueOf(cSalesQty));
            model.setPcSaleQty(String.valueOf(pSalesQty));
            int OffloadQty=Integer.parseInt(StockList.get(i).getOffloadqty());
            int cOffloadQty=OffloadQty/upc;
            int pOffloadQty=OffloadQty%upc;
            int AdjQty=Integer.parseInt(StockList.get(i).getAdjqty());
            int cAdjQty=AdjQty/upc;
            int pAdjQty=AdjQty%upc;
            int EndStk=Integer.parseInt(StockList.get(i).getEnstk());
            int cEndStk=EndStk/upc;
            int pEndStk=EndStk%upc;
            model.setCsOffload(String.valueOf(cOffloadQty));
            model.setPcOffload(String.valueOf(pOffloadQty));
            model.setCsEndStock(String.valueOf(cEndStk));
            model.setPcEndStock(String.valueOf(pEndStk));
            model.setCsAdjQty(String.valueOf(cAdjQty));
            model.setPcAdjQty(String.valueOf(pAdjQty));
            model.setCsBalance(String.valueOf(cQty));
            model.setPcBalance(String.valueOf(pQty));
            model.setCatId(StockList.get(i).getCatID());
            model.setSubCatId(StockList.get(i).getSubCatID());

             */
            itemList.add(model);
        }
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        vanGoodStockAdapter.notifyDataSetChanged();
        setCategorySpinner();
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }

    private void cast() {

        ivSearch = view.findViewById(R.id.iv_search_good_stock_fragment);
        etSearch = view.findViewById(R.id.et_search_good_stock_fragment);
        ivClear = view.findViewById(R.id.iv_clear_good_stock_fragment);
        btnConfirm = view.findViewById(R.id.btn_confirm_good_stock_fragment);
        ivDot = view.findViewById(R.id.iv_greendot_good_stock_fragment);
        ivFilter = view.findViewById(R.id.iv_filter_good_stock_fragment);
        tvNoData = view.findViewById(R.id.tv_nodata_vanstock_gs);
        categorySpinner = view.findViewById(R.id.sp_categories);
        subCatSpinner = view.findViewById(R.id.sp_sub_categories);
        progressBar = new ProgressBar(getContext());
        new DismissKeyboard(getActivity(), view.findViewById(R.id.rl_good_stock_fragment));

    }

    private void initCustomerRecyclerView() {
        try{
        rvItems = view.findViewById(R.id.rv_items_good_stock_fragment);
        setCustomerLayoutManager();
        vanGoodStockAdapter = new VanGoodStockAdapter(mContext, itemList);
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
                vanGoodStockAdapter.updateList(filter(editable.toString().toLowerCase()));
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
//                intent.putExtra("pageFlag","vanstockg");
//                startActivity(intent);
//            }
//        });
        ivFilter.setOnClickListener(v -> {
            //dl_filter.openDrawer(GravityCompat.END);
            Intent intent = new Intent(mContext, FilterActivity.class);
            intent.putExtra("fromPage","VanStockGs");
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
        for (int i = 0; i < itemList.size(); i++) {
            VanGoodStockArrayList model = itemList.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) ||  model.getArabicItemName().toLowerCase().contains(searchKey) || model.getItemCode().toLowerCase().contains(searchKey)) {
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
            vanGoodStockAdapter.updateList(itemList);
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

//    @Override
//    public void Popup(VanGoodStockArrayList model) {
//        VanGoodStockDetailFragment dialog = new VanGoodStockDetailFragment();
//        Bundle bundle = new Bundle();
//        //bundle.putSerializable("model", model);
//        //bundle.putString("transID", transaction_id);
//        dialog.setArguments(bundle);
//        dialog.show(getChildFragmentManager(), "AddItemDetail");
//    }

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            VanGoodStockArrayList model = itemList.get(i);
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
        vanGoodStockAdapter.updateList(list);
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