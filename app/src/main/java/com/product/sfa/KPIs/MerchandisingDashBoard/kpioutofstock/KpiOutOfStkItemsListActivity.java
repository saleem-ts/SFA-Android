package com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.outofstock.OutOfStockProductDetailArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.InnerLocationsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OuOfStockItemPricingHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockPricingDetailTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemPricingProductDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetOutOfStockGetOutOfStockItemsINTag;

public class KpiOutOfStkItemsListActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    View inventView;
    RelativeLayout rl1,rlButton,rlBack,rlSelected;
    ImageView ivBack,ivClear,ivBrandImg,ivFilter,ivDot;
    TextView tvTitle,tvAccessPoint,tvBrand,tvNoData;
    EditText etSearch;
    private ArrayList<OutOfStockProductDetailArrayList> item_list = new ArrayList<>();
    ArrayList<CustomerItemDataModel> invProductList = new ArrayList<>();
    ArrayList<ItemPricingProductDataModel> list = new ArrayList<>();
    RecyclerView rvItems;
    String[] Item_Name = {"Product Name Line 01 Product Name li Product Name Line 01 Product Name li Product Name Line 01 Product Name li Product Name Line 01 Product Name li ","Small Granite Cheese 500g"};
    String[] Item_Code={"PR72635","PR72635"};
    String[] Place={"india","dubai"};
    private KpiOutOfStkItemsListAdapter productAdapter;
    String customer_id,brandName,accessPoint,brdImg,transactionId,fromPage,brdId,headerId,accessLocationId;
    private LogFile logFile;
    String pKey = "0",headerKey = "0";
    LanguageManager languageManager;
    TextView tvoutofitemcount;
    LinearLayout ivAllYes,ivAllNo,ivDeselectAll,ivShowUnselected;
    ImageView iv_filter,ivAllYesImage,ivAllNoImage,ivDeselectAllImage,ivShowUnselectedImage;
    int Unselected=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FilterTableAdapter.init(this);
        BrandTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        InnerLocationsTableAdapter.init(this);
        OuOfStockItemPricingHeaderTableAdapter.init(this);
        OutOfStockPricingDetailTableAdapter.init(this);
        setContentView(R.layout.activity_kpi_out_of_stk_items_list);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        getItemData();
        listner();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        FilterTableAdapter.clearAllFiltersForPage("OutOfStockPricing");
    }

    @Override
    public void onBackPressed() {

            finish();

    }

    @Override
    protected void onResume() {
        super.onResume();
    }



    private void getHistoryData() {
//        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
//
//        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getAllEndTransaction());
//
//        for (int i = 0; i < customerVisitStatusActivityList.size(); i++) {
//            ArrayList<ItemPricingProductDataModel> itemArrayList = new ArrayList<>();
//            String pKeyNew = OuOfStockItemPricingHeaderTableAdapter.getSingleId(customerVisitStatusActivityList.get(i).getTransactionId(), brandName, customerVisitStatusActivityList.get(i).getCusID(), accessPoint);
//            itemArrayList.addAll(OutOfStockPricingDetailTableAdapter.getAllPricingProductsHistory(pKeyNew));
//            for (int j = 0; j < itemArrayList.size(); j++) {
//                OutOfStockProductDetailArrayList model = new OutOfStockProductDetailArrayList();
//                //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
//                //model.setItm_name(RouteItemsTableAdapter.getSingleItemName(list.get(i).getCld_itm_id()));
//                model.setProduct_Name(itemArrayList.get(j).getPrd_name());
//                model.setP_code(itemArrayList.get(j).getPrd_code());
//                model.setPrdId(itemArrayList.get(j).getPrd_id());
//                model.setCatId(itemArrayList.get(j).getPrd_cat_ID());
//                model.setSubId(itemArrayList.get(j).getPrd_sct_ID());
//                model.setStockType(itemArrayList.get(j).getStock_type());
//
//                item_list.add(model);
//            }
//        }

        ArrayList<ItemPricingProductDataModel> itemArrayList = new ArrayList<>();
        String pKeyNew = OuOfStockItemPricingHeaderTableAdapter.getSingleId(transactionId, brdId, customer_id, accessPoint);
        itemArrayList.addAll(OutOfStockPricingDetailTableAdapter.getAllPricingProductsHistory(pKeyNew));
        for (int j = 0; j < itemArrayList.size(); j++) {
            OutOfStockProductDetailArrayList model = new OutOfStockProductDetailArrayList();
            if(languageManager.getLang().equals("en")) {
                model.setProduct_Name(RouteItemsTableAdapter.getSingleItemName(itemArrayList.get(j).getPrd_id()));
            }else {
                model.setProduct_Name(RouteItemsTableAdapter.getSingleArabicItemName(itemArrayList.get(j).getPrd_id()));
            }
//                model.setProduct_Name(itemArrayList.get(j).getPrd_name());
            model.setP_code(itemArrayList.get(j).getPrd_code());
            model.setPrdId(itemArrayList.get(j).getPrd_id());
            model.setCatId(itemArrayList.get(j).getPrd_cat_ID());
            model.setSubId(itemArrayList.get(j).getPrd_sct_ID());
            model.setStockType(itemArrayList.get(j).getStock_type());

            item_list.add(model);
        }
        productAdapter.notifyDataSetChanged();
//        tvoutofitemcount.setText(" " + item_list.size() + " " + getResources().getString(R.string.out_of) + " " +item_list.size() + " " + getResources().getString(R.string.items_selected));
        tvoutofitemcount.setVisibility(View.INVISIBLE);
    }

    private void getHistoryDataForAhHome() {

        ArrayList<ItemPricingProductDataModel> itemArrayList = new ArrayList<>();
        String pKeyNew = OuOfStockItemPricingHeaderTableAdapter.getSingleIdForAhHome( brdId, accessPoint);
        itemArrayList.addAll(OutOfStockPricingDetailTableAdapter.getAllPricingProductsHistory(pKeyNew));
        for (int j = 0; j < itemArrayList.size(); j++) {
            OutOfStockProductDetailArrayList model = new OutOfStockProductDetailArrayList();
            if(languageManager.getLang().equals("en")) {
                model.setProduct_Name(RouteItemsTableAdapter.getSingleItemName(itemArrayList.get(j).getPrd_id()));
            }else {
                model.setProduct_Name(RouteItemsTableAdapter.getSingleArabicItemName(itemArrayList.get(j).getPrd_id()));
            }
//                model.setProduct_Name(itemArrayList.get(j).getPrd_name());
            model.setP_code(itemArrayList.get(j).getPrd_code());
            model.setPrdId(itemArrayList.get(j).getPrd_id());
            model.setCatId(itemArrayList.get(j).getPrd_cat_ID());
            model.setSubId(itemArrayList.get(j).getPrd_sct_ID());
            model.setStockType(itemArrayList.get(j).getStock_type());

            item_list.add(model);
        }
        productAdapter.notifyDataSetChanged();
//        tvoutofitemcount.setText(" " + item_list.size() + " " + getResources().getString(R.string.out_of) + " " +item_list.size() + " " + getResources().getString(R.string.items_selected));
        tvoutofitemcount.setVisibility(View.INVISIBLE);
    }

    private void getNewItems() {
        item_list.clear();
        ArrayList<ItemPricingProductDataModel> list = new ArrayList<>();
        Log.d("pkey",pKey);
        list = OutOfStockPricingDetailTableAdapter.getAllPricingProducts(pKey);
        for (int i = 0; i < list.size(); i++) {
            OutOfStockProductDetailArrayList model = new OutOfStockProductDetailArrayList();
            //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
            //model.setItm_name(RouteItemsTableAdapter.getSingleItemName(list.get(i).getCld_itm_id()));
            model.setProduct_Name(list.get(i).getPrd_name());
            model.setP_code(list.get(i).getPrd_code());
            model.setPrdId(list.get(i).getPrd_id());
            model.setCatId(list.get(i).getPrd_cat_ID());
            model.setSubId(list.get(i).getPrd_sct_ID());
            model.setStockType(list.get(i).getStock_type());

            item_list.add(model);
        }
        String brandId;
        if(languageManager.getLang().equals("en")) {
            brandId = BrandTableAdapter.getBrandIDFromName(brandName);
        }else {
            brandId = BrandTableAdapter.getBrandIDFromNameArabic(brandName);
        }
        invProductList = RouteItemsTableAdapter.getAllCustomerProductsPricing(customer_id,brdId);
        for(int i=0;i< invProductList.size();i++)
        {
            if (!checkIdExits(invProductList.get(i).getPrd_id())) {
                OutOfStockProductDetailArrayList model = new OutOfStockProductDetailArrayList();
                if(languageManager.getLang().equals("en")) {
                    model.setProduct_Name(invProductList.get(i).getItm_name());
                }
                else {
                    model.setProduct_Name(invProductList.get(i).getItm_name_arabic());
                }
                model.setP_code(invProductList.get(i).getPrd_code());
                model.setPrdId(invProductList.get(i).getPrd_id());
                model.setCatId(invProductList.get(i).getCatID());
                model.setSubId(invProductList.get(i).getSubCatID());
                model.setStockType(" ");
                item_list.add(model); //saving data into arraylist
            }
        }
        productAdapter.notifyDataSetChanged();
        tvoutofitemcount.setText(""+item_list.size()+ " out of " +item_list.size()+" items selected");
    }


    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            brandName = getIntent().getStringExtra("brandName");
            accessPoint = getIntent().getStringExtra("AccessPoint");
            brdImg = getIntent().getStringExtra("brdImg");
            transactionId = getIntent().getStringExtra("transaction_id");
            headerKey = getIntent().getStringExtra("pKey");
            fromPage = getIntent().getStringExtra("fromPage");
            brdId = getIntent().getStringExtra("brdId");
            headerId = getIntent().getStringExtra("headerId");
            accessLocationId = getIntent().getStringExtra("accessLocationId");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        brandName = savedInstanceState.getString("brandName");
        accessPoint = savedInstanceState.getString("AccessPoint");
        brdImg= savedInstanceState.getString("brdImg");
        transactionId= savedInstanceState.getString("transaction_id");
        headerKey= savedInstanceState.getString("pKey");
        fromPage= savedInstanceState.getString("fromPage");
        brdId= savedInstanceState.getString("brdId");
        headerId= savedInstanceState.getString("headerId");
        accessLocationId= savedInstanceState.getString("accessLocationId");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("brandName", brandName);
        outState.putString("AccessPoint", accessPoint);
        outState.putString("brdImg", brdImg);
        outState.putString("transaction_id", transactionId);
        outState.putString("pKey", headerKey);
        outState.putString("fromPage", fromPage);
        outState.putString("brdId", brdId);
        outState.putString("headerId", headerId);
        outState.putString("accessLocationId", accessLocationId);

    }
    private void cast(){
        inventView =findViewById(R.id.bar_outofstock_top);
        rl1=inventView.findViewById(R.id.rl_title);
        tvTitle=inventView.findViewById(R.id.tv_activity_title);
        tvAccessPoint=findViewById(R.id.tv_AccessPoint_Out);
        tvBrand=findViewById(R.id.tv_brand_out);
        ivBack=inventView.findViewById(R.id.iv_back);
        rlBack=inventView.findViewById(R.id.rl_back);
        rlButton=findViewById(R.id.rl_button);
        ivBrandImg=findViewById(R.id.iv_brand_img);
        ivFilter=findViewById(R.id.iv_filter_outOfStock);
        ivDot=findViewById(R.id.iv_greendot_outOfStock);
        tvNoData = findViewById(R.id.tv_nodata_OOS_detail);
        etSearch = findViewById(R.id.et_search_Out_stock);
        ivClear = findViewById(R.id.iv_clear_out_stock);
        tvoutofitemcount = findViewById(R.id.tv_out_of_stock_count);
        ivAllYes = findViewById(R.id.ll_out_stock_yes);
        ivAllYesImage = findViewById(R.id.iv_radio_yes_out_stock);
        ivAllNo = findViewById(R.id.ll_out_stock_no);
        ivAllNoImage = findViewById(R.id.iv_radio_no_out_stock);
        ivDeselectAll = findViewById(R.id.ll_deselect_out_stock);
        //ivDeselectAllImage = findViewById(R.id.iv_deselect_item_available);
        ivShowUnselected = findViewById(R.id.ll_show_unselected_out_stock);
        ivShowUnselectedImage = findViewById(R.id.iv_show_unselected_out_stock);
        rlSelected = findViewById(R.id.rl_selected_out_of_stock);
        if (logFile == null)
            logFile = new LogFile(this);
//        etSearch=findViewById(R.id.et_search);
//        ivClear=findViewById(R.id.iv_clear);

        languageManager = new LanguageManager(this);
    }
    private Boolean checkIdExits(String id) {
        for (int i = 0; i < item_list.size(); i++) {
            if (item_list.get(i).getPrdId().equals(id)) {
                return true;
            }
        }
        return false;
    }
    private void initValuesToViews(){
            tvTitle.setText(getResources().getString(R.string.KPI_Out_Of_Stock));
            rlSelected.setVisibility(View.GONE);
        tvAccessPoint.setText(accessPoint);
        tvBrand.setText(brandName);
//        Picasso.get().load(brdImg).into(ivBrandImg);

        if(!brdImg.equals("")) {
            Picasso.get().load(brdImg).into(ivBrandImg);
        }else {
            ivBrandImg.setImageDrawable(getResources().getDrawable(R.drawable.image,null) );

        }

    }
    private void listner(){
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                    finish();
            }
        });
        rlButton.setOnClickListener(v -> {
            int type = 0;
            for (int i = 0; i < item_list.size(); i++) {
                if (!((item_list.get(i).getStockType().equals("In")) || (item_list.get(i).getStockType().equals("Out")))) {
                    type = 1;
                    break;
                }
            }
            String locationFlag;
            if(languageManager.getLang().equals("en")) {
                locationFlag = InnerLocationsTableAdapter.getMandatoryFlag(accessPoint);
            }
            else {
                locationFlag = InnerLocationsTableAdapter.getMandatoryFlagForArabic(accessPoint);
            }
            if(locationFlag.equals("")){
                locationFlag = "N";
            }
            if(type==1 && locationFlag.equals("Y"))
            {
                showAlertDialog("", getResources().getString(R.string.You_have_not_checked_all_items), getResources().getString(R.string.ok), "", "");
            }
            else {
                if(isRadioChecked()){
                    showAlertDialog("", getResources().getString(R.string.do_u_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
                }
                else {
                    showAlertDialog("", getResources().getString(R.string.You_have_not_checked_a_single_item), getResources().getString(R.string.ok), "", "");
                }
//                showAlertDialog("", "Do you wish to continue?", "Yes", "No", "proceed");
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
                productAdapter.updateList(filter(editable.toString().toLowerCase()));
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    productAdapter.updateList(item_list);
                }

            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        ivFilter.setOnClickListener(v -> {
            Intent intent = new Intent(this, FilterActivity.class);
            intent.putExtra("fromPage","OutOfStockPricing");
            intent.putExtra("customer_id",customer_id);
            intent.putExtra("transaction_id",transactionId);
            startActivity(intent);
        });
        ivAllYes.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {

                ivShowUnselectedImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                Unselected=0;

                for(int i=0;i<item_list.size();i++)
                {
                    item_list.get(i).setStockType("In");
                }
                productAdapter.updateList(item_list);
                ivAllYesImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.selected_radio, null));
                ivAllNoImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unselected_radio, null));
                tvoutofitemcount.setText(" " + item_list.size() + " " +  getResources().getString(R.string.out_of) + " " + item_list.size() + " "+  getResources().getString(R.string.items_selected));
            }
        });
        ivAllNo.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {

                ivShowUnselectedImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                Unselected=0;

                for(int i=0;i<item_list.size();i++)
                {
                    item_list.get(i).setStockType("Out");
                }
                productAdapter.updateList(item_list);
                ivAllNoImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.selected_radio, null));
                ivAllYesImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unselected_radio, null));
                tvoutofitemcount.setText(""+item_list.size()+ " " +  getResources().getString(R.string.out_of) + " " + item_list.size() + " " +  getResources().getString(R.string.items_selected));
            }
        });
        ivDeselectAll.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {

                ivShowUnselectedImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                Unselected=0;
                for(int i=0;i<item_list.size();i++)
                {
                    item_list.get(i).setStockType("0");
                }
                productAdapter.updateList(item_list);
                ivAllNoImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unselected_radio, null));
                ivAllYesImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unselected_radio, null));
                tvoutofitemcount.setText(getResources().getString(R.string.zero_out_of)  + " " + item_list.size() + " " +  getResources().getString(R.string.items_selected));
            }
        });
        ivShowUnselected.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {

                if(Unselected==0) {
                    ivShowUnselectedImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
                    Unselected=1;
                    int count=0;
                    ArrayList<OutOfStockProductDetailArrayList> list = new ArrayList<>();
                    for (int i = 0; i < item_list.size(); i++) {
                        OutOfStockProductDetailArrayList model = item_list.get(i);
                        if(!model.getStockType().equals("In") &&  !model.getStockType().equals("Out") ){
                            list.add(model);

                        }
                        else
                        {
                            count=count+1;
                        }
                    }
                    productAdapter.updateList(list);
                    tvoutofitemcount.setText(" " + count + " " + getResources().getString(R.string.out_of)  + " " + item_list.size() + " " + getResources().getString(R.string.items_selected));
                }
                else
                {
                    ivShowUnselectedImage.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                    Unselected=0;
                    int count=0;
                    for (int i = 0; i < item_list.size(); i++) {
                        OutOfStockProductDetailArrayList model = item_list.get(i);
                        if(model.getStockType().equals("In") ||  model.getStockType().equals("Out") ){
                            count=count+1;
                        }
                    }
                    productAdapter.updateList(item_list);
                    tvoutofitemcount.setText(" "+ count + getResources().getString(R.string.out_of)  + " " + item_list.size() + " " + getResources().getString(R.string.items_selected));
                }



            }
        });
    }
    public Boolean isRadioChecked() {
        for (int i = 0; i < item_list.size(); i++) {
            if (((item_list.get(i).getStockType().equals("In")) || (item_list.get(i).getStockType().equals("Out")))) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<OutOfStockProductDetailArrayList> filter(String searchKey) {
        ArrayList<OutOfStockProductDetailArrayList> list1 = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            OutOfStockProductDetailArrayList model = item_list.get(i);
            if (model.getProduct_Name().toLowerCase().contains(searchKey) || model.getP_code().toLowerCase().contains(searchKey)) {
                list1.add(model);
            }
        }
        return list1;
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

//    private void getItemData() {
//        String brandId;
//        if(languageManager.getLang().equals("en")) {
//            brandId = BrandTableAdapter.getBrandIDFromName(brandName);
//        }else {
//            brandId = BrandTableAdapter.getBrandIDFromNameArabic(brandName);
//        }
//        invProductList.clear();
//
//        invProductList = RouteItemsTableAdapter.getAllCustomerProductsPricing(customer_id,brdId);
//        for(int i=0;i< invProductList.size();i++)
//        {
//            OutOfStockProductDetailArrayList model = new OutOfStockProductDetailArrayList();
//            if(languageManager.getLang().equals("en")) {
//                model.setProduct_Name(invProductList.get(i).getItm_name());
//            }
//            else {
//                model.setProduct_Name(invProductList.get(i).getItm_name_arabic());
//            }
//            model.setP_code(invProductList.get(i).getPrd_code());
//            model.setPrdId(invProductList.get(i).getPrd_id());
//            model.setCatId(invProductList.get(i).getCatID());
//            model.setSubId(invProductList.get(i).getSubCatID());
//            model.setStockType(" ");
//            item_list.add(model); //saving data into arraylist
//
//        }
//        productAdapter.notifyDataSetChanged(); //notify to the adapater
//    }

    private void getItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetOutOfStockGetOutOfStockItemsINPHP)
                    .setTag(GetOutOfStockGetOutOfStockItemsINTag)
                    .setListener(this)
                    .setKeys(Constants.GetOutOfStockGetOutOfStockItemsINKeys)
                    .setValues(new String[]{headerId,accessLocationId})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }

    private void initItemsRecylerView() {
        rvItems= findViewById(R.id.rv_out_of_stock);
        setCustomerLayoutManager();
        productAdapter= new KpiOutOfStkItemsListAdapter( this, item_list,fromPage);
        rvItems.setAdapter( productAdapter);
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


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("proceed")) {
        }else if (String.valueOf(tag).equals("back")) {
            finish();
        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetOutOfStockGetOutOfStockItemsINTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    item_list.clear();
//                    tvCount.setText("0");
//                    tvNodata.setVisibility(View.VISIBLE);
                    productAdapter.notifyDataSetChanged();
                } else {
//                    tvCount.setVisibility(View.VISIBLE);
//                    tvNodata.setVisibility(View.GONE);
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetOutOfStockGetOutOfStockItemsINJson, Constants.JSON_ARRAY_RESULT);
                    item_list.clear();

                    for (int i = 0; i < res.length; i++) {
                        OutOfStockProductDetailArrayList model = new OutOfStockProductDetailArrayList();
                        model.setPrdId(res[i][0]);
                        model.setP_code(res[i][1]);
                        model.setProduct_Name(res[i][2]);
                        model.setStockType(res[i][3]);
                        item_list.add(model);
                    }

//                    ArrayList<DisputeDataModel> todayData = filterDate(tvDate.getText().toString());

//                    item_Adapter.updateList(todayData);
                    productAdapter.notifyDataSetChanged();
//                    tvAccessCount.setText(String.valueOf(item_list.size()));

//                    tvCount.setText(String.valueOf(item_list.size()));

                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case GetOutOfStockGetOutOfStockItemsINTag: {

                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
            }
        }
    }
}