package com.product.sfa.inventory.VanToVanTransfer.batch;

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
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TempTrOutBatchTableAdapter;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TrOutBatchTableAdapter;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class TransferOutApprovalBatchActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners, ReasonListener {

    View inventView;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty;
    private ArrayList<TROUTBatchArrayList> batch_list = new ArrayList<>();
    private TransferOutApprovalBatchAdapter transferOutBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc;
    LinearLayout llPromotionType;
    String ItemCode,ItemName,Type,Location,ItemId,ItemDesc,VanToVanFlag;
    String Index,status,reqQty,reqLowerUom,reqLowerQty,ApprovalQtyAchieved;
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
    int totalQty = 0,totalQtyLower=0,totalQty1 = 0,totalQtyLower1=0;
    double totalQtyDb = 0,totalQtyLowerDb=0,totalQty1Db = 0,totalQtyLower1Db=0;
    Spinner sp_Reason;
    RecyclerView rvItems;
    String reasonId,currHQty,currLQty,currHUom,currLUom;


    String AdjHQty,AdjHuom,AdjLQty,AdjLuom ,PhyHQty,PhyLQty,PhyLuom,PhyHuom,transferID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
      try{
        StockBatchTableAdapter.init(this);
        TempTrOutBatchTableAdapter.init(this);
        TrOutBatchTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_van_to_van_batch);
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
            weighingItem = (getIntent().getStringExtra("WeighingItem"));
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
        try {
            if (ApprovalQtyAchieved.equals("Y")) {
                btDone.setVisibility(View.GONE);
            } else {
                btDone.setVisibility(View.VISIBLE);
            }

            tvTitle.setText(getResources().getString(R.string.transfer_out_item_detail));
            tvItemName.setText(ItemName);
            //      tvItemDesc.setText(ItemDesc);
            tvItemCode.setText(ItemCode);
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
         if (weighingItem.equals("Y")){
             totalQtyDb = Double.parseDouble(currHQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom));
             totalQtyLowerDb = Double.parseDouble(currLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom));

             if(Double.parseDouble(currHQty) > 0){
                 tvHUomName.setVisibility(View.VISIBLE);
                 tvHUomQty.setVisibility(View.VISIBLE);
                 tvLowerUomName.setVisibility(View.VISIBLE);
                 tvLuomQty.setVisibility(View.VISIBLE);
             }
             else {
                 tvHUomName.setVisibility(View.GONE);
                 tvHUomQty.setVisibility(View.GONE);
             }
             if(Double.parseDouble(currLQty) > 0){

                 tvLowerUomName.setVisibility(View.VISIBLE);
                 tvLuomQty.setVisibility(View.VISIBLE);
             }
             else {
                 tvLowerUomName.setVisibility(View.GONE);
                 tvLuomQty.setVisibility(View.GONE);
             }

         }
         else {
            totalQty = Integer.parseInt(currHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom));
            totalQtyLower = Integer.parseInt(currLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom));

            if (Integer.parseInt(currHQty) > 0) {
                tvHUomName.setVisibility(View.VISIBLE);
                tvHUomQty.setVisibility(View.VISIBLE);
                tvLowerUomName.setVisibility(View.VISIBLE);
                tvLuomQty.setVisibility(View.VISIBLE);
            } else {
                tvHUomName.setVisibility(View.GONE);
                tvHUomQty.setVisibility(View.GONE);
            }
            if (Integer.parseInt(currLQty) > 0) {

                tvLowerUomName.setVisibility(View.VISIBLE);
                tvLuomQty.setVisibility(View.VISIBLE);
            } else {
                tvLowerUomName.setVisibility(View.GONE);
                tvLuomQty.setVisibility(View.GONE);
            }
        }

//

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
                    finish();

//                    int i=0;
//                    for (i=0;i<batch_list.size();i++) {
//                       // if (Integer.parseInt(batch_list.get(i).getLiQty()) > 0){
//                            TempTrOutBatchTableAdapter.update_BatchdataApproval(ItemId, batch_list.get(i).getBatch_Code(), batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty());
//                    //}
//                    }
//
//                    if (i==batch_list.size()){
//                        Intent intent = new Intent();
//
//                        intent.putExtra("Index", (Index));
//
//                        intent.putExtra("ApprovalQtyAchieved", "Y");
//                        // intent.putExtra("reasonId", reasonId);
//                        setResult(RESULT_OK, intent);
//                        finish();
//
//                    }

//                            } else {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_select_any_reason_for_not_loadin), getResources().getString(R.string.ok), "", "", "");
//                            }

                        }
//                    } else {
//                        showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
//                                "Ok", "", "", null);
//                    }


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
        ArrayList<TROUTBatchArrayList> model;
//if (status.equals("IN") || status.equals("SR") || status.equals("SJ") || status.equals("RM")|| status.equals("RC")){
//    model = TrOutBatchTableAdapter.getAllBatchDataTrout(ItemId,transferID);
//}
//else {
    model = TempTrOutBatchTableAdapter.getAllBatchDataForTRout(ItemId);
       //  }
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
                data.setAppr_adjQty(model.get(i).getAppr_adjQty());
                data.setLiQty(model.get(i).getLiQty());
//                data.setDspSerialId(model.get(i).getDspSerialId());
//                data.setDspDetailId(model.get(i).getDspDetailId());
                batch_list.add(data); //saving data into arraylist

            }
            transferOutBatchAdapter.notifyDataSetChanged(); //notify to the adapater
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
            transferOutBatchAdapter = new TransferOutApprovalBatchAdapter(this, batch_list, weighingItem, status, VanToVanFlag, reasonId);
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

     try{
        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));

        int total=0;
        for (int i = 0; i < batch_list.size(); i++) {
            totalQtyD=totalQtyD+Double.parseDouble(batch_list.get(i).getLiQty());
        }
        if (totalQtyD==0){
            tvHUom.setVisibility(View.GONE);
            tvTotal.setVisibility(View.GONE);
            tvLUom.setVisibility(View.GONE);
            tvLUomVal.setVisibility(View.GONE);}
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

        if(higheruomqty>0){
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
        }
        else{
            tvHUom.setVisibility(View.GONE);
            tvTotal.setVisibility(View.GONE);
        }
        tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyHuom) + " : ");
        tvTotal.setText(String.valueOf(PhyHQty));

        if (ItemsUOMTableAdapter.getSingleUomName(PhyHuom).equals(ItemsUOMTableAdapter.getSingleUomName(PhyLuom))){
            tvLUom.setVisibility(View.GONE);
            tvLUomVal.setVisibility(View.GONE);
        }
        else{
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
        }

        if(hloweruomqty>0){
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
        }else{

            tvLUom.setVisibility(View.GONE);
            tvLUomVal.setVisibility(View.GONE);
        }
        if(!PhyLQty.equals("0")) {
            tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyLuom) + " : ");
            tvLUomVal.setText(String.valueOf(PhyLQty));
        }

        double SysTotal=0;
        for (int i = 0; i < batch_list.size(); i++) {
            SysTotal=SysTotal+Double.parseDouble(batch_list.get(i).getSysQty());
        }
        double adjtotal=SysTotal- total;
        String[] returnArrayHadj = getQtyDistribution(uomList, String.valueOf(adjtotal),weighingItem);
        double higheruomqtyAdj = Double.parseDouble(returnArrayHadj[1]);
        AdjHQty = (String.valueOf(higheruomqtyAdj));
        AdjHuom = (returnArrayH[0]);


        String[] returnArrayLadj = getLQtyDistribution(uomList, returnArrayHadj[2],weighingItem);
        double hloweruomqtyAdj = Double.parseDouble(returnArrayLadj[1]);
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
    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty,String spec) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (spec.equals("Y")){
            if (Double.parseDouble(totalQty) != 0) {
                double total = Double.parseDouble(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total % Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                        break;
                    } else {
                        if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0) {
                            returnArray[0] = uomList.get(i).getUomID();
                            returnArray[3] = uomList.get(i).getUomName();
                            returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                            returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                            break;
                        }
                    }
                }
            }
        }
        else {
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
        }}

        return returnArray;
    }
    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty,String spec) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (spec.equals("Y")){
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
        }
        else{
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
        }}

        return returnArray;
    }
   /*private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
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

    */
    @Override
    public void updateTotal() {
        try {

        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));

        int total=0;
        for (int i = 0; i < batch_list.size(); i++) {
            total=total+Integer.parseInt(batch_list.get(i).getLiQty());
        }
if (total==0){
    tvHUom.setVisibility(View.GONE);
    tvTotal.setVisibility(View.GONE);
    tvLUom.setVisibility(View.GONE);
    tvLUomVal.setVisibility(View.GONE);}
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

        if(higheruomqty>0){
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
        }
        else{
                tvHUom.setVisibility(View.GONE);
                tvTotal.setVisibility(View.GONE);
        }
        tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyHuom) + " : ");
        tvTotal.setText(String.valueOf(PhyHQty));

        if (ItemsUOMTableAdapter.getSingleUomName(PhyHuom).equals(ItemsUOMTableAdapter.getSingleUomName(PhyLuom))){
            tvLUom.setVisibility(View.GONE);
            tvLUomVal.setVisibility(View.GONE);
        }
        else{
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
        }

        if(hloweruomqty>0){
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
        }else{

            tvLUom.setVisibility(View.GONE);
            tvLUomVal.setVisibility(View.GONE);
        }
        if(!PhyLQty.equals("0")) {
            tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyLuom) + " : ");
            tvLUomVal.setText(String.valueOf(PhyLQty));
        }

        int SysTotal=0;
        for (int i = 0; i < batch_list.size(); i++) {
            SysTotal=SysTotal+Integer.parseInt(batch_list.get(i).getSysQty());
        }
        int adjtotal=SysTotal- total;
        String[] returnArrayHadj = getQtyDistribution(uomList, String.valueOf(adjtotal),weighingItem);
        int higheruomqtyAdj = Integer.parseInt(returnArrayHadj[1]);
        AdjHQty = (String.valueOf(higheruomqtyAdj));
        AdjHuom = (returnArrayH[0]);


        String[] returnArrayLadj = getLQtyDistribution(uomList, returnArrayHadj[2],weighingItem);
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
