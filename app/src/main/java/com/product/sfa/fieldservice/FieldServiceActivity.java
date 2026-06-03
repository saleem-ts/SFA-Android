package com.product.sfa.fieldservice;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.fieldservice.assettracking.assettrackingheader.AssetTrackingHeaderActivity;
import com.product.sfa.fieldservice.servicejob.ServiceJobHeaderActivity;
import com.product.sfa.fieldservice.servicerequest.ServiceRequestHeaderActivity;
import com.product.sfa.utils.multilanguage.AppCompact;

import org.checkerframework.checker.nullness.qual.NonNull;


public class FieldServiceActivity extends AppCompact {
    TextView tvActivityTitle,tvAssetTracking,tvAssetDesc,tvServiceRequest,tvServiceRequestDesc,tvServiceJob,tvServiceJobDesc;
    View ablCustomerSelection;
    RelativeLayout rlBack;
    CardView cv_Asset,cv_Sr,cv_Sj;
    ImageView ivAsset,ivSr,ivSj,iv1Arrow,iv2Arrow,iv3Arrow;
    String customer_id, transaction_id, fromPage;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_field_service);
        getIntentValues();
        cast();
        initValuesToViews();
        listener();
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

    private void cast(){
    tvActivityTitle = findViewById(R.id.tv_activity_title);
        ablCustomerSelection = findViewById(R.id.abl_customer_selection);
        rlBack = findViewById(R.id.rl_back);
        tvAssetTracking = findViewById(R.id.tv_asset_tracking);
        tvAssetDesc = findViewById(R.id.tv_asset_desc);
        tvServiceRequest = findViewById(R.id.tv_service_request);
        tvServiceRequestDesc = findViewById(R.id.tv_service_request_desc);
        tvServiceJob = findViewById(R.id.tv_service_job);
        tvServiceJobDesc = findViewById(R.id.tv_service_job_desc);
        cv_Asset = findViewById(R.id.cv_asset);
        cv_Sj = findViewById(R.id.cv_sj);
        cv_Sr = findViewById(R.id.cv_sr);
        ivAsset = findViewById(R.id.iv_asset);
        ivSj = findViewById(R.id.iv_sj);
        ivSr = findViewById(R.id.iv_sr);
        iv1Arrow = findViewById(R.id.iv1_arrow);
        iv2Arrow = findViewById(R.id.iv2_arrow);
        iv3Arrow = findViewById(R.id.iv3_arrow);
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.field_service));
    }
    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });

        cv_Asset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(FieldServiceActivity.this, AssetTrackingHeaderActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                startActivity(intent);
            }
        });

        cv_Sj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(FieldServiceActivity.this, ServiceJobHeaderActivity.class);
                startActivity(intent);
            }
        });

        cv_Sr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(FieldServiceActivity.this, ServiceRequestHeaderActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);
            }
        });


    }
}