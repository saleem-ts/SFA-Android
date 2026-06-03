package com.product.sfa.inventory.inventoryreconfirmation.serial;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.serialListener;
import com.product.sfa.inventory.coupons.copuonReturn.SerialListener;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmBatchTableAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmTempBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.ArrayList;
import java.util.Random;

public class InvAddSerialFragment  extends DialogFragmentChild implements  CustomAlertDialog.OnAlertButtonClickListeners {

    Button btnCancel, btnConfirm;
    View view;
    TextView tv_confirm, tvComments;
    EditText etSerialNo;
    String itemId,requestId,PageName,prdCode,index;
    LanguageManager languageManager;
    serialListener listener;


    //  RemarkDialogFragmentListener listeners;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        languageManager = new LanguageManager(context);
        listener=(serialListener) context;
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }

    @Override
    public void onDestroy() {
        //  listeners = null;
        super.onDestroy();

    }

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        TempOpenReturnBatchTableAdapter.init(getContext());
        view = inflater.inflate(R.layout.fragment_add_serial, container, false);
        Bundle bundle = getArguments();
        itemId = bundle.getString("itemId", "");
        prdCode = bundle.getString("prdCode");
        index = bundle.getString("index");
//        PageName = bundle.getString("PageName", "");
        btnCancel = view.findViewById(R.id.btn_cancel_batch);
        btnConfirm = view.findViewById(R.id.btn_confirm_batch);
        tv_confirm = view.findViewById(R.id.tv_confirm);
        etSerialNo = view.findViewById(R.id.et_serial_number);

        btnConfirm.setOnClickListener(view -> {
            int batchNo;
            batchNo = InvReconfirmBatchTableAdapter.IsBatchNumberExits(itemId,etSerialNo.getText().toString());
            if(batchNo == 0) {

                if (etSerialNo.getText().toString().equals("")) {
                    showAlertDialog(getResources().getString(R.string.alert), getString(R.string.Enter_Serial_Number), getResources().getString(R.string.ok), "", "", "");
                }  else if (etSerialNo.getText().toString().equals("") || etSerialNo.getText().toString().equals("0")) {
                    showAlertDialog(getResources().getString(R.string.alert), getString(R.string.enter_physical_stock), getResources().getString(R.string.ok), "", "", "");
                } else {

                    BatchArrayList list = new BatchArrayList();
                    long timestamp = System.currentTimeMillis();
                    int randomNum = new Random().nextInt(1000);
                    long uniqueNumber = timestamp * 1000 + randomNum;
                    list.setBatchNumber(etSerialNo.getText().toString());
                    list.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(itemId));
                    list.setPhy_stk("1");
                    list.setAdj_Qty("1");
                    list.setBatchQty("1");
                    list.setItemId(itemId);
                    list.setDsp_serial_id(String.valueOf(uniqueNumber));
                    list.setIsChecked("Y");
                    list.setSpec("S");
                    list.setNewBatch_flag("Y");
                    list.setAdd_status("N");

                    String PhyStk=list.getPhy_stk();
                    String batchno=list.getBatchNumber();
                    String batchuom=list.getBatch_Uom();
                    String checked="Y";

                   // TempSerialAdjustTableAdapter.insertNewlyBatchDataInvReconfirm(list);
                    TempSerialAdjustTableAdapter.insertAllBatchDataInvReconfirmNw(itemId,etSerialNo.getText().toString(),"S","Y");

                    InvReconfirmBatchTableAdapter.insertStkBatchData(list);
//                    InvReconfirmTempBatchTableAdapter.insertStkBatchData2(itemId,batchno,list.getBatch_Date(),list.getBatch_Uom(),PhyStk,list.getDsp_serial_id(),"S");
                 listener.SerialData();
                    dismiss();
                }
            }else {
                showAlertDialog(getString(R.string.Alert), getString(R.string.this_serial_is_already_added), getString(R.string.ok), "", "","");

            }


        });
        btnCancel.setOnClickListener(view -> dismiss());
        return view;
    }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(getContext())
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
}
