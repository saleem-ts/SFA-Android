package com.product.sfa.merchandising.coolertracking;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CaptureActivityPortrait;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.listeners.CoolerReasonCodeListener;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerCoolerUpdateTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerCoolersTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomCoolerUpdateDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerCoolersDataModel;
import com.google.zxing.client.android.Intents;
import com.google.zxing.integration.android.IntentIntegrator;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

public class CoolersActivity extends AppCompact implements CoolerReasonCodeListener,
        CustomAlertDialog.OnAlertButtonClickListeners {
    private static final int BARCODE_SCAN_REQUEST_CODE = 102;
    private ArrayList<CoolersArrayList> cooler_list = new ArrayList<>();
    private RecyclerView rvCoolers;
    ImageView ivBack;
    TextView tvActivityTitle,tvNoData,tv_in_range_count,tv_out_label;
    ImageView ivBarcode;
    View albView;
    String customer_id, transaction_id, fromPage;
    private CoolersAdapter cooler_adapter;
    LanguageManager languageManager;
    RelativeLayout rlBack;
    private Spinner activeAssetSpinner, assetTypeSpinner;
    ArrayList<SpinnerDataModel> spinnerActiveAssetList, spinnerAssetTypeList;
    SpinnerAdapter ActiveAssetAdapter,AssetTypeAdapter;

CardView cv_spinner_active_assets,cv_start_date,cv_spinner_assets_type,cv_end_date;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            CustomerCoolersTableAdapter.init(this);
            CustomerCoolerUpdateTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_coolers);
            cast();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
            listeners();
            setSpinnerActiveAsset();
            setSpinnerAssetType();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }


    @Override
    protected void onResume() {
        super.onResume();
        try {
            getcustomerdata();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }


    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivBarcode = albView.findViewById(R.id.iv_barcode_img);
            tvNoData = findViewById(R.id.tv_nodata_coolerlist);
            activeAssetSpinner = findViewById(R.id.sp_active_assets);
            assetTypeSpinner = findViewById(R.id.sp_assets_type);

            cv_spinner_active_assets = findViewById(R.id.cv_spinner_active_assets);
            cv_start_date = findViewById(R.id.cv_start_date);
            cv_end_date = findViewById(R.id.cv_end_date);
            cv_spinner_assets_type = findViewById(R.id.cv_spinner_assets_type);
            tv_in_range_count = findViewById(R.id.tv_in_range_count);
            tv_out_label = findViewById(R.id.tv_out_label);
            spinnerActiveAssetList = new ArrayList<>();
            spinnerAssetTypeList = new ArrayList<>();
            new DismissKeyboard(this, findViewById(R.id.rl_cooler_home));
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void setSpinnerActiveAsset() {
        try {
            String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.Cash), getResources().getString(R.string.cheque)};
            for (int i = 0; i < 3; i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setName(sections[i]);
                model.setId(String.valueOf(i));
                spinnerActiveAssetList.add(model);
            }
            ActiveAssetAdapter = new SpinnerAdapter(CoolersActivity.this, spinnerActiveAssetList);
            activeAssetSpinner.setAdapter(ActiveAssetAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void setSpinnerAssetType() {
        try {
            String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.Cash), getResources().getString(R.string.cheque)};
            for (int i = 0; i < 3; i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setName(sections[i]);
                model.setId(String.valueOf(i));
                spinnerAssetTypeList.add(model);
            }
            AssetTypeAdapter = new SpinnerAdapter(CoolersActivity.this, spinnerAssetTypeList);
            assetTypeSpinner.setAdapter(AssetTypeAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void initValuesToViews() {
        try {

            if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                tvActivityTitle.setText(getResources().getString(R.string.AH_Asset_Tracking));
                ivBarcode.setVisibility(View.GONE);
            } else {
                tvActivityTitle.setText(getResources().getString(R.string.asset_tracking));
                ivBarcode.setVisibility(View.VISIBLE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }
    private void initCustomerRecyclerView() {
        try {
            rvCoolers = findViewById(R.id.rv_coolers);
            setCustomerLayoutManager();
            cooler_adapter = new CoolersAdapter(cooler_list, this, fromPage);
            rvCoolers.setAdapter(cooler_adapter);
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void setCustomerLayoutManager() {
        rvCoolers.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData() {
        cooler_list.clear();
        cooler_adapter.notifyDataSetChanged();
    }

    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
//        tvActivityTitle.setOnClickListener(view -> {
//            finish();
//        });
            ivBarcode.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    barCodeScan();
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getcustomerdata() {
        try {

//        if(fromPage.equals("customerOperation")) {
//            ArrayList<CustomerCoolersDataModel> list = CustomerCoolersTableAdapter.getListOfCoolers(customer_id);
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
            if (fromPage.equals("ahHome") || fromPage.equals("kpi")) {

//            ArrayList<CustomCoolerUpdateDataModel> updatedList =
//                    CustomerCoolerUpdateTableAdapter.getActionHistoryCoolerUpdatedData(transaction_id);
//            CoolersArrayList model = new CoolersArrayList();
//            clearData();
//            for (int i = 0; i < updatedList.size(); i++) {
//                ArrayList<CustomerCoolersDataModel> list = CustomerCoolersTableAdapter.getCustomerCoolersByCoolerID(updatedList.get(i).getClmID());
//                if(languageManager.getLang().equals("en")){
//                    model.setClmName(list.get(0).getClmName());
//                }else {
//                    model.setClmName(list.get(0).getClmNameArabic());
//                }
//                model.setCustID(list.get(0).getCustID());
//                model.setClmID(list.get(0).getClmID());
//                model.setClmCode(list.get(0).getClmCode());
//                model.setCltID(list.get(0).getCltID());
//                model.setAlreadyDone("Y");
//                cooler_list.add(model);
//
//            }
//            if (cooler_list.size() == 0) {
//                tvNoData.setVisibility(View.VISIBLE);
//            } else {
//                tvNoData.setVisibility(View.GONE);
//            }
//            cooler_adapter.notifyDataSetChanged();
                cv_spinner_active_assets.setVisibility(View.GONE);
                cv_start_date.setVisibility(View.GONE);
                cv_spinner_assets_type.setVisibility(View.GONE);
                cv_end_date.setVisibility(View.GONE);
                tv_out_label.setVisibility(View.GONE);
                ArrayList<CustomerCoolersDataModel> list = CustomerCoolersTableAdapter.getCustomerCoolersByCoolerIDHistoryForAhHome();
                clearData();
                for (int i = 0; i < list.size(); i++) {
                    CoolersArrayList model = new CoolersArrayList();
                    if (languageManager.getLang().equals("en")) {
                        model.setClmName(list.get(i).getClmName());
                        model.setCusName(CustomerTableAdapter.getSingleCustomerName(list.get(i).getCustID()));
                    } else {
                        model.setClmName(list.get(i).getClmNameArabic());
                        model.setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(list.get(i).getCustID()));
                    }
                    model.setCustID(list.get(i).getCustID());
                    model.setCusCode(CustomerTableAdapter.getSingleCustomerCode(list.get(i).getCustID()));
                    model.setClmID(list.get(i).getClmID());
                    model.setClmCode(list.get(i).getClmCode());
                    model.setCltID(list.get(i).getCltID());
                    model.setDate(list.get(i).getDate());
                    model.setTime(list.get(i).getDate());
                    model.setCltName(list.get(i).getCltName());
                    ArrayList<CustomCoolerUpdateDataModel> updatedList =
                            CustomerCoolerUpdateTableAdapter.getAllCoolerUpdatedDataForAhHome(list.get(i).getClmID());
//                ArrayList<CustomCoolerUpdateDataModel> updatedList =
//                        CustomerCoolerUpdateTableAdapter.getActionHistoryCoolerUpdatedData(transaction_id,list.get);
                    if (updatedList.size() > 0) {
                        model.setAlreadyDone("Y");
                    } else {
                        model.setAlreadyDone("N");
                    }
                    cooler_list.add(model);
                }
                if (cooler_list.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                }
                cooler_adapter.notifyDataSetChanged();
                tv_in_range_count.setText(String.valueOf(cooler_list.size()));
            } else {

                cv_spinner_active_assets.setVisibility(View.GONE);
                cv_start_date.setVisibility(View.GONE);
                cv_spinner_assets_type.setVisibility(View.GONE);
                cv_end_date.setVisibility(View.GONE);
                tv_out_label.setVisibility(View.GONE);
                ArrayList<CustomerCoolersDataModel> list = CustomerCoolersTableAdapter.getCustomerCoolersByCoolerIDHistory(transaction_id);
                clearData();
                for (int i = 0; i < list.size(); i++) {
                    CoolersArrayList model = new CoolersArrayList();
                    if (languageManager.getLang().equals("en")) {
                        model.setClmName(list.get(i).getClmName());
                    } else {
                        model.setClmName(list.get(i).getClmNameArabic());
                    }
                    model.setCustID(list.get(i).getCustID());
                    model.setClmID(list.get(i).getClmID());
                    model.setClmCode(list.get(i).getClmCode());
                    model.setCltID(list.get(i).getCltID());
                    model.setCltName(list.get(i).getCltName());
                    ArrayList<CustomCoolerUpdateDataModel> updatedList =
                            CustomerCoolerUpdateTableAdapter.getAllCoolerUpdatedData(transaction_id, list.get(i).getClmID());
//                ArrayList<CustomCoolerUpdateDataModel> updatedList =
//                        CustomerCoolerUpdateTableAdapter.getActionHistoryCoolerUpdatedData(transaction_id,list.get);
                    if (updatedList.size() > 0) {
                        model.setAlreadyDone("Y");
                    } else {
                        model.setAlreadyDone("N");
                    }
                    cooler_list.add(model);
                }
                if (cooler_list.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                }
                cooler_adapter.notifyDataSetChanged();
                tv_in_range_count.setText(String.valueOf(cooler_list.size()));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void barCodeScan() {
        try {
            IntentIntegrator integrator = new IntentIntegrator(this);
            integrator.setDesiredBarcodeFormats(IntentIntegrator.ALL_CODE_TYPES);
            integrator.setPrompt(getResources().getString(R.string.Scan_Barcode));
            integrator.setRequestCode(BARCODE_SCAN_REQUEST_CODE);
            integrator.setCaptureActivity(CaptureActivityPortrait.class);
            integrator.initiateScan();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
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
                            for (int i = 0; i < cooler_list.size(); i++) {
                                if (CodeResult.equals(cooler_list.get(i).getClmCode())) {

                                    Intent intent = new Intent(this, CoolerTrackingActivity.class);
                                    intent.putExtra("transaction_id", transaction_id);
                                    intent.putExtra("fromPage", fromPage);
                                    intent.putExtra("alreadyDone", cooler_list.get(i).getAlreadyDone());
                                    intent.putExtra("cooler_id", cooler_list.get(i).getClmID());
                                    intent.putExtra("customer_id", cooler_list.get(i).getCustID());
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void getCoolerReasonCode(int pos) {
        try {
            //  if(cooler_list.get(pos).getAlreadyDone().equals("Y")){
            Intent intent = new Intent(this, CoolerTrackingActivity.class);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("fromPage", fromPage);
            intent.putExtra("alreadyDone", cooler_list.get(pos).getAlreadyDone());
            intent.putExtra("cooler_id", cooler_list.get(pos).getClmID());
            intent.putExtra("customer_id", cooler_list.get(pos).getCustID());
            intent.putExtra("clt_id", cooler_list.get(pos).getCltID());
            startActivity(intent);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
   //     }else{


//            ReasonCodeFragment reasonCodeDialog = new ReasonCodeFragment();
//              Bundle bundle = new Bundle();
//              bundle.putInt("position",pos);
//            reasonCodeDialog.setArguments(bundle);
//            reasonCodeDialog.show(getSupportFragmentManager(), "ReasonCode");
    //    }

    }

    @Override
    public void getCoolerReasonCodeFromDialog(int pos) {
        try {
            Intent intent = new Intent(this, CoolerTrackingActivity.class);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("fromPage", fromPage);
            intent.putExtra("alreadyDone", cooler_list.get(pos).getAlreadyDone());
            intent.putExtra("cooler_id", cooler_list.get(pos).getClmID());
            intent.putExtra("customer_id", cooler_list.get(pos).getCustID());
            intent.putExtra("clt_id", cooler_list.get(pos).getCltID());
            startActivity(intent);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void delete(int pos) {
        try {
            new CustomAlertDialog.Builder()
                    .with(this)
                    .setTitle(getResources().getString(R.string.alert))
                    .setDescription(getResources().getString(R.string.Do_you_want_to_delete))
                    .setPositiveButtonText(getResources().getString(R.string.yes))
                    .setNegativeButtonText(getResources().getString(R.string.no))
                    .isCancelable(true)
                    .setListener(this)
                    .setTag("delete")
                    .setSupplementValues(pos)
                    .show();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("delete")) {
                int pos = (int) supplementaryValues;
                CustomerCoolerUpdateTableAdapter.deleteOneRecord(cooler_list.get(pos).getClmID(), transaction_id);
                cooler_list.get(pos).setAlreadyDone("N");
                cooler_adapter.notifyItemChanged(pos);
                Toast.makeText(this, getResources().getString(R.string.Delete_successfully_done), Toast.LENGTH_SHORT).show();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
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