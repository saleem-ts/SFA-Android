package com.product.sfa.actionhistory.ImgCaptureAHHeader;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.product.sfa.R;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageMerchandisingTableAdapter;

import java.util.ArrayList;

public class ImageCaptureAhHomeActivity extends AppCompact {

    private ImageView ivBack;
    private TextView tvActivityTitle, tvCount, tvNodata;
    RecyclerView rv_Pricing;
    ImageCaptureAhHomeAdapter item_Adapter;
    private ArrayList<CaptureImageMerchandisingArrayList> item_list = new ArrayList<>();
    String fromPage, customerID, transaction_id;
    RelativeLayout rl_Back;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            CaptureImageMerchandisingTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            setContentView(R.layout.activity_image_capture_ah_home);
            getIntentValues();
            cast();
            initView();
            action();
            initRecyclerView();
            getItemData();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private void getIntentValues() {
        if (getIntent().hasExtra("fromPage")) {
            customerID = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException("No intentFlag and customerID has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customerID = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customerID);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
    }

    private void action() {
        rl_Back.setOnClickListener(view -> {
            finish();
        });
    }

    private void initView() {
        tvActivityTitle.setText(getString(R.string.AH_Image_Capture));
        if (fromPage.equals("kpi"))
        tvActivityTitle.setText(getString(R.string.KPI_Image_Capture));
    }

    private void cast() {
        View ablView = findViewById(R.id.abl_item_avilability_ah_header);
        ivBack = ablView.findViewById(R.id.iv_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        tvCount = findViewById(R.id.tv_item_header_count);
        rv_Pricing = findViewById(R.id.rv_item_avilability_ah_header);
        tvNodata = findViewById(R.id.tv_survey_header_nodata);
        rl_Back = ablView.findViewById(R.id.rl_back);
        languageManager = new LanguageManager(this);
    }

    private void initRecyclerView() {
        LinearLayoutManager linearLayoutManager;
        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                false);
        rv_Pricing.setLayoutManager(linearLayoutManager);
        item_Adapter = new ImageCaptureAhHomeAdapter(ImageCaptureAhHomeActivity.this, item_list, fromPage);
        rv_Pricing.setAdapter(item_Adapter);
    }

    private void getItemData() {
        try{
            ArrayList<CaptureImageMerchandisingArrayList> model = new ArrayList<>();
            model.addAll(CaptureImageMerchandisingTableAdapter.getItemData());
            item_list.clear();
            for (int i = 0; i < model.size(); i++) {
                CaptureImageMerchandisingArrayList list = new CaptureImageMerchandisingArrayList();
                if(languageManager.getLang().equals("en")) {
                    list.setCusName(CustomerTableAdapter.getSingleCustomerName(model.get(i).getCusID()));
                }else {
                    list.setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(model.get(i).getCusID()));
                }
                list.setCusCode(CustomerTableAdapter.getSingleCustomerCode(model.get(i).getCusID()));
                list.setCusID(model.get(i).getCusID());
                list.setDate(model.get(i).getDate());
                list.setTime(model.get(i).getDate());
                list.setTransactionID(model.get(i).getTransactionID());
                item_list.add(list);
            }
            if (item_list.size() == 0) {
                tvNodata.setVisibility(View.VISIBLE);
            } else {
                tvNodata.setVisibility(View.GONE);
            }
            item_Adapter.notifyDataSetChanged();
            tvCount.setText(String.valueOf(item_list.size()));
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(true)
                .show();
    }
}

