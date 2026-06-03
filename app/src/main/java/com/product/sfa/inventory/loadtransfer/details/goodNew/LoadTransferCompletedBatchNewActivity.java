package com.product.sfa.inventory.loadtransfer.details.goodNew;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferDetailBatchAdapter;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferDetailBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class LoadTransferCompletedBatchNewActivity extends AppCompatActivity {
    View inventView,batchInfo,detailFooter;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvBalvan,tvTotal,tvItem,tvHUomName,tvHUomQty,tvLowerUomName,tvBalHuomQty,tvBalLuomQty,tvBalHuomname,tvBalLuomname,tvLuomQty,tvBatch, tvsysqtyh,tvadj_qtyh,tvfin_qtyh;
    private ArrayList<LoadTransferBatchDataModel> batch_list = new ArrayList<>();
    private LoadTransferCompletedBatchNewAdapter loadTransferDetailBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc;
    String ItemCode,ItemName,Type,Location,ItemId,ItemDesc,VanToVanFlag;
    String Index,status,reqLowerUom,reqLowerQty;
    TextView tvHUomQtypcs,tvLUomQtypcs,tvadjhuom,tvadjluom;
    LinearLayout llhuomval,llluomval,llhuom,llluom,ll_right_qty;
    String curntUomH,curntUomL,curntUomHQty,curntUomLQty,currentTotal,offloadUomH,offloadUomL,offloadHQty,offloadLQty;
    String ExpVanStkUomH,ExpVanStkUomL,ExpVanStkHQty,ExpVanStkLQty,index,pos,HeaderId,spec;
    String HigherUOMname =" ",HigherUOMnameId="",WeighingItem;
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
    double totalQtyDb = 0,totalQtyLowerDb=0;
    Spinner sp_Reason;
    RecyclerView rvItems;
    String reasonId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        LoadTransferDetailBatchTableAdapter.init(this);
        setContentView(R.layout.activity_load_transfer_completed_batch_new);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        getItemData();
        listner();
        } catch (Exception ex) {
            ex.printStackTrace();
           }
    }

    private void listner() {
        rl1.setOnClickListener(view -> {
            finish();
        });
        btDone.setOnClickListener(view -> {
            finish();
        });

    }

    private void updateTotal() {
    }

    private void getItemData() {
        if(spec.equals("Y")) {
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

                batch_list.add(data);
            }
        }
        else if(spec.equals("S"))
        {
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
        }
        loadTransferDetailBatchAdapter.notifyDataSetChanged(); //notify to the adapater
    }

    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        loadTransferDetailBatchAdapter = new LoadTransferCompletedBatchNewAdapter(this, batch_list,spec);
        rvItems.setAdapter(loadTransferDetailBatchAdapter);
//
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

    private void initValuesToViews() {
//        try{
        tvTitle.setText(getResources().getString(R.string.Load_Transfer_Item_Detail));
        tvItemName.setText(ItemName);
//        tvItemDesc.setText(ItemDesc);
        tvItemCode.setText(ItemCode);


        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
        if(WeighingItem.equals("N")) {
            totalQty = Integer.parseInt(curntUomHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomH));

            if (Integer.parseInt(curntUomHQty) > 0) {
                if (curntUomH.equals(uomId)) {
                    tvHUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " - " + curntUomHQty);
                } else {
                    tvHUomQtypcs.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomH) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                    tvHUomQty.setText(curntUomHQty + " " + ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                }
            }

            totalQtyLower = Integer.parseInt(curntUomLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomL));

            if (Integer.parseInt(curntUomLQty) > 0) {

                if (curntUomH.equals(uomId)) {

                    tvLUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " - " + curntUomLQty);
                } else {
                    tvLUomQtypcs.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomL) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId)  );
                    tvLuomQty.setText(curntUomLQty + " " + ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                }
            }
            else{
                llluomval.setVisibility(View.GONE);
                llluom.setVisibility(View.GONE);
            }
        }
        else {
            totalQtyDb = Double.parseDouble(curntUomHQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomH));
            llhuomval.setVisibility(View.GONE);
            llluomval.setVisibility(View.GONE);
            llluom.setVisibility(View.GONE);

            if (Double.parseDouble(curntUomHQty) > 0) {

                if (curntUomH.equals(uomId)) {

                    tvHUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + curntUomHQty);
                } else {

                    tvHUomQtypcs.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomH) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                    tvHUomQty.setText(curntUomHQty + " " + ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                }
            }

            totalQtyLowerDb = Double.parseDouble(curntUomLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomL));

            if (Double.parseDouble(curntUomLQty) > 0) {


                if (curntUomH.equals(uomId)) {

                    tvLUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " - " + curntUomLQty);
                } else {

                    tvLUomQtypcs.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomL) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId)  );
                    tvLuomQty.setText(curntUomLQty + " " + ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                }
            }
        }
        tvHUom.setVisibility(View.VISIBLE);
        tvTotal.setVisibility(View.VISIBLE);
        tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(offloadUomH) + " - ");
//        tvBalHuomname.setText(ItemsUOMTableAdapter.getSingleUomName(ExpVanStkUomH) + " - ");
        tvTotal.setText(String.valueOf(offloadHQty));
//        tvBalHuomQty.setText(String.valueOf(ExpVanStkHQty));
//        }

//        if (curntUomLQty.equals(0)) {
//            tvLUom.setVisibility(View.GONE);
//            tvLUomVal.setVisibility(View.GONE);
//        } else {
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
            tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(offloadUomL));
//            tvBalLuomname.setText(ItemsUOMTableAdapter.getSingleUomName(ExpVanStkUomL) + " - ");
//            tvLUomVal.setText(" - " +String.valueOf(offloadLQty));
            if(offloadLQty.equals("0"))
                tvLUomVal.setVisibility(View.GONE);
//            tvBalLuomQty.setText(String.valueOf(ExpVanStkLQty));
//        }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//          }

    }

    private void cast() {
//        try{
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
//        tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
//        tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
//        tvItemDesc = findViewById(R.id.tv_item_desc_load_in_details_adapter);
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
        tvadj_qtyh = findViewById(R.id.adj_qty);
        tvfin_qtyh = findViewById(R.id.fin_qty);

        detailFooter = findViewById(R.id.footerLayout);
        tvHUom = detailFooter.findViewById(R.id.tv_total_load_qty_Uom);
        tvLUom = detailFooter.findViewById(R.id.tv_total_load_qty_Uom1);
        tvLUomVal = detailFooter.findViewById(R.id.tv_total_load_qty_Uom_count1);
        tvTotal = detailFooter.findViewById(R.id.tv_total_load_qty_Uom_count);
        btDone = detailFooter.findViewById(R.id.btn_done_loadin_batch);

        batchInfo = findViewById(R.id.batch_selection);
        tvItemCode = batchInfo.findViewById(R.id.tv_product_code);
//            tv_batch = batchInfo.findViewById(R.id.tv_batch);
        tvItemName = batchInfo.findViewById(R.id.tv_product_name);
            tvHUomQtypcs = batchInfo.findViewById(R.id.huomqtyinpcs);
            tvLUomQtypcs = batchInfo.findViewById(R.id.luomqtyinpcs);
            tvHUomQty = batchInfo.findViewById(R.id.huomqty);
            tvLuomQty = batchInfo.findViewById(R.id.luomqty);
            llhuomval = batchInfo.findViewById(R.id.ll_huomval);
            llluomval = batchInfo.findViewById(R.id.ll_luomval);
            llhuom = batchInfo.findViewById(R.id.llhuom);
            llluom = batchInfo.findViewById(R.id.lluom);
            ll_right_qty = batchInfo.findViewById(R.id.ll_right_qty);
//        } catch (Exception ex) {
//            ex.printStackTrace();
//             }
    }

    private void getIntentValues() {
        try{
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
            spec = getIntent().getStringExtra("spec");
            index = getIntent().getStringExtra("index");
            pos = getIntent().getStringExtra("pos");
            WeighingItem = getIntent().getStringExtra("WeighingItem");


        }
        else {
            throw new RuntimeException("No customerID has been send via intent");
        }
        } catch (Exception ex) {
            ex.printStackTrace();
             }
    }

}