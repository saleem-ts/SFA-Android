package com.product.sfa.merchandisingothers.InStoreInventory;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.InStoreInventoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.InstoreInventoryDetailTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelectLocItemsKeys;
import static com.product.sfa.utils.volley.Constants.SelectLocItemsPHP;
import static com.product.sfa.utils.volley.Constants.SelectLocItemsTag;
import static com.product.sfa.utils.volley.Constants.footerLogoJson;

public class InstoreInventoryBatchActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners  {

    RelativeLayout rlBack;
    RecyclerView rvRequest;
    View albView;
    ImageView ivBack, ivClear;
    EditText et_search;
    CardView cv_spinner1, cv_spinner2;
    TextView tvActivityTitle, tvNoData;
    String BatchCount,Prd_Name,Prd_Code,PrdId,Location;

    Spinner spUom;
    private ArrayList<SpinnerDataModel> spinnerUomList;
    SpinnerAdapter spinnerUomAdapter;
    TextView tv_Location, tvCount,tv_ItemCode,tv_ItemName,tv_count;

    private ArrayList<InstoreInventoryDataModel> locItemList = new ArrayList<>();
    private ArrayList<InstoreInventoryDataModel> locItemBatchList = new ArrayList<>();
    private LocationItemBatchAdapter locationItemBatchAdapter;
    ProgressBar progressBar;


    LanguageManager languageManager;

    CustomerDataModel cusData;
    Button btnProceed;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_instore_inventory_batch);
        cast();
        getIntentValues();
        initValuesToViews();
        initCustomerRecyclerView();
        listeners();


    }


    @Override
    public void onResume() {
        super.onResume();

        locItemList.clear();
            locItemList.addAll(InstoreInventoryDetailTableAdapter.getAllProduct(PrdId));
            tv_count.setText(String.valueOf(locItemList.size()));
            locationItemBatchAdapter.notifyDataSetChanged();

    }


    private void getIntentValues() {
        if (getIntent().hasExtra("BatchCount")) {
            BatchCount = getIntent().getStringExtra("BatchCount");
            Prd_Name = getIntent().getStringExtra("Prd_Name");
            Prd_Code = getIntent().getStringExtra("Prd_Code");
            PrdId = getIntent().getStringExtra("PrdId");
            BatchCount = getIntent().getStringExtra("BatchCount");
            Location = getIntent().getStringExtra("Location");




        } else {
            throw new RuntimeException("No customerId has been send via intent");
        }
    }



    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });

        btnProceed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ArrayList<InstoreInventoryDataModel> list = new ArrayList<>();
                for (int i = 0; i < locItemList.size(); i++) {
                    InstoreInventoryDataModel model = locItemList.get(i);
                    if (!model.getAvailableQty().equals("0") )
                    {
                        list.add(model);
                    }
                }
                if (list.size()>0){
                    for (int i=0;i<list.size();i++){
                    InstoreInventoryDetailTableAdapter.updateAvailableQty(PrdId,list.get(i).getBatchNumber(),list.get(i).getAvailableQty());

                    }
                    finish();
                }else{
                    showAlertDialog("", getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.Ok), "", "");

                }

            }
        });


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

    private void initCustomerRecyclerView() {
        rvRequest = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        locationItemBatchAdapter = new LocationItemBatchAdapter(this, locItemList);
            rvRequest.setAdapter(locationItemBatchAdapter);
    }

    private void setCustomerLayoutManager() {
        rvRequest.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(String.format((String) getText(R.string.Instore_Inventory_Items)));
        tv_Location.setText(Location);
        tv_ItemCode.setText(Prd_Code);
        tv_ItemName.setText(Prd_Name);
        tvCount.setText(BatchCount + " Batches");
    }

    private void cast() {
        albView = findViewById(R.id.abl_add_item_pricing);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);

        tv_Location = findViewById(R.id.tv_Location);
        tvCount = findViewById(R.id.tv_count);
        tv_count = findViewById(R.id.tvCount);
        tv_ItemCode = findViewById(R.id.tv_ItemCode);
        tv_ItemName = findViewById(R.id.tv_ItemName);
        btnProceed = findViewById(R.id.btnProceed);
        progressBar = new ProgressBar(this);


        languageManager = new LanguageManager(this);
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}