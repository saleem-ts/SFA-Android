package com.product.sfa.lmd.customer.customeroperation.Return;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import java.util.ArrayList;

public class ReturnHeaderActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners {

    RelativeLayout rl_Back;
    RecyclerView rvReturn;
    TextView tvActivityTittle, tvReturnNumber, tvDate, tvInvoiceNumber;
    View inventView;
    private ArrayList<ReturnDataModel> return_List = new ArrayList<>();
    private ReturnHeaderAdapter return_Adapter;

    String[] ReturnNumber = {"B123456","B657899",",B123457","B657898"};
    String[] Date = {"12-feb-2023","12-feb-2022","12-feb-2023","12-feb-2022"};
    String[] Status = {"Completed","Completed","Pending","Pending"};



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_return_header);
        cast();
        initValuesToViews();
        lisners();
        initItemsRecyclerView();
        getRequestHeaderData();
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
        inventView = findViewById(R.id.rl_return_header);
        rl_Back = inventView.findViewById(R.id.rl_back);
        tvActivityTittle = inventView.findViewById(R.id.tv_activity_title);
        tvReturnNumber = findViewById(R.id.tv_item_code_loadin_details_batch);
        tvInvoiceNumber = findViewById(R.id.tv_item_name_load_in_details_adapter);
        tvDate = findViewById(R.id.tv_trans_type_load_in_details_adapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void initValuesToViews() {
        tvActivityTittle.setText(getResources().getString(R.string.PreviousReturn));
    }

    private void lisners() {
        rl_Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void getRequestHeaderData() {
        try{
        for(int i = 0; i< ReturnNumber.length; i++)
        {
            ReturnDataModel model = new ReturnDataModel();
            model.setReturnNumber(ReturnNumber[i]);
            model.setDate(Date[i]);
            model.setStatus(Status[i]);
            return_List.add(model);
        }
        return_Adapter.notifyDataSetChanged();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void initItemsRecyclerView() {
        try{
        rvReturn = findViewById(R.id.rv_return_header);
        setCustomerLayoutManager();
        return_Adapter = new ReturnHeaderAdapter( this, return_List);
        rvReturn.setAdapter(return_Adapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void setCustomerLayoutManager() {
        rvReturn.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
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