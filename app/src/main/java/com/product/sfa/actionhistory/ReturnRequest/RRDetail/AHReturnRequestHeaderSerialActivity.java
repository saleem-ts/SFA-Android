package com.product.sfa.actionhistory.ReturnRequest.RRDetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ReturnRequestHeaderBatchAdapter;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestSingleInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestTempBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHReturnRequestHeaderSerialActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners  {
    View inventView;
    RelativeLayout rl1;
    ImageView ivHigherPlus,ivHigherMinus,ivLowerPlus,ivLowerMinus;
    EditText etHigherUom,etLowerUom;
    TextView tvTitle,tvNodata,tvItem,tvHigherDelQty,tvhigherSysQty,tvLowerSysQty,tvHigherSysQtyUom,tvLowerSysQtyUom,tvTotalCount,tvSpec;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private AHReturnRequestHeaderSerialAdapter requestBatchAdapter;
    Button btDone;
    RelativeLayout rlHQty,rlLQty;
    TextView tvItemCode,tvItemName,tvHDelUom,tvLDelUom,tvLDelUomVal,tvItemDesc,tvHigherUom,tvLowerUom,tvTotalCaseQty,tvTotalPieceQty;
    String ItemId,ItemCode,ItemName,invId,InvoiceType,RequestID,spec;
    String Index,RequestNumber;
    String sysHUom,sysHQty,sysLUom,sysLQty;
    String lowerUpc,higherUpc;
    ProgressBar progressBar;

    RecyclerView rvItems;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    boolean isLoading = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            ItemsUOMTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            AHReturnRequestBatchSerialTableAdapter.init(this);
            super.onCreate(savedInstanceState);

            setContentView(R.layout.activity_ahreturn_request_header_serial);
            getIntentValues();
            cast();
            initItemsRecylerView();
            initValuesToViews();
            listner();
            rvItems.scrollToPosition(0);
            getItemDataPagination( 1,"normal");
    //        getItemData();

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

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemId")) {
            ItemId = getIntent().getStringExtra("ItemId");
            ItemName = getIntent().getStringExtra("ItemName");
            ItemCode = getIntent().getStringExtra("ItemCode");
            sysHQty = getIntent().getStringExtra("Hqty");
            sysLQty = getIntent().getStringExtra("Lqty");
            sysHUom = (getIntent().getStringExtra("Huom"));
            sysLUom = (getIntent().getStringExtra("Luom"));
            Index = (getIntent().getStringExtra("Index"));
            invId = (getIntent().getStringExtra("invId"));
            InvoiceType = (getIntent().getStringExtra("InvoiceType"));
            RequestID = (getIntent().getStringExtra("RequestID"));
            RequestNumber = (getIntent().getStringExtra("RequestNumber"));
            spec = (getIntent().getStringExtra("spec"));
        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
//
//    @Override
//    protected void onResume() {
//        super.onResume();
//    }

    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        tvNodata = findViewById(R.id.tv_nodata);
        tvHigherDelQty = findViewById(R.id.tv_total_load_qty_Uom_count);
        tvHDelUom = findViewById(R.id.tv_total_load_qty_Uom);
        tvLDelUom = findViewById(R.id.tv_total_load_qty_Uom1);
        tvLDelUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
        btDone = findViewById(R.id.btn_done_dispatch_edit);
        tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
        tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);

        tvHigherSysQtyUom = findViewById(R.id.tv_total_sys_qty_Uom);
        tvhigherSysQty = findViewById(R.id.tv_total_sys_qty_Uom_count);
        tvLowerSysQtyUom = findViewById(R.id.tv_total_sys_qty_Uom1);
        tvLowerSysQty = findViewById(R.id.tv_total_load_sys_Uom_count1);
        tvHigherUom = findViewById(R.id.tv_H_uom_name);
        ivHigherMinus = findViewById(R.id.iv_case_minus);
        etHigherUom = findViewById(R.id.et_case_qty);
        ivHigherPlus = findViewById(R.id.iv_case_plus);
        tvLowerUom = findViewById(R.id.tv_piece_uom_name);
        ivLowerMinus = findViewById(R.id.iv_piece_minus);
        etLowerUom = findViewById(R.id.et_piece_qty);
        ivLowerPlus = findViewById(R.id.iv_piece_plus);
        tvTotalCaseQty = findViewById(R.id.tv_total_case_qty);
        tvTotalPieceQty = findViewById(R.id.tv_total_piece_qty);
        tvTotalCount = findViewById(R.id.tv_total_qty);
        rlHQty = findViewById(R.id.rl_case_qty);
        rlLQty = findViewById(R.id.rl_return_qty2);
        tvSpec = findViewById(R.id.tv_batch_serial_loadin_details_adapter);
        tvItem = findViewById(R.id.tv_item);

    }
    private void initValuesToViews(){

        tvTitle.setText(getResources().getString(R.string.return_request_serial_detail));
        tvItemName.setText(ItemName);
        tvItemCode.setText(ItemCode);

            tvSpec.setVisibility(View.VISIBLE);
            tvSpec.setText(R.string.serial);
            tvItem.setText(R.string.serial_no);
            tvSpec.setBackground(getResources().getDrawable(R.drawable.batch_serial));


        higherUpc= RouteItemsSelUOMTableAdapter.getUPC(ItemId, sysHUom);
        lowerUpc=RouteItemsSelUOMTableAdapter.getUPC(ItemId, sysLUom);
        if (sysHQty.equals(" ")){
            tvHDelUom.setVisibility(View.GONE);
            tvHigherDelQty.setVisibility(View.GONE);
        }
        else{
            tvHDelUom.setVisibility(View.VISIBLE);
            tvHigherDelQty.setVisibility(View.VISIBLE);
            tvHDelUom.setText(sysHUom + " : ");
            tvHigherDelQty.setText(sysHQty);
        }
        if (sysLQty.equals("")||sysLQty.equals("0")) {
            tvLDelUom.setVisibility(View.GONE);
            tvLDelUomVal.setVisibility(View.GONE);
        } else {
            tvLDelUom.setVisibility(View.VISIBLE);
            tvLDelUomVal.setVisibility(View.VISIBLE);
            tvLDelUom.setText(sysLUom + " : ");
            tvLDelUomVal.setText(sysLQty);
        }


    }
    private void listner(){
        try{
            rl1.setOnClickListener(view -> {

                finish();
            });

            btDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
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
                            btDone.setAlpha(1.0f);
                            btDone.setEnabled(true);

                            break;
                        case RecyclerView.SCROLL_STATE_DRAGGING:
                            //Scrolling now
                            btDone.setAlpha(0.5f);
                            btDone.setEnabled(false);

                            break;
                        case RecyclerView.SCROLL_STATE_SETTLING:
                            //Scroll Settling
                            btDone.setAlpha(0.5f);
                            btDone.setEnabled(false);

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


    private void initItemsRecylerView() {

        rvItems= findViewById(R.id.rv_items);
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvItems.setLayoutManager(layoutManager);
        requestBatchAdapter = new AHReturnRequestHeaderSerialAdapter(this, batch_list,spec);
        rvItems.setAdapter(requestBatchAdapter);
    }


    private void getItemData() {

//        try {
        batch_list.clear();
        ArrayList<BatchArrayList> model;
        if(InvoiceType.equals("M")||InvoiceType.equals("S")){
        model = AHReturnRequestBatchSerialTableAdapter.getMulIvoiceBatchData(ItemId,RequestID);
            }
        else {
            if (invId.equals("0")) {
               model = AHReturnRequestBatchSerialTableAdapter.getBatchData(ItemId);

            } else {
               model = AHReturnRequestBatchSerialTableAdapter.getBatchData(ItemId, invId);

            }
        }


        for (int i = 0; i < model.size(); i++) {
            BatchArrayList data = new BatchArrayList();
            data.setBatch_Code(model.get(i).getBatch_Code());
            data.setBatch_Date(model.get(i).getBatch_Date());
            data.setBatchUomId(model.get(i).getBatch_Uom());
            data.setItemId(model.get(i).getItemId());
            data.setBatchQty(model.get(i).getBatchQty());
//            data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));

//            if (model.get(i).getBatch_Uom().equals("")) {
//                data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
//            } else {
//                data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
//            }

            batch_list.add(data); //saving data into arraylist
        }
        requestBatchAdapter.notifyDataSetChanged();

    }

    private void getItemDataPagination(int count,String type) {
        try{
            if(type.equals("normal")) {

                batch_list.clear();
            }

            ArrayList<BatchArrayList> model;
            if(InvoiceType.equals("M")||InvoiceType.equals("S")){
                model = AHReturnRequestBatchSerialTableAdapter.getMulIvoiceBatchDataPagination(ItemId,RequestID,count);
            }
            else {
                if (invId.equals("0")) {
                    model = AHReturnRequestBatchSerialTableAdapter.getBatchDataPagination(ItemId,count);

                } else {
                    model = AHReturnRequestBatchSerialTableAdapter.getBatchDataPagination(ItemId, invId,count);

                }
            }


            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(model.get(i).getBatch_Code());


                batch_list.add(data); //saving data into arraylist
            }
            requestBatchAdapter.notifyDataSetChanged();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }




    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }
}