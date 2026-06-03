package com.product.sfa.lmd.action_history.AHCustomerVist;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.lmd.action_history.AHDelivery.AHDeliveryHeaderActivity;
import com.product.sfa.lmd.action_history.AHReturn.AHReturnActivity;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

public class AHCustomerVisitHomeActivity extends AppCompatActivity {
    CardView cvInvoice, cvDelivery,
            cvArCollection, cvGoodReturn;
    TextView tvActivityTitle,tvCusVisitsCount,tv_start_time,tv_exit_time,tv_customer_name,tv_customer_id;
    RelativeLayout rlTitle;
    View albView,inventView;
    public ProgressBar progressBar;
    String cus_id,customer_name,customer_code,cus_start_datetime,cus_end_datetime,fromPage,customer_nameArabic;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try{
        setContentView(R.layout.activity_ahcustomer_visit_home);
        cast();
        getIntentValues();
        initValuesToViews();
        listeners();
        } catch (Exception ex) {
            ex.printStackTrace();
          }

    }
    private void listeners() {
        rlTitle.setOnClickListener(view -> {
            finish();
        });
//        cvLoadIn.setOnClickListener(view -> {
//            Intent intent = new Intent(AHCustomerVisitHomeActivity.this, LoadInHomeAHActivity.class);
//            startActivity(intent);
//
//        });
        cvGoodReturn.setOnClickListener(view -> {
            Intent intent = new Intent(AHCustomerVisitHomeActivity.this, AHReturnActivity.class);
            intent.putExtra("fromPage", "cusvisit");
            intent.putExtra("cus_id", cus_id);
            startActivity(intent);
        });
//        cvLoadOut.setOnClickListener(view -> {
//            Intent intent = new Intent(AHCustomerVisitHomeActivity.this, AHLoadOutActivity.class);
//            startActivity(intent);
//        });
        cvDelivery.setOnClickListener(view -> {
            Intent intent = new Intent(AHCustomerVisitHomeActivity.this, AHDeliveryHeaderActivity.class);
            intent.putExtra("fromPage", "cusvisit");
            intent.putExtra("cus_id", cus_id);
            startActivity(intent);
        });
    }

    private void cast() {
        inventView =findViewById(R.id.customer_operation_container);
        albView = findViewById(R.id.abl_customer_selection);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlTitle = albView.findViewById(R.id.rl_back);
        tv_customer_id = inventView.findViewById(R.id.tv_customer_id);
        tv_customer_name = inventView.findViewById(R.id.tv_customer_name);
        tv_start_time = findViewById(R.id.tv_start_time);
        tv_exit_time = findViewById(R.id.tv_exit_time);
        cvInvoice = findViewById(R.id.cv_invoice_action_history);
        tvCusVisitsCount = findViewById(R.id.tv_customer_visit_count);
        cvDelivery = findViewById(R.id.cv_cs_delivery_action_history);
        cvArCollection = findViewById(R.id.cv_ar_action_history);
        cvGoodReturn = findViewById(R.id.cv_rework_action_history);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.ah_Customer_visit));
        tv_customer_id.setText(customer_code);
        if(languageManager.getLang().equals("en"))
            tv_customer_name.setText(customer_name);
        else
            tv_customer_name.setText(customer_nameArabic);
        DateTimeModel dateTimeModel2 = new DateTimeModel();
        dateTimeModel2.setValue(cus_start_datetime);
        dateTimeModel2.setFromFormat("yyyyMMdd hh:mm:ss");
        dateTimeModel2.setToFormat(DateTimeModel.HH_MM2);

        DateTimeModel dateTimeModel3 = new DateTimeModel();
        dateTimeModel3.setValue(cus_end_datetime);
        dateTimeModel3.setFromFormat("yyyyMMdd hh:mm:ss");
        dateTimeModel3.setToFormat(DateTimeModel.HH_MM2);

        tv_start_time.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2));
        tv_exit_time.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel3));

        cvArCollection.setEnabled(false);
        cvArCollection.setAlpha(0.5f);
        cvInvoice.setEnabled(false);
        cvInvoice.setAlpha(0.5f);

    }
    @Override
    public void onBackPressed() {
        finish();
    }
    private void getIntentValues() {

        if (getIntent().hasExtra("cus_id")) {
            cus_id = getIntent().getStringExtra("cus_id");
            cus_start_datetime = getIntent().getStringExtra("cus_start_datetime");
            cus_end_datetime = getIntent().getStringExtra("cus_end_datetime");
            customer_name = getIntent().getStringExtra("customer_name");
            customer_code = getIntent().getStringExtra("customer_code");
            fromPage = getIntent().getStringExtra("fromPage");
            customer_nameArabic = getIntent().getStringExtra("customer_nameArabic");


        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cus_id = savedInstanceState.getString("cus_id");
        cus_start_datetime = savedInstanceState.getString("cus_start_datetime");
        cus_end_datetime = savedInstanceState.getString("cus_end_datetime");
        customer_name = savedInstanceState.getString("customer_name");
        customer_code = savedInstanceState.getString("customer_code");
        fromPage = savedInstanceState.getString("fromPage");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("cus_id", cus_id);
        outState.putString("cus_start_datetime", cus_start_datetime);
        outState.putString("cus_end_datetime", cus_end_datetime);
        outState.putString("customer_name", customer_name);
        outState.putString("customer_code", customer_code);
        outState.putString("fromPage", fromPage);

    }
}