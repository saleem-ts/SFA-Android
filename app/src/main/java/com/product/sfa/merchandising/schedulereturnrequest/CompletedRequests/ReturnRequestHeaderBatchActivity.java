package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.animation.AnimationUtils;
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
import com.product.sfa.actionhistory.ReturnRequest.RRDetail.AHReturnRequestBatchSerialTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestSingleInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestTempBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class ReturnRequestHeaderBatchActivity extends AppCompact implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners  {

    View inventView;
    RelativeLayout rl1;
    ImageView ivHigherPlus,ivHigherMinus,ivLowerPlus,ivLowerMinus;
    EditText etHigherUom,etLowerUom;
    TextView tvTitle,tvNodata,tvItem,tvHigherDelQty,tvhigherSysQty,tvLowerSysQty,tvHigherSysQtyUom,tvLowerSysQtyUom,tvTotalCount,tvSpec;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private ReturnRequestHeaderBatchAdapter requestBatchAdapter;
    Button btDone;
    RelativeLayout rlHQty,rlLQty;
    TextView tvItemCode,tvItemName,tvHDelUom,tvLDelUom,tvLDelUomVal,tvItemDesc,tvHigherUom,tvLowerUom,tvTotalCaseQty,tvTotalPieceQty;
    String isPage,qtyAddedStatus="";
    String ItemId,ItemCode,ItemName,invId,InvoiceType,RequestID,spec,TransType;
    String Index;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem,sysHUom,sysHUomName,sysHQty,sysLUom,sysLQty,approvalStatus;
    String LowerUOMname =" ",LowerUOMnameId =" ",lineNumber,lowerUpc,higherUpc;
    double higheruomqty;
    double hloweruomqty;

    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,reasonId="";
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ",totalPiece;
    double Adjhigheruomqty;
    double Adjhloweruomqty ;
    Spinner sp_Reason;
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    RecyclerView rvItems;
    double totalCount=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {

            SalesBatchTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            ReturnRequestSingleInvoiceBatchTableAdapter.init(this);
            ReturnRequestTempBatchTableAdapter.init(this);
            AHReturnRequestBatchSerialTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_return_request_header_batch);
            getIntentValues();
            cast();
            initItemsRecylerView(0);
            initValuesToViews();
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

        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemId")) {
            ItemId = getIntent().getStringExtra("ItemId");
            ItemName = getIntent().getStringExtra("ItemName");
            ItemCode = getIntent().getStringExtra("ItemCode");
            sysHQty = getIntent().getStringExtra("Hqty");
            sysLQty = getIntent().getStringExtra("Lqty");
            sysHUom = (getIntent().getStringExtra("Huom"));
            sysLUom = (getIntent().getStringExtra("Luom"));
            Index = (getIntent().getStringExtra("Index"));
            invId = (getIntent().getStringExtra("invId"));
            InvoiceType = (getIntent().getStringExtra("invoicetype"));
            RequestID = (getIntent().getStringExtra("RequestID"));
            spec = (getIntent().getStringExtra("spec"));
            TransType = (getIntent().getStringExtra("TransType"));
        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onResume() {
        try {
            super.onResume();
            getItemData();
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
            rlHQty = findViewById(R.id.rl_case_qty);
            rlLQty = findViewById(R.id.rl_return_qty2);
            tvSpec = findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvItem = findViewById(R.id.tv_item);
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
            tvTitle.setText(getResources().getString(R.string.return_request_batch_detail));
            tvItemName.setText(ItemName);
            tvItemCode.setText(ItemCode);
            if (spec.equals("Y")) {
                tvSpec.setVisibility(View.VISIBLE);
                tvSpec.setText(R.string.batch);
                tvItem.setText(R.string.Batch_No_Exp);
                tvSpec.setBackground(getResources().getDrawable(R.drawable.batch_bg));
            } else {
                tvSpec.setVisibility(View.VISIBLE);
                tvSpec.setText(R.string.serial);
                tvItem.setText(R.string.serial_no);
                tvSpec.setBackground(getResources().getDrawable(R.drawable.batch_serial));
            }

            higherUpc = RouteItemsSelUOMTableAdapter.getUPC(ItemId, sysHUom);
            lowerUpc = RouteItemsSelUOMTableAdapter.getUPC(ItemId, sysLUom);
            totalPiece = String.valueOf((Double.parseDouble(sysHQty) * Integer.parseInt(higherUpc)) + (Double.parseDouble(sysLQty) * Integer.parseInt(lowerUpc)));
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
            double totalQty = 0, totalQtyLower = 0;
            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            if (!higherqty.equals("") && Double.parseDouble(higherqty) > 0) {
                totalQty = Double.parseDouble(higherqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));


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
            if (!lowerQty.equals("") && Double.parseDouble(lowerQty) > 0) {
                totalQtyLower = Double.parseDouble(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLUom));


                tvTotalPieceQty.setVisibility(View.VISIBLE);

                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLUom) + " - " + lowerQty);

//            if (sysLuomId.equals(uomId)) {
//
//                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " +lowerQty);
//            } else {

                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLUom) + " - " + lowerQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLUom) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


//            }

            } else {
                tvTotalPieceQty.setVisibility(View.GONE);
            }
            totalCount = totalQty + totalQtyLower;
            if (totalCount > 0) {
                tvTotalCount.setVisibility(View.VISIBLE);
                tvTotalCount.setText(getResources().getString(R.string.total_qty) + " " + String.valueOf(totalCount));
            } else {
                tvTotalCount.setVisibility(View.GONE);
            }

            initItemsRecylerView(totalCount);
            Log.d("etHigherUom", String.valueOf(etHigherUom.getText()));
            Log.d("etLowerUom", String.valueOf(etLowerUom.getText()));
            if ((String.valueOf(etHigherUom.getText()).equals("0") || String.valueOf(etHigherUom.getText()).equals("")) && (String.valueOf(etLowerUom.getText()).equals("") || String.valueOf(etLowerUom.getText()).equals("0")))
                getItemData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private int getIndex(Spinner spinner, String myString){
        for (int i=0;i<spinner.getCount();i++){
            //if (spinner.getItemAtPosition(i).toString().equalsIgnoreCase(myString)){
            if(spReasonList.get(i).getId().equals(myString)){
                return i;
            }
        }
        return 0;
    }
    private void listner(){
        try {
            rl1.setOnClickListener(view -> {
                finish();
            });

            btDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });
            ivHigherPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        if (etHigherUom.getText().length() > 0) {
                            double val = Double.parseDouble(etHigherUom.getText().toString());
                            if (etLowerUom.getText().length() > 0) {
                                double pieceVal = Double.parseDouble(etLowerUom.getText().toString());
                                double vsPieceVal = Double.parseDouble(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                                if (((Double.parseDouble(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
                                    val = val + 1;
                                    etHigherUom.setText(String.valueOf(val));


                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                            getResources().getString(R.string.ok), "", "", "");
                                }
                            } else {
                                if (((Double.parseDouble(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= Double.parseDouble(totalPiece))) {
                                    val = val + 1;
                                    etHigherUom.setText(String.valueOf(val));
                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                            getResources().getString(R.string.ok), "", "", "");
                                }
                            }
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                        } else {
                            if (etLowerUom.getText().length() > 0) {
                                double pieceVal = Double.parseDouble(etLowerUom.getText().toString());
                                double vsPieceVal = Double.parseDouble(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                                if (((Double.parseDouble("1") * Integer.parseInt(higherUpc)) <= vsPieceVal)) {
                                    etHigherUom.setText("1");


                                } else {
                                    // customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                            getResources().getString(R.string.ok), "", "", "");
                                }
                            } else {
                                etHigherUom.setText("1");
                                double newVal = Double.parseDouble(etHigherUom.getText().toString());
                                if (((Double.parseDouble(String.valueOf(newVal)) * Integer.parseInt(higherUpc)) <= Double.parseDouble(totalPiece))) {
//                                newVal = newVal + 1;
//                                holder.etCaseQty.setText(String.valueOf(newVal));

                                } else {
                                    //customToastCall("Entered qty is greater than Van Stock!..", false, 0);
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                            getResources().getString(R.string.ok), "", "", "");
                                    etHigherUom.setText("");
                                }
                            }
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                        }

                    }
                }
            });
            ivHigherMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (etHigherUom.getText().length() > 0) {

                            double val = Double.parseDouble(etHigherUom.getText().toString());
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
                        } else {
                            etHigherUom.setText("");
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                        }
                    }
                }
            });

            ivLowerPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (etLowerUom.getText().length() > 0) {
                            double val = Double.parseDouble(etLowerUom.getText().toString());
                            if (etHigherUom.getText().length() > 0) {
                                double caseVal = Double.parseDouble(etHigherUom.getText().toString());
                                double pieceVsTot = Double.parseDouble(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
                                if (((Double.parseDouble(String.valueOf(val + 1)) * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {
                                    val = val + 1;
                                    etLowerUom.setText(String.valueOf(val));


                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                            getResources().getString(R.string.ok), "", "", "");
                                }
                            } else {
                                if ((Double.parseDouble(String.valueOf(val)) < Double.parseDouble(totalPiece))) {
                                    val = val + 1;
                                    etLowerUom.setText(String.valueOf(val));

                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                            getResources().getString(R.string.ok), "", "", "");
                                }
                            }
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
//
                        } else {
                            if (etHigherUom.getText().length() > 0) {
                                double caseVal = Double.parseDouble(etHigherUom.getText().toString());
                                double pieceVsTot = Double.parseDouble(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
                                if (((Double.parseDouble("1") * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {
                                    etLowerUom.setText(String.valueOf(1));
                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                            getResources().getString(R.string.ok), "", "", "");
                                }
                            } else {

                                etLowerUom.setText(String.valueOf(1));
                                double newPieceVal = Double.parseDouble(etLowerUom.getText().toString());
                                if (((Double.parseDouble(String.valueOf(newPieceVal)) * Integer.parseInt(lowerUpc)) <= Double.parseDouble(totalPiece))) {

                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                            getResources().getString(R.string.ok), "", "", "");
                                    etLowerUom.setText("");
                                }
                            }
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                        }
                    }
                }
            });

            ivLowerMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (etLowerUom.getText().length() > 0) {
                            double val = Double.parseDouble(etLowerUom.getText().toString());
                            if (val > 0) {
                                val = val - 1;
                                if (val == 0) {
                                    etLowerUom.setText("");
                                } else {
                                    etLowerUom.setText(String.valueOf(val));
                                }

                            }
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
                        } else {
                            etLowerUom.setText("");
                            updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());

                        }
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
                    if (etHigherUom.getText().toString().equals("")) {

                    } else if (!etLowerUom.getText().toString().equals("") && Double.parseDouble(etLowerUom.getText().toString()) > 0) {
                        double pieceVal = Double.parseDouble(etLowerUom.getText().toString());
                        double caseValVs = Double.parseDouble(totalPiece) - pieceVal * (Integer.parseInt(lowerUpc));
                        if (((Double.parseDouble(String.valueOf(etHigherUom.getText().toString())) * Integer.parseInt(higherUpc)) <= caseValVs)) {

                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                    getResources().getString(R.string.ok), "", "", "");
                            //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                            etHigherUom.setText("");
                            etHigherUom.setSelection(etHigherUom.getText().length());
                        }


                    } else if (((Double.parseDouble(String.valueOf(etHigherUom.getText().toString())) * Integer.parseInt(higherUpc)) <= Double.parseDouble(totalPiece))) {
                    } else if (((Double.parseDouble(String.valueOf(etHigherUom.getText().toString())) * Integer.parseInt(higherUpc)) > Double.parseDouble(totalPiece))) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                getResources().getString(R.string.ok), "", "", "");
                        //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();

                        etHigherUom.setText("");
                        etHigherUom.setSelection(etHigherUom.getText().length());

                    } else {

                    }
                    updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());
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
                    if (etLowerUom.getText().toString().equals("")) {
                    } else if (!etHigherUom.getText().toString().equals("") && Double.parseDouble(etHigherUom.getText().toString()) > 0) {
                        double VsPieceVal = Double.parseDouble(totalPiece) - (Double.parseDouble(etHigherUom.getText().toString()) * Integer.parseInt(higherUpc));
                        if (((Double.parseDouble(String.valueOf(etLowerUom.getText().toString())) * Integer.parseInt(lowerUpc)) <= VsPieceVal)) {


                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                    getResources().getString(R.string.ok), "", "", "");
                            etLowerUom.setText("");
                            etLowerUom.setSelection(etLowerUom.getText().length());

                        }
                    } else if ((((Double.parseDouble(etLowerUom.getText().toString())) * Integer.parseInt(lowerUpc)) < Double.parseDouble(totalPiece))) {


                    } else if ((Double.parseDouble(etLowerUom.getText().toString()) * Integer.parseInt(lowerUpc)) > Double.parseDouble(totalPiece)) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.maximum_eligible_qty_is_reached),
                                getResources().getString(R.string.ok), "", "", "");

                        etLowerUom.setText("");
                        etLowerUom.setSelection(etLowerUom.getText().length());
                    } else {

                    }
                    updateTotalPieces(etHigherUom.getText().toString(), etLowerUom.getText().toString());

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

    public Boolean getTotalBatchQty(String uomUpc) {
        double totalQty = 0;
        for (int i = 0; i < batch_list.size(); i++) {
            totalQty = totalQty + Double.parseDouble(batch_list.get(i).getLiQty());
        }
        if (totalQty % Integer.parseInt(uomUpc) == 0) {
            return true;
        } else {
            return false;
        }

    }
    public Boolean getTotalCount() {
        double totalQty = 0;
        for (int i = 0; i < batch_list.size(); i++) {
            totalQty = totalQty + Double.parseDouble(batch_list.get(i).getLiQty());
        }
        if (totalQty == totalCount) {
            return true;
        } else {
            return false;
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
    public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < batch_list.size(); i++) {
            if (!((batch_list.get(i).getAdjQty().equals("0.000")) || (batch_list.get(i).getAdjQty().equals("0")))) {
                return true;
            }
        }
        return false;
    }


    private void getItemData() {

        try {
            batch_list.clear();
            if (InvoiceType.equals("M")) {
                ArrayList<BatchArrayList> model = ReturnRequestTempBatchTableAdapter.getMulIvoiceBatchData(ItemId, RequestID);
                for (int i = 0; i < model.size(); i++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(model.get(i).getBatch_Code());
                    data.setBatch_Date(model.get(i).getBatch_Date());
                    data.setBatchUomId(model.get(i).getBatch_Uom());
                    data.setItemId(model.get(i).getItemId());
                    data.setBatchQty(model.get(i).getBatchQty());
                    if (model.get(i).getBatch_Uom().equals("")) {
                        data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
                    } else {
                        data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                    }

                    batch_list.add(data); //saving data into arraylist
                }
                requestBatchAdapter.notifyDataSetChanged();
            } else {
                if (invId.equals("0") || invId.equals("")) {
//                ArrayList<BatchArrayList> model = AHReturnRequestBatchSerialTableAdapter.getBatchData(ItemId);
                    ArrayList<BatchArrayList> model = ReturnRequestTempBatchTableAdapter.getBatchData(ItemId);
                    for (int i = 0; i < model.size(); i++) {
                        BatchArrayList data = new BatchArrayList();
                        data.setBatch_Code(model.get(i).getBatch_Code());
                        data.setBatch_Date(model.get(i).getBatch_Date());
                        data.setBatchUomId(model.get(i).getBatch_Uom());
                        data.setItemId(model.get(i).getItemId());
                        data.setBatchQty(model.get(i).getBatchQty());
                        if (model.get(i).getBatch_Uom().equals("")) {
                            data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
                        } else {
                            data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                        }

                        batch_list.add(data); //saving data into arraylist
                    }
                    requestBatchAdapter.notifyDataSetChanged();
                } else {
                    ArrayList<BatchArrayList> model = ReturnRequestTempBatchTableAdapter.getBatchData(ItemId, invId, TransType);
//                ArrayList<BatchArrayList> model = AHReturnRequestBatchSerialTableAdapter.getBatchData(ItemId, invId);
                    for (int i = 0; i < model.size(); i++) {
                        BatchArrayList data = new BatchArrayList();
                        data.setBatch_Code(model.get(i).getBatch_Code());
                        data.setBatch_Date(model.get(i).getBatch_Date());
                        data.setBatchUomId(model.get(i).getBatch_Uom());
                        data.setItemId(model.get(i).getItemId());
                        data.setBatchQty(model.get(i).getBatchQty());
                        if (model.get(i).getBatch_Uom().equals("")) {
                            data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
                        } else {
                            data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                        }

                        batch_list.add(data); //saving data into arraylist
                    }
                    requestBatchAdapter.notifyDataSetChanged();
                }
            }


            updateTotal();
//        }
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
                hQty = Double.parseDouble(etHigherUom.getText().toString());
            }
            if (etLowerUom.getText().toString().equals("")) {
                lQty = 0;
            } else {
                lQty = Double.parseDouble(etLowerUom.getText().toString());
            }
            if (hQty > 0 || lQty > 0) {
                qtyAddedStatus = "Y";
            } else {
                qtyAddedStatus = "N";
            }
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            requestBatchAdapter = new ReturnRequestHeaderBatchAdapter(this, batch_list, weighingItem, isPage, qtyAddedStatus, totalQty, spec);
            rvItems.setAdapter(requestBatchAdapter);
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
    public void updateTotal() {
//        if(!sysHQty.equals("0")) {
//            tvHDelUom.setVisibility(View.VISIBLE);
//            tvHigherDelQty.setVisibility(View.VISIBLE);
//            tvHDelUom.setText(ItemsUOMTableAdapter.getUomNameFromID(sysHUom) + " : ");
//            tvHigherDelQty.setText(String.valueOf(sysHQty));
//        }
//        if(!sysLQty.equals("0")) {
//            tvLDelUom.setVisibility(View.VISIBLE);
//            tvLDelUomVal.setVisibility(View.VISIBLE);
//            tvLDelUom.setText(ItemsUOMTableAdapter.getUomNameFromID(sysLUom) + " : ");
//            tvLDelUomVal.setText(String.valueOf(sysLQty));
//        }
//        try {
        // sp_Reason.setSelection(0);
        try {
            String upc = "";
            String uomName = "";
            double total = 0;
            double adjTotal = 0;
            double picQtyAdj = 0, picLowerAdj = 0;
            double picQty = 0, picLowerQty = 0;
//
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Double.parseDouble(batch_list.get(i).getBatchQty());
//            adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
                batch_list.get(i).getBatchQty();
            }
            tvHigherDelQty.setText(String.valueOf(total));

            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
            uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
            if (sysHUom.equals(uomId)) {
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
                int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
                picQty = total / uomUpc;
                picLowerQty = total % uomUpc;
                picQtyAdj = adjTotal / uomUpc;
                picLowerAdj = adjTotal % uomUpc;
                higheruomqty = picQty;
                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(sysHUom);
                HigherUOMnameId = sysHUom;
                hloweruomqty = picLowerQty;
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(sysLUom);
                LowerUOMnameId = sysLUom;
                Adjhigheruomqty = picQtyAdj;
                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(sysHUom);
                AdjHigherUOMnameId = sysHUom;

                Adjhloweruomqty = picLowerAdj;
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(LowerUOMname);
                AdjLowerUOMnameId = sysLUom;

            }
            if (higheruomqty == 0) {
                tvHDelUom.setVisibility(View.GONE);
                tvHigherDelQty.setVisibility(View.GONE);
            } else {
                tvHDelUom.setVisibility(View.VISIBLE);
                tvHigherDelQty.setVisibility(View.VISIBLE);
                tvHDelUom.setText(HigherUOMname + " : ");
                tvHigherDelQty.setText(String.valueOf(higheruomqty));
            }
            if (hloweruomqty == 0) {
                tvLDelUom.setVisibility(View.GONE);
                tvLDelUomVal.setVisibility(View.GONE);
            } else {
                tvLDelUom.setVisibility(View.VISIBLE);
                tvLDelUomVal.setVisibility(View.VISIBLE);
                tvLDelUom.setText(LowerUOMname + " : ");
                tvLDelUomVal.setText(String.valueOf(hloweruomqty));
            }

//        if (!isDataChangeInAddNew()) {
//            sp_Reason.setEnabled(false);
//            sp_Reason.setAlpha(0.5f);
//        } else {
//            sp_Reason.setEnabled(true);
//            sp_Reason.setAlpha(1.0f);
//        }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void updateTotalDecimal() {
//        try {
//
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }


    }


    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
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
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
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
//            data.setAdjQty(model.get(i).getAdjQty());]
//            data.setLiQty(model.get(i).getLiQty());
//            batch_list.add(data); //saving data into arraylist
//        }
//        deliveryEditAdapter.notifyDataSetChanged(); //notify to the adapater
//
//    }
}