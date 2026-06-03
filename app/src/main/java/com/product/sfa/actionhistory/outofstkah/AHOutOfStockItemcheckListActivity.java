package com.product.sfa.actionhistory.outofstkah;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.outofstock.OutOfStockProductDetailArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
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

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GETAHOOSLOCATIONITEMSTag;
import static com.product.sfa.utils.volley.Constants.GetOutOfStockGetOutOfStockItemsINTag;

public class AHOutOfStockItemcheckListActivity extends AppCompatActivity  implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    View inventView;
    RelativeLayout rl1,rlButton,rlBack,rlSelected;
    ImageView ivBack,ivClear,ivBrandImg,ivFilter,ivDot;
    TextView tvTitle,tvAccessPoint,tvBrand,tvNoData;
    EditText etSearch;
    private ArrayList<OutOfStockProductDetailArrayList> item_list = new ArrayList<>();
    ArrayList<CustomerItemDataModel> invProductList = new ArrayList<>();
    ArrayList<ItemPricingProductDataModel> list = new ArrayList<>();
    RecyclerView rvItems;

    private AHOutOfStockItemcheckListAdapter productAdapter;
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
        try{
            FilterTableAdapter.init(this);
            BrandTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            InnerLocationsTableAdapter.init(this);
            OuOfStockItemPricingHeaderTableAdapter.init(this);
            OutOfStockPricingDetailTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahout_of_stockk_itemcheck_list);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            getItemData();
            listner();
            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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
        tvTitle.setText(getResources().getString(R.string.AH_Out_Of_Stock));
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
        try{
            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    finish();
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
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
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


    private void getItemData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GETAHOOSLOCATIONITEMSPHP)
                        .setTag(GETAHOOSLOCATIONITEMSTag)
                        .setListener(this)
                        .setKeys(Constants.GETAHOOSLOCATIONITEMSKeys)
                        .setValues(new String[]{headerId,accessLocationId})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void initItemsRecylerView() {
        rvItems= findViewById(R.id.rv_out_of_stock);
        setCustomerLayoutManager();
        productAdapter= new AHOutOfStockItemcheckListAdapter( this, item_list,fromPage);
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
            case GETAHOOSLOCATIONITEMSTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    item_list.clear();
//                    tvCount.setText("0");
//                    tvNodata.setVisibility(View.VISIBLE);
                    productAdapter.notifyDataSetChanged();
                } else {
//                    tvCount.setVisibility(View.VISIBLE);
//                    tvNodata.setVisibility(View.GONE);
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GETAHOOSLOCATIONITEMSJson, Constants.JSON_ARRAY_RESULT);
                    item_list.clear();

                    for (int i = 0; i < res.length; i++) {
                        OutOfStockProductDetailArrayList model = new OutOfStockProductDetailArrayList();
                        model.setPrdId(res[i][2]);
                        model.setP_code(res[i][0]);
                        model.setProduct_Name(res[i][1]);
                        model.setStockType(res[i][3]);
                        item_list.add(model);
                    }


                    productAdapter.notifyDataSetChanged();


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