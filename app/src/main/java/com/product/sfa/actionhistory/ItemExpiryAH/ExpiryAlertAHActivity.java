package com.product.sfa.actionhistory.ItemExpiryAH;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;

import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AHExpiryNotificationKeys;
import static com.product.sfa.utils.volley.Constants.AHExpiryNotificationPhp;
import static com.product.sfa.utils.volley.Constants.AHExpiryNotificationTag;
import static com.product.sfa.utils.volley.Constants.AHSalesBatchDetExpiryNotificationKeys;
import static com.product.sfa.utils.volley.Constants.AHSalesBatchDetExpiryNotificationPhp;
import static com.product.sfa.utils.volley.Constants.AHSalesBatchDetExpiryNotificationTag;
import static com.product.sfa.utils.volley.Constants.GetServicejobToolListKeys;
import static com.product.sfa.utils.volley.Constants.GetServicejobToolListPhp;
import static com.product.sfa.utils.volley.Constants.GetServicejobToolListTag;

public class ExpiryAlertAHActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    ArrayList<ExpiryDataAhModel> expiryAlertDataModels = new ArrayList<>();
    private RecyclerView rvExpiry;
    TextView tvActivityTitle, tvNodata,tvcount;
    RelativeLayout rl_title,rlBack;
    ImageView ivBack;
    View albView;
    Spinner sectionSpinner;
    SpinnerAdapter spinnerAdapterSection;
    ArrayList<SpinnerDataModel> sectionList;
    ProgressBar progressBar;
    private ExpiryAlertAHAdapter expiryAlertAdapter;
    LanguageManager languageManager;
    String sectionValue="";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_expiry_alert_ahactivity);
            cast();
            initValuesToViews();
            setSpinnerSection();
            initCustomerRecyclerView();
            getExpiryData("0");
            Listener();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void Listener() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();

            });
            sectionSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    SpinnerDataModel selectedModel = (SpinnerDataModel) parent.getItemAtPosition(position);
                     sectionValue = selectedModel.getValue();

                    expiryAlertAdapter.setSectionValue(sectionValue); // 👈 set the section
                    expiryAlertAdapter.notifyDataSetChanged();

                    // Now call your API with the selected string
                    getExpiryData(sectionValue);
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {
                    // Do nothing
                }
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getExpiryData(String sectionValue) {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + AHExpiryNotificationPhp)
                        .setListener(this)
                        .setKeys(AHExpiryNotificationKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),sectionValue,LoginSharedPref.getRotCompanyCode()})
                        .setTag(AHExpiryNotificationTag)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvNodata = findViewById(R.id.tv_nodata_ar_collection_home_history);
        tvcount = findViewById(R.id.tv_customer_count);
        rl_title = albView.findViewById(R.id.rl_title);
        sectionList = new ArrayList<SpinnerDataModel>();
        sectionSpinner = findViewById(R.id.sp_categories_ar_collection_home_history);
        new DismissKeyboard(this, findViewById(R.id.rl_ar_collection_home_history));
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        progressBar.setCancelable(false);

    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.Expiry_alert));
    }

    private void setSpinnerSection() {
        String[] sections = {
                getResources().getString(R.string.today_date),
                getResources().getString(R.string.Seven_days),
                getResources().getString(R.string.fifteen_days)
        };

        String[] dayValues = {"0", "7", "15"}; // Corresponding values for each label

        for (int i = 0; i < sections.length; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            model.setValue(dayValues[i]); // Set actual day values
            sectionList.add(model);
        }

        spinnerAdapterSection = new SpinnerAdapter(ExpiryAlertAHActivity.this, sectionList);
        sectionSpinner.setAdapter(spinnerAdapterSection);
    }


    private void initCustomerRecyclerView() {
        rvExpiry = findViewById(R.id.rv_customers_ar_collection_home_history);
        setCustomerLayoutManager();
        expiryAlertAdapter = new ExpiryAlertAHAdapter(this, expiryAlertDataModels);
        rvExpiry.setAdapter(expiryAlertAdapter);
    }


    private void setCustomerLayoutManager() {
        rvExpiry.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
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
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case AHExpiryNotificationTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    expiryAlertDataModels.clear();
                    expiryAlertAdapter.notifyDataSetChanged();
                    tvcount.setText("0");
                    tvNodata.setVisibility(View.VISIBLE);
                } else {
                    try {
                        tvNodata.setVisibility(View.GONE);
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.AHExpiryNotificationJson, Constants.JSON_ARRAY_RESULT);
                        expiryAlertDataModels.clear();
                        for (int i = 0; i < res.length; i++) {
                            ExpiryDataAhModel model = new ExpiryDataAhModel();
                            model.setRouteCode(res[i][0]);
                            model.setRouteName(res[i][1]);
                            model.setItemTotExpiryCount(res[i][2]);
                            model.setBatchCount(res[i][3]);
                            model.setItemCount(res[i][4]);
                            model.setItemUOM(res[i][5]);
                            model.setItemCode(res[i][6]);
                            model.setItemId(res[i][7]);
                            if(languageManager.equals("en")) {
                                model.setItemName(res[i][8]);
                            }else{
                                model.setItemName(res[i][9]);

                            }
                            expiryAlertDataModels.add(model);
                        }
                        expiryAlertAdapter.notifyDataSetChanged();
                        tvcount.setText(String.valueOf(expiryAlertDataModels.size()));

                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();

                        }

                    }
                    break;
                }

            }



    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case AHSalesBatchDetExpiryNotificationTag: {
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }


            }
            break;
        }





    }
}