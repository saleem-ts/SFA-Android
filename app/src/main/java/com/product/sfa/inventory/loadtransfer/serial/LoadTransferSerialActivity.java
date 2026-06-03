package com.product.sfa.inventory.loadtransfer.serial;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.serialListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.ReasonFragment;
import com.product.sfa.inventory.loadin.serial.SerialBatchAdapter;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchAdapter;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchTableAdapter;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestSingleInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnRequestSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LoadTransferSerialActivity extends AppCompact implements serialListener, CustomAlertDialog.OnAlertButtonClickListeners{
    View inventView;
    RelativeLayout rl1,rlReason,rl_checked;
    ImageView ivReason,iv_un_checked;
    RecyclerView rvItems;
    TextView tvTitle,tvNodata,tvBalvan,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvBalHuomQty,tvBalLuomQty,tvBalHuomname,tvBalLuomname,tvLuomQty;
    private ArrayList<LoadTransferBatchDataModel> batch_list = new ArrayList<>();
    private ArrayList<LoadTransferBatchDataModel> temp_list = new ArrayList<>();
    private ArrayList<LoadTransferBatchDataModel> serial_List = new ArrayList<>();
    private ArrayList<BatchArrayList> serial_batch_List = new ArrayList<>();
    private LoadTransferSerialAdapter loadTransferSerialAdapter;
    public ProgressBar progressBar;
    Button btDone;
    String Checked  = "N";
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc;
    LinearLayout llPromotionType;
    String ItemCode,ItemName,Type,Location,ItemId,ItemDesc,VanToVanFlag;
    String Index,status,reqLowerUom,reqLowerQty;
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
    Spinner sp_Reason;
    String reasonId,qtyAddedStatus="";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        LoadInBatchTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        StockBatchTableAdapter.init(this);
        LoadTransferBatchTableAdapter.init(this);
        TempSerialAdjustTableAdapter.init(this);
        TempSerialAdjustTableAdapter.deleteDetail();
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        setContentView(R.layout.activity_load_transfer_serial);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        ArrayList<LoadTransferBatchDataModel> model1 = LoadTransferBatchTableAdapter.getAllBatchDataNewUncheckedData(ItemId, dspId,"S");
        TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedLoadTransfer(model1);
      //  getItemData();
        rvItems.scrollToPosition(0);
        getItemDataForPagination(1,"normal");
//        checkedCount();
//        updateTotal();
        listner();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void getIntentValues() {
        try{
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemId = getIntent().getStringExtra("ItemId");
            ItemName = getIntent().getStringExtra("ItemName");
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


        }
        else {
            throw new RuntimeException("No customerID has been send via intent");
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
            rlReason = findViewById(R.id.rl_reason);
            rl_checked = findViewById(R.id.rl_checked);
            ivReason = findViewById(R.id.iv_reason);
            iv_un_checked = findViewById(R.id.iv_un_checked);
            progressBar = new ProgressBar(this);
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }

    private void initValuesToViews(){
        tvTitle.setText(getResources().getString(R.string.load_transfer_item_detail));
        tvItemName.setText(ItemName);
        tvItemCode.setText(ItemCode);
        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
        int qty = Integer.parseInt(ExpVanStkHQty);
        totalQty = Integer.parseInt(curntUomHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomH));


        if (Integer.parseInt(curntUomHQty) > 0) {

            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " - " + curntUomHQty);

            if (curntUomH.equals(uomId)) {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " - " + curntUomHQty);
            } else {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " - " + curntUomHQty);
                tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomH) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + curntUomHQty + " " + ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


            }
        }
        totalQtyLower = Integer.parseInt(curntUomLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomL));

        if (Integer.parseInt(curntUomLQty) > 0) {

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

        if (curntUomLQty.equals(0)) {
            tvLUom.setVisibility(View.GONE);
            tvLUomVal.setVisibility(View.GONE);
        } else {
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
            tvLUom.setText(LowerUOMname + " : ");
            tvLUomVal.setText(String.valueOf(curntUomLQty));
        }
        int check= TempSerialAdjustTableAdapter.getCount(ItemId);
        if(check==0){
            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
        }
    }
    private void listner(){
        rl1.setOnClickListener(view -> {
            TempSerialAdjustTableAdapter.deleteDetail();
            TempSerialAdjustTableAdapter.deleteTempTable();
            finish();
        });

        btDone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PowerManager powerManager = (PowerManager) getSystemService(POWER_SERVICE);
                PowerManager.WakeLock wakeLock = powerManager.newWakeLock(
                        PowerManager.PARTIAL_WAKE_LOCK, "MyApp::MyWakeLockTag"
                );
                wakeLock.acquire();
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new Handler().postDelayed(() -> {
                    try {
                        LoadTransferBatchTableAdapter.UpdateCheckedStatus(ItemId, "N");

                        temp_list.clear();
                        temp_list = TempSerialAdjustTableAdapter.getAllBatchDataserial(ItemId);
                        Checked = "N";
//                        LoadTransferBatchTableAdapter.UpdateCheckedStatus(ItemId, Checked);
//                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
//                            progressBar.dismiss();
//                        }
                        for (int i = 0; i < temp_list.size(); i++) {

//                    LoadTransferBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_no(),ItemId ,batch_list.get(i).getAdj_qty(), batch_list.get(i).getVan_stk_qty());
//                    LoadTransferBatchTableAdapter.update_Total_qty_serial(batch_list.get(i).getBatch_no(), batch_list.get(i).getAdj_qty(), batch_list.get(i).getVan_stk_qty(),batch_list.get(i).getChecked());
                            LoadTransferBatchTableAdapter.update_Total_qty_serial(temp_list.get(i).getBatch_no(), ItemId, "1", temp_list.get(i).getVan_stk_qty(), "Y");
                        }
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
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
                        setResult(RESULT_OK, intent);
                        finish();


                    }
                    catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                    }

                    finally {
                        // Hide ProgressBar after execution
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                }, 500); // Optional delay

            }

        });



        rl_checked.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    if (progressBar != null && !progressBar.isShowing() && !isFinishing()) {
                        progressBar.setCancelable(false);
                        progressBar.show();
                    }

                    // Use ExecutorService for background task
                    ExecutorService executor = Executors.newSingleThreadExecutor();
                    Handler handler = new Handler(Looper.getMainLooper());

                    executor.execute(() -> {
                        try {
                            if (Checked.equals("N")) {
                                // Simulate heavy task
                                Thread.sleep(2000);

                                // Update logic
                                Checked = "Y";
//                                LoadTransferBatchTableAdapter.UpdateCheckedStatus(ItemId, Checked);
                                TempSerialAdjustTableAdapter.deleteTempTable();
                                ArrayList<LoadTransferBatchDataModel> model1 = LoadTransferBatchTableAdapter.getAllBatchDataLoad(ItemId);
                                TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedLoadTransfer(model1);

                                for (LoadTransferBatchDataModel model : batch_list) {
                                    model.setChecked("Y");
                                }
                            } else {
                                // Simulate heavy task
                                Thread.sleep(2000);

                                // Update logic
                                Checked = "N";
//                                LoadTransferBatchTableAdapter.UpdateCheckedStatus(ItemId, Checked);
                                ArrayList<LoadTransferBatchDataModel> model1 = TempSerialAdjustTableAdapter.getAllBatchDataserial(ItemId);
                                for (int i = 0; i < model1.size(); i++) {
                                    LoadTransferBatchTableAdapter.update_Batch_qty(ItemId,"1",model1.get(i).getBatch_no());
                                }
                                TempSerialAdjustTableAdapter.deleteDetail();

                                for (LoadTransferBatchDataModel model : batch_list) {
                                    model.setChecked("N");
                                    model.setVan_stk_qty("1");
                                }
                            }

                            // Notify adapter and update totals on the main thread
                            handler.post(() -> {
                                iv_un_checked.setImageDrawable(getDrawable(Checked.equals("Y") ? R.drawable.selected : R.drawable.unselected));
                                loadTransferSerialAdapter.notifyDataSetChanged();
                                checkedCount();
                                updateTotal();
                                if (progressBar != null && progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                            });
                        } catch (Exception e) {
                            handler.post(() -> {
                                if (progressBar != null && progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                            });
                        }
                    });
                } catch (Exception e) {
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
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
    private void getItemData() {
        ArrayList<LoadTransferBatchDataModel> model = LoadTransferBatchTableAdapter.getAllBatchDataLoadnew(ItemId);
        for (int i = 0; i < model.size(); i++) {
            LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
            data.setBatch_no(model.get(i).getBatch_no());
            data.setBatch_date(model.get(i).getBatch_date());
            data.setBatch_uom(model.get(i).getBatch_uom());
            data.setItem_id(model.get(i).getItem_id());
            data.setAdj_qty(model.get(i).getAdj_qty());
            data.setBatchqty(model.get(i).getBatchqty());
            data.setChecked(model.get(i).getChecked());
            batch_list.add(data); //saving data into arraylist

        }

    }
    private void getItemDataForPagination(int count,String type) {

        try{
        if (type.equals("normal")) {
            batch_list.clear();
        }
        ArrayList<LoadTransferBatchDataModel> model = LoadTransferBatchTableAdapter.getAllBatchDataLoadForPagination(ItemId,count);
        for (int i = 0; i < model.size(); i++) {
            LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
            data.setBatch_no(model.get(i).getBatch_no());
            data.setBatch_date(model.get(i).getBatch_date());
            data.setBatch_uom(model.get(i).getBatch_uom());
            data.setItem_id(model.get(i).getItem_id());
            data.setAdj_qty(model.get(i).getAdj_qty());
            data.setBatchqty(model.get(i).getBatchqty());
            data.setChecked(model.get(i).getChecked());
            data.setDsp_serial_id(model.get(i).getDsp_serial_id());
//            if(model.get(i).getChecked().equals("Y"))
//            {
//                TempSerialAdjustTableAdapter.insertAllBatchData(ItemId,model.get(i).getBatch_no(),model.get(i).getDsp_serial_id());
//            }
            batch_list.add(data); //saving data into arraylist


        }
        loadTransferSerialAdapter.notifyDataSetChanged();
        checkedCount();
        updateTotal();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }



    private void initItemsRecylerView() {
        try{
        rvItems = findViewById(R.id.rv_items);
        qtyAddedStatus="N";
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvItems.setLayoutManager(layoutManager);
        loadTransferSerialAdapter = new LoadTransferSerialAdapter(this, batch_list,qtyAddedStatus);
        rvItems.setAdapter(loadTransferSerialAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
    public void SelectionChanged(int pos, int val) {
        try {
            if (val == -1) {
                batch_list.get(pos).setChecked("N");
                TempSerialAdjustTableAdapter.deleteDetaildataserial(batch_list.get(pos).getItem_id(),batch_list.get(pos).getBatch_no(),batch_list.get(pos).getDsp_serial_id());
                LoadTransferBatchTableAdapter.update_Batch_qty(ItemId,"1",batch_list.get(pos).getBatch_no());

            } else {
                batch_list.get(pos).setChecked("Y");
                TempSerialAdjustTableAdapter.insertAllBatchDataLoad(ItemId,batch_list.get(pos).getBatch_no(),batch_list.get(pos).getDsp_serial_id(),batch_list.get(pos).getVan_stk_qty(),batch_list.get(pos).getAdj_qty());

            }
            loadTransferSerialAdapter.notifyItemChanged(pos);

            checkedCount();
            updateTotal();
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }

    }
    private void checkedCount() {

        try{
            ArrayList<LoadTransferBatchDataModel> list = LoadTransferBatchTableAdapter.getAllBatchDataLoad(ItemId);
            int Count = (list.size());
            int CheckCount= TempSerialAdjustTableAdapter.getCount(ItemId);

            if (Count == CheckCount) {
                Checked = "Y";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));

            } else {
                Checked = "N";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }


    }

    public void updateTotal() {
        try{

//        int total = 0;
//        int totaloff = 0;
//        int adjTotal = 0;
//        int picQty = 0,picLowerQty=0;
//        int picQtyAdj = 0,picLowerQtyAdj=0;
//
//        for (int i = 0; i < batch_list.size(); i++) {
//            if(batch_list.get(i).getChecked().equals("Y")){
//                total = total+1;
//                totaloff = totaloff+1;
//            }
//
//            batch_list.get(i).getVan_stk_qty();
//        }
//        adjTotal = Integer.parseInt(currentTotal) - totaloff;
//        tvTotal.setText(String.valueOf(total));
        int adj= TempSerialAdjustTableAdapter.getCount(ItemId);
        Integer totalFinal = (totalQty+totalQtyLower)-adj;
        Integer totalAdj = adj;

        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));

        String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalFinal));
        higheruomqty = Integer.parseInt(returnArrayH[1]);
        HigherUOMnameId = (returnArrayH[0]);
        HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
        hloweruomqty = Integer.parseInt(returnArrayL[1]);
        LowerUOMnameId = (returnArrayL[0]);
        LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);
        tvBalHuomname.setText(HigherUOMname + " : ");
        tvBalHuomQty.setText(String.valueOf(higheruomqty));
        tvBalLuomname.setText(LowerUOMname + " : ");
        tvBalLuomQty.setText(String.valueOf(hloweruomqty));

        String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
        Adjhigheruomqty = Integer.parseInt(returnArrayHAdj[1]);
        AdjHigherUOMnameId = (returnArrayHAdj[0]);
        AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);

        String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
        Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
        AdjLowerUOMnameId = (returnArrayLAdj[0]);
        AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);

//
//        if(Integer.parseInt(ExpVanStkUomL)==0 || ExpVanStkUomL.equals("") && hloweruomqty>0)
//        {
//            LowerUOMnameId=RouteItemsTableAdapter.getBaseUom(ItemId);
//            LowerUOMname=ItemsUOMTableAdapter.getUomNameFromID(LowerUOMnameId);
//        }
//        else {
//            LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(ExpVanStkUomL);
//            LowerUOMnameId = ExpVanStkUomL;
    //    }
//        Adjhigheruomqty = picQtyAdj;
//        AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(ExpVanStkUomH);
//        AdjHigherUOMnameId = ExpVanStkUomH;
//
//        Adjhloweruomqty = picLowerQtyAdj;
//        AdjLowerUOMname = LowerUOMname;
//        AdjLowerUOMnameId = LowerUOMnameId;

        tvHUom.setVisibility(View.VISIBLE);
        tvTotal.setVisibility(View.VISIBLE);
        tvHUom.setText(AdjHigherUOMname + " : ");
        tvTotal.setText(String.valueOf(Adjhigheruomqty));

        tvLUom.setVisibility(View.VISIBLE);
        tvLUomVal.setVisibility(View.VISIBLE);
        tvLUom.setText(AdjLowerUOMname + " : ");
        tvLUomVal.setText(String.valueOf(Adjhloweruomqty));
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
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
    @Override
    public void SerialData() {

    }


}