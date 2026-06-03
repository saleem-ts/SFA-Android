package com.product.sfa.KPIs.VantoVan;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.KPIs.InvoicesKPI.InvoiceBatchKPIAdapter;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.KPIBatchDetailsTableAdapter;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

public class VantoVanBatchKPIActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    View inventView;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty,tvSpec;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private VantoVanBatchKPIAdapter BatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvHUom,tvLUom,tvLUomVal,tvItemDesc,tvItemLabel;
    String itemid,itemcode,itemname,transaction_id,spec;
    ProgressBar progressBar;
    private RecyclerView rvItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        KPIBatchDetailsTableAdapter.init(this);
        setContentView(R.layout.activity_invoice_batch_kpibatch);
        getIntentvalue();
        cast();
        initvaluestoview();
        batchrecyclerview();
        getItemdata();
        listeners();
    }

    private void listeners() {
        rl1.setOnClickListener(view -> {
            finish();
        });
    }

    private void getItemdata() {

        ArrayList<BatchArrayList> model = KPIBatchDetailsTableAdapter.getAllBatchDetailsDataByID(itemid,transaction_id);
        for (int i = 0; i < model.size(); i++) {
            BatchArrayList data = new BatchArrayList();
            data.setBatch_Code(model.get(i).getBatch_Code());
            data.setBatch_Date(model.get(i).getBatch_Date());
//            data.setBatch_Uom(model.get(i).getBatch_Uom());
//            data.setItemId(model.get(i).getItemId());

            data.setOrderedQty(model.get(i).getOrderedQty());

            batch_list.add(data); //saving data into arraylist

        }
        BatchAdapter.notifyDataSetChanged(); //notify to the adapater

    }

    private void batchrecyclerview() {
        rvItems = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        BatchAdapter = new VantoVanBatchKPIAdapter(this, batch_list);
        rvItems.setAdapter(BatchAdapter);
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

    private void initvaluestoview() {
        tvItemCode.setText(itemcode);
        tvItemName.setText(itemname);
        tvTitle.setText(getResources().getString(R.string.item_detail));
        if(spec.equals("Y")){
            tvSpec.setVisibility(View.VISIBLE);
            tvSpec.setBackground(getResources().getDrawable(R.drawable.batch_bg));
            tvSpec.setTextColor(getResources().getColor(R.color.white));
            tvSpec.setText(R.string.batch);
            tvItemLabel.setText(getResources().getString(R.string.Batch_No_Exp));
        }else if(spec.equals("S")){
            tvSpec.setVisibility(View.VISIBLE);
            tvSpec.setBackground(getResources().getDrawable(R.drawable.batch_serial));
            tvSpec.setTextColor(getResources().getColor(R.color.white));
            tvSpec.setText(R.string.serial);
            tvItemLabel.setText(getResources().getString(R.string.serial_no));

        }else {
            tvSpec.setVisibility(View.GONE);
        }

    }

    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        tvNodata = findViewById(R.id.tv_nodata_cc_prd_list);
        tvTotal = findViewById(R.id.tv_total_load_qty_Uom_count);
        tvHUom = findViewById(R.id.tv_total_load_qty_Uom);
        tvLUom = findViewById(R.id.tv_total_load_qty_Uom1);
        tvLUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
        tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
        tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
        tvItemDesc = findViewById(R.id.tv_item_desc_load_in_details_adapter);
        tvHUomName = findViewById(R.id.tv_higher_uom_name_batch);
        tvLowerUomName = findViewById(R.id.tv_lower_uom_name_batch);
        tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_batch);
        tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_batch);
        tvSpec = findViewById(R.id.tv_batch_serial);
        tvItemLabel = findViewById(R.id.tv_item);
        progressBar=new ProgressBar(this);

    }

    private void getIntentvalue() {
        if (getIntent().hasExtra("ItemID")) {
            itemid = getIntent().getStringExtra("ItemID");
            itemcode = getIntent().getStringExtra("ItemCode");
            itemname = getIntent().getStringExtra("ItemName");
            spec = getIntent().getStringExtra("spec");
            transaction_id = getIntent().getStringExtra("transferID");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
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