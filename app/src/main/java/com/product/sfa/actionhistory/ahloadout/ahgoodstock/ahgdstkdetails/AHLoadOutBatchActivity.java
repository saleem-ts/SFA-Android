package com.product.sfa.actionhistory.ahloadout.ahgoodstock.ahgdstkdetails;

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
import com.product.sfa.inventory.loadin.batch.ReasonFragment;
import com.product.sfa.inventory.loadin.batch.ReasonListener;
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.inventory.loadout.batch.BatchTotal;
import com.product.sfa.inventory.loadout.batch.LoadOutBadBatchTableAdapter;
import com.product.sfa.inventory.loadout.batch.LoadOutBatchAdapter;
import com.product.sfa.inventory.loadout.batch.LoadOutGoodBatchTableAdapter;
import com.product.sfa.inventory.loadout.batch.TempLoadOutBatchTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class AHLoadOutBatchActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners, ReasonListener {

    View inventView;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private AHLoadOutBatchAdapter loadInBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,fin_qty,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc;
    LinearLayout llPromotionType;
    String ItemCode,ItemName,Type,Location,ItemId,ItemDesc,VanToVanFlag,frompage;
    String Index,status,reqQty,reqLowerUom,reqLowerQty;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem;
    String LowerUOMname =" ",LowerUOMnameId =" ",reqUom;
    int higheruomqty;
    int hloweruomqty;
    double higheruomqtyDb;
    double hloweruomqtyDb;
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,lineNumber,hUOM;
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ";
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    double AdjhigheruomqtyDb;
    double AdjhloweruomqtyDb,totalQtyD=0.0,totalQtyLowerD=0;
    int totalQty = 0,totalQtyLower=0;
    Spinner sp_Reason;
    RecyclerView rvItems;
    String reasonId;

    TextView tv_total_load_qty;
    String itemId,itemCode,itemName,vanStkTotal,vanStkHUom,vanStkHQty,vanStkLUom,vanStkLQty,headerid,weighing;
    String item;

    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{

            TempLoadOutBatchTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            LoadOutBadBatchTableAdapter.init(this);
            LoadOutGoodBatchTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ah_load_out_batch);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            getItemData();
            if(weighing.equals("Y"))
                updateTotalDecimal();
            else
                updateTotal();
            listner();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getIntentValues() {

        if (getIntent().hasExtra("itemId")) {
            itemId = getIntent().getStringExtra("itemId");
            item = getIntent().getStringExtra("itemId");
            itemCode = getIntent().getStringExtra("itemCode");
            itemName = getIntent().getStringExtra("itemName");
            vanStkTotal = getIntent().getStringExtra("vanStkTotal");
            vanStkHUom = getIntent().getStringExtra("vanStkHUom");
            hUOM = getIntent().getStringExtra("vanStkHUom");
            vanStkHQty = getIntent().getStringExtra("vanStkHQty");
            Index = (getIntent().getStringExtra("index"));
            vanStkLUom = (getIntent().getStringExtra("vanStkLUom"));
            vanStkLQty = (getIntent().getStringExtra("vanStkLQty"));

            status = (getIntent().getStringExtra("status"));
            VanToVanFlag = (getIntent().getStringExtra("VanToVanFlag"));
            lineNumber = (getIntent().getStringExtra("lineNumber"));
            reqUom = (getIntent().getStringExtra("reqUom"));
            reqQty = (getIntent().getStringExtra("reqQty"));
          //  ItemDesc = (getIntent().getStringExtra("ItemDesc"));
            reasonId = (getIntent().getStringExtra("reasonId"));
            reqLowerUom = (getIntent().getStringExtra("reqLowerUom"));
            reqLowerQty = (getIntent().getStringExtra("reqLowerQty"));
            frompage = (getIntent().getStringExtra("frompage"));
            headerid = (getIntent().getStringExtra("headerid"));
            weighing = (getIntent().getStringExtra("weighing"));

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
            tvTotal = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvHUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvLUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvLUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
            tv_total_load_qty = findViewById(R.id.tv_total_load_qty);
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
            fin_qty = findViewById(R.id.fin_qty);

            //sp_Reason = findViewById(R.id.sp_Reason);
            rlReason = findViewById(R.id.rl_reason);
            ivReason = findViewById(R.id.iv_reason);
            languageManager=new LanguageManager(this);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }


    }

    private void initValuesToViews(){
        try {
            String isunload = LoginSharedPref.getRotIsunload();
            if (isunload.equals("Y")) {
                fin_qty.setText(getResources().getString(R.string.EndStk));
                tv_total_load_qty.setText(getResources().getString(R.string.Total_End_Stock));
            } else {
                fin_qty.setText(getResources().getString(R.string.OffStock));
                tv_total_load_qty.setText(getResources().getString(R.string.Total_Offload));
            }
            tvTitle.setText(getResources().getString(R.string.LoadOut_Item_Detail));
            tvItemName.setText(itemName);
            //  tvItemDesc.setText(ItemDesc);
            tvItemCode.setText(itemCode);

            String uomId = RouteItemsTableAdapter.getBaseUom(item);
          //  int qty = Integer.parseInt(vanStkHQty);
            if (weighing.equals("Y")) {
                totalQtyD = Double.parseDouble(vanStkHQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom));
                totalQtyLowerD = Double.parseDouble(vanStkLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkLUom));

            } else{
                totalQty = Integer.parseInt(vanStkHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom));
                totalQtyLower = Integer.parseInt(vanStkLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkLUom));

            }

if (weighing.equals("Y")){



    if (Double.parseDouble(vanStkHUom) > 0) {

        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " - " + vanStkHQty);

        if (vanStkHUom.equals(uomId)) {

            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " - " + vanStkHQty);
        } else {

            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " - " + vanStkHQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + vanStkHQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + String.valueOf(totalQtyD) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


        }
    }


    if (Double.parseDouble(vanStkLQty) > 0) {

        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " - " + vanStkLQty);

//                if (vanStkLUom.equals(uomId)) {
//
//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " - " + vanStkLQty);
//                } else {

        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " - " + vanStkLQty + " " +
                "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " = " +
                RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + vanStkLQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " = " + String.valueOf(totalQtyLowerD) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


        //  }
    }

}else {

    if (Integer.parseInt(vanStkHUom) > 0) {

        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " - " + vanStkHQty);

        if (vanStkHUom.equals(uomId)) {

            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " - " + vanStkHQty);
        } else {

            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " - " + vanStkHQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + vanStkHQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


        }
    }


    if (Integer.parseInt(vanStkLQty) > 0) {

        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " - " + vanStkLQty);

//                if (vanStkLUom.equals(uomId)) {
//
//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " - " + vanStkLQty);
//                } else {

        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " - " + vanStkLQty + " " +
                "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " = " +
                RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + vanStkLQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


        //  }
    }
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
                        initItemsRecylerView();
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

                        if (isDataChangeInAddNew()) {
                            int i=0;
                            for ( i = 0; i < batch_list.size(); i++) {
                                TempLoadOutBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), item, batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty());
                            }

                            String  isunload = LoginSharedPref.getRotIsunload();
                        if (i==batch_list.size()) {
                            Intent intent = new Intent();
                            if (isunload.equals("Y")) {
                                intent.putExtra("endStkHUom", vanStkHUom);
                                intent.putExtra("endStkHQty", String.valueOf(higheruomqty));
                                intent.putExtra("endStkLUom", vanStkLUom);
                                intent.putExtra("endStkLQty", String.valueOf(hloweruomqty));
                                intent.putExtra("offloadHUom", "0");
                                intent.putExtra("offloadHQty", "0");
                                intent.putExtra("offloadLUom", "0");
                                intent.putExtra("offloadLQty", "0");
                            } else {
                                intent.putExtra("offloadHUom", vanStkHUom);
                                intent.putExtra("offloadHQty", String.valueOf(higheruomqty));
                                intent.putExtra("offloadLUom", vanStkLUom);
                                intent.putExtra("offloadLQty", String.valueOf(hloweruomqty));
                                intent.putExtra("endStkHUom", "0");
                                intent.putExtra("endStkHQty", "0");
                                intent.putExtra("endStkLUom", "0");
                                intent.putExtra("endStkLQty", "0");
                            }
                            intent.putExtra("adjHUom", AdjHigherUOMnameId);
                            intent.putExtra("adjHQty", String.valueOf(Adjhigheruomqty));
                            intent.putExtra("adjLUom", AdjLowerUOMnameId);
                            intent.putExtra("adjLQty", String.valueOf(Adjhloweruomqty));
                            intent.putExtra("Index", Index);
                            // intent.putExtra("reasonId", reasonId);
                            setResult(RESULT_OK, intent);
                            finish();
                        }
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_select_any_reason_for_not_loadin), getResources().getString(R.string.ok), "", "", "");
                        }


                }

            });
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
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
            if (!(batch_list.get(i).getLiQty().equals("0") || batch_list.get(i).getLiQty().equals("0.000"))) {
                return true;
            }
        }
        return false;
    }

    private void getItemData() {
        try {
            if(frompage.equals("GR")){
                ArrayList<BatchArrayList> model = LoadOutGoodBatchTableAdapter.getAllBatchData(item,headerid);
               for (int i = 0; i < model.size(); i++) {
                   BatchArrayList data = new BatchArrayList();
                   data.setBatch_Code(model.get(i).getBatch_Code());
                   data.setBatch_Date(model.get(i).getBatch_Date());
                   data.setBatchUomId(model.get(i).getBatch_Uom());
                   data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, model.get(i).getBatch_Uom()));
//                if (model.get(i).getBatch_Uom().equals("")) {
//                    data.setBatch_Uom(ItemsTableAdapter.getBaseUom(ItemId));
//                } else {
                   data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
//                }
                   data.setSysQty(model.get(i).getSysQty());
                   data.setAdjQty(model.get(i).getAdjQty());
                   data.setLiQty(model.get(i).getLiQty());
                   data.setDspSerialId(model.get(i).getDspSerialId());
                   data.setDspDetailId(model.get(i).getDspDetailId());
                   data.setSpec(model.get(i).getSpec());
                   batch_list.add(data); //saving data into arraylist
               }
            }else{
                ArrayList<BatchArrayList> model = LoadOutBadBatchTableAdapter.getAllBatchData(item,headerid);
                for (int i = 0; i < model.size(); i++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(model.get(i).getBatch_Code());
                    data.setBatch_Date(model.get(i).getBatch_Date());
                    data.setBatchUomId(model.get(i).getBatch_Uom());
                    data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, model.get(i).getBatch_Uom()));
//                if (model.get(i).getBatch_Uom().equals("")) {
//                    data.setBatch_Uom(ItemsTableAdapter.getBaseUom(ItemId));
//                } else {
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
//                }
                    data.setSysQty(model.get(i).getSysQty());
                    data.setAdjQty(model.get(i).getAdjQty());
                    data.setLiQty(model.get(i).getLiQty());
                    data.setDspSerialId(model.get(i).getDspSerialId());
                    data.setDspDetailId(model.get(i).getDspDetailId());
                    data.setSpec(model.get(i).getSpec());
                    batch_list.add(data); //saving data into arraylist
                }
            }
            loadInBatchAdapter.notifyDataSetChanged(); //notify to the adapater
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }


    }

    private void initItemsRecylerView() {
        try {
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            loadInBatchAdapter = new AHLoadOutBatchAdapter(this, batch_list, weighingItem, status, VanToVanFlag, reasonId);
            rvItems.setAdapter(loadInBatchAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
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


    @Override
//
    public void updateTotal() {
        try {

            int total = 0;
            int adjTotal = 0;
            int picQty = 0, picLowerQty = 0;
            int picQtyAdj = 0, picLowerQtyAdj = 0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Integer.parseInt(batch_list.get(i).getLiQty());
                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
                batch_list.get(i).getLiQty();
            }
            tvTotal.setText(String.valueOf(total));
            int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom));
            picQty = total / uomUpc;
            picLowerQty = total % uomUpc;
            picQtyAdj = adjTotal / uomUpc;
            picLowerQtyAdj = adjTotal % uomUpc;
            higheruomqty = picQty;
            HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(vanStkHUom);
            HigherUOMnameId = vanStkHUom;

            hloweruomqty = picLowerQty;
            LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(vanStkLUom);
            LowerUOMnameId = vanStkLUom;
            Adjhigheruomqty = picQtyAdj;
            AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(vanStkHUom);
            AdjHigherUOMnameId = vanStkHUom;

            Adjhloweruomqty = picLowerQtyAdj;
            AdjLowerUOMname = LowerUOMname;
            AdjLowerUOMnameId = vanStkLUom;

//            }
//
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            if (languageManager.getLang().equals("en")){
                tvHUom.setText(HigherUOMname + " : ");
            tvTotal.setText(String.valueOf(higheruomqty));
        }else
            {
                tvHUom.setText( " : " + HigherUOMname );
                tvTotal.setText(String.valueOf(higheruomqty));
            }
            if (higheruomqty==0){
                tvHUom.setVisibility(View.GONE);
                tvTotal.setVisibility(View.GONE);
            }
            else{tvHUom.setVisibility(View.VISIBLE);
                tvTotal.setVisibility(View.VISIBLE);}
//        }

            if (hloweruomqty == 0) {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            } else {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
                if (languageManager.getLang().equals("en")) {

                    tvLUom.setText(LowerUOMname + " : ");
                    tvLUomVal.setText(String.valueOf(hloweruomqty));
                }else{
                    tvLUom.setText( " : " + LowerUOMname );
                    tvLUomVal.setText(String.valueOf(hloweruomqty));
                }
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

//
    }

    @Override
//
    public void updateTotalDecimal() {

        try {

            double total = 0;
            double adjTotal = 0;
            double picQty = 0, picLowerQty = 0;
            double picQtyAdj = 0, picLowerQtyAdj = 0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Double.parseDouble(batch_list.get(i).getLiQty());
                adjTotal = adjTotal + Double.parseDouble(batch_list.get(i).getAdjQty());
                batch_list.get(i).getLiQty();
            }
            tvTotal.setText(String.valueOf(total));
            int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom));
            picQty = total / uomUpc;
            picLowerQty = total % uomUpc;
            picQtyAdj = adjTotal / uomUpc;
            picLowerQtyAdj = adjTotal % uomUpc;
            higheruomqtyDb = picQty;
            HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(vanStkHUom);
            HigherUOMnameId = vanStkHUom;

            hloweruomqtyDb = picLowerQty;
            LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(vanStkLUom);
            LowerUOMnameId = vanStkLUom;
            AdjhigheruomqtyDb = picQtyAdj;
            AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(vanStkHUom);
            AdjHigherUOMnameId = vanStkHUom;

            AdjhloweruomqtyDb = picLowerQtyAdj;
            AdjLowerUOMname = LowerUOMname;
            AdjLowerUOMnameId = vanStkLUom;

//            }
//
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            if (languageManager.getLang().equals("en")){
                tvHUom.setText(HigherUOMname + " : ");
                tvTotal.setText(String.valueOf(higheruomqty));
            }else
            {
                tvHUom.setText( " : " + HigherUOMname );
                tvTotal.setText(String.valueOf(higheruomqty));
            }
            if (higheruomqty==0){
                tvHUom.setVisibility(View.GONE);
                tvTotal.setVisibility(View.GONE);
            }
            else{tvHUom.setVisibility(View.VISIBLE);
                tvTotal.setVisibility(View.VISIBLE);}
//        }

            if (hloweruomqty == 0) {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            } else {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
                if (languageManager.getLang().equals("en")) {

                    tvLUom.setText(LowerUOMname + " : ");
                    tvLUomVal.setText(String.valueOf(hloweruomqty));
                }else{
                    tvLUom.setText( " : " + LowerUOMname );
                    tvLUomVal.setText(String.valueOf(hloweruomqty));
                }
            }
        }
        catch (Exception e){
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
            initItemsRecylerView();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

    }
}
