package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.restrictedbatch;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchTotalInvoice;
import com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch.ReturnBatchListener;
import com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch.SelectExpDateFragmentReturnQty;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

public class RestrictedReturnBatchNewActivity extends AppCompatActivity implements ReturnBatchListener, BatchTotalInvoice, CustomAlertDialogOld.OnAlertButtonClickListeners{

    View inventView;
    RelativeLayout rl1, rlBatchWise,rlLowerUom,rlHigherUom;
    ImageView ivBack, ivSearch, ivClear, ivFilter;
    EditText etCaseQty,etPieceQty;
    TextView tvTitle, tvDelQty, tvNodata, tvSelectReason, BatchCode, BatchName, tvType, tvItemCode, tvItemName, tvSpec, tvReqHQTy, tvReqLQty, tvReqHUom, tvReqLUom, tvTotalHUom, tvTotalHQty, tvTotalLUom, tvTotalLQty, tvTotalReqQty;
    TextView  tvTotalCaseQty , tvTotalPieceQty , tvTotalCount ,tvhigheruom, tvloweruom;
    ImageView rlHigherPlusIv,rlHigherMinusIv;
    ImageView rlLowerPlusIv,rlLowerMinusIv;
    private ArrayList<BatchArrayListInvoice> batch_list = new ArrayList<>();
    private RestrictedReturnBatchNewAdapter loadInBatchAdapter;
    String itemCode, ItemName,weighingItem, delNoteId,prn_trn_Id, retType, delNumber, Disc, caseElgQty, pieceElgQty, prmId, lowerReturnPrice, spec, imageAsBase64, reqHuomUPC, reqLuomUpc, payment_type, higherReturnPrice, imagePath, page, PageName, reqHQty, reqLQty, reasonName, reqHUom, reqLuomName, itemId, weighing_item, reqHUomName, index, reqLuomId, requestId ,flag, Hqty, Lqty;
    private Spinner spReason;
    CardView cvSelectReason;
    private ArrayList<SpinnerDataModel> spinnerReason;
    SpinnerAdapter spinnerReasonAdapter;
    LinearLayout ll_excessQty;
    String HigherUOMname = " ", HigherUOMnameId = "", sysLUom, sysLQty, approvalStatus, invoiceId;
    String LowerUOMname = " ", LowerUOMnameId = " ";
    int higheruomqty;
    int hloweruomqty;
    int totalReqQty = 0;
    int totalCount1=0;
    double totalReqQtyDb = 0;

    double higheruomqtyDb = 0;
    double hloweruomqtyDb = 0;
    String AdjHigherUOMname = " ", AdjHigherUOMnameId = " ", dspId, customer_id, requestNumber, isPage, reasonId = "";
    String AdjLowerUOMname = " ", AdjLowerUOMnameId = " ";
    int Adjhigheruomqty;
    int Adjhloweruomqty;
    double AdjhigheruomqtyDb;
    double AdjhloweruomqtyDb;
    String hUomVal = "";
    String hUomValAdj = "";
    int totalPicQty = 0;
    double totalPicQtyDb = 0;

    RecyclerView rvItems;
    Button btDone;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try{
            ReturnBatchDataTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            RestrictedReturnBatchDataTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            TempRestrictedReturnBatchTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            setContentView(R.layout.activity_restricted_return_batch_new);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView(0);
            getBatchData();
            setSpinnerReason();
            if(weighingItem.equals("N"))
                updateTotal();
            else
                updateTotalDb();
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
    protected void onResume() {
        super.onResume();
    }

    private void getBatchData() {
        try{
//        if (page.equals("returnAdapter")) {
        getItemDataConfirm();
//        } else {
//            getItemData();
//        }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemName")) {
            ItemName = getIntent().getStringExtra("ItemName");
            itemCode = getIntent().getStringExtra("ItemCode");
            spec = getIntent().getStringExtra("spec");
            reqHUom = getIntent().getStringExtra("reqHuom");
            reqLuomName = getIntent().getStringExtra("reqLuomName");
            reqLuomId = getIntent().getStringExtra("reqLuomId");
            reqHQty = getIntent().getStringExtra("reqHQty");
            reqLQty = getIntent().getStringExtra("reqLQty");
            itemId = getIntent().getStringExtra("ItemId");
            weighing_item = getIntent().getStringExtra("weighing_item");
            reqHUomName = getIntent().getStringExtra("reqHuomName");
            index = getIntent().getStringExtra("index");
            customer_id = getIntent().getStringExtra("customer_id");
            requestNumber = getIntent().getStringExtra("requestNumber");
            invoiceId = getIntent().getStringExtra("invoiceId");
            isPage = getIntent().getStringExtra("isPage");
            reasonId = getIntent().getStringExtra("reasonId");
            requestId = getIntent().getStringExtra("requestId");
            imageAsBase64 = getIntent().getStringExtra("imageAsBase64");
            reqHuomUPC = getIntent().getStringExtra("reqHuomUPC");
            reqLuomUpc = getIntent().getStringExtra("reqLuomUpc");
            payment_type = getIntent().getStringExtra("payment_type");
            higherReturnPrice = getIntent().getStringExtra("higherReturnPrice");
            imagePath = getIntent().getStringExtra("imageFilePath");
            page = getIntent().getStringExtra("page");
            PageName = getIntent().getStringExtra("PageName");
            reasonName = getIntent().getStringExtra("reasonName");
            lowerReturnPrice = getIntent().getStringExtra("lowerReturnPrice");
            delNumber = getIntent().getStringExtra("delNumber");
            lowerReturnPrice = getIntent().getStringExtra("lowerReturnPrice");
            caseElgQty = getIntent().getStringExtra("caseElgQty");
            pieceElgQty = getIntent().getStringExtra("pieceElgQty");
            prmId = getIntent().getStringExtra("prmId");
            Disc = getIntent().getStringExtra("Disc");
            delNoteId = getIntent().getStringExtra("delNoteId");
            retType = getIntent().getStringExtra("retType");
            prn_trn_Id = getIntent().getStringExtra("prn_trn_Id");
            weighingItem = getIntent().getStringExtra("weighingItem");
            flag = getIntent().getStringExtra("flag");
            Hqty = getIntent().getStringExtra("Hqty");
            Lqty = getIntent().getStringExtra("Lqty");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    private void setSpinnerReason() {
        try {
            spinnerReason.clear();
            ArrayList<SpinnerDataModel> location = ReasonTableAdapter.getAllReason();
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.select_reasons));
            spinnerReason.add(dataModel);
            for (int i = 0; i < location.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(location.get(i).getId());
                data.setName(location.get(i).getName());
                spinnerReason.add(data);
            }
            spinnerReasonAdapter = new SpinnerAdapter(this, spinnerReason);
            spReason.setAdapter(spinnerReasonAdapter);
            if (!(reasonId.equals("0"))) {
                spReason.setSelection(getIndex(spReason, reasonId));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private int getIndex(Spinner spinner, String myString) {
        try {
            for (int i = 0; i < spinner.getCount(); i++) {
                if (spinnerReason.get(i).getId().equals(myString)) {
                    return i;
                }
            }
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        return 0;
    }

    private void cast() {
        try {
            inventView = findViewById(R.id.abl_customer_selection);
            rl1 = inventView.findViewById(R.id.rl_title);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            tvNodata = findViewById(R.id.tv_nodata);
            BatchCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            BatchName = findViewById(R.id.tv_item_name_load_in_details_adapter);
            rlBatchWise = findViewById(R.id.rlAddBatch);
            tvType = findViewById(R.id.tv_trans_load_in_details_adapter);
            btDone = findViewById(R.id.btn_done_loadin_batch);
            tvSpec = findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
            tvReqHQTy = findViewById(R.id.tvUOMval);
            tvReqHUom = findViewById(R.id.tvUom);
            tvReqLUom = findViewById(R.id.tvLUom);
            tvReqLQty = findViewById(R.id.tvLUOMval);
            tvTotalHUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvTotalHQty = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvTotalLUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvTotalLQty = findViewById(R.id.tv_total_load_qty_Uom_count1);
            tvDelQty = findViewById(R.id.del_qty);
            tvSelectReason = findViewById(R.id.tv_select_reason);
            cvSelectReason = findViewById(R.id.cv_spinner_loc);
            tvTotalReqQty = findViewById(R.id.tv_total_batch_qtys);
            tvTotalCaseQty = findViewById(R.id.tv_total_case_qty);
            tvTotalPieceQty = findViewById(R.id.tv_total_piece_qty);
            tvTotalCount = findViewById(R.id.tv_total_qty);
            etCaseQty = findViewById(R.id.et_qty);
            etPieceQty = findViewById(R.id.et_qty_pc);
            tvhigheruom = findViewById(R.id.higher_uom);
            tvloweruom = findViewById(R.id.lower_uom);
            rlHigherMinusIv = findViewById(R.id.iv_minus_case);
            rlHigherPlusIv = findViewById(R.id.iv_plus_case);
            rlLowerMinusIv = findViewById(R.id.iv_minus_pc);
            rlLowerPlusIv = findViewById(R.id.iv_plus_pc);
            rlLowerUom = findViewById(R.id.ll_return_qty2);
            rlHigherUom = findViewById(R.id.ll_case_qty);
            // ll_excessQty = findViewById(R.id.ll_excessQty);

            spinnerReason = new ArrayList<>();
            spReason = findViewById(R.id.sp_reason);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    public Boolean getTotalBatchQty(String uomUpc) {
        int totalQty = 0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {
                totalQty = totalQty + Integer.parseInt(batch_list.get(i).getBatchQty());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        if (totalQty % Integer.parseInt(uomUpc) == 0) {
            return true;
        } else {
            return false;
        }

    }

    @Override
    public void onBackPressed() {

        finish();

    }

    public Boolean isDataChangeNew() {
        for (int i = 0; i < batch_list.size(); i++) {
            if (batch_list.get(i).getApprovalStatus().equals("R")) {
                return true;
            }
        }
        return false;
    }

    public Boolean isRejectedData() {
        int flag = 1; // Assume no rejected data
        try {
            for (int i = 0; i < batch_list.size(); i++) {
                String status = batch_list.get(i).getApprovalStatus();
                if ("R".equals(status)) {
                    flag = 0; // Found a rejected item
                    break;    // No need to check further
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        return flag == 0; // true if rejected data found
    }
    private byte[] getImageByteArray(String imagePath) {
        File imgFile = new File(imagePath);
        byte[] byteArray = null;

        try (FileInputStream fis = new FileInputStream(imgFile);
             ByteArrayOutputStream baos = new ByteArrayOutputStream()) {

            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1) {
                baos.write(buffer, 0, bytesRead);
            }

            byteArray = baos.toByteArray();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return byteArray;
    }


    private void initItemsRecylerView(int totalQty) {
        try {
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            loadInBatchAdapter = new RestrictedReturnBatchNewAdapter(this, batch_list, invoiceId, isPage, reqHQty, reqLQty, totalQty, page, PageName, weighingItem, totalReqQtyDb);
            rvItems.setAdapter(loadInBatchAdapter);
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
    public void confirmData() {
//        getItemData();
    }
    private void initValuesToViews() {
        try {
            tvTitle.setText(getResources().getString(R.string.item_detail));
            tvItemCode.setText(RouteItemsTableAdapter.getSingleItemCode(itemId));
            tvItemName.setText(ItemName);
            tvReqHUom.setText(reqHUomName);
            tvReqHQTy.setText(reqHQty);
            tvReqLUom.setText(reqLuomName);
            tvReqLQty.setText(reqLQty);
            tvhigheruom.setText(reqHUomName);
            tvloweruom.setText(reqLuomName);
            if(flag.equals("Y")) {
                etCaseQty.setText("0");
                etPieceQty.setText("0");
            }else {
                etCaseQty.setText(Hqty);
                etPieceQty.setText(Lqty);
            }
            if (reqLQty.equals("0") || reqLQty.contains("0.00")) {
                tvReqLQty.setVisibility(View.GONE);
                tvReqLUom.setVisibility(View.GONE);
                tvTotalLQty.setVisibility(View.GONE);
                tvTotalLUom.setVisibility(View.GONE);
            } else {
                tvReqLQty.setVisibility(View.VISIBLE);
                tvReqLUom.setVisibility(View.VISIBLE);
                tvTotalLQty.setVisibility(View.INVISIBLE);
                tvTotalLUom.setVisibility(View.INVISIBLE);
            }
            tvDelQty.setVisibility(View.VISIBLE);
            rlBatchWise.setVisibility(View.GONE);
            tvSelectReason.setVisibility(View.GONE);
            cvSelectReason.setVisibility(View.GONE);

            if (reqHQty == null || reqHQty.trim().isEmpty() || reqHQty.equals("") || reqHQty.equals("0")) {
                rlHigherUom.setEnabled(false);
                etCaseQty.setEnabled(false);
                rlHigherUom.setAlpha(0.5f);
            }else {
                rlHigherUom.setEnabled(true);
                etCaseQty.setEnabled(true);
                rlHigherUom.setAlpha(1f);

            }

            if (reqLQty == null || reqLQty.trim().isEmpty() || reqLQty.equals("") || reqLQty.equals("0")) {
                rlLowerUom.setEnabled(false);
                etPieceQty.setEnabled(false);
                rlLowerUom.setAlpha(0.5f);
            }else {
                rlLowerUom.setEnabled(true);
                etPieceQty.setEnabled(true);
                rlHigherUom.setAlpha(1f);
            }

//            if(weighingItem.equals("N")) {
//
//                totalReqQty = (Integer.parseInt(reqHQty)) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)) +
//                        Integer.parseInt(reqLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
//
//                tvTotalReqQty.setText(String.valueOf(totalReqQty));
//            }else {
//                totalReqQtyDb = (Double.parseDouble(reqHQty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)) +
//                        Double.parseDouble(reqLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
//
//                tvTotalReqQty.setText(String.valueOf(totalReqQtyDb));
//            }

            if (page.equals("returnAdapter")) {
                btDone.setVisibility(View.INVISIBLE);
            } else {
                btDone.setVisibility(View.VISIBLE);
            }

            updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());


        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void updateTotalPieces(String higherqty, String lowerQty) {
        try {
            int totalQty = 0, totalQtyLower = 0;
            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);

            if (!higherqty.isEmpty() && Integer.parseInt(higherqty) > 0) {
                totalQty = Integer.parseInt(higherqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));

                tvTotalCaseQty.setVisibility(View.VISIBLE);
                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - " + higherqty);

                if (!reqHUom.equals(uomId)) {
                    tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - " + higherqty + " " +
                            "( 1 " + ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " = " +
                            RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom) + " " +
                            ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " +
                            higherqty + " " + ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " = " +
                            totalQty + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                }
            } else {
                tvTotalCaseQty.setVisibility(View.VISIBLE);  // Keep visible
                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom) + " - 0"); // Show "0" instead of hiding
            }

            if (!lowerQty.isEmpty() && Integer.parseInt(lowerQty) > 0) {
                totalQtyLower = Integer.parseInt(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));

                tvTotalPieceQty.setVisibility(View.VISIBLE);
                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " - " + lowerQty + " " +
                        "( 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " = " +
                        RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId) + " " +
                        ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " +
                        lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " = " +
                        totalQtyLower + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
            } else {
                tvTotalPieceQty.setVisibility(View.VISIBLE);  // Keep visible
                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(reqLuomId) + " - 0"); // Show "0" instead of hiding
            }

            totalCount1 = totalQty + totalQtyLower;
            if (totalCount1 > 0) {
                tvTotalCount.setVisibility(View.VISIBLE);
                tvTotalCount.setText(getString(R.string.total_qty_hyphen) + totalCount1);
            } else {
                tvTotalCount.setVisibility(View.VISIBLE); // Keep visible
                tvTotalCount.setText(getString(R.string.total_qty_hyphen) + "0"); // Show "0"
            }

            initItemsRecylerView(totalCount1);
            Log.d("etHigherUom", String.valueOf(etCaseQty.getText()));
            Log.d("etLowerUom", String.valueOf(etPieceQty.getText()));

            // Only fetch item data if both fields are completely empty (not when they are "0")
            if (etCaseQty.getText().toString().isEmpty() && etPieceQty.getText().toString().isEmpty()) {
                getItemDataConfirm();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(getResources().getString(R.string.alert), "fullMessage34", getResources().getString(R.string.ok), "", "","");
        }
    }
    public Boolean getTotalCount() {

        int totalQty = 0;
        String flag="N";
        for (int i = 0; i < batch_list.size(); i++) {
            totalQty = totalQty + Integer.parseInt(batch_list.get(i).getBatchQty());
        }

            if (totalQty == totalCount1) {
                flag = "Y";
            }

        if (flag.equals("Y")) {
            return true;
        } else {
            return false;
        }

    }

    private void listner() {
        try {
            rl1.setOnClickListener(view -> {
                finish();
            });
            rlHigherPlusIv.setOnClickListener(v -> {
                etCaseQty.clearFocus();
                if (weighingItem.equals("N")) {
                    int vanStockHqtyInt = Integer.parseInt(reqHQty); // total stock in CASES

                    int val = 0;
                    if (etCaseQty.getText().length() > 0) {
                        val = Integer.parseInt(etCaseQty.getText().toString());
                    }

                    // Check if the increment will exceed the van stock
                    if (val + 1 <= vanStockHqtyInt) {
                        val = val + 1;
                        Hqty = String.valueOf(val);
                        etCaseQty.setText(String.valueOf(val));
                            updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());

                    } else {
                        showAlertDialog(
                                getResources().getString(R.string.alert),
                                getResources().getString(R.string.Entered_qty_is_greater_sal_qty),
                                getResources().getString(R.string.ok),
                                "", "", ""
                        );
                    }
                } else {

                    double vanStockHqtyInt = Double.parseDouble(reqHQty); // total stock in CASES

//                    double val = 0;
//                    if (etCaseQty.getText().length() > 0) {
//                        val = Double.parseDouble(etCaseQty.getText().toString());
//                    }
                    String txt = etCaseQty.getText().toString().trim();

                    double val;
                    if (txt.isEmpty() || txt.equals(".")) {
                        val = 0.0;
                    } else {
                        try {
                            val = Double.parseDouble(txt);
                        } catch (Exception e) {
                            val = 0.0;   // final safety
                        }
                    }
                    // Check if the increment will exceed the van stock
                    if (val + 1 <= vanStockHqtyInt) {
                        val = val + 1;
                        Hqty = String.valueOf(val);
                        etCaseQty.setText(String.valueOf(val));

                            updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());

                    } else {
                        showAlertDialog(
                                getResources().getString(R.string.alert),
                                getResources().getString(R.string.Entered_qty_is_greater_sal_qty),
                                getResources().getString(R.string.ok),
                                "", "", ""
                        );
                    }
                }
            });
            rlHigherMinusIv.setOnClickListener(v -> {
                etCaseQty.clearFocus();
                if (weighingItem.equals("N")) {
                    if (etCaseQty.getText().length() > 0) {
                        int val = Integer.parseInt(etCaseQty.getText().toString());
                        if (val > 0) {
                            val = val - 1;
                            if (val == 0) {
                                Hqty = "0";
                                etCaseQty.setText("0");
                            } else {
                                Hqty = String.valueOf(val);
                                etCaseQty.setText(String.valueOf(val));
                            }
                        }
                    } else {
                        Hqty = "0";
                        etCaseQty.setText("0");
                    }
                } else {
                    if (etCaseQty.getText().length() > 0) {
                        String txt = etCaseQty.getText().toString().trim();

                        double val;
                        if (txt.isEmpty() || txt.equals(".")) {
                            val = 0.0;
                        } else {
                            try {
                                val = Double.parseDouble(txt);
                            } catch (Exception e) {
                                val = 0.0;   // final safety
                            }
                        }
//                        double val = Double.parseDouble(etCaseQty.getText().toString());
                        if (val > 0) {
                            val = val - 1;
                            if (val == 0) {
                                Hqty = "0";
                                etCaseQty.setText("0");
                            } else {
                                Hqty = String.valueOf(val);
                                etCaseQty.setText(String.valueOf(val));
                            }
                        }
                    } else {
                        Hqty = "0";
                        etCaseQty.setText("0");
                    }
                }

                    updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());

            });
            rlLowerPlusIv.setOnClickListener(v -> {
                etPieceQty.clearFocus();
                if (weighingItem.equals("N")) {
                    int vanStockLqtyInt = Integer.parseInt(reqLQty); // total lower stock (in pieces or individual units)
                    int val = 0;

                    if (etPieceQty.getText().length() > 0) {
                        val = Integer.parseInt(etPieceQty.getText().toString());
                    }

                    // Check if increment exceeds vanStockLqty
                    if (val + 1 <= vanStockLqtyInt) {
                        val = val + 1;
                        etPieceQty.setText(String.valueOf(val));
                    } else {
                        showAlertDialog(
                                getResources().getString(R.string.alert),
                                getResources().getString(R.string.Entered_qty_is_greater_sal_qty),
                                getResources().getString(R.string.ok),
                                "", "", ""
                        );
                    }
                } else {
                    double vanStockLqtyInt = Double.parseDouble(reqLQty); // total lower stock (in pieces or individual units)
                    double val = 0;

                    if (etPieceQty.getText().length() > 0) {
                        val = Double.parseDouble(etPieceQty.getText().toString());
                    }

                    // Check if increment exceeds vanStockLqty
                    if (val + 1 <= vanStockLqtyInt) {
                        val = val + 1;
                        etPieceQty.setText(String.valueOf(val));
                    } else {
                        showAlertDialog(
                                getResources().getString(R.string.alert),
                                getResources().getString(R.string.Entered_qty_is_greater_sal_qty),
                                getResources().getString(R.string.ok),
                                "", "", ""
                        );
                    }
                }
                    updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
            });

            rlLowerMinusIv.setOnClickListener(v -> {
                etPieceQty.clearFocus();
                if (weighingItem.equals("N")) {
                    if (etPieceQty.getText().length() > 0) {
                        int val = Integer.parseInt(etPieceQty.getText().toString());
                        if (val > 0) {
                            val = val - 1;
                            if (val == 0) {
                                etPieceQty.setText("0");
                            } else {
                                etPieceQty.setText(String.valueOf(val));
                            }
                        }
                    } else {
                        etPieceQty.setText("0");
                    }
                } else {
                    if (etPieceQty.getText().length() > 0) {
                        double val = Double.parseDouble(etPieceQty.getText().toString());
                        if (val > 0) {
                            val = val - 1;
                            if (val == 0) {
                                etPieceQty.setText("0");
                            } else {
                                etPieceQty.setText(String.valueOf(val));
                            }
                        }
                    } else {
                        etPieceQty.setText("0");
                    }
                }
                    updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());

            });
            etCaseQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) { }
                @Override
                public void afterTextChanged(Editable s) {
                    // Prevent infinite loop when we modify text programmatically
                    if (etCaseQty.getTag() != null && etCaseQty.getTag().equals("ignore")) {
                        etCaseQty.setTag(null);
                        return;
                    }
                    String txt = s.toString().trim();
                    if (weighingItem.equals("N")) {
                        int vanStockHqtyInt = 0;
                        try {
                            vanStockHqtyInt = Integer.parseInt(reqHQty);
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                        int val = 0;
                        if (txt.length() > 0) {
                            try {
                                val = Integer.parseInt(txt);
                            } catch (NumberFormatException e) {
                                val = 0;
                            }
                        }
                        // Check if entered value exceeds van stock
                        if (val > vanStockHqtyInt) {
                            showAlertDialog(
                                    getResources().getString(R.string.alert),
                                    getResources().getString(R.string.Entered_qty_is_greater_sal_qty),
                                    getResources().getString(R.string.ok),
                                    "", "", ""
                            );
                            // Reset to max available (van stock)
                            val = vanStockHqtyInt;
                            etCaseQty.setTag("ignore"); // Set tag to ignore the next update
                            etCaseQty.setText(String.valueOf(val));
                            etCaseQty.setSelection(etCaseQty.getText().length()); // Move cursor to end
                        }

                        // Update the total pieces calculation
                        updateTotalPieces(String.valueOf(val), etPieceQty.getText().toString());
                    } else {
                        double vanStockHqtyInt = 0.0;
                        try {
                            vanStockHqtyInt = Double.parseDouble(reqHQty);
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                        double val = 0.0;
                        if (txt.isEmpty() || txt.equals(".")) {
                            val = 0.0;
                        } else {
                            try {
                                val = Double.parseDouble(txt);
                            } catch (Exception e) {
                                val = 0.0;
                            }
                        }
                        if (val > vanStockHqtyInt) {
                            showAlertDialog(
                                    getResources().getString(R.string.alert),
                                    getResources().getString(R.string.Entered_qty_is_greater_sal_qty),
                                    getResources().getString(R.string.ok),
                                    "", "", ""
                            );
                            val = vanStockHqtyInt;
                            etCaseQty.setTag("ignore");
                            etCaseQty.setText(String.valueOf(val));
                            etCaseQty.setSelection(etCaseQty.getText().length());
                        }

                        updateTotalPieces(String.valueOf(val), etPieceQty.getText().toString());
                    }
                }
            });
            etPieceQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) { }
                @Override
                public void afterTextChanged(Editable s) {
                    if (etPieceQty.getTag() != null && etPieceQty.getTag().equals("ignore")) {
                        etPieceQty.setTag(null);
                        return;
                    }
                    String txt = s.toString().trim();
                    if (weighingItem.equals("N")) {
                        int vanStockLqtyInt = 0;
                        try {
                            vanStockLqtyInt = Integer.parseInt(reqLQty);
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                        int val = 0;
                        if (txt.length() > 0) {
                            try {
                                val = Integer.parseInt(txt);
                            } catch (NumberFormatException e) {
                                val = 0;
                            }
                        }
                        if (val > vanStockLqtyInt) {
                            showAlertDialog(
                                    getResources().getString(R.string.alert),
                                    getResources().getString(R.string.Entered_qty_is_greater_sal_qty),
                                    getResources().getString(R.string.ok),
                                    "", "", ""
                            );
                            val = vanStockLqtyInt;
                            etPieceQty.setTag("ignore");
                            etPieceQty.setText(String.valueOf(val));
                            etPieceQty.setSelection(etPieceQty.getText().length());
                        }
                        updateTotalPieces(etCaseQty.getText().toString(), String.valueOf(val));
                    } else {
                        double vanStockLqtyInt = 0.0;
                        try {
                            vanStockLqtyInt = Double.parseDouble(reqLQty);
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                        double val = 0.0;
                        if (txt.isEmpty() || txt.equals(".")) {
                            val = 0.0;
                        } else {
                            try {
                                val = Double.parseDouble(txt);
                            } catch (Exception e) {
                                val = 0.0;
                            }
                        }
                        if (val > vanStockLqtyInt) {
                            showAlertDialog(
                                    getResources().getString(R.string.alert),
                                    getResources().getString(R.string.Entered_qty_is_greater_sal_qty),
                                    getResources().getString(R.string.ok),
                                    "", "", ""
                            );
                            val = vanStockLqtyInt;
                            etPieceQty.setTag("ignore");
                            etPieceQty.setText(String.valueOf(val));
                            etPieceQty.setSelection(etPieceQty.getText().length());
                        }
                        updateTotalPieces(etCaseQty.getText().toString(), String.valueOf(val));
                    }
                }
            });

            btDone.setOnClickListener(view -> {

                if(weighingItem.equals("N")) {
                    int csQty = 0;
                    int pcQty = 0;

                    try {
                        csQty = Integer.parseInt(etCaseQty.getText().toString().trim().isEmpty() ? "0" : etCaseQty.getText().toString().trim());
                        pcQty = Integer.parseInt(etPieceQty.getText().toString().trim().isEmpty() ? "0" : etPieceQty.getText().toString().trim());
                    } catch (NumberFormatException e) {
                        csQty = 0;
                        pcQty = 0;
                    }
                    if (getTotalCount()) {
                        for (int i = 0; i < batch_list.size(); i++) {
                            BatchArrayListInvoice list = new BatchArrayListInvoice();
                            list.setBatch_Date(batch_list.get(i).getBatch_Date());
                            list.setBatch_Code(batch_list.get(i).getBatch_Code());
                            list.setBatch_Uom(batch_list.get(i).getBatchUomId());
                            list.setBatchQty(batch_list.get(i).getBatchQty());
                            list.setItemId(itemId);
                            list.setCusID(customer_id);
                            list.setRequestNumber(delNumber);
                            list.setRetType("RE");
                            list.setSalesNumber(batch_list.get(i).getInvoiceNumber());
                            list.setPageRetType(PageName);
                            list.setDelQty(batch_list.get(i).getDelQty());
                            list.setSlbSalId(batch_list.get(i).getSlbSalId());
                            list.setSalId(batch_list.get(i).getSalId());
                            list.setInvoiceNumber(batch_list.get(i).getInvoiceNumber());
                            list.setAddNewBatchFlag(batch_list.get(i).getAddNewBatchFlag());
                            list.setSpec("Y");
                            list.setChecked("N");
                            list.setReqId("");
                            list.setPrn_trn_id(prn_trn_Id);
                            list.setPrmId(prmId);
                            list.setWeighingItem(weighingItem);
                            if (!batch_list.get(i).getBatchQty().equals("0")) {
                                int batch = TempRestrictedReturnBatchTableAdapter.IsItemBatchExits(itemId, delNumber, batch_list.get(i).getBatch_Code(), PageName);
                                if (batch == 0) {
                                    TempRestrictedReturnBatchTableAdapter.insertRestrictedReturnAllBatchDatas(list);
                                } else {
                                    TempRestrictedReturnBatchTableAdapter.updateNewBatchQty(itemId, delNumber, batch_list.get(i).getBatchQty(), batch_list.get(i).getBatch_Code(), PageName, "Y");

                                }
                            }
                        }
                        Intent intent = new Intent();
                        intent.putExtra("PrdId", itemId);
                        intent.putExtra("delNumber", delNumber);
                        intent.putExtra("delNoteId", delNoteId);
                        intent.putExtra("weighingItem", weighingItem);
                        intent.putExtra("Huom", reqHUom);
                        intent.putExtra("HuomVal", String.valueOf(csQty));
                        intent.putExtra("Luom", reqLuomId);
                        intent.putExtra("LuomVal", String.valueOf(pcQty));
                        intent.putExtra("Index", String.valueOf(index));
                        setResult(RESULT_OK, intent);
                        finish();
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.total_batches_entered_are_not_matching_with_the_selling_uom_try_entering_proper_values),
                                getResources().getString(R.string.ok), "", "", null);
                    }
                }else {
                    if (getTotalBatchQtyDb() && (higheruomqtyDb <= Double.parseDouble(reqHQty) && hloweruomqtyDb <= Double.parseDouble(reqLQty))) {
                        for (int i = 0; i < batch_list.size(); i++) {
                            BatchArrayListInvoice list = new BatchArrayListInvoice();
                            list.setBatch_Date(batch_list.get(i).getBatch_Date());
                            list.setBatch_Code(batch_list.get(i).getBatch_Code());
                            list.setBatch_Uom(batch_list.get(i).getBatchUomId());
                            list.setBatchQty(batch_list.get(i).getBatchQty());
                            list.setItemId(itemId);
                            list.setCusID(customer_id);
                            list.setRequestNumber(delNumber);
                            list.setRetType("RE");
                            list.setSalesNumber(batch_list.get(i).getInvoiceNumber());
                            list.setPageRetType(PageName);
                            list.setDelQty(batch_list.get(i).getDelQty());
                            list.setSlbSalId(batch_list.get(i).getSlbSalId());
                            list.setSalId(batch_list.get(i).getSalId());
                            list.setInvoiceNumber(batch_list.get(i).getInvoiceNumber());
                            list.setAddNewBatchFlag(batch_list.get(i).getAddNewBatchFlag());
                            list.setSpec("Y");
                            list.setChecked("N");
                            list.setReqId("");
                            list.setPrn_trn_id(prn_trn_Id);
                            list.setPrmId(prmId);
                            list.setWeighingItem(weighingItem);
                            if (!batch_list.get(i).getBatchQty().equals("0")) {
                                int batch = TempRestrictedReturnBatchTableAdapter.IsItemBatchExits(itemId, delNumber, batch_list.get(i).getBatch_Code(), PageName);
                                if (batch == 0) {
                                    TempRestrictedReturnBatchTableAdapter.insertRestrictedReturnAllBatchDatas(list);
                                } else {
                                    TempRestrictedReturnBatchTableAdapter.updateNewBatchQty(itemId, delNumber, batch_list.get(i).getBatchQty(), batch_list.get(i).getBatch_Code(), PageName, "Y");

                                }
                            }
                        }
                        Intent intent = new Intent();
                        intent.putExtra("PrdId", itemId);
                        intent.putExtra("delNumber", delNumber);
                        intent.putExtra("delNoteId", delNoteId);
                        intent.putExtra("weighingItem", weighingItem);
                        intent.putExtra("Huom", reqHUom);
                        intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                        intent.putExtra("Luom", reqLuomId);
                        intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                        intent.putExtra("Index", String.valueOf(index));
                        setResult(RESULT_OK, intent);
                        finish();
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.total_batches_entered_are_not_matching_with_the_selling_uom_try_entering_proper_values),
                                getResources().getString(R.string.ok), "", "", null);
                    }
                }
//
//                } catch (Exception e) {
//                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
//                }

            });

            rlBatchWise.setOnClickListener(view -> {
                SelectExpDateFragmentReturnQty confirmDialog = new SelectExpDateFragmentReturnQty();
                Bundle bundle2 = new Bundle();
                bundle2.putString("itemId", itemId);
                bundle2.putString("HUom", reqHUom);
                bundle2.putString("cusId", customer_id);
                bundle2.putString("requestNumber", requestNumber);
                bundle2.putString("requestId", requestId);
                confirmDialog.setArguments(bundle2);
                confirmDialog.show(getSupportFragmentManager(), "expDate");
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getItemDataConfirm() {
        try {
        batch_list.clear();
        ArrayList<BatchArrayListInvoice> model;
        model = TempRestrictedReturnBatchTableAdapter.getAllBatchDataNew(itemId, delNumber, "Y", customer_id, PageName);
        for (int i = 0; i < model.size(); i++) {
            BatchArrayListInvoice data = new BatchArrayListInvoice();
            data.setBatch_Code(model.get(i).getBatch_Code());
            data.setBatch_Date(model.get(i).getBatch_Date());
            data.setBatchQty(model.get(i).getBatchQty());
            data.setAddNewBatchFlag(model.get(i).getAddNewBatchFlag());
            data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
            data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
            data.setBatchUomId(model.get(i).getBatch_Uom());
            data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
//                data.setDelQty(model.get(i).getDelQty());
            data.setSlbSalId(model.get(i).getSlbSalId());
            data.setSalId(model.get(i).getSalId());
            data.setInvoiceNumber(model.get(i).getInvoiceNumber());
            data.setAddNewBatchFlag(model.get(i).getAddNewBatchFlag());
            data.setReasonId(model.get(i).getReasonId());
            data.setApprovalStatus(model.get(i).getApprovalStatus());
            data.setPrn_trn_id(prn_trn_Id);
            data.setPrmId(prmId);
           if(weighingItem.equals("N")) {
               int reqQty = Integer.parseInt(ReturnBatchDataTableAdapter.getRetReqQty(model.get(i).getInvoiceNumber(), itemId, model.get(i).getSalId(), model.get(i).getBatch_Code(), "N"));
               int batchQty = Integer.parseInt(ReturnBatchDataTableAdapter.getRetBatchQty(model.get(i).getInvoiceNumber(), itemId, model.get(i).getSalId(), model.get(i).getBatch_Code(), "N"));
               if (reqQty > 0) {
                   int diffReqQty = reqQty - batchQty;
                   data.setDelQty(String.valueOf(diffReqQty));
               } else {
                   data.setDelQty(model.get(i).getDelQty());
               }
           }else {
               double reqQty = Double.parseDouble(ReturnBatchDataTableAdapter.getRetReqQty(model.get(i).getInvoiceNumber(), itemId, model.get(i).getSalId(), model.get(i).getBatch_Code(), "N"));
               double batchQty = Double.parseDouble(ReturnBatchDataTableAdapter.getRetBatchQty(model.get(i).getInvoiceNumber(), itemId, model.get(i).getSalId(), model.get(i).getBatch_Code(), "N"));
               if (reqQty > 0) {
                   double diffReqQty = reqQty - batchQty;
                   data.setDelQty(String.valueOf(diffReqQty));
               } else {
                   data.setDelQty(model.get(i).getDelQty());
               }
           }

//
            data.setItemId(itemId);
            data.setIndex(i);
            batch_list.add(data); //saving data into arraylist
        }
        loadInBatchAdapter.notifyDataSetChanged();
        if(weighingItem.equals("N"))
            updateTotal();
        else
            updateTotalDb();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

//
//    public void updateTotal() {
////        try {
//
//        String reqQty = reqHQty;
//        String reqLowerQty = reqLQty;
//        int total = 0;
//        int adjTotal = 0;
//        int picQty = 0,picLowerQty=0;
//        int picQtyAdj = 0,picLowerQtyAdj=0;
//        for (int i = 0; i < batch_list.size(); i++) {
//            total = total + Integer.parseInt(batch_list.get(i).getBatchQty());
//            batch_list.get(i).getBatchQty();
//        }
//        tvTotalHQty.setText(String.valueOf(total));
//
//        String lUom,hUom;
//        if(reqQty.equals("0")){
//            hUom = "0";
//        }else {
//            hUom = reqHUom;
//        }
//        if(reqLowerQty.equals("0")){
//            lUom = "0";
//        }else {
//            lUom = reqLuomId;
//        }
//
//        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//
//        if(reqQty.equals("0")){
//            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));
//            String[] returnArrayL = getLQtyDistribution(uomList, String.valueOf(total));
//            hloweruomqty = Integer.parseInt(returnArrayL[1]);
//            //hloweruomqty = ((hloweruomqty));
//            LowerUOMnameId = (returnArrayL[0]);
//            LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);
//
//            String[] returnArrayLAdj = getLQtyDistribution(uomList, String.valueOf(adjTotal));
//            Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
//            //hloweruomqty = ((hloweruomqty));
//            AdjLowerUOMnameId = (returnArrayLAdj[0]);
//            AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
//        }else {
//            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, hUom));
//
//
//            ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
//            uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));
//
//            uomList.addAll(uomList1);
//
//            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total));
//            higheruomqty = Integer.parseInt(returnArrayH[1]);
//            // picQty = ((higheruomqty));
//            HigherUOMnameId = (returnArrayH[0]);
//            HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);
//
//            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//            hloweruomqty = Integer.parseInt(returnArrayL[1]);
//            //hloweruomqty = ((hloweruomqty));
//            LowerUOMnameId = (returnArrayL[0]);
//            LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);
//
//
//            String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(adjTotal));
//            Adjhigheruomqty = Integer.parseInt(returnArrayHAdj[1]);
//            // picQty = ((higheruomqty));
//            AdjHigherUOMnameId = (returnArrayHAdj[0]);
//            AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);
//
//            String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
//            Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
//            //hloweruomqty = ((hloweruomqty));
//            AdjLowerUOMnameId = (returnArrayLAdj[0]);
//            AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
//        }
//
//        if (higheruomqty==0){
//            tvTotalHUom.setVisibility(View.GONE);
//            tvTotalHQty.setVisibility(View.GONE);
//        }
//        else{
//            tvTotalHUom.setVisibility(View.VISIBLE);
//            tvTotalHQty.setVisibility(View.VISIBLE);
//            tvTotalHUom.setText(HigherUOMname + " : ");
//            tvTotalHQty.setText(String.valueOf(higheruomqty));
//        }
//        if (hloweruomqty == 0) {
//            tvTotalLUom.setVisibility(View.GONE);
//            tvTotalLQty.setVisibility(View.GONE);
//        } else {
//            tvTotalLUom.setVisibility(View.VISIBLE);
//            tvTotalLQty.setVisibility(View.VISIBLE);
//            tvTotalLUom.setText(LowerUOMname + " : ");
//            tvTotalLQty.setText(String.valueOf(hloweruomqty));
//        }
//        totalPicQty = higheruomqty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, HigherUOMnameId)) + hloweruomqty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, LowerUOMnameId));
//
//
////        }
////        catch (Exception e){
////            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
////        }
//
////
//    }

    public void updateTotal() {
        try {
//            int total = 0;
//            Double totalD = 0.00;
//            for (int i = 0; i < batch_list.size(); i++) {
//
//                total = total + Integer.parseInt(batch_list.get(i).getBatchQty());
//            }
//            if (reqHQty == null || reqHQty.trim().isEmpty() || reqHQty.equals("0")) {
//                hloweruomqty = total / Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
//                int rem = total % Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
//                if(rem == 0){
//                    hloweruomqty = total;
//                  }
////                else {
////                    if (!reqLuomId.equals("0"))
////                        hloweruomqty = rem / Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
////                }
//                totalPicQty = hloweruomqty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
//            }else {
//                higheruomqty = total / Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
//                int rem = total % Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
//                if (!reqLuomId.equals("0"))
//                    hloweruomqty = rem / Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
//                totalPicQty = hloweruomqty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId)) + (higheruomqty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)));
//            }
//
//            if (higheruomqty > 0) {
//                tvTotalHUom.setVisibility(View.VISIBLE);
//                tvTotalHQty.setVisibility(View.VISIBLE);
//                tvTotalHQty.setText(String.valueOf(higheruomqty));
//                tvTotalHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom));
//            } else {
//                tvTotalHUom.setVisibility(View.GONE);
//                tvTotalHQty.setVisibility(View.GONE);
//            }
//
//            if (hloweruomqty > 0) {
//                tvTotalLUom.setVisibility(View.VISIBLE);
//                tvTotalLQty.setVisibility(View.VISIBLE);
//                tvTotalLQty.setText(String.valueOf(hloweruomqty));
//                tvTotalLUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqLuomId));
//            } else {
//                tvTotalLUom.setVisibility(View.GONE);
//                tvTotalLQty.setVisibility(View.GONE);
//            }
//
//            totalPicQty = higheruomqty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)) + hloweruomqty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void updateTotalDb() {
        try {
//            double total = 0;
//            Double totalD = 0.00;
//            for (int i = 0; i < batch_list.size(); i++) {
//
//                total = total + Double.parseDouble(batch_list.get(i).getBatchQty());
//            }
//
//            higheruomqtyDb = total / Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
//            double rem = total % Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
//            if(!reqLuomId.equals("0"))
//                hloweruomqtyDb = rem / Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
//            totalPicQtyDb = hloweruomqtyDb * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId)) + (higheruomqtyDb*Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)));
//
//            if (higheruomqtyDb > 0) {
//                tvTotalHUom.setVisibility(View.VISIBLE);
//                tvTotalHQty.setVisibility(View.VISIBLE);
//                tvTotalHQty.setText(String.valueOf(higheruomqtyDb));
//                tvTotalHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqHUom));
//            } else {
//                tvTotalHUom.setVisibility(View.GONE);
//                tvTotalHQty.setVisibility(View.GONE);
//            }
//
//            if (hloweruomqtyDb > 0) {
//                tvTotalLUom.setVisibility(View.VISIBLE);
//                tvTotalLQty.setVisibility(View.VISIBLE);
//                tvTotalLQty.setText(String.valueOf(hloweruomqtyDb));
//                tvTotalLUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqLuomId));
//            } else {
//                tvTotalLUom.setVisibility(View.GONE);
//                tvTotalLQty.setVisibility(View.GONE);
//            }

//            totalPicQtyDb = higheruomqtyDb * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)) + hloweruomqtyDb * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        try {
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        try {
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        return returnArray;
    }
    //    public Boolean getTotalBatchQty() {
//        int totalQty = 0;
//        int uomUPCH;
//        int uomUPCL;
//        String Huom;
//        if(reqHQty.equals("0")){
//            Huom = "0";
//        }else {
//            Huom =  reqHUom;
//        }
//        uomUPCH = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, Huom));
//        uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
//        for (int i = 0; i < batch_list.size(); i++) {
//            totalQty = totalQty + Integer.parseInt(batch_list.get(i).getBatchQty());
//        }
//        if (uomUPCH > 0 && totalQty % uomUPCH == 0) {
////            int rem = totalQty / uomUPCH ;
////            int l =totalQty-(rem * uomUPCL);
////            if (l % uomUPCL == 0)
//            return true;
////            else
////                return false;
//        } else {
//            if(reqLQty.equals("0"))
//                return false;
//            else {
//                if(reqHQty.equals("0")){
//                    int rem = totalQty % uomUPCL;
//                    if (rem == 0)
//                        return true;
//                    else
//                        return false;
//                }else {
//                    if(reqLQty.equals("0"))
//                        return false;
//                    else {
//                        if(reqHQty.equals("0")){
//                            int rem = totalQty % uomUPCL;
//                            return rem == 0;
//                        } else {
//                            if (uomUPCH == 0 || uomUPCL == 0)
//                                return false;
//
//                            int rem = totalQty % uomUPCH;
//                            return (rem % uomUPCL == 0);
//                        }
//                    }
//                }
//            }
//        }
//    }
    public Boolean getTotalBatchQty() {
        int totalQty = 0;
        int uomUPCH;
        int uomUPCL;
        uomUPCH = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
        uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
        for (int i = 0; i < batch_list.size(); i++) {
            totalQty = totalQty + Integer.parseInt(batch_list.get(i).getBatchQty());
        }
        if (totalQty % uomUPCH == 0) {
//            int rem = totalQty / uomUPCH ;
//            int l =totalQty-(rem * uomUPCL);
//            if (l % uomUPCL == 0)
            return true;
//            else
//                return false;
        } else {
            if(reqLuomId.equals("0"))
                return false;
            else {
                int rem = totalQty % uomUPCH;
                if (rem % uomUPCL == 0)
                    return true;
                else
                    return false;
            }
        }

    }


    public Boolean getTotalBatchQtyDb() {
        double totalQty = 0;
        double uomUPCH;
        double uomUPCL;
        uomUPCH = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
        uomUPCL = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
        for (int i = 0; i < batch_list.size(); i++) {
            totalQty = totalQty + Double.parseDouble(batch_list.get(i).getBatchQty());
        }
        if (totalQty % uomUPCH == 0) {
//            int rem = totalQty / uomUPCH ;
//            int l =totalQty-(rem * uomUPCL);
//            if (l % uomUPCL == 0)
            return true;
//            else
//                return false;
        } else {
            if(reqLuomId.equals("0"))
                return false;
            else {
                double rem = totalQty % uomUPCH;
                if (rem % uomUPCL == 0)
                    return true;
                else
                    return false;
            }
        }

    }


    @Override
    public void delete(int pos,String prntrnid, int type) {
        btDone.setVisibility(View.VISIBLE);
        getItemDataConfirm();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("back")) {
                RestrictedReturnBatchDataTableAdapter.update_Total_qty("0", itemId, delNumber);
                TempRestrictedReturnBatchTableAdapter.deleteBatch(itemId, delNumber, PageName, "Y");

                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static Number convertStringToNumber(String inputString) {
        String cleanedString = inputString.replaceAll("[^0-9.-]", "");
        try {
            return Integer.parseInt(cleanedString);
        } catch (NumberFormatException e1) {
            try {
                return Double.parseDouble(cleanedString);
            } catch (NumberFormatException e2) {
                return null;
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
        try {
            for (int i = 0; i < batch_list.size(); i++) {
                if (!(batch_list.get(i).getBatchQty().equals("0"))) {
                    return true;
                }

            }
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        return false;
    }

    public Boolean isExcess() {
        String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom);
        String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId);

//        String batchUomReqHUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, model.getReq_h_uom_id());
//        String batchUomReqLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, model.getReq_l_uom_id());
        int totalReqQty = Integer.parseInt(reqHQty) + Integer.parseInt(reqLQty);
        int totalRtnQty = Integer.parseInt(tvTotalHQty.getText().toString().trim()) + Integer.parseInt(tvTotalLQty.getText().toString().trim());
        if (totalReqQty < totalRtnQty) {
            return true;
        } else {
            return false;
        }

    }
}