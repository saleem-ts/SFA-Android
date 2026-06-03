package com.product.sfa.actionhistory.ItemExpiryAH.ExpiryItemList;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.actionhistory.ItemExpiryAH.ExpiryAlertAHActivity;
import com.product.sfa.actionhistory.ItemExpiryAH.ExpiryAlertAHAdapter;
import com.product.sfa.actionhistory.ItemExpiryAH.ExpiryDataAhModel;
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

public class ExpiryItemDetailAHActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    ArrayList<ExpiryDataAhModel> expiryAlertDataModels = new ArrayList<>();
    private RecyclerView rvExpiry;
    TextView tvActivityTitle, tvNodata,tvcount,tvItemCode,tvItemname,tvbatchExpiryCount,tvitemTotalcount;
    RelativeLayout rl_title,rlBack;
    ImageView ivBack;
    View albView;
    Spinner sectionSpinner;
    SpinnerAdapter spinnerAdapterSection;
    ArrayList<SpinnerDataModel> sectionList;
    ProgressBar progressBar;
    String ItemId,Itemcode,Itemname,ExpiryCount,Itemcount,range;
    private ExpiryItemListDetailAdapter expiryAlertAdapter;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_expiry_item_detail_ahactivity);
            cast();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
            Listener();
            getExpiryData();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemId")) {
            ItemId = getIntent().getStringExtra("ItemId");
            Itemcode = getIntent().getStringExtra("ItemCode");
            Itemname = getIntent().getStringExtra("ItemName");
            ExpiryCount = getIntent().getStringExtra("ExpiryCount");
            Itemcount = getIntent().getStringExtra("Itemcount");
            range = getIntent().getStringExtra("range");

        } else {
            throw new RuntimeException("No ItemId has been send via intent");
        }
    }

    private void Listener() {
        rlBack.setOnClickListener(view -> {
            finish();

        });
    }

    private void getExpiryData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + AHSalesBatchDetExpiryNotificationPhp)
                        .setListener(this)
                        .setKeys(AHSalesBatchDetExpiryNotificationKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),range,ItemId})
                        .setTag(AHSalesBatchDetExpiryNotificationTag)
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




    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.Expiry_alert_Item_Detail));
        tvItemCode.setText(Itemcode);
        tvItemname.setText(Itemname);
        tvbatchExpiryCount.setText(ExpiryCount);
        tvitemTotalcount.setText(Itemcount);

    }



    private void initCustomerRecyclerView() {
        rvExpiry = findViewById(R.id.rv_customers_ar_collection_home_history);
        setCustomerLayoutManager();
        expiryAlertAdapter = new ExpiryItemListDetailAdapter(this, expiryAlertDataModels,Itemcount,range);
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

    private void cast() {
        albView = findViewById(R.id.abl_prd_spec_comp);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvNodata = findViewById(R.id.tv_nodata_ar_collection_home_history);
        tvcount = findViewById(R.id.tv_customer_count);
        tvItemCode = findViewById(R.id.tv_item_code_good_stock_adapter);
        tvItemname = findViewById(R.id.tv_item_name_good_stock_adapter);
        tvbatchExpiryCount = findViewById(R.id.tv_number_of_batches);
        tvitemTotalcount = findViewById(R.id.tv_piece_count_adapter);
        rl_title = albView.findViewById(R.id.rl_title);
        progressBar=new ProgressBar(this);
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
            case AHSalesBatchDetExpiryNotificationTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    tvNodata.setVisibility(View.VISIBLE);
                } else {
                    try {
                        tvNodata.setVisibility(View.GONE);
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }

                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.AHSalesBatchDetExpiryNotificationJson, Constants.JSON_ARRAY_RESULT);

                        for (int i = 0; i < res.length; i++) {
                            ExpiryDataAhModel model = new ExpiryDataAhModel();
                            model.setItemCode(res[i][0]);
                            model.setBatchNo(res[i][1]);
                            model.setBatchCount(res[i][2]);
                            model.setItemUOM(res[i][3]);
                            model.setBatchQty(res[i][4]);
                            model.setExpiryDate(res[i][5]);
                            model.setExpiryDay(res[i][6]);
                            model.setInvoiceCount(res[i][7]);
                            model.setItemId(res[i][8]);
                            model.setItemName(res[i][9]);
//                            model.setBatchQty(res[i][10]);
                            expiryAlertDataModels.add(model);
                        }
                        expiryAlertAdapter.notifyDataSetChanged();
                        tvcount.setText(String.valueOf(expiryAlertDataModels.size()));
                        progressBar.dismiss();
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
            case AHExpiryNotificationTag: {
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }


            }
            break;
        }
    }
}