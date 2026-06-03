package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.DatePickerDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnArrayList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnbatch.OpenReturnBatchListerner;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempResReturnAddBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TotalBatchQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

public class AddBatchManualResReturnActivity extends AppCompatActivity implements DatePickerDialog.OnDateSetListener, CustomAlertDialogOld.OnAlertButtonClickListeners, OpenReturnBatchListerner {
    TextView tvActivityTitle,tvNoData,tvItemCode,tvItemName,tvSelectDate,tvTotalAMount,tvInvoiceNumber,tvElg_H_uom,tvElg_L_uom,tvElg_H_uom_id,tvElg_L_uom_id,tvCsElgQty,tvPcElgQty,tvTotalBatchQty;
    EditText etBatchName,etCSQty,etPSQty;
    RecyclerView rvBatchList;
    Button btnDone,btnAddItem;
    RelativeLayout rl_title, rlBack;
    View albView;
    String isPage, ItemName, delNoteId, delNoteName = "",weighingItem,customer_id, retType, Disc, caseElgQty, pieceElgQty, prmId, lowerReturnPrice, spec, imageAsBase64, reqHuomUPC, reqLuomUpc, payment_type, higherReturnPrice, imagePath, page, PageName, reqHQty, reqLQty, reasonName, reqHUom, reqLuomName, itemId, reqHUomName, index, reqLuomId, requestId;
    ImageView ivBack,ivCsMinus,ivCsPlus,ivPsMinus,ivPsPlus;
    CardView cvCalendar,cvInvCode,cvReason;
    private AddBatchReturnAdapter addBatchReturnAdapter;
    private ArrayList<BatchArrayListInvoice> batch_list = new ArrayList<>();
    private ArrayList<ReturnArrayList> itemList = new ArrayList<>();
    private ArrayList<SpinnerDataModel>reasonList;
    ProgressBar progressBar;
    LanguageManager languageManager;
    BroadcastReceiver broadcast_reciever;
    SpinnerAdapter reasonAdapter;
    private Spinner reasonSpinner;
    int totalReqQtyB = 0;
    double totalReqQtyBDb = 0;
    int totalReqQty = 0;
    double totalReqQtyDb = 0;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_batch_return);
        try {
            RouteItemsTableAdapter.init(this);
            RestrictedReturnBatchDataTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            TempRestrictedReturnBatchTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            TempResReturnAddBatchTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            TotalBatchQtyTableAdapter.init(this);
            TempRestrictedReturnTableAdapter.init(this);
            ReturnItemsTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            getIntentValues();
            cast();
            initValuesToViews();
            listeners();
            initCustomerRecyclerView();
            getItemDataConfirm();
            setSpinnerReasonCode();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    @Override
    public void onResume() {
        super.onResume();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            this.registerReceiver(broadcast_reciever, new IntentFilter("del_note"),Context.RECEIVER_NOT_EXPORTED);

        } else {
            this.registerReceiver(broadcast_reciever, new IntentFilter("del_note"));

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
            page = getIntent().getStringExtra("page");
            PageName = getIntent().getStringExtra("PageName");
            retType = getIntent().getStringExtra("retType");
            weighingItem = getIntent().getStringExtra("weighingItem");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    private void setSpinnerReasonCode() {
        try {
            reasonList.clear();
            ArrayList<SpinnerDataModel> list = ReasonTableAdapter.getAllReasonNew(languageManager.getLang(), PageName);
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(getResources().getString(R.string.select_return_reason));
            model.setId("0");
            reasonList.add(model);
            for (int i = 0; i < list.size(); i++) {
                SpinnerDataModel model1 = new SpinnerDataModel();
                model1.setName(list.get(i).getName());
                model1.setId(list.get(i).getId());
                reasonList.add(model1);
            }

            reasonAdapter = new SpinnerAdapter(AddBatchManualResReturnActivity.this, reasonList);
            reasonSpinner.setAdapter(reasonAdapter);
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
            model = TempResReturnAddBatchTableAdapter.getAllAddBatchData(itemId, "Y", customer_id, PageName);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchQty(model.get(i).getBatchQty());
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                data.setDelQty(model.get(i).getDelQty());
                data.setSlbSalId(model.get(i).getSlbSalId());
                data.setSalId(model.get(i).getSalId());
                data.setInvoiceNumber(model.get(i).getInvoiceNumber());
                data.setAddNewBatchFlag(model.get(i).getAddNewBatchFlag());
                data.setPrn_trn_id(model.get(i).getPrn_trn_id());
                data.setPrmId(model.get(i).getPrmId());
                data.setWeighingItem(model.get(i).getWeighingItem());
                data.setItemId(itemId);
                batch_list.add(data); //saving data into arraylist
            }
            addBatchReturnAdapter.notifyDataSetChanged();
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
            tvActivityTitle.setText(getResources().getString(R.string.enter_batch_manually));
            tvItemCode.setText(RouteItemsTableAdapter.getSingleItemCode(itemId));
            tvItemName.setText(ItemName);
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
        try {
            if (isDataChangeInAddNew()) {
                showAlertDialog("", getResources().getString(R.string.All_changes_will_be_discarded_Do_you_want_to_continue) +
                        "", getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
            } else {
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
    public boolean isNumberValid(String number) {

        return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");
    }
    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                if (isDataChangeInAddNew()) {
                    showAlertDialog("", getResources().getString(R.string.All_changes_will_be_discarded_Do_you_want_to_continue) +
                            "", getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
                } else {
                    finish();
                }

            });

            cvCalendar.setOnClickListener(v -> {
                showDatePickerDialog();
            });
            tvSelectDate.setOnClickListener(v -> {
                showDatePickerDialog();
            });
            cvInvCode.setOnClickListener(view -> {
                Intent intent = new Intent(AddBatchManualResReturnActivity.this, RestrictedReturnInvoiceNewListingActivity.class);
                intent.putExtra("isPage", "del_note");
                intent.putExtra("ItemId", itemId);
                intent.putExtra("ItemName", ItemName);
                intent.putExtra("customer_id", customer_id);
                startActivity(intent);

            });
//        ivCsPlus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                {
//
//                    if (etCSQty.getText().length() > 0) {
//                        int val = Integer.parseInt(etCSQty.getText().toString());
//                        if (val + 1 <= totalReqQty && Integer.parseInt(delNoteId) > 0) {
//                            val = val + 1;
//                            etCSQty.setText(String.valueOf(val));
//                            etCSQty.setSelection(etCSQty.getText().length());
//                        }
//
//                    } else {
//                        etCSQty.setText("0");
//
//                    }
//
//
//                }
//            }
//        });
//        ivCsMinus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                {
//
//                    if (etCSQty.getText().length() > 0) {
//                        if (Integer.parseInt(etCSQty.getText().toString().trim()) != 0) {
//                            int val = Integer.parseInt(etCSQty.getText().toString());
//                            val = val - 1;
//                            etCSQty.setText(String.valueOf(val));
//                            etCSQty.setSelection(etCSQty.getText().length());
//
//                        }
//                    } else {
//                        etCSQty.setText("0");
//                    }
//                }
//            }
//        });
            ivCsMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        if (etCSQty.getText().length() > 0) {
                            if (weighingItem.equals("N")) {
                                if (Integer.parseInt(etCSQty.getText().toString().trim()) != 0) {
                                    int val = Integer.parseInt(etCSQty.getText().toString());
                                    val = val - 1;
                                    etCSQty.setText(String.valueOf(val));
                                    etCSQty.setSelection(etCSQty.getText().length());
                                }
                            } else {
                                double currentQty = safeParseDouble(etCSQty.getText().toString().trim());
                                String uomId = tvElg_H_uom_id.getText().toString().trim();
                                double uomUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, uomId));
                                int decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getDecimalcount());

                                if (currentQty > 0) {
                                    if (currentQty - uomUpc >= 0) {
                                        currentQty -= uomUpc;
                                    } else {
                                        // If subtracting uomUpc goes below 0, just set to 0
                                        currentQty = 0;
                                    }

                                    String formattedQty = String.format(Locale.US, "%." + decimalCount + "f", currentQty);
                                    etCSQty.setText(formattedQty);
                                    etCSQty.setSelection(formattedQty.length());
                                }
                            }
                        } else {
                            etCSQty.setText("0");
                        }
                    }
                }
            });

            ivCsPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        if (etCSQty.getText().length() > 0) {
                            if (weighingItem.equals("N")) {
                                int val = Integer.parseInt(etCSQty.getText().toString());
                                if (val + 1 <= totalReqQtyB && Integer.parseInt(delNoteId) > 0) {
                                    val = val + 1;
                                    etCSQty.setText(String.valueOf(val));
                                    etCSQty.setSelection(etCSQty.getText().length());
                                }
                            } else {
                                String qtyStr = etCSQty.getText().toString().trim();
                                String uomId = tvElg_H_uom_id.getText().toString().trim();

//                            double val = Double.parseDouble(etCsRtnQty.getText().toString());
//                            if (val + 1 <= Double.parseDouble(tvCsElgQty.getText().toString()) && Integer.parseInt(delNoteId) > 0) {
//                                val = val + 1;
//                                etCsRtnQty.setText(String.valueOf(val));
//                                etCsRtnQty.setSelection(etCsRtnQty.getText().length());
//                            }
                                double currentQty = 0.0;
                                if (!qtyStr.isEmpty()) {
                                    currentQty = safeParseDouble(qtyStr);
                                }

                                double balanceQty = totalReqQtyBDb;
                                double uomUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, uomId));
                                int decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getDecimalcount());

                                // If full UOM can be added
                                if (currentQty + uomUpc <= balanceQty) {
                                    currentQty += uomUpc;
                                } else {
                                    // Add only remaining part if > 0
                                    double remaining = balanceQty - currentQty;
                                    if (remaining > 0) {
                                        currentQty += remaining;
                                    } else {
                                        currentQty = balanceQty; // Clamp to max
                                    }
                                }

                                String formattedQty = String.format(Locale.US, "%." + decimalCount + "f", currentQty);
                                etCSQty.setText(formattedQty);
                                etCSQty.setSelection(formattedQty.length());
                            }


                        } else {
                            etCSQty.setText("0");

                        }


                    }
                }
            });

            etCSQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    String input = s.toString();

                    if (weighingItem.equals("N")) {
                        // Remove leading zeroes if there are additional digits
                        if (input.startsWith("0") && input.length() > 1) {
                            etCSQty.setText(input.replaceFirst("^0+", ""));
                            etCSQty.setSelection(etCSQty.getText().length()); // Move cursor to end
                        }
                        if (input.contains(".")) {
                            // Remove decimal and warn
                            etCSQty.setText(input.replace(".", ""));
                            etCSQty.setSelection(etCSQty.getText().length());
//                        Toast.makeText(etCsRtnQty.getContext(), "Decimal quantities are not allowed for non-weighing items.", Toast.LENGTH_SHORT).show();
                        } else if (!isNumberValid(input)) {
                            etCSQty.setText("0");
                        } else {
                            if (!(etCSQty.getText().toString().equals(""))) {
                                if (!(Integer.parseInt(etCSQty.getText().toString()) <= totalReqQtyB)) {
                                    etCSQty.setText(String.valueOf(totalReqQtyB));
                                    etCSQty.setSelection(etCSQty.getText().length());
                                }

                            }
                        }
                    } else {
                        if (!(etCSQty.getText().toString().equals(""))) {
                            double csQty = safeParseDouble(etCSQty.getText().toString());

                            if (!(csQty <= totalReqQtyBDb)) {
                                etCSQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalReqQtyBDb));
                                etCSQty.setSelection(etCSQty.getText().length());
                            }

                        }
                    }
                }
            });


            broadcast_reciever = new BroadcastReceiver() {
                @Override
                public void onReceive(Context arg0, Intent intent) {
                    String action = intent.getAction();
                    if (action.equals("del_note")) {
                        delNoteId = intent.getStringExtra("del_id");
                        delNoteName = intent.getStringExtra("del_note_name");

                        tvInvoiceNumber.setText(delNoteName);

                        if (weighingItem.equals("N")) {
                            int OldHQty = 0, OldLQty = 0, retHQty = 0, retLQty = 0, retHTempQty = 0, retLTempQty = 0, newCQty = 0, newPQty = 0, newQty = 0, intupc = 0, intFinalQty = 0, intFinalCaseQty = 0, intFinalPieceQty = 0;
                            String oldHUomId = "0", oldLUomId = "0", retHUomId = "0", retLUomId = "0", retTempHUomId = "0", retTempLUomId = "0", newCHUomId = "0", newCLUomId = "0";
                            String HuomName = "", LuomName = "", HuomID = "0", LuomID = "0";
                            int totalOldQty = 0, totalRetQty = 0, totalTempQty = 0, newTotalQty = 0;
                            OldHQty = Integer.parseInt(InvoiceDetailTableAdapter.GetTransgetHUomQty(delNoteName, itemId));
                            OldLQty = Integer.parseInt(InvoiceDetailTableAdapter.GetTransgetLUomQty(delNoteName, itemId));
                            oldHUomId = InvoiceDetailTableAdapter.getUomHIDFromCode(itemId, delNoteName);
                            oldLUomId = InvoiceDetailTableAdapter.getLUomIDFromCode(itemId, delNoteName);

                            totalOldQty = (OldHQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, oldHUomId))) + (OldLQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, oldLUomId)));

                            retHQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetHRetUomQty(itemId, delNoteName));
                            retLQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetLRetUomQty(itemId, delNoteName));
                            retHUomId = SalesTransactionDetailTableAdapter.getUomHIDFromCode(itemId, delNoteName);
                            retLUomId = SalesTransactionDetailTableAdapter.getLUomIDFromCode(itemId, delNoteName);

                            totalRetQty = (retHQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, retHUomId))) + (retLQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, retLUomId)));

                            retHTempQty = Integer.parseInt(TempRestrictedReturnTableAdapter.GetHRetUomQty(itemId, delNoteName, "S"));
                            retLTempQty = Integer.parseInt(TempRestrictedReturnTableAdapter.GetLRetUomQty(itemId, delNoteName, "S"));
                            retTempHUomId = TempRestrictedReturnTableAdapter.getUomHIDFromCode(itemId, delNoteName);
                            retTempLUomId = TempRestrictedReturnTableAdapter.getLUomIDFromCode(itemId, delNoteName);

                            totalTempQty = (retHTempQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, retTempHUomId))) + (retLTempQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, retTempLUomId)));


                            newCQty = Integer.parseInt(ReturnItemsTableAdapter.getRetHUomQty(delNoteName, itemId));
                            newPQty = Integer.parseInt(ReturnItemsTableAdapter.getRetLUomQty(delNoteName, itemId));
                            newCHUomId = ReturnItemsTableAdapter.getHUomID(delNoteName, itemId);
                            newCLUomId = ReturnItemsTableAdapter.getLUomID(delNoteName, itemId);


                            newTotalQty = (newCQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, newCHUomId))) + (newPQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, newCLUomId)));
                            //intupc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_id));
                            //newQty = (newCQty * intupc) + newPQty;
                            //intFinalQty = newQty - OldQty;
//                        intFinalCaseQty = newCQty - OldHQty;
//                        intFinalPieceQty = newPQty - OldLQty;

//                        intFinalCaseQty = newCQty - retHTempQty - retHQty - OldHQty;
//                        intFinalPieceQty = newPQty - retLTempQty - retLQty - OldLQty;

//                    if(intFinalCaseQty <= 0){
//                        tvCsElgQty.setText("0");
//                    }else {
                            tvCsElgQty.setText(String.valueOf(newCQty));
//                    }
//                    if(intFinalPieceQty <= 0){
//                        tvPcElgQty.setText("0");
//                    }else {
                            tvPcElgQty.setText(String.valueOf(newPQty));
//                    }
                            HuomName = ReturnItemsTableAdapter.getHUom(delNoteName, itemId);
                            LuomName = ReturnItemsTableAdapter.getLUom(delNoteName, itemId);
                            HuomID = ReturnItemsTableAdapter.getHUomID(delNoteName, itemId);
                            LuomID = ReturnItemsTableAdapter.getLUomID(delNoteName, itemId);
                            tvElg_H_uom.setText(HuomName);
                            tvElg_H_uom.setText(HuomName);
                            tvElg_H_uom_id.setText(HuomID);
                            tvElg_L_uom_id.setText(LuomID);

                            totalReqQty = intFinalCaseQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, HuomID)) +
                                    intFinalPieceQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, LuomID));

                            int totalBatchQty = TempResReturnAddBatchTableAdapter.getTotalBatchQty(itemId, delNoteName);

                            intFinalCaseQty = newTotalQty - totalTempQty - totalRetQty - totalOldQty;


//                        tvTotalBatchQty.setText(String.valueOf(totalReqQty));
//
//                        totalReqQtyB = totalReqQty - totalBatchQty;
                            totalReqQtyB = intFinalCaseQty - totalBatchQty;

                            tvTotalBatchQty.setText(String.valueOf(totalReqQtyB));

                        } else {
                            double OldHQty = 0, OldLQty = 0, retHQty = 0, retLQty = 0, retHTempQty = 0, retLTempQty = 0, newCQty = 0, newPQty = 0, newQty = 0, intupc = 0, intFinalQty = 0, intFinalCaseQty = 0, intFinalPieceQty = 0;
                            String oldHUomId = "0", oldLUomId = "0", retHUomId = "0", retLUomId = "0", retTempHUomId = "0", retTempLUomId = "0", newCHUomId = "0", newCLUomId = "0";
                            double totalOldQty = 0, totalRetQty = 0, totalTempQty = 0, newTotalQty = 0;

                            OldHQty = Double.parseDouble(InvoiceDetailTableAdapter.GetTransgetHUomQty(delNoteName, itemId));
                            OldLQty = Double.parseDouble(InvoiceDetailTableAdapter.GetTransgetLUomQty(delNoteName, itemId));
                            oldHUomId = InvoiceDetailTableAdapter.getUomHIDFromCode(itemId, delNoteName);
                            oldLUomId = InvoiceDetailTableAdapter.getLUomIDFromCode(itemId, delNoteName);

                            totalOldQty = (OldHQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, oldHUomId))) + (OldLQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, oldLUomId)));

                            retHQty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetHRetUomQty(itemId, delNoteName));
                            retLQty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetLRetUomQty(itemId, delNoteName));
                            retHUomId = SalesTransactionDetailTableAdapter.getUomHIDFromCode(itemId, delNoteName);
                            retLUomId = SalesTransactionDetailTableAdapter.getLUomIDFromCode(itemId, delNoteName);

                            totalRetQty = (retHQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, retHUomId))) + (retLQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, retLUomId)));


                            retHTempQty = Double.parseDouble(TempRestrictedReturnTableAdapter.GetHRetUomQty(itemId, delNoteName, "S"));
                            retLTempQty = Double.parseDouble(TempRestrictedReturnTableAdapter.GetLRetUomQty(itemId, delNoteName, "S"));
                            retTempHUomId = TempRestrictedReturnTableAdapter.getUomHIDFromCode(itemId, delNoteName);
                            retTempLUomId = TempRestrictedReturnTableAdapter.getLUomIDFromCode(itemId, delNoteName);

                            totalTempQty = (retHTempQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, retTempHUomId))) + (retLTempQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, retTempLUomId)));


                            newCQty = Double.parseDouble(ReturnItemsTableAdapter.getRetHUomQty(delNoteName, itemId));
                            newPQty = Double.parseDouble(ReturnItemsTableAdapter.getRetLUomQty(delNoteName, itemId));
                            newCHUomId = ReturnItemsTableAdapter.getHUomID(delNoteName, itemId);
                            newCLUomId = ReturnItemsTableAdapter.getLUomID(delNoteName, itemId);

                            newTotalQty = (newCQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, newCHUomId))) + (newPQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, newCLUomId)));


//                        intFinalCaseQty = newCQty - retHTempQty - retHQty - OldHQty;
//                        intFinalPieceQty = newPQty - retLTempQty - retLQty - OldLQty;


                            tvCsElgQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", newCQty));
                            tvPcElgQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", newPQty));

//                    }


                            String HuomName = "", LuomName = "", HuomID = "0", LuomID = "0";

                            HuomName = ReturnItemsTableAdapter.getHUom(delNoteName, itemId);
                            LuomName = ReturnItemsTableAdapter.getLUom(delNoteName, itemId);
                            HuomID = ReturnItemsTableAdapter.getHUomID(delNoteName, itemId);
                            LuomID = ReturnItemsTableAdapter.getLUomID(delNoteName, itemId);
                            tvElg_H_uom.setText(HuomName);
                            tvElg_H_uom.setText(HuomName);
                            tvElg_H_uom_id.setText(HuomID);
                            tvElg_L_uom_id.setText(LuomID);

//                        totalReqQtyDb = intFinalCaseQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, HuomID)) +
//                                intFinalPieceQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, LuomID));
//
                            double totalBatchQty = TempResReturnAddBatchTableAdapter.getTotalBatchQtyDb(itemId, delNoteName);


//                        tvTotalBatchQty.setText(String.valueOf(totalReqQtyDb));
//                        tvTotalBatchQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalReqQtyDb));
                            intFinalCaseQty = newTotalQty - totalTempQty - totalRetQty - totalOldQty;
                            totalReqQtyBDb = intFinalCaseQty - totalBatchQty;

                            tvTotalBatchQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalReqQtyBDb));


                        }
                    }
                }
            };
            btnAddItem.setOnClickListener(view -> {
                String adjQtyText = etCSQty.getText().toString().trim();
                if (tvInvoiceNumber.getText().toString().equals(getResources().getString(R.string.select_delivery_note))) {
                    showAlertDialog(getResources().getString(R.string.alert), getString(R.string.Select_delivery_note), getResources().getString(R.string.ok), "", "", "");
                } else if (etBatchName.getText().toString().equals(getResources().getString(R.string.enter_batch_number)) || etBatchName.getText().toString().trim().equals("")) {
                    showAlertDialog(getResources().getString(R.string.alert), getString(R.string.enter_batch_number), getResources().getString(R.string.ok), "", "", "");
                } else if (tvSelectDate.getText().toString().equals("") || tvSelectDate.getText().toString().equals("dd/mm/yyyy")) {
                    showAlertDialog(getResources().getString(R.string.alert), getString(R.string.please_select_expiry_date), getResources().getString(R.string.ok), "", "", "");
                } else if (adjQtyText.isEmpty() || Double.parseDouble(adjQtyText.trim()) == 0) {
                    showAlertDialog(
                            getResources().getString(R.string.alert),
                            getString(R.string.Returnquantity_must_be_greater_than_zero),
                            getResources().getString(R.string.ok),
                            "", "", ""
                    );
                } else {
                    String batchNo, invoiceBatch, invoiceBatch1;
                    batchNo = TempResReturnAddBatchTableAdapter.IsSerialNumberExits(itemId, etBatchName.getText().toString().trim(), "Y");
                    invoiceBatch = RestrictedReturnBatchDataTableAdapter.IsBatchExits(itemId, delNoteName, "Y", etBatchName.getText().toString().trim());
                    invoiceBatch1 = TempRestrictedReturnBatchTableAdapter.IsBatchExits(itemId, delNoteName, "Y", etBatchName.getText().toString().trim());
                    if (batchNo.equals("") && invoiceBatch.equals("") && invoiceBatch1.equals("")) {
                        saveData();
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.This_batch_is_already_added), getResources().getString(R.string.ok), "", "", "");

                    }
                }


            });
            btnDone.setOnClickListener(view -> {
//            try {
                if (isDataChangeInAddNew()) {
                    if (reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                    } else {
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
                            list.setAddNewBatchFlag(batch_list.get(i).getAddNewBatchFlag());
                            list.setPrn_trn_id(batch_list.get(i).getPrn_trn_id());
                            list.setPrmId(batch_list.get(i).getPrmId());
                            list.setSpec("Y");
                            list.setWeighingItem(weighingItem);
                            list.setChecked("N");
                            list.setReqId("");
                            String invoiceNumber = batch_list.get(i).getInvoiceNumber();
                            if (weighingItem.equals("N")) {
                                int totalQty = TempResReturnAddBatchTableAdapter.getTotalBatchQty(itemId, invoiceNumber);
                                TotalBatchQtyTableAdapter.insertAllBatchDataSales(invoiceNumber, itemId, String.valueOf(totalQty));
                            } else {
                                double totalQty = TempResReturnAddBatchTableAdapter.getTotalBatchQtyDB(itemId, invoiceNumber);
                                TotalBatchQtyTableAdapter.insertAllBatchDataSales(invoiceNumber, itemId, String.valueOf(totalQty));
                            }
                            if (!batch_list.get(i).getBatchQty().equals("0"))
                                TempRestrictedReturnBatchTableAdapter.insertRestrictedAllBatchDatas(list);

                        }


                        TempResReturnAddBatchTableAdapter.deleteTempTable();

                        getItemdataNew();
                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "", null);
                }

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

    public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < batch_list.size(); i++) {
            if (!(batch_list.get(i).getBatchQty().equals("0"))) {
                return true;
            }
        }
        return false;
    }
    private void getItemdataNew() {
        try {
            ArrayList<ReturnArrayList> list = new ArrayList<>();
            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();

            String modetype = "";
            itemList.clear();
            list = TotalBatchQtyTableAdapter.getAllAddBatchData2(itemId);
            for (int i = 0; i < list.size(); i++) {
                ReturnArrayList model = new ReturnArrayList();
                //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
                model.setTransType(list.get(i).getTransactionType());
                if (languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(itemId));
                    model.setReason(ReasonTableAdapter.getSingleReasonName(reasonList.get(reasonSpinner.getSelectedItemPosition()).getId()));
                } else {
                    model.setArabicName(RouteItemsTableAdapter.getSingleArabicItemName(itemId));
                    model.setReason(ReasonTableAdapter.getSingleArabicReasonName(reasonList.get(reasonSpinner.getSelectedItemPosition()).getId()));
                }


                model.setItemId(list.get(i).getItemId());
                model.setInvoiceNo(list.get(i).getInvoiceNo());
                model.setRsn_id(reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                model.setMode("Offline");
//            model.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId));
//            model.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId));
                model.setPrn_trn_id("");
                model.setPrm_id("");
                model.setSpec("Y");
                model.setWeighing_item(weighingItem);
                model.setItem_img(list.get(i).getItem_img());
                model.setTransTypenew(PageName);
                model.setTransactionType(PageName);
                model.setEcaseqty(ReturnItemsTableAdapter.getRetHUomQty(list.get(i).getInvoiceNo(), itemId));
                model.setEpieceqty(ReturnItemsTableAdapter.getRetLUomQty(list.get(i).getInvoiceNo(), itemId));
                model.setEcaseInvqty(ReturnItemsTableAdapter.getRetHUomQty(list.get(i).getInvoiceNo(), itemId));
                model.setEpieceInvqty(ReturnItemsTableAdapter.getRetLUomQty(list.get(i).getInvoiceNo(), itemId));
                model.setElgHUom(ReturnItemsTableAdapter.getHUomID(list.get(i).getInvoiceNo(), itemId));
                model.setElgLUom(ReturnItemsTableAdapter.getLUomID(list.get(i).getInvoiceNo(), itemId));
                model.setTotalQty(list.get(i).getTotalQty());
                model.setSal_id(ReturnItemsTableAdapter.getSalID(list.get(i).getInvoiceNo()));

//            if(weighingItem.equals("N")) {
//                uomList.clear();
//                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getItemId()));
//
//                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(Integer.parseInt(list.get(i).getTotalQty())));
//                int higheruomqty = Integer.parseInt(returnArrayH[1]);
//                String VanHigherUOMname = returnArrayH[3];
//                String VanHigherUOMId = returnArrayH[0];
//
//                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//                int hloweruomqty = Integer.parseInt(returnArrayL[1]);
//                String VanLowerUOMname = returnArrayL[3];
//                String VanLowerUOMId = returnArrayL[0];
//
//
//                model.setCaseQty(String.valueOf(higheruomqty));
//                model.setPieceQty(String.valueOf(hloweruomqty));
//                model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
//                model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
//                model.setH_uom_id(VanHigherUOMId);
//                model.setL_uom_id(VanLowerUOMId);
//                model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
//                model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
//                int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//                int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//                double piecedisc = 0.0;
//                piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
//                int tot = (Huomupc * higheruomqty) +
//                        (Luomupc * hloweruomqty);
//                Double Disc = tot * piecedisc;
//                model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
//                Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())) +
//                        Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())))
//                        - Disc;
//                String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
//                model.setAmount(SubTot);
//                model.setH_uom_upc(String.valueOf(Huomupc));
//                model.setL_uom_upc(String.valueOf(Luomupc));
//            }else {
//                uomList.clear();
//                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getItemId()));
//
//                String[] returnArrayH = getQtyDistributionDB(uomList, list.get(i).getTotalQty());
//                double higheruomqty = Double.parseDouble(returnArrayH[1]);
//                String VanHigherUOMname = returnArrayH[3];
//                String VanHigherUOMId = returnArrayH[0];
//
//                String[] returnArrayL = getLQtyDistributionDB(uomList, returnArrayH[2]);
//                double hloweruomqty = Double.parseDouble(returnArrayL[1]);
//                String VanLowerUOMname = returnArrayL[3];
//                String VanLowerUOMId = returnArrayL[0];
//
//
//                model.setCaseQty(String.valueOf(higheruomqty));
//                model.setPieceQty(String.valueOf(hloweruomqty));
//                model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
//                model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
//                model.setH_uom_id(VanHigherUOMId);
//                model.setL_uom_id(VanLowerUOMId);
//                model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
//                model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
//                double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//                double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//                double piecedisc = 0.0;
//                piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
//                double tot = (Huomupc * higheruomqty) +
//                        (Luomupc * hloweruomqty);
//                Double Disc = tot * piecedisc;
//                model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
//                Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())) +
//                        Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())))
//                        - Disc;
//                String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
//                model.setAmount(SubTot);
//                model.setH_uom_upc(String.valueOf(Huomupc));
//                model.setL_uom_upc(String.valueOf(Luomupc));
//            }
                int retHTempQty = 0, retLTempQty = 0;
                int totalTempQty = 0, batchTotalQty = 0, totalAllQty = 0;
                int totalElgQty = 0;
                int higherQty = 0, lowerQty = 0;
                String elgHUomId = "0", elgLUomId = "0";
                int elgHUppc = 0, elgLUppc = 0;


                double retHTempQtyDb = 0, retLTempQtyDb = 0;
                double totalTempQtyDb = 0, batchTotalQtyDb = 0, totalAllQtyDb = 0;
                double totalElgQtyDb = 0;
                double higherQtyDb = 0, lowerQtyDb = 0;
                double elgHUppcDb = 0, elgLUppcDb = 0;

                elgHUomId = ReturnItemsTableAdapter.getHUomID(list.get(i).getInvoiceNo(), itemId);
                elgLUomId = ReturnItemsTableAdapter.getLUomID(list.get(i).getInvoiceNo(), itemId);


                String retTempHUomId = TempRestrictedReturnTableAdapter.getUomHIDFromCode(itemId, list.get(i).getInvoiceNo());
                String retTempLUomId = TempRestrictedReturnTableAdapter.getLUomIDFromCode(itemId, list.get(i).getInvoiceNo());


                String batchUomId = RouteItemsTableAdapter.getBaseUom(itemId);


                if (weighingItem.equals("N")) {
                    higherQty = Integer.parseInt(ReturnItemsTableAdapter.getRetHUomQty(list.get(i).getInvoiceNo(), itemId));
                    lowerQty = Integer.parseInt(ReturnItemsTableAdapter.getRetLUomQty(list.get(i).getInvoiceNo(), itemId));

                    elgHUppc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, elgHUomId));
                    elgLUppc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, elgLUomId));

                    totalElgQty = (higherQty * elgHUppc) + (lowerQty * elgLUppc);

                    retHTempQty = Integer.parseInt(TempRestrictedReturnTableAdapter.GetHRetUomQtyNew(itemId, list.get(i).getInvoiceNo()));
                    retLTempQty = Integer.parseInt(TempRestrictedReturnTableAdapter.GetLRetUomQtyNew(itemId, list.get(i).getInvoiceNo()));


                    int retHUppc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, retTempHUomId));
                    int retLUppc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, retTempLUomId));

                    totalTempQty = (retHTempQty * retHUppc) + (retLTempQty * retLUppc);

                    int batchUomUPc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, batchUomId));


                    int enteredQty = Integer.parseInt(list.get(i).getTotalQty());
                    batchTotalQty = enteredQty * batchUomUPc;

                    totalAllQty = totalTempQty + batchTotalQty;


                    uomList.clear();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));

                    String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalAllQty));
                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
                    String VanHigherUOMname = returnArrayH[3];
                    String VanHigherUOMId = returnArrayH[0];

                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                    String VanLowerUOMname = returnArrayL[3];
                    String VanLowerUOMId = returnArrayL[0];

                    if (totalAllQty == totalElgQty) {
                        model.setCaseQty(String.valueOf(higherQty));
                        model.setPieceQty(String.valueOf(lowerQty));
                        model.setH_uom_id(elgHUomId);
                        model.setL_uom_id(elgLUomId);
                        model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(elgHUomId));
                        model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(elgLUomId));
                        model.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId));
                        model.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId));
                        model.setConfirmFlag("N");
                        int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
                        int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
                        double piecedisc = 0.0;
                        piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
                        int tot = (Huomupc * higheruomqty) +
                                (Luomupc * hloweruomqty);
                        double Disc = tot * piecedisc;
                        model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                        Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())) +
                                Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())))
                                - Disc;
                        String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                        model.setAmount(SubTot);
                        model.setH_uom_upc(String.valueOf(Huomupc));
                        model.setL_uom_upc(String.valueOf(Luomupc));
                    } else {
                        if (elgHUomId.equals(VanHigherUOMId) && elgLUomId.equals(VanLowerUOMId)) {

                            model.setCaseQty(String.valueOf(higheruomqty));
                            model.setPieceQty(String.valueOf(hloweruomqty));
                            model.setH_uom_id(elgHUomId);
                            model.setL_uom_id(elgLUomId);
                            model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(elgHUomId));
                            model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(elgLUomId));
                            model.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId));
                            model.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId));
                            int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
                            int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
                            double piecedisc = 0.0;
                            piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
                            int tot = (Huomupc * higheruomqty) +
                                    (Luomupc * hloweruomqty);
                            double Disc = tot * piecedisc;
                            model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                            Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())) +
                                    Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())))
                                    - Disc;
                            String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                            model.setAmount(SubTot);
                            model.setH_uom_upc(String.valueOf(Huomupc));
                            model.setL_uom_upc(String.valueOf(Luomupc));

                            if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) || (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
                                model.setConfirmFlag("N");
                            } else {
                                model.setConfirmFlag("Y");
                            }

                        } else if (!elgHUomId.equals(VanHigherUOMId) && elgLUomId.equals(VanHigherUOMId)) {
                            if ((VanLowerUOMId.contains(elgHUomId) || VanLowerUOMId.contains("0")) && (VanLowerUOMId.contains(elgLUomId) || VanLowerUOMId.contains("0"))) {
                                model.setCaseQty("0");
                                model.setPieceQty(String.valueOf(higheruomqty));
                                model.setH_uom_name("");
                                model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
                                model.setH_uom_id("0");
                                model.setL_uom_id(VanHigherUOMId);

                                int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
                                int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
                                double piecedisc = 0.0;
                                piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
                                int tot = (Huomupc * 0) +
                                        (Luomupc * higheruomqty);
                                double Disc = tot * piecedisc;
                                model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                Double subTotal = (Double.parseDouble(String.valueOf(0)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())) +
                                        Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())))
                                        - Disc;
                                String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                model.setAmount(SubTot);
                                model.setH_uom_upc(String.valueOf(Huomupc));
                                model.setL_uom_upc(String.valueOf(Luomupc));

                                if (((0 <= higherQty) && (higheruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) || (Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgLUomId)))) {
                                    model.setConfirmFlag("N");
                                } else {
                                    model.setConfirmFlag("Y");
                                }
                                model.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId));
                                model.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId));

                            } else {

                                model.setCaseQty(String.valueOf(higheruomqty));
                                model.setPieceQty(String.valueOf(hloweruomqty));
                                model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
                                model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
                                model.setH_uom_id(VanHigherUOMId);
                                model.setL_uom_id(VanLowerUOMId);
                                model.setCasePrice(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId));
                                model.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId, VanLowerUOMId, customer_id, payment_type));

                                int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
                                int Luomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), VanLowerUOMId));
                                double piecedisc = 0.0;
                                piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
                                int tot = (Huomupc * higheruomqty) +
                                        (Luomupc * hloweruomqty);
                                double Disc = tot * piecedisc;
                                model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId)) +
                                        Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId, VanLowerUOMId, customer_id, payment_type)))
                                        - Disc;
                                String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                model.setAmount(SubTot);
                                model.setH_uom_upc(String.valueOf(Huomupc));
                                model.setL_uom_upc(String.valueOf(Luomupc));
                                if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) && (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
                                    model.setConfirmFlag("N");
                                } else {
                                    model.setConfirmFlag("Y");
                                }
                            }

                        } else if (elgHUomId.equals(VanLowerUOMId) && !elgLUomId.equals(VanLowerUOMId)) {

                            if ((VanHigherUOMId.contains(elgHUomId) || VanHigherUOMId.contains("0")) && (VanHigherUOMId.contains(elgLUomId) || VanHigherUOMId.contains("0"))) {
                                model.setCaseQty(String.valueOf(hloweruomqty));
                                model.setPieceQty("0");
                                model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
                                model.setL_uom_name("");
                                model.setH_uom_id(VanLowerUOMId);
                                model.setL_uom_id("0");
                                model.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId));
                                model.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId));

                                int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
                                int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
                                double piecedisc = 0.0;
                                piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
                                int tot = (Huomupc * hloweruomqty) +
                                        (Luomupc * 0);
                                double Disc = tot * piecedisc;
                                model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                Double subTotal = (Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())) +
                                        Double.parseDouble(String.valueOf(0)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())))
                                        - Disc;
                                String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                model.setAmount(SubTot);
                                model.setH_uom_upc(String.valueOf(Huomupc));
                                model.setL_uom_upc(String.valueOf(Luomupc));

                                if (((hloweruomqty <= higherQty) && (0 <= lowerQty)) && ((Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgHUomId)) || (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
                                    model.setConfirmFlag("N");
                                } else {
                                    model.setConfirmFlag("Y");
                                }
                            } else {

                                model.setCaseQty(String.valueOf(higheruomqty));
                                model.setPieceQty(String.valueOf(hloweruomqty));
                                model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
                                model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
                                model.setH_uom_id(VanHigherUOMId);
                                model.setL_uom_id(VanLowerUOMId);
                                model.setCasePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId, VanHigherUOMId, customer_id, payment_type));
                                model.setPiecePrice(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId));


                                int Huomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), VanHigherUOMId));
                                int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
                                double piecedisc = 0.0;
                                piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
                                int tot = (Huomupc * higheruomqty) +
                                        (Luomupc * hloweruomqty);
                                double Disc = tot * piecedisc;
                                model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId, VanHigherUOMId, customer_id, payment_type)) +
                                        Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId)))
                                        - Disc;
                                String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                model.setAmount(SubTot);
                                model.setH_uom_upc(String.valueOf(Huomupc));
                                model.setL_uom_upc(String.valueOf(Luomupc));
                                if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) && (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
                                    model.setConfirmFlag("N");
                                } else {
                                    model.setConfirmFlag("Y");
                                }
                            }

                        } else if (elgHUomId.equals(VanHigherUOMId) && !elgLUomId.equals(VanLowerUOMId)) {

                            model.setCaseQty(String.valueOf(higheruomqty));
                            model.setPieceQty(String.valueOf(hloweruomqty));
                            model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
                            model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
                            model.setH_uom_id(VanHigherUOMId);
                            model.setL_uom_id(VanLowerUOMId);
                            model.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId));
                            model.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId, VanLowerUOMId, customer_id, payment_type));

                            int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
                            int Luomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), VanLowerUOMId));
                            double piecedisc = 0.0;
                            piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
                            int tot = (Huomupc * higheruomqty) +
                                    (Luomupc * hloweruomqty);
                            double Disc = tot * piecedisc;
                            model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                            Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId)) +
                                    Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId, VanLowerUOMId, customer_id, payment_type)))
                                    - Disc;
                            String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                            model.setAmount(SubTot);
                            model.setH_uom_upc(String.valueOf(Huomupc));
                            model.setL_uom_upc(String.valueOf(Luomupc));
                            if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) && ((Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)) || (Integer.parseInt(VanLowerUOMId) == 0)))) {
                                model.setConfirmFlag("N");
                            } else {
                                model.setConfirmFlag("Y");
                            }
                        } else if (!elgHUomId.equals(VanHigherUOMId) && elgLUomId.equals(VanLowerUOMId)) {

                            model.setCaseQty(String.valueOf(higheruomqty));
                            model.setPieceQty(String.valueOf(hloweruomqty));
                            model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
                            model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
                            model.setH_uom_id(VanHigherUOMId);
                            model.setL_uom_id(VanLowerUOMId);
                            model.setCasePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId, VanHigherUOMId, customer_id, payment_type));
                            model.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId));

                            int Huomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), VanHigherUOMId));
                            int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
                            double piecedisc = 0.0;
                            piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
                            int tot = (Huomupc * higheruomqty) +
                                    (Luomupc * hloweruomqty);
                            double Disc = tot * piecedisc;
                            model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                            Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId, VanHigherUOMId, customer_id, payment_type)) +
                                    Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId)))
                                    - Disc;
                            String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                            model.setAmount(SubTot);
                            model.setH_uom_upc(String.valueOf(Huomupc));
                            model.setL_uom_upc(String.valueOf(Luomupc));
                            if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && (((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) || (Integer.parseInt(VanHigherUOMId) == 0)) && (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
                                model.setConfirmFlag("N");
                            } else {
                                model.setConfirmFlag("Y");
                            }
                        } else if (!elgHUomId.equals(VanHigherUOMId) && !elgLUomId.equals(VanLowerUOMId)) {

                            model.setCaseQty(String.valueOf(higheruomqty));
                            model.setPieceQty(String.valueOf(hloweruomqty));
                            model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
                            model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
                            model.setH_uom_id(VanHigherUOMId);
                            model.setL_uom_id(VanLowerUOMId);
                            model.setCasePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId, VanHigherUOMId, customer_id, payment_type));
                            model.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId, VanLowerUOMId, customer_id, payment_type));


                            int Huomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), VanHigherUOMId));
                            int Luomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), VanLowerUOMId));
                            double piecedisc = 0.0;
                            piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
                            int tot = (Huomupc * higheruomqty) +
                                    (Luomupc * hloweruomqty);
                            double Disc = tot * piecedisc;
                            model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                            Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId, VanHigherUOMId, customer_id, payment_type)) +
                                    Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId, VanLowerUOMId, customer_id, payment_type)))
                                    - Disc;
                            String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                            model.setAmount(SubTot);
                            model.setH_uom_upc(String.valueOf(Huomupc));
                            model.setL_uom_upc(String.valueOf(Luomupc));
                            if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) && (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
                                model.setConfirmFlag("N");
                            } else {
                                model.setConfirmFlag("Y");
                            }
                        }
                    }
                } else {

                    higherQtyDb = Double.parseDouble(ReturnItemsTableAdapter.getRetHUomQty(list.get(i).getInvoiceNo(), itemId));
                    lowerQtyDb = Double.parseDouble(ReturnItemsTableAdapter.getRetLUomQty(list.get(i).getInvoiceNo(), itemId));

                    elgHUppcDb = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, elgHUomId));
                    elgLUppcDb = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, elgLUomId));

                    totalElgQtyDb = (higherQtyDb * elgHUppcDb) + (lowerQtyDb * elgLUppcDb);

                    retHTempQtyDb = Double.parseDouble(TempRestrictedReturnTableAdapter.GetHRetUomQtyNew(itemId, list.get(i).getInvoiceNo()));
                    retLTempQtyDb = Double.parseDouble(TempRestrictedReturnTableAdapter.GetLRetUomQtyNew(itemId, list.get(i).getInvoiceNo()));


                    double retHUppc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, retTempHUomId));
                    double retLUppc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, retTempLUomId));

                    totalTempQtyDb = (retHTempQtyDb * retHUppc) + (retLTempQtyDb * retLUppc);

                    double batchUomUPc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, batchUomId));


                    double enteredQty = Double.parseDouble(list.get(i).getTotalQty());
                    batchTotalQtyDb = enteredQty * batchUomUPc;

                    totalAllQtyDb = totalTempQtyDb + batchTotalQtyDb;

                    uomList.clear();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getItemId()));

                    String[] returnArrayH = getQtyDistributionDB(uomList, String.valueOf(totalAllQtyDb));
                    double higheruomqty = Double.parseDouble(returnArrayH[1]);
                    String VanHigherUOMname = returnArrayH[3];
                    String VanHigherUOMId = returnArrayH[0];

                    String[] returnArrayL = getLQtyDistributionDB(uomList, returnArrayH[2]);
                    double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                    String VanLowerUOMname = returnArrayL[3];
                    String VanLowerUOMId = returnArrayL[0];


                    model.setCaseQty(String.valueOf(higheruomqty));
                    model.setPieceQty("0");
                    model.setH_uom_id(elgHUomId);
                    model.setL_uom_id("0");
                    model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(elgHUomId));
                    model.setL_uom_name("");
                    model.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId));
                    model.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId));
                    double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
                    double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
                    double piecedisc = 0.0;
                    piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
                    double tot = (Huomupc * higheruomqty) +
                            (Luomupc * hloweruomqty);
                    double Disc = tot * piecedisc;
                    model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                    Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())) +
                            Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())))
                            - Disc;
                    String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                    model.setAmount(SubTot);
                    model.setH_uom_upc(String.valueOf(Huomupc));
                    model.setL_uom_upc(String.valueOf(Luomupc));
                    if (((higheruomqty <= higherQtyDb)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)))) {
                        model.setConfirmFlag("N");
                    } else {
                        model.setConfirmFlag("Y");
                    }

//                if (totalAllQtyDb == totalElgQtyDb) {
//                    model.setCaseQty(String.valueOf(higherQtyDb));
//                    model.setPieceQty(String.valueOf(lowerQtyDb));
//                    model.setH_uom_id(elgHUomId);
//                    model.setL_uom_id(elgLUomId);
//                    model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(elgHUomId));
//                    model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(elgLUomId));
//                    model.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId));
//                    model.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId));
//                    model.setConfirmFlag("N");
//                    double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//                    double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//                    double piecedisc = 0.0;
//                    piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
//                    double tot = (Huomupc * higheruomqty) +
//                            (Luomupc * hloweruomqty);
//                    double Disc = tot * piecedisc;
//                    model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
//                    Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())) +
//                            Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())))
//                            - Disc;
//                    String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
//                    model.setAmount(SubTot);
//                    model.setH_uom_upc(String.valueOf(Huomupc));
//                    model.setL_uom_upc(String.valueOf(Luomupc));
//                }
//                else {
//                    if (elgHUomId.equals(VanHigherUOMId) && elgLUomId.equals(VanLowerUOMId)) {
//
//                        model.setCaseQty(String.valueOf(higheruomqty));
//                        model.setPieceQty(String.valueOf(hloweruomqty));
//                        model.setH_uom_id(elgHUomId);
//                        model.setL_uom_id(elgLUomId);
//                        model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(elgHUomId));
//                        model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(elgLUomId));
//                        model.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId));
//                        model.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId));
//                        double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//                        double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//                        double piecedisc = 0.0;
//                        piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
//                        double tot = (Huomupc * higheruomqty) +
//                                (Luomupc * hloweruomqty);
//                        double Disc = tot * piecedisc;
//                        model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
//                        Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())) +
//                                Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())))
//                                - Disc;
//                        String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
//                        model.setAmount(SubTot);
//                        model.setH_uom_upc(String.valueOf(Huomupc));
//                        model.setL_uom_upc(String.valueOf(Luomupc));
//
//                        if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) || (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
//                            model.setConfirmFlag("N");
//                        } else {
//                            model.setConfirmFlag("Y");
//                        }
//
//                    } else if (!elgHUomId.equals(VanHigherUOMId) && elgLUomId.equals(VanHigherUOMId)) {
//                        if((VanLowerUOMId.contains(elgHUomId) || VanLowerUOMId.contains("0")) &&  (VanLowerUOMId.contains(elgLUomId) || VanLowerUOMId.contains("0"))){
//                            model.setCaseQty("0");
//                            model.setPieceQty(String.valueOf(higheruomqty));
//                            model.setH_uom_name("");
//                            model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
//                            model.setH_uom_id("0");
//                            model.setL_uom_id(VanHigherUOMId);
//
//                            double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//                            double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//                            double piecedisc = 0.0;
//                            piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
//                            double tot = (Huomupc * 0) +
//                                    (Luomupc * higheruomqty);
//                            double Disc = tot * piecedisc;
//                            model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
//                            Double subTotal = (Double.parseDouble(String.valueOf(0)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())) +
//                                    Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())))
//                                    - Disc;
//                            String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
//                            model.setAmount(SubTot);
//                            model.setH_uom_upc(String.valueOf(Huomupc));
//                            model.setL_uom_upc(String.valueOf(Luomupc));
//
//                            if (((0.0 <= higherQty) && (higheruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) || (Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgLUomId)))) {
//                                model.setConfirmFlag("N");
//                            } else {
//                                model.setConfirmFlag("Y");
//                            }
//                            model.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId));
//                            model.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId));
//
//                        }else {
//
//                            model.setCaseQty(String.valueOf(higheruomqty));
//                            model.setPieceQty(String.valueOf(hloweruomqty));
//                            model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
//                            model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
//                            model.setH_uom_id(VanHigherUOMId);
//                            model.setL_uom_id(VanLowerUOMId);
//                            model.setCasePrice(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId));
//                            model.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId,VanLowerUOMId, customer_id,payment_type));
//
//                            double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//                            double Luomupc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), VanLowerUOMId));
//                            double piecedisc = 0.0;
//                            piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
//                            double tot = (Huomupc * higheruomqty) +
//                                    (Luomupc * hloweruomqty);
//                            double Disc = tot * piecedisc;
//                            model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
//                            Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId)) +
//                                    Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId,VanLowerUOMId, customer_id,payment_type)))
//                                    - Disc;
//                            String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
//                            model.setAmount(SubTot);
//                            model.setH_uom_upc(String.valueOf(Huomupc));
//                            model.setL_uom_upc(String.valueOf(Luomupc));
//                            if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) && (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
//                                model.setConfirmFlag("N");
//                            } else {
//                                model.setConfirmFlag("Y");
//                            }
//                        }
//
//                    } else if (elgHUomId.equals(VanLowerUOMId) && !elgLUomId.equals(VanLowerUOMId)) {
//
//                        if((VanHigherUOMId.contains(elgHUomId) || VanHigherUOMId.contains("0")) &&  (VanHigherUOMId.contains(elgLUomId) || VanHigherUOMId.contains("0"))){
//                            model.setCaseQty(String.valueOf(hloweruomqty));
//                            model.setPieceQty("0");
//                            model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
//                            model.setL_uom_name("");
//                            model.setH_uom_id(VanLowerUOMId);
//                            model.setL_uom_id("0");
//                            model.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId));
//                            model.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId));
//
//                            double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//                            double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//                            double piecedisc = 0.0;
//                            piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
//                            double tot = (Huomupc * hloweruomqty) +
//                                    (Luomupc * 0);
//                            double Disc = tot * piecedisc;
//                            model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
//                            Double subTotal = (Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())) +
//                                    Double.parseDouble(String.valueOf(0)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), list.get(i).getItemId())))
//                                    - Disc;
//                            String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
//                            model.setAmount(SubTot);
//                            model.setH_uom_upc(String.valueOf(Huomupc));
//                            model.setL_uom_upc(String.valueOf(Luomupc));
//
//                            if (((hloweruomqty <= higherQty) && (0.0 <= lowerQty)) && ((Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgHUomId)) || (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
//                                model.setConfirmFlag("N");
//                            } else {
//                                model.setConfirmFlag("Y");
//                            }
//                        }else {
//
//                            model.setCaseQty(String.valueOf(higheruomqty));
//                            model.setPieceQty(String.valueOf(hloweruomqty));
//                            model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
//                            model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
//                            model.setH_uom_id(VanHigherUOMId);
//                            model.setL_uom_id(VanLowerUOMId);
//                            model.setCasePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId,VanHigherUOMId, customer_id,payment_type));
//                            model.setPiecePrice(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId));
//
//
//                            double Huomupc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), VanHigherUOMId));
//                            double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//                            double piecedisc = 0.0;
//                            piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
//                            double tot = (Huomupc * higheruomqty) +
//                                    (Luomupc * hloweruomqty);
//                            double Disc = tot * piecedisc;
//                            model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
//                            Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId,VanHigherUOMId, customer_id,payment_type)) +
//                                    Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId)))
//                                    - Disc;
//                            String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
//                            model.setAmount(SubTot);
//                            model.setH_uom_upc(String.valueOf(Huomupc));
//                            model.setL_uom_upc(String.valueOf(Luomupc));
//                            if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) && (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
//                                model.setConfirmFlag("N");
//                            } else {
//                                model.setConfirmFlag("Y");
//                            }
//                        }
//
//                    } else if (elgHUomId.equals(VanHigherUOMId) && !elgLUomId.equals(VanLowerUOMId)) {
//
//                        model.setCaseQty(String.valueOf(higheruomqty));
//                        model.setPieceQty(String.valueOf(hloweruomqty));
//                        model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
//                        model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
//                        model.setH_uom_id(VanHigherUOMId);
//                        model.setL_uom_id(VanLowerUOMId);
//                        model.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId));
//                        model.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId,VanLowerUOMId, customer_id,payment_type));
//
//                        double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//                        double Luomupc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), VanLowerUOMId));
//                        double piecedisc = 0.0;
//                        piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
//                        double tot = (Huomupc * higheruomqty) +
//                                (Luomupc * hloweruomqty);
//                        double Disc = tot * piecedisc;
//                        model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
//                        Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(list.get(i).getInvoiceNo(), itemId)) +
//                                Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId,VanLowerUOMId, customer_id,payment_type)))
//                                - Disc;
//                        String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
//                        model.setAmount(SubTot);
//                        model.setH_uom_upc(String.valueOf(Huomupc));
//                        model.setL_uom_upc(String.valueOf(Luomupc));
//                        if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) && ((Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)) || (Integer.parseInt(VanLowerUOMId) == 0)))) {
//                            model.setConfirmFlag("N");
//                        } else {
//                            model.setConfirmFlag("Y");
//                        }
//                    }else if (!elgHUomId.equals(VanHigherUOMId) && elgLUomId.equals(VanLowerUOMId)) {
//
//                        model.setCaseQty(String.valueOf(higheruomqty));
//                        model.setPieceQty(String.valueOf(hloweruomqty));
//                        model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
//                        model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
//                        model.setH_uom_id(VanHigherUOMId);
//                        model.setL_uom_id(VanLowerUOMId);
//                        model.setCasePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId,VanHigherUOMId, customer_id,payment_type));
//                        model.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId));
//
//                        double Huomupc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), VanHigherUOMId));
//                        double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//                        double piecedisc = 0.0;
//                        piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
//                        double tot = (Huomupc * higheruomqty) +
//                                (Luomupc * hloweruomqty);
//                        double Disc = tot * piecedisc;
//                        model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
//                        Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId,VanHigherUOMId, customer_id,payment_type)) +
//                                Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(list.get(i).getInvoiceNo(), itemId)))
//                                - Disc;
//                        String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
//                        model.setAmount(SubTot);
//                        model.setH_uom_upc(String.valueOf(Huomupc));
//                        model.setL_uom_upc(String.valueOf(Luomupc));
//                        if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && (((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) || (Integer.parseInt(VanHigherUOMId) == 0)) && (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
//                            model.setConfirmFlag("N");
//                        } else {
//                            model.setConfirmFlag("Y");
//                        }
//                    }else if (!elgHUomId.equals(VanHigherUOMId) && !elgLUomId.equals(VanLowerUOMId)) {
//
//                        model.setCaseQty(String.valueOf(higheruomqty));
//                        model.setPieceQty(String.valueOf(hloweruomqty));
//                        model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
//                        model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
//                        model.setH_uom_id(VanHigherUOMId);
//                        model.setL_uom_id(VanLowerUOMId);
//                        model.setCasePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId,VanHigherUOMId, customer_id,payment_type));
//                        model.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId,VanLowerUOMId, customer_id,payment_type));
//
//
//                        double Huomupc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), VanHigherUOMId));
//                        double Luomupc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), VanLowerUOMId));
//                        double piecedisc = 0.0;
//                        piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(list.get(i).getInvoiceNo(), itemId));
//                        double tot = (Huomupc * higheruomqty) +
//                                (Luomupc * hloweruomqty);
//                        double Disc = tot * piecedisc;
//                        model.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
//                        Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId,VanHigherUOMId, customer_id,payment_type)) +
//                                Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(itemId,VanLowerUOMId, customer_id,payment_type)))
//                                - Disc;
//                        String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
//                        model.setAmount(SubTot);
//                        model.setH_uom_upc(String.valueOf(Huomupc));
//                        model.setL_uom_upc(String.valueOf(Luomupc));
//                        if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) && (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
//                            model.setConfirmFlag("N");
//                        } else {
//                            model.setConfirmFlag("Y");
//                        }
//                    }
//                }
                }


//            int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//            int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
//
//
//            model.setH_uom_upc(String.valueOf(Huomupc));
//            model.setL_uom_upc(String.valueOf(Luomupc));
                String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                if (enabled.equals("Y")) {
                    model.setIsVatEnabled("Y");
                } else {
                    model.setIsVatEnabled("N");
                }
                model.setDisc("0");
                model.setVatPercentage(RouteItemsTableAdapter.getvatpercentage(customer_id, itemId));
                modetype = ReturnItemsTableAdapter.
                        getModeType(list.get(i).getInvoiceNo(), itemId);
                if (modetype.equals("online")) {
                    model.setMode("online");
                    model.setDln_delivery_no(list.get(i).getInvoiceNo());
                } else {
                    model.setSal_id("0");
                    model.setMode("offline");
                    model.setDln_delivery_no(list.get(i).getInvoiceNo());

                }
                itemList.add(model);

            }
            for (int k = 0; k < itemList.size(); k++) {
                int itmId = TempRestrictedReturnTableAdapter.IsItemExits(itemId, itemList.get(k).getInvoiceNo(), PageName, "S");
                if (itmId == 0) {
                    TempRestrictedReturnTableAdapter.insertReturnDetail(itemList.get(k), PageName, "S");
                } else {
                    if (weighingItem.equals("N")) {
                        int batchQty = TempRestrictedReturnTableAdapter.getTotQty(itemId, itemList.get(k).getInvoiceNo(), PageName, "S");
                        int totalQty = batchQty + Integer.parseInt(itemList.get(k).getTotalQty());
//                    TempRestrictedReturnTableAdapter.updateBatchQty(itemId, String.valueOf(totalQty), itemList.get(k).getInvoiceNo(), "S");
                        TempRestrictedReturnTableAdapter.updateCasePieceQty(itemId, itemList.get(k).getCaseQty(), itemList.get(k).getPieceQty(), itemList.get(k).getH_uom_id(), itemList.get(k).getL_uom_id(), itemList.get(k).getCasePrice(), itemList.get(k).getPiecePrice(), itemList.get(k).getDiscount(), itemList.get(k).getAmount(), itemList.get(k).getConfirmFlag(), itemList.get(k).getInvoiceNo(), PageName, "S");

                    } else {
                        double batchQty = TempRestrictedReturnTableAdapter.getTotQtyDb(itemId, itemList.get(k).getInvoiceNo(), PageName, "S");
                        double totalQty = batchQty + Double.parseDouble(itemList.get(k).getTotalQty());
//                    TempRestrictedReturnTableAdapter.updateBatchQty(itemId, String.valueOf(totalQty), itemList.get(k).getInvoiceNo(), "S");
                        TempRestrictedReturnTableAdapter.updateCasePieceQty(itemId, itemList.get(k).getCaseQty(), itemList.get(k).getPieceQty(), itemList.get(k).getH_uom_id(), itemList.get(k).getL_uom_id(), itemList.get(k).getCasePrice(), itemList.get(k).getPiecePrice(), itemList.get(k).getDiscount(), itemList.get(k).getAmount(), itemList.get(k).getConfirmFlag(), itemList.get(k).getInvoiceNo(), PageName, "S");

                    }

                }
            }

            TotalBatchQtyTableAdapter.deleteTempTable();


            Intent intent = new Intent("add_return_batch");
            intent.setPackage(getPackageName());
            this.sendBroadcast(intent);
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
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

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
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

    private String[] getQtyDistributionDB(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        try {
            if (Double.parseDouble(totalQty) != 0) {
                double total = Double.parseDouble(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total / Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[4] = uomList.get(i).getUpc();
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        return returnArray;
    }

    private String[] getLQtyDistributionDB(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        try {
            if (Double.parseDouble(totalQty) != 0) {
                double total = Double.parseDouble(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[4] = uomList.get(i).getUpc();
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        return returnArray;
    }


    private void saveData() {
        try {
            String batchNumber = "", batchUomId = "0";
//        if(etBatchNumber.getText().toString().equals("")){
//            batchNumber = "BT"+ DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
//        }else {
            batchNumber = etBatchName.getText().toString().trim();
            batchUomId = RouteItemsTableAdapter.getBaseUom(itemId);
//        }
//        BatchArrayListInvoice list = new BatchArrayListInvoice();
////        list.setBatch_Date(tvSelectDate.getText().toString());
            DateTimeModel model2 = new DateTimeModel();
            model2.setValue(tvSelectDate.getText().toString());
            model2.setFromFormat(DateTimeModel.DD_M_YYYY);
            model2.setToFormat(DateTimeModel.DDMMMYYYY);
            String date = DateTimeUtils.parseTwoDateFormats(model2);
//        list.setBatch_Date(date);
//        list.setBatchQty(etCSQty.getText().toString());
//        list.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(itemId));
//        list.setItemId(itemId);
//        list.setBatch_Code(batchNumber);
//        list.setCusID(customer_id);
//        list.setRequestNumber("");
//        list.setSalesNumber(invoiceNumber);
//        list.setRetType(retType);
//        list.setDelQty("0");
//        list.setSpec("Y");
//        list.setChecked("N");
//        list.setCld_clr_id("");
//        list.setReqId("");
//        list.setPageRetType(PageName);
//        list.setBatchFlag("N");
            int prmid = 0;
            prmid = ReturnItemsTableAdapter.getprm_id(delNoteName, itemId);
            String prn_trn_id = "";
            if (prmid == 0) {
                prn_trn_id = "";
            } else {
                prn_trn_id = delNoteId + "0" + String.valueOf(prmid);
            }
            TempResReturnAddBatchTableAdapter.insertReturnBatchDataSales(itemId, batchNumber, date, etCSQty.getText().toString(), "0", batchUomId, customer_id, delNoteName, PageName, "0", delNoteId, "M", prn_trn_id, String.valueOf(prmid), weighingItem);

            tvInvoiceNumber.setText(getText(R.string.select_delivery_note));
            delNoteId = "0";
            delNoteName = "";
            totalReqQtyB = 0;
            totalReqQtyBDb = 0;
            etBatchName.setText("");
            etCSQty.setText("0");
            tvSelectDate.setText("");
            tvTotalBatchQty.setText("0");
            tvElg_H_uom.setText("");
            tvElg_L_uom.setText("");
            tvCsElgQty.setText("0");
            tvPcElgQty.setText("0");

            getItemDataConfirm();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void initCustomerRecyclerView() {
        try {
            rvBatchList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            addBatchReturnAdapter = new AddBatchReturnAdapter(this, batch_list, weighingItem);
            rvBatchList.setAdapter(addBatchReturnAdapter);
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
            tvNoData = findViewById(R.id.tv_nodata_invoice_details);
            rvBatchList = findViewById(R.id.rv_items_invoice_details);
            tvItemCode = findViewById(R.id.tv_item_code);
            tvItemName = findViewById(R.id.tv_item_name);
            tvSelectDate = findViewById(R.id.tv_date_picker);
            etBatchName = findViewById(R.id.et_batch_details);
            btnDone = findViewById(R.id.btn_done_loadin_batch);
            cvCalendar = findViewById(R.id.cv_spinner1);
            cvInvCode = findViewById(R.id.cv_del_note_return);
            cvReason = findViewById(R.id.cv_spinner3);
            ivCsMinus = findViewById(R.id.iv_minus_case_return_activity);
            ivCsPlus = findViewById(R.id.iv_plus_case_return_activity);
            ivPsMinus = findViewById(R.id.iv_minus2_case_return_activity);
            ivPsPlus = findViewById(R.id.iv_plus2_case_return_activity);
            etCSQty = findViewById(R.id.et_cs_rtnqty_value_return);
            etPSQty = findViewById(R.id.et_pc_rtnqty_value_return);
            tvTotalAMount = findViewById(R.id.tv_total_return);
            btnAddItem = findViewById(R.id.btn_add_item_return);
            tvInvoiceNumber = findViewById(R.id.tv_del_note_name_return);
            reasonSpinner = findViewById(R.id.sp_reason_code_return);
            tvElg_H_uom = findViewById(R.id.tv_H_uom_elg_name);
            tvElg_L_uom = findViewById(R.id.tv_L_uom_elg_name);
            tvElg_H_uom_id = findViewById(R.id.tv_H_uom_elg_qty_uomId);
            tvElg_L_uom_id = findViewById(R.id.tv_L_uom_elg_qty_uom_id);
            tvCsElgQty = findViewById(R.id.tv_cs_elgqty_value_return);
            tvPcElgQty = findViewById(R.id.tv_pc_elgqty_value_return);
            tvTotalBatchQty = findViewById(R.id.tv_total_batch_qtys);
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
    private void showDatePickerDialog(){

        changeLanguage("en");

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                this,
                Calendar.getInstance().get(Calendar.YEAR),
                Calendar.getInstance().get(Calendar.MONTH),
                Calendar.getInstance().get(Calendar.DAY_OF_MONTH)



        );
//        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());

        datePickerDialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialog) {
                if (languageManager.getLang().equals("ar")) {
                    changeLanguage("ar");
                }
            }
        });
        datePickerDialog.setCancelable(false);
        datePickerDialog.show();
    }

    private void changeLanguage(String langCode) {
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);
        Resources resources = this.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        configuration.setLayoutDirection(locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }

    @Override
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        if (languageManager.getLang().equals("ar")) {
            changeLanguage("ar");
        }

        String date = + dayOfMonth + "-" + (month+1) + "-" + year;
        tvSelectDate.setText(date);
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
        try {
            if (String.valueOf(tag).equals("back")) {
                TempResReturnAddBatchTableAdapter.deleteTempTable();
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

    @Override
    public void updateTotal() {

    }

    @Override
    public void updateTotalDecimal() {

    }

    @Override
    public void delete(int pos) {

    }
    private double safeParseDouble(String value) {
        if (value == null) return 0.0;
        value = value.trim();
        if (value.isEmpty() || value.equals(".")) return 0.0;
        return Double.parseDouble(value);
    }

}