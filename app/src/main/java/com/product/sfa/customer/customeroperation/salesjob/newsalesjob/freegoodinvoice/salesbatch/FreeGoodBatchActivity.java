package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice.salesbatch;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.DeliveryBatch.BatchAlertShowFragment;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.BatchBalance;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.TemporarySalesBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.FOCTempBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempBatchAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;

public class FreeGoodBatchActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialogOld.OnAlertButtonClickListeners, BatchBalance {

    View inventView;
    RelativeLayout rl1;
    ImageView ivBack,ivSearch, ivClear, ivFilter,ivHigherPlus,ivHigherMinus,ivLowerPlus,ivLowerMinus;
    EditText etSearch,etHigherUom,etLowerUom;
    TextView tvTitle,tvNodata,tvHigherDelQty,tvhigherSysQty,tvLowerSysQty,tvHigherSysQtyUom,tvLowerSysQtyUom,tvTotalCount,tvBalaceQtyToAdd;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private FreeGoodBatchAdapter deliveryEditAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHDelUom,tvLDelUom,tvLDelUomVal,tvItemDesc,tvHigherUom,tvLowerUom,tvTotalCaseQty,tvTotalPieceQty;
    String ItemCode,ItemName,Type,Location,ItemId,isPage,ItemDesc,qtyAddedStatus="";
    String Index,status;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem,sysHUom,sysHUomName,sysHQty,sysLUom,sysLuomId,sysLQty,approvalStatus,Hprice,Lprice;
    String LowerUOMname =" ",LowerUOMnameId =" ",lineNumber,lowerUpc,higherUpc;
    int higheruomqty;
    int hloweruomqty;
    double higheruomqtyDb= 0.0;
    double hloweruomqtyDb;
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,reasonId="";
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ",totalPiece,totalPieceFOC,sysHuomNameFOC,sysLuomFOC;
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    double AdjhigheruomqtyDb;
    double AdjhloweruomqtyDb;
    Spinner sp_Reason;
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    SpinnerAdapter spReasonAdapter;
    RecyclerView rvItems;
    int totalCount=0;
    double totalCountDB = 0;
    int balancecount=0,addedcount=0;
    double balanceCountdb=0.0,addedcountdb=0.0;
    Spinner spHigherUom,spLowerUom;
    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spLUomList = new ArrayList<>();
    SpinnerAdapterUOM spHUomAdapter;
    SpinnerAdapterUOM spLUomAdapter;
    boolean hUomFlag = false,lUomFlag=false;
    RelativeLayout rlLowerUom;
    double hPrice,lPrice;
    private boolean isLowerUomSpinnerTouched = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        try{

        SalesBatchTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        FOCTempBatchTableAdapter.init(this);
        FreeGoodTempBatchAdapter.init(this);
        TemporarySalesBatchTableAdapter.init(this);
        StockBatchTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fg_batch);
        getIntentValues();
        cast();

        TemporarySalesBatchTableAdapter.deleteDetail();



        int batchcount = FOCTempBatchTableAdapter.getBatchCount(ItemId,"Y");
        if(batchcount > 0) {
            ArrayList<BatchArrayList> model1 = FOCTempBatchTableAdapter.getAllBatchData(ItemId, "Y");

            TemporarySalesBatchTableAdapter.insertAllBatchData(model1);
        }

        initValuesToViews();
        initItemsRecylerView(totalCount);
        listner();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent("backClick");
        intent.putExtra("isBatch", "Y");
        intent.setPackage(getPackageName());
        sendBroadcast(intent);
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            Type = getIntent().getStringExtra("Type");
            ItemId = getIntent().getStringExtra("ItemId");
            Index = (getIntent().getStringExtra("Index"));
            dspId = (getIntent().getStringExtra("dspId"));
            weighingItem = (getIntent().getStringExtra("weighingItem"));
            sysHQty = (getIntent().getStringExtra("sysHQty"));
            sysHUomName = (getIntent().getStringExtra("sysHuomName"));
            sysHUom = (getIntent().getStringExtra("sysHuomId"));
            sysLUom = (getIntent().getStringExtra("sysLuom"));
            sysLQty = (getIntent().getStringExtra("sysLQty"));
            isPage = (getIntent().getStringExtra("isPage"));
            approvalStatus = (getIntent().getStringExtra("ApprovalStatus"));
            lineNumber = (getIntent().getStringExtra("lineNumber"));
            ItemDesc = (getIntent().getStringExtra("ItemDesc"));
            reasonId = (getIntent().getStringExtra("reasonId"));
            sysLuomId = (getIntent().getStringExtra("sysLuomId"));
            totalPiece = (getIntent().getStringExtra("totalPiece"));
            totalPieceFOC = (getIntent().getStringExtra("totalPieceFOC"));
            sysHuomNameFOC = (getIntent().getStringExtra("sysHuomNameFOC"));
            sysLuomFOC = (getIntent().getStringExtra("sysLuomFOC"));
            lowerUpc = (getIntent().getStringExtra("lowerUpc"));
            higherUpc = (getIntent().getStringExtra("higherUpc"));

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
        getItemData();

    }

    private void cast() {
        try {
        inventView = findViewById(R.id.abl_customer_selection);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        tvNodata = findViewById(R.id.tv_nodata);
        tvHigherDelQty = findViewById(R.id.tv_total_load_qty_Uom_count);
        tvHDelUom = findViewById(R.id.tv_total_load_qty_Uom);
        tvLDelUom = findViewById(R.id.tv_total_load_qty_Uom1);
        tvLDelUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
        btDone = findViewById(R.id.btn_done_dispatch_edit);
        tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
        tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
        sp_Reason = findViewById(R.id.sp_Reason);
        tvHigherSysQtyUom = findViewById(R.id.tv_total_sys_qty_Uom);
        tvhigherSysQty = findViewById(R.id.tv_total_sys_qty_Uom_count);
        tvLowerSysQtyUom = findViewById(R.id.tv_total_sys_qty_Uom1);
        tvLowerSysQty = findViewById(R.id.tv_total_load_sys_Uom_count1);
        tvHigherUom = findViewById(R.id.tv_H_uom_name);
        ivHigherMinus = findViewById(R.id.iv_case_minus);
        etHigherUom = findViewById(R.id.et_case_qty);
        ivHigherPlus = findViewById(R.id.iv_case_plus);
        tvLowerUom = findViewById(R.id.tv_piece_uom_name);
        ivLowerMinus = findViewById(R.id.iv_piece_minus);
        etLowerUom = findViewById(R.id.et_piece_qty);
        ivLowerPlus = findViewById(R.id.iv_piece_plus);
        tvTotalCaseQty = findViewById(R.id.tv_total_case_qty);
        tvTotalPieceQty = findViewById(R.id.tv_total_piece_qty);
        tvTotalCount = findViewById(R.id.tv_total_qty);
        spHigherUom = findViewById(R.id.sp_cs_Free_gud_adapter);
        spLowerUom = findViewById(R.id.sp_pc_Free_gud_adapter);
        rlLowerUom = findViewById(R.id.ll_return_qty2);
        tvBalaceQtyToAdd = findViewById(R.id.tv_balace_qty_tobe_added);

        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void initValuesToViews(){
        try {
        tvTitle.setText(getResources().getString(R.string.FOC_Item_Detail));
        tvItemName.setText(ItemName);
        tvItemCode.setText(ItemCode);
        tvHigherUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom));
        tvLowerUom.setText(sysLUom);
        if(safeParseDouble(sysHQty)>0) {
            etHigherUom.setText(sysHQty);
        }

        if(safeParseDouble(sysLQty)>0) {
            etLowerUom.setText(sysLQty);
        }
        uomList.clear();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));
        setHigherUomSpinner();
        updateTotalPieces(etHigherUom.getText().toString(),etLowerUom.getText().toString());
            if (weighingItem.equals("Y")) {
                etHigherUom.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                etHigherUom.setFilters(new InputFilter[]{
                        new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
                });
               }
            else {
                etHigherUom.setInputType(InputType.TYPE_CLASS_NUMBER);
                etLowerUom.setInputType(InputType.TYPE_CLASS_NUMBER);
            }

        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void setHigherUomSpinner() {
        try {
            spHUomList.clear();
            spHUomList.addAll(uomList);
            int pos = -1;
            for (int i = 0; i < uomList.size(); i++) {
                if (sysHUom.equals(uomList.get(i).getUomID())) {
                    pos = i;
                }
            }
            spHUomAdapter = new SpinnerAdapterUOM(this, spHUomList);
            spHigherUom.setAdapter(spHUomAdapter);
            if (pos != -1) {
                spHigherUom.setSelection(pos);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void updateTotalPieces(String higherqty,String lowerQty){
        try {
            int totalQty = 0, totalQtyLower = 0;
            double totalQtyDb = 0, totalQtyLowerDb = 0;
            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            if (weighingItem.equals("Y")) {
                if (!higherqty.equals("") && safeParseDouble(higherqty) > 0) {
                    totalQtyDb = safeParseDouble(higherqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));


                    tvTotalCaseQty.setVisibility(View.VISIBLE);

                    tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty);

                    if (sysHUom.equals(uomId)) {

                        tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty);
                    } else {

                        tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + higherqty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " = " + String.valueOf(totalQtyDb) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                    }
                } else {
                    tvTotalCaseQty.setVisibility(View.GONE);
                }
            } else {
                if (!higherqty.equals("") && Integer.parseInt(higherqty) > 0) {
                    totalQty = Integer.parseInt(higherqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));


                    tvTotalCaseQty.setVisibility(View.VISIBLE);

                    tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty);

                    if (sysHUom.equals(uomId)) {

                        tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty);
                    } else {

                        tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + higherqty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + higherqty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                    }
                } else {
                    tvTotalCaseQty.setVisibility(View.GONE);
                }
            }
            if (weighingItem.equals("Y")) {
                if (!lowerQty.equals("") && safeParseDouble(lowerQty) > 0) {
                    totalQtyLowerDb = safeParseDouble(lowerQty) * safeParseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId));
                    tvTotalPieceQty.setVisibility(View.VISIBLE);
                    tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty);
                    tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + String.valueOf(totalQtyLowerDb) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                } else {
                    tvTotalPieceQty.setVisibility(View.GONE);
                }
            } else {
                if (!lowerQty.equals("") && Integer.parseInt(lowerQty) > 0) {
                    totalQtyLower = Integer.parseInt(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId));


                    tvTotalPieceQty.setVisibility(View.VISIBLE);

                    tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty);

//            if (sysLuomId.equals(uomId)) {
//
//                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " +lowerQty);
//            } else {

                    tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


//            }

                } else {
                    tvTotalPieceQty.setVisibility(View.GONE);
                }
            }
            if (weighingItem.equals("Y")) {
                totalCountDB = totalQtyDb + totalQtyLowerDb;
                if (totalCountDB > 0) {
                    tvTotalCount.setVisibility(View.VISIBLE);
                    tvTotalCount.setText(getResources().getString(R.string.total_qty_hyphen) + String.valueOf(totalCountDB));
                } else {
                    tvTotalCount.setVisibility(View.GONE);
                }

                initItemsRecylerView(totalCountDB);
            } else {
                totalCount = totalQty + totalQtyLower;
                if (totalCount > 0) {
                    tvTotalCount.setVisibility(View.VISIBLE);
                    tvTotalCount.setText(getResources().getString(R.string.total_qty_hyphen) + String.valueOf(totalCount));
                } else {
                    tvTotalCount.setVisibility(View.GONE);
                }

                initItemsRecylerView(totalCount);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private double toDouble(String value) {
        if (value == null || value.trim().isEmpty()) return 0.0;

        // Remove commas, currency symbols, and trim spaces
        value = value.replace(",", "")        // remove thousands separator
                .replaceAll("[^0-9.\\-]", "")  // remove any non-digit except dot and minus
                .trim();

        if (value.isEmpty()) return 0.0;

        return Double.parseDouble(value);
    }

    private void handleCsPlusIvClickBatch(String HQty, String LQty) {
        try {

            int HigherQty = 0, lowerQty = 0;
            double HigherQtyDb = 0, lowerQtyDb = 0;

            if (weighingItem.equals("N")) {
                if (!HQty.isEmpty() && Integer.parseInt(HQty) > 0)
                    HigherQty = Integer.parseInt(HQty);
                else
                    HigherQty = 0;

                if (!LQty.isEmpty() && Integer.parseInt(LQty) > 0)
                    lowerQty = Integer.parseInt(LQty);
                else
                    lowerQty = 0;
            } else {
                if (!HQty.isEmpty() && toDouble(HQty) > 0)
                    HigherQtyDb = toDouble(HQty);
                else
                    HigherQtyDb = 0;

                if (!LQty.isEmpty() && toDouble(LQty) > 0)
                    lowerQtyDb = toDouble(LQty);
                else
                    lowerQtyDb = 0;
            }
            ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(ItemId, "Y");

            // Get the total quantity to allocate
            int orderedQty = 0;
            double orderedQtyDb = 0;

            if (weighingItem.equals("N")) {
                try {
                    orderedQty = ((Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom)) * HigherQty)
                            + (Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId)) * lowerQty));
                } catch (Exception ex) {
                    orderedQty = 0;
                }

            } else {
                try {
                    orderedQtyDb = ((safeParseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom)) * HigherQtyDb)
                            + (safeParseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId)) * lowerQtyDb));
                } catch (Exception ex) {
                    orderedQtyDb = 0;
                }
            }

            int valToAllocate = orderedQty;
            double valToAllocateDb = orderedQtyDb;

            ArrayList<BatchArrayList> batch_list = new ArrayList<>();

            for (BatchArrayList batch : modelBatch) {
                BatchArrayList data = new BatchArrayList();

                // Basic batch info
                data.setBatch_Code(batch.getBatch_Code());
                data.setBatch_Date(batch.getBatch_Date());
                data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(ItemId) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
                data.setBatchUomId(batch.getBatch_Uom());
                data.setDspSerialId(batch.getDspSerialId());
                data.setDspDetailId(batch.getDspDetailId());
                data.setItemId(ItemId);
                data.setTransType("FC");
                data.setSpec("Y");

                if (weighingItem.equals("Y")) {
                    double alreadyUsedQty = 0;
                    double alreadyUsedFGQty = 0;
                    double alreadyUsedSLQty = 0;
                    try {
                        alreadyUsedSLQty = safeParseDouble(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL"));
                        alreadyUsedFGQty = safeParseDouble(FreeGoodTempBatchAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId()));
                        alreadyUsedQty = alreadyUsedFGQty + alreadyUsedSLQty;


                    } catch (Exception ignored) {
                    }

                    double sysQty = safeParseDouble(batch.getLiQty()) - alreadyUsedQty;

                    // FIFO Allocation Logic
                    double allocatedQty = 0;
                    if (valToAllocateDb > 0 && sysQty > 0) {
                        allocatedQty = Math.min(sysQty, valToAllocateDb);
                        valToAllocateDb -= allocatedQty;
                    }

                    data.setLiQty(String.valueOf(allocatedQty));  // Can be 0
                    data.setSysQty(String.valueOf(sysQty));
                    data.setAdjQty("0");
                } else {
                    // Available stock in this batch
                    int alreadyUsedQty = 0;
                    int alreadyUsedFGQty = 0;
                    int alreadyUsedSLQty = 0;
                    try {
                        alreadyUsedSLQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL"));
                        alreadyUsedFGQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId()));
                        alreadyUsedQty = alreadyUsedFGQty + alreadyUsedSLQty;


                    } catch (Exception ignored) {
                    }

                    int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;

                    // FIFO Allocation Logic
                    int allocatedQty = 0;
                    if (valToAllocate > 0 && sysQty > 0) {
                        allocatedQty = Math.min(sysQty, valToAllocate);
                        valToAllocate -= allocatedQty;
                    }

                    data.setLiQty(String.valueOf(allocatedQty));  // Can be 0
                    data.setSysQty(String.valueOf(sysQty));
                }
                data.setAdjQty("0");

                // Always add, even if liQty is 0
                batch_list.add(data);
            }

            // Insert batch allocation for this item
            TemporarySalesBatchTableAdapter.insertAllBatchDataSl(batch_list);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void handleCsMinusIvClickBatchLIFO() {
        try {
            ArrayList<BatchArrayList> originalBatchList = StockBatchTableAdapter.getAllBatchDataForSales(ItemId, "Y");
            ArrayList<BatchArrayList> lifoList = new ArrayList<>(originalBatchList);
            Collections.reverse(lifoList); // only reverse for processing logic
            // Map to store updated liQtys (key = batchCode)
            HashMap<String, String> updatedLiQtyMap = new HashMap<>();
            if (weighingItem.equals("Y")) {
                double valToRemove = 0;
                try {
                    valToRemove = safeParseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom)) * 1;
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                for (BatchArrayList batch : lifoList) {
                    String batchCode = batch.getBatch_Code();
                    double liQty = 0;
                    try {
                        liQty = safeParseDouble(TemporarySalesBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(), "FC"));
                    } catch (Exception ignored) {
                    }

                    if (liQty > 0 && valToRemove > 0) {
                        double toKeep = Math.max(0, liQty - valToRemove);
                        double removedQty = liQty - toKeep;
                        valToRemove -= removedQty;
                        updatedLiQtyMap.put(batchCode, String.valueOf(toKeep));
                    } else {
                        updatedLiQtyMap.put(batchCode, String.valueOf(liQty));
                    }

                    if (valToRemove <= 0) break;
                }
            } else {
                int valToRemove = 0;
                try {
                    valToRemove = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom)) * 1;
                } catch (Exception ex) {
                    ex.printStackTrace();
                }


                for (BatchArrayList batch : lifoList) {
                    String batchCode = batch.getBatch_Code();
                    int liQty = 0;
                    try {
                        liQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(), "FC"));
                    } catch (Exception ignored) {
                    }

                    if (liQty > 0 && valToRemove > 0) {
                        int toKeep = Math.max(0, liQty - valToRemove);
                        int removedQty = liQty - toKeep;
                        valToRemove -= removedQty;
                        updatedLiQtyMap.put(batchCode, String.valueOf(toKeep));
                    } else {
                        updatedLiQtyMap.put(batchCode, String.valueOf(liQty));
                    }

                    if (valToRemove <= 0) break;
                }
            }

            // Now apply updates in original batch order
            ArrayList<BatchArrayList> batch_list = new ArrayList<>();

            for (BatchArrayList batch : originalBatchList) {
                BatchArrayList data = new BatchArrayList();
                String batchCode = batch.getBatch_Code();

                data.setBatch_Code(batchCode);
                data.setBatch_Date(batch.getBatch_Date());
                data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(ItemId) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
                data.setBatchUomId(batch.getBatch_Uom());
                data.setDspSerialId(batch.getDspSerialId());
                data.setDspDetailId(batch.getDspDetailId());
                data.setItemId(ItemId);
                data.setTransType("FC");
                data.setSpec("Y");

                if (weighingItem.equals("Y")) {
                    double alreadyUsedQty = 0;
                    double alreadyUsedFGQty = 0;
                    double alreadyUsedSLQty = 0;
                    try {
                        alreadyUsedSLQty = safeParseDouble(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL"));
                        alreadyUsedFGQty = safeParseDouble(FreeGoodTempBatchAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId()));
                        alreadyUsedQty = alreadyUsedFGQty + alreadyUsedSLQty;

                    } catch (Exception ignored) {
                    }

                    double sysQty = safeParseDouble(batch.getLiQty()) - alreadyUsedQty;
                    String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : TemporarySalesBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(), "FC");

                    data.setLiQty(updatedLiQty);
                    data.setSysQty(String.valueOf(sysQty));
                } else {
                    // Available stock in this batch
                    int alreadyUsedQty = 0;
                    int alreadyUsedFGQty = 0;
                    int alreadyUsedSLQty = 0;
                    try {
                        alreadyUsedSLQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL"));
                        alreadyUsedFGQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId()));
                        alreadyUsedQty = alreadyUsedFGQty + alreadyUsedSLQty;

                    } catch (Exception ignored) {
                    }

                    int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
                    String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : TemporarySalesBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(), "FC");

                    data.setLiQty(updatedLiQty);
                    data.setSysQty(String.valueOf(sysQty));
                }
                data.setAdjQty("0");

                batch_list.add(data); // preserve original order
            }

            TemporarySalesBatchTableAdapter.insertAllBatchDataSl(batch_list); // final insert with original order
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void handlePcMinusIvClickBatchLIFO() {
        try {
            ArrayList<BatchArrayList> originalBatchList = StockBatchTableAdapter.getAllBatchDataForSales(ItemId, "Y");
            ArrayList<BatchArrayList> lifoList = new ArrayList<>(originalBatchList);
            Collections.reverse(lifoList); // only reverse for processing logic
            // Map to store updated liQtys (key = batchCode)
            HashMap<String, String> updatedLiQtyMap = new HashMap<>();
            if (weighingItem.equals("Y")) {
                double valToRemove = 0;
                try {
                    valToRemove = safeParseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId)) * 1;
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                for (BatchArrayList batch : lifoList) {
                    String batchCode = batch.getBatch_Code();
                    double liQty = 0;
                    try {
                        liQty = safeParseDouble(TemporarySalesBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(), "FC"));
                    } catch (Exception ignored) {
                    }

                    if (liQty > 0 && valToRemove > 0) {
                        double toKeep = Math.max(0, liQty - valToRemove);
                        double removedQty = liQty - toKeep;
                        valToRemove -= removedQty;
                        updatedLiQtyMap.put(batchCode, String.valueOf(toKeep));
                    } else {
                        updatedLiQtyMap.put(batchCode, String.valueOf(liQty));
                    }

                    if (valToRemove <= 0) break;
                }
            } else {
                int valToRemove = 0;
                try {
                    valToRemove = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId)) * 1;
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

                for (BatchArrayList batch : lifoList) {
                    String batchCode = batch.getBatch_Code();
                    int liQty = 0;
                    try {
                        liQty = Integer.parseInt(TemporarySalesBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(), "FC"));
                    } catch (Exception ignored) {
                    }

                    if (liQty > 0 && valToRemove > 0) {
                        int toKeep = Math.max(0, liQty - valToRemove);
                        int removedQty = liQty - toKeep;
                        valToRemove -= removedQty;
                        updatedLiQtyMap.put(batchCode, String.valueOf(toKeep));
                    } else {
                        updatedLiQtyMap.put(batchCode, String.valueOf(liQty));
                    }

                    if (valToRemove <= 0) break;
                }
            }

            // Now apply updates in original batch order
            ArrayList<BatchArrayList> batch_list = new ArrayList<>();

            for (BatchArrayList batch : originalBatchList) {
                BatchArrayList data = new BatchArrayList();
                String batchCode = batch.getBatch_Code();

                data.setBatch_Code(batchCode);
                data.setBatch_Date(batch.getBatch_Date());
                data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(ItemId) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
                data.setBatchUomId(batch.getBatch_Uom());
                data.setDspSerialId(batch.getDspSerialId());
                data.setDspDetailId(batch.getDspDetailId());
                data.setItemId(ItemId);
                data.setTransType("FC");
                data.setSpec("Y");

                if (weighingItem.equals("Y")) {
                    double alreadyUsedQty = 0;
                    double alreadyUsedFGQty = 0;
                    double alreadyUsedSLQty = 0;
                    try {
                        alreadyUsedSLQty = safeParseDouble(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL"));
                        alreadyUsedFGQty = safeParseDouble(FreeGoodTempBatchAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId()));
                        alreadyUsedQty = alreadyUsedFGQty + alreadyUsedSLQty;

                    } catch (Exception ignored) {
                    }

                    double sysQty = safeParseDouble(batch.getLiQty()) - alreadyUsedQty;
                    String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : TemporarySalesBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(), "FC");

                    data.setLiQty(updatedLiQty);
                    data.setSysQty(String.valueOf(sysQty));
                } else {
                    int alreadyUsedQty = 0;
                    int alreadyUsedFGQty = 0;
                    int alreadyUsedSLQty = 0;
                    try {
                        alreadyUsedSLQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL"));
                        alreadyUsedFGQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId()));
                        alreadyUsedQty = alreadyUsedFGQty + alreadyUsedSLQty;

                    } catch (Exception ignored) {
                    }
//            int alreadyUsedQty = 0;
//            try {
//                alreadyUsedQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batchCode, model.getItmId(), batch.getDspSerialId(), "SL"));
//            } catch (Exception ignored) {}

                    int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;
                    String updatedLiQty = updatedLiQtyMap.containsKey(batchCode) ? updatedLiQtyMap.get(batchCode) : TemporarySalesBatchTableAdapter.getLiQty(batchCode, ItemId, batch.getDspSerialId(), "FC");

                    data.setLiQty(updatedLiQty);
                    data.setSysQty(String.valueOf(sysQty));
                }
                data.setAdjQty("0");

                batch_list.add(data); // preserve original order
            }

            TemporarySalesBatchTableAdapter.insertAllBatchDataSl(batch_list); // final insert with original order
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void allocateBatchForTyping(String HQty, String LQty) {
        try {
            int HigherQty = 0, lowerQty = 0;
            double HigherQtyDb = 0, lowerQtyDb = 0;

            if (weighingItem.equals("N")) {
                if (!HQty.isEmpty() && Integer.parseInt(HQty) > 0)
                    HigherQty = Integer.parseInt(HQty);
                else
                    HigherQty = 0;

                if (!LQty.isEmpty() && Integer.parseInt(LQty) > 0)
                    lowerQty = Integer.parseInt(LQty);
                else
                    lowerQty = 0;
            } else {
                if (!HQty.isEmpty() && toDouble(HQty) > 0)
                    HigherQtyDb = toDouble(HQty);
                else
                    HigherQtyDb = 0;

                if (!LQty.isEmpty() && toDouble(LQty) > 0)
                    lowerQtyDb = toDouble(LQty);
                else
                    lowerQtyDb = 0;
            }

            ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(ItemId, "Y");

            // Get the total quantity to allocate
            int orderedQty = 0;
            double orderedQtyDb = 0;

            try {
                if (weighingItem.equals("Y")) {
                    orderedQtyDb = ((safeParseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom)) * HigherQtyDb)
                            + (safeParseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId)) * lowerQtyDb));
                } else {
                    orderedQty = ((Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom)) * HigherQty)
                            + (Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId)) * lowerQty));
                }
            } catch (Exception ex) {

            }

            int valToAllocate = orderedQty;
            double valToAllocateDB = orderedQtyDb;
            ArrayList<BatchArrayList> batch_list = new ArrayList<>();

            for (BatchArrayList batch : modelBatch) {
                BatchArrayList data = new BatchArrayList();

                // Basic batch info
                data.setBatch_Code(batch.getBatch_Code());
                data.setBatch_Date(batch.getBatch_Date());
                data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(ItemId) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
                data.setBatchUomId(batch.getBatch_Uom());
                data.setDspSerialId(batch.getDspSerialId());
                data.setDspDetailId(batch.getDspDetailId());
                data.setItemId(ItemId);
                data.setTransType("FC");
                data.setSpec("Y");

                // Available stock in this batch
                if (weighingItem.equals("Y")) {
                    double alreadyUsedQty = 0;
                    double alreadyUsedFGQty = 0;
                    double alreadyUsedSLQty = 0;
                    try {
                        alreadyUsedSLQty = safeParseDouble(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL"));
                        alreadyUsedFGQty = safeParseDouble(FreeGoodTempBatchAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId()));
                        alreadyUsedQty = alreadyUsedFGQty + alreadyUsedSLQty;


                    } catch (Exception ignored) {
                    }

                    double sysQty = safeParseDouble(batch.getLiQty()) - alreadyUsedQty;

                    // FIFO Allocation Logic
                    double allocatedQty = 0;
                    if (valToAllocateDB > 0 && sysQty > 0) {
                        allocatedQty = Math.min(sysQty, valToAllocateDB);
                        valToAllocateDB -= allocatedQty;
                    }

                    data.setLiQty(String.valueOf(allocatedQty));  // Can be 0
                    data.setSysQty(String.valueOf(sysQty));
                } else {
                    // Available stock in this batch
                    int alreadyUsedQty = 0;
                    int alreadyUsedFGQty = 0;
                    int alreadyUsedSLQty = 0;
                    try {
                        alreadyUsedSLQty = Integer.parseInt(SalesBatchTableAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId(), "SL"));
                        alreadyUsedFGQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQty(batch.getBatch_Code(), ItemId, batch.getDspSerialId()));
                        alreadyUsedQty = alreadyUsedFGQty + alreadyUsedSLQty;


                    } catch (Exception ignored) {
                    }

                    int sysQty = Integer.parseInt(batch.getLiQty()) - alreadyUsedQty;

                    // FIFO Allocation Logic
                    int allocatedQty = 0;
                    if (valToAllocate > 0 && sysQty > 0) {
                        allocatedQty = Math.min(sysQty, valToAllocate);
                        valToAllocate -= allocatedQty;
                    }

                    data.setLiQty(String.valueOf(allocatedQty));  // Can be 0
                    data.setSysQty(String.valueOf(sysQty));
                }
                data.setAdjQty("0");

                // Always add, even if liQty is 0
                batch_list.add(data);
            }

            // Insert batch allocation for this item
            TemporarySalesBatchTableAdapter.insertAllBatchDataSl(batch_list);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }




    private void listner(){
        try {
            rl1.setOnClickListener(view -> {
                Intent intent = new Intent("backClick");
                intent.putExtra("isBatch", "Y");
                sendBroadcast(intent);
                finish();
            });

            btDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        String uomUpc = RouteItemsSelUOMTableAdapter.getPrdUomUpc(ItemId, sysHUom);
                        int completeFlag = 0;

//                    if (getTotalBatchQty(uomUpc)) {
//                        completeFlag = 1;
//                    } else {
//                        completeFlag = 0;
//                    }
//
//                if (completeFlag == 1) {

                        double csQtyDb = 0.0;
                        double pcQtyDb = 0.0;

                        try {
                            csQtyDb = safeParseDouble(etHigherUom.getText().toString().trim().isEmpty() ? "0" : etHigherUom.getText().toString().trim());
                            pcQtyDb = safeParseDouble(etLowerUom.getText().toString().trim().isEmpty() ? "0" : etLowerUom.getText().toString().trim());
                        } catch (NumberFormatException e) {
                            csQtyDb = 0.0;
                            pcQtyDb = 0.0;
                        }
                        String hPrice, lPrice = "0";

                        if (spHUomList.size() > 0) {
                            HigherUOMnameId = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();
                            HigherUOMname = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomName();
                            hPrice = spHUomList.get(spHigherUom.getSelectedItemPosition()).getPrice();
                        } else {
                            HigherUOMnameId = "0";
                            HigherUOMname = "";
                            hPrice = "0";
                        }

                        if (spLUomList.size() > 0) {
                            LowerUOMnameId = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();
                            LowerUOMname = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomName();
                            lPrice = spLUomList.get(spLowerUom.getSelectedItemPosition()).getPrice();
                        } else {
                            LowerUOMnameId = "0";
                            LowerUOMname = "";
                            lPrice = "0";
                        }


                        double priceH = 0.0;
                        double priceL = 0.0;

                        try {
                            priceH = safeParseDouble(hPrice.trim());
                        } catch (Exception ignored) {
                        }
                        try {
                            priceL = safeParseDouble(lPrice.trim());
                        } catch (Exception ignored) {
                        }
                        if (csQtyDb > 0 && priceH == 0.0) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.price_is_zero), getResources().getString(R.string.ok), "", "alert", "");
                        } else if (pcQtyDb > 0 && priceL == 0.0) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.price_is_zero), getResources().getString(R.string.ok), "", "alert", "");
                        } else {
                            if (getTotalCount()) {

                                if (isDataChangeInAddNew()) {
//                        if (isPage.equals("Approval")) {
//                            for (int i = 0; i < batch_list.size(); i++) {
//                                SalesBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId());
//                            }
//                            Intent intent = new Intent();
//                            intent.putExtra("Huom", HigherUOMnameId);
//                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                            intent.putExtra("Luom", LowerUOMnameId);
//                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
////                            intent.putExtra("AdjHuom", AdjHigherUOMnameId);
////                            intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
////                            intent.putExtra("AdjLuom", AdjLowerUOMnameId);
////                            intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
//                            intent.putExtra("Index", String.valueOf(Index));
//                            intent.putExtra("PrdId", ItemId);
//                            intent.putExtra("DelHUomName", HigherUOMname);
//                            intent.putExtra("DelLUomName", LowerUOMname);
//                            //intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
//                            setResult(RESULT_OK, intent);
//                            finish();
//
//                        } else
//                            {
//                            if (spReasonList.get(sp_Reason.getSelectedItemPosition()).getId().equals("0")) {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
//                            } else
                                    {
//                                        for (int i = 0; i < batch_list.size(); i++) {
//                                SalesBatchTableAdapter.update_Total_qtyNw(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(),"FC");
//                                SalesBatchTableAdapter.update_Total_qtyNwmodel(batch_list.get(i),"FC",ItemId);
//                                            FOCTempBatchTableAdapter.update_Total_qtyNw(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), "FC");
//
//
//                                        }
                                        ArrayList<BatchArrayList> model2 = TemporarySalesBatchTableAdapter.getAllBatchDataAll(ItemId, "Y");
                                        FOCTempBatchTableAdapter.insertAllBatchData(model2);

                                        Intent intent = new Intent();
                                        intent.putExtra("Huom", HigherUOMnameId);
                                        intent.putExtra("Luom", LowerUOMnameId);
                                        if (weighingItem.equals("Y")) {
                                            intent.putExtra("HuomVal", String.valueOf(csQtyDb));
                                            intent.putExtra("LuomVal", String.valueOf(pcQtyDb));
                                        } else {
                                            int hInt = (int) csQtyDb;
                                            int lInt = (int) pcQtyDb;
                                            intent.putExtra("HuomVal", String.valueOf(hInt));
                                            intent.putExtra("LuomVal", String.valueOf(lInt));
                                        }

//                                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
//                                intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
//                                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
//                                intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                        intent.putExtra("Index", String.valueOf(Index));
                                        intent.putExtra("PrdId", ItemId);
                                        intent.putExtra("DelHUomName", HigherUOMname);
                                        intent.putExtra("DelLUomName", LowerUOMname);
                                        intent.putExtra("hPrice", hPrice);
                                        intent.putExtra("lPrice", lPrice);
                                        intent.putExtra("weighingItem", weighingItem);
                                        //  intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                        setResult(RESULT_OK, intent);
                                        finish();


                                    }
//                        }
                                } else {
//                                    for (int i = 0; i < batch_list.size(); i++) {
//                            SalesBatchTableAdapter.update_Total_qtyNw(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(),"FC");
//                            SalesBatchTableAdapter.update_Total_qtyNwmodel(batch_list.get(i),"FC",ItemId);
//                                        FOCTempBatchTableAdapter.update_Total_qtyNw(batch_list.get(i).getBatch_Code(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), "FC");
//
//                                    }
                                    ArrayList<BatchArrayList> model2 = TemporarySalesBatchTableAdapter.getAllBatchDataAll(ItemId, "Y");
                                    FOCTempBatchTableAdapter.insertAllBatchData(model2);

                                    Intent intent = new Intent();
                                    intent.putExtra("Huom", HigherUOMnameId);
                                    intent.putExtra("Luom", LowerUOMnameId);
                                    if (weighingItem.equals("Y")) {
                                        intent.putExtra("HuomVal", String.valueOf(csQtyDb));
                                        intent.putExtra("LuomVal", String.valueOf(pcQtyDb));
                                    } else {
                                        int hInt = (int) csQtyDb;
                                        int lInt = (int) pcQtyDb;
                                        intent.putExtra("HuomVal", String.valueOf(hInt));
                                        intent.putExtra("LuomVal", String.valueOf(lInt));
                                    }
//                        intent.putExtra("AdjHuom", AdjHigherUOMnameId);
//                        intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
//                        intent.putExtra("AdjLuom", AdjLowerUOMnameId);
//                        intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                    intent.putExtra("Index", String.valueOf(Index));
                                    intent.putExtra("PrdId", ItemId);
                                    intent.putExtra("DelHUomName", HigherUOMname);
                                    intent.putExtra("DelLUomName", LowerUOMname);
                                    intent.putExtra("hPrice", hPrice);
                                    intent.putExtra("lPrice", lPrice);
                                    intent.putExtra("weighingItem", weighingItem);
                                    //intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                    setResult(RESULT_OK, intent);
                                    finish();


                                }
                            }
                            else {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.total_batches_entered_are_not_matching_with_the_foc_quantity_entered_try_entering_proper_values),
//                                        getResources().getString(R.string.ok), "", "", null);
                                if(weighingItem.equals("Y")) {
                                    FOCBatchAlertShowFragment creditDialog = new FOCBatchAlertShowFragment();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("addedcount", String.valueOf(addedcountdb));
                                    bundle.putString("balancecount", String.valueOf(balanceCountdb));
                                    creditDialog.setArguments(bundle);
                                    creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                                    return;
                                }
                                else{
                                    FOCBatchAlertShowFragment creditDialog = new FOCBatchAlertShowFragment();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("addedcount", String.valueOf(addedcount));
                                    bundle.putString("balancecount", String.valueOf(balancecount));
                                    creditDialog.setArguments(bundle);
                                    creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                                    return;
                                }
                            }
                        }

//                } else {
//                    showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
//                            "Ok", "", "", null);
//                }


                    } catch (Exception e) {
                        showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
                    }
                }
            });
            ivHigherPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        int batchcount = StockBatchTableAdapter.getBatchCount(ItemId, "Y");

                        if (etHigherUom.getText().length() > 0) {
                            if (weighingItem.equals("Y")) {
                                double val = safeParseDouble(etHigherUom.getText().toString());
//                                double val = safeParseDouble(etHigherUom.getText().toString());
                                if (etLowerUom.getText().length() > 0) {
                                    double pieceVal = safeParseDouble(etLowerUom.getText().toString());
                                    double x = safeParseDouble(totalPiece);
                                    double y = safeParseDouble(totalPieceFOC);
                                    double xType = 0;
                                    double vsPieceVal = 0;
                                    if (x > y) {
                                        vsPieceVal = safeParseDouble(totalPieceFOC) - (pieceVal * Integer.parseInt(lowerUpc));
                                        xType = 1;
                                    } else {
                                        vsPieceVal = safeParseDouble(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                                        xType = 0;
                                    }
                                    //    int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                                    if (((safeParseDouble(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
                                        val = val + 1;
                                        etHigherUom.setText(String.valueOf(val));


                                    } else {
                                        // customToastCall("Entered qty is greater than Van Stock!..", false, 0);

                                        if (xType == 0) {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                    getResources().getString(R.string.ok), "", "", "");
                                        } else {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                                    getResources().getString(R.string.ok), "", "", "");
                                        }
                                        //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                    }
                                } else {
                                    double x = safeParseDouble(totalPiece);
                                    double y = safeParseDouble(totalPieceFOC);
                                    double Qty = 0;
                                    double xType = 0;
                                    if (x > y) {
                                        Qty = safeParseDouble(totalPieceFOC);
                                        xType = 1;
                                    } else {
                                        Qty = safeParseDouble(totalPiece);
                                        xType = 0;
                                    }
                                    //  if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
                                    if (((safeParseDouble(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= Qty)) {
                                        val = val + 1;
                                        etHigherUom.setText(String.valueOf(val));
                                    } else {
                                        //customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                                        //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                        if (xType == 0) {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                    getResources().getString(R.string.ok), "", "", "");
                                        } else
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                                    getResources().getString(R.string.ok), "", "", "");


                                    }
                                }
                                if (LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                    handleCsPlusIvClickBatch(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                                updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                            } else {
                                int val = Integer.parseInt(etHigherUom.getText().toString());
                                if (etLowerUom.getText().length() > 0) {
                                    int pieceVal = Integer.parseInt(etLowerUom.getText().toString());
                                    int x = Integer.parseInt(totalPiece);
                                    int y = Integer.parseInt(totalPieceFOC);
                                    int xType = 0;
                                    int vsPieceVal = 0;
                                    if (x > y) {
                                        vsPieceVal = Integer.parseInt(totalPieceFOC) - (pieceVal * Integer.parseInt(lowerUpc));
                                        xType = 1;
                                    } else {
                                        vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                                        xType = 0;
                                    }
                                    //    int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                                    if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
                                        val = val + 1;
                                        etHigherUom.setText(String.valueOf(val));


                                    } else {
                                        // customToastCall("Entered qty is greater than Van Stock!..", false, 0);

                                        if (xType == 0) {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                    getResources().getString(R.string.ok), "", "", "");
                                        } else {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                                    getResources().getString(R.string.ok), "", "", "");
                                        }
                                        //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                    }
                                } else {
                                    int x = Integer.parseInt(totalPiece);
                                    int y = Integer.parseInt(totalPieceFOC);
                                    int Qty = 0;
                                    int xType = 0;
                                    if (x > y) {
                                        Qty = Integer.parseInt(totalPieceFOC);
                                        xType = 1;
                                    } else {
                                        Qty = Integer.parseInt(totalPiece);
                                        xType = 0;
                                    }
                                    //  if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
                                    if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= Qty)) {
                                        val = val + 1;
                                        etHigherUom.setText(String.valueOf(val));
                                    } else {
                                        //customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                                        //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                        if (xType == 0) {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                    getResources().getString(R.string.ok), "", "", "");
                                        } else
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                                    getResources().getString(R.string.ok), "", "", "");


                                    }
                                }
                                if (LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                    handleCsPlusIvClickBatch(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                                updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                            }


                        }
                        else {
                            if (weighingItem.equals("Y")) {
                                if (etLowerUom.getText().length() > 0) {
                                    double x = safeParseDouble(totalPiece);
                                    double y = safeParseDouble(totalPieceFOC);
                                    double Qty = 0;
                                    double xType = 0;
                                    if (x > y) {
                                        Qty = safeParseDouble(totalPieceFOC);
                                        xType = 1;
                                    } else {
                                        Qty = safeParseDouble(totalPiece);
                                        xType = 0;
                                    }
                                    double pieceVal = safeParseDouble(etLowerUom.getText().toString());
                                    //int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                                    double vsPieceVal = Qty - (pieceVal * Integer.parseInt(lowerUpc));
                                    if (((safeParseDouble("1") * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
                                        etHigherUom.setText("1");


                                    } else {

                                        if (xType == 0) {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                    getResources().getString(R.string.ok), "", "", "");
                                        } else
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                                    getResources().getString(R.string.ok), "", "", "");

                                    }
                                } else {
                                    etHigherUom.setText("1");
                                    double x = safeParseDouble(totalPiece);
                                    double y = safeParseDouble(totalPieceFOC);
                                    double Qty = 0;
                                    double xType = 0;
                                    if (x > y) {
                                        Qty = safeParseDouble(totalPieceFOC);
                                        xType = 1;
                                    } else {
                                        Qty = safeParseDouble(totalPiece);
                                        xType = 0;
                                    }
                                    double newVal = safeParseDouble(etHigherUom.getText().toString());
                                    //  if (((Integer.parseInt(String.valueOf(newVal)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
                                    if (((safeParseDouble(String.valueOf(newVal)) * Integer.parseInt(higherUpc)) <= (Qty))) {
//                                newVal = newVal + 1;
//                                holder.etCaseQty.setText(String.valueOf(newVal));

                                    } else {
                                        if (xType == 0) {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                    getResources().getString(R.string.ok), "", "", "");
                                        } else
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                                    getResources().getString(R.string.ok), "", "", "");

                                        etHigherUom.setText("");
                                    }
                                }
                                if (LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                    handleCsPlusIvClickBatch(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                                updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                            } else {
                                if (etLowerUom.getText().length() > 0) {
                                    int x = Integer.parseInt(totalPiece);
                                    int y = Integer.parseInt(totalPieceFOC);
                                    int Qty = 0;
                                    int xType = 0;
                                    if (x > y) {
                                        Qty = Integer.parseInt(totalPieceFOC);
                                        xType = 1;
                                    } else {
                                        Qty = Integer.parseInt(totalPiece);
                                        xType = 0;
                                    }
                                    int pieceVal = Integer.parseInt(etLowerUom.getText().toString());
                                    //int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                                    int vsPieceVal = Qty - (pieceVal * Integer.parseInt(lowerUpc));
                                    if (((Integer.parseInt("1") * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
                                        etHigherUom.setText("1");


                                    } else {

                                        if (xType == 0) {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                    getResources().getString(R.string.ok), "", "", "");
                                        } else
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                                    getResources().getString(R.string.ok), "", "", "");

                                    }
                                } else {
                                    etHigherUom.setText("1");
                                    int x = Integer.parseInt(totalPiece);
                                    int y = Integer.parseInt(totalPieceFOC);
                                    int Qty = 0;
                                    int xType = 0;
                                    if (x > y) {
                                        Qty = Integer.parseInt(totalPieceFOC);
                                        xType = 1;
                                    } else {
                                        Qty = Integer.parseInt(totalPiece);
                                        xType = 0;
                                    }
                                    int newVal = Integer.parseInt(etHigherUom.getText().toString());
                                    //  if (((Integer.parseInt(String.valueOf(newVal)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
                                    if (((Integer.parseInt(String.valueOf(newVal)) * Integer.parseInt(higherUpc)) <= (Qty))) {
//                                newVal = newVal + 1;
//                                holder.etCaseQty.setText(String.valueOf(newVal));

                                    } else {
                                        if (xType == 0) {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                    getResources().getString(R.string.ok), "", "", "");
                                        } else
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                                    getResources().getString(R.string.ok), "", "", "");

                                        etHigherUom.setText("");
                                    }
                                }
                                if (LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                    handleCsPlusIvClickBatch(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                                updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                            }


                        }
                        if (weighingItem.equals("Y"))
                            updateBalanceDb();
                        else
                            updateBalance();

                    }
                }
            });
            ivHigherMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        int batchcount = StockBatchTableAdapter.getBatchCount(ItemId, "Y");

                        if (etHigherUom.getText().length() > 0) {
                            if (LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                handleCsMinusIvClickBatchLIFO();
                            if (weighingItem.equals("Y")) {
                                double val = safeParseDouble(etHigherUom.getText().toString());
                                if (val > 0) {
                                    ivHigherMinus.startAnimation(AnimationUtils.loadAnimation(getApplicationContext(), R.anim.anim_item));
                                    val = val - 1;
//                                    if (val == 0) {
//                                        etHigherUom.setText("");
//                                    } else {
//                                        etHigherUom.setText(String.valueOf(val));
//                                    }
                                    if (val <= 0) {
                                        etHigherUom.setText("0");
                                        val=0;

                                    } else {
                                        etHigherUom.setText(String.valueOf(val));
                                    }

                                }
                                updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                            } else {
                                int val = Integer.parseInt(etHigherUom.getText().toString());
                                if (val > 0) {
                                    ivHigherMinus.startAnimation(AnimationUtils.loadAnimation(getApplicationContext(), R.anim.anim_item));
                                    val = val - 1;
                                    if (val == 0) {
                                        etHigherUom.setText("");
                                    } else {
                                        etHigherUom.setText(String.valueOf(val));
                                    }
                                }
                                updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                            }
                        }
                        else {
                            etHigherUom.setText("");
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                        }
                        if (weighingItem.equals("Y"))
                            updateBalanceDb();
                        else
                            updateBalance();
                    }
                }
            });

            ivLowerPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        int batchcount = StockBatchTableAdapter.getBatchCount(ItemId, "Y");

                        if (etLowerUom.getText().length() > 0) {
                            int x = Integer.parseInt(totalPiece);
                            int y = Integer.parseInt(totalPieceFOC);
                            int Qty = 0;
                            int xType = 0;
                            if (x > y) {
                                Qty = Integer.parseInt(totalPieceFOC);
                                xType = 1;
                            } else {
                                Qty = Integer.parseInt(totalPiece);
                                xType = 0;
                            }
                            int val = Integer.parseInt(etLowerUom.getText().toString());
                            if (etHigherUom.getText().length() > 0) {
                                int caseVal = Integer.parseInt(etHigherUom.getText().toString());
                                // int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
                                int pieceVsTot = (Qty) - (caseVal * Integer.parseInt(higherUpc));
                                if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {
                                    val = val + 1;
                                    etLowerUom.setText(String.valueOf(val));


                                } else {

                                    if (xType == 0) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                    } else
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                                getResources().getString(R.string.ok), "", "", "");


                                }
                            } else {
                                // if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(totalPiece))) {
                                if ((Integer.parseInt(String.valueOf(val)) < (Qty))) {
                                    val = val + 1;
                                    etLowerUom.setText(String.valueOf(val));

                                } else {
                                    if (xType == 0) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                    } else
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                                getResources().getString(R.string.ok), "", "", "");

//                                showAlertDialog(getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
//                                        getResources().getString(R.string.ok), "", "", "");
//                                //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                }
                            }
                            if (LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                handleCsPlusIvClickBatch(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
//
                        }
                        else {
                            if (etHigherUom.getText().length() > 0) {
                                int x = Integer.parseInt(totalPiece);
                                int y = Integer.parseInt(totalPieceFOC);
                                int Qty = 0;
                                int xType = 0;
                                if (x > y) {
                                    Qty = Integer.parseInt(totalPieceFOC);
                                    xType = 1;
                                } else {
                                    Qty = Integer.parseInt(totalPiece);
                                    xType = 0;
                                }
                                int caseVal = Integer.parseInt(etHigherUom.getText().toString());
                                //int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
                                int pieceVsTot = (Qty) - (caseVal * Integer.parseInt(higherUpc));
                                if (((Integer.parseInt("1") * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {
                                    etLowerUom.setText(String.valueOf(1));
                                } else {
                                    if (xType == 0) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                    } else
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                                getResources().getString(R.string.ok), "", "", "");

//                                showAlertDialog(getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
//                                        getResources().getString(R.string.ok), "", "", "");
                                    //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                }
                            } else {

                                etLowerUom.setText(String.valueOf(1));
                                int x = Integer.parseInt(totalPiece);
                                int y = Integer.parseInt(totalPieceFOC);
                                int Qty = 0;
                                int xType = 0;
                                if (x > y) {
                                    Qty = Integer.parseInt(totalPieceFOC);
                                    xType = 1;
                                } else {
                                    Qty = Integer.parseInt(totalPiece);
                                    xType = 0;
                                }
                                int newPieceVal = Integer.parseInt(etLowerUom.getText().toString());
                                // if (((Integer.parseInt(String.valueOf(newPieceVal)) * Integer.parseInt(lowerUpc)) <= Integer.parseInt(totalPiece))) {
                                if (((Integer.parseInt(String.valueOf(newPieceVal)) * Integer.parseInt(lowerUpc)) <= (Qty))) {

                                } else {
                                    if (xType == 0) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                getResources().getString(R.string.ok), "", "", "");
                                    } else
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                                getResources().getString(R.string.ok), "", "", "");

//                                showAlertDialog(getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
//                                        getResources().getString(R.string.ok), "", "", "");
//                                // Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                    etLowerUom.setText("");
                                }
                            }
                            if (LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                handleCsPlusIvClickBatch(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                        }
                        if (weighingItem.equals("Y"))
                            updateBalanceDb();
                        else
                            updateBalance();
                    }
                }
            });

            ivLowerMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        int batchcount = StockBatchTableAdapter.getBatchCount(ItemId, "Y");

                        if (etLowerUom.getText().length() > 0) {
                            if (LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                                handlePcMinusIvClickBatchLIFO();
                            int val = Integer.parseInt(etLowerUom.getText().toString());
                            if (val > 0) {
                                val = val - 1;
                                if (val == 0) {
                                    etLowerUom.setText("");
                                } else {
                                    etLowerUom.setText(String.valueOf(val));
                                }

                            }
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                        }
                        else {
                            etLowerUom.setText("");
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                        }
                        if (weighingItem.equals("Y"))
                            updateBalanceDb();
                        else
                            updateBalance();
                    }
                }
            });
            etHigherUom.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    if (!etHigherUom.isFocused()) return;   // <---- IMPORTANT

                    String caseStr = s.toString().trim();

                    // 🔥 1. Weighing = N → DON'T ALLOW "."
                    if (weighingItem.equals("N")) {
                        if (caseStr.contains(".")) {
                            etHigherUom.setText(caseStr.replace(".", ""));
                            etHigherUom.setSelection(etHigherUom.getText().length());
                            return;
                        }
                    }

                    int batchcount = StockBatchTableAdapter.getBatchCount(ItemId, "Y");

                    if (etHigherUom.getText().toString().equals("")) {

                    }
                    else {
//                        if (weighingItem.equals("Y")) {
//                            double pieceVal = 0, caseValVs = 0;
//                            double x = Double.parseDouble(totalPiece);
//                            double y = Double.parseDouble(totalPieceFOC);
//                            double Qty = 0;
//                            double xType = 0;
//                            if (x > y) {
//                                Qty = Double.parseDouble(totalPieceFOC);
//                                xType = 1;
//                            } else {
//                                Qty = Double.parseDouble(totalPiece);
//                                xType = 0;
//                            }
//                            if (!etLowerUom.getText().toString().equals("")) {
//                                pieceVal = Double.parseDouble(etLowerUom.getText().toString());
//
//                            }
//
//                            caseValVs = (Qty) - pieceVal * (Integer.parseInt(lowerUpc));
//                            if (((Double.parseDouble(etHigherUom.getText().toString().trim()) * Integer.parseInt(higherUpc)) <= caseValVs)) {
//
//                            } else {
//                                etHigherUom.setText("0");
//
//                                //customToastCall("Entered qty is greater than Van Stock!..", false, 0);
//                                //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                                if (xType == 0) {
//                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                                            getResources().getString(R.string.ok), "", "", "");
//                                } else
//                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
//                                            getResources().getString(R.string.ok), "", "", "");
//
//
//                            }
//                        }
                        if (weighingItem.equals("Y")) {

                            String input = etHigherUom.getText().toString().trim();

                            // ✅ Allow ".", "0.", "5."
                            if (input.isEmpty() || input.equals(".") || input.endsWith(".")) {
                                return;
                            }

                            double pieceVal = 0;
                            double caseValVs;
                            double higherQty;

                            try {
                                higherQty = safeParseDouble(input);
                            } catch (Exception e) {
                                return;
                            }

                            double x = safeParseDouble(totalPiece);
                            double y = safeParseDouble(totalPieceFOC);

                            double Qty;
                            int xType;
                            if (x > y) {
                                Qty = y;
                                xType = 1;
                            } else {
                                Qty = x;
                                xType = 0;
                            }

                            if (!etLowerUom.getText().toString().isEmpty()) {
                                try {
                                    pieceVal = safeParseDouble(etLowerUom.getText().toString());
                                } catch (Exception ignored) {}
                            }

                            caseValVs = Qty - (pieceVal * Integer.parseInt(lowerUpc));

                            if ((higherQty * Integer.parseInt(higherUpc)) > caseValVs) {

                                etHigherUom.setText("0");

                                showAlertDialog(
                                        getResources().getString(R.string.alert),
                                        xType == 0
                                                ? getResources().getString(R.string.entered_qty_is_greater_than_vanstock)
                                                : getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                        getResources().getString(R.string.ok),
                                        "", "", ""
                                );
                            }
                        }

                        else {

                            int pieceVal = 0, caseValVs = 0;
                            int x = Integer.parseInt(totalPiece);
                            int y = Integer.parseInt(totalPieceFOC);
                            int Qty = 0;
                            int xType = 0;
                            if (x > y) {
                                Qty = Integer.parseInt(totalPieceFOC);
                                xType = 1;
                            } else {
                                Qty = Integer.parseInt(totalPiece);
                                xType = 0;
                            }
                            if (!etLowerUom.getText().toString().equals("")) {
                                pieceVal = Integer.parseInt(etLowerUom.getText().toString());

                            }

                            caseValVs = (Qty) - pieceVal * (Integer.parseInt(lowerUpc));
                            if (((Integer.parseInt(etHigherUom.getText().toString().trim()) * Integer.parseInt(higherUpc)) <= caseValVs)) {

                            } else {
                                etHigherUom.setText("0");

                                //customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                                //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                if (xType == 0) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                            getResources().getString(R.string.ok), "", "", "");
                                } else
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                            getResources().getString(R.string.ok), "", "", "");


                            }
                        }

                        if (LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                            allocateBatchForTyping(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                    }
//                else if (!etLowerUom.getText().toString().equals("") && Integer.parseInt(etLowerUom.getText().toString()) > 0) {
//                    int pieceVal = Integer.parseInt(etLowerUom.getText().toString());
//                    int caseValVs = Integer.parseInt(totalPiece) - pieceVal * (Integer.parseInt(lowerUpc));
//                    if(((Integer.parseInt(String.valueOf(etHigherUom.getText().toString())) * Integer.parseInt(higherUpc)) <= caseValVs))
//                    {
//
//                    }
//                    else {
//                        showAlertDialog(getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
//                                getResources().getString(R.string.ok),"", "","");
//                        //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                        etHigherUom.setText("");
//                        etHigherUom.setSelection(etHigherUom.getText().length());
//                    }
//
//
//                }
//                else if(((Integer.parseInt(String.valueOf(etHigherUom.getText().toString())) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece)))
//                {
//                }
//                else if(((Integer.parseInt(String.valueOf(etHigherUom.getText().toString())) * Integer.parseInt(higherUpc)) > Integer.parseInt(totalPiece)))
//                {
//                    showAlertDialog(getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
//                            getResources().getString(R.string.ok),"", "","");
//                    //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//
//                    etHigherUom.setText("");
//                    etHigherUom.setSelection(etHigherUom.getText().length());
//
//                }
//                else {
//
//                }
                    updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                    if (weighingItem.equals("Y"))
                        updateBalanceDb();
                    else
                        updateBalance();
                }
            });

            etLowerUom.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    if (!etLowerUom.isFocused()) return;   // <---- IMPORTANT

                    int batchcount = StockBatchTableAdapter.getBatchCount(ItemId, "Y");

                    if (etLowerUom.getText().toString().equals("")) {
                    }
                    else {
                        int pieceVal = 0, caseValVs = 0;
                        int x = Integer.parseInt(totalPiece);
                        int y = Integer.parseInt(totalPieceFOC);
                        int Qty = 0;
                        int xType = 0;
                        if (x > y) {
                            Qty = Integer.parseInt(totalPieceFOC);
                            xType = 1;
                        } else {
                            Qty = Integer.parseInt(totalPiece);
                            xType = 0;
                        }
                        if (!etHigherUom.getText().toString().equals("")) {
                            pieceVal = Integer.parseInt(etHigherUom.getText().toString());

                        }

                        caseValVs = (Qty) - pieceVal * (Integer.parseInt(higherUpc));
                        if (((Integer.parseInt(etLowerUom.getText().toString().trim()) * Integer.parseInt(lowerUpc)) <= caseValVs)) {

                        } else {
                            etLowerUom.setText("0");

                            //customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                            //  Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                            if (xType == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                        getResources().getString(R.string.ok), "", "", "");
                            } else
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                        getResources().getString(R.string.ok), "", "", "");


                        }

                        if (LoginSharedPref.getRotBatchautoallocation().equals("M") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount == 1))
                            allocateBatchForTyping(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                    }
//                else if (!etHigherUom.getText().toString().equals("") && Integer.parseInt(etHigherUom.getText().toString()) > 0) {
//                    int VsPieceVal = Integer.parseInt(totalPiece) - (Integer.parseInt(etHigherUom.getText().toString()) * Integer.parseInt(higherUpc));
//                    if(((Integer.parseInt(String.valueOf(etLowerUom.getText().toString())) * Integer.parseInt(lowerUpc)) <= VsPieceVal)){
//
//
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
//                                getResources().getString(R.string.ok),"", "","");
//                        //    Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//                        etLowerUom.setText("");
//                        etLowerUom.setSelection(etLowerUom.getText().length());
//
//                    }
//                }
//                else if ((((Integer.parseInt(etLowerUom.getText().toString())) * Integer.parseInt(lowerUpc)) < Integer.parseInt(totalPiece)))
//                {
//
//
//                }
//                else if ((Integer.parseInt(etLowerUom.getText().toString()) * Integer.parseInt(lowerUpc)) > Integer.parseInt(totalPiece))
//                {
//                    showAlertDialog(getResources().getString(R.string.alert), "Entered qty is greater than Van Stock!..",
//                            getResources().getString(R.string.ok),"", "","");
//                    // Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
//
//                    etLowerUom.setText("");
//                    etLowerUom.setSelection(etLowerUom.getText().length());
//                }
//                else
//                {
//
//                }
                    updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                    if (weighingItem.equals("Y"))
                        updateBalanceDb();
                    else
                        updateBalance();

                }
            });
            spHigherUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    int flag = 0;
                    if (!hUomFlag) {
                        hUomFlag = true;
                        etHigherUom.setText(sysHQty);
                        flag = 1;
                    }
                    if (flag == 0) {
                        sysHQty = "0";
                        sysLQty = "0";

                        etHigherUom.setText(sysHQty);
                        etLowerUom.setText(sysLQty);

                    }

                    //lowerUom
                    int pos = getLUomList();
                    if (spLUomList.size() == 0) {

                        etLowerUom.setText("");
                        disableView(rlLowerUom);
                    } else {
                        enableView(rlLowerUom);
                    }
                    for (int i = 0; i < uomList.size(); i++) {
                        if (sysLUom.equals(uomList.get(i).getUomID())) {
                            pos = i;
                        }
                    }
                    spLUomAdapter = new SpinnerAdapterUOM(getApplicationContext(), spLUomList);
                    spLowerUom.setAdapter(spLUomAdapter);
                    if (pos != -1) {
                        spLowerUom.setSelection(pos);
                    }
                    hPrice = safeParseDouble(spHUomList.get(spHigherUom.getSelectedItemPosition()).getPrice());

                    higherUpc = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc();
//                csHuomHigherPercent = hPrice + ((hPrice * Double.parseDouble(hLimit)) / 100.00);
//                csHuomLowerPercent = hPrice - ((hPrice * Double.parseDouble(lLimit)) / 100.00);
//                tvHUomPriceRange.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHuomLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHuomHigherPercent)));
                    sysHUom = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();


                    updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());


                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            spLowerUom.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    isLowerUomSpinnerTouched = true;
                    return false; // Return false so the normal click event continues
                }
            });
            spLowerUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    if (!isLowerUomSpinnerTouched) {
                        return;
                    }
//                    int flag = 0;
//                    if (!lUomFlag) {
//                        lUomFlag = true;
//                        etLowerUom.setText(sysLQty);
//                        flag = 1;
//
//                    } else {
//                        flag = 0;
//                    }
//                    if (flag == 0) {
//                        sysHQty = "0";
//                        sysLQty = "0";
//
//                        etHigherUom.setText(sysHQty);
//                        etLowerUom.setText(sysLQty);
//                    }
                    // 1. Get the ID of the UOM the user just selected
                    String selectedUomId = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();
                    // 2. Compare it with the valid UOM currently in memory (sysLuomId)
                    if (selectedUomId.equals(sysLuomId)) {
                        // User selected the SAME UOM that was already active/default.
                        // Restore/Keep the quantity.
                        etHigherUom.setText(sysHQty);
                        etLowerUom.setText(sysLQty);
                    } else {
                        // User selected a DIFFERENT UOM.
                        // Current quantities are invalid for this new UOM. Reset to 0.
                        sysHQty = "0";
                        sysLQty = "0";

                        etHigherUom.setText(sysHQty);
                        etLowerUom.setText(sysLQty);
                    }
                    double lPrice = safeParseDouble(spLUomList.get(spLowerUom.getSelectedItemPosition()).getPrice());
                    //   tvLSellingPrice.setText(String.valueOf(lPrice));
                    lowerUpc = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc();
//                csLuomHigherPercent = lPrice + ((lPrice * Double.parseDouble(hLimit)) / 100.00);
//                csLuomLowerPercent = lPrice - ((lPrice * Double.parseDouble(lLimit)) / 100.00);
//                tvLUomPriceRange.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLuomLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLuomHigherPercent)));
                    //  priceCalculation();
                    sysLuomId = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();


                    updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());


                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }


    private void disableView(ViewGroup layout) {
        layout.setAlpha(0.7f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(false);
            child.setClickable(false);
            if (child instanceof ViewGroup)
                disableView((ViewGroup) child);
        }
    }

    private void enableView(ViewGroup layout) {
        layout.setAlpha(1f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(true);
            child.setClickable(true);
            if (child instanceof ViewGroup)
                enableView((ViewGroup) child);
        }
    }

    public int getLUomList() {
        int pos = -1;
        spLUomList.clear();
        try {

            int HUpc = Integer.valueOf(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc());
            for (int i = 0; i < uomList.size(); i++) {
                if (Integer.parseInt(uomList.get(i).getUpc()) <= HUpc) {
                    if (spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID().equals(uomList.get(i).getUomID())) {

                    } else {
                        spLUomList.add(uomList.get(i));
                    }
                }
            }

            for (int i = 0; i < spLUomList.size(); i++) {
                if (spLUomList.get(i).getUomID().equals(sysLuomId)) {
                    pos = i;
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        return pos;
    }

    public Boolean getTotalBatchQty(String uomUpc) {
        int totalQty = 0;
        double totalQtyDb = 0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {
                if (weighingItem.equals("Y")) {
                    totalQtyDb = totalQtyDb + safeParseDouble(batch_list.get(i).getLiQty());
                } else {
                    totalQty = totalQty + Integer.parseInt(batch_list.get(i).getLiQty());
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        if(weighingItem.equals("Y")) {
            if (totalQtyDb % Integer.parseInt(uomUpc) == 0) {
                return true;
            } else {
                return false;
            }
        }else{
            if (totalQty % Integer.parseInt(uomUpc) == 0) {
                return true;
            } else {
                return false;
            }
        }

    }
    public Boolean getTotalCount() {
        int totalQty = 0;
        double totalQtyDb = 0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {
                if (weighingItem.equals("Y")) {
                    totalQtyDb = totalQtyDb + safeParseDouble(batch_list.get(i).getLiQty());
                } else {
                    totalQty = totalQty + Integer.parseInt(batch_list.get(i).getLiQty());
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        if(weighingItem.equals("Y")) {
            if (totalQtyDb == totalCountDB) {
                return true;
            } else {
                return false;
            }
        }else{
            if (totalQty == totalCount) {
                return true;
            } else {
                return false;
            }
        }

    }


    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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
            if (!((batch_list.get(i).getAdjQty().equals("0.000")) || (batch_list.get(i).getAdjQty().equals("0")))) {
                return true;
            }
        }
        return false;
    }


//    private void getItemData() {
//
////        try {
//        batch_list.clear();
//        ArrayList<BatchArrayList> model = SalesBatchTableAdapter.getAllBatchData(ItemId,"Y");
//        if(model.size()>0) {
//            for (int i = 0; i < model.size(); i++) {
//                BatchArrayList data = new BatchArrayList();
//                data.setBatch_Code(model.get(i).getBatch_Code());
//                data.setBatch_Date(model.get(i).getBatch_Date());
//                data.setBatchUomId(model.get(i).getBatch_Uom());
//                data.setDspSerialId(model.get(i).getDspSerialId());
//                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
//                if (model.get(i).getBatch_Uom().equals("")) {
//                    data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
//                } else {
//                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
//                }
//                data.setSysQty(model.get(i).getSysQty());
//                data.setAdjQty("0");
//                if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && ( String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
//                    data.setLiQty("0");
//                else
//                    data.setLiQty(model.get(i).getLiQty());
//                data.setLiQty(model.get(i).getLiQty());
//                data.setTransType(model.get(i).getTransType());
//                if (!model.get(i).getSysQty().equals("0"))
//                batch_list.add(data); //saving data into arraylist
//            }
//            deliveryEditAdapter.notifyDataSetChanged();
//        }
//        else {
//            ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(ItemId,"Y");
//            for (int j = 0; j < modelBatch.size(); j++) {
//                BatchArrayList data = new BatchArrayList();
//                data.setBatch_Code(modelBatch.get(j).getBatch_Code());
//                data.setBatch_Date(modelBatch.get(j).getBatch_Date());
//                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
//                if (modelBatch.get(j).getBatch_Uom().equals("")) {
//                    data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
//                } else {
//                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(modelBatch.get(j).getBatch_Uom()));
//                }
//                data.setBatchUomId(modelBatch.get(j).getBatch_Uom());
//                data.setSysQty(modelBatch.get(j).getLiQty());
//                data.setAdjQty("0");
//                data.setLiQty("0");
//                data.setDspSerialId(modelBatch.get(j).getDspSerialId());
//                data.setDspDetailId(modelBatch.get(j).getDspDetailId());
//                data.setItemId(ItemId);
//                data.setTransType("FC");
//                data.setSpec("Y");
//                if (!modelBatch.get(j).getLiQty().equals("0"))
//                batch_list.add(data); //saving data into arraylist
//
//            }
//            SalesBatchTableAdapter.insertAllBatchData(batch_list);
//            deliveryEditAdapter.notifyDataSetChanged();
//        }
//        //tvHigherSysQtyUom.setText();
//
//
////        if (weighingItem.equals("Y")) {
////            updateTotalDecimal();
////        } else {
//            updateTotal();
////        }
////        }
////        catch (Exception e){
////            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
////        }
//
//
//    }

    private void getItemData() {
        try {
        batch_list.clear();
        ArrayList<BatchArrayList> model = TemporarySalesBatchTableAdapter.getAllBatchDataFC(ItemId,"Y");
        if(model.size()>0) {
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setDspSerialId(model.get(i).getDspSerialId());
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
                if (model.get(i).getBatch_Uom().equals("")) {
                    data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
                } else {
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                }
                if(weighingItem.equals("Y")){
                    double liQtySL = safeParseDouble(SalesBatchTableAdapter.getLiQty(model.get(i).getBatch_Code(), ItemId, model.get(i).getDspSerialId(),"SL"));
                    double liQtyFG = safeParseDouble(FreeGoodTempBatchAdapter.getLiQty(model.get(i).getBatch_Code(), ItemId, model.get(i).getDspSerialId()));
                    double SysQty = safeParseDouble(StockBatchTableAdapter.getBatchQtyForSales(ItemId,model.get(i).getBatch_Code(), model.get(i).getDspSerialId()));
                    double totalSaleQty = liQtySL + liQtyFG;
                    double stockQty = SysQty - totalSaleQty;
                    data.setSysQty(String.valueOf(stockQty));
                    data.setAdjQty("0");
                    if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && ( String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
                        data.setLiQty("0");
                    else
                        data.setLiQty(model.get(i).getLiQty());
                    data.setLiQty(model.get(i).getLiQty());
                    data.setTransType(model.get(i).getTransType());
                    if (!String.valueOf(stockQty).equals("0"))
                        batch_list.add(data); //saving data into arraylist
                }else{
                    int liQtySL = Integer.parseInt(SalesBatchTableAdapter.getLiQty(model.get(i).getBatch_Code(), ItemId, model.get(i).getDspSerialId(),"SL"));
                    int liQtyFG = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQty(model.get(i).getBatch_Code(), ItemId, model.get(i).getDspSerialId()));
                    int SysQty = Integer.parseInt(StockBatchTableAdapter.getBatchQtyForSales(ItemId,model.get(i).getBatch_Code(), model.get(i).getDspSerialId()));
                    int totalSaleQty = liQtySL + liQtyFG;
                    int stockQty = SysQty - totalSaleQty;
                    data.setSysQty(String.valueOf(stockQty));
                    data.setAdjQty("0");
                    if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && ( String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
                        data.setLiQty("0");
                    else
                        data.setLiQty(model.get(i).getLiQty());
                    data.setLiQty(model.get(i).getLiQty());
                    data.setTransType(model.get(i).getTransType());
                    if (!String.valueOf(stockQty).equals("0"))
                        batch_list.add(data); //saving data into arraylist
                }
            }
            deliveryEditAdapter.notifyDataSetChanged();
        }
        else {
            ArrayList<BatchArrayList> modelBatch = StockBatchTableAdapter.getAllBatchDataForSales(ItemId,"Y");
            for (int j = 0; j < modelBatch.size(); j++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(modelBatch.get(j).getBatch_Code());
                data.setBatch_Date(modelBatch.get(j).getBatch_Date());
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
                if (modelBatch.get(j).getBatch_Uom().equals("")) {
                    data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
                } else {
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(modelBatch.get(j).getBatch_Uom()));
                }
                data.setBatchUomId(modelBatch.get(j).getBatch_Uom());
                if(weighingItem.equals("Y")){
                    double liQtySL = safeParseDouble(SalesBatchTableAdapter.getLiQty(modelBatch.get(j).getBatch_Code(), ItemId, modelBatch.get(j).getDspSerialId(),"SL"));
                    double liQtyFG = safeParseDouble(FreeGoodTempBatchAdapter.getLiQty(modelBatch.get(j).getBatch_Code(), ItemId, modelBatch.get(j).getDspSerialId()));
                    double stkSysQty = safeParseDouble(modelBatch.get(j).getLiQty());
                    double totalSaleQty = liQtySL + liQtyFG;
                    double stockQty = stkSysQty - totalSaleQty;
                    if(totalSaleQty > 0)
                        data.setSysQty(String.valueOf(stockQty));
                    else
                        data.setSysQty(modelBatch.get(j).getLiQty());
                    data.setAdjQty("0");
                    data.setLiQty("0");
                    data.setDspSerialId(modelBatch.get(j).getDspSerialId());
                    data.setDspDetailId(modelBatch.get(j).getDspDetailId());
                    data.setItemId(ItemId);
                    data.setTransType("FC");
                    data.setSpec("Y");
                }else{
                    int liQtySL = Integer.parseInt(SalesBatchTableAdapter.getLiQty(modelBatch.get(j).getBatch_Code(), ItemId, modelBatch.get(j).getDspSerialId(),"SL"));
                    int liQtyFG = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQty(modelBatch.get(j).getBatch_Code(), ItemId, modelBatch.get(j).getDspSerialId()));
                    int stkSysQty = Integer.parseInt(modelBatch.get(j).getLiQty());
                    int totalSaleQty = liQtySL + liQtyFG;
                    int stockQty = stkSysQty - totalSaleQty;
                    if(totalSaleQty > 0)
                        data.setSysQty(String.valueOf(stockQty));
                    else
                        data.setSysQty(modelBatch.get(j).getLiQty());
                    data.setAdjQty("0");
                    data.setLiQty("0");
                    data.setDspSerialId(modelBatch.get(j).getDspSerialId());
                    data.setDspDetailId(modelBatch.get(j).getDspDetailId());
                    data.setItemId(ItemId);
                    data.setTransType("FC");
                    data.setSpec("Y");
                }

                batch_list.add(data); //saving data into arraylist

            }
            TemporarySalesBatchTableAdapter.insertAllBatchDataSl(batch_list);
            deliveryEditAdapter.notifyDataSetChanged();
        }
        if(weighingItem.equals("Y"))
            updateTotalDecimal();
        else
            updateTotal();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }

    private void initItemsRecylerView(double totalQty) {
        try {
            double hQty, lQty;
            if (etHigherUom.getText().toString().equals("")) {
                hQty = 0;
            } else {
                hQty = safeParseDouble(etHigherUom.getText().toString());
            }
            if (etLowerUom.getText().toString().equals("")) {
                lQty = 0;
            } else {
                lQty = safeParseDouble(etLowerUom.getText().toString());
            }
            if (hQty > 0 || lQty > 0) {
                qtyAddedStatus = "Y";
            } else {
                qtyAddedStatus = "N";
                TemporarySalesBatchTableAdapter.deleteDetail();
            }
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            deliveryEditAdapter = new FreeGoodBatchAdapter(this, batch_list, weighingItem, isPage, qtyAddedStatus, totalQty, ItemId);
            rvItems.setAdapter(deliveryEditAdapter);

            getItemData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
    public void updateBalance(){
        try {
            int total = 0;
            int adjTotal = 0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Integer.parseInt(batch_list.get(i).getLiQty());
                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
                batch_list.get(i).getLiQty();

                balancecount = totalCount - total;
                addedcount = total;
            }
            tvBalaceQtyToAdd.setText(getResources().getString(R.string.balnce_qty_to_added) + " " + String.valueOf(balancecount));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    @Override
    public void updateBalanceDb(){
        try {
            double total = 0;
            double adjTotal = 0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + safeParseDouble(batch_list.get(i).getLiQty());
                adjTotal = adjTotal + safeParseDouble(batch_list.get(i).getAdjQty());
                batch_list.get(i).getLiQty();

                balanceCountdb = totalCountDB - total;
                addedcountdb = total;
            }
            tvBalaceQtyToAdd.setText(getResources().getString(R.string.balnce_qty_to_added) + " " + String.valueOf(balanceCountdb));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }


    @Override
    public void updateTotal() {
//        try {
        // sp_Reason.setSelection(0);
//        String upc = "";
//        String uomName = "";
//        int total = 0;
//        int adjTotal = 0;
//        int picQtyAdj = 0,picLowerAdj=0;
//        int picQty = 0,picLowerQty=0;
//
//        for (int i = 0; i < batch_list.size(); i++) {
//            total = total + Integer.parseInt(batch_list.get(i).getLiQty());
//            adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
//            batch_list.get(i).getLiQty();
//        }
//        tvHigherDelQty.setText(String.valueOf(total));
//
//        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
//        //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
//        uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
//        if (sysHUom.equals(uomId)) {
//            higheruomqty = total;
//            HigherUOMname = uomName;
//            HigherUOMnameId = uomId;
//
//            hloweruomqty = 0;
//            LowerUOMname = "";
//            LowerUOMnameId = "";
//
//            Adjhigheruomqty = adjTotal;
//            AdjHigherUOMname = uomName;
//            AdjHigherUOMnameId = uomId;
//
//            Adjhloweruomqty = 0;
//            AdjLowerUOMname = "";
//            AdjLowerUOMnameId = "";
//        } else {
//            int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
//            picQty = total / uomUpc;
//            picLowerQty = total % uomUpc;
//            picQtyAdj = adjTotal / uomUpc;
//            picLowerAdj = adjTotal % uomUpc;
//            higheruomqty = picQty;
//            HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(sysHUom);;
//            HigherUOMnameId = sysHUom;
//            hloweruomqty = picLowerQty;
//            LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(sysLuomId);
//            LowerUOMnameId = sysLuomId;
//            Adjhigheruomqty = picQtyAdj;
//            AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(sysHUom);;;
//            AdjHigherUOMnameId = sysHUom;
//
//            Adjhloweruomqty = picLowerAdj;
//            AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(sysLuomId);;;
//            AdjLowerUOMnameId =sysLuomId;
//            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));
//
//
//            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total));
//            higheruomqty = Integer.parseInt(returnArrayH[1]);
//            HigherUOMnameId = (returnArrayH[0]);
//            HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);
//
//            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//             hloweruomqty = Integer.parseInt(returnArrayL[1]);
//            LowerUOMnameId = (returnArrayL[0]);
//            LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);
//
//            String[] returnArrayHadj = getQtyDistribution(uomList, String.valueOf(adjTotal));
//            Adjhigheruomqty= Integer.parseInt(returnArrayHadj[1]);
//            AdjHigherUOMnameId = (returnArrayHadj[0]);
//            AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHadj[0]);
//
//
//
//            String[] returnArrayLadj = getLQtyDistribution(uomList, returnArrayHadj[2]);
//            Adjhloweruomqty = Integer.parseInt(returnArrayLadj[1]);
//            AdjLowerUOMnameId = (returnArrayLadj[0]);
//            AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLadj[0]);
//
//
//        }
//        if (higheruomqty==0){
//            tvHDelUom.setVisibility(View.GONE);
//            tvHigherDelQty.setVisibility(View.GONE);
//        }
//        else{
//        tvHDelUom.setVisibility(View.VISIBLE);
//        tvHigherDelQty.setVisibility(View.VISIBLE);
//        tvHDelUom.setText(HigherUOMname + " : ");
//        tvHigherDelQty.setText(String.valueOf(higheruomqty));
//        }
//        if (hloweruomqty == 0) {
//            tvLDelUom.setVisibility(View.GONE);
//            tvLDelUomVal.setVisibility(View.GONE);
//        } else {
//            tvLDelUom.setVisibility(View.VISIBLE);
//            tvLDelUomVal.setVisibility(View.VISIBLE);
//            tvLDelUom.setText(LowerUOMname + " : ");
//            tvLDelUomVal.setText(String.valueOf(hloweruomqty));
//        }
//
//        if (!isDataChangeInAddNew()) {
//            sp_Reason.setEnabled(false);
//            sp_Reason.setAlpha(0.5f);
//        } else {
//            sp_Reason.setEnabled(true);
//            sp_Reason.setAlpha(1.0f);
//        }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

    }

    @Override
    public void updateTotalDecimal() {
//        try {
//        String upc = "";
//        String uomName = "";
//        double total = 0;
//        double adjTotal = 0;
//        double picQtyAdj = 0,picLowerAdj=0;
//        double picQty = 0,picLowerQty=0;
//
//        for (int i = 0; i < batch_list.size(); i++) {
//            total = total + Double.parseDouble(batch_list.get(i).getLiQty());
//            adjTotal = adjTotal + Double.parseDouble(batch_list.get(i).getAdjQty());
//            batch_list.get(i).getLiQty();
//        }
//        tvHigherDelQty.setText(String.valueOf(total));
//
//        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
//        //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
//        uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
//        if (sysHUom.equals(uomId)) {
//            higheruomqtyDb = total;
//            HigherUOMname = uomName;
//            HigherUOMnameId = uomId;
//
////            higheruomqtyDb = 0;
//            LowerUOMname = "";
//            LowerUOMnameId = "";
//
//            AdjhigheruomqtyDb = adjTotal;
//            AdjHigherUOMname = uomName;
//            AdjHigherUOMnameId = uomId;
//
////            AdjhigheruomqtyDb = 0;
//            AdjLowerUOMname = "";
//            AdjLowerUOMnameId = "";
//        } else {
//            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));
//
//
//            String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(total));
//            higheruomqtyDb = Double.parseDouble(returnArrayH[1]);
//            HigherUOMnameId = (returnArrayH[0]);
//            HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);
//
//            String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
//            hloweruomqtyDb = Double.parseDouble(returnArrayL[1]);
//            LowerUOMnameId = (returnArrayL[0]);
//            LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);
//
//            String[] returnArrayHadj = getQtyDistributionDb(uomList, String.valueOf(adjTotal));
//            AdjhigheruomqtyDb= Double.parseDouble(returnArrayHadj[1]);
//            AdjHigherUOMnameId = (returnArrayHadj[0]);
//            AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHadj[0]);
//
//
//
//            String[] returnArrayLadj = getLQtyDistributionDb(uomList, returnArrayHadj[2]);
//            AdjhloweruomqtyDb = Double.parseDouble(returnArrayLadj[1]);
//            AdjLowerUOMnameId = (returnArrayLadj[0]);
//            AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLadj[0]);
//
//
//        }
//        if (higheruomqtyDb==0){
//            tvHDelUom.setVisibility(View.GONE);
//            tvHigherDelQty.setVisibility(View.GONE);
//        }
//        else{
//            tvHDelUom.setVisibility(View.VISIBLE);
//            tvHigherDelQty.setVisibility(View.VISIBLE);
//            tvHDelUom.setText(HigherUOMname + " : ");
//            tvHigherDelQty.setText(String.valueOf(higheruomqtyDb));
//        }
//        if (hloweruomqtyDb == 0) {
//            tvLDelUom.setVisibility(View.GONE);
//            tvLDelUomVal.setVisibility(View.GONE);
//        } else {
//            tvLDelUom.setVisibility(View.VISIBLE);
//            tvLDelUomVal.setVisibility(View.VISIBLE);
//            tvLDelUom.setText(LowerUOMname + " : ");
//            tvLDelUomVal.setText(String.valueOf(hloweruomqtyDb));
//        }
//
//        if (!isDataChangeInAddNew()) {
//            sp_Reason.setEnabled(false);
//            sp_Reason.setAlpha(0.5f);
//        } else {
//            sp_Reason.setEnabled(true);
//            sp_Reason.setAlpha(1.0f);
//        }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }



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
    private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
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

    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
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
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Complete")) {
//            for (int i=0;i<batch_list.size();i++){
//                LoadInBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(),batch_list.get(i).getAdjQty(),batch_list.get(i).getLiQty());
//
//            }
//
//            Intent intent = new Intent();
//            intent.putExtra("Huom", HigherUOMname);
//            intent.putExtra("HuomVal",higheruomqty);
//            intent.putExtra("Luom" , LowerUOMname);
//            intent.putExtra("LuomVal", hloweruomqty);
//            intent.putExtra("AdjHuom", AdjHigherUOMname);
//            intent.putExtra("AdjHuomVal",Adjhigheruomqty);
//            intent.putExtra("AdjLuom" , AdjLowerUOMname);
//            intent.putExtra("AdjLuomVal", Adjhloweruomqty);
//            intent.putExtra("Index", 4);
//            setResult(RESULT_OK, intent);
//
//            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
//    private void getItemData() {
//
//
//        ArrayList<BatchArrayList> model = DeliveryBatchTableAdapter.getAllBatchData(ItemId,dspId);
//        for(int i=0;i< model.size();i++)
//        {
//            DeliveryEditArrayList data = new DeliveryEditArrayList();
//            data.setBatch_Code(model.get(i).getBatch_Code());
//            data.setBatch_Date(model.get(i).getBatch_Date());
//            data.setBatchUomId(model.get(i).getBatch_Uom());
//            data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
//            data.setSysQty(model.get(i).getSysQty());
//            data.setAdjQty(model.get(i).getAdjQty());
//            data.setLiQty(model.get(i).getLiQty());
//            batch_list.add(data); //saving data into arraylist
//        }
//        deliveryEditAdapter.notifyDataSetChanged(); //notify to the adapater
//
//    }
    private double safeParseDouble(String value) {
        if (value == null || value.trim().isEmpty() || value.equals(".")) {
            return 0.0;
        }
        return Double.parseDouble(value);
    }

}