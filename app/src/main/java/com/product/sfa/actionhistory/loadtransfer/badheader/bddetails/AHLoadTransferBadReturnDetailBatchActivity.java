package com.product.sfa.actionhistory.loadtransfer.badheader.bddetails;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferBRDetailBatchTableTempAdapter;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferBadReturnDetailBatchAdapter;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class AHLoadTransferBadReturnDetailBatchActivity extends AppCompatActivity {
    View inventView;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty;
    private ArrayList<LoadTransferBatchDataModel> batch_list = new ArrayList<>();
    private LoadTransferBadReturnDetailBatchAdapter loadTransferDetailBatchAdapter;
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
    String reasonId;
    String spec;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_load_transfer_detail_batch);
            LoadTransferBRDetailBatchTableTempAdapter.init(this);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            getItemData();
    //        updateTotal();
            listner();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
        try{
            ArrayList<LoadTransferBatchDataModel> model = LoadTransferBRDetailBatchTableTempAdapter.getAllBatchDataLoad(ItemId,HeaderId);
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
        setCustomerLayoutManager();
        loadTransferDetailBatchAdapter = new LoadTransferBadReturnDetailBatchAdapter(this, batch_list,spec);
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
        tvTitle.setText(getResources().getString(R.string.item_detail));
        tvItemName.setText(ItemName);
        tvItemDesc.setText(ItemDesc);
        tvItemCode.setText(ItemCode);

        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
        int qty = Integer.parseInt(ExpVanStkHQty);
        totalQty = Integer.parseInt(ExpVanStkHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, ExpVanStkUomH));


        if (Integer.parseInt(ExpVanStkHQty) > 0) {

            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(ExpVanStkUomH) + " - " + ExpVanStkHQty);

            if (ExpVanStkUomH.equals(uomId)) {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(ExpVanStkUomH) + " - " + ExpVanStkHQty);
            } else {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(ExpVanStkUomH) + " - " + ExpVanStkHQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(ExpVanStkUomH) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, ExpVanStkUomH) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + ExpVanStkHQty + " " + ItemsUOMTableAdapter.getSingleUomName(ExpVanStkUomH) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


            }
        }



        totalQtyLower = Integer.parseInt(ExpVanStkLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, ExpVanStkUomL));

        if (Integer.parseInt(ExpVanStkLQty) > 0) {

            tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(ExpVanStkUomL) + " - " + ExpVanStkLQty);

            if (ExpVanStkUomL.equals(uomId)) {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(ExpVanStkUomL) + " - " + ExpVanStkLQty);
            } else {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(ExpVanStkUomL) + " - " + ExpVanStkLQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(ExpVanStkLQty) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, ExpVanStkUomL) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + ExpVanStkLQty + " " + ItemsUOMTableAdapter.getSingleUomName(ExpVanStkUomL) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


            }
        }
//        tvHUom.setVisibility(View.VISIBLE);
//        tvTotal.setVisibility(View.VISIBLE);
//        tvHUom.setText(HigherUOMname + " : ");
//        tvTotal.setText(String.valueOf(curntUomHQty));
//        }

//        if (curntUomLQty.equals(0)) {
//            tvLUom.setVisibility(View.GONE);
//            tvLUomVal.setVisibility(View.GONE);
//        } else {
//            tvLUom.setVisibility(View.VISIBLE);
//            tvLUomVal.setVisibility(View.VISIBLE);
//            tvLUom.setText(LowerUOMname + " : ");
//            tvLUomVal.setText(String.valueOf(curntUomLQty));
//        }

    }

    private void cast() {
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
        tvLocation = findViewById(R.id.tv_trans_type_load_in_details_adapter);
        tvHUomName = findViewById(R.id.tv_higher_uom_name_batch);
        tvLowerUomName = findViewById(R.id.tv_lower_uom_name_batch);
        tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_batch);
        tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_batch);
        //sp_Reason = findViewById(R.id.sp_Reason);
        rlReason = findViewById(R.id.rl_reason);
        ivReason = findViewById(R.id.iv_reason);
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