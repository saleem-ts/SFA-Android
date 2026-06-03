package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;

import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnTableAdapter;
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

public class ResReturnSelectBatchActivity extends AppCompatActivity implements CustomAlertDialogOld.OnAlertButtonClickListeners,SelectReturnBatchListener {
    TextView tvActivityTitle,tvNoData,tvItemCode,tvItemName,tvBatch;
    RecyclerView rvBatchList;
    Button btnBatchManually,btnDone;
    RelativeLayout rl_title, rlBack;
    View albView;
    ImageView ivBack;
    CardView cvSpinner;
    String isPage, ItemName, delNoteId,reasonId,customer_id, retType, delNumber, Disc, caseElgQty, pieceElgQty, prmId, lowerReturnPrice, spec, imageAsBase64, reqHuomUPC, reqLuomUpc, payment_type, higherReturnPrice, imagePath, page, PageName, reqHQty, reqLQty, reasonName, reqHUom, reqLuomName, itemId, reqHUomName, index, reqLuomId, requestId,weighingItem;
    private ArrayList<BatchArrayListInvoice> batch_list = new ArrayList<>();
    private ResReturnSelectBatchAdapter resReturnSelectBatchAdapter;
    private ArrayList<SpinnerDataModel>  reasonList;
    ProgressBar progressBar;
    LanguageManager languageManager;
    String HigherUOMname = " ", HigherUOMnameId = "", sysLUom, sysLQty, approvalStatus, invoiceId;
    String LowerUOMname = " ", LowerUOMnameId = " ";
    int higheruomqty;
    int hloweruomqty;
    int totalReqQty = 0;
    String batchEdit = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_res_return_select_batch);
        try {
            ReturnBatchDataTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            RestrictedReturnBatchDataTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            TempRestrictedReturnBatchTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            TempRestrictedReturnTableAdapter.init(this);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getBatchData();
            listeners();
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
            spec = getIntent().getStringExtra("spec");

            itemId = getIntent().getStringExtra("ItemId");

            index = getIntent().getStringExtra("index");
            customer_id = getIntent().getStringExtra("customer_id");
            isPage = getIntent().getStringExtra("isPage");

            payment_type = getIntent().getStringExtra("payment_type");
            page = getIntent().getStringExtra("page");
            PageName = getIntent().getStringExtra("PageName");
            retType = getIntent().getStringExtra("retType");
            weighingItem = getIntent().getStringExtra("weighingItem");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    private void getBatchData() {
        try {
            if (page.equals("returnAdapter")) {
                getItemDataConfirm();
            } else {
                getItemData();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void getItemData() {
        try {
            batch_list.clear();
            ArrayList<BatchArrayListInvoice> model;
            model = RestrictedReturnBatchDataTableAdapter.getAllBatchDataDelNumber(itemId, "Y", customer_id);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchQty(model.get(i).getBatchQty());
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setInvoiceNumber(model.get(i).getInvoiceNumber());
                data.setInvDate(model.get(i).getInvDate());
                data.setSlbSalId(model.get(i).getSlbSalId());
                data.setSalId(model.get(i).getSalId());
                data.setInvoiceNumber(model.get(i).getInvoiceNumber());
                data.setItemId(itemId);
                data.setWeighingItem(weighingItem);
                data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                double tempReqQty = Double.parseDouble(TempRestrictedReturnBatchTableAdapter.getReqQty(model.get(i).getInvoiceNumber(), itemId, model.get(i).getSalId(), model.get(i).getBatch_Code()));
                double tempBatchQty = Double.parseDouble(TempRestrictedReturnBatchTableAdapter.getRetQty(model.get(i).getInvoiceNumber(), itemId, model.get(i).getSalId(), model.get(i).getBatch_Code()));
                double reqQty = Double.parseDouble(ReturnBatchDataTableAdapter.getReqQty(model.get(i).getInvoiceNumber(), itemId, model.get(i).getSalId(), model.get(i).getBatch_Code()));
                if (tempReqQty > 0) {
                    double diffReqQty = tempReqQty - tempBatchQty;
                    data.setDelQty(String.valueOf(diffReqQty));
                } else if (reqQty > 0) {
                    data.setDelQty(String.valueOf(reqQty));
                } else {
                    data.setDelQty(model.get(i).getDelQty());
                }
                batch_list.add(data); //saving data into arraylist
            }
            resReturnSelectBatchAdapter.notifyDataSetChanged();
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
            model = TempRestrictedReturnBatchTableAdapter.getAllBatchDataInvoiceNumber(itemId, "Y", customer_id, PageName);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchQty(model.get(i).getBatchQty());
//                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
//                data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                data.setDelQty(model.get(i).getDelQty());
                data.setSlbSalId(model.get(i).getSlbSalId());
                data.setSalId(model.get(i).getSalId());
                data.setInvoiceNumber(model.get(i).getInvoiceNumber());
                data.setInvDate(model.get(i).getInvDate());
                data.setItemId(itemId);
                batch_list.add(data); //saving data into arraylist
            }
            resReturnSelectBatchAdapter.notifyDataSetChanged();
//            updateTotal();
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
            tvActivityTitle.setText(getResources().getString(R.string.select_batch));
            tvItemCode.setText(RouteItemsTableAdapter.getSingleItemCode(itemId));
            tvItemName.setText(ItemName);
            batchEdit = RouteItemsTableAdapter.getBatchItemEnableEdit(itemId);
            if (batchEdit.equals("N")) {
                btnBatchManually.setVisibility(View.GONE);
            } else {
                btnBatchManually.setVisibility(View.VISIBLE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }
    private void listeners() {
        try {
            btnBatchManually.setOnClickListener(v -> {
                Intent intent = new Intent(ResReturnSelectBatchActivity.this, AddBatchManualResReturnActivity.class);
                intent.putExtra("PageName", PageName);
                intent.putExtra("ItemId", itemId);
                intent.putExtra("ItemName", ItemName);
                intent.putExtra("PageName", PageName);
                intent.putExtra("spec", spec);
                intent.putExtra("page", "returnHome");
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("retType", retType);
                intent.putExtra("weighingItem", weighingItem);
                startActivity(intent);
                finish();
            });
            rlBack.setOnClickListener(view -> {
                finish();
            });
            btnDone.setOnClickListener(view -> {
//            try {
                for (int i = 0; i < batch_list.size(); i++) {
                    BatchArrayListInvoice list = new BatchArrayListInvoice();
                    list.setBatch_Date(batch_list.get(i).getBatch_Date());
                    list.setBatch_Code(batch_list.get(i).getBatch_Code());
                    list.setBatch_Uom(batch_list.get(i).getBatchUomId());
                    list.setBatchQty(batch_list.get(i).getBatchQty());
                    list.setItemId(itemId);
                    list.setCusID(customer_id);
                    list.setRequestNumber(batch_list.get(i).getInvoiceNumber());
                    list.setRetType("RE");
                    list.setSalesNumber(batch_list.get(i).getInvoiceNumber());
                    list.setPageRetType(PageName);
                    list.setDelQty(batch_list.get(i).getDelQty());
                    list.setSlbSalId(batch_list.get(i).getSlbSalId());
                    list.setSalId(batch_list.get(i).getSalId());
                    list.setInvoiceNumber(batch_list.get(i).getInvoiceNumber());
                    list.setInvDate(batch_list.get(i).getInvDate());
                    list.setSpec("Y");
                    list.setChecked("N");
                    list.setReqId("");
                    list.setWeighingItem(weighingItem);
                    if (!batch_list.get(i).getBatchQty().equals("0"))
                        TempRestrictedReturnBatchTableAdapter.insertRestrictedAllBatchDatas(list);

                }
//                            } else {
//                                for (int i = 0; i < batch_list.size(); i++) {
//                                    RestrictedReturnBatchDataTableAdapter.update_Total_qty(batch_list.get(i).getBatchQty(), itemId, batch_list.get(i).getBatch_Code(), "Y");
//                                }
//                            }
//                    Intent intent = new Intent();
////                        intent.putExtra("Huom", HigherUOMnameId);
////                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
////                        intent.putExtra("Luom", LowerUOMnameId);
////                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
////                        intent.putExtra("AdjHuom", AdjHigherUOMnameId);
////                        intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
////                        intent.putExtra("AdjLuom", AdjLowerUOMnameId);
////                        intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
////                        intent.putExtra("Index", String.valueOf(index));
//                    intent.putExtra("PrdId", itemId);
////                        intent.putExtra("DelHUomName", HigherUOMname);
////                        intent.putExtra("DelLUomName", LowerUOMname);
////                        intent.putExtra("reqHuomUPC", reqHuomUPC);
////                        intent.putExtra("reqLuomUpc", reqLuomUpc);
//                    intent.putExtra("reasonId", reasonId);
//                    intent.putExtra("payment_type", payment_type);
//                    intent.putExtra("customer_id", customer_id);
//                    intent.putExtra("ItemName", ItemName);
////                        intent.putExtra("higherReturnPrice", higherReturnPrice);
////                        intent.putExtra("lowerReturnPrice", lowerReturnPrice);
//                    intent.putExtra("delNumber", delNumber);
//                    intent.putExtra("reasonName", reasonName);
//                    intent.putExtra("spec", spec);
//                    intent.putExtra("prmId", prmId);
//                    intent.putExtra("Disc", Disc);
//                    intent.putExtra("delNoteId", delNoteId);
//                    intent.putExtra("caseElgQty", caseElgQty);
//                    intent.putExtra("pieceElgQty", pieceElgQty);
//                    if(Integer.parseInt(reqHQty) <= 0 && Integer.parseInt(reqLQty) > 0){
//                        intent.putExtra("higherReturnPrice", higherReturnPrice);
//                        intent.putExtra("lowerReturnPrice", lowerReturnPrice);
//                        intent.putExtra("reqHuomUPC", reqHuomUPC);
//                        intent.putExtra("reqLuomUpc", reqLuomUpc);
//                        intent.putExtra("Huom", "0");
//                        intent.putExtra("HuomVal", String.valueOf(0));
//                        intent.putExtra("Luom", HigherUOMnameId);
//                        intent.putExtra("LuomVal", String.valueOf(higheruomqty));
//                        intent.putExtra("DelHUomName", "");
//                        intent.putExtra("DelLUomName", HigherUOMname);
//                    }else if(Integer.parseInt(reqHQty) > 0 && Integer.parseInt(reqLQty) > 0){
//                        intent.putExtra("higherReturnPrice", higherReturnPrice);
//                        intent.putExtra("lowerReturnPrice", lowerReturnPrice);
//                        intent.putExtra("reqHuomUPC", reqHuomUPC);
//                        intent.putExtra("reqLuomUpc", reqLuomUpc);
//                        intent.putExtra("Huom", HigherUOMnameId);
//                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                        intent.putExtra("Luom", LowerUOMnameId);
//                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//                        intent.putExtra("DelHUomName", HigherUOMname);
//                        intent.putExtra("DelLUomName", LowerUOMname);
//                    }else if(Integer.parseInt(reqHQty) > 0 && Integer.parseInt(reqLQty) <= 0){
//                        intent.putExtra("higherReturnPrice", higherReturnPrice);
//                        intent.putExtra("lowerReturnPrice", lowerReturnPrice);
//                        intent.putExtra("reqHuomUPC", reqHuomUPC);
//                        intent.putExtra("reqLuomUpc", "0");
//                        intent.putExtra("Huom", HigherUOMnameId);
//                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                        intent.putExtra("Luom", "0");
//                        intent.putExtra("LuomVal", String.valueOf(0));
//                        intent.putExtra("DelHUomName", HigherUOMname);
//                        intent.putExtra("DelLUomName", "");
//                    }
//                    if (imagePath != null && !imagePath.isEmpty()) {
//                        intent.putExtra("receiptImage", getImageByteArray(imagePath));
//                    }
//                    setResult(RESULT_OK, intent);
                finish();


//            } catch (Exception e) {
//                showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
//            }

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

    private void initCustomerRecyclerView() {
        try {
            rvBatchList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            resReturnSelectBatchAdapter = new ResReturnSelectBatchAdapter(this, batch_list, isPage, page, itemId, ItemName, weighingItem);
            rvBatchList.setAdapter(resReturnSelectBatchAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            tvNoData = findViewById(R.id.tv_nodata_invoice_list);
            rvBatchList = findViewById(R.id.rv_batch_list);
            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            tvBatch = findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
            btnBatchManually = findViewById(R.id.btn_batch_manually);
            btnDone = findViewById(R.id.btn_done_loadin_batch);
            cvSpinner = findViewById(R.id.cv_spinner1);
            reasonList = new ArrayList<>();
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void SelectItem(int pos, String batchCode, String batchExpDate, String elgQty,String uomId,String uom, String ItemId,String ItemName, String Spec,String isPage,String weighingItem) {
        try {

            if (isPage.equals("return_batch")) {
                Intent intent = new Intent("return_batch");
                intent.putExtra("ItemId", ItemId);
                intent.putExtra("ItemName", ItemName);
                intent.putExtra("prdCode", RouteItemsTableAdapter.getSingleItemCode(ItemId));
                intent.putExtra("batchCode", batchCode);
                intent.putExtra("batchExpDate", batchExpDate);
                intent.putExtra("elgQty", elgQty);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("spec", Spec);
                intent.putExtra("weighingItem", weighingItem);
                intent.putExtra("uom", uom);
                intent.putExtra("batchUomId", uomId);
                intent.setPackage(getPackageName());
                this.sendBroadcast(intent);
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
}