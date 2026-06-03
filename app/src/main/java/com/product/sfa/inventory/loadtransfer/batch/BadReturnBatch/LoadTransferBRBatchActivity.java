package com.product.sfa.inventory.loadtransfer.batch.BadReturnBatch;

import android.content.Intent;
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
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.ReasonFragment;
import com.product.sfa.inventory.loadin.batch.ReasonListener;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchTableAdapter;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class LoadTransferBRBatchActivity extends AppCompact implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners, ReasonListener {

    View inventView;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvBalvan,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvBalHuomQty,tvBalLuomQty,tvBalHuomname,tvBalLuomname,tvLuomQty;
    private ArrayList<LoadTransferBRBatchDataModel> batch_list = new ArrayList<>();
    private LoadTransferBRBatchAdapter loadTransferBRBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc;
    LinearLayout llPromotionType;
    String ItemCode,ItemName,Type,Location,ItemId,ItemDesc,VanToVanFlag;
    String Index,status,reqLowerUom,reqLowerQty,sysHUomName,sysLUomName;
    String curntUomH,curntUomL,curntUomHQty,curntUomLQty,currentTotal,offloadUomH,offloadUomL,offloadHQty,offloadLQty;
    String ExpVanStkUomH,ExpVanStkUomL,ExpVanStkHQty,ExpVanStkLQty,index,pos;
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
    double decTotalQty = 0.00,decTotalQtyLower=0.0;
    Spinner sp_Reason;
    RecyclerView rvItems;
    String reasonId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        LoadInBatchTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        StockBatchTableAdapter.init(this);
        LoadTransferBatchTableAdapter.init(this);
        LoadTransferBRBatchTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loadtran_batch_bad_stock);
        try {
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            getItemData();
            if ("Y".equals(weighingItem))
                updateTotalDecimal();
            else
                updateTotal();
            listner();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        try {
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
                index = getIntent().getStringExtra("index");
                pos = getIntent().getStringExtra("pos");
                weighingItem = getIntent().getStringExtra("isWeighing");


            } else {
                throw new RuntimeException("No customerID has been send via intent");
            }
        } catch (Exception e){
                showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
            }

    }

    private void cast() {
        try {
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
            llPromotionType = findViewById(R.id.li_promotion_type);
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
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }


    }

    private void initValuesToViews(){
        try {
            tvTitle.setText(getResources().getString(R.string.item_detail));
            tvItemName.setText(ItemName);
            tvItemDesc.setText(ItemDesc);
            tvItemCode.setText(ItemCode);

            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);

            if ("Y".equals(weighingItem))
                decTotalQty = Double.parseDouble(curntUomHQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomH));
            else
                totalQty = Integer.parseInt(curntUomHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomH));

            sysHUomName = ItemsUOMTableAdapter.getSingleUomName(ExpVanStkUomH);
            sysLUomName = ItemsUOMTableAdapter.getSingleUomName(ExpVanStkUomL);

            boolean isWeighing = "Y".equalsIgnoreCase(weighingItem);
            double qty = isWeighing ? Double.parseDouble(curntUomHQty) : Integer.parseInt(curntUomHQty);

//        if (Integer.parseInt(curntUomH) > 0) {
//
//            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " - " + curntUomHQty);
//
//            if (curntUomH.equals(uomId)) {
//
//                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " - " + curntUomHQty);
//            } else {
//
//                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " - " + curntUomHQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomH) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + curntUomHQty + " " + ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
//            }
//        }
            if (qty > 0) {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " - " + curntUomHQty);

                if (curntUomH.equals(uomId)) {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " - " + curntUomHQty);
                } else {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " - " + curntUomHQty);
                    tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomH) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + curntUomHQty + " " + ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            }


//        totalQtyLower = Integer.parseInt(curntUomLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomL));
//
//        if (Integer.parseInt(curntUomLQty) > 0) {
//
//            tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " - " + curntUomLQty);
//
//            if (curntUomH.equals(uomId)) {
//
//                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " - " + curntUomLQty);
//            } else {
//
//                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " - " + curntUomLQty);
//                tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomL) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + curntUomLQty + " " + ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
//            }
//        }
            if ("Y".equals(weighingItem))
                decTotalQtyLower = Double.parseDouble(curntUomLQty) * Double.parseDouble((RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomL)));
            else
                totalQtyLower = Integer.parseInt(curntUomLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomL));
            double qtyL = isWeighing ? Double.parseDouble(curntUomLQty) : Integer.parseInt(curntUomLQty);

            if (qtyL > 0) {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " - " + curntUomLQty);

                if (curntUomH.equals(uomId)) {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " - " + curntUomLQty);
                } else {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " - " + curntUomLQty);
                    tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomL) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + curntUomLQty + " " + ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            }
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            tvHUom.setText(HigherUOMname + " : ");
            tvTotal.setText(String.valueOf(curntUomHQty));
//        }

            if (curntUomLQty.equals(0)) {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            } else {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
                tvLUom.setText(LowerUOMname + " : ");
                tvLUomVal.setText(String.valueOf(curntUomLQty));
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }




    }
    private void listner(){
        try {
        rl1.setOnClickListener(view -> {
            finish();
        });

        rlReason.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (Integer.parseInt(reasonId) > 0) {
                    ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
                    reasonId = "0";
//                    rlAddBatch.setEnabled(true);
//                    rlAddBatch.setAlpha(1.0f);
//                        initItemsRecylerView();
                } else {
                    ReasonFragment reasonDialogFragment = new ReasonFragment();
                    Bundle bundle = new Bundle();
                    reasonDialogFragment.setArguments(bundle);
                    reasonDialogFragment.show(getSupportFragmentManager(), "showImage");
                }
            }
        });

        btDone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                for (int i = 0; i < batch_list.size(); i++) {

                    LoadTransferBRBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_no(),ItemId ,batch_list.get(i).getAdj_qty(), batch_list.get(i).getVan_stk_qty());
                }
                if ("Y".equals(weighingItem)) {

                    Intent intent = new Intent();
                    intent.putExtra("Huom", HigherUOMnameId);
                    intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                    intent.putExtra("Luom", LowerUOMnameId);
                    intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                    intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                    intent.putExtra("AdjHuomVal", String.valueOf(AdjhigheruomqtyDb));
                    intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                    intent.putExtra("AdjLuomVal", String.valueOf(AdjhloweruomqtyDb));
                    intent.putExtra("Index", String.valueOf(index));
                    intent.putExtra("pos", String.valueOf(pos));
                    // intent.putExtra("reasonId", reasonId);
                    setResult(RESULT_OK, intent);
                    finish();
                }
                else{
                    Intent intent = new Intent();
                    intent.putExtra("Huom", HigherUOMnameId);
                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                    intent.putExtra("Luom", LowerUOMnameId);
                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                    intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                    intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
                    intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                    intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                    intent.putExtra("Index", String.valueOf(index));
                    intent.putExtra("pos", String.valueOf(pos));
                    // intent.putExtra("reasonId", reasonId);
                    setResult(RESULT_OK, intent);
                    finish();
                }

            }


//                    } else {
//                        showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
//                                "Ok", "", "", null);
//                    }


        });
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }



//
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
    public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < batch_list.size(); i++) {
            if (!(batch_list.get(i).getLi_qty().equals("0") || batch_list.get(i).getLi_qty().equals("0.000"))) {
                return true;
            }
        }
        return false;
    }

    private void getItemData() {
        try {

        ArrayList<LoadTransferBRBatchDataModel> model = LoadTransferBRBatchTableAdapter.getAllBatchDataLoadnew(ItemId);
        for (int i = 0; i < model.size(); i++) {
            LoadTransferBRBatchDataModel data = new LoadTransferBRBatchDataModel();
            data.setBatch_no(model.get(i).getBatch_no());
            data.setBatch_date(model.get(i).getBatch_date());
            data.setBatch_uom(model.get(i).getBatch_uom());
            data.setItem_id(model.get(i).getItem_id());
            data.setAdj_qty(model.get(i).getAdj_qty());
            data.setBatchqty(model.get(i).getBatchqty());
            data.setVan_stk_qty(model.get(i).getVan_stk_qty());
//            data.setDsp_detail_id(model.get(i).getDsp_detail_id());
//            data.setDsp_serial_id(model.get(i).getDsp_serial_id());

            batch_list.add(data); //saving data into arraylist

        }
//            loadInBatchAdapter.notifyDataSetChanged(); //notify to the adapater
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }


    }

    private void initItemsRecylerView() {
        try {
        rvItems = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        loadTransferBRBatchAdapter = new LoadTransferBRBatchAdapter(this, batch_list,weighingItem);
        rvItems.setAdapter(loadTransferBRBatchAdapter);
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }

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
    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }
    private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }
    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }
    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }

    @Override


    public void updateTotal() {
             try{
        int total = 0;
        int adjTotal = 0;
        int picQty = 0,picLowerQty=0;
//        int picQtyAdj = 0,picLowerQtyAdj=0;
        int picQtyAdj = 0,picLowerAdj=0;

        int expvanH = 0,expvanL=0;
        int curreh = 0,currel=0;
        for (int i = 0; i < batch_list.size(); i++) {
            total = total + Integer.parseInt(batch_list.get(i).getVan_stk_qty());
            adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdj_qty());
            batch_list.get(i).getVan_stk_qty();
        }
        tvTotal.setText(String.valueOf(total));
        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
        //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
        String uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
        if (ExpVanStkUomH.equals(uomId)) {
            higheruomqty = total;
            HigherUOMname = uomName;
            HigherUOMnameId = uomId;

            hloweruomqty = 0;
            LowerUOMname = "";
            LowerUOMnameId = "";

            Adjhigheruomqty = adjTotal;
            AdjHigherUOMname = uomName;
            AdjHigherUOMnameId = uomId;

            Adjhloweruomqty = 0;
            AdjLowerUOMname = "";
            AdjLowerUOMnameId = "";
        }else {
            Adjhigheruomqty = picQtyAdj;
            AdjHigherUOMname = sysHUomName;
            AdjHigherUOMnameId = ExpVanStkUomH;

            Adjhloweruomqty = picLowerAdj;
            AdjLowerUOMname = LowerUOMname;
            AdjLowerUOMnameId = ExpVanStkUomL;

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));

            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total));
            higheruomqty = Integer.parseInt(returnArrayH[1]);
            HigherUOMnameId = (returnArrayH[0]);
            HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
            hloweruomqty = Integer.parseInt(returnArrayL[1]);
            //hloweruomqty = ((hloweruomqty));
            LowerUOMnameId = (returnArrayL[0]);
            LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);


            String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(adjTotal));
            Adjhigheruomqty = Integer.parseInt(returnArrayHAdj[1]);
            // picQty = ((higheruomqty));
            AdjHigherUOMnameId = (returnArrayHAdj[0]);
            AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);

            String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
            Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
            //hloweruomqty = ((hloweruomqty));
            AdjLowerUOMnameId = (returnArrayLAdj[0]);
            AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
        }
//            if (higheruomqty==0){
//                tvTotal.setVisibility(View.VISIBLE);
//
//                tvHUom.setVisibility(View.GONE);
//                tvTotal.setVisibility(View.GONE);
//                tvBalHuomname.setVisibility(View.GONE);
//                tvBalHuomQty.setVisibility(View.GONE);
//            }
//            else{
        tvHUom.setVisibility(View.VISIBLE);
        tvTotal.setVisibility(View.VISIBLE);
        tvBalHuomname.setVisibility(View.VISIBLE);
        tvBalHuomQty.setVisibility(View.VISIBLE);
        tvHUom.setText(AdjHigherUOMname+ " : ");
        tvTotal.setText(String.valueOf(Adjhigheruomqty));
        tvBalHuomname.setText(HigherUOMname + " : ");
        tvBalHuomQty.setText(String.valueOf(higheruomqty));
//            }
//            if (hloweruomqty == 0) {
//                tvLUom.setVisibility(View.GONE);
//                tvLUomVal.setVisibility(View.GONE);
//                tvBalLuomname.setVisibility(View.GONE);
//                tvBalLuomQty.setVisibility(View.GONE);
//
//            } else {

        tvBalLuomname.setVisibility(View.VISIBLE);
        tvBalLuomQty.setVisibility(View.VISIBLE);
        tvLUom.setVisibility(View.VISIBLE);
        tvLUomVal.setVisibility(View.VISIBLE);
        tvLUom.setText(AdjLowerUOMname + " : ");
        tvLUomVal.setText(String.valueOf(Adjhloweruomqty));
        tvBalLuomname.setText(LowerUOMname + " : ");
        tvBalLuomQty.setText(String.valueOf(hloweruomqty));

            }
catch (Exception e){
                     showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
                 }
    }

    @Override

    public void updateTotalDecimal() {
        try {
            double total = 0;
            double adjTotal = 0;
            int picQty = 0, picLowerQty = 0;
            double picQtyAdj = 0, picLowerAdj = 0;

            int expvanH = 0, expvanL = 0;
            int curreh = 0, currel = 0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Double.parseDouble(batch_list.get(i).getVan_stk_qty());
                adjTotal = adjTotal + Double.parseDouble(batch_list.get(i).getAdj_qty());
                batch_list.get(i).getVan_stk_qty();
            }
            tvTotal.setText(String.valueOf(total));
            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
            String uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
            if (ExpVanStkUomH.equals(uomId)) {
                higheruomqtyDb = total;
                HigherUOMname = uomName;
                HigherUOMnameId = uomId;

                hloweruomqty = 0;
                LowerUOMname = "";
                LowerUOMnameId = "";

                AdjhigheruomqtyDb = adjTotal;
                AdjHigherUOMname = uomName;
                AdjHigherUOMnameId = uomId;

                Adjhloweruomqty = 0;
                AdjLowerUOMname = "";
                AdjLowerUOMnameId = "";
            } else {
                AdjhigheruomqtyDb = picQtyAdj;
                AdjHigherUOMname = sysHUomName;
                AdjHigherUOMnameId = ExpVanStkUomH;

                AdjhloweruomqtyDb = picLowerAdj;
                AdjLowerUOMname = LowerUOMname;
                AdjLowerUOMnameId = ExpVanStkUomL;

                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));

                String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(total));
                higheruomqty = Integer.parseInt(returnArrayH[1]);
                HigherUOMnameId = (returnArrayH[0]);
                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

                String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                //hloweruomqty = ((hloweruomqty));
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);


                String[] returnArrayHAdj = getQtyDistributionDb(uomList, String.valueOf(adjTotal));
                Adjhigheruomqty = Integer.parseInt(returnArrayHAdj[1]);
                // picQty = ((higheruomqty));
                AdjHigherUOMnameId = (returnArrayHAdj[0]);
                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);

                String[] returnArrayLAdj = getLQtyDistributionDb(uomList, returnArrayHAdj[2]);
                Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
                //hloweruomqty = ((hloweruomqty));
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
            }

            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            tvBalHuomname.setVisibility(View.VISIBLE);
            tvBalHuomQty.setVisibility(View.VISIBLE);
            tvHUom.setText(AdjHigherUOMname + " : ");
            tvTotal.setText(String.valueOf(Adjhigheruomqty));
            tvBalHuomname.setText(HigherUOMname + " : ");
            tvBalHuomQty.setText(String.valueOf(higheruomqty));


            tvBalLuomname.setVisibility(View.VISIBLE);
            tvBalLuomQty.setVisibility(View.VISIBLE);
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
            tvLUom.setText(AdjLowerUOMname + " : ");
            tvLUomVal.setText(String.valueOf(Adjhloweruomqty));
            tvBalLuomname.setText(LowerUOMname + " : ");
            tvBalLuomQty.setText(String.valueOf(hloweruomqty));
        }catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
    }


    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Complete")) {
//
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void reasonconfirm(String selectedId) {
        try {
        reasonId = selectedId;
        if (reasonId.equals("0")) {
            ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unchecked));
//
        } else {
            ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
//
        }
//            initItemsRecylerView();
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }

    }
}
