package com.product.sfa.fieldservice.assettracking.assettrackingheader;


import static com.product.sfa.utils.volley.Constants.PostReturnRequestApprovalTag;
import static com.product.sfa.utils.volley.Constants.assetHeaderTag;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.zxing.client.android.Intents;
import com.google.zxing.integration.android.IntentIntegrator;

import com.product.sfa.R;

import com.product.sfa.fieldservice.AssetTrackingNewReqAdapter;
import com.product.sfa.fieldservice.assettracking.assettrackingdetail.AssetTrackingDetailActivity;

import com.product.sfa.merchandising.coolertracking.CoolerTrackingActivity;

import com.product.sfa.utils.CaptureActivityPortrait;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.AssetTrackingDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.AssetTypeTableAdapter;

import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerCoolersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerCoolerSurveyDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerCoolerUpdateTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomCoolerUpdateDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;


import java.util.ArrayList;

import javax.annotation.Nullable;

public class AssetTrackingHeaderActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {


    RecyclerView rvInRange, rvOutRange, rvNewlyReq;
    View ablView;
    RelativeLayout rl_back, ivMenu;
    TextView tvActivityTitle, tvInRangeCount, tvOutRangeCount, tvNewlyReqCount, tvNoDataInRange, tvNoDataOutRange,tvAssetNoData;
    ImageView  ivBarcode;
    private AssetTrackingHeaderAdapter inRangeAdapter;
    private AssetTrackingHeaderAdapter outRangeAdapter;
    private AssetTrackingNewReqAdapter newlyRequest;
    private ArrayList<AssetTrackingHeaderModel> itemList = new ArrayList<>();
    private ArrayList<AssetTrackingHeaderModel> itemNewReq = new ArrayList<>();
    private ArrayList<AssetTrackingHeaderModel> itemInRange = new ArrayList<>();
    String[] AccessPoint = {"P123556324", "P456725884"};
    String[] Location = {"M1235145", "S1456758866"};
    private AssetTrackingHeaderAdapter assetTrackingHeaderAdapter;
    LanguageManager languageManager;

    private Spinner spinnerCat, spinnerSubCat, spinnerAreaType;
    ArrayList<SpinnerDataModel> spinnerCatList, spinnerSubCatList, spinnerAreaList;
    SpinnerAdapter SpinnerCatAdapter, SpinnerSubCatAdapter, spinnerAreaAdapter;
    ProgressBar progressBar;
    private LogFile logFile;

    String SerAssetCode, SerAssetName, customerId, transaction_id, id, alreadyDone, fromPage;
    private static final int BARCODE_SCAN_REQUEST_CODE = 102;
    int dbCount;
    String transidnew="";
    String customer_id, transaction_id_backup, customer_code, customer_name,transaction_count,customer_arabic ;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asset_tracking_header2);
        AssetTrackingDetailsTableAdapter.init(this);
        AssetTypeTableAdapter.init(this);
        CustomerCoolerSurveyDetailsTableAdapter.init(this);
        CustomerCoolersTableAdapter.init(this);
        CustomerCoolerUpdateTableAdapter.init(this);
        cast();
        getIntentValues();
        initValuesToViews();
        dataExisit();
        initItemsRecylerView();
//        setSpinnerCat();
        listners();
//        getItemData();
        setAreaType();
       // spinnerFilter("0","");



    }



//    private void getcustomerdata() {
//
//        if(fromPage.equals("customerOperation")) {
//            ArrayList<CustomerCoolersDataModel> list = CustomerCoolersTableAdapter.getListOfCoolers(customerId);
//            itemList.clear();
//            for (int i = 0; i < list.size(); i++) {
//                CoolersArrayList model = new CoolersArrayList();
//                model.setClmName(list.get(i).getClmName());
//                model.setCustID(list.get(i).getCustID());
//                model.setClmID(list.get(i).getClmID());
//                model.setClmCode(list.get(i).getClmCode());
//                model.setCltID(list.get(i).getCltID());
//                model.setClm_MandColumns(list.get(i).getClm_MandColumns());
//                ArrayList<CustomCoolerUpdateDataModel> updatedList =
//                        CustomerCoolerUpdateTableAdapter.getAllCoolerUpdatedData(transaction_id, list.get(i).getClmID());
//                if (updatedList.size() > 0) {
//                    model.setAlreadyDone("Y");
//                } else {
//                    model.setAlreadyDone("N");
//                }
//                cooler_list.add(model);
//            }
//            if (cooler_list.size() == 0) {
//                tvNoData.setVisibility(View.VISIBLE);
//            } else {
//                tvNoData.setVisibility(View.GONE);
//            }
//            cooler_adapter.notifyDataSetChanged();
//        }
//        else if(fromPage.equals("ahHome")||fromPage.equals("kpi")) {
////            ArrayList<CustomCoolerUpdateDataModel> updatedList =
////                    CustomerCoolerUpdateTableAdapter.getActionHistoryCoolerUpdatedData(transaction_id);
////            CoolersArrayList model = new CoolersArrayList();
////            clearData();
////            for (int i = 0; i < updatedList.size(); i++) {
////                ArrayList<CustomerCoolersDataModel> list = CustomerCoolersTableAdapter.getCustomerCoolersByCoolerID(updatedList.get(i).getClmID());
////                if(languageManager.getLang().equals("en")){
////                    model.setClmName(list.get(0).getClmName());
////                }else {
////                    model.setClmName(list.get(0).getClmNameArabic());
////                }
////                model.setCustID(list.get(0).getCustID());
////                model.setClmID(list.get(0).getClmID());
////                model.setClmCode(list.get(0).getClmCode());
////                model.setCltID(list.get(0).getCltID());
////                model.setAlreadyDone("Y");
////                cooler_list.add(model);
////
////            }
////            if (cooler_list.size() == 0) {
////                tvNoData.setVisibility(View.VISIBLE);
////            } else {
////                tvNoData.setVisibility(View.GONE);
////            }
////            cooler_adapter.notifyDataSetChanged();
//            ArrayList<CustomerCoolersDataModel> list = CustomerCoolersTableAdapter.getCustomerCoolersByCoolerIDHistoryForAhHome();
//            clearData();
//            for (int i = 0; i < list.size(); i++) {
//                CoolersArrayList model = new CoolersArrayList();
//                if(languageManager.getLang().equals("en")){
//                    model.setClmName(list.get(i).getClmName());
//                    model.setCusName(CustomerTableAdapter.getSingleCustomerName(list.get(i).getCustID()));
//                }else {
//                    model.setClmName(list.get(i).getClmNameArabic());
//                    model.setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(list.get(i).getCustID()));
//                }
//                model.setCustID(list.get(i).getCustID());
//                model.setCusCode(CustomerTableAdapter.getSingleCustomerCode(list.get(i).getCustID()));
//                model.setClmID(list.get(i).getClmID());
//                model.setClmCode(list.get(i).getClmCode());
//                model.setCltID(list.get(i).getCltID());
//                model.setDate(list.get(i).getDate());
//                model.setTime(list.get(i).getDate());
//                ArrayList<CustomCoolerUpdateDataModel> updatedList =
//                        CustomerCoolerUpdateTableAdapter.getAllCoolerUpdatedDataForAhHome( list.get(i).getClmID());
////                ArrayList<CustomCoolerUpdateDataModel> updatedList =
////                        CustomerCoolerUpdateTableAdapter.getActionHistoryCoolerUpdatedData(transaction_id,list.get);
//                if (updatedList.size() > 0) {
//                    model.setAlreadyDone("Y");
//                } else {
//                    model.setAlreadyDone("N");
//                }
//                cooler_list.add(model);
//            }
//            if (cooler_list.size() == 0) {
//                tvNoData.setVisibility(View.VISIBLE);
//            } else {
//                tvNoData.setVisibility(View.GONE);
//            }
//            cooler_adapter.notifyDataSetChanged();
//
//        }
//        else{
//            ArrayList<CustomerCoolersDataModel> list = CustomerCoolersTableAdapter.getCustomerCoolersByCoolerIDHistory(transaction_id);
//            clearData();
//            for (int i = 0; i < list.size(); i++) {
//                CoolersArrayList model = new CoolersArrayList();
//                if(languageManager.getLang().equals("en")){
//                    model.setClmName(list.get(i).getClmName());
//                }else {
//                    model.setClmName(list.get(i).getClmNameArabic());
//                }
//                model.setCustID(list.get(i).getCustID());
//                model.setClmID(list.get(i).getClmID());
//                model.setClmCode(list.get(i).getClmCode());
//                model.setCltID(list.get(i).getCltID());
//                ArrayList<CustomCoolerUpdateDataModel> updatedList =
//                        CustomerCoolerUpdateTableAdapter.getAllCoolerUpdatedData(transaction_id, list.get(i).getClmID());
////                ArrayList<CustomCoolerUpdateDataModel> updatedList =
////                        CustomerCoolerUpdateTableAdapter.getActionHistoryCoolerUpdatedData(transaction_id,list.get);
//                if (updatedList.size() > 0) {
//                    model.setAlreadyDone("Y");
//                } else {
//                    model.setAlreadyDone("N");
//                }
//                cooler_list.add(model);
//            }
//            if (cooler_list.size() == 0) {
//                tvNoData.setVisibility(View.VISIBLE);
//            } else {
//                tvNoData.setVisibility(View.GONE);
//            }
//            cooler_adapter.notifyDataSetChanged();
//        }
//
//    }

    @Override
    public void onBackPressed() {

//        Intent intent = new Intent(AssetTrackingHeaderActivity.this, FieldServiceDynamicActivity.class);
//        intent.putExtra("customer_id",customerId);
//        intent.putExtra("transaction_id",transaction_id);
//        intent.putExtra("customer_code", customer_code);
//        intent.putExtra("customer_name", customer_name);
//        intent.putExtra("transaction_count", transaction_count);
//        intent.putExtra("customer_arabic", customer_arabic);
//        startActivity(intent);
        finish();
    }

    private void dataExisit() {
        dbCount = (int) CustomerCoolerSurveyDetailsTableAdapter.getAssetCount(transaction_id);

    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.assets));
        ivMenu.setVisibility(View.VISIBLE);
        ivBarcode.setVisibility(View.VISIBLE);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customerId = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            id = getIntent().getStringExtra("id");
//            alreadyDone = getIntent().getStringExtra("alreadyDone");
            fromPage = getIntent().getStringExtra("fromPage");
            customer_code = getIntent().getStringExtra("customer_code");
            customer_name = getIntent().getStringExtra("customer_name");
            transaction_count = getIntent().getStringExtra("transaction_count");
            transaction_id_backup = getIntent().getStringExtra("transaction_id");
            customer_arabic = getIntent().getStringExtra("customer_arabic");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }


    private void setAreaType() {
        spinnerAreaList = new ArrayList<>();
        ArrayList<CategoryDataModel> cateList = AssetTypeTableAdapter.getAllAreaTypeNew(customerId,transaction_id);
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.asset_type));
        spinnerAreaList.add(dataModel);
        for (int i = 0; i < cateList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(cateList.get(i).getId());
                data.setName(cateList.get(i).getName());
            spinnerAreaList.add(data);
        }

        spinnerAreaAdapter = new SpinnerAdapter(AssetTrackingHeaderActivity.this, spinnerAreaList);
        spinnerAreaType.setAdapter(spinnerAreaAdapter);

    }

    @Override
    protected void onResume() {
        super.onResume();


        setAreaType();
        getNewReqData();
        getItemData();


    }

    private void cast() {

        ablView = findViewById(R.id.abl_customer_selection);
        rl_back = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        ivMenu = ablView.findViewById(R.id.rl_menu);
        ivBarcode = ablView.findViewById(R.id.iv_barcode_img);
        tvInRangeCount = findViewById(R.id.tv_In_Range_count);
        tvOutRangeCount = findViewById(R.id.tv_out_range_count);
        tvNewlyReqCount = findViewById(R.id.tv_new_request_count);

        spinnerCat = findViewById(R.id.sp_categories);
        spinnerAreaType = findViewById(R.id.sp_sub_categories);
        tvNoDataInRange = findViewById(R.id.tv_nodata_In_Range);
        tvNoDataOutRange = findViewById(R.id.tv_no_data_out_range);
        tvAssetNoData = findViewById(R.id.tv_no_data_new_req_range);
        spinnerCatList = new ArrayList<>();
        spinnerSubCatList = new ArrayList<>();
        progressBar = new ProgressBar(this);
        logFile = new LogFile(this);
        languageManager=new LanguageManager(this);

    }

//    private void setSpinnerCat() {
//        String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.Cash), getResources().getString(R.string.cheque)};
//        spinnerCatList.clear();
//        for (int i = 0; i < 3; i++) {
//            SpinnerDataModel model = new SpinnerDataModel();
//            model.setName(sections[i]);
//            model.setId(String.valueOf(i));
//            spinnerCatList.add(model);
//        }
//        SpinnerCatAdapter = new SpinnerAdapter(AssetTrackingHeaderActivity.this, spinnerCatList);
//        spinnerCat.setAdapter(SpinnerCatAdapter);
//    }

    private void setSpinnerSubCat() {
        String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.Cash), getResources().getString(R.string.cheque)};
        spinnerSubCatList.clear();
        for (int i = 0; i < 3; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerSubCatList.add(model);
        }
        SpinnerSubCatAdapter = new SpinnerAdapter(AssetTrackingHeaderActivity.this, spinnerSubCatList);
        spinnerSubCat.setAdapter(SpinnerSubCatAdapter);
    }


    private void getItemData() {


        itemList.clear();
        transidnew="";
        ArrayList<AssetTrackingHeaderModel> list = CustomerCoolersTableAdapter.getAllReturnHeaderData(customerId);
        for (int i = 0; i < list.size(); i++) {
            AssetTrackingHeaderModel model = new AssetTrackingHeaderModel();
            if(languageManager.getLang().equals("en")) {
                model.setSerAssetName(list.get(i).getSerAssetName());
                SerAssetName = list.get(i).getSerAssetName();
                model.setSerAssetCode(list.get(i).getSerAssetID());
                SerAssetCode =list.get(i).getSerAssetID();

            }
            else {
                model.setSerAssetName(list.get(i).getClmNameArabic());
                SerAssetName = list.get(i).getClmNameArabic();
                model.setSerAssetCode(list.get(i).getAst_ID_arb());
                SerAssetCode =list.get(i).getAst_ID_arb();

            }
            model.setAst_ID(list.get(i).getAst_ID());
            model.setId(list.get(i).getId());
            model.setAssetMasterId(list.get(i).getAssetMasterId());
            model.setSerAssetID(list.get(i).getSerAssetCode());
//            if(transidnew.equals(""))
//            {
//                transidnew =  list.get(i).getTransid();
//            }
//            else {
//                transidnew = "," + list.get(i).getTransid();
//            }
            id =list.get(i).getAst_ID();
            ArrayList<CustomCoolerUpdateDataModel> updatedList =
                    CustomerCoolerUpdateTableAdapter.getAllCoolerUpdatedData(transaction_id, list.get(i).getAst_ID());
            if (updatedList.size() > 0) {
                model.setAlreadyDone("Y");
            } else {
                model.setAlreadyDone("N");
            }
            itemList.add(model);
        }
       // itemList.addAll(CustomerCoolersTableAdapter.getAllReturnHeaderData());

        outRangeAdapter.notifyDataSetChanged();
        tvOutRangeCount.setText(String.valueOf(itemList.size()));

        if (itemList.size() == 0) {
            tvNoDataOutRange.setVisibility(View.VISIBLE);
        } else {
            tvNoDataOutRange.setVisibility(View.GONE);
        }



    }
    private void getItemData(String asstType) {

        itemList.clear();
        transidnew="";
        ArrayList<AssetTrackingHeaderModel> list = CustomerCoolersTableAdapter.getAllReturnHeaderData(customerId,asstType);
        for (int i = 0; i < list.size(); i++) {
            AssetTrackingHeaderModel model = new AssetTrackingHeaderModel();
            if(languageManager.getLang().equals("en")) {
                model.setSerAssetName(list.get(i).getSerAssetName());
                SerAssetName =list.get(i).getSerAssetName();

            }else{
                model.setSerAssetName(list.get(i).getClmNameArabic());
                SerAssetName =list.get(i).getClmNameArabic();
            }
            model.setAst_ID(list.get(i).getAst_ID());
            model.setId(list.get(i).getId());
            model.setSerAssetCode(list.get(i).getSerAssetCode());
            model.setSerAssetID(list.get(i).getSerAssetID());
            SerAssetCode =list.get(i).getSerAssetCode();
//            if(transidnew.equals(""))
//            {
//                transidnew =  list.get(i).getTransid();
//            }
//            else {
//                transidnew = "," + list.get(i).getTransid();
//            }
            id =list.get(i).getAst_ID();
            ArrayList<CustomCoolerUpdateDataModel> updatedList =
                    CustomerCoolerUpdateTableAdapter.getAllCoolerUpdatedData(transaction_id, list.get(i).getAst_ID());
            if (updatedList.size() > 0) {
                model.setAlreadyDone("Y");
            } else {
                model.setAlreadyDone("N");
            }
            itemList.add(model);
        }
       // itemList.addAll(CustomerCoolersTableAdapter.getAllReturnHeaderData());

        outRangeAdapter.notifyDataSetChanged();
        tvOutRangeCount.setText(String.valueOf(itemList.size()));

        if (itemList.size() == 0) {
            tvNoDataOutRange.setVisibility(View.VISIBLE);
        } else {
            tvNoDataOutRange.setVisibility(View.GONE);
        }



    }

    private void spinnerFilter(String astId) {
        ArrayList<AssetTrackingHeaderModel> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            AssetTrackingHeaderModel model = itemList.get(i);
            if (astId.equals("0") || astId.equals(model.getId())) {
                list.add(model);
            }
        }
        outRangeAdapter.updateList(list);

        if (list.size() == 0) {
            tvAssetNoData.setVisibility(View.VISIBLE);
        } else {
            tvAssetNoData.setVisibility(View.GONE);
        }
    }

    private void spinnerFilter1(String astId) {
        ArrayList<AssetTrackingHeaderModel> list = new ArrayList<>();
        for (int i = 0; i < itemNewReq.size(); i++) {
            AssetTrackingHeaderModel model = itemNewReq.get(i);
            if (astId.equals("0") || astId.equals(model.getAst_ID())) {
                list.add(model);
            }
        }
        newlyRequest.updateList(list);


        if (list.size() == 0) {
            tvAssetNoData.setVisibility(View.VISIBLE);
        } else {
            tvAssetNoData.setVisibility(View.GONE);
        }
    }

    private void getNewReqData() {

        itemNewReq.clear();

        ArrayList<AssetTrackingHeaderModel> list = AssetTrackingDetailsTableAdapter.getAllReturnHeaderDatawithtransidNew(customerId,transidnew,transaction_id);
        for (int i = 0; i < list.size(); i++) {
            AssetTrackingHeaderModel model = new AssetTrackingHeaderModel();
            model.setSerAssetName(list.get(i).getSerAssetName());
            model.setSerAssetCode(list.get(i).getSerAssetCode());
            model.setSerAssetRefer(list.get(i).getSerAssetRefer());
            model.setAst_unique_id(list.get(i).getAst_unique_id());
            model.setAst_ID(AssetTrackingDetailsTableAdapter.getSingleAssetId(list.get(i).getAst_unique_id()));


        itemNewReq.add(model);
        }
       // itemList.addAll(CustomerCoolersTableAdapter.getAllReturnHeaderData());
        newlyRequest.notifyDataSetChanged();
        tvNewlyReqCount.setText(String.valueOf(itemNewReq.size()));

        if(itemNewReq.size() > 0){
            tvAssetNoData.setVisibility(View.GONE);
        }else {
            tvAssetNoData.setVisibility(View.VISIBLE);

        }


    }

    private void initItemsRecylerView() {
        rvInRange = findViewById(R.id.rv_in_range);
        rvInRange.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
      //  inRangeAdapter = new AssetTrackingHeaderAdapter(this, itemInRange, customerId, transaction_id,);
        rvInRange.setAdapter(inRangeAdapter);

        rvOutRange = findViewById(R.id.rv_out_range);
        rvOutRange.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        outRangeAdapter = new AssetTrackingHeaderAdapter(this, itemList, customerId, transaction_id, dbCount, customer_code, customer_name);
        rvOutRange.setAdapter(outRangeAdapter);

        rvNewlyReq = findViewById(R.id.rv_new_request);
        rvNewlyReq.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        newlyRequest = new AssetTrackingNewReqAdapter(this, itemNewReq,customer_id,transaction_id);
        rvNewlyReq.setAdapter(newlyRequest);
    }

    private void setCustomerLayoutManager() {
        rvInRange.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
        rvOutRange.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
        rvNewlyReq.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<AssetTrackingHeaderModel> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            AssetTrackingHeaderModel model = itemList.get(i);
            if (catId.equals("0") && (subCatId.equals("") )) {
                list.add(model);
            }
            else if(!(catId.equals("0")) && (subCatId.equals("") )){
                if (catId.equals(model.getSerAssetID())) {
                    list.add(model);
                }
            } else if (!(catId.equals("") && (subCatId.equals("") ))) {
                if (catId.equals(model.getSerAssetID())) {
                    list.add(model);
                }
            }
        }
        outRangeAdapter.updateList(list);
//        newlyRequest.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            tvNoDataOutRange.setVisibility(View.VISIBLE);
        } else {
            tvNoDataOutRange.setVisibility(View.GONE);
        }
    }

    private void listners() {
        rl_back.setOnClickListener(view -> {
//            Intent intent = new Intent(AssetTrackingHeaderActivity.this, FieldServiceDynamicActivity.class);
//        intent.putExtra("customer_id",customerId);
//        intent.putExtra("transaction_id",transaction_id);
//        intent.putExtra("customer_code", customer_code);
//        intent.putExtra("customer_name", customer_name);
//        intent.putExtra("transaction_count", transaction_count);
//        intent.putExtra("customer_arabic", customer_arabic);
//        startActivity(intent);
            finish();
        });
        ivMenu.setOnClickListener(v -> {
            PopupMenu menuObject = new PopupMenu(this, v);

                menuObject.inflate(R.menu.asset_detail);

            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem item) {
                    switch ((item.getItemId())) {
                        case R.id.asset:

                                Intent intent = new Intent(AssetTrackingHeaderActivity.this, AssetTrackingDetailActivity.class);
                                intent.putExtra("customerId", customerId );
                                intent.putExtra("transaction_id", transaction_id );
                                intent.putExtra("id", id );
                                intent.putExtra("assetUniqueId", "" );
                                intent.putExtra("page", "AddNew" );
                                startActivity(intent);



                            return true;
                    }
                    return true;
                }
            });
            menuObject.show();
        });

        spinnerAreaType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

              String Filter  = spinnerAreaList.get(position).getId();
//              if (Filter.equals("0")){
//                  getItemData();
//                  getNewReqData();
//              }
//              else
//                getItemData(Filter);
                spinnerFilter(spinnerAreaList.get(spinnerAreaType.getSelectedItemPosition()).getId());
                spinnerFilter1(spinnerAreaList.get(spinnerAreaType.getSelectedItemPosition()).getId());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        ivBarcode.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                barCodeScan();
            }
        });

    }
    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case BARCODE_SCAN_REQUEST_CODE:
                if (data != null) {
                    if (!data.hasExtra(Intents.Scan.RESULT)) {
                        return;
                    }
                    String CodeResult = data.getStringExtra(Intents.Scan.RESULT);
                    if (CodeResult.length() != 0) {
                        for (int i = 0; i < itemList.size(); i++) {
                            if (CodeResult.equals(itemList.get(i).getAst_ID())) {

                                Intent intent = new Intent(this, CoolerTrackingActivity.class);
                                intent.putExtra("transaction_id",  transaction_id);
                                intent.putExtra("fromPage",  "ahHome");
                                startActivity(intent);

                            } else {
                                Toast.makeText(this, getResources().getString(R.string.Scanning_failed), Toast.LENGTH_SHORT).show();
                            }
                        }
                    }
                }
                break;
        }
    }

    private void barCodeScan() {
        IntentIntegrator integrator = new IntentIntegrator(this);
        integrator.setDesiredBarcodeFormats(IntentIntegrator.ALL_CODE_TYPES);
        integrator.setPrompt(getResources().getString(R.string.scanning_code));
        integrator.setRequestCode(BARCODE_SCAN_REQUEST_CODE);
        integrator.setCaptureActivity(CaptureActivityPortrait.class);
        integrator.initiateScan();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case assetHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    tvNoDataOutRange.setVisibility(View.VISIBLE);
                    outRangeAdapter.notifyDataSetChanged();

                } else {
                    try {
                        tvNoDataOutRange.setVisibility(View.GONE);
                        //   itemList.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.assetHeaderJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            AssetTrackingHeaderModel model = new AssetTrackingHeaderModel();
                            model.setSerAssetID(res[i][0]);
                            model.setSerAssetName(res[i][1]);
                            model.setSerAssetCode(res[i][2]);
                            model.setAst_Name(res[i][3]);
                            model.setCus_ID(res[i][5]);
                            model.setAst_Capacity(res[i][6]);
                            model.setAst_ID(res[i][7]);
                            model.setSerAssetMandColumns(res[i][8]);
                            itemList.add(model);
                        }
                        outRangeAdapter.notifyDataSetChanged();
                        tvOutRangeCount.setText(String.valueOf(itemList.size()));
                        progressBar.dismiss();
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.assetHeaderPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == assetHeaderTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.assetHeaderPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), assetHeaderTag);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }
}





