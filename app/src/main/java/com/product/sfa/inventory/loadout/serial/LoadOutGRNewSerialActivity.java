package com.product.sfa.inventory.loadout.serial;

import android.annotation.TargetApi;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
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
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.serialListener;
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.inventory.loadout.batch.TempLoadOutBatchTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustLoadOutTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadOutGRNewSerialActivity extends AppCompatActivity implements  CustomAlertDialog.OnAlertButtonClickListeners, serialListener {
    View inventView;
    RelativeLayout rl1;
    TextView tvTitle, tvNodata, tvTotal, tvHUomName, tvHUomQty, tvLowerUomName, tvLuomQty;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private LoadOutGRNewSerialAdapter loadOutGRAdapter;
    Button btDone;
    String Checked="N";
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    TextView tvItemCode, tvItemName, tvHUom, tvLUom, tvLUomVal,tvUnChecked;
    LinearLayout llhuomval,llluomval,llhuom,llluom;;
    String Index, status, reqQty, reqLowerUom, reqLowerQty;
    String HigherUOMname = " ", HigherUOMnameId = "", weighingItem;
    String LowerUOMname = " ", LowerUOMnameId = " ", reqUom;
    int higheruomqty;
    int hloweruomqty;
    ProgressBar progressBar;
    double higheruomqtyDb;
    double hloweruomqtyDb;
    String AdjHigherUOMname = " ", AdjHigherUOMnameId = " ", dspId, lineNumber, hUOM;
    String AdjLowerUOMname = " ", AdjLowerUOMnameId = " ";
    int Adjhigheruomqty;
    int Adjhloweruomqty;
    double AdjhigheruomqtyDb;
    double AdjhloweruomqtyDb, totalQtyD = 0.0;
    int totalQty = 0, totalQtyLower = 0,AlltotalQty=0;
    Spinner sp_Reason;
    RecyclerView rvItems;
    String reasonId;
    View view_unselected;
    LinearLayout iv_un_checked;


    TextView tv_total_load_qty;
    String itemId, itemCode, itemName, vanStkTotal, vanStkHUom, vanStkHQty, vanStkLUom, vanStkLQty ,VanToVanFlag;
    String item;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            TempLoadOutBatchTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            TempSerialAdjustTableAdapter.init(this);
            TempSerialAdjustLoadOutTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_load_our_grnew_serial);
            TempSerialAdjustLoadOutTableAdapter.deleteDetail();
            getIntentValues();
            cast();
            initValuesToViews();

            // getItemData();
            ArrayList<BatchArrayList> model1 = TempLoadOutBatchTableAdapter.getAllBatchDataNewGDUncheckedData(itemId,"S");
            TempSerialAdjustLoadOutTableAdapter.insertAllBatchDataUpdatedLoadout(model1);

            initItemsRecylerView();
            listner();
            rvItems.scrollToPosition(0);
            getItemDataPagination( 1,"normal");
//        updateTotal();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
            reasonId = (getIntent().getStringExtra("reasonId"));
            reqLowerUom = (getIntent().getStringExtra("reqLowerUom"));
            reqLowerQty = (getIntent().getStringExtra("reqLowerQty"));

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    private void cast() {
        try {
            inventView = findViewById(R.id.abl_customer_selection);
            rl1 = inventView.findViewById(R.id.rl_title);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            tvNodata = findViewById(R.id.tv_nodata);
            tvTotal = findViewById(R.id.tvSelHQty);
            tvHUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvLUom = findViewById(R.id.tvLuom);
            tvLUomVal = findViewById(R.id.tvSelLQty);
            tv_total_load_qty = findViewById(R.id.tvTotalLabel);
            btDone = findViewById(R.id.btn_done_loadin_batch);
            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
//            tvItemDesc = findViewById(R.id.tv_item_desc_load_in_details_adapter);
//            tvType = findViewById(R.id.tv_trans_load_in_details_adapter);
//            llPromotionType = findViewById(R.id.li_promotion_type);
//            tvLocation = findViewById(R.id.tv_trans_type_load_in_details_adapter);
            tvHUomName = findViewById(R.id.tv_higher_uom_qty_name_serial);
            tvLowerUomName = findViewById(R.id.tv_lower_uom_qty_name_serial);
            tvHUomQty = findViewById(R.id.tv_totalHQty);
            tvLuomQty = findViewById(R.id.tv_totalLQty);
            iv_un_checked = findViewById(R.id.iv_un_checked);
            view_unselected = findViewById(R.id.view_unselected);
            tvUnChecked = findViewById(R.id.tv_unselected);
            llhuomval = findViewById(R.id.ll_huomval);
            llluomval = findViewById(R.id.ll_lower_uom_total);
            llhuom = findViewById(R.id.llhuom);
            llluom = findViewById(R.id.ll_lower_uom);
            //rlReason = findViewById(R.id.rl_reason);
            //ivReason = findViewById(R.id.iv_reason);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);

        } catch (Exception e) {
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "", "");
        }


    }

    private void initValuesToViews() {
        try {
            String  isunload = LoginSharedPref.getRotIsunload();
            if (isunload.equals("Y")) {
                tv_total_load_qty.setText(getResources().getString(R.string.total_end_stock_Quantity));
            } else {
                tv_total_load_qty.setText(getResources().getString(R.string.total_Offload_Quantity)) ;
            }
            int count =TempSerialAdjustLoadOutTableAdapter.getCount(item);
            if (count==0){
                Checked="Y";
                iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_containerld));
                view_unselected.setBackground(getDrawable(R.drawable.loadin_seleceted_sl_ld));
                tvUnChecked.setText(getResources().getString(R.string.Unselect_all));
            }else{
                Checked="N";
                iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_container));
                view_unselected.setBackground(getDrawable(R.drawable.ellipsenew));
                tvUnChecked.setText(getResources().getString(R.string.select_all));
            }
            tvTitle.setText(getResources().getString(R.string.loadout_item_detail));
            tvItemName.setText(itemName);
            tvItemCode.setText(itemCode);
            String uomId = RouteItemsTableAdapter.getBaseUom(item);
            int qty = Integer.parseInt(vanStkHQty);
            totalQty = Integer.parseInt(vanStkHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom));
            tvHUomName.setText("");
            tvHUomQty.setText("");
            tvLowerUomName.setText("");
            tvLuomQty.setText("");

            if (Integer.parseInt(vanStkHQty) > 0) {
                llhuomval.setVisibility(View.VISIBLE);
                llhuom.setVisibility(View.VISIBLE);
                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " - " + vanStkHQty);

                if (vanStkHUom.equals(uomId)) {
                    tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                    tvHUomQty.setText(vanStkHQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                } else {

                    tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                    tvHUomQty.setText(vanStkHQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                }
            }
            else
            {
                llhuomval.setVisibility(View.GONE);
                llhuom.setVisibility(View.GONE);
            }

            totalQtyLower = Integer.parseInt(vanStkLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkLUom));
            AlltotalQty=totalQty+totalQtyLower;
            if (Integer.parseInt(vanStkLQty) > 0) {
                llluomval.setVisibility(View.VISIBLE);
                llluom.setVisibility(View.VISIBLE);
                if (vanStkLUom.equals(uomId)) {
                    tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                    tvLuomQty.setText(vanStkLQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                } else {
                    tvLowerUomName.setText("1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                    tvLuomQty.setText(vanStkLQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                }
            }else {
                llluomval.setVisibility(View.GONE);
                llluom.setVisibility(View.GONE);
            }

        } catch (Exception e) {
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "", "");
        }

    }

    private void getItemDataPagination(int count,String type) {
        try {
            if (type.equals("normal")) {
                batch_list.clear();
            }
            String baseuom= ItemsUOMTableAdapter.getSingleUomName(RouteItemsTableAdapter.getBaseUom(item));
            ArrayList<BatchArrayList> model = TempLoadOutBatchTableAdapter.getAllBatchDataPagination(item,count,"S");
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchUomId(model.get(i).getBatch_Uom());
                // data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, model.get(i).getBatch_Uom()));
                data.setBatch_Uom(baseuom);
                data.setSysQty(model.get(i).getSysQty());
                data.setAdjQty(model.get(i).getAdjQty());
                data.setLiQty(model.get(i).getLiQty());
                data.setDspSerialId(model.get(i).getDspSerialId());
                data.setDspDetailId(model.get(i).getDspDetailId());
                data.setChecked(model.get(i).getChecked());

//                TempSerialAdjustLoadOutTableAdapter.insertAllBatchDataSales(itemId,model.get(i).getBatch_Code(),model.get(i).getDspSerialId(),"",model.get(i).getChecked());



//                if(model.get(i).getChecked().equals("N"))
//                {
//                    TempSerialAdjustLoadOutTableAdapter.insertAllBatchDataSales(itemId,model.get(i).getBatch_Code(),model.get(i).getDspSerialId(),"","N");
//                }
                data.setSpec(model.get(i).getSpec());
                batch_list.add(data); //saving data into arraylist

            }
            loadOutGRAdapter.notifyDataSetChanged(); //notify to the adapater
            updateTotal();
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
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            loadOutGRAdapter = new LoadOutGRNewSerialAdapter(this, batch_list,itemId);
            rvItems.setAdapter(loadOutGRAdapter);

        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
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

    private void listner() {
        try {
            rl1.setOnClickListener(view -> {
                finish();
            });


            btDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (!(isFinishing()) && !progressBar.isShowing()) {
                        progressBar.setCancelable(false);
                        progressBar.show();
                    }

                    new Handler().postDelayed(() -> {

                        try {


                            batch_list.clear();
                            batch_list = TempSerialAdjustLoadOutTableAdapter.getAllBatchDataArr(itemId);

                            int i = 0;
                            Checked = "Y";
                            TempLoadOutBatchTableAdapter.UpdateCheckedStatus(itemId, dspId, "S", Checked);
                            for (i = 0; i < batch_list.size(); i++) {
                                TempLoadOutBatchTableAdapter.update_Total_qty_serial(batch_list.get(i).getBatch_Code(), item, "1", batch_list.get(i).getLiQty(),  batch_list.get(i).getChecked());
                            }

                            String isunload = LoginSharedPref.getRotIsunload();
                            if (i == batch_list.size()) {

                                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                    progressBar.dismiss();
                                }
                                Intent intent = new Intent();
                                if (isunload.equals("Y")) {
                                    //intent.putExtra("endStkHUom", vanStkHUom);
                                    intent.putExtra("endStkHUom", HigherUOMnameId);

                                    intent.putExtra("endStkHQty", String.valueOf(higheruomqty));
                                    // intent.putExtra("endStkLUom", vanStkLUom);
                                    intent.putExtra("endStkLUom", LowerUOMnameId);
                                    intent.putExtra("endStkLQty", String.valueOf(hloweruomqty));
                                    intent.putExtra("offloadHUom", "0");
                                    intent.putExtra("offloadHQty", "0");
                                    intent.putExtra("offloadLUom", "0");
                                    intent.putExtra("offloadLQty", "0");
                                } else {
                                    //intent.putExtra("offloadHUom", vanStkHUom);
                                    intent.putExtra("endStkHUom", HigherUOMnameId);
                                    intent.putExtra("offloadHQty", String.valueOf(higheruomqty));
                                    intent.putExtra("endStkLUom", LowerUOMnameId);
                                    //intent.putExtra("offloadLUom", vanStkLUom);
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
                                setResult(RESULT_OK, intent);
                                finish();
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_select_any_reason_for_not_loadout), getResources().getString(R.string.ok), "", "", "");
                            }

                        }
                        catch (Exception e)
                        {
                            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");

                        }

                        finally {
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
//                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));
                                    iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_containerld));
                                    view_unselected.setBackground(getDrawable(R.drawable.loadin_seleceted_sl_ld));
                                    tvUnChecked.setText(getResources().getString(R.string.Unselect_all));
//                                    TempLoadOutBatchTableAdapter.UpdateCheckedStatus(itemId,dspId,"S",Checked);
                                    TempSerialAdjustLoadOutTableAdapter.deleteDetail();
//                                    for (int i = 0; i < batch_list.size(); i++) {
//                                       BatchArrayList model = batch_list.get(i);
//                                        model.setChecked("Y");
//                                    }
                                    ArrayList<BatchArrayList> model1 = TempLoadOutBatchTableAdapter.getAllBatchData(itemId);
                                    TempSerialAdjustLoadOutTableAdapter.insertAllBatchDataUpdatedLoadoutAll(model1,Checked);
                                    getItemDataPagination( 1,"normal");
                                    updateTotal();

//                                    TempSerialAdjustLoadOutTableAdapter.insertAllBatchDataSales(itemId,batch_list.get(pos).getBatch_Code(),batch_list.get(pos).getDspSerialId(),"","N");
//
//                                    batch_list.forEach(model -> model.setChecked("Y"));
//                                    loadOutGRAdapter.notifyDataSetChanged();
//                                    getItemDataPagination( 1,"normal");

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
                                    iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_container));
                                    view_unselected.setBackground(getDrawable(R.drawable.ellipsenew));
                                    tvUnChecked.setText(getResources().getString(R.string.select_all));
                                    //                                    TempLoadOutBatchTableAdapter.UpdateCheckedStatus(itemId,dspId,"S",Checked);
//                                    ArrayList<BatchArrayList> model1 = TempLoadOutBatchTableAdapter.getAllBatchDataNewUnchecked(item);
//
//                                    TempSerialAdjustLoadOutTableAdapter.insertAllBatchDataUpdatedLoadout(model1);
////                                    for (int i = 0; i < batch_list.size(); i++) {
////                                       BatchArrayList model = batch_list.get(i);
////                                        model.setChecked("N");
////                                    }
//                                    batch_list.forEach(model -> model.setChecked("N"));
//                                    loadOutGRAdapter.notifyDataSetChanged();
                                    ArrayList<BatchArrayList> model1 = TempLoadOutBatchTableAdapter.getAllBatchData(itemId);

                                    TempSerialAdjustLoadOutTableAdapter.insertAllBatchDataUpdatedLoadoutAll(model1,Checked);
                                    getItemDataPagination( 1,"normal");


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


                    } catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                    }
                }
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

                            getItemDataPagination( i, "scroll");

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

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public void updateTotal() {
        try {

//            int total = 0;
//            int adjtotal = 0;
//            int picQty = 0,picLowerQty=0;
//            int picQtyAdj = 0,picLowerQtyAdj=0;
//            for (int i = 0; i < batch_list.size(); i++) {
//                if(batch_list.get(i).getChecked().equals("Y")){
//                    total = total+1;
//                }
//            }
//            tvTotal.setText(String.valueOf(total));
//            adjtotal=AlltotalQty-total;
            // int adj= TempSerialAdjustLoadOutTableAdapter.getCount(itemId);
            int adj= TempSerialAdjustLoadOutTableAdapter.getCountNewChecked(itemId);// Count of checked
            Integer totalFinal = (totalQty+totalQtyLower)-adj;
            Integer totalAdj = adj;



            if(adj==totalQty+totalQtyLower){
//                int check= TempSerialAdjustLoadOutTableAdapter.getCountNew(itemId);
//                if(check == 0){
                Checked = "Y";
                iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_containerld));
                view_unselected.setBackground(getDrawable(R.drawable.loadin_seleceted_sl_ld));
                tvUnChecked.setText(getResources().getString(R.string.Unselect_all));            }
            else {
                Checked = "N";
                iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_container));
                view_unselected.setBackground(getDrawable(R.drawable.ellipsenew));
                tvUnChecked.setText(getResources().getString(R.string.select_all));
            }


            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(itemId));



            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(adj));
            higheruomqty = Integer.parseInt(returnArrayH[1]);
            HigherUOMnameId = (returnArrayH[0]);
            HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(HigherUOMnameId);


            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
            hloweruomqty = Integer.parseInt(returnArrayL[1]);
            LowerUOMnameId = (returnArrayL[0]);
            LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(LowerUOMnameId);




//            hloweruomqty = picLowerQty;
//            LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(vanStkLUom);
//            LowerUOMnameId = vanStkLUom;

            String[] returnArrayHadj = getQtyDistribution(uomList, String.valueOf(totalFinal));
            Adjhigheruomqty = Integer.parseInt(returnArrayHadj[1]);
            AdjHigherUOMnameId = (returnArrayHadj[0]);
            AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(AdjHigherUOMnameId);


            String[] returnArrayLadj = getLQtyDistribution(uomList, returnArrayHadj[2]);
            Adjhloweruomqty = Integer.parseInt(returnArrayLadj[1]);
            AdjLowerUOMnameId = (returnArrayLadj[0]);
            AdjLowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(AdjLowerUOMnameId);

            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            if(languageManager.getLang().equals("en"))
                tvHUom.setText(HigherUOMname);
            else
                tvHUom.setText(HigherUOMname);
            tvTotal.setText(String.valueOf(higheruomqty));
            if (higheruomqty==0){
                tvHUom.setVisibility(View.GONE);
                tvTotal.setVisibility(View.GONE);
            }
            else{tvHUom.setVisibility(View.VISIBLE);
                tvTotal.setVisibility(View.VISIBLE);}

            if (hloweruomqty == 0) {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            } else {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
                if(languageManager.getLang().equals("en"))
                    tvLUom.setText(LowerUOMname);
                else
                    tvLUom.setText(LowerUOMname);
                tvLUomVal.setText(String.valueOf(hloweruomqty));
            }
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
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


    @Override
    public void SelectionChanged(int pos, int val) {
        try {
            if (val == -1) {
                batch_list.get(pos).setChecked("N");
                TempSerialAdjustLoadOutTableAdapter.insertAllBatchDataSales(itemId,batch_list.get(pos).getBatch_Code(),batch_list.get(pos).getDspSerialId(),"","N");

            } else {
                batch_list.get(pos).setChecked("Y");
                TempSerialAdjustLoadOutTableAdapter.insertAllBatchDataSales(itemId,batch_list.get(pos).getBatch_Code(),batch_list.get(pos).getDspSerialId(),"","Y");
//                TempSerialAdjustLoadOutTableAdapter.deleteDetaildataserial(batch_list.get(pos).getItemId(),batch_list.get(pos).getBatch_Code(),batch_list.get(pos).getDspSerialId());

            }
            loadOutGRAdapter.notifyItemChanged(pos);


            updateTotal();
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void SerialData() {

    }



    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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

                    }
                }
            }
        }

        return returnArray;
    }
}