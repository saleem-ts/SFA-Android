package com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;

import java.util.ArrayList;

public class HoldAmountDetailsActivity extends AppCompact {



    private ArrayList<ARCollectionHeaderDataModel> cheq_list = new ArrayList<>();
    private HoldAmountDetailsAdapter hold_adapter;
    private RecyclerView rvItems;
    ImageView ivBack,iv_menu;
    TextView tvActivityTitle, tvAllocAmnt,tvTotAmnt,pay_mode;
    RelativeLayout rl_title,rlBack;
    View albView;
    private String customer_id;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ARCollectionHeaderTableAdapter.init(this);
        try {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_hold_amount_details);
            cast();
            initValuesToViews();
            getIntentValues();
            initCustomerRecyclerView();
            listeners();
            getCustomerChequeDataFromDB();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            tvAllocAmnt = findViewById(R.id.tv_allocation_amount);
            tvTotAmnt = findViewById(R.id.tv_outstanding_amount);
            pay_mode = findViewById(R.id.tv_alctamount_ar_collection);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("cusid")) {
            customer_id = getIntent().getStringExtra("cusid");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_intent));
        }

    }


    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.ar_hold_amount);
    }



    private void initCustomerRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items_ar_collection_list);
            setCustomerLayoutManager();
            hold_adapter = new HoldAmountDetailsAdapter(this, cheq_list);
            rvItems.setAdapter(hold_adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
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

//    private void clearData() {
//        hold_adapter.notifyDataSetChanged();
//    }

    private void listeners() {
        rlBack.setOnClickListener(view -> finish());
    }

    private void getCustomerChequeDataFromDB(){
        try {
            ArrayList<ARCollectionHeaderDataModel> item_list = new ArrayList<>();
            //item_list= ARCollectionHeaderTableAdapter.getHoldAmountDetails(customer_id);
            item_list = ARCollectionHeaderTableAdapter.getHoldAmountDetailsNew(customer_id);
            for (int i = 0; i < item_list.size(); i++) {
                ARCollectionHeaderDataModel model = new ARCollectionHeaderDataModel();
                //model.setTransactionID(item_list.get(i).getTransactionID());
                //model.setTotalBalanceAmount(item_list.get(i).getTotalBalanceAmount());
                model.setTotalCollectedAmount(item_list.get(i).getTotalCollectedAmount());
                //model.setPaymentMode(item_list.get(i).getPaymentMode());
                model.setArCollectionID(item_list.get(i).getArCollectionID());
                //model.setTransactionID(item_list.get(i).getTransactionID());
                model.setDate(item_list.get(i).getDate());
                //model.setCashSubType(item_list.get(i).getCashSubType());
                //if(!(model.getCashSubType().equals("HC")))
                cheq_list.add(model);
            }
            hold_adapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
}