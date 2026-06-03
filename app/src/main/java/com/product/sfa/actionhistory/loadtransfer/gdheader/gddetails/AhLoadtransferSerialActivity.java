package com.product.sfa.actionhistory.loadtransfer.gdheader.gddetails;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferDetailBatchTableAdapter;
import com.product.sfa.inventory.loadtransfer.serial.LoadTransferSerialAdapter;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AhLoadtransferSerialActivity extends AppCompatActivity {
    View inventView;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvBalvan, tvsysqtyh,tvfin_qtyh,tvadj_qtyh,tvTotal,tvHUomName,tvItem,tvHUomQty,tvLowerUomName,tvBalHuomQty,tvBalLuomQty,tvBatch,tvBalHuomname,tvBalLuomname,tvLuomQty;
    private ArrayList<LoadTransferBatchDataModel> batch_list = new ArrayList<>();
    private AHLoadTransferDetailBatchAdapter loadTransferDetailBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc;
    String ItemCode,ItemName,Type,Location,ItemId,ItemDesc,VanToVanFlag;
    String Index,status,reqLowerUom,reqLowerQty;
    String curntUomH,curntUomL,curntUomHQty,curntUomLQty,currentTotal,offloadUomH,offloadUomL,offloadHQty,offloadLQty;
    String ExpVanStkUomH,ExpVanStkUomL,ExpVanStkHQty,ExpVanStkLQty,index,pos,HeaderId;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem;
    String LowerUOMname =" ",LowerUOMnameId =" ",reqUom;
    int higheruomqty;
    int hloweruomqty;
    double higheruomqtyDb;
    double hloweruomqtyDb;
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,lineNumber;
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ";
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    double AdjhigheruomqtyDb;
    double AdjhloweruomqtyDb,totalQtyD=0.0;
    int totalQty = 0,totalQtyLower=0;
    Spinner sp_Reason;
    RecyclerView rvItems;
    String reasonId,spec;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            LoadTransferDetailBatchTableAdapter.init(this);

            setContentView(R.layout.activity_ah_loadtransfer_serial);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
    //        getItemData();
    //        updateTotal();

            rvItems.scrollToPosition(0);
            getItemDataForPagination(1,"normal");
            listner();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getItemDataForPagination(int count, String type) {
        try{
            if (type.equals("normal")) {
                batch_list.clear();
            }
            ArrayList<LoadTransferBatchDataModel> model = LoadTransferDetailBatchTableAdapter.getAllSerialDataLoadPagination(ItemId, HeaderId,count);
            for (int i = 0; i < model.size(); i++) {
                LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
                data.setBatch_no(model.get(i).getBatch_no());
                data.setBatch_date(model.get(i).getBatch_date());
                data.setBatch_uom(model.get(i).getBatch_uom());
                data.setItem_id(model.get(i).getItem_id());
                data.setAdj_qty(model.get(i).getAdj_qty());
                data.setVan_stk_qty(model.get(i).getVan_stk_qty());
                data.setBatchqty(model.get(i).getBatchqty());
                batch_list.add(data);
            }


            loadTransferDetailBatchAdapter.notifyDataSetChanged();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void listner() {
        try{
            rl1.setOnClickListener(view -> {
                finish();
            });
            btDone.setOnClickListener(view -> {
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

                            getItemDataForPagination( i, "scroll");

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

    private void updateTotal() {
    }

    private void getItemData() {
        if (spec.equals("Y")) {
            ArrayList<LoadTransferBatchDataModel> model = LoadTransferDetailBatchTableAdapter.getAllBatchDataLoad(ItemId, HeaderId);
            for (int i = 0; i < model.size(); i++) {
                LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
                data.setBatch_no(model.get(i).getBatch_no());
                data.setBatch_date(model.get(i).getBatch_date());
                data.setBatch_uom(model.get(i).getBatch_uom());
                data.setItem_id(model.get(i).getItem_id());
                data.setAdj_qty(model.get(i).getAdj_qty());
                data.setVan_stk_qty(model.get(i).getVan_stk_qty());

                data.setBatchqty(model.get(i).getBatchqty());
//            data.setSys_qty(model.get(i).getSys_qty());
//            data.setLi_qty(model.get(i).getLi_qty());
//            data.setDsp_detail_id(model.get(i).getDsp_detail_id());
//            data.setDsp_serial_id(model.get(i).getDsp_serial_id());

                batch_list.add(data);
            }
        } else if (spec.equals("S")) {
            ArrayList<LoadTransferBatchDataModel> model = LoadTransferDetailBatchTableAdapter.getAllSerialDataLoad(ItemId, HeaderId);
            for (int i = 0; i < model.size(); i++) {
                LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
                data.setBatch_no(model.get(i).getBatch_no());
                data.setBatch_date(model.get(i).getBatch_date());
                data.setBatch_uom(model.get(i).getBatch_uom());
                data.setItem_id(model.get(i).getItem_id());
                data.setAdj_qty(model.get(i).getAdj_qty());
                data.setVan_stk_qty(model.get(i).getVan_stk_qty());
                data.setBatchqty(model.get(i).getBatchqty());
                batch_list.add(data);
            }


            loadTransferDetailBatchAdapter.notifyDataSetChanged(); //notify to the adapater
        }
    }
    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_items);
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvItems.setLayoutManager(layoutManager);
        loadTransferDetailBatchAdapter = new AHLoadTransferDetailBatchAdapter(this, batch_list,spec);
        rvItems.setAdapter(loadTransferDetailBatchAdapter);
//
    }



    private void initValuesToViews() {
        tvTitle.setText(R.string.Load_Transfer_Item_Detail);
        tvItemName.setText(ItemName);
        tvItemDesc.setText(ItemDesc);
        tvItemCode.setText(ItemCode);
        if(spec.equals("Y"))
        {
            tvBatch.setText(getResources().getString(R.string.batch));
            tvItem.setText(getResources().getString(R.string.Batch_No_Exp));
            tvBatch.setBackground(getResources().getDrawable(R.drawable.batch_bg));
        }
        else{
            tvBatch.setText(getResources().getString(R.string.serial));
            tvItem.setText(getResources().getString(R.string.serial_no));
            tvBatch.setBackground(getResources().getDrawable(R.drawable.batch_serial));
            tvsysqtyh.setVisibility(View.GONE);
            tvfin_qtyh.setVisibility(View.GONE);
            tvadj_qtyh.setVisibility(View.GONE);
        }

        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
        int qty = Integer.parseInt(ExpVanStkHQty);
        totalQty = Integer.parseInt(curntUomHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomH));


        if (Integer.parseInt(curntUomHQty) > 0) {

            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " - " + curntUomHQty);

            if (ExpVanStkUomH.equals(uomId)) {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " - " + curntUomHQty);
            } else {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " - " + curntUomHQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomH) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + curntUomHQty + " " + ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


            }
        }



        totalQtyLower = Integer.parseInt(curntUomLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomL));

        if (Integer.parseInt(curntUomLQty) > 0) {

            tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(ExpVanStkUomL) + " - " + curntUomLQty);

            if (curntUomH.equals(uomId)) {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " - " + curntUomLQty);
            } else {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " - " + curntUomLQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomL) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + curntUomLQty + " " + ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


            }
        }
        tvHUom.setVisibility(View.VISIBLE);
        tvTotal.setVisibility(View.VISIBLE);
        tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(offloadUomH) + " - ");
        tvBalHuomname.setText(ItemsUOMTableAdapter.getSingleUomName(ExpVanStkUomH) + " - ");
        tvTotal.setText(String.valueOf(offloadHQty));
        tvBalHuomQty.setText(String.valueOf(ExpVanStkHQty));
//        }

//        if (curntUomLQty.equals(0)) {
//            tvLUom.setVisibility(View.GONE);
//            tvLUomVal.setVisibility(View.GONE);
//        } else {
        tvLUom.setVisibility(View.VISIBLE);
        tvLUomVal.setVisibility(View.VISIBLE);
        tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(offloadUomL) + " - ");
        tvBalLuomname.setText(ItemsUOMTableAdapter.getSingleUomName(ExpVanStkUomL) + " - ");
        tvLUomVal.setText(String.valueOf(offloadLQty));
        tvBalLuomQty.setText(String.valueOf(ExpVanStkLQty));
//        }


    }
    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        tvNodata = findViewById(R.id.tv_nodata);
        tvTotal = findViewById(R.id.tv_total_load_qty_Uom_count);
        tvBalvan = findViewById(R.id.tv_bal_van_qty);
        tvHUom = findViewById(R.id.tv_total_load_qty_Uom);
        tvLUom = findViewById(R.id.tv_total_load_qty_Uom1);
        tvLUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
        btDone = findViewById(R.id.btn_done_loadin_batch);
        tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
        tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
        tvItemDesc = findViewById(R.id.tv_item_desc_load_in_details_adapter);
        tvType = findViewById(R.id.tv_trans_load_in_details_adapter);
        tvLocation = findViewById(R.id.tv_trans_type_load_in_details_adapter);
        tvHUomName = findViewById(R.id.tv_higher_uom_name_batch);
        tvLowerUomName = findViewById(R.id.tv_lower_uom_name_batch);
        tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_batch);
        tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_batch);
        tvBalHuomQty = findViewById(R.id.tv_bal_van_qty_Uom_count);
        tvBalLuomQty = findViewById(R.id.tv_bal_van_qty_pcsc);
        tvBalHuomname = findViewById(R.id.tv_bal_van_qty_Uom);
        tvBalLuomname = findViewById(R.id.tv_bal_van_qty_pcs);
        //sp_Reason = findViewById(R.id.sp_Reason);
        rlReason = findViewById(R.id.rl_reason);
        ivReason = findViewById(R.id.iv_reason);
        tvBatch = findViewById(R.id.tv_batch_serial);
        tvItem = findViewById(R.id.tv_item);
        tvsysqtyh = findViewById(R.id.sys_qty);
        tvfin_qtyh  = findViewById(R.id.adj_qty);
        tvadj_qtyh = findViewById(R.id.fin_qty);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemId = getIntent().getStringExtra("ItemId");
            ItemName = getIntent().getStringExtra("ItemName");
            curntUomH = getIntent().getStringExtra("curntUomH");
            curntUomH = getIntent().getStringExtra("curntUomH");
            curntUomL = getIntent().getStringExtra("curntUomL");
            curntUomHQty = getIntent().getStringExtra("curntUomHQty");
            curntUomLQty = getIntent().getStringExtra("curntUomLQty");
            currentTotal = getIntent().getStringExtra("currentTotal");
            offloadUomH = getIntent().getStringExtra("offloadUomH");
            offloadUomL = getIntent().getStringExtra("offloadUomL");
            offloadHQty = getIntent().getStringExtra("offloadHQty");
            offloadLQty = getIntent().getStringExtra("offloadLQty");
            ExpVanStkUomH = getIntent().getStringExtra("ExpVanStkUomH");
            ExpVanStkUomL = getIntent().getStringExtra("ExpVanStkUomL");
            ExpVanStkHQty = getIntent().getStringExtra("ExpVanStkHQty");
            ExpVanStkLQty = getIntent().getStringExtra("ExpVanStkLQty");
            HeaderId = getIntent().getStringExtra("headerid");
            index = getIntent().getStringExtra("index");
            pos = getIntent().getStringExtra("pos");
            spec = getIntent().getStringExtra("spec");


        }
        else {
            throw new RuntimeException("No customerID has been send via intent");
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
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(true)
                .show();
    }

}