package com.product.sfa.inventory.V2VTRANSFER.TransferOut.Serial;

import android.os.Bundle;
import android.util.Log;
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
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TempTrOutBatchTableAdapter;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TrOutBatchTableAdapter;
import com.product.sfa.inventory.VanToVanTransfer.batch.BatchTotal;
import com.product.sfa.inventory.VanToVanTransfer.batch.ReasonListener;
import com.product.sfa.inventory.VanToVanTransfer.batch.TROUTBatchArrayList;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class TransferOutApprovalSerialActivity extends AppCompatActivity implements  BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners, ReasonListener {

    View inventView;
    RelativeLayout rl1,rlReason;
    LinearLayout llluomval,llluom;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty,tvTotalLabel;
    private ArrayList<TROUTBatchArrayList> batch_list = new ArrayList<>();
    private TransferOutApprovalSerialAdapter transferOutBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc;
    LinearLayout llPromotionType;
    String ItemCode,ItemName,Type,Location,ItemId,ItemDesc,VanToVanFlag;
    String Index,status,reqQty,reqLowerUom,reqLowerQty;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem;
    String LowerUOMname =" ",LowerUOMnameId =" ",reqUom,AprHUom,AprLUom,AprHQty,AprLQty;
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
    int totalQty = 0,totalQtyLower=0, totalQty1 = 0,totalQtyLower1=0;
    Spinner sp_Reason;
    RecyclerView rvItems;
    String reasonId,currHQty,currLQty,currHUom,currLUom;
    ImageView iv_check;
    RelativeLayout rl_check;
    String Checked="N";


    String AdjHQty,AdjHuom,AdjLQty,AdjLuom ,PhyHQty,PhyLQty,PhyLuom,PhyHuom,transferID,ApprovalQtyAchieved;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
       try{
        StockBatchTableAdapter.init(this);
        TempTrOutBatchTableAdapter.init(this);
        TrOutBatchTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        TempSerialAdjustTableAdapter.init(this);
        TempSerialAdjustTableAdapter.deleteDetail();

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_van_to_van_serial);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        listner();
//        getItemData();
        ArrayList<TROUTBatchArrayList> model = TempTrOutBatchTableAdapter.getAllChecked(ItemId);
        TempSerialAdjustTableAdapter.insertData(model);
        rvItems.scrollToPosition(0);
        getRequestHeaderDataPagination(1, "normal");
        updateTotal();
       } catch (Exception ex) {
           ex.printStackTrace();
           StackTraceElement element = ex.getStackTrace()[0];
           String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
           String fullMessage = String.valueOf(ex) + "\n" + location;
           showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

       }
    }

    private void getIntentValues() {
        try{
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
//            Type = getIntent().getStringExtra("Type");
//            Location = getIntent().getStringExtra("Location");
            ItemId = getIntent().getStringExtra("ItemID");
            currHQty = getIntent().getStringExtra("trnOutHQty");
            currLQty = getIntent().getStringExtra("trnOutLQty");
            currHUom = getIntent().getStringExtra("trnOutHUom");
            currLUom = getIntent().getStringExtra("trnOutLUom");

            AprHUom = getIntent().getStringExtra("trnOutAHUom");
            AprLUom = getIntent().getStringExtra("trnOutALUom");
            AprHQty = getIntent().getStringExtra("trnOutAHQty");
            AprLQty = getIntent().getStringExtra("trnOutALQty");

            Index = (getIntent().getStringExtra("index"));
            dspId = (getIntent().getStringExtra("dspId"));
            weighingItem = (getIntent().getStringExtra("weighingItem"));
            status = (getIntent().getStringExtra("transStatus"));
            transferID = (getIntent().getStringExtra("transferID"));
            VanToVanFlag = (getIntent().getStringExtra("VanToVanFlag"));
            lineNumber = (getIntent().getStringExtra("lineNumber"));
            reqUom = (getIntent().getStringExtra("reqUom"));
            reqQty = (getIntent().getStringExtra("reqQty"));
            ItemDesc = (getIntent().getStringExtra("ItemDesc"));
            reasonId = (getIntent().getStringExtra("reasonId"));
            reqLowerUom = (getIntent().getStringExtra("reqLowerUom"));
            reqLowerQty = (getIntent().getStringExtra("reqLowerQty"));
            ApprovalQtyAchieved = (getIntent().getStringExtra("ApprovalQtyAchieved"));

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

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
            tvTotalLabel = findViewById(R.id.tvTotalLabel);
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
            iv_check = findViewById(R.id.iv_un_checked);
            rl_check = findViewById(R.id.rlchecked);
            llluomval = findViewById(R.id.ll_lower_uom_total);
            llluom = findViewById(R.id.ll_lower_uom);
            //sp_Reason = findViewById(R.id.sp_Reason);
            rlReason = findViewById(R.id.rl_reason);
            ivReason = findViewById(R.id.iv_reason);
            progressBar=new ProgressBar(this);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }


    }

    private void initValuesToViews(){
        try{
      //  try {
//            if (ApprovalQtyAchieved.equals("Y")) {
//                btDone.setVisibility(View.GONE);
//            } else {
                btDone.setVisibility(View.VISIBLE);
//            }

            tvTotalLabel.setText(getResources().getString(R.string.total_transfer_quantity));
            tvTitle.setText(getResources().getString(R.string.transfer_out_item_detail));
            tvItemName.setText(ItemName);
            //      tvItemDesc.setText(ItemDesc);
            tvItemCode.setText(ItemCode);
            rl_check.setEnabled(false);
            btDone.setVisibility(View.GONE);
            //    tvType.setText(Type);
//            if (Type.equals("0")) {
//                llPromotionType.setVisibility(View.GONE);
//            } else {
//                llPromotionType.setVisibility(View.VISIBLE);
//            }
            //    tvLocation.setText(Location);

            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            //           int qty = Integer.parseInt(reqQty);
            // totalQty = Integer.parseInt(reqQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
            if (ApprovalQtyAchieved.equals("Y")) {

                totalQty = Integer.parseInt(currHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom));
                totalQtyLower = Integer.parseInt(currLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom));

            } else{
                totalQty1 = Integer.parseInt(AprHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom));
                totalQtyLower1 = Integer.parseInt(AprLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom));

            }
//
            totalQty = Integer.parseInt(currHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom));
            totalQtyLower = Integer.parseInt(currLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom));



            if(Integer.parseInt(currHQty) > 0){
                tvHUomName.setVisibility(View.VISIBLE);
                tvHUomQty.setVisibility(View.VISIBLE);
//                tvLowerUomName.setVisibility(View.VISIBLE);
//                tvLuomQty.setVisibility(View.VISIBLE);
            }
            else {
                tvHUomName.setVisibility(View.GONE);
                tvHUomQty.setVisibility(View.GONE);
            }
            if(Integer.parseInt(currLQty)>0){
//                tvHUomName.setVisibility(View.VISIBLE);
//                tvHUomQty.setVisibility(View.VISIBLE);
                tvLowerUomName.setVisibility(View.VISIBLE);
                tvLuomQty.setVisibility(View.VISIBLE);
            }
            else{
                tvLowerUomName.setVisibility(View.GONE);
                tvLuomQty.setVisibility(View.GONE);
                llluom.setVisibility(View.GONE);
                llluomval.setVisibility(View.GONE);
            }
            if (ApprovalQtyAchieved.equals("Y")) {


                //  tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);

//                    if (reqUom.equals(uomId)) {
//
//                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
//                    } else


                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currHUom) + " - " + currHQty );//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + "    " + currHUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currHQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " )");
                    tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + currHQty + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + currLQty );//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + "    " + currLUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currLQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " )");

                    tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + currLQty + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

            }
            else{

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currHUom) + " - " + AprHQty );//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + "    " + currHUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currHQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " )");
                tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + AprHQty + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + String.valueOf(totalQty1) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + AprLQty );//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + "    " + currLUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currLQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " )");

                tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + AprLQty + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(totalQtyLower1) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");



            }
//
//        totalQtyLower = Integer.parseInt(reqLowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom));
//
//        if (Integer.parseInt(reqLowerQty) > 0) {
//
//            tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
//
//            if (reqUom.equals(uomId)) {
//
//                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
//            } else {
//
//                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + reqLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
//            }
//        }

       // }
//        catch (Exception e){
//            showAlertDialog("Aaa", String.valueOf(e), getResources().getString(R.string.ok), "", "","");
//        }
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




//            rl_check.setOnClickListener(new View.OnClickListener() {
//                @TargetApi(Build.VERSION_CODES.N)
//                @Override
//                public void onClick(View v) {
//                    try {
//                        if (Checked.equals("N")) {
//                            if (!(isFinishing()) && !progressBar.isShowing()) {
//                                progressBar.setCancelable(false);
//                                progressBar.show();
//                            }
//                            new Handler().postDelayed(() -> {
//                                try {
//                                    Checked = "Y";
//                                    iv_check.setImageDrawable(getDrawable(R.drawable.selected));
//                                    // ArrayList<BatchArrayList> model1 = TempTrOutBatchTableAdapter.getAllBatchDataNewUnchecked(itemId, dspId,"S");
//
//
//                                   //LoadInBatchTableAdapter.UpdateCheckedStatus(itemId,dspId,"S",Checked);
//                                    //ArrayList<BatchArrayList> model1 = LoadInBatchTableAdapter.getAllBatchDataNewchecked(itemId, dspId,"S");
////                                    for (int i = 0; i < serial_batch_List.size(); i++) {
////                                        BatchArrayList model = serial_batch_List.get(i);
////                                        model.setChecked("Y");
////                                    }
//
//
//                                    TempSerialAdjustTableAdapter.deleteDetail();
//                                    batch_list.forEach(model -> model.setLiQty("1"));
//                                    batch_list.forEach(model -> model.setAdjQty("0"));
//                                    transferOutBatchAdapter.notifyDataSetChanged();
//                                    // checkedCount();
//                                    updateTotal();
//                                } finally {
//                                    // Hide ProgressBar after execution
//                                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
//                                        progressBar.dismiss();
//                                    }
//                                }
//                                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
//                                    progressBar.dismiss();
//                                }
//                            }, 500); // Optional delay
//
//
//
//
//                        }
//                        else {
//                            if (!(isFinishing()) && !progressBar.isShowing()) {
//                                progressBar.setCancelable(false);
//                                progressBar.show();
//                            }
//                            new Handler().postDelayed(() -> {
//                                try  {
//                                    Checked = "N";
//                                    iv_check.setImageDrawable(getDrawable(R.drawable.unselected));
//                                    //LoadInBatchTableAdapter.UpdateCheckedStatus(itemId,dspId,"S",Checked);
//
//                                    ArrayList<TROUTBatchArrayList> model1 = TempTrOutBatchTableAdapter.getAllBatchDataForTRout(ItemId);
//                                    TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedVanToVan(model1);
//
//                                    batch_list.forEach(model -> model.setLiQty("0"));
//                                    batch_list.forEach(model -> model.setAdjQty("1"));
//
////                                    for (int i = 0; i < serial_batch_List.size(); i++) {
////                                        BatchArrayList model = serial_batch_List.get(i);
////                                        model.setChecked("N");
////                                    }
//
//                                    transferOutBatchAdapter.notifyDataSetChanged();
//                                    // checkedCount();
//                                    updateTotal();
//                                } finally {
//                                    // Hide ProgressBar after execution
//                                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
//                                        progressBar.dismiss();
//                                    }
//                                }
//
//                                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
//                                    progressBar.dismiss();
//                                }
//                            }, 500); // Optional delay
//
//
//
//                        }
//
////                        else {
////
////                            Checked = "N";
////                            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
////                            ArrayList<SerialBatchDataModel> list = new ArrayList<>();
////                            for (int i = 0; i < serial_batch_List.size(); i++) {
////                                BatchArrayList model = serial_batch_List.get(i);
////                                model.setChecked("N");
////                                TempSerialAdjustTableAdapter.insertAllBatchData(itemId,serial_batch_List.get(i).getBatch_Code(),serial_batch_List.get(i).getDspSerialId());
////                            }
////
////                            serial_batch_Adapter.notifyDataSetChanged();
////                            checkedCount();
////                            updateTotal();
////                        }
//                    } catch (Exception e) {
//                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
//                    }
//                }
//            });




            btDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

//                    int i=0;
////                    for (i=0;i<batch_list.size();i++) {
////                        TempTrOutBatchTableAdapter.update_Batchdata(ItemId, batch_list.get(i).getBatch_Code(), batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty());
////                    }
//
////                    batch_list.clear();
////                    batch_list=TempSerialAdjustTableAdapter.getAllSerialData(ItemId);
////                    if (batch_list.size()==((totalQty+totalQtyLower)-(totalQty1+totalQtyLower1))){
////                    for (i = 0; i < batch_list.size(); i++) {
////
////                        TempTrOutBatchTableAdapter.update_Batchdata(ItemId, batch_list.get(i).getBatch_Code(), "1", "0");
//////                        LoadTransferBatchTableAdapter.update_Total_qty_serial(temp_list.get(i).getBatch_no(),ItemId, temp_list.get(i).getAdj_qty(), temp_list.get(i).getVan_stk_qty(),temp_list.get(i).getChecked());
////                    }
//                    ///
//                    int adj= TempSerialAdjustTableAdapter.getCountForApproval(ItemId);
//                    Integer totalFinal = (totalQty+totalQtyLower)-adj;
//                        int totalOrgQty=0,totalApproveQty=0;
//                        totalQty1 = Integer.parseInt(AprHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom));
//                        totalQtyLower1 = Integer.parseInt(AprLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom));
//
//
//                    //totalQty = Integer.parseInt(currHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom));
//                    //totalQtyLower = Integer.parseInt(currLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom));
//                        totalOrgQty = totalQty+totalQtyLower;
//                        totalApproveQty = totalQty1+totalQtyLower1;
//                    ////
//
//
////                    if (i==batch_list.size()){
//                    if(totalFinal == totalApproveQty){
//                        TempTrOutBatchTableAdapter.update_Batchdata(ItemId, batch_list.get(i).getBatch_Code(), "1", "0");
//                        Intent intent = new Intent();
//                        intent.putExtra("Index", (Index));
//                        intent.putExtra("ApprovalQtyAchieved", "Y");
//                        // intent.putExtra("reasonId", reasonId);
//                        setResult(RESULT_OK, intent);
//                        finish();
//
//                    }
//
//                    else {
//                                showAlertDialog(getResources().getString(R.string.alert), "maximum quantity not achevied", getResources().getString(R.string.ok), "", "", "");
//                            }
                    finish();

                }
//                    } else {
//                        showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
//                                "Ok", "", "", null);
//                    }


            });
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

                            getRequestHeaderDataPagination( i, "scroll");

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
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }



//
    }

    private void getRequestHeaderDataPagination(int count, String type) {
        try{
        if (type.equals("normal")) {
            batch_list.clear();
        }
        ArrayList<TROUTBatchArrayList> model;
       // if (status.equals("IN") || status.equals("SR") || status.equals("SJ") || status.equals("RM")|| status.equals("RC")){
         //   model = TrOutBatchTableAdapter.getAllBatchDataPagination(ItemId,transferID,count);
//        }
//        else {
           model = TempTrOutBatchTableAdapter.getAllBatchDataPagination(ItemId,count);
//        }
        //   ArrayList<TROUTBatchArrayList> model = TempTrOutBatchTableAdapter.getAllBatchData(ItemId);
        for (int i = 0; i < model.size(); i++) {

            TROUTBatchArrayList data = new TROUTBatchArrayList();
            data.setBatch_Code(model.get(i).getBatch_Code());
            data.setBatch_Date(model.get(i).getBatch_Date());
            //    data.setBatchUomId(model.get(i).getBatch_Uom());
//                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId,  model.get(i).getBatch_Uom()));
            if (model.get(i).getBatch_Uom()==null||model.get(i).getBatch_Uom().equals("")) {
                data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
            } else {
                data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
            }
//                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId,  model.get(i).getBatch_Uom()));
            data.setSysQty(model.get(i).getSysQty());
            data.setAdjQty(model.get(i).getAdjQty());
            data.setLiQty(model.get(i).getLiQty());
            data.setChecked(model.get(i).getChecked());
                batch_list.add(data); //saving data into arraylist

        }
        transferOutBatchAdapter.notifyDataSetChanged(); //notify to the adapater
        }
        catch (Exception e){
            Log.d("selectQuery",String.valueOf(e));
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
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
    public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < batch_list.size(); i++) {
            if (!(batch_list.get(i).getLiQty().equals("0") || batch_list.get(i).getLiQty().equals("0.000"))) {
                return true;
            }
        }
        return false;
    }

    private void getItemData() {
        //    try {
        ArrayList<TROUTBatchArrayList> model;
        if (status.equals("IN") || status.equals("SR") || status.equals("SJ") || status.equals("RM")|| status.equals("RC")){
            model = TrOutBatchTableAdapter.getAllBatchDataTrout(ItemId,transferID);
        }
        else {
            model = TempTrOutBatchTableAdapter.getAllBatchDataForTRout(ItemId);
        }
        //   ArrayList<TROUTBatchArrayList> model = TempTrOutBatchTableAdapter.getAllBatchData(ItemId);
        for (int i = 0; i < model.size(); i++) {

            TROUTBatchArrayList data = new TROUTBatchArrayList();
            data.setBatch_Code(model.get(i).getBatch_Code());
            data.setBatch_Date(model.get(i).getBatch_Date());
            //    data.setBatchUomId(model.get(i).getBatch_Uom());
//                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId,  model.get(i).getBatch_Uom()));
            if (model.get(i).getBatch_Uom()==null||model.get(i).getBatch_Uom().equals("")) {
                data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
            } else {
                data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
            }
//                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId,  model.get(i).getBatch_Uom()));
            data.setSysQty(model.get(i).getSysQty());
            data.setAdjQty(model.get(i).getAdjQty());
            data.setLiQty(model.get(i).getLiQty());
            if (model.get(i).getLiQty().equals("1")&&(status.equals("IN") || status.equals("SR") || status.equals("SJ") || status.equals("RM")|| status.equals("RC")))
            batch_list.add(data);
            else if (status.equals(""))
            batch_list.add(data); //saving data into arraylist

        }
        transferOutBatchAdapter.notifyDataSetChanged(); //notify to the adapater
        //}
//        catch (Exception e){
//            Log.d("selectQuery",String.valueOf(e));
//            showAlertDialog("Alert2", String.valueOf(e), "OK", "", "","");
//        }


    }

    private void initItemsRecylerView() {
        try {
            rvItems = findViewById(R.id.rv_items);
//            setCustomerLayoutManager();
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            transferOutBatchAdapter = new TransferOutApprovalSerialAdapter(this, batch_list, weighingItem, status, VanToVanFlag, reasonId,ItemId);
            rvItems.setAdapter(transferOutBatchAdapter);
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
    public void updateTotalDecimal() {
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
   /* private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                        break;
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
//                    if (total % Integer.parseInt(uomList.get(i).getUpc()) != 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[3] = uomList.get(i).getUomName();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
//                        break;
//                    }
                }
            }
        }

        return returnArray;
    }Arya*/
   private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
       String[] returnArray = {"0", "0", "0", "0"};
       int total = Integer.parseInt(totalQty);

       if (total != 0) {
           for (int i = 0; i < uomList.size(); i++) {
               int upc = Integer.parseInt(uomList.get(i).getUpc());

               // First, find the largest UOM that can divide the total (e.g., cartons).
               if (total >= upc) {
                   int uomQty = total / upc; // Number of full UOMs (e.g., cartons).
                   int remainder = total % upc; // Remaining pieces.

                   returnArray[0] = uomList.get(i).getUomID(); // UOM ID
                   returnArray[3] = uomList.get(i).getUomName(); // UOM Name
                   returnArray[1] = String.valueOf(uomQty); // Number of UOMs (e.g., cartons)
                   returnArray[2] = String.valueOf(remainder); // Remaining pieces (if any)
                   break; // Exit the loop once the UOM is found
               }
           }
       }

       return returnArray;
   }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        int total = Integer.parseInt(totalQty);

        if (total != 0) {
            for (int i = 0; i < uomList.size(); i++) {
                int upc = Integer.parseInt(uomList.get(i).getUpc());

                // If there's a remainder, distribute it into the next available UOM
                if (total >= upc) {
                    int uomQty = total / upc; // Number of smaller UOMs (e.g., pieces).
                    int remainder = total % upc; // Remaining pieces.

                    returnArray[0] = uomList.get(i).getUomID(); // UOM ID
                    returnArray[3] = uomList.get(i).getUomName(); // UOM Name
                    returnArray[1] = String.valueOf(uomQty); // Number of smaller UOMs (e.g., pieces)
                    returnArray[2] = String.valueOf(remainder); // Remaining pieces (if any)
                    break;
                }
            }
        }

        return returnArray;
    }



    @Override
    public void updateTotal() {
        try {

        int adj= TempSerialAdjustTableAdapter.getCountForApproval(ItemId);
        if (adj==0){
            Checked="Y";
            iv_check.setImageDrawable(getDrawable(R.drawable.selected));

        }
        else{
            Checked="N";
            iv_check.setImageDrawable(getDrawable(R.drawable.unselected));

        }
        Integer totalFinal = (totalQty+totalQtyLower)-adj;
        Integer totalAdj = totalFinal;

        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));

//        int total=0;
//        for (int i = 0; i < batch_list.size(); i++) {
//            total=total+Integer.parseInt(batch_list.get(i).getLiQty());
//        }
        if (totalFinal==0){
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

        String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalFinal));
        int higheruomqty = Integer.parseInt(returnArrayH[1]);
        PhyHQty = (String.valueOf(higheruomqty));
        PhyHuom = (returnArrayH[0]);


        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
        int hloweruomqty = Integer.parseInt(returnArrayL[1]);
        PhyLQty = (String.valueOf(hloweruomqty));
        PhyLuom = (returnArrayL[0]);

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

        if (ItemsUOMTableAdapter.getSingleUomName(PhyHuom).equals(ItemsUOMTableAdapter.getSingleUomName(PhyLuom))){
            tvLUom.setVisibility(View.INVISIBLE);
            tvLUomVal.setVisibility(View.INVISIBLE);
        }
        else{
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
        }

        if(hloweruomqty>0){
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
        }else{

            tvLUom.setVisibility(View.INVISIBLE);
            tvLUomVal.setVisibility(View.INVISIBLE);
        }
        if(!PhyLQty.equals("0")) {
            tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyLuom) + " : ");
            tvLUomVal.setText(String.valueOf(PhyLQty));
        }

//        int SysTotal=0;
//        for (int i = 0; i < batch_list.size(); i++) {
//            SysTotal=SysTotal+Integer.parseInt(batch_list.get(i).getSysQty());
//        }
//        int adjtotal=SysTotal- totalFinal;

        String[] returnArrayHadj = getQtyDistribution(uomList, String.valueOf(adj));
        int higheruomqtyAdj = Integer.parseInt(returnArrayHadj[1]);
        AdjHQty = (String.valueOf(higheruomqtyAdj));
        AdjHuom = (returnArrayHadj[0]);


        String[] returnArrayLadj = getLQtyDistribution(uomList, returnArrayHadj[2]);
        int hloweruomqtyAdj = Integer.parseInt(returnArrayLadj[1]);
        AdjLQty = (String.valueOf(hloweruomqtyAdj));
        AdjLuom = (returnArrayLadj[0]);


        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

    }

}
