package com.product.sfa.inventory.V2VTRANSFER.TransferIn.Serial;

import android.annotation.TargetApi;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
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
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TempTrOutBatchTableAdapter;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TrOutBatchTableAdapter;
import com.product.sfa.inventory.VanToVanTransfer.batch.BatchTotal;
import com.product.sfa.inventory.VanToVanTransfer.batch.ReasonFragment;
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

public class TransferInSerialActivity extends AppCompatActivity implements  BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners, ReasonListener {

    View inventView;
    RelativeLayout rl1,rlReason, rl_check;
    ImageView ivReason,iv_check;
    Animation fadeInAnimation;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty,tvTotHqty,tvTotLQty;
    private ArrayList<TROUTBatchArrayList> batch_list = new ArrayList<>();
    private TransferInSerialAdapter transferOutBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc;
    LinearLayout llPromotionType;
    String ItemCode,ItemName,Type,Location,ItemId,ItemDesc,VanToVanFlag;
    String Index,status,reqQty,reqLowerUom,reqLowerQty;
    String confirmHQty,confirmLQty,confirmHUom,confirmLUom;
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
    String reasonId,currHQty,currLQty,currHUom,currLUom,frompage,
            Checked = "N";;
    ProgressBar progressBar;

    LinearLayout iv_un_checked;
    View view_unselected;
    TextView tvUnChecked,tvTotalLabel;


    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    String AdjHQty,AdjHuom,AdjLQty,AdjLuom ,PhyHQty,PhyLQty,PhyLuom,PhyHuom,transferID;
    LinearLayout llhuomval,llluomval,llhuom,llluom;;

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
        setContentView(R.layout.activity_van_to_van_serial_new);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        listner();
        ArrayList<TROUTBatchArrayList> model = TempTrIntBatchTableAdapter.getAllChecked(ItemId);
        TempSerialAdjustTableAdapter.insertData(model);

        rvItems.scrollToPosition(0);
        getRequestHeaderDataPagination(1, "normal");
//        getItemData();
        updateTotal();
       } catch (Exception ex) {
           ex.printStackTrace();
           StackTraceElement element = ex.getStackTrace()[0];
           String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
           String fullMessage = String.valueOf(ex) + "\n" + location;
           showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

       }
    }

    private void getRequestHeaderDataPagination(int count, String type) {
        try{
        if (type.equals("normal")) {
            batch_list.clear();
        }
        String bsaeuom=RouteItemsTableAdapter.getBaseUom(ItemId);
        String bsaeuomName=ItemsUOMTableAdapter.getSingleUomName(bsaeuom);
        String bsaeuomUpc=RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId,  bsaeuom);

        ArrayList<TROUTBatchArrayList> model = TempTrIntBatchTableAdapter.getAllBatchDataPagination(ItemId,count);
        for (int i = 0; i < model.size(); i++) {
            TROUTBatchArrayList data = new TROUTBatchArrayList();
            data.setBatch_Code(model.get(i).getBatch_Code());
            data.setBatch_Date(model.get(i).getBatch_Date());
            data.setItemId(model.get(i).getItemId());
            //    data.setBatchUomId(model.get(i).getBatch_Uom());
            data.setBatchUomUpc(bsaeuomUpc);
//                if (model.get(i).getBatch_Uom().equals("")) {
//                    data.setBatch_Uom(ItemsTableAdapter.getBaseUom(ItemId));
//                } else {
            data.setBatch_Uom(bsaeuomName);
//                }
            data.setSysQty(model.get(i).getSysQty());
            data.setAdjQty(model.get(i).getAdjQty());
            data.setLiQty(model.get(i).getLiQty());
            data.setChecked(model.get(i).getChecked());
            data.setDln_id(model.get(i).getDln_id());
            if (!model.get(i).getSysQty().equals("0"))
                batch_list.add(data); //saving data into arraylist

        }
        transferOutBatchAdapter.notifyDataSetChanged(); //notify to the adapater
        //}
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

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    private void cast() {
        try {
//            inventView = findViewById(R.id.abl_customer_selection);
//            rl1 = inventView.findViewById(R.id.rl_title);
//            tvTitle = inventView.findViewById(R.id.tv_activity_title);
//            tvNodata = findViewById(R.id.tv_nodata);
//            tvTotal = findViewById(R.id.tv_total_load_qty_Uom_count);
//            tvHUom = findViewById(R.id.tv_total_load_qty_Uom);
//            tvLUom = findViewById(R.id.tv_total_load_qty_Uom1);
//            tvLUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
//            btDone = findViewById(R.id.btn_done_loadin_batch);
//            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
//            tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
//            tvItemDesc = findViewById(R.id.tv_item_desc_load_in_details_adapter);
//            tvType = findViewById(R.id.tv_trans_load_in_details_adapter);
//            llPromotionType = findViewById(R.id.li_promotion_type);
//            tvLocation = findViewById(R.id.tv_trans_type_load_in_details_adapter);
//            tvHUomName = findViewById(R.id.tv_higher_uom_name_batch);
//            tvLowerUomName = findViewById(R.id.tv_lower_uom_name_batch);
//            tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_batch);
//            tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_batch);
//            //sp_Reason = findViewById(R.id.sp_Reason);
//            rlReason = findViewById(R.id.rl_reason);
//            ivReason = findViewById(R.id.iv_reason);
//            iv_check = findViewById(R.id.iv_un_checked);
            inventView = findViewById(R.id.abl_customer_selection);
            rl1 = inventView.findViewById(R.id.rl_back);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
            tvItemDesc = findViewById(R.id.tv_item_desc_load_in_details_adapter);
            iv_un_checked = findViewById(R.id.iv_un_checked);
            view_unselected = findViewById(R.id.view_unselected);
            tvUnChecked = findViewById(R.id.tv_unselected);
            btDone = findViewById(R.id.btn_done_loadin_batch);
            tvHUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvTotalLabel = findViewById(R.id.tvTotalLabel);
            tvLUom = findViewById(R.id.tvLuom);
            tvTotal = findViewById(R.id.tvSelHQty);
            tvLUomVal = findViewById(R.id.tvSelLQty);
            tvType = findViewById(R.id.tv_type);
            tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_serial);
            tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_serial);
            tvTotHqty = findViewById(R.id.tv_totalHQty);
            tvTotLQty = findViewById(R.id.tv_totalLQty);
            llhuomval = findViewById(R.id.ll_huomval);
            llluomval = findViewById(R.id.ll_lower_uom_total);
            llhuom = findViewById(R.id.llhuom);
            llluom = findViewById(R.id.ll_lower_uom);



            progressBar=new ProgressBar(this);
            rl_check = findViewById(R.id.rlchecked);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);

        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }


    }

    private void initValuesToViews(){
        try {
            if(status.equals("IN") ||status.equals("RC") || status.equals("SR") || status.equals("SJ") || status.equals("RM")|| status.equals("RC")){
                btDone.setVisibility(View.GONE);
               disableClicks();

            }else {
                btDone.setVisibility(View.VISIBLE);
            }

            tvTitle.setText(getResources().getString(R.string.transfer_in_item_detail));
            tvTotalLabel.setText(getResources().getString(R.string.TotalTransferQuantity));
            tvItemName.setText(ItemName);
            tvItemCode.setText((RouteItemsTableAdapter.getSingleItemCode(ItemCode)));

            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            if(frompage.equals("complete"))
            {
                tvItemCode.setText((RouteItemsTableAdapter.getSingleItemCode(ItemId)));
                totalQty = Integer.parseInt(confirmHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmHUom));
                totalQtyLower = Integer.parseInt(confirmLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmLUom));

                if(Integer.parseInt(confirmHQty) > 0){
                    tvTotHqty.setVisibility(View.VISIBLE);
                    tvHUomQty.setVisibility(View.VISIBLE);
                }
                else{
                    tvTotHqty.setVisibility(View.GONE);
                    tvHUomQty.setVisibility(View.GONE);
                }
                if(Integer.parseInt(confirmLQty) > 0){
                    tvTotLQty.setVisibility(View.VISIBLE);
                    tvLuomQty.setVisibility(View.VISIBLE);
                }
                else {
                    tvTotLQty.setVisibility(View.GONE);
                    tvLuomQty.setVisibility(View.GONE);
                }
                if ((totalQty) > 0) {
//                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(confirmHUom) + " - " + confirmHQty );//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + "    " + currHUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currHQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " )");
//                    tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(confirmHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + confirmHQty + " " + ItemsUOMTableAdapter.getSingleUomName(confirmHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " - " + confirmLQty );//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + "    " + currLUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currLQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " )");
//
//                    tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + confirmLQty + " " + ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

                    tvHUomQty.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(confirmHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                    tvTotHqty.setText( currHQty + " " + ItemsUOMTableAdapter.getSingleUomName(confirmHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );

                    tvLuomQty.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                    tvTotLQty.setText( currLQty + " " + ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );



                }
            }
            else {
                totalQty = Integer.parseInt(currHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom));
                totalQtyLower = Integer.parseInt(currLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom));

                if (Integer.parseInt(currHQty) > 0) {
                    tvTotHqty.setVisibility(View.VISIBLE);
                    tvHUomQty.setVisibility(View.VISIBLE);
                }
                if (Integer.parseInt(currLQty) > 0) {
                    tvLowerUomName.setVisibility(View.VISIBLE);
                    tvTotLQty.setVisibility(View.VISIBLE);
                }
                if ((totalQty) > 0) {



                    tvHUomQty.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                    tvTotHqty.setText( currHQty + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );

                    tvLuomQty.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                    tvTotLQty.setText( currLQty + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );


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




            iv_un_checked.setOnClickListener(new View.OnClickListener() {
                @TargetApi(Build.VERSION_CODES.N)
                @Override
                public void onClick(View v) {
                    try {
                        if (Checked.equals("N")) {
                            if (!(isFinishing()) && !progressBar.isShowing()) {
                                progressBar.setCancelable(false);
                                progressBar.show();
                            }
                            new Handler().postDelayed(() -> {
                                try {
                                    Checked = "Y";
                                    iv_un_checked.setBackground(getDrawable(R.drawable.bg_item_rounded_pink));
                                    view_unselected.setBackground(getDrawable(R.drawable.loadin_seleceted_sl_ld));
                                    tvUnChecked.setText(getResources().getString(R.string.Unselect_all));

                                    // ArrayList<BatchArrayList> model1 = TempTrOutBatchTableAdapter.getAllBatchDataNewUnchecked(itemId, dspId,"S");

                                    TempSerialAdjustTableAdapter.deleteDetail();
//                                    batch_list.forEach(model -> model.setAdjQty("0"));
//                                    batch_list.forEach(model -> model.setLiQty("1"));

                                    ArrayList<TROUTBatchArrayList> model1 = TempTrIntBatchTableAdapter.getAllBatchData(ItemId,transferID);
                                    TempSerialAdjustTableAdapter.insertAll(model1,Checked);

                                    //LoadInBatchTableAdapter.UpdateCheckedStatus(itemId,dspId,"S",Checked);
                                    //ArrayList<BatchArrayList> model1 = LoadInBatchTableAdapter.getAllBatchDataNewchecked(itemId, dspId,"S");
//                                    for (int i = 0; i < serial_batch_List.size(); i++) {
//                                        BatchArrayList model = serial_batch_List.get(i);
//                                        model.setChecked("Y");
//                                    }
                                    getRequestHeaderDataPagination(1, "normal");
                                  //  transferOutBatchAdapter.notifyDataSetChanged();
                                    // checkedCount();
                                    updateTotal();
                                } finally {
                                    // Hide ProgressBar after execution
                                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                                        progressBar.dismiss();
                                    }
                                }
                                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                                    progressBar.dismiss();
                                }
                            }, 500); // Optional delay




                        }
                        else {
                            if (!(isFinishing()) && !progressBar.isShowing()) {
                                progressBar.setCancelable(false);
                                progressBar.show();
                            }
                            new Handler().postDelayed(() -> {
                                try {
                                    Checked = "N";

                                    iv_un_checked.setBackground(getDrawable(R.drawable.bg_item_rounded_pink));
                                    view_unselected.setBackground(getDrawable(R.drawable.circle_white));
                                    tvUnChecked.setText(getResources().getString(R.string.select_all));
                                    //LoadInBatchTableAdapter.UpdateCheckedStatus(itemId,dspId,"S",Checked);



//                                    for (int i = 0; i < serial_batch_List.size(); i++) {
//                                        BatchArrayList model = serial_batch_List.get(i);
//                                        model.setChecked("N");
//                                    }
                                    TempSerialAdjustTableAdapter.deleteDetail();

                                    ArrayList<TROUTBatchArrayList> model1 = TempTrIntBatchTableAdapter.getAllBatchData(ItemId,transferID);
                                    TempSerialAdjustTableAdapter.insertAll(model1,Checked);
//                                    ArrayList<TROUTBatchArrayList> model1 = TempTrIntBatchTableAdapter.getAllBatchData(ItemId);
//                                    TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedVanToVanTrIn(model1);
                                    getRequestHeaderDataPagination(1, "normal");
//                                    batch_list.forEach(model -> model.setLiQty("0"));
//                                    batch_list.forEach(model -> model.setAdjQty("1"));
//                                    transferOutBatchAdapter.notifyDataSetChanged();
                                    // checkedCount();
                                    updateTotal();
                                } finally {
                                    // Hide ProgressBar after execution
                                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                        progressBar.dismiss();
                                    }
                                }

                                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                                    progressBar.dismiss();
                                }
                            }, 500); // Optional delay



                        }


                    } catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                    }
                }
            });




            btDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Start animation before heavy processing (if applicable)
                    btDone.startAnimation(fadeInAnimation);

                    // Show ProgressBar
                    if (!(isFinishing()) && !progressBar.isShowing()) {
                        progressBar.setCancelable(false);
                        progressBar.show();
                    }

                    // Perform database operations in a background thread
                    new Thread(() -> {
                        batch_list.clear();
                        batch_list = TempSerialAdjustTableAdapter.getAllSerialData(ItemId);

                        int i = 0;
                        for (i = 0; i < batch_list.size(); i++) {
                            TempTrIntBatchTableAdapter.updateChecked(ItemId, batch_list.get(i).getBatch_Code(), batch_list.get(i).getChecked());
                        }

                        // Return to main thread
                        int finalI = i;
                        new Handler(Looper.getMainLooper()).post(() -> {
                            if (finalI == batch_list.size()) {
                                Intent intent = new Intent();
                                intent.putExtra("Huom", PhyHuom);
                                intent.putExtra("HuomVal", PhyHQty);
                                intent.putExtra("Luom", PhyLuom);
                                intent.putExtra("LuomVal", PhyLQty);
                                intent.putExtra("AdjHuom", AdjHuom);
                                intent.putExtra("AdjHuomVal", AdjHQty);
                                intent.putExtra("AdjLuom", AdjLuom);
                                intent.putExtra("AdjLuomVal", AdjLQty);
                                intent.putExtra("Index", Index);
                                setResult(RESULT_OK, intent);

                                // Dismiss ProgressBar
                                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                    progressBar.dismiss();
                                }
                                finish();
                            }
                        });
                    }).start();
                }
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

        ArrayList<TROUTBatchArrayList> model = TempTrIntBatchTableAdapter.getAllBatchData(ItemId);

        //   ArrayList<TROUTBatchArrayList> model = TempTrOutBatchTableAdapter.getAllBatchData(ItemId);
//        for (int i = 0; i < model.size(); i++) {
//
//            TROUTBatchArrayList data = new TROUTBatchArrayList();
//            data.setBatch_Code(model.get(i).getBatch_Code());
//            data.setBatch_Date(model.get(i).getBatch_Date());
//            //    data.setBatchUomId(model.get(i).getBatch_Uom());
////                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId,  model.get(i).getBatch_Uom()));
//            if (model.get(i).getBatch_Uom()==null||model.get(i).getBatch_Uom().equals("")) {
//                data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
//            } else {
//                data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
//            }
////                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId,  model.get(i).getBatch_Uom()));
//            data.setSysQty(model.get(i).getSysQty());
//            data.setAdjQty(model.get(i).getAdjQty());
//            data.setLiQty(model.get(i).getLiQty());
////
//            batch_list.add(data); //saving data into arraylist
//
//        }

        for (int i = 0; i < model.size(); i++) {
            TROUTBatchArrayList data = new TROUTBatchArrayList();
            data.setBatch_Code(model.get(i).getBatch_Code());
            data.setBatch_Date(model.get(i).getBatch_Date());
            //    data.setBatchUomId(model.get(i).getBatch_Uom());
            data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId,  RouteItemsTableAdapter.getBaseUom(ItemId)));
//                if (model.get(i).getBatch_Uom().equals("")) {
//                    data.setBatch_Uom(ItemsTableAdapter.getBaseUom(ItemId));
//                } else {
            data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
//                }
            data.setSysQty(model.get(i).getSysQty());
            data.setAdjQty(model.get(i).getAdjQty());
            data.setLiQty(model.get(i).getLiQty());
//                data.setDspSerialId(model.get(i).getDspSerialId());
//                data.setDspDetailId(model.get(i).getDspDetailId());
            if (!model.get(i).getSysQty().equals("0"))
                batch_list.add(data); //saving data into arraylist

        }
        transferOutBatchAdapter.notifyDataSetChanged(); //notify to the adapater
        //}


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
            transferOutBatchAdapter = new TransferInSerialAdapter(this, batch_list, weighingItem, status, VanToVanFlag, reasonId, ItemId);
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
    }
Arya*/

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
//        try {


         try{

        int totalFinal= TempSerialAdjustTableAdapter.getCountNewChecked(ItemId);
        if (totalFinal==totalQty+totalQtyLower){
            Checked="Y";
            iv_un_checked.setBackground(getDrawable(R.drawable.bg_item_rounded_pink));
            view_unselected.setBackground(getDrawable(R.drawable.loadin_seleceted_sl_ld));
            tvUnChecked.setText(getResources().getString(R.string.Unselect_all));

        }
        else  {
            Checked="N";

            iv_un_checked.setBackground(getDrawable(R.drawable.bg_item_rounded_pink));
            view_unselected.setBackground(getDrawable(R.drawable.circle_white));
            tvUnChecked.setText(getResources().getString(R.string.select_all));
        }
//        else {
//            Checked="N";
//            iv_check.setImageDrawable(getDrawable(R.drawable.unselected));
//        }
        Integer adj = (totalQty+totalQtyLower)-totalFinal;
        Integer totalAdj = adj;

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
        tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyHuom) );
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
            tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyLuom) );
            tvLUomVal.setText(String.valueOf(PhyLQty));
        }

//        int SysTotal=0;
//        for (int i = 0; i < batch_list.size(); i++) {
//            SysTotal=SysTotal+Integer.parseInt(batch_list.get(i).getSysQty());
//        }
//        int adjtotal=SysTotal- total;
        String[] returnArrayHadj = getQtyDistribution(uomList, String.valueOf(totalAdj));
        int higheruomqtyAdj = Integer.parseInt(returnArrayHadj[1]);
        AdjHQty = (String.valueOf(higheruomqtyAdj));
        AdjHuom = (returnArrayHadj[0]);


        String[] returnArrayLadj = getLQtyDistribution(uomList, returnArrayHadj[2]);
        int hloweruomqtyAdj = Integer.parseInt(returnArrayLadj[1]);
        AdjLQty = (String.valueOf(hloweruomqtyAdj));
        AdjLuom = (returnArrayLadj[0]);


        if(status.equals("IN") ||status.equals("RC") || status.equals("SR") || status.equals("SJ") || status.equals("RM")|| status.equals("RC")){
           disableClicks();
        }
         } catch (Exception ex) {
             ex.printStackTrace();
             StackTraceElement element = ex.getStackTrace()[0];
             String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
             String fullMessage = String.valueOf(ex) + "\n" + location;
             showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

         }

    }

    public void disableClicks(){
      //  iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));
        iv_un_checked.setSelected(false);
        iv_un_checked.setEnabled(false); // Disable the checkbox
        iv_un_checked.setClickable(false); // Prevent further clicks

    }



}
