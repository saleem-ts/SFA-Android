package com.product.sfa.actionhistory.VanToVanTransfer.serial;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.Serial.TransferInSerialAdapter;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TempTrIntBatchTableAdapter;
import com.product.sfa.inventory.VanToVanTransfer.batch.BatchTotal;
import com.product.sfa.inventory.VanToVanTransfer.batch.ReasonFragment;
import com.product.sfa.inventory.VanToVanTransfer.batch.ReasonListener;
import com.product.sfa.inventory.VanToVanTransfer.batch.TROUTBatchArrayList;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class TransferInAHSerialActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners{

    View inventView;
    RelativeLayout rl1,rlReason, rl_check;
    ImageView ivReason,iv_check;
    Animation fadeInAnimation;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty;
    private ArrayList<TROUTBatchArrayList> batch_list = new ArrayList<>();
    private TransferInAHSeriaAdapter   transferinserialAdapter;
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


    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    String AdjHQty,AdjHuom,AdjLQty,AdjLuom ,PhyHQty,PhyLQty,PhyLuom,PhyHuom,transferID;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_transfer_in_ahserial);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            listner();

            rvItems.scrollToPosition(0);
            getRequestHeaderDataPagination(1, "normal");
        }catch(Exception ex) {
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
            transferinserialAdapter.notifyDataSetChanged(); //notify to the adapater
            //}
        }catch(Exception ex) {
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
            iv_check = findViewById(R.id.iv_un_checked);
            progressBar=new ProgressBar(this);
            rl_check = findViewById(R.id.rlchecked);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);

        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }


    }

    private void initValuesToViews(){
//        try {
            if(status.equals("IN") ||status.equals("RC") || status.equals("SR") || status.equals("SJ") || status.equals("RM")|| status.equals("RC")){
                btDone.setVisibility(View.GONE);

            }else {
                btDone.setVisibility(View.VISIBLE);
            }

            tvTitle.setText(getResources().getString(R.string.transfer_in_item_detail));
            tvItemName.setText(ItemName);
            tvItemCode.setText((RouteItemsTableAdapter.getSingleItemCode(ItemCode)));

            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            if(frompage.equals("complete"))
            {
                totalQty = Integer.parseInt(confirmHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmHUom));
                totalQtyLower = Integer.parseInt(confirmLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmLUom));

                if(Integer.parseInt(confirmHQty) > 0){
                    tvHUomName.setVisibility(View.VISIBLE);
                    tvHUomQty.setVisibility(View.VISIBLE);

                }
                if(Integer.parseInt(confirmLQty) > 0){
                    tvLowerUomName.setVisibility(View.VISIBLE);
                    tvLuomQty.setVisibility(View.VISIBLE);

                }
                if ((totalQty) > 0) {
                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(confirmHUom) + " - " + confirmHQty );//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + "    " + currHUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currHQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " )");
                    tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(confirmHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + confirmHQty + " " + ItemsUOMTableAdapter.getSingleUomName(confirmHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " - " + confirmLQty );//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + "    " + currLUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currLQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " )");

                    tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, confirmLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + confirmLQty + " " + ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

                }
            }
            else {
                totalQty = Integer.parseInt(currHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom));
                totalQtyLower = Integer.parseInt(currLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom));

                if (Integer.parseInt(currHQty) > 0) {
                    tvHUomName.setVisibility(View.VISIBLE);
                    tvHUomQty.setVisibility(View.VISIBLE);
                }
                if (Integer.parseInt(currLQty) > 0) {
                    tvLowerUomName.setVisibility(View.VISIBLE);
                    tvLuomQty.setVisibility(View.VISIBLE);
                }
                if ((totalQty) > 0) {


                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currHUom) + " - " + currHQty);//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + "    " + currHUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currHQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " )");
                    tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + currHQty + " " + ItemsUOMTableAdapter.getSingleUomName(currHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(currLUom) + " - " + currLQty);//+ " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + "    " + currLUom + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(currLQty) + "" + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " )");

                    tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, currLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + currLQty + " " + ItemsUOMTableAdapter.getSingleUomName(currLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }

            }
             footervalues();
//        }
//        catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
//        }

    }
private  void footervalues(){
        higheruomqty=Integer.parseInt(String.valueOf(confirmHQty));
    if(higheruomqty>0){
        tvHUom.setVisibility(View.VISIBLE);
        tvTotal.setVisibility(View.VISIBLE);
    }
    else{
        tvHUom.setVisibility(View.INVISIBLE);
        tvTotal.setVisibility(View.INVISIBLE);
    }
    tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(confirmHUom) + " : ");
    tvTotal.setText(String.valueOf(confirmHQty));

    if (ItemsUOMTableAdapter.getSingleUomName(confirmHUom).equals(ItemsUOMTableAdapter.getSingleUomName(confirmLQty))){
        tvLUom.setVisibility(View.INVISIBLE);
        tvLUomVal.setVisibility(View.INVISIBLE);
    }
    else{
        tvLUom.setVisibility(View.VISIBLE);
        tvLUomVal.setVisibility(View.VISIBLE);
    }
    hloweruomqty=Integer.parseInt(String.valueOf(confirmLQty));
    if(hloweruomqty>0){
        tvLUom.setVisibility(View.VISIBLE);
        tvLUomVal.setVisibility(View.VISIBLE);
    }else{

        tvLUom.setVisibility(View.INVISIBLE);
        tvLUomVal.setVisibility(View.INVISIBLE);
    }
    tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(confirmLUom) + " : ");
    tvLUomVal.setText(String.valueOf(confirmLQty));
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
    private void initItemsRecylerView() {
        try {
            rvItems = findViewById(R.id.rv_items);
//            setCustomerLayoutManager();
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            transferinserialAdapter = new TransferInAHSeriaAdapter(this, batch_list);
            rvItems.setAdapter(transferinserialAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}