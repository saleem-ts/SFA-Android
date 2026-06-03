package com.product.sfa.inventory.VanToVanTransfer.TransferIn.TRINBatch;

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
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TempTrIntBatchTableAdapter;
import com.product.sfa.inventory.VanToVanTransfer.batch.BatchTotal;
import com.product.sfa.inventory.VanToVanTransfer.batch.ReasonFragment;
import com.product.sfa.inventory.VanToVanTransfer.batch.ReasonListener;
import com.product.sfa.inventory.VanToVanTransfer.batch.TROUTBatchArrayList;
import com.product.sfa.inventory.VanToVanTransfer.batch.TransferOutBatchAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;
import java.util.Locale;

public class TransferInBatchActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners, ReasonListener {

    View inventView;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty;
    private ArrayList<TROUTBatchArrayList> batch_list = new ArrayList<>();
    private TransferInBatchAdapter transferInBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc;
    LinearLayout llPromotionType;
    String ItemCode,ItemName,Type,Location,ItemId,ItemDesc,VanToVanFlag;
    String confirmHQty,confirmLQty,confirmHUom,confirmLUom,frompage;
    String Index,status,reqQty,reqLowerUom,reqLowerQty;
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
    double totalQtyDb = 0,totalQtyLowerDb=0;
    Spinner sp_Reason;
    RecyclerView rvItems;
    String reasonId,currHQty,currLQty,currHUom,currLUom;
    String AdjHQty,AdjHuom,AdjLQty,AdjLuom ,PhyHQty,PhyLQty,PhyLuom,PhyHuom;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
      try{
        StockBatchTableAdapter.init(this);
        TempTrIntBatchTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tr_in_batch);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        getItemData();
        if (weighingItem.equals("Y"))
        updateTotalDecimal();
        else
        updateTotal();

        listner();
      } catch (Exception ex) {
          ex.printStackTrace();
          StackTraceElement element = ex.getStackTrace()[0];
          String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
          String fullMessage = String.valueOf(ex) + "\n" + location;
          showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

      }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
//            Type = getIntent().getStringExtra("Type");
//            Location = getIntent().getStringExtra("Location");
            ItemId = getIntent().getStringExtra("ItemID");
            currHQty = getIntent().getStringExtra("currHQty");
            currLQty = getIntent().getStringExtra("currLQty");
            currHUom = getIntent().getStringExtra("currHUom");
            currLUom = getIntent().getStringExtra("currLUom");

            confirmHQty = getIntent().getStringExtra("confirmHqty");
            confirmLQty = getIntent().getStringExtra("confirmLQty");
            confirmHUom = getIntent().getStringExtra("confirmHUom");
            confirmLUom = getIntent().getStringExtra("confirmLUom");
            frompage = getIntent().getStringExtra("frompage");


            Index = (getIntent().getStringExtra("index"));
            dspId = (getIntent().getStringExtra("dspId"));
            weighingItem = (getIntent().getStringExtra("WeighingItem"));
            status = (getIntent().getStringExtra("transStatus"));
            VanToVanFlag = (getIntent().getStringExtra("VanToVanFlag"));
            lineNumber = (getIntent().getStringExtra("lineNumber"));
            reqUom = (getIntent().getStringExtra("reqUom"));
            reqQty = (getIntent().getStringExtra("reqQty"));
            ItemDesc = (getIntent().getStringExtra("ItemDesc"));
            reasonId = (getIntent().getStringExtra("reasonId"));
            reqLowerUom = (getIntent().getStringExtra("reqLowerUom"));
            reqLowerQty = (getIntent().getStringExtra("reqLowerQty"));

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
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
            //sp_Reason = findViewById(R.id.sp_Reason);
            rlReason = findViewById(R.id.rl_reason);
            ivReason = findViewById(R.id.iv_reason);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }


    }

    private void initValuesToViews(){
        try
        {
            if(status.equals("RC")||status.equals("RM")||status.equals("SR")){
                btDone.setVisibility(View.INVISIBLE);
                tvItemCode.setText((((ItemCode))));
            }
            else
                tvItemCode.setText(((RouteItemsTableAdapter.getSingleItemCode(ItemCode))));

            tvTitle.setText(getResources().getString(R.string.transfer_in_item_detail));
            tvItemName.setText(ItemName);

                String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
     //           int qty = Integer.parseInt(reqQty);
               // totalQty = Integer.parseInt(reqQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
//            totalQty=Integer.parseInt(currHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom))+Integer.parseInt(currLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom));

            if(frompage.equals("complete"))
            {
             if (weighingItem.equals("Y")){
                 totalQtyDb = Double.parseDouble(confirmHQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmHUom));
                 totalQtyLowerDb = Double.parseDouble(confirmLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmLUom));

                 if(Double.parseDouble(confirmHQty) > 0){
                     tvHUomName.setVisibility(View.VISIBLE);
                     tvHUomQty.setVisibility(View.VISIBLE);
                     tvLowerUomName.setVisibility(View.GONE);
                     tvLuomQty.setVisibility(View.GONE);
                 }
                 if(Double.parseDouble(confirmLQty) > 0){
                     tvLowerUomName.setVisibility(View.VISIBLE);
                     tvLuomQty.setVisibility(View.VISIBLE);
                     tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " - " + confirmLQty );//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + "    " + currLUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currLQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " )");
                     tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + confirmLQty + " " + ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " = " + String.valueOf(totalQtyLowerDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

                 }
                 if ((totalQtyDb) > 0) {
                     tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(confirmHUom) + " - " + confirmHQty );//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + "    " + currHUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currHQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " )");
                     tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(confirmHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + confirmHQty + " " + ItemsUOMTableAdapter.getSingleUomName(confirmHUom) + " = " + String.valueOf(totalQtyDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                     tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " - " + confirmLQty );//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + "    " + currLUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currLQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " )");

                     tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + confirmLQty + " " + ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " = " + String.valueOf(totalQtyLowerDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

                 }
             }else {
                 totalQty = Integer.parseInt(confirmHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmHUom));
                 totalQtyLower = Integer.parseInt(confirmLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmLUom));

                 if(Integer.parseInt(confirmHQty) > 0){
                     tvHUomName.setVisibility(View.VISIBLE);
                     tvHUomQty.setVisibility(View.VISIBLE);
                     tvLowerUomName.setVisibility(View.GONE);
                     tvLuomQty.setVisibility(View.GONE);
                 }
                 if(Integer.parseInt(confirmLQty) > 0){
                     tvLowerUomName.setVisibility(View.VISIBLE);
                     tvLuomQty.setVisibility(View.VISIBLE);
                     tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " - " + confirmLQty );//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + "    " + currLUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currLQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " )");
                     tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + confirmLQty + " " + ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

                 }
                 if ((totalQty) > 0) {
                     tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(confirmHUom) + " - " + confirmHQty );//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + "    " + currHUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currHQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " )");
                     tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(confirmHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + confirmHQty + " " + ItemsUOMTableAdapter.getSingleUomName(confirmHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                     tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " - " + confirmLQty );//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + "    " + currLUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currLQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " )");

                     tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + confirmLQty + " " + ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

                 }
             }
            }
            else {

                if (weighingItem.equals("Y")){
                    totalQtyDb = Double.parseDouble(currHQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom));
                    totalQtyLowerDb = Double.parseDouble(currLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom));

                    if(Double.parseDouble(currHQty) > 0){
                        tvHUomName.setVisibility(View.VISIBLE);
                        tvHUomQty.setVisibility(View.VISIBLE);
//                tvLowerUomName.setVisibility(View.VISIBLE);
//                tvLuomQty.setVisibility(View.VISIBLE);
                    }
                    if(Double.parseDouble(currLQty) > 0){

                        tvLowerUomName.setVisibility(View.VISIBLE);
                        tvLuomQty.setVisibility(View.VISIBLE);
                        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + currLQty );//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + "    " + currLUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currLQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " )");
                        tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + currLQty + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(totalQtyLowerDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

                    }

                    if ((totalQtyDb) > 0) {
                        {
                            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currHUom) + " - " + currHQty);//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + "    " + currHUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currHQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " )");
                            tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + currHQty + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + String.valueOf(totalQtyDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                            tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + currLQty);//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + "    " + currLUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currLQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " )");
                            tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + currLQty + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(totalQtyLowerDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                        }
                    }
                }
                else{
                    totalQty = Integer.parseInt(currHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom));
                    totalQtyLower = Integer.parseInt(currLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom));

                    if(Integer.parseInt(currHQty) > 0){
                        tvHUomName.setVisibility(View.VISIBLE);
                        tvHUomQty.setVisibility(View.VISIBLE);
//                tvLowerUomName.setVisibility(View.VISIBLE);
//                tvLuomQty.setVisibility(View.VISIBLE);
                    }
                    if(Integer.parseInt(currLQty) > 0){

                        tvLowerUomName.setVisibility(View.VISIBLE);
                        tvLuomQty.setVisibility(View.VISIBLE);
                        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + currLQty );//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + "    " + currLUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currLQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " )");
                        tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + currLQty + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

                    }

                    if ((totalQty) > 0) {
                        {
                            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currHUom) + " - " + currHQty);//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + "    " + currHUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currHQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " )");
                            tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + currHQty + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                            tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + currLQty);//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + "    " + currLUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currLQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " )");
                            tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + currLQty + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                        }
                    }
                }


            }
//



    } catch (Exception ex) {
        ex.printStackTrace();
        StackTraceElement element = ex.getStackTrace()[0];
        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
        String fullMessage = String.valueOf(ex) + "\n" + location;
        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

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

                    int i=0;
                    for (i=0;i<batch_list.size();i++) {
                      //  if (Integer.parseInt(batch_list.get(i).getLiQty()) > 0){
                            TempTrIntBatchTableAdapter.update_Batchdata(ItemId, batch_list.get(i).getBatch_Code(), batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty());
                    //}
                    }

                    if (i==batch_list.size()){
                        Intent intent = new Intent();
//                        if (Integer.parseInt(PhyLQty)==0){
//                            intent.putExtra("Huom", "0");
//                        intent.putExtra("HuomVal","0");
//                        intent.putExtra("Luom", PhyHuom);
//                        intent.putExtra("LuomVal", PhyHQty);}
//                        else
                            {
                        intent.putExtra("Huom", PhyHuom);
                        intent.putExtra("HuomVal",PhyHQty);
                        intent.putExtra("Luom", PhyLuom);
                        intent.putExtra("LuomVal", PhyLQty);}
//                        if (!PhyHuom.equals(AdjHuom)){
//                            intent.putExtra("AdjHuom", "0");
//                            intent.putExtra("AdjHuomVal", "0");
//                            intent.putExtra("AdjLuom", AdjHuom);
//                            intent.putExtra("AdjLuomVal", AdjHQty);
//                        }
//                        else
                            { intent.putExtra("AdjHuom", AdjHuom);
                        intent.putExtra("AdjHuomVal", AdjHQty);
                        intent.putExtra("AdjLuom", AdjLuom);
                        intent.putExtra("AdjLuomVal", AdjLQty);}
                        intent.putExtra("Index", (Index));
                        // intent.putExtra("reasonId", reasonId);
                        setResult(RESULT_OK, intent);
                        finish();

                    }

//                            } else {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_select_any_reason_for_not_loadin), getResources().getString(R.string.ok), "", "", "");
//                            }

                        }
//                    } else {
//                        showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
//                                "Ok", "", "", null);
//                    }


            });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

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

           ArrayList<TROUTBatchArrayList> model = TempTrIntBatchTableAdapter.getAllBatchData(ItemId);
         //   ArrayList<TROUTBatchArrayList> model = TempTrOutBatchTableAdapter.getAllBatchData(ItemId);
            for (int i = 0; i < model.size(); i++) {
                TROUTBatchArrayList data = new TROUTBatchArrayList();
                data.setBatch_Code(model.get(i).getBatchNumber());
                data.setBatch_Date(model.get(i).getBatch_Date());
            //    data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId,  RouteItemsTableAdapter.getBaseUom(ItemId)));
//                if (model.get(i).getBatch_Uom().equals("")) {
//                    data.setBatch_Uom(ItemsTableAdapter.getBaseUom(ItemId));
//                } else {
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
//                }
                if (weighingItem.equals("Y")){
                data.setSysQty(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble(model.get(i).getSysQty()))));
                data.setAdjQty(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble(model.get(i).getAdjQty()))));
                data.setLiQty(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (Double.parseDouble(model.get(i).getLiQty()))));}
                else{
                    data.setSysQty(model.get(i).getSysQty());
                    data.setAdjQty(model.get(i).getAdjQty());
                    data.setLiQty(model.get(i).getLiQty());
                }
//                data.setDspSerialId(model.get(i).getDspSerialId());
//                data.setDspDetailId(model.get(i).getDspDetailId());
                if (!model.get(i).getSysQty().equals("0"))
                batch_list.add(data); //saving data into arraylist

            }
            transferInBatchAdapter.notifyDataSetChanged(); //notify to the adapater
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }


    }

    private void initItemsRecylerView() {
        try {
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            transferInBatchAdapter = new TransferInBatchAdapter(this, batch_list, weighingItem, status, VanToVanFlag, reasonId);
            rvItems.setAdapter(transferInBatchAdapter);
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


//    @Override
////
//    public void updateTotal() {
//        try {
//
//            int total = 0;
//            int adjTotal = 0;
//            int picQty = 0,picLowerQty=0;
//            int picQtyAdj = 0,picLowerQtyAdj=0;
//            for (int i = 0; i < batch_list.size(); i++) {
//                total = total + Integer.parseInt(batch_list.get(i).getLiQty());
//                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
//                batch_list.get(i).getLiQty();
//            }
//            tvTotal.setText(String.valueOf(total));
//         int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom));
//                picQty = total / uomUpc;
//                picLowerQty = total % uomUpc;
//                picQtyAdj = adjTotal / uomUpc;
//                picLowerQtyAdj = adjTotal % uomUpc;
//                higheruomqty = picQty;
//                HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(currHUom);
//                HigherUOMnameId = currHUom;
//
//                hloweruomqty = picLowerQty;
//                LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(currLUom);
//                LowerUOMnameId = currLUom;
//                Adjhigheruomqty = picQtyAdj;
//                AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(currHUom);
//                AdjHigherUOMnameId = currHUom;
//
//                Adjhloweruomqty = picLowerQtyAdj;
//                AdjLowerUOMname = LowerUOMname;
//                AdjLowerUOMnameId = currLUom;
//
////            }
////
//            tvHUom.setVisibility(View.VISIBLE);
//            tvTotal.setVisibility(View.VISIBLE);
//            tvHUom.setText(HigherUOMname + " : ");
//            tvTotal.setText(String.valueOf(higheruomqty));
////        }
//
//            if (hloweruomqty == 0) {
//                tvLUom.setVisibility(View.GONE);
//                tvLUomVal.setVisibility(View.GONE);
//            } else {
//                tvLUom.setVisibility(View.VISIBLE);
//                tvLUomVal.setVisibility(View.VISIBLE);
//                tvLUom.setText(LowerUOMname + " : ");
//                tvLUomVal.setText(String.valueOf(hloweruomqty));
//            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert4", String.valueOf(e), "OK", "", "","");
//        }
//
////
//    }

    @Override
//
    public void updateTotalDecimal() {
        try{
        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));

        double total=0;
        double Adjtotal=0;
        for (int i = 0; i < batch_list.size(); i++) {
            total=total+Double.parseDouble(batch_list.get(i).getLiQty());
            Adjtotal=Adjtotal+Double.parseDouble(batch_list.get(i).getAdjQty());
        }

        if (total==0){
            tvHUom.setVisibility(View.INVISIBLE);
            tvTotal.setVisibility(View.INVISIBLE);
            tvLUom.setVisibility(View.INVISIBLE);
            tvLUomVal.setVisibility(View.INVISIBLE);}
        else{
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
        }

        String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total),weighingItem);
        double higheruomqty = Double.parseDouble(returnArrayH[1]);
        PhyHQty = (String.valueOf(higheruomqty));
        PhyHuom = (returnArrayH[0]);


        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2],weighingItem);
        double hloweruomqty = Double.parseDouble((returnArrayL[1]));
        PhyLQty = (String.valueOf(hloweruomqty));
        PhyLuom = (returnArrayL[0]);

        String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(Adjtotal),weighingItem);
        double higheruomqtyAdj = Double.parseDouble((returnArrayHAdj[1]));
        AdjHQty = (String.valueOf(higheruomqtyAdj));
        AdjHuom = (returnArrayHAdj[0]);

        String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2],weighingItem);
        double hloweruomqtyAdj = Double.parseDouble((returnArrayLAdj[1]));
        AdjLQty = (String.valueOf(hloweruomqtyAdj));
        AdjLuom = (returnArrayLAdj[0]);

        if(higheruomqty>0){
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
        }
        else{

            tvHUom.setVisibility(View.INVISIBLE);
            tvTotal.setVisibility(View.INVISIBLE);
        }
        tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyHuom) + " : ");
        tvTotal.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f", Double.parseDouble(PhyHQty)));


        if(hloweruomqty>0){
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
        }
        else{
            tvLUom.setVisibility(View.INVISIBLE);
            tvLUomVal.setVisibility(View.INVISIBLE);
        }
        if(!PhyLQty.equals("0")) {
            tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyLuom) + " : ");
            tvLUomVal.setText(String.valueOf(PhyLQty));
        }

        double SysQty=0;
        for (int i = 0; i < batch_list.size(); i++) {
            SysQty=SysQty+Double.parseDouble((batch_list.get(i).getSysQty()));
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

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

    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty, String weighingItem) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (weighingItem.equals("Y")){
            if (Double.parseDouble(totalQty) != 0) {
                double total = Double.parseDouble(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total / Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[1] = String.valueOf(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",(total / Double.parseDouble(uomList.get(i).getUpc()))));
                        returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                        break;
                    } else {
                        if (total == 0) {

                        }
                    }
                }
            }
        }
        else
        {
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

                    }
                }
            }
        }
        }

        return returnArray;
    }
    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty,String weighingItem) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (weighingItem.equals("Y")){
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

                        }
                    }
                }
            }
        }
        else
        {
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

                        }
                    }
                }
            }
        }
        return returnArray;
    }

    @Override
    public void updateTotal() {
        try {

        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));

        int total=0;
        int Adjtotal=0;
        for (int i = 0; i < batch_list.size(); i++) {
            total=total+Integer.parseInt(batch_list.get(i).getLiQty());
            Adjtotal=Adjtotal+Integer.parseInt(batch_list.get(i).getAdjQty());
        }

        if (total==0){
            tvHUom.setVisibility(View.INVISIBLE);
            tvTotal.setVisibility(View.INVISIBLE);
            tvLUom.setVisibility(View.INVISIBLE);
            tvLUomVal.setVisibility(View.INVISIBLE);}
        else{
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
        }

        String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total),weighingItem);
        int higheruomqty = Integer.parseInt(returnArrayH[1]);
        PhyHQty = (String.valueOf(higheruomqty));
        PhyHuom = (returnArrayH[0]);


        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2],weighingItem);
        int hloweruomqty = Integer.parseInt(returnArrayL[1]);
        PhyLQty = (String.valueOf(hloweruomqty));
        PhyLuom = (returnArrayL[0]);

        String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(Adjtotal),weighingItem);
        int higheruomqtyAdj = Integer.parseInt(returnArrayHAdj[1]);
        AdjHQty = (String.valueOf(higheruomqtyAdj));
        AdjHuom = (returnArrayHAdj[0]);

        String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2],weighingItem);
        int hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
        AdjLQty = (String.valueOf(hloweruomqtyAdj));
        AdjLuom = (returnArrayLAdj[0]);

        if(higheruomqty>0){
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
        }
        else{

            tvHUom.setVisibility(View.INVISIBLE);
            tvTotal.setVisibility(View.INVISIBLE);
        }
        tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyHuom) + " : ");
        tvTotal.setText(String.valueOf(PhyHQty));


        if(hloweruomqty>0){
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
        }
        else{
            tvLUom.setVisibility(View.INVISIBLE);
            tvLUomVal.setVisibility(View.INVISIBLE);
        }
        if(!PhyLQty.equals("0")) {
            tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyLuom) + " : ");
            tvLUomVal.setText(String.valueOf(PhyLQty));
        }

        int SysQty=0;
        for (int i = 0; i < batch_list.size(); i++) {
            SysQty=SysQty+Integer.parseInt(batch_list.get(i).getSysQty());
        }
//        int  adjtotal =SysQty-total;
//        String[] returnArrayHadj = getQtyDistribution(uomList, String.valueOf(adjtotal));
//        int higheruomqtyAdj = Integer.parseInt(returnArrayHadj[1]);
//        AdjHQty = (String.valueOf(higheruomqtyAdj));
//        AdjHuom = (returnArrayH[0]);
//
//
//        String[] returnArrayLadj = getLQtyDistribution(uomList, returnArrayHadj[2]);
//        int hloweruomqtyAdj = Integer.parseInt(returnArrayLadj[1]);
//        AdjLQty = (String.valueOf(hloweruomqtyAdj));
//        AdjLuom = (returnArrayLadj[0]);


        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

    }




}
