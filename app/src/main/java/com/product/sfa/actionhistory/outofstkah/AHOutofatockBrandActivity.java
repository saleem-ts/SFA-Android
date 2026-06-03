package com.product.sfa.actionhistory.outofstkah;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.outofstk.OutOfStockHomeAdapter;
import com.product.sfa.merchandisingothers.outofstk.OutOfStockHomeArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;

import java.util.ArrayList;

public class AHOutofatockBrandActivity extends AppCompatActivity {

    private ArrayList<OutOfStockHomeArrayList> item_list = new ArrayList<>();
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rl1,rlBack;
    ImageView ivBack;
    TextView tvAppBarTitle;
    String customer_id, transaction_id,fromPage,brdId;
    private ArrayList<BrandDataModel> brand_list = new ArrayList<>();



    private AHOutOfStockBrandAdapter OutOfStockAdapter;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            BrandTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_a_h_outofatock_brand);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            getItemData();
            listener();
            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        initItemsRecylerView();
        getItemData();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("transaction_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
            brdId = getIntent().getStringExtra("brdId");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
        brdId = savedInstanceState.getString("brdId");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
        outState.putString("brdId", brdId);

    }

    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        ivBack = inventView.findViewById(R.id.iv_back);
        rlBack = inventView.findViewById(R.id.rl_back);
        languageManager = new LanguageManager(this);
    }

    private void getItemData() {

            try{
                item_list.clear();
                brand_list = BrandTableAdapter.getAllBrandsWithAhOutOfStock(brdId);
                for (int i = 0; i < brand_list.size(); i++) {
                    OutOfStockHomeArrayList model = new OutOfStockHomeArrayList();
                    if (languageManager.getLang().equals("en")) {
                        model.setBrdName(brand_list.get(i).getBrd_name());
                    } else {
                        model.setBrdName(brand_list.get(i).getBrd_name_arabic());
                    }
                    model.setBrdImage(brand_list.get(i).getBrd_img());
                    model.setBrdId(brand_list.get(i).getBrd_id());
    //                cusID = item_list.get(i).getCusID();
    //                transactionId = item_list.get(i).getTransactionId();
                    model.setCusID("");
                    model.setTransactionId("");
                    item_list.add(model);
                }
    //        for (int i =0;i<item_list.size();i++){
    //            item_list.get(i).setBrandimg(catimage[ i % catimage.length]);
    //        }
                OutOfStockAdapter.notifyDataSetChanged(); //notify to the adapater
            }catch(Exception ex) {
                ex.printStackTrace();
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
            }
    }

    private void initValuesToViews() {
        if(fromPage.equals("ahHome")){
            tvAppBarTitle.setText(getResources().getString(R.string.AH_Out_Of_Stock));
        }
        else {
            tvAppBarTitle.setText(getResources().getString(R.string.KPI_Out_Of_Stock));
        }
    }

    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_items_OutOfStk_Home);
        setCustomerLayoutManager();
        rvItems.setLayoutManager(new GridLayoutManager(this, 3));
        OutOfStockAdapter = new AHOutOfStockBrandAdapter(this, item_list,fromPage,customer_id,transaction_id);
        rvItems.setAdapter(OutOfStockAdapter);
    }

    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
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