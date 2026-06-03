package com.product.sfa.actionhistory.invreconfirmation.serial;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvRTemporaryBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class InvReconfirmSerialAHActivity extends AppCompatActivity  implements  CustomAlertDialog.OnAlertButtonClickListeners {

    View inventView;
    RelativeLayout rl1,rlReason,rlAddBatch;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty,tvSysQtyHeading,tvAdjQtyHeading;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private InvReconfirmSerialAHAdapter serialAHAdapter;
    Button btDone;
    String ItemID,ItemCode,ItemName,currHQty,currLQty,currHUom,currLUom,phyHQty,phyLQty,phyHUom,phyLUom,descHQty,descLQty,descHUom,descLUom,index,pos;
    TextView tvHUom;
    TextView tvLUom;
    TextView tvLUomVal;
    TextView tvItemCode;
    TextView tvItemName;
    TextView tvItemDesc;
    TextView tvType;
    TextView tvLocation;
    String spec,headerId;
    LinearLayout llPromotionType,llQtySection;
    RecyclerView rvItems;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            InvRTemporaryBatchTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_inv_reconfirm_serial_ahactivity);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            listner();
            rvItems.scrollToPosition(0);
            getItemDataPagination( 1,"normal");
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }



    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemID = getIntent().getStringExtra("ItemID");
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            currHQty = getIntent().getStringExtra("currHQty");
            currLQty = getIntent().getStringExtra("currLQty");
            currHUom = getIntent().getStringExtra("currHUom");
            currLUom = (getIntent().getStringExtra("currLUom"));
            phyHQty = (getIntent().getStringExtra("phyHQty"));
            phyLQty = (getIntent().getStringExtra("phyLQty"));
            phyHUom = (getIntent().getStringExtra("phyHUom"));
            phyLUom = (getIntent().getStringExtra("phyLUom"));
            descHQty = (getIntent().getStringExtra("descHQty"));
            descLQty = (getIntent().getStringExtra("descLQty"));
            descHUom = (getIntent().getStringExtra("descHUom"));
            descLUom = (getIntent().getStringExtra("descLUom"));
            index = (getIntent().getStringExtra("index"));
            pos = (getIntent().getStringExtra("pos"));
            spec = (getIntent().getStringExtra("spec"));
            headerId = (getIntent().getStringExtra("headerId"));

        }
        else {
            throw new RuntimeException("No ItemCode has been send via intent");
        }

    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void cast() {
        try {
            inventView = findViewById(R.id.abl_customer_selection);
            rl1 = inventView.findViewById(R.id.rl_title);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            tvNodata = findViewById(R.id.tv_nodata);
            tvTotal = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvHUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvLUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvLUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
            btDone = findViewById(R.id.btn_done_loadin_batch);
            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
            tvItemDesc = findViewById(R.id.tv_item_desc_load_in_details_adapter);
            tvType = findViewById(R.id.tv_trans_load_in_details_adapter);
            llPromotionType = findViewById(R.id.li_promotion_type);
            tvLocation = findViewById(R.id.tv_trans_type_load_in_details_adapter);
            tvHUomName = findViewById(R.id.tv_higher_uom_name_batch);
            tvLowerUomName = findViewById(R.id.tv_lower_uom_name_batch);
            tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_batch);
            tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_batch);
            llQtySection = findViewById(R.id.ll_qty_section);
            //sp_Reason = findViewById(R.id.sp_Reason);
            rlReason = findViewById(R.id.rl_reason);
            ivReason = findViewById(R.id.iv_reason);
            rlAddBatch = findViewById(R.id.rl_add_batch);
            tvSysQtyHeading = findViewById(R.id.sys_qty);
            tvAdjQtyHeading = findViewById(R.id.fin_qty);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert)
                    , String.valueOf(e), getResources().getString(R.string.ok)
                    , "", "","");
        }


    }

    private void initValuesToViews(){
//        try {
        tvTitle.setText(R.string.inv_reconfirmation_item_detail);
        tvItemName.setText(ItemName);
        tvItemCode.setText(ItemCode);

int higherqty=Integer.parseInt(phyHQty);
int lowerqty=Integer.parseInt(phyLQty);
        if (higherqty > 0) {
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
        }
        tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(phyHUom) + " : ");
        tvTotal.setText(phyHQty);


        if (lowerqty> 0) {
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
        }
        if (!phyLQty.equals("0")) {
            tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(phyLUom) + " : ");
            tvLUomVal.setText(String.valueOf(phyLQty));
        } else {
            tvLUom.setVisibility(View.GONE);
            tvLUomVal.setVisibility(View.GONE);
        }


    }
    private void listner(){
        try{
            rl1.setOnClickListener(view -> {
                finish();
            });


            //Pagination process
            rvItems.addOnScrollListener(new RecyclerView.OnScrollListener() {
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

                            getItemDataPagination( i, "scroll");

                        }
                    }


                }

                public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                    super.onScrollStateChanged(recyclerView, newState);
                    switch (newState) {
                        case RecyclerView.SCROLL_STATE_IDLE:
                            //The RecyclerView is not scrolling
    //                        btDone.setAlpha(1.0f);
    //                        btDone.setEnabled(true);

                            break;
                        case RecyclerView.SCROLL_STATE_DRAGGING:
                            //Scrolling now
    //                        btDone.setAlpha(0.5f);
    //                        btDone.setEnabled(false);

                            break;
                        case RecyclerView.SCROLL_STATE_SETTLING:
                            //Scroll Settling
    //                        btDone.setAlpha(0.5f);
    //                        btDone.setEnabled(false);

                            break;
                    }
                }
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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



    private void getItemDataPagination(int count,String type) {
        try{
            if(type.equals("normal")) {

                batch_list.clear();
            }

            ArrayList<BatchArrayList> model = InvRTemporaryBatchTableAdapter.getAllAhSerialData(headerId,ItemID,count);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatchNumber(model.get(i).getBatchNumber());

                batch_list.add(data); //saving data into arraylist

            }
            serialAHAdapter.notifyDataSetChanged(); //notify to the adapater
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initItemsRecylerView() {

        rvItems = findViewById(R.id.rv_items);
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvItems.setLayoutManager(layoutManager);

        serialAHAdapter = new InvReconfirmSerialAHAdapter(this, batch_list,ItemID);
        rvItems.setAdapter(serialAHAdapter);

    }




    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}