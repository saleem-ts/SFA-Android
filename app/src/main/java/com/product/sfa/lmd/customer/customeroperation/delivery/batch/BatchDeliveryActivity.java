package com.product.sfa.lmd.customer.customeroperation.delivery.batch;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;

import java.util.ArrayList;

public class BatchDeliveryActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners {
    View ablView;
    RelativeLayout rl_back;
    LanguageManager languageManager;
    ProgressBar progressBar;
    private LogFile logFile;
    TextView tvActivityTitle;
    RecyclerView rvItems;

    private BatchDeliveryAdapter batchDeliveryAdapter;
    private ArrayList<BatchArrayList> itemList= new ArrayList<>();

    String[] BatchCode = {"Batch1","Batch2"};
    String[] ExpDate = {"16/12/82024","31/12/2024"};
    String[] SysUom = {"Pcs","Pcs"};
    String[] SysQty = {"50","65"};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_batch_delivery);
        cast();
        getIntentValues();
        initValuesToViews();
        initItemsRecylerView();
        listners();
        getItemData();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    private void cast() {
        try{
        ablView = findViewById(R.id.abl_customer_selection);
        rl_back = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        progressBar = new ProgressBar(this);
        logFile = new LogFile(this);
        languageManager=new LanguageManager(this);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    private void getIntentValues() {
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.item_detail));
    }

    private void initItemsRecylerView() {
        try{
        rvItems = findViewById(R.id.rv_items);
        rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        batchDeliveryAdapter = new BatchDeliveryAdapter(this, itemList);
        rvItems.setAdapter(batchDeliveryAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    private void listners() {
        rl_back.setOnClickListener(view -> {
            finish();
        });
    }

    private void getItemData() {
        try{
        for(int i=0;i< BatchCode.length;i++)
        {
            BatchArrayList model = new BatchArrayList();
            model.setBatchCode(BatchCode[i]);
            model.setExpDate(ExpDate[i]);
            model.setSysUom(SysUom[i]);
            model.setSysQty(SysQty[i]);
            itemList.add(model); //saving data into arraylist
        }
        batchDeliveryAdapter.notifyDataSetChanged();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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
                .setListener(this)
                .isCancelable(true)
                .show();
    }
}