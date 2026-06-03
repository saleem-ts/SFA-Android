package com.product.sfa.lmd.action_history.AHReturn;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.serial.SerialBatchDataModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.AHScheduleReturnSerialTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHReturnSerialActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners{
    RelativeLayout rl_Back;
    RecyclerView rvSerialBatch;
    TextView tvActivityTittle, tvItemCode, tvItemName;
    TextView tvItemDesc,tvPcCount,tvHUomName, tvHUomQty, tvLowerUomName, tvLuomQty,tvUom;
    View inventView;
    Button btn_Done;
    String sysHigherQty,sysLowerQty,sysHigherUom,sysLowerUom;
    int totalQty = 0,totalQtyLower=0;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    String Index,ItemName, ItemCode,itemId,dspId,status,lineNumber,ItemDesc;
    private ArrayList<GoodReturnSerialDataModel> serial_batch_List = new ArrayList<>();
    private AHReturnSerialAdapter serial_batch_Adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AHScheduleReturnSerialTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ahreturn_serial);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecyclerView();
        lisners();
//        getRequestHeaderData();
        rvSerialBatch.scrollToPosition(0);
        getRequestHeaderDataPagination(1,"normal");
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            itemId = getIntent().getStringExtra("itemId");
            Index = (getIntent().getStringExtra("Index"));
            dspId = (getIntent().getStringExtra("dspId"));
            ItemDesc = (getIntent().getStringExtra("ItemDesc"));
            sysHigherQty = (getIntent().getStringExtra("reqQty"));
            sysLowerQty = (getIntent().getStringExtra("reqLQty"));
            sysLowerUom = (getIntent().getStringExtra("reqLUom"));
            sysHigherUom = (getIntent().getStringExtra("reqUom"));

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        ItemCode = savedInstanceState.getString("ItemCode");
        ItemName = savedInstanceState.getString("ItemName");
        itemId = savedInstanceState.getString("itemId");
        Index = savedInstanceState.getString("Index");
        dspId = savedInstanceState.getString("dspId");
        ItemDesc = savedInstanceState.getString("ItemDesc");
        sysHigherQty = savedInstanceState.getString("reqQty");
        sysLowerQty = savedInstanceState.getString("reqLQty");
        sysLowerUom = savedInstanceState.getString("reqLUom");
        sysHigherUom = savedInstanceState.getString("reqUom");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("ItemCode", ItemCode);
        outState.putString("ItemName", ItemName);
        outState.putString("itemId", itemId);
        outState.putString("Index", Index);
        outState.putString("dspId", dspId);
        outState.putString("status", status);
        outState.putString("lineNumber", lineNumber);
        outState.putString("ItemDesc", ItemDesc);
        outState.putString("reqQty", sysHigherQty);
        outState.putString("reqLQty", sysLowerQty);
        outState.putString("reqLUom", sysLowerUom);
        outState.putString("reqUom", sysHigherUom);
    }

    private void cast() {
        try {
            inventView = findViewById(R.id.abl_customer_selection);
            rl_Back = inventView.findViewById(R.id.rl_back);
            tvActivityTittle = inventView.findViewById(R.id.tv_activity_title);
            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
            tvItemDesc = findViewById(R.id.tv_item_desc_load_in_details_adapter);
            btn_Done = findViewById(R.id.btn_done_loadin_batch);
            tvPcCount = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvHUomName = findViewById(R.id.tv_higher_uom_name_serial);
            tvLowerUomName = findViewById(R.id.tv_lower_uom_name_serial);
            tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_serial);
            tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_serial);
            tvUom = findViewById(R.id.tv_total_load_qty_Uom);
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), getString(R.string.ok), "", "",null);

        }

    }

    private void initValuesToViews() {

        try {
            tvActivityTittle.setText(R.string.item_details);
            tvItemCode.setText(ItemCode);
            tvItemName.setText(ItemName);
            tvItemDesc.setText(ItemDesc);
            tvHUomName.setText("");
            tvHUomQty.setText("");
            tvLowerUomName.setText("");
            tvLuomQty.setText("");
            int serialDataCount = AHScheduleReturnSerialTableAdapter.getSerialDataCount(itemId,dspId);
            tvPcCount.setText(String.valueOf(serialDataCount));

//            totalQty = Integer.parseInt(sysHigherQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom));
//            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
//            if (Integer.parseInt(sysHigherQty) > 0) {
//
//                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);
//
//                if (sysHigherUom.equals(uomId)) {
//
//                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);
//                } else {
//
//                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);
//                    tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + sysHigherQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
//                }
//            }
//            else
//            {
//                tvHUomName.setText("");
//                tvHUomQty.setText("");
//            }
//
//            totalQtyLower = Integer.parseInt(sysLowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom));
//
//            if (Integer.parseInt(sysLowerQty) > 0) {
//
//                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);
//
//                if (sysHigherUom.equals(uomId)) {
//
//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);
//                } else {
//
//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);
//                    tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + sysLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
//                }
//            }
//            else
//            {
//                tvLowerUomName.setText("");
//                tvLuomQty.setText("");
//            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), getString(R.string.ok), "", "",null);
        }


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
                .setListener(this)
                .isCancelable(false)
                .show();
    }


    private void lisners() {
        rl_Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        btn_Done.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        rvSerialBatch.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                // Check if the last item is visible
                int lastVisibleItemPosition = layoutManager.findLastCompletelyVisibleItemPosition();
                int itemCount = layoutManager.getItemCount();
                if (lastVisibleItemPosition == itemCount - 1) {
                    // End of list is reached
                    // Perform the desired action here
                    if (stopFunctionCall.equals("0")) {
                        progressFlag = "1";
                        i++;

                        getRequestHeaderDataPagination( i, "scroll");

                    }
                }


            }

            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                switch (newState) {
                    case RecyclerView.SCROLL_STATE_IDLE:
                        //The RecyclerView is not scrolling
//                        btn_Done.setAlpha(1.0f);
//                        btn_Done.setEnabled(true);

                        break;
                    case RecyclerView.SCROLL_STATE_DRAGGING:
                        //Scrolling now
//                        btn_Done.setAlpha(0.5f);
//                        btn_Done.setEnabled(false);

                        break;
                    case RecyclerView.SCROLL_STATE_SETTLING:
                        //Scroll Settling
//                        btn_Done.setAlpha(0.5f);
//                        btn_Done.setEnabled(false);

                        break;
                }
            }
        });
    }


    private void getRequestHeaderData() {
        try {
            ArrayList<SerialBatchDataModel> list = AHScheduleReturnSerialTableAdapter.getAllSerialDataReturn(itemId, dspId);
            for (int i = 0; i < list.size(); i++) {
                GoodReturnSerialDataModel model = new GoodReturnSerialDataModel();
                model.setBatchCode(list.get(i).getBatchCode());
                model.setBatchDate(list.get(i).getBatchDate());
                model.setChecked(list.get(i).getChecked());
                model.setDspSerialId(list.get(i).getDspSerialId());
                serial_batch_List.add(model);
            }

            serial_batch_Adapter.notifyDataSetChanged();
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }

    private void initItemsRecyclerView() {
        rvSerialBatch = findViewById(R.id.rv_items);
//        setCustomerLayoutManager();

        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvSerialBatch.setLayoutManager(layoutManager);
        serial_batch_Adapter = new AHReturnSerialAdapter( this, serial_batch_List);
        rvSerialBatch.setAdapter(serial_batch_Adapter);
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
    private void getRequestHeaderDataPagination(int count,String type) {

        if (type.equals("normal")) {
            serial_batch_List.clear();
        }
        ArrayList<SerialBatchDataModel> model = AHScheduleReturnSerialTableAdapter.getAllBatchDataPagination(itemId, dspId,count);

        for (int i = 0; i < model.size(); i++) {
            GoodReturnSerialDataModel data = new GoodReturnSerialDataModel();
            data.setBatchCode(model.get(i).getBatchCode());
            data.setBatchDate(model.get(i).getBatchDate());
            data.setChecked("Y");

            data.setDspSerialId(model.get(i).getDspSerialId());
            serial_batch_List.add(data); //saving data into arraylist

        }
        serial_batch_Adapter.notifyDataSetChanged();
//        checkedCount();
//        updateTotal();

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}