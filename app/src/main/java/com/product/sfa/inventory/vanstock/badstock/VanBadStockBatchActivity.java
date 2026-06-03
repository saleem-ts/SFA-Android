package com.product.sfa.inventory.vanstock.badstock;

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
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.ReasonFragment;
import com.product.sfa.inventory.loadin.batch.ReasonListener;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchTableAdapter;
import com.product.sfa.inventory.vanstock.batch.VanStockBatchAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;
import java.util.Locale;

public class VanBadStockBatchActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners, ReasonListener {

    View inventView;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private VanBadStockBatchAdapter vanStockBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc,tvTotalQty;
    LinearLayout llPromotionType;
    String ItemCode,ItemName,Type,Location,ItemId,ItemDesc,VanToVanFlag;
    String Index,status,reqLowerUom,reqLowerQty;
    String curntUomH,curntUomL,curntUomHQty,curntUomLQty,currentTotal,offloadUomH,offloadUomL,offloadHQty,offloadLQty;
    String ExpVanStkUomH,ExpVanStkUomL,ExpVanStkHQty,ExpVanStkLQty,index,pos,totalPieces;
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
    String reasonId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
       try{
        LoadInBatchTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        StockBatchTableAdapter.init(this);
        LoadTransferBatchTableAdapter.init(this);
        BadStockBatchTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vanstock_batch);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        getItemData();
//        updateTotal();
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
            ItemId = getIntent().getStringExtra("ItemId");
            ItemName = getIntent().getStringExtra("ItemName");

            ExpVanStkUomH = getIntent().getStringExtra("ExpVanStkUomH");
            ExpVanStkUomL = getIntent().getStringExtra("ExpVanStkUomL");
            ExpVanStkHQty = getIntent().getStringExtra("ExpVanStkHQty");
            ExpVanStkLQty = getIntent().getStringExtra("ExpVanStkLQty");
            HigherUOMnameId = getIntent().getStringExtra("HUOMId");
            LowerUOMnameId = getIntent().getStringExtra("LUOMId");
            weighingItem = getIntent().getStringExtra("weighingItem");
            totalPieces = getIntent().getStringExtra("totalPieces");

//            ExpVanStkLQty = getIntent().getStringExtra("huomid");
//            ExpVanStkLQty = getIntent().getStringExtra("ExpVanStkLQty");
//            index = getIntent().getStringExtra("index");
//            pos = getIntent().getStringExtra("pos");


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
            tvTotalQty = findViewById(R.id.tv_total_qty);

        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }


    }

    private void initValuesToViews() {
        try {
        tvTitle.setText(getResources().getString(R.string.item_detail));
        tvItemName.setText(ItemName);
        tvItemDesc.setText(ItemDesc);
        tvItemCode.setText(ItemCode);
        tvTotalQty.setText(totalPieces.replace("(", "").replace(")", ""));

//            tvType.setText(Type);
//            if (Type.equals("0")) {
//                llPromotionType.setVisibility(View.GONE);
//            } else {
//                llPromotionType.setVisibility(View.VISIBLE);
//            }
//            tvLocation.setText(Location);

        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
        if (weighingItem.equals("Y")) {
            double qty = Double.parseDouble(ExpVanStkHQty);
            totalQtyDb = Double.parseDouble(ExpVanStkHQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, HigherUOMnameId));


            if (Double.parseDouble(ExpVanStkHQty) > 0) {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(HigherUOMnameId) + " - " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(ExpVanStkHQty)));

                if (ExpVanStkUomH.equals(uomId)) {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(HigherUOMnameId) + " - " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(ExpVanStkHQty)));
                } else {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(HigherUOMnameId) + " - " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(ExpVanStkHQty)));
                    // tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(HigherUOMnameId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, HigherUOMnameId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + ExpVanStkHQty + " " + ItemsUOMTableAdapter.getSingleUomName(HigherUOMnameId) + " = " + String.valueOf(totalQtyDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

                    tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(HigherUOMnameId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, HigherUOMnameId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(ExpVanStkHQty)) + " " + ItemsUOMTableAdapter.getSingleUomName(HigherUOMnameId) + " = " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",totalQtyDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

                }
            }


            totalQtyLowerDb = Double.parseDouble(ExpVanStkLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, LowerUOMnameId));

            if (Double.parseDouble(ExpVanStkLQty) > 0) {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(LowerUOMnameId) + " - " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(ExpVanStkLQty)));

                if (ExpVanStkUomH.equals(uomId)) {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(LowerUOMnameId) + " - " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(ExpVanStkLQty)));
                } else {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(LowerUOMnameId) + " - " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(ExpVanStkLQty)));
                    tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(ExpVanStkLQty) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, LowerUOMnameId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(ExpVanStkLQty)) + " " + ItemsUOMTableAdapter.getSingleUomName(LowerUOMnameId) + " = " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalQtyLowerDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            }
        }
        else {
            int qty = Integer.parseInt(ExpVanStkHQty);
            totalQty = Integer.parseInt(ExpVanStkHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, HigherUOMnameId));


            if (Integer.parseInt(ExpVanStkHQty) > 0) {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(HigherUOMnameId) + " - " + ExpVanStkHQty);

                if (ExpVanStkUomH.equals(uomId)) {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(HigherUOMnameId) + " - " + ExpVanStkHQty);
                } else {

                    tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(HigherUOMnameId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, HigherUOMnameId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + ExpVanStkHQty + " " + ItemsUOMTableAdapter.getSingleUomName(HigherUOMnameId) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            }


            totalQtyLower = Integer.parseInt(ExpVanStkLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, LowerUOMnameId));

            if (Integer.parseInt(ExpVanStkLQty) > 0) {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(LowerUOMnameId) + " - " + ExpVanStkLQty);

                if (ExpVanStkUomH.equals(uomId)) {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(LowerUOMnameId) + " - " + ExpVanStkLQty);
                } else {

                    tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(ExpVanStkLQty) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, LowerUOMnameId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + ExpVanStkLQty + " " + ItemsUOMTableAdapter.getSingleUomName(LowerUOMnameId) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            }
        }


//            if (status.equals("LD") || status.equals("ND") || VanToVanFlag.equals("TI")) {
//                rlReason.setEnabled(false);
//                rlReason.setAlpha(0.5f);
//            } else {
//                rlReason.setEnabled(true);
//                rlReason.setAlpha(1.0f);
//            }
//
//            if (reasonId.equals("0")) {
//                ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
//            } else {
//                ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
//            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

//    }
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

        btDone.setOnClickListener(view -> {
            finish();
        });

//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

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
//    public Boolean isDataChangeInAddNew() {
////        for (int i = 0; i < batch_list.size(); i++) {
////            if (!(batch_list.get(i).getLi_qty().equals("0") || batch_list.get(i).getLi_qty().equals("0.000"))) {
////                return true;
////            }
////        }
////        return false;
//    }

    private void getItemData() {
        try {

        ArrayList<BatchArrayList> model = BadStockBatchTableAdapter.getAllBatchDataLoad(ItemId);
        for (int i = 0; i < model.size(); i++) {
            BatchArrayList data = new BatchArrayList();
            data.setBatchNumber(model.get(i).getBatchNumber());
            data.setBatch_Date(model.get(i).getBatch_Date());
            data.setBatch_Uom(model.get(i).getBatch_Uom());
            data.setItemId(model.get(i).getItemId());
            data.setBatchQty(model.get(i).getBatchQty());

            batch_list.add(data); //saving data into arraylist

        }
//            loadInBatchAdapter.notifyDataSetChanged(); //notify to the adapater
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

    }

    private void initItemsRecylerView() {
//        try {
        rvItems = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        vanStockBatchAdapter = new VanBadStockBatchAdapter(this, batch_list,weighingItem);
        rvItems.setAdapter(vanStockBatchAdapter);
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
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


    @Override
//
//    public void updateTotal() {
////        try {
//
//            int total = 0;
//            int adjTotal = 0;
//            int picQty = 0,picLowerQty=0;
//            int picQtyAdj = 0,picLowerQtyAdj=0;
//            for (int i = 0; i < batch_list.size(); i++) {
//                total = total + Integer.parseInt(batch_list.get(i).getBatchqty());
//                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdj_qty());
//                batch_list.get(i).getBatchqty();
//            }
//            tvTotal.setText(String.valueOf(total));
//         int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, ExpVanStkUomH));
//                picQty = total / uomUpc;
//                picLowerQty = total % uomUpc;
//                picQtyAdj = adjTotal / uomUpc;
//                picLowerQtyAdj = adjTotal % uomUpc;
//                higheruomqty = picQty;
//                HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(ExpVanStkUomH);
//                HigherUOMnameId = ExpVanStkUomH;
//
//                hloweruomqty = picLowerQty;
//                LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(ExpVanStkUomL);
//                LowerUOMnameId = ExpVanStkUomL;
//                Adjhigheruomqty = picQtyAdj;
//                AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(ExpVanStkUomH);
//                AdjHigherUOMnameId = ExpVanStkUomH;
//
//                Adjhloweruomqty = picLowerQtyAdj;
//                AdjLowerUOMname = LowerUOMname;
//                AdjLowerUOMnameId = ExpVanStkUomL;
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
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

//
    public void updateTotal() {
        int total = 0;
        int adjTotal = 0;
        int picQty = 0, picLowerQty = 0;
        int picQtyAdj = 0, picLowerQtyAdj = 0;

        for (int i = 0; i < batch_list.size(); i++) {
            String batchQtyStr = batch_list.get(i).getBatchQty();
            String adjQtyStr = batch_list.get(i).getAdj_Qty();

            // Check for null or empty values before parsing
            if (batchQtyStr != null && !batchQtyStr.isEmpty()) {
                try {
                    total += Integer.parseInt(batchQtyStr);
                } catch (NumberFormatException e) {
                    Log.e("updateTotal", "NumberFormatException for batchQty: " + e.getMessage());
                }
            } else {
                Log.e("updateTotal", "batchQty is null or empty");
            }

            if (adjQtyStr != null && !adjQtyStr.isEmpty()) {
                try {
                    adjTotal += Integer.parseInt(adjQtyStr);
                } catch (NumberFormatException e) {
                    Log.e("updateTotal", "NumberFormatException for adjQty: " + e.getMessage());
                }
            } else {
                Log.e("updateTotal", "adjQty is null or empty");
            }
        }

        tvTotal.setText(String.valueOf(total));

        String uomUpcStr = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, ExpVanStkUomH);
        if (uomUpcStr != null && !uomUpcStr.isEmpty()) {
            try {
                int uomUpc = Integer.parseInt(uomUpcStr);
                picQty = total / uomUpc;
                picLowerQty = total % uomUpc;
                picQtyAdj = adjTotal / uomUpc;
                picLowerQtyAdj = adjTotal % uomUpc;

                higheruomqty = picQty;
                HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(ExpVanStkUomH);
                HigherUOMnameId = ExpVanStkUomH;

                hloweruomqty = picLowerQty;
                LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(ExpVanStkUomL);
                LowerUOMnameId = ExpVanStkUomL;
                Adjhigheruomqty = picQtyAdj;
                AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(ExpVanStkUomH);
                AdjHigherUOMnameId = ExpVanStkUomH;

                Adjhloweruomqty = picLowerQtyAdj;
                AdjLowerUOMname = LowerUOMname;
                AdjLowerUOMnameId = ExpVanStkUomL;
            } catch (NumberFormatException e) {
                Log.e("updateTotal", "NumberFormatException for uomUpc: " + e.getMessage());
            }
        } else {
            Log.e("updateTotal", "uomUpc is null or empty");
        }

        tvHUom.setVisibility(View.VISIBLE);
        tvTotal.setVisibility(View.VISIBLE);
        tvHUom.setText(HigherUOMname + " : ");
        tvTotal.setText(String.valueOf(higheruomqty));

        if (hloweruomqty == 0) {
            tvLUom.setVisibility(View.GONE);
            tvLUomVal.setVisibility(View.GONE);
        } else {
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
            tvLUom.setText(LowerUOMname + " : ");
            tvLUomVal.setText(String.valueOf(hloweruomqty));
        }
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
//            initItemsRecylerView();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

    }
}
