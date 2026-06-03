package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.buybackbatch;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchTotalInvoice;
import com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch.ReturnBatchListener;
import com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch.SelectExpDateFragmentReturnQty;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.BuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BuyBackTempReturnBatchSerialTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempBuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

public class BuybackBatchPopulateActivity extends AppCompact implements ReturnBatchListener, BatchTotalInvoice, CustomAlertDialogOld.OnAlertButtonClickListeners {

    View inventView;
    RelativeLayout rl1, rlBatchWise;
    ImageView ivBack, ivSearch, ivClear, ivFilter;
    EditText etSearch;
    TextView tvTitle, tvDelQty, tvNodata, tvSelectReason, BatchCode, BatchName, tvType, tvItemCode, tvItemName, tvSpec, tvReqHQTy, tvReqLQty, tvReqHUom, tvReqLUom, tvTotalHUom, tvTotalHQty, tvTotalLUom, tvTotalLQty,tvTotalReqQty;
    private ArrayList<BatchArrayListInvoice> batch_list = new ArrayList<>();
    private BuybackBatchAdapter loadInBatchAdapter;
    String itemCode,newEQty,reqHuom,promoItemId, ItemName,delNoteId,prm_id,prn_trn_Id,retType,delNumber,Disc,caseElgQty,pieceElgQty,prmId,lowerReturnPrice, spec,imageAsBase64,reqHuomUPC,reqLuomUpc,payment_type,higherReturnPrice,imagePath,page,PageName,reqHQty, reqLQty,reasonName, reqHUom, reqLuomName, itemId, weighing_item, reqHUomName, Index,reqLuomId,requestId,weighingItem;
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
    double higheruomqtyDb;
    double hloweruomqtyDb;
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
//        try
        {
            ReturnBatchDataTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            BuyBackReturnBatchTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            TempBuyBackReturnBatchTableAdapter.init(this);
            BuyBackTempReturnBatchSerialTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            setContentView(R.layout.activity_restricted_return_buyback_batch);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            getBatchData();
            setSpinnerReason();
            if (weighingItem.equals("Y"))
                updateTotalDb();
            else
                updateTotal();
            listner();
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }
    }


    @Override
    protected void onResume() {
        super.onResume();
    }

    private void getBatchData() {
//        try
        {
            if (page.equals("returnAdapter")) {
                getItemData();
            } else {
                getItemDataConfirm();

            }
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }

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
            Index = getIntent().getStringExtra("Index");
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
            newEQty = getIntent().getStringExtra("newEQty");
            reqHuom = getIntent().getStringExtra("reqHuom");
            prm_id = getIntent().getStringExtra("prm_id");
            prn_trn_Id = getIntent().getStringExtra("prn_trn_Id");
            promoItemId = getIntent().getStringExtra("promoItemId");
            weighingItem = getIntent().getStringExtra("weighingItem");

        } else {
            throw new RuntimeException("No ItemName has been send via intent");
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
        }
        catch (Exception ex) {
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

    private void initValuesToViews() {
        try {
            tvTitle.setText(R.string.item_detail);
            tvItemCode.setText(RouteItemsTableAdapter.getSingleItemCode(itemId));
            tvItemName.setText(ItemName);
            tvReqHUom.setText(reqHUomName);
            tvReqHQTy.setText(reqHQty);
            tvReqLUom.setText(reqLuomName);
            tvReqLQty.setText(reqLQty);
            if (reqLQty.equals("0") || reqLQty.contains("0.00")) {
                tvReqLQty.setVisibility(View.GONE);
                tvReqLUom.setVisibility(View.GONE);
                tvTotalLQty.setVisibility(View.GONE);
                tvTotalLUom.setVisibility(View.GONE);
            } else {
                tvReqLQty.setVisibility(View.VISIBLE);
                tvReqLUom.setVisibility(View.VISIBLE);
                tvTotalLQty.setVisibility(View.VISIBLE);
                tvTotalLUom.setVisibility(View.VISIBLE);
            }
            tvDelQty.setVisibility(View.VISIBLE);
            rlBatchWise.setVisibility(View.GONE);
            tvSelectReason.setVisibility(View.GONE);
            cvSelectReason.setVisibility(View.GONE);
//            if(weighingItem.equals("Y")){
//                totalReqQty = (Double.parseDouble(reqHQty)) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId,reqHUom)) +
//                        Double.parseDouble(reqLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
//
//                tvTotalReqQty.setText(String.valueOf(totalReqQty));
//            }else{

//            }


            if (page.equals("returnAdapter")) {
                totalReqQty = (Integer.parseInt(reqHQty)) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)) +
                        Integer.parseInt(reqLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));

                tvTotalReqQty.setText(String.valueOf(totalReqQty));
                btDone.setVisibility(View.INVISIBLE);
            } else {
                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));
                String qtyStr = String.valueOf((int) Math.floor(Double.parseDouble(newEQty)));
                String[] returnArrayH = getQtyDistributionBuy(uomList, qtyStr);
                int higheruomqty = Integer.parseInt(returnArrayH[1]);
                int upcH = Integer.parseInt(returnArrayH[4]);
                String VanHigherUOMname = returnArrayH[3];
//        higheruom = Integer.parseInt(returnArrayH[4]);

                String[] returnArrayL = getLQtyDistributionBuy(uomList, returnArrayH[2]);
                int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                int upcL = Integer.parseInt(returnArrayL[4]);
                String VanLowerUOMname = returnArrayL[3];
//        loweruom = Integer.parseInt(returnArrayL[4]);
//


//                totalReqQty = higheruomqty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)) +
//                        hloweruomqty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                totalReqQty = higheruomqty *upcH+
                        hloweruomqty * upcL;
                tvTotalReqQty.setText(" " + VanHigherUOMname + " : " + higheruomqty + "   " +
                        VanLowerUOMname + " : " + hloweruomqty + " (" + getResources().getString(R.string.total_qty) + " - " + totalReqQty + ")");
                btDone.setVisibility(View.VISIBLE);
            }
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
        if (page.equals("returnAdapter")) {
            Intent intent = new Intent();
            intent.putExtra("spec", spec);
            setResult(RESULT_OK, intent);
            finish();
        } else {
            showAlertDialog("", getResources().getString(R.string.all_changes_will_be_discsrded_do_you_want_to_continue) +
                    "", getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
        }
    }

    private void listner() {
        try {
            rl1.setOnClickListener(view -> {
                if (page.equals("returnAdapter")) {
                    Intent intent = new Intent();
                    intent.putExtra("spec", spec);
                    setResult(RESULT_OK, intent);
                    finish();
                } else {
                    showAlertDialog("", getResources().getString(R.string.all_changes_will_be_discsrded_do_you_want_to_continue) +
                            "", getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
                }
            });
            btDone.setOnClickListener(view -> {
                try {
//                    if(totalReqQty <= totalPicQty) {
                    if (page.equals("returnAdapter")) {
                        Intent intent = new Intent();
                        intent.putExtra("spec", spec);
                        setResult(RESULT_OK, intent);
                        finish();
                    }else {
                        if (BuyBackTempReturnBatchSerialTableAdapter.getAllBuyBatchDataPopulate(itemId, promoItemId, delNumber, "Y", PageName).size() <= 0) {
                            for (int i = 0; i < batch_list.size(); i++) {
                                String invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
                                if (PageName.equals("GR")) {
                                    invoiceNumber = invoiceNumber.replace("INV", "GCR");
                                } else {
                                    invoiceNumber = invoiceNumber.replace("INV", "BCR");
                                }
                                BatchArrayListInvoice list = new BatchArrayListInvoice();
                                list.setBatch_Date(batch_list.get(i).getBatch_Date());
                                list.setBatch_Code(batch_list.get(i).getBatch_Code());
                                list.setBatch_Uom(batch_list.get(i).getBatchUomId());
                                list.setBatchQty(batch_list.get(i).getBatchQty());
                                list.setItemId(itemId);
                                list.setPrmItemId(promoItemId);
                                list.setCusID(customer_id);
                                list.setRequestNumber(delNumber);
                                list.setRetType("BBF" + PageName);
                                list.setSalesNumber(invoiceNumber);
                                list.setPageRetType(PageName);
                                list.setDelQty(batch_list.get(i).getDelQty());
                                list.setSlbSalId(batch_list.get(i).getSlbSalId());
                                list.setSalId(batch_list.get(i).getSalId());
                                list.setInvoiceNumber(batch_list.get(i).getInvoiceNumber());
                                list.setSpec("Y");
                                list.setWeighingItem(weighingItem);
                                list.setChecked("N");
                                list.setPrn_trn_id(prn_trn_Id);
                                list.setPrmId(prmId);
//                            if (!batch_list.get(i).getBatchQty().equals("0"))
                                BuyBackTempReturnBatchSerialTableAdapter.insertRestrictedReturnAllBuyBatchDatasPopulate(list);
                            }
                        } else {
                            for (int i = 0; i < batch_list.size(); i++) {
                                BuyBackTempReturnBatchSerialTableAdapter.updateTotalQty(batch_list.get(i).getBatchQty(), delNumber, itemId, batch_list.get(i).getBatch_Code(), "Y", PageName);
                            }
                        }
                        Intent intent = new Intent();
                        intent.putExtra("HuomName", HigherUOMname);
                        intent.putExtra("Huom", HigherUOMnameId);
                        intent.putExtra("Luom", LowerUOMnameId);
                        intent.putExtra("LuomName", LowerUOMname);
                        if (weighingItem.equals("Y")) {
                            intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                            intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                        } else {
                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                        }

                        intent.putExtra("Index", String.valueOf(Index));
                        intent.putExtra("PrdId", itemId);
                        intent.putExtra("newQty", newEQty);
                        intent.putExtra("caseElgQty", caseElgQty);
                        intent.putExtra("pieceElgQty", pieceElgQty);
//                        if (imagePath != null && !imagePath.isEmpty()) {
//                            intent.putExtra("receiptImage", getImageByteArray(imagePath));
//                        }
                        setResult(RESULT_OK, intent);
                        finish();
                    }

//
//                    } else {
//                        showAlertDialog( getResources().getString(R.string.alert), getResources().getString(R.string.Total_batch_qty_must_be_equal_to_total_qty), getResources().getString(R.string.ok), "", "", "");
//                    }
//                    } else {
//                        showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
//                                "Ok", "", "", null);
//                    }
                } catch (Exception e) {
                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                }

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
    private void getItemData() {
     //   try
        {
            batch_list.clear();
            ArrayList<BatchArrayListInvoice> model;
            model = TempBuyBackReturnBatchTableAdapter.getAllBatchData(itemId, delNumber, "Y", PageName);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchQty(model.get(i).getBatchQty());
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                data.setDelQty(model.get(i).getDelQty());
                data.setSlbSalId(model.get(i).getSlbSalId());
                data.setSalId(model.get(i).getSalId());
                data.setInvoiceNumber(model.get(i).getInvoiceNumber());
                data.setPrn_trn_id(model.get(i).getPrn_trn_id());
                data.setPrmId(model.get(i).getPrmId());
                data.setApprovalStatus(model.get(i).getApprovalStatus());
                data.setReasonId(model.get(i).getReasonId());
                data.setPageRetType(model.get(i).getPageRetType());
                data.setRetType(model.get(i).getRetType());
                data.setItemId(itemId);
                data.setWeighingItem(weighingItem);
                batch_list.add(data); //saving data into arraylist
            }
            loadInBatchAdapter.notifyDataSetChanged();
            if (weighingItem.equals("Y"))
                updateTotalDb();
            else
                updateTotal();
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }
    }

    private void getItemDataConfirm() {
//        try
        {
            batch_list.clear();
            ArrayList<BatchArrayListInvoice> model;
            model = BuyBackTempReturnBatchSerialTableAdapter.getAllBuyBatchDataPopulate(itemId, promoItemId,delNumber, "Y",PageName);
            if(model.size()>0) {
                for (int i = 0; i < model.size(); i++) {
                    BatchArrayListInvoice data = new BatchArrayListInvoice();
                    data.setBatch_Code(model.get(i).getBatch_Code());
                    data.setBatch_Date(model.get(i).getBatch_Date());
                    data.setBatchQty(model.get(i).getBatchQty());
                    data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                    data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                    data.setBatchUomId(model.get(i).getBatch_Uom());
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                    data.setDelQty(model.get(i).getDelQty());
                    data.setSlbSalId(model.get(i).getSlbSalId());
                    data.setSalId(model.get(i).getSalId());
                    data.setInvoiceNumber(model.get(i).getInvoiceNumber());
                    data.setPrn_trn_id(model.get(i).getPrn_trn_id());
                    data.setPrmId(model.get(i).getPrmId());
                    data.setItemId(itemId);
                    data.setPrmItemId(promoItemId);
                    data.setWeighingItem(weighingItem);
                    data.setApprovalStatus("");
                    data.setReasonId("0");
                    batch_list.add(data); //saving data into arraylist
                }
                loadInBatchAdapter.notifyDataSetChanged();
                if(weighingItem.equals("Y"))
                    updateTotalDb();
                else
                    updateTotal();
            }else {
                batch_list.clear();
                ArrayList<BatchArrayListInvoice> modelBatch;
                modelBatch = BuyBackReturnBatchTableAdapter.getAllBatchDataPopulate(itemId, delNumber, "Y");
                for (int i = 0; i < modelBatch.size(); i++) {
                    BatchArrayListInvoice data = new BatchArrayListInvoice();
                    data.setBatch_Code(modelBatch.get(i).getBatch_Code());
                    data.setBatch_Date(modelBatch.get(i).getBatch_Date());
                    data.setBatchQty(modelBatch.get(i).getBatchQty());
                    data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                    data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                    data.setBatchUomId(modelBatch.get(i).getBatch_Uom());
                    data.setInvoiceNumber(modelBatch.get(i).getInvoiceNumber());
                    data.setSlbSalId(modelBatch.get(i).getSlbSalId());
                    data.setSalId(modelBatch.get(i).getSalId());
                    data.setInvoiceNumber(modelBatch.get(i).getInvoiceNumber());
                    data.setPrn_trn_id(prn_trn_Id);
                    data.setPrmId(prm_id);
                    data.setItemId(itemId);
                    data.setPrmItemId(promoItemId);
                    data.setWeighingItem(weighingItem);
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(modelBatch.get(i).getBatch_Uom()));
//                    int reqQty=Integer.parseInt(ReturnBatchDataTableAdapter.getRetReqQty(modelBatch.get(i).getInvoiceNumber(),itemId, modelBatch.get(i).getSalId(),modelBatch.get(i).getBatch_Code(),"N"));
//                    if(reqQty > 0){
//                        data.setDelQty(String.valueOf(reqQty));
//                    }else {
//                        data.setDelQty(modelBatch.get(i).getDelQty());
//                    }
                    if(weighingItem.equals("Y")){
                        double tempReqQty = Double.parseDouble(TempBuyBackReturnBatchTableAdapter.getReqQty(modelBatch.get(i).getInvoiceNumber(), itemId, modelBatch.get(i).getSalId(), modelBatch.get(i).getBatch_Code()));
                        double tempBatchQty = Double.parseDouble(TempBuyBackReturnBatchTableAdapter.getRetQty(modelBatch.get(i).getInvoiceNumber(), itemId, modelBatch.get(i).getSalId(), modelBatch.get(i).getBatch_Code()));
                        double reqQty = Double.parseDouble(ReturnBatchDataTableAdapter.getRetReqQty(modelBatch.get(i).getInvoiceNumber(), itemId, modelBatch.get(i).getSalId(), modelBatch.get(i).getBatch_Code(),"N"));
                        double batchQty = Double.parseDouble(ReturnBatchDataTableAdapter.getRetBatchQty(modelBatch.get(i).getInvoiceNumber(), itemId, modelBatch.get(i).getSalId(), modelBatch.get(i).getBatch_Code(),"N"));
                        if (tempBatchQty > 0) {
                            double diffReqQty = Double.parseDouble(modelBatch.get(i).getDelQty()) - tempBatchQty;
                            data.setDelQty(String.valueOf(diffReqQty));
                        } else if (batchQty > 0) {
                            double diffReqQty = Double.parseDouble(modelBatch.get(i).getDelQty()) - batchQty;
                            data.setDelQty(String.valueOf(diffReqQty));
                        } else {
                            data.setDelQty(modelBatch.get(i).getDelQty());
                        }
                    }else{
                        int tempReqQty = Integer.parseInt(TempBuyBackReturnBatchTableAdapter.getReqQty(modelBatch.get(i).getInvoiceNumber(), itemId, modelBatch.get(i).getSalId(), modelBatch.get(i).getBatch_Code()));
                        int tempBatchQty = Integer.parseInt(TempBuyBackReturnBatchTableAdapter.getRetQty(modelBatch.get(i).getInvoiceNumber(), itemId, modelBatch.get(i).getSalId(), modelBatch.get(i).getBatch_Code()));
                        int reqQty = Integer.parseInt(ReturnBatchDataTableAdapter.getRetReqQty(modelBatch.get(i).getInvoiceNumber(), itemId, modelBatch.get(i).getSalId(), modelBatch.get(i).getBatch_Code(),"N"));
                        int batchQty = Integer.parseInt(ReturnBatchDataTableAdapter.getRetBatchQty(modelBatch.get(i).getInvoiceNumber(), itemId, modelBatch.get(i).getSalId(), modelBatch.get(i).getBatch_Code(),"N"));
                        if (tempBatchQty > 0) {
                            int diffReqQty = Integer.parseInt(modelBatch.get(i).getDelQty()) - tempBatchQty;
                            data.setDelQty(String.valueOf(diffReqQty));
                        } else if (batchQty > 0) {
                            int diffReqQty = Integer.parseInt(modelBatch.get(i).getDelQty()) - batchQty;
                            data.setDelQty(String.valueOf(diffReqQty));
                        } else {
                            data.setDelQty(modelBatch.get(i).getDelQty());
                        }
                    }

                    batch_list.add(data); //saving data into arraylist
                }
                loadInBatchAdapter.notifyDataSetChanged();
                if(weighingItem.equals("Y"))
                    updateTotalDb();
                else
                    updateTotal();
            }
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }
    }

    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        loadInBatchAdapter = new BuybackBatchAdapter(this, batch_list, invoiceId, PageName, reqHQty,reqLQty,totalReqQty,page);
        rvItems.setAdapter(loadInBatchAdapter);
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

    @Override
    public void updateTotal() {
        //try
        {
            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();

            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));
            String upc = "";
            String uomName = "";
            int total = 0;
            int adjTotal = 0;
            int picQtyAdj = 0,picLowerAdj=0;
            int picQty = 0,picLowerQty=0;

            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Integer.parseInt(batch_list.get(i).getBatchQty());
                batch_list.get(i).getBatchQty();
            }
            tvTotalHQty.setText(String.valueOf(total));

            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
            //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
            uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
            if (reqHUom.equals(uomId)) {
                higheruomqty = total;
                HigherUOMname = uomName;
                HigherUOMnameId = uomId;

                hloweruomqty = 0;
                LowerUOMname = "";
                LowerUOMnameId = "";

                Adjhigheruomqty = adjTotal;
                AdjHigherUOMname = uomName;
                AdjHigherUOMnameId = uomId;

                Adjhloweruomqty = 0;
                AdjLowerUOMname = "";
                AdjLowerUOMnameId = "";
            } else {
                int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                picQty = total / uomUpc;
                picLowerQty = total % uomUpc;
                picQtyAdj = adjTotal / uomUpc;
                picLowerAdj = adjTotal % uomUpc;

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total));
                higheruomqty = Integer.parseInt(returnArrayH[1]);
                HigherUOMnameId = (returnArrayH[0]);
                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);

            }
            if (higheruomqty > 0) {
                tvTotalHUom.setVisibility(View.VISIBLE);
                tvTotalHQty.setVisibility(View.VISIBLE);
                tvTotalHUom.setText(HigherUOMname + " : ");
                tvTotalHQty.setText(String.valueOf(higheruomqty));
                totalPicQty = (picQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom))) + picLowerQty;

            } else {
                tvTotalHUom.setVisibility(View.GONE);
                tvTotalHQty.setVisibility(View.GONE);
                totalPicQty = 0 + picLowerQty;
            }

            if (hloweruomqty > 0) {
                tvTotalLUom.setVisibility(View.VISIBLE);
                tvTotalLQty.setVisibility(View.VISIBLE);
                tvTotalLUom.setText(LowerUOMname + " : ");
                tvTotalLQty.setText(String.valueOf(hloweruomqty));
                totalPicQty = picLowerQty + (picQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)));
            } else {
                tvTotalLUom.setVisibility(View.GONE);
                tvTotalLQty.setVisibility(View.GONE);
            }
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }


    }


//        @Override
//    public void updateTotal() {
//        try {
//            if (batch_list.size() > 0) {
//                int total = 0;
//                int adjTotal = 0,picLowerQtyAdj = 0;
//                int picQty = 0,picLowerQty=0;;
//                int picQtyAdj = 0;
//                String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom);
//                String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId);
//                int totalReqHqty = (Integer.parseInt(reqHQty) * Integer.parseInt(batchUomUpc)) + (Integer.parseInt(reqLQty) * Integer.parseInt(batchUomLUpc));
//                for (int i = 0; i < batch_list.size(); i++) {
//                    total = total + Integer.parseInt(batch_list.get(i).getBatchQty());
//
//                }
//                if (totalReqHqty >= total) {
//                    adjTotal = totalReqHqty - total;
//                } else {
//                    adjTotal = total - totalReqHqty;
//                }
//
//                tvTotalHQty.setText(String.valueOf(total));
//
//                int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
//                picQty = total / uomUpc;
//                picLowerQty = total % uomUpc;
//                picQtyAdj = adjTotal / uomUpc;
//                picLowerQtyAdj = adjTotal % uomUpc;
//                higheruomqty = picQty;
//                HigherUOMname = reqHUomName;
//                HigherUOMnameId = reqHUom;
//                hloweruomqty = picLowerQty;
//                LowerUOMname = reqLuomName;
//                LowerUOMnameId = reqLuomId;
//                Adjhigheruomqty = picQtyAdj;
//                AdjHigherUOMname = reqHUomName;
//                AdjHigherUOMnameId = reqHUom;
//
//                Adjhloweruomqty = picLowerQtyAdj;
//                AdjLowerUOMname = LowerUOMname;
//                AdjLowerUOMnameId = reqLuomId;
//
//                if (higheruomqty > 0) {
//                    tvTotalHUom.setVisibility(View.VISIBLE);
//                    tvTotalHQty.setVisibility(View.VISIBLE);
//                    tvTotalHUom.setText(HigherUOMname + " : ");
//                    tvTotalHQty.setText(String.valueOf(higheruomqty));
//                    totalPicQty = (picQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom))) + picLowerQty;
//
//                } else {
//                    tvTotalHUom.setVisibility(View.GONE);
//                    tvTotalHQty.setVisibility(View.GONE);
//                    totalPicQty = 0 + picLowerQty;
//                }
//
//                if (hloweruomqty > 0) {
//                    tvTotalLUom.setVisibility(View.VISIBLE);
//                    tvTotalLQty.setVisibility(View.VISIBLE);
//                    tvTotalLUom.setText(LowerUOMname + " : ");
//                    tvTotalLQty.setText(String.valueOf(hloweruomqty));
//                    totalPicQty = picLowerQty + (picQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)));
//                } else {
//                    tvTotalLUom.setVisibility(View.GONE);
//                    tvTotalLQty.setVisibility(View.GONE);
//                }
//                if (isExcess()) {
//                    spReason.setEnabled(true);
//                    spReason.setAlpha(1f);
//                } else {
//                    spReason.setEnabled(false);
//                    spReason.setAlpha(0.5f);
//                }
//            } else {
//                spReason.setEnabled(false);
//                spReason.setAlpha(0.5f);
//            }
//        } catch (Exception e) {
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
//        }
//    }
    @Override
    public void updateTotalDb() {
//        try
        {
            if (batch_list.size() > 0) {
                double total = 0;
                double adjTotal = 0,picLowerQtyAdj = 0;
                double picQty = 0,picLowerQty=0;;
                double picQtyAdj = 0;
                String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom);
                String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId);
                double totalReqHqty = (Double.parseDouble(reqHQty) * Integer.parseInt(batchUomUpc)) + (Double.parseDouble(reqLQty) * Integer.parseInt(batchUomLUpc));
                for (int i = 0; i < batch_list.size(); i++) {
                    total = total + Double.parseDouble(batch_list.get(i).getBatchQty());

                }
                if (totalReqHqty >= total) {
                    adjTotal = totalReqHqty - total;
                } else {
                    adjTotal = total - totalReqHqty;
                }

                tvTotalHQty.setText(String.valueOf(total));

                int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                picQty = total / uomUpc;
                picLowerQty = total % uomUpc;
                picQtyAdj = adjTotal / uomUpc;
                picLowerQtyAdj = adjTotal % uomUpc;
                higheruomqtyDb = picQty;
                HigherUOMname = reqHUomName;
                HigherUOMnameId = reqHUom;
                hloweruomqtyDb = picLowerQty;
                LowerUOMname = reqLuomName;
                LowerUOMnameId = reqLuomId;
                AdjhigheruomqtyDb = picQtyAdj;
                AdjHigherUOMname = reqHUomName;
                AdjHigherUOMnameId = reqHUom;

                AdjhloweruomqtyDb = picLowerQtyAdj;
                AdjLowerUOMname = LowerUOMname;
                AdjLowerUOMnameId = reqLuomId;

                if (higheruomqtyDb > 0) {
                    tvTotalHUom.setVisibility(View.VISIBLE);
                    tvTotalHQty.setVisibility(View.VISIBLE);
                    tvTotalHUom.setText(HigherUOMname + " : ");
                    tvTotalHQty.setText(String.valueOf(higheruomqtyDb));
                    totalPicQtyDb = (picQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom))) + picLowerQty;

                } else {
                    tvTotalHUom.setVisibility(View.GONE);
                    tvTotalHQty.setVisibility(View.GONE);
                    totalPicQtyDb = 0 + picLowerQty;
                }

                if (hloweruomqty > 0) {
                    tvTotalLUom.setVisibility(View.VISIBLE);
                    tvTotalLQty.setVisibility(View.VISIBLE);
                    tvTotalLUom.setText(LowerUOMname + " : ");
                    tvTotalLQty.setText(String.valueOf(hloweruomqtyDb));
                    totalPicQtyDb = picLowerQty + (picQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)));
                } else {
                    tvTotalLUom.setVisibility(View.GONE);
                    tvTotalLQty.setVisibility(View.GONE);
                }
                if (isExcess()) {
                    spReason.setEnabled(true);
                    spReason.setAlpha(1f);
                } else {
                    spReason.setEnabled(false);
                    spReason.setAlpha(0.5f);
                }
            } else {
                spReason.setEnabled(false);
                spReason.setAlpha(0.5f);
            }
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }
    }

    @Override
    public void delete(int pos, String prmtrnid, int type) {
        btDone.setVisibility(View.VISIBLE);
//        batch_list.remove(pos);
        getItemData();
    }

//    @Override
//    public void updateTotal() {
//        try {
//
//            int total = 0;
//            int adjTotal = 0;
//            int picQty = 0,picLowerQty=0;
//            int picQtyAdj = 0,picLowerQtyAdj=0;
//            for (int i = 0; i < batch_list.size(); i++) {
//                total = total + Integer.parseInt(batch_list.get(i).getBatchQty());
////                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
//                batch_list.get(i).getBatchQty();
//            }
//            tvTotalHQty.setText(String.valueOf(total));
////         int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
////                picQty = total / uomUpc;
////                picLowerQty = total % uomUpc;
////                picQtyAdj = adjTotal / uomUpc;
////                picLowerQtyAdj = adjTotal % uomUpc;
//
//            String lUom,hUom;
//            if(reqHQty.equals("0")){
//                hUom = "0";
//            }else {
//                hUom = reqHUom;
//            }
//            if(reqLQty.equals("0")){
//                lUom = "0";
//            }else {
//                lUom = reqLuomId;
//            }
//
//            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//
//            if(reqHQty.equals("0")){
//                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));
//                String[] returnArrayL = getLQtyDistribution(uomList, String.valueOf(total));
//                hloweruomqty = Integer.parseInt(returnArrayL[1]);
//                //hloweruomqty = ((hloweruomqty));
//                LowerUOMnameId = (returnArrayL[0]);
//                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);
//
//                String[] returnArrayLAdj = getLQtyDistribution(uomList, String.valueOf(adjTotal));
//                Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
//                //hloweruomqty = ((hloweruomqty));
//                AdjLowerUOMnameId = (returnArrayLAdj[0]);
//                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
//            }else {
//                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, hUom));
//
//
//                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
//                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));
//
//                uomList.addAll(uomList1);
//
//                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total));
//                higheruomqty = Integer.parseInt(returnArrayH[1]);
//                // picQty = ((higheruomqty));
//                HigherUOMnameId = (returnArrayH[0]);
//                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);
//
//                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//                hloweruomqty = Integer.parseInt(returnArrayL[1]);
//                //hloweruomqty = ((hloweruomqty));
//                LowerUOMnameId = (returnArrayL[0]);
//                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);
//
//
//                String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(adjTotal));
//                Adjhigheruomqty = Integer.parseInt(returnArrayHAdj[1]);
//                // picQty = ((higheruomqty));
//                AdjHigherUOMnameId = (returnArrayHAdj[0]);
//                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);
//
//                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
//                Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
//                //hloweruomqty = ((hloweruomqty));
//                AdjLowerUOMnameId = (returnArrayLAdj[0]);
//                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
//            }
//
//
////
//            if (higheruomqty == 0) {
//                tvTotalHUom.setVisibility(View.GONE);
//                tvTotalHQty.setVisibility(View.GONE);
//            } else {
//                tvTotalHUom.setVisibility(View.VISIBLE);
//                tvTotalHQty.setVisibility(View.VISIBLE);
//                tvTotalHUom.setText(HigherUOMname + " : ");
//                tvTotalHQty.setText(String.valueOf(higheruomqty));
//            }
////        }
//
//            if (hloweruomqty == 0) {
//                tvTotalLUom.setVisibility(View.GONE);
//                tvTotalLQty.setVisibility(View.GONE);
//            } else {
//                tvTotalLUom.setVisibility(View.VISIBLE);
//                tvTotalLQty.setVisibility(View.VISIBLE);
//                tvTotalLUom.setText(LowerUOMname + " : ");
//                tvTotalLQty.setText(String.valueOf(hloweruomqty));
//            }
//
//            if (isExcess()) {
//                spReason.setEnabled(true);
//                spReason.setAlpha(1f);
//            } else {
//                spReason.setEnabled(false);
//                spReason.setAlpha(0.5f);
//            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }
//
////
//    }

    private String[] getQtyDistributionBuy(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        try {
            if (Integer.parseInt(totalQty) != 0) {
                int total = Integer.parseInt(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[4] = uomList.get(i).getUpc();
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

    private String[] getLQtyDistributionBuy(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        try {
            if (Integer.parseInt(totalQty) != 0) {
                int total = Integer.parseInt(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[4] = uomList.get(i).getUpc();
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


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("back")) {
                BuyBackReturnBatchTableAdapter.update_Total_qty("0", itemId, delNumber);
                BuyBackTempReturnBatchSerialTableAdapter.deleteBatch(itemId, delNumber, PageName, "Y");


                Intent intent = new Intent();
                intent.putExtra("HuomName", "");
                intent.putExtra("Huom", "0");
                intent.putExtra("HuomVal", "0");
                intent.putExtra("Luom", "0");
                intent.putExtra("LuomName", "");
                intent.putExtra("LuomVal", "0");
                intent.putExtra("Index", String.valueOf(Index));
                intent.putExtra("PrdId", itemId);
                intent.putExtra("newQty", newEQty);
                intent.putExtra("caseElgQty", caseElgQty);
                intent.putExtra("pieceElgQty", pieceElgQty);
//                        if (imagePath != null && !imagePath.isEmpty()) {
//                            intent.putExtra("receiptImage", getImageByteArray(imagePath));
//                        }
                setResult(RESULT_OK, intent);
                finish();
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
        }
        catch (Exception ex) {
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
        if(weighingItem.equals("Y")){
            double totalReqQty = Double.parseDouble(reqHQty) + Double.parseDouble(reqLQty);
            double totalRtnQty = Double.parseDouble(tvTotalHQty.getText().toString().trim()) + Double.parseDouble(tvTotalLQty.getText().toString().trim());
            if (totalReqQty < totalRtnQty) {
                return true;
            } else {
                return false;
            }

        }else{
            int totalReqQty = Integer.parseInt(reqHQty) + Integer.parseInt(reqLQty);
            int totalRtnQty = Integer.parseInt(tvTotalHQty.getText().toString().trim()) + Integer.parseInt(tvTotalLQty.getText().toString().trim());
            if (totalReqQty < totalRtnQty) {
                return true;
            } else {
                return false;
            }

        }


    }
}