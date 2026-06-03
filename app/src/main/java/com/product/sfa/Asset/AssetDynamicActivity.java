package com.product.sfa.Asset;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.Asset.DeliverNewAsset.DeliverNewAssetActivity;
import com.product.sfa.Asset.Return.AssetReturnActivity;
import com.product.sfa.R;
import com.product.sfa.fieldservice.assettracking.assettrackingheader.AssetTrackingHeaderActivity;
import com.product.sfa.fieldservice.dynamic.DynamicListener;
import com.product.sfa.fieldservice.servicejob.ServiceJobHeaderActivity;
import com.product.sfa.fieldservice.servicerequest.ServiceRequestHeaderActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderNewTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceRequestHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerCoolerUpdateTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AssetDynamicActivity extends AppCompact implements DynamicListener {
    TextView tvActivityTitle,tvAssetTracking,tvAssetDesc,tvServiceRequest,tvServiceRequestDesc,tvServiceJob,tvServiceJobDesc;
    View ablCustomerSelection;
    RelativeLayout rlBack;
    CardView cv_Asset,cv_Sr,cv_Sj;
    ImageView ivAsset,ivSr,ivSj,iv1Arrow,iv2Arrow,iv3Arrow;
    String customer_id, transaction_id_backup,transaction_id, fromPage, customer_code, customer_name,transaction_count,customer_arabic ;

    RecyclerView rv_dynamic;
    RecyclerView.LayoutManager layoutManager;
    DynamicAssetAdapter dynamicHomeAdaptor;
    private ArrayList<DynamicArrayList> dynamicArrayLists = new ArrayList<>();
    CustomerDataModel cusData;
    LanguageManager languageManager;
    public void setDynamicRv() {
        rv_dynamic = findViewById(R.id.rv_dynamic);
        layoutManager = new LinearLayoutManager(this,
                LinearLayoutManager.VERTICAL,
                false) {
        };
        rv_dynamic.setHasFixedSize(true);
        rv_dynamic.setLayoutManager(layoutManager);
        dynamicHomeAdaptor = new DynamicAssetAdapter(this, dynamicArrayLists);
        rv_dynamic.setAdapter(dynamicHomeAdaptor);



    }




    private void setInitData() {
        dynamicArrayLists.clear();
        String[] name = {getResources().getString(R.string.Deliver_asset), getResources().getString(R.string.Return_asset), getResources().getString(R.string.assetTracking)};
        String[] id = {"1", "2", "3"};
        int[] img = {R.drawable.asset_deliver, R.drawable.assets_customer, R.drawable.asset_tracking};
        String[] desc = {getResources().getString(R.string.Deliver_asset_desc),
                getResources().getString(R.string.Return_asset_desc),
                getResources().getString(R.string.asset_tracking_desc)};
        for (int i = 0; i < id.length; i++) {
            DynamicArrayList list = new DynamicArrayList();
            list.setDone(false);
            list.setEnable(false);
            list.setMand(false);
            list.setVisible(true);
            list.setFnName(name[i]);
            list.setDesc(desc[i]);
            list.setId(id[i]);
            list.setImg(img[i]);
            dynamicArrayLists.add(list);
        }


       // cusData = CustomerTableAdapter.getFieldService(customer_id);
        //  setButtonDisable();
       // String value =(cusData.getRcs_FSFeatures());
       String value =CustomerTableAdapter.getAssetFeatures(customer_id);;

        String[] mand = value.split("\\s*-\\s*");


        if (value.contains("AD")){
            dynamicArrayLists.get(0).setEnable(true);
            dynamicArrayLists.get(0).setVisible(true);
        }
        else{
            dynamicArrayLists.get(0).setEnable(false);
            dynamicArrayLists.get(0).setVisible(false);
        }
        if (value.contains("AR")){
            dynamicArrayLists.get(1).setEnable(true);
            dynamicArrayLists.get(1).setVisible(true);
        }
        else{
            dynamicArrayLists.get(1).setEnable(false);
            dynamicArrayLists.get(1).setVisible(false);
        }

        if (value.contains("AT")){
            dynamicArrayLists.get(2).setEnable(true);
            dynamicArrayLists.get(2).setVisible(true);
        }
        else{
            dynamicArrayLists.get(2).setEnable(false);
            dynamicArrayLists.get(2).setVisible(false);
        }

        dynamicHomeAdaptor.updateList(filterByVisibility());
    }


    private ArrayList<DynamicArrayList> filterByVisibility() {
        ArrayList<DynamicArrayList> Alist = new ArrayList<>();
        for (int i = 0; i < dynamicArrayLists.size(); i++) {
            if (dynamicArrayLists.get(i).isVisible) {
                Alist.add(dynamicArrayLists.get(i));
            }
        }
        return Alist;
    }



    @Override
    public void onBackPressed() {

//        Intent intent = new Intent(FieldServiceDynamicActivity.this, CustomerOperationDynamicActivity.class);
//        intent.putExtra("customer_id", customer_id);
//        intent.putExtra("customer_code", customer_code);
//        intent.putExtra("customer_name", customer_name);
//        intent.putExtra("transaction_count", transaction_count);
//        intent.putExtra("transaction_id", transaction_id);
//        intent.putExtra("customer_arabic", customer_arabic);
//        startActivity(intent);
        finish();
    }

    @Override
    public void OnClick(String id) {
        switch (id){
//            case "1":{
//                Intent intent = new Intent(AssetDynamicActivity.this, AssetTrackingHeaderActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
////                intent.putExtra("alreadyDone", "");
//                intent.putExtra("fromPage", "customerOperation");
//                intent.putExtra("customer_code", customer_code);
//                intent.putExtra("customer_name", customer_name);
//                intent.putExtra("transaction_count", transaction_count);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("customer_arabic", customer_arabic);
//                startActivity(intent);
//            }break;
//            case "3":{
//                Intent intent = new Intent(AssetDynamicActivity.this, ServiceJobHeaderActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                startActivity(intent);
//            }break;
            case "1":{
                Intent intent = new Intent(AssetDynamicActivity.this, DeliverNewAssetActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("customer_code", customer_code);
//                intent.putExtra("customer_name", customer_name);
//                intent.putExtra("transaction_count", transaction_count);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("customer_arabic", customer_arabic);
                startActivity(intent);
            }break;
            case "2":{
                Intent intent = new Intent(AssetDynamicActivity.this, AssetReturnActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("customer_code", customer_code);
//                intent.putExtra("customer_name", customer_name);
//                intent.putExtra("transaction_count", transaction_count);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("customer_arabic", customer_arabic);
                startActivity(intent);
            }break;
            case "3":{
                Intent intent = new Intent(AssetDynamicActivity.this, AssetTrackingHeaderActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", "customerOperation");
                intent.putExtra("customer_code", customer_code);
                intent.putExtra("customer_name", customer_name);
                intent.putExtra("transaction_count", transaction_count);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("customer_arabic", customer_arabic);
//                intent.putExtra("customer_code", customer_code);
//                intent.putExtra("customer_name", customer_name);
//                intent.putExtra("transaction_count", transaction_count);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("customer_arabic", customer_arabic);
                startActivity(intent);
            }break;

        }
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            CustomerTableAdapter.init(this);
            ServiceJobHeaderNewTableAdapter.init(this);
            ServiceRequestHeaderTableAdapter.init(this);
            CustomerCoolerUpdateTableAdapter.init(this);
            CustomerTransactionMasterTableAdapter.init(this);
            setContentView(R.layout.activity_asset_dynamic);
            getIntentValues();
            cast();
            initValuesToViews();
            setDynamicRv();
            setInitData();
            listener();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        setInitData();

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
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
        languageManager = new LanguageManager(this);
//        tvAssetTracking = findViewById(R.id.tv_asset_tracking);
//        tvAssetDesc = findViewById(R.id.tv_asset_desc);
//        tvServiceRequest = findViewById(R.id.tv_service_request);
//        tvServiceRequestDesc = findViewById(R.id.tv_service_request_desc);
//        tvServiceJob = findViewById(R.id.tv_service_job);
//        tvServiceJobDesc = findViewById(R.id.tv_service_job_desc);
//        cv_Asset = findViewById(R.id.cv_asset);
//        cv_Sj = findViewById(R.id.cv_sj);
//        cv_Sr = findViewById(R.id.cv_sr);
//        ivAsset = findViewById(R.id.iv_asset);
//        ivSj = findViewById(R.id.iv_sj);
//        ivSr = findViewById(R.id.iv_sr);
//        iv1Arrow = findViewById(R.id.iv1_arrow);
//        iv2Arrow = findViewById(R.id.iv2_arrow);
//        iv3Arrow = findViewById(R.id.iv3_arrow);
    }
    private void initValuesToViews() {
        String name;
        if(languageManager.getLang().equals("en"))
            name= CustomerTransactionMasterTableAdapter.getTRN_NameFromId("13");
        else
            name= CustomerTransactionMasterTableAdapter.getArabicTRN_NameFromId("13");
        tvActivityTitle.setText(name);
    }
    private void listener() {
        rlBack.setOnClickListener(view -> {
//            Intent intent = new Intent(FieldServiceDynamicActivity.this, CustomerOperationDynamicActivity.class);
//            intent.putExtra("customer_id", customer_id);
//            intent.putExtra("customer_code", customer_code);
//            intent.putExtra("customer_name", customer_name);
//            intent.putExtra("transaction_count", transaction_count);
//            intent.putExtra("transaction_id", transaction_id);
//            intent.putExtra("customer_arabic", customer_arabic);
//            startActivity(intent);
            finish();
        });

//        cv_Asset.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(FieldServiceDynamicActivity.this, CoolersActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage", fromPage);
//                startActivity(intent);
//            }
//        });

//        cv_Sj.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(FieldServiceDynamicActivity.this, ServiceJobHeaderActivity.class);
//                startActivity(intent);
//            }
//        });
//
//        cv_Sr.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(FieldServiceDynamicActivity.this, ServiceRequestHeaderActivity.class);
//                startActivity(intent);
//            }
//        });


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
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(false)
                .show();
    }
}