package com.product.sfa.lmd.customer.customeroperation.Return.Serial;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import java.util.ArrayList;

public class ReturnSerialActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners {

    RelativeLayout rl_Back;
    RecyclerView rvSerialBatch;
    TextView tvActivityTittle, tvItemCode, tvItemName, tvCategory, tvPcCount;
    View inventView;
    ImageView iv_un_checked;
    String Checked="N";
    Button btn_Done;
    private ArrayList<ReturnSerialDataModel> serial_batch_List = new ArrayList<>();
    private ReturnSerialAdapter serial_batch_Adapter;

    String[] batchCode = {"B123456","B657899"};
    String[] batchDate = {"12/12/2023","1/1/2023"};
    String[] checked = {"N","N"};



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_return_serial);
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
        inventView = findViewById(R.id.abl_customer_selection);
        rl_Back = inventView.findViewById(R.id.rl_back);
        tvActivityTittle = inventView.findViewById(R.id.tv_activity_title);
        tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
        tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
        tvCategory = findViewById(R.id.tv_trans_type_load_in_details_adapter);
        iv_un_checked = findViewById(R.id.iv_un_checked);
        btn_Done = findViewById(R.id.btn_done_loadin_batch);
        tvPcCount = findViewById(R.id.tv_total_load_qty_Uom_count);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void initValuesToViews() {
        tvActivityTittle.setText("Item Details");
    }

    private void lisners() {
        try{
        rl_Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        iv_un_checked.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (Checked.equals("N")) {
                    Checked = "Y";
                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.checked));
                    ArrayList<ReturnSerialDataModel> list = new ArrayList<>();
                    for (int i = 0; i < serial_batch_List.size(); i++) {
                        ReturnSerialDataModel model = serial_batch_List.get(i);
                        model.setChecked("Y");
                        //serial_batch_Adapter.notifyItemChanged(i);
                        // adapter.updateList(item_list);
                    }
                    serial_batch_Adapter.notifyDataSetChanged();
                }
                else{
                    Checked = "N";

                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
                    ArrayList<ReturnSerialDataModel> list = new ArrayList<>();
                    for (int i = 0; i < serial_batch_List.size(); i++) {
                        ReturnSerialDataModel model = serial_batch_List.get(i);
                        model.setChecked("N");
                        //serial_batch_Adapter.notifyItemChanged(i);
                        // adapter.updateList(item_list);
                    }
                    serial_batch_Adapter.notifyDataSetChanged();

                }}
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getRequestHeaderData() {
        try{
        for(int i = 0; i< batchCode.length; i++)
        {
            ReturnSerialDataModel model = new ReturnSerialDataModel();
            model.setBatchCode(batchCode[i]);
            model.setBatchDate(batchDate[i]);
            model.setChecked(checked[i]);
            serial_batch_List.add(model);
        }
        serial_batch_Adapter.notifyDataSetChanged();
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
        rvSerialBatch = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        serial_batch_Adapter = new ReturnSerialAdapter( this, serial_batch_List);
        rvSerialBatch.setAdapter(serial_batch_Adapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void setCustomerLayoutManager() {
        rvSerialBatch.setLayoutManager(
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