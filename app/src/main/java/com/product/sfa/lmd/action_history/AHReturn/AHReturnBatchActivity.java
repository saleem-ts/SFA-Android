package com.product.sfa.lmd.action_history.AHReturn;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.lmd.customer.customeroperation.Return.BatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.AHScheduleReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class AHReturnBatchActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners{
    View inventView;
    RelativeLayout rl1;
    ImageView ivBack,ivSearch, ivClear, ivFilter;
    EditText etSearch;
    TextView tvTitle,tvNodata,BatchCode,BatchName,tvType,tvTotal, tvHUom, tvLUom, tvLUomCount, tvLocation;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private AHReturnBatchAdapter loadInBatchAdapter;

    RecyclerView rvItems;
    String ItemCode,ItemName,ItemId,ItemDesc;
    String Index,status,dspId;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        RouteItemsTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        AHScheduleReturnBatchTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ahreturn_batch);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        getItemData();
        listner();

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            ItemId = getIntent().getStringExtra("ItemId");
            Index = (getIntent().getStringExtra("Index"));
            dspId = (getIntent().getStringExtra("dspId"));
            status = (getIntent().getStringExtra("status"));
            ItemDesc = (getIntent().getStringExtra("ItemDesc"));

        }
        else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    private void cast() {
        try {
            inventView = findViewById(R.id.abl_customer_selection);
            rl1 = inventView.findViewById(R.id.rl_title);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            tvNodata = findViewById(R.id.tv_nodata);
            BatchCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            BatchName = findViewById(R.id.tv_item_name_load_in_details_adapter);

        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }
    private void initValuesToViews(){
        try {
            tvTitle.setText(R.string.item_details);

            BatchName.setText(ItemName);
            BatchCode.setText(ItemCode);
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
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
                .setListener(this)
                .isCancelable(false)
                .show();
    }


    private void listner(){
        rl1.setOnClickListener(view -> {
            finish();
        });


    }

    private void getItemData() {
        try {

            ArrayList<BatchArrayList> model = AHScheduleReturnBatchTableAdapter.getAllBatchDataForRtn(ItemId, dspId);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchUomId(model.get(i).getBatch_Uom());
                if (model.get(i).getBatch_Uom().equals("")) {
                    data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
                } else {
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                }
                data.setLiQty(model.get(i).getLiQty());
                data.setDspSerialId(model.get(i).getDspSerialId());
                batch_list.add(data); //saving data into arraylist

            }
            loadInBatchAdapter.notifyDataSetChanged(); //notify to the adapater
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }

    }

    private void initItemsRecylerView() {
        rvItems= findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        loadInBatchAdapter = new AHReturnBatchAdapter( this, batch_list);
        rvItems.setAdapter(loadInBatchAdapter);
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


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}