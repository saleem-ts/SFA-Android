package com.product.sfa.actionhistory.ahloadout.ahgoodstock.ahgdstkdetails;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.inventory.loadout.batch.BatchTotal;
import com.product.sfa.inventory.loadout.batch.LoadOutBadBatchTableAdapter;
import com.product.sfa.inventory.loadout.batch.LoadOutBatchAdapter;
import com.product.sfa.inventory.loadout.batch.LoadOutGoodBatchTableAdapter;
import com.product.sfa.inventory.loadout.batch.TempLoadOutBatchTableAdapter;
import com.product.sfa.inventory.loadtransfer.serial.LoadTransferSerialAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHLoadoutSerialActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners{
    View inventView;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private AHLoadOutBatchAdapter loadInBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,fin_qty,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc;
    LinearLayout llPromotionType;
    String ItemCode,ItemName,Type,Location,ItemId,ItemDesc,VanToVanFlag;
    String Index,status,reqQty,reqLowerUom,reqLowerQty;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem,frompage,headerid;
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
    double AdjhloweruomqtyDb,totalQtyD=0.0;
    int totalQty = 0,totalQtyLower=0;
    Spinner sp_Reason;
    RecyclerView rvItems;
    String reasonId;

    TextView tv_total_load_qty;
    String itemId,itemCode,itemName,vanStkTotal,vanStkHUom,vanStkHQty,vanStkLUom,vanStkLQty;
    String item;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            TempLoadOutBatchTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            LoadOutGoodBatchTableAdapter.init(this);
            LoadOutBadBatchTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahloadout_serial);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            updateTotal();
            rvItems.scrollToPosition(0);
            getItemDataForPagination(1,"normal");
            listner();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getItemDataForPagination(int count, String type) {
        try {
            if (type.equals("normal")) {
                batch_list.clear();
            }
            if(frompage.equals("GR")){
            ArrayList<BatchArrayList> model = LoadOutGoodBatchTableAdapter.getAllserialDataPagination(item,count);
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
                data.setIsChecked(model.get(i).getIsChecked());
                batch_list.add(data); //saving data into arraylist
            }
            }else{
                ArrayList<BatchArrayList> model = LoadOutBadBatchTableAdapter.getAllserialDataPagination(item,count);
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
                    data.setIsChecked(model.get(i).getIsChecked());
                    batch_list.add(data); //saving data into arraylist
                }
            }
            loadInBatchAdapter.notifyDataSetChanged(); //notify to the adapater
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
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

        }
        else {
            throw new RuntimeException("No customerID has been send via intent");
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void initValuesToViews(){
//        try {
            String  isunload = LoginSharedPref.getRotIsunload();
            if (isunload.equals("Y")) {
                fin_qty.setText(getResources().getString(R.string.EndStk));
                tv_total_load_qty.setText(getResources().getString(R.string.Total_End_Stock));
            } else {
                fin_qty.setText(getResources().getString(R.string.OffStock));
                tv_total_load_qty.setText(getResources().getString(R.string.Total_Offload) ) ;
            }
            tvTitle.setText(getResources().getString(R.string.LoadOut_Item_Detail));
            tvItemName.setText(itemName);
            //  tvItemDesc.setText(ItemDesc);
            tvItemCode.setText(itemCode);
            String uomId = RouteItemsTableAdapter.getBaseUom(item);
            int qty = Integer.parseInt(vanStkHQty);
            totalQty = Integer.parseInt(vanStkHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom));


            if (Integer.parseInt(vanStkHUom) > 0) {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " - " + vanStkHQty);

                if (vanStkHUom.equals(uomId)) {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " - " + vanStkHQty);
                } else {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " - " + vanStkHQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + vanStkHQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            }

            totalQtyLower = Integer.parseInt(vanStkLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkLUom));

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

//        }
//        catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
//        }

    }
    private void initItemsRecylerView() {
//        try {
            rvItems = findViewById(R.id.rv_items);
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            loadInBatchAdapter = new AHLoadOutBatchAdapter(this, batch_list, weighingItem, status, VanToVanFlag, reasonId);
            rvItems.setAdapter(loadInBatchAdapter);
//        }
//        catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
//        }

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
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }


    }

    @Override
    public void updateTotal() {

    }

    @Override
    public void updateTotalDecimal() {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}