package com.product.sfa.customer.customeroperation.Dynamic;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.zxing.client.android.Intents;
import com.google.zxing.integration.android.IntentIntegrator;
import com.product.sfa.R;
import com.product.sfa.fieldservice.AssetTrackingNewReqAdapter;

import com.product.sfa.fieldservice.assettracking.assettrackingheader.AssetTrackingHeaderAdapter;
import com.product.sfa.fieldservice.assettracking.assettrackingheader.AssetTrackingHeaderModel;
import com.product.sfa.fieldservice.servicerequest.servicedata.ServiceRequestActivity;
import com.product.sfa.merchandising.coolertracking.CoolerTrackingActivity;
import com.product.sfa.utils.CaptureActivityPortrait;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.AssetTrackingDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.AssetTypeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerCoolersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerCoolerUpdateTableAdapter;

import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomCoolerUpdateDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import javax.annotation.Nullable;

import static com.product.sfa.utils.volley.Constants.assetHeaderTag;

public class AssetListServiceRequestActivity extends AppCompact implements AssetListServiceListener,CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    RecyclerView rvInRange, rvOutRange, rvNewlyReq;
    View ablView;
    RelativeLayout rl_back, ivMenu;
    TextView tvActivityTitle, tvInRangeCount, tvOutRangeCount, tvNewlyReqCount, tvNoDataInRange, tvNoDataOutRange;
    ImageView ivBarcode;
    private AssetTrackingHeaderAdapter inRangeAdapter;
    private AssetListServiceRequesAdapter outRangeAdapter;
    private AssetTrackingNewReqAdapter newlyRequest;
    private ArrayList<AssetTrackingHeaderModel> itemList = new ArrayList<>();
    private ArrayList<AssetTrackingHeaderModel> itemNewReq = new ArrayList<>();
    private ArrayList<AssetTrackingHeaderModel> itemInRange = new ArrayList<>();
    String[] AccessPoint = {"P123556324", "P456725884"};
    String[] Location = {"M1235145", "S1456758866"};
    private AssetTrackingHeaderAdapter assetTrackingHeaderAdapter;

    private Spinner spinnerCat, spinnerSubCat, spinnerAreaType;
    ArrayList<SpinnerDataModel> spinnerCatList, spinnerSubCatList, spinnerAreaList;
    SpinnerAdapter SpinnerCatAdapter, SpinnerSubCatAdapter, spinnerAreaAdapter;
    ProgressBar progressBar;
    String SerAssetCode, SerAssetName, customerId, transaction_id, id, img;
    private static final int BARCODE_SCAN_REQUEST_CODE = 102;

    String customer_id, transaction_id_backup, customer_code, customer_name,transaction_count,customer_arabic ;

    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_asset_list_service_request);
            AssetTrackingDetailsTableAdapter.init(this);
            AssetTypeTableAdapter.init(this);
            CustomerCoolersTableAdapter.init(this);
            CustomerCoolerUpdateTableAdapter.init(this);
            cast();
            getIntentValues();
            initValuesToViews();
            initItemsRecylerView();
            listners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }

    private void initValuesToViews() {
        try {
            tvActivityTitle.setText(getResources().getString(R.string.assets));
            ivMenu.setVisibility(View.GONE);
            ivBarcode.setVisibility(View.GONE);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customerId = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            id = getIntent().getStringExtra("id");
            customer_code = getIntent().getStringExtra("customer_code");
            customer_name = getIntent().getStringExtra("customer_name");
            transaction_count = getIntent().getStringExtra("transaction_count");
            transaction_id_backup = getIntent().getStringExtra("transaction_id");
            customer_arabic = getIntent().getStringExtra("customer_arabic");
        } else {
            throw new RuntimeException("No customerId has been send via intent");
        }

    }


    private void setAreaType() {
        try {
            spinnerAreaList = new ArrayList<>();
            ArrayList<CategoryDataModel> cateList = AssetTypeTableAdapter.getAllAreaType(customerId);
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.asset_type));
            spinnerAreaList.add(dataModel);
            for (int i = 0; i < cateList.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cateList.get(i).getId());
                if (languageManager.getLang().equals("en")) {
                    data.setName(cateList.get(i).getName());
                } else {
                    data.setName(cateList.get(i).getCatArabicName());

                }
                spinnerAreaList.add(data);
            }

            spinnerAreaAdapter = new SpinnerAdapter(AssetListServiceRequestActivity.this, spinnerAreaList);
            spinnerAreaType.setAdapter(spinnerAreaAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            getItemData();
            setAreaType();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void cast() {
        try {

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
            tvNoDataInRange = findViewById(R.id.tv_no_data_out_range);
            tvNoDataOutRange = findViewById(R.id.tv_no_data_in_range);
            spinnerCatList = new ArrayList<>();
            spinnerSubCatList = new ArrayList<>();
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private void getItemData(String asstType) {
        try {

            itemList.clear();

            ArrayList<AssetTrackingHeaderModel> list = CustomerCoolersTableAdapter.getAllReturnHeaderData(customerId, asstType);
            for (int i = 0; i < list.size(); i++) {
                AssetTrackingHeaderModel model = new AssetTrackingHeaderModel();
                model.setAst_ID(list.get(i).getAst_ID());
                model.setId(list.get(i).getId());
                model.setImg(list.get(i).getImg());
//            if (languageManager.getLang().equals("en")) {
                model.setSerAssetName(list.get(i).getSerAssetName());
                SerAssetName = list.get(i).getSerAssetName();


//            }
//            else
//            {
//                model.setSerAssetName(list.get(i).getClmNameArabic());
//                SerAssetName = list.get(i).getClmNameArabic();
//
//
//            }
                model.setSerAssetID(list.get(i).getSerAssetID());
                id = list.get(i).getAst_ID();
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }




    private void getItemData() {
        try {

            itemList.clear();

            ArrayList<AssetTrackingHeaderModel> list = CustomerCoolersTableAdapter.getAllReturnHeaderData(customerId);
            for (int i = 0; i < list.size(); i++) {
                AssetTrackingHeaderModel model = new AssetTrackingHeaderModel();
                if (languageManager.getLang().equals("en")) {
                    model.setSerAssetName(list.get(i).getSerAssetName());
                    SerAssetName = list.get(i).getSerAssetName();
                    model.setSerAssetID(list.get(i).getSerAssetID());
                    model.setSerAssetCode(list.get(i).getSerAssetCode());


                } else {
                    model.setSerAssetName(list.get(i).getClmNameArabic());
                    SerAssetName = list.get(i).getClmNameArabic();
                    model.setSerAssetID(list.get(i).getAst_ID_arb());
                    model.setSerAssetCode(list.get(i).getSerAssetCodear());


                }
                model.setAst_ID(list.get(i).getAst_ID());
                model.setId(list.get(i).getId());
                model.setImg(list.get(i).getImg());
//            model.setSerAssetCode(list.get(i).getSerAssetCode());
                SerAssetCode = list.get(i).getSerAssetCode();
                id = list.get(i).getAst_ID();
                itemList.add(model);
            }
            // itemList.addAll(CustomerCoolersTableAdapter.getAllReturnHeaderData());

            outRangeAdapter.notifyDataSetChanged();
            tvOutRangeCount.setText(String.valueOf(itemList.size()));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }



    }

    private void getNewReqData() {
        try {

            itemNewReq.clear();

            ArrayList<AssetTrackingHeaderModel> list = AssetTrackingDetailsTableAdapter.getAllReturnHeaderData(customer_id);
            for (int i = 0; i < list.size(); i++) {
                AssetTrackingHeaderModel model = new AssetTrackingHeaderModel();
                model.setSerAssetName(list.get(i).getSerAssetName());
                model.setSerAssetCode(list.get(i).getSerAssetCode());
                itemNewReq.add(model);
            }
            // itemList.addAll(CustomerCoolersTableAdapter.getAllReturnHeaderData());
            newlyRequest.notifyDataSetChanged();
            tvNewlyReqCount.setText(String.valueOf(itemNewReq.size()));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }
    @Override
    public void onBackPressed() {

//        Intent intent = new Intent(AssetListServiceRequestActivity.this, ServiceRequestHeaderActivity.class);
//        intent.putExtra("customer_id",customerId);
//        intent.putExtra("transaction_id",transaction_id);
//        intent.putExtra("customer_code", customer_code);
//        intent.putExtra("customer_name", customer_name);
//        intent.putExtra("transaction_count", transaction_count);
//        intent.putExtra("customer_arabic", customer_arabic);
//        startActivity(intent);
        finish();
    }


    private void initItemsRecylerView() {
        try {

            rvOutRange = findViewById(R.id.rv_out_range);
            rvOutRange.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            outRangeAdapter = new AssetListServiceRequesAdapter(this, itemList, customerId, transaction_id, customer_code, customer_name);
            rvOutRange.setAdapter(outRangeAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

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
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            }
            else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
                if (catId.equals(model.getAst_ID())) {
                    list.add(model);
                }
            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getSerAssetName()) && subCatId.equals(model.getSerAssetName())) {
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
        try {
            rl_back.setOnClickListener(view -> {
                finish();
            });

            spinnerAreaType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    String Filter = spinnerAreaList.get(position).getId();
                    if (Filter.equals("0")) {
                        getItemData();
//                    getNewReqData();
                    } else
                        getItemData(Filter);
                    // spinnerFilter(spinnerAreaList.get(position).getName(), "");
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


//        ivBarcode.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                barCodeScan();
//            }
//        });

    }
    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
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
                                    intent.putExtra("transaction_id", transaction_id);
                                    intent.putExtra("fromPage", "");
                                    startActivity(intent);
                                    finish();

                                } else {
                                    Toast.makeText(this, getResources().getString(R.string.Scanning_failed), Toast.LENGTH_SHORT).show();
                                }
                            }
                        }
                    }
                    break;
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void barCodeScan() {
        IntentIntegrator integrator = new IntentIntegrator(this);
        integrator.setDesiredBarcodeFormats(IntentIntegrator.ALL_CODE_TYPES);
        integrator.setPrompt("Scanning code");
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
        try {
            switch (String.valueOf(tag)) {
                case assetHeaderTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        tvNoDataOutRange.setVisibility(View.VISIBLE);

                        outRangeAdapter.notifyDataSetChanged();

                    } else {

                        tvNoDataOutRange.setVisibility(View.GONE);
                        itemList.clear();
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
                    }
                }
                break;

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }


    @Override
    public void pagefinish(String cusid, String transid, String assetcide, String assetid, String img, String custname, String custcode,String assettypeidname,String asset_type_id) {
        try {
            Intent intent = new Intent(AssetListServiceRequestActivity.this, ServiceRequestActivity.class);
            intent.putExtra("customer_id", cusid);
            intent.putExtra("transaction_id", transid);
            intent.putExtra("asset_code", assetcide);
            intent.putExtra("asset_id", assetid);
            intent.putExtra("planogram", img);
            intent.putExtra("customer_name", custname);
            intent.putExtra("customer_code", custcode);
            intent.putExtra("asset_type_id_name", assettypeidname);
            intent.putExtra("asset_type_id", asset_type_id);
            this.startActivity(intent);
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
}





