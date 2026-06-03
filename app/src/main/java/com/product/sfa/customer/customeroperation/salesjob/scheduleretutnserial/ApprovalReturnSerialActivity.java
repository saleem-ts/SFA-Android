package com.product.sfa.customer.customeroperation.salesjob.scheduleretutnserial;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnserial.ReturnSerialListener;
import com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch.ReturnBatchListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchTableAdapter;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempScheduledReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnBatchSerialDataTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ApprovalReturnSerialActivity extends AppCompatActivity implements ReturnBatchListener, ReturnSerialListener,CustomAlertDialogOld.OnAlertButtonClickListeners {

    RelativeLayout rl_Back,rlSerialWise;
    RecyclerView rvSerialBatch;
    TextView tvActivityTittle, tvItemCode, tvItemName, tvCategory,tvReqHQTy, tvReqLQty, tvReqHUom, tvReqLUom,tvRtnHUom,tvRtnHQty,tvRtnLUom,tvRtnLQty,tvTotalReqQty, tvTotalHUom, tvTotalHQty, tvTotalLUom, tvTotalLQty,tvSelectReason;
    View inventView;
    ImageView iv_un_checked;
    String Checked="N",isPage;
    Button btn_Done;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    CardView cvSelectReason;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    String spec,itemId,itemCode,itemName,reqHUomName,index,requestNumber,invoiceId,reqHUom,reqLuomName,reqLuomId,reqHQty,reqLQty,customer_id,requestId,PageName,weighing_item,invNumber,TransType;

    // private ArrayList<SerialBatchDataModel> serial_batch_List = new ArrayList<>();
    private ApprovalReturnSerialAdapter serial_batch_Adapter;
    String HigherUOMname =" ",HigherUOMnameAdj =" ",sysHigherQty,sysLowerQty,sysHigherUom,sysLowerUom,sysHigherUomName;
    String HigherUOMnameid =" ",HigherUOMnameidAdj =" ",reasonId="";
    String LowerUOMname =" ",LowerUOMnameAdj =" ";
    String LowerUOMnameid =" ",LowerUOMnameidAdj =" ";
    int higheruomqty,higheruomqtyAdj;
    int hloweruomqty,hloweruomqtyAdj;
    String[] batchCode = {"B123456","B657899"};
    String[] batchDate = {"12/12/2023","1/1/2023"};
    String[] checked = {"N","N"};
    public ProgressBar progressBar;

    private Spinner spReason;
    private ArrayList<SpinnerDataModel> spinnerReason;
    SpinnerAdapter spinnerReasonAdapter;
    LinearLayout ll_excessQty;
    int totalReqQty = 0;

    int picQtyL = 0;
    int picQtyH = 0;
    int picQty = 0;
    LanguageManager languageManager;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            ReturnBatchDataTableAdapter.init(this);
            ScheduledReturnBatchSerialDataTableAdapter.init(this);
            TempScheduledReturnBatchTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            TempSerialReturnTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            setContentView(R.layout.activity_approval_return_serial);
            TempSerialReturnTableAdapter.deleteTempTable();
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecyclerView();
            lisners();
            ArrayList<BatchArrayList> model = TempScheduledReturnBatchTableAdapter.getAllBatchDataNewCheckedData(itemId, requestNumber, "S", TransType);
            TempSerialReturnTableAdapter.insertSceduledReturnAllBatchDatas(model);
            rvSerialBatch.scrollToPosition(0);
            getRequestHeaderDataPagination(1, "normal");
            // getRequestHeaderData();
            setSpinnerReason();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
                if (languageManager.getLang().equals("en"))
                    data.setName(location.get(i).getName());
                else
                    data.setName(location.get(i).getArabic_name());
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
    private int getIndex(Spinner spinner, String myString){
        try {
            for (int i = 0; i < spinner.getCount(); i++) {
                //if (spinner.getItemAtPosition(i).toString().equalsIgnoreCase(myString)){
                if (spinnerReason.get(i).getId().equals(myString)) {
                    return i;
                }
            }
        }catch (Exception ex) {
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
            rl_Back = inventView.findViewById(R.id.rl_back);
            tvActivityTittle = inventView.findViewById(R.id.tv_activity_title);
            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
            tvCategory = findViewById(R.id.tv_trans_type_load_in_details_adapter);
            rlSerialWise = findViewById(R.id.rl_add_serial_data);
            iv_un_checked = findViewById(R.id.iv_un_checked);
            btn_Done = findViewById(R.id.btn_done_loadin_batch);
            tvReqHQTy = findViewById(R.id.tvUOMval);
            tvReqHUom = findViewById(R.id.tvUom);
            tvReqLUom = findViewById(R.id.tvLUom);
            tvReqLQty = findViewById(R.id.tvLUOMval);
            tvRtnHUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvRtnHQty = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvRtnLUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvRtnLQty = findViewById(R.id.tv_total_load_qty_Uom_count1);
            tvTotalHUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvTotalHQty = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvTotalLUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvTotalLQty = findViewById(R.id.tv_total_load_qty_Uom_count1);
            tvTotalReqQty = findViewById(R.id.tv_total_batch_qtys);
            tvSelectReason = findViewById(R.id.tv_select_reason);
            cvSelectReason = findViewById(R.id.cv_spinner_loc);
            spinnerReason = new ArrayList<>();
            progressBar = new ProgressBar(this);
            spReason = findViewById(R.id.sp_reason);
            languageManager = new LanguageManager(this);
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }

    private void getIntentValues() {
        try {
            if (getIntent().hasExtra("ItemName")) {
                itemName = getIntent().getStringExtra("ItemName");
                itemCode = getIntent().getStringExtra("ItemCode");
                spec = getIntent().getStringExtra("Spec");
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
                PageName = getIntent().getStringExtra("PageName");
                invNumber = getIntent().getStringExtra("invNumber");
                TransType = getIntent().getStringExtra("TransType");
            } else {
                throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
            }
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
            tvActivityTittle.setText(getResources().getString(R.string.Serial_Detail));
            tvItemCode.setText(itemCode);
            tvItemName.setText(itemName);
            tvReqHUom.setText(reqHUomName);
            tvReqHQTy.setText(reqHQty);
            tvReqLUom.setText(reqLuomName);
            tvReqLQty.setText(reqLQty);
            if (isPage.equals("pending")) {
                btn_Done.setVisibility(View.GONE);
                rlSerialWise.setVisibility(View.GONE);
                iv_un_checked.setVisibility(View.GONE);
            } else {
                if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                    rlSerialWise.setVisibility(View.GONE);
                    iv_un_checked.setVisibility(View.VISIBLE);
                    tvSelectReason.setVisibility(View.GONE);
                    cvSelectReason.setVisibility(View.GONE);
                } else {
                    iv_un_checked.setVisibility(View.GONE);
                    rlSerialWise.setVisibility(View.VISIBLE);
                    tvSelectReason.setVisibility(View.VISIBLE);
                    cvSelectReason.setVisibility(View.VISIBLE);
                }
            }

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

            totalReqQty = (Integer.parseInt(reqHQty)) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom)) +
                    Integer.parseInt(reqLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));

            tvTotalReqQty.setText(String.valueOf(totalReqQty));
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
        TempSerialReturnTableAdapter.deleteDetail();
        TempScheduledReturnBatchTableAdapter.deleteTempSerialDataTable(requestNumber,itemId,TransType);
        finish();
    }
    private void lisners() {
        try {
            rl_Back.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    TempSerialReturnTableAdapter.deleteDetail();
                    TempScheduledReturnBatchTableAdapter.deleteTempSerialDataTable(requestNumber, itemId, TransType);
                    finish();
                }
            });
            rlSerialWise.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {

                        SCSerialFragment confirmDialog = new SCSerialFragment();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("itemId", itemId);
                        bundle2.putString("HUom", reqHUom);
                        bundle2.putString("cusId", customer_id);
                        bundle2.putString("requestNumber", requestNumber);
                        bundle2.putString("requestId", requestId);
                        bundle2.putString("PageName", PageName);
                        bundle2.putString("TransType", TransType);
                        confirmDialog.setArguments(bundle2);
                        confirmDialog.show(getSupportFragmentManager(), "return");
                    } catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                    }

                }
            });
            iv_un_checked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {

                        if (Checked.equals("N")) {
                            if (!isFinishing() && !progressBar.isShowing()) {
                                progressBar.setCancelable(false);
                                progressBar.show();
                            }

                            new Handler().postDelayed(() -> {
                                try {
                                    // Update Checked to "Y"
                                    Checked = "Y";

                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));
                                    ArrayList<BatchArrayList> model;
                                    if (TempScheduledReturnBatchTableAdapter.getAllBatchData(itemId, requestNumber, "S", customer_id, TransType).size() > 0) {
//                                    TempScheduledReturnBatchTableAdapter.UpdateCheckedStatus(itemId, Checked);
                                        model = TempScheduledReturnBatchTableAdapter.getAllBatchData(itemId, requestNumber, "S", customer_id, TransType);
                                    } else {
//                                    ScheduledReturnBatchSerialDataTableAdapter.UpdateCheckedStatus(itemId, Checked);
                                        model = ScheduledReturnBatchSerialDataTableAdapter.getAllSerialData(itemId, requestNumber, "S", customer_id, TransType);
                                    }
//                                TempSerialReturnTableAdapter.insertSceduledReturnAllBatchDatas(model);
                                    TempSerialReturnTableAdapter.insertSceduledReturnAllBatchDataUpdated(model, Checked);
                                    getRequestHeaderDataPagination(1, "normal");


                                    checkedCount();
                                    updateTotal();
                                } finally {
                                    // Hide ProgressBar after execution
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                }
                            }, 500); // Optional delay
                        } else {
                            if (!(isFinishing()) && !progressBar.isShowing()) {
                                progressBar.setCancelable(false);
                                progressBar.show();
                            }
                            new Handler().postDelayed(() -> {
                                try {
                                    Checked = "N";
                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
                                    ArrayList<BatchArrayList> model;
                                    if (TempScheduledReturnBatchTableAdapter.getAllBatchData(itemId, requestNumber, "S", customer_id, TransType).size() > 0) {
                                        model = TempScheduledReturnBatchTableAdapter.getAllBatchData(itemId, requestNumber, "S", customer_id, TransType);
                                    } else {
                                        model = ScheduledReturnBatchSerialDataTableAdapter.getAllSerialData(itemId, requestNumber, "S", customer_id, TransType);
                                    }
                                    TempSerialReturnTableAdapter.insertSceduledReturnAllBatchDataUpdated(model, Checked);
                                    getRequestHeaderDataPagination(1, "normal");

                                    checkedCount();
                                    updateTotal();
                                } finally {
                                    // Hide ProgressBar after execution
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                }
                            }, 500); // Optional delay


                        }

                    } catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                    }
                }
            });

            btn_Done.setOnClickListener(v -> {
                try {
                    if (batch_list.size() > 0) {
                        if ((invoiceId.equals("") || invoiceId.equals("0"))) {
                            if (isExcess()) {
                                if (spinnerReason.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                                } else {
                                    saveData();

                                    Intent intent = new Intent();
//                                    intent.putExtra("Huom", reqHUom);
                                    intent.putExtra("Huom", HigherUOMnameid);
                                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                                    intent.putExtra("Luom", reqLuomId);
                                    intent.putExtra("Luom", LowerUOMnameid);
                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                    intent.putExtra("AdjHuom", HigherUOMnameidAdj);
                                    intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
                                    intent.putExtra("AdjLuom", LowerUOMnameidAdj);
                                    intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
                                    intent.putExtra("Index", String.valueOf(index));
                                    intent.putExtra("PrdId", itemId);
                                    intent.putExtra("DelHUomName", HigherUOMname);
                                    intent.putExtra("DelLUomName", LowerUOMname);
                                    intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                    setResult(RESULT_OK, intent);
                                    finish();
                                }
                            } else {
                                saveData();
                                Intent intent = new Intent();
//                                intent.putExtra("Huom", reqHUom);
                                intent.putExtra("Huom", HigherUOMnameid);

                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                                intent.putExtra("Luom", reqLuomId);
                                intent.putExtra("Luom", LowerUOMnameid);
                                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                intent.putExtra("AdjHuom", HigherUOMnameidAdj);
                                intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
                                intent.putExtra("AdjLuom", LowerUOMnameidAdj);
                                intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
                                intent.putExtra("Index", String.valueOf(index));
                                intent.putExtra("PrdId", itemId);
                                intent.putExtra("DelHUomName", HigherUOMname);
                                intent.putExtra("DelHUomName", LowerUOMname);
                                intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                                setResult(RESULT_OK, intent);
                                finish();
                            }
                        } else {
                            saveData();
                            Intent intent = new Intent();
//                            intent.putExtra("Huom", reqHUom);
                            intent.putExtra("Huom", HigherUOMnameid);

                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                            intent.putExtra("Luom", reqLuomId);
                            intent.putExtra("Luom", LowerUOMnameid);
                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                            intent.putExtra("AdjHuom", HigherUOMnameidAdj);
                            intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
                            intent.putExtra("AdjLuom", LowerUOMnameidAdj);
                            intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
                            intent.putExtra("Index", String.valueOf(index));
                            intent.putExtra("PrdId", itemId);
                            intent.putExtra("DelHUomName", HigherUOMname);
                            intent.putExtra("DelHUomName", LowerUOMname);
                            intent.putExtra("reasonId", spinnerReason.get(spReason.getSelectedItemPosition()).getId());
                            setResult(RESULT_OK, intent);
                            finish();
                        }
                    } else {
                        finish();
                    }
                } catch (Exception e) {
                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                }
            });

            //Pagination process
            rvSerialBatch.addOnScrollListener(new RecyclerView.OnScrollListener() {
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

                            getRequestHeaderDataPagination(i, "scroll");

                        }
                    }


                }

                public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                    super.onScrollStateChanged(recyclerView, newState);
                    switch (newState) {
                        case RecyclerView.SCROLL_STATE_IDLE:
                            //The RecyclerView is not scrolling
                            btn_Done.setAlpha(1.0f);
                            btn_Done.setEnabled(true);

                            break;
                        case RecyclerView.SCROLL_STATE_DRAGGING:
                            //Scrolling now
                            btn_Done.setAlpha(0.5f);
                            btn_Done.setEnabled(false);

                            break;
                        case RecyclerView.SCROLL_STATE_SETTLING:
                            //Scroll Settling
                            btn_Done.setAlpha(0.5f);
                            btn_Done.setEnabled(false);

                            break;
                    }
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

    private void saveData() {
        try {
            batch_list.clear();
            batch_list=TempSerialReturnTableAdapter.getAllBatchDataScheduled(itemId,TransType);

            Checked="N";
            TempScheduledReturnBatchTableAdapter.UpdateCheckedStatus(itemId, Checked,requestNumber,TransType);
            TempScheduledReturnBatchTableAdapter.UpdateADDSerialStatus(itemId,requestNumber,TransType);
            if (TempScheduledReturnBatchTableAdapter.getAllBatchData(itemId, requestNumber, "S",customer_id,TransType).size() <= 0) {
                for (int i = 0; i < batch_list.size(); i++) {
                    String batchNumber = "";
                    // String batchNumber = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS)+i;
                    BatchArrayList list = new BatchArrayList();
                    if(batch_list.get(i).getChecked().equals("Y")){
                        list.setBatchQty("1");
                    }
                    else {
                        list.setBatchQty("0");
                    }
                    if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                        batchNumber = batch_list.get(i).getBatch_Code();
                    }
//                    list.setBatch_Code(batch_list.get(i).getBatch_Code());
                    list.setRequestNumber(requestNumber);
                    list.setDelQty("0");
                    list.setSpec("S");
                    list.setBatch_Date(batch_list.get(i).getBatch_Date());
                    list.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(itemId));
                    list.setItemId(itemId);
                    list.setBatch_Code(batchNumber);
                    list.setCusID(customer_id);
                    list.setRetType("SC");
                    list.setInvoiceNumber(invNumber);
                    list.setChecked(batch_list.get(i).getChecked());
                    list.setReqId(requestId);
                    list.setPageRetType(PageName);
                    list.setChecked(batch_list.get(i).getChecked());
                    list.setSlbSalId(batch_list.get(i).getSlbSalId());
                    list.setSalId(batch_list.get(i).getSalId());
                    list.setTransType(TransType);
//                    if (batch_list.get(i).getChecked().equals("Y"))
                        TempScheduledReturnBatchTableAdapter.insertAllBatchData(list);
                }
            } else {
                for (int i = 0; i < batch_list.size(); i++) {
                    TempScheduledReturnBatchTableAdapter.update_Total_qty_serial("1", spinnerReason.get(spReason.getSelectedItemPosition()).getId(), itemId, batch_list.get(i).getBatch_Code(), "S", batch_list.get(i).getChecked(),TransType);
//                    TempScheduledReturnBatchTableAdapter.update_Total_qty_serial(batch_list.get(i).getBatchQty(), spinnerReason.get(spReason.getSelectedItemPosition()).getId(), itemId, batch_list.get(i).getBatch_Code(), "S", batch_list.get(i).getChecked());
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getRequestHeaderData() {
//        try {
            batch_list.clear();
            ArrayList<BatchArrayList> model;
            if (TempScheduledReturnBatchTableAdapter.getAllBatchData(itemId, requestNumber, "S", customer_id,TransType).size() > 0) {
                model = TempScheduledReturnBatchTableAdapter.getAllBatchData(itemId, requestNumber, "S", customer_id,TransType);
                for (int i = 0; i < model.size(); i++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(model.get(i).getBatch_Code());
                    data.setBatch_Date(model.get(i).getBatch_Date());
                    data.setBatchQty(model.get(i).getBatchQty());
                    data.setBatchUomId(model.get(i).getBatch_Uom());
                    data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                    data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                    data.setDelQty(model.get(i).getDelQty());
                    data.setChecked(model.get(i).getChecked());
                    data.setSlbSalId(model.get(i).getSlbSalId());
                    data.setSalId(model.get(i).getSalId());
                    data.setItemId(itemId);
                    batch_list.add(data); //saving data into arraylist
                }
                serial_batch_Adapter.notifyDataSetChanged();
            } else {
                if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                    model = ScheduledReturnBatchSerialDataTableAdapter.getAllSerialData(itemId, requestNumber, "S", customer_id,TransType);
                    for (int i = 0; i < model.size(); i++) {
                        BatchArrayList data = new BatchArrayList();
                        data.setBatch_Code(model.get(i).getBatch_Code());
                        data.setBatch_Date(model.get(i).getBatch_Date());
                        data.setBatchQty("0");
                        data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                        data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                        data.setBatchUomId(model.get(i).getBatch_Uom());
                        data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                        data.setDelQty(model.get(i).getDelQty());
                        data.setSlbSalId(model.get(i).getSlbSalId());
                        data.setSalId(model.get(i).getSalId());
                        data.setChecked("N");
                        data.setItemId(itemId);
                        batch_list.add(data); //saving data into arraylist
                    }
                    serial_batch_Adapter.notifyDataSetChanged();
                }
            }
            updateTotal();
//        } catch (Exception e) {
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
//        }
    }
    private void getRequestHeaderDataPagination(int count,String type) {
        try {
            if (type.equals("normal")) {
                batch_list.clear();
            }
            ArrayList<BatchArrayList> model;
            if (TempScheduledReturnBatchTableAdapter.getAllBatchDataPagination(itemId, requestNumber, "S", customer_id, TransType, count).size() > 0) {
                model = TempScheduledReturnBatchTableAdapter.getAllBatchDataPagination(itemId, requestNumber, "S", customer_id, TransType, count);
                for (int i = 0; i < model.size(); i++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(model.get(i).getBatch_Code());
                    data.setBatch_Date(model.get(i).getBatch_Date());
                    data.setBatchQty(model.get(i).getBatchQty());
                    data.setBatchUomId(model.get(i).getBatch_Uom());
                    data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                    data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                    data.setDelQty(model.get(i).getDelQty());
                    data.setChecked(model.get(i).getChecked());
                    data.setSlbSalId(model.get(i).getSlbSalId());
                    data.setSalId(model.get(i).getSalId());
                    data.setTransType(model.get(i).getTransType());
                    data.setItemId(itemId);
                    batch_list.add(data); //saving data into arraylist
                }
                serial_batch_Adapter.notifyDataSetChanged();
            } else {
                if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                    model = ScheduledReturnBatchSerialDataTableAdapter.getAllSerialDataPagination(itemId, requestNumber, "S", customer_id, TransType, count);
//                    model = ScheduledReturnBatchSerialDataTableAdapter.getAllSerialDataPagination(itemId, requestNumber, "S", customer_id,count);
                    for (int i = 0; i < model.size(); i++) {
                        BatchArrayList data = new BatchArrayList();
                        data.setBatch_Code(model.get(i).getBatch_Code());
                        data.setBatch_Date(model.get(i).getBatch_Date());
                        data.setBatchQty("0");
                        data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqHUom));
                        data.setBatchUomLUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, reqLuomId));
                        data.setBatchUomId(model.get(i).getBatch_Uom());
                        data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                        data.setDelQty(model.get(i).getDelQty());
                        data.setSlbSalId(model.get(i).getSlbSalId());
                        data.setSalId(model.get(i).getSalId());
                        data.setReqId(model.get(i).getReqId());
                        data.setCusID(model.get(i).getCusID());
                        data.setTransType(model.get(i).getTransType());
                        data.setRequestNumber(requestNumber);

                        data.setChecked("N");

                        data.setSpec("S");
                        data.setItemId(itemId);
                        data.setCusID(customer_id);
                        data.setRetType("SC");
                        data.setInvoiceNumber(invNumber);
                        data.setReqId(requestId);
                        data.setPageRetType(PageName);

                        if (TransType.equals(data.getTransType()))
                            batch_list.add(data); //saving data into arraylist
                        TempScheduledReturnBatchTableAdapter.insertAllSerialDataScheduled(data);
                    }

                    serial_batch_Adapter.notifyDataSetChanged();
                }
            }
            updateTotal();
            checkedCount();
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initItemsRecyclerView() {
        try {
            rvSerialBatch = findViewById(R.id.rv_items);
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvSerialBatch.setLayoutManager(layoutManager);
            serial_batch_Adapter = new ApprovalReturnSerialAdapter(this, batch_list, invoiceId, isPage, PageName, TransType);
            rvSerialBatch.setAdapter(serial_batch_Adapter);
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void setCustomerLayoutManager() {
        rvSerialBatch.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    @Override
    public void confirmData()
    {
        getRequestHeaderDataPagination(1,"normal");

    }
    public void updateTotal() {
        try {
            Integer totalAdj = 0;
            int totalFinal = 0;
            String upc = "";
            String uomName = "";
            ArrayList<BatchArrayList> list = new ArrayList<>();
            if (invoiceId.length() > 0) {
                list = new ArrayList<>();
                for (int i = 0; i < batch_list.size(); i++) {
//                    BatchArrayList model1 = batch_list.get(i);
//                    if (model1.getChecked().equals("Y")) {
//                        list.add(model1);
//                    }
                }
//                totalAdj = batch_list.size() - list.size();

                int adj = TempSerialReturnTableAdapter.getCountNew(itemId, TransType);
                totalFinal = (totalReqQty) - adj;
                totalAdj = adj;


            } else {

                int adj = TempSerialReturnTableAdapter.getCountNew(itemId, TransType);
                totalFinal = (totalReqQty) - adj;
                totalAdj = adj;
//                 totalAdj = batch_list.size() - list.size();
            }

            String lUom, hUom;
            if (reqHQty.equals("0")) {
                hUom = "0";
            } else {
                hUom = reqHUom;
            }
            if (reqLQty.equals("0")) {
                lUom = "0";
            } else {
                lUom = reqLuomId;
            }

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();

            if (reqHQty.equals("0")) {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));

                String[] returnArrayL = getLQtyDistribution(uomList, String.valueOf(totalFinal));
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                LowerUOMname = returnArrayL[3];
                LowerUOMnameid = returnArrayL[0];

                String[] returnArrayLAdj = getLQtyDistribution(uomList, String.valueOf(totalAdj));
                hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
                LowerUOMnameAdj = returnArrayLAdj[3];
                LowerUOMnameidAdj = returnArrayLAdj[0];

            } else {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, hUom));


                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));

                uomList.addAll(uomList1);


                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalAdj));
                higheruomqty = Integer.parseInt(returnArrayH[1]);
                HigherUOMname = returnArrayH[3];
                HigherUOMnameid = returnArrayH[0];

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                LowerUOMname = returnArrayL[3];
                LowerUOMnameid = returnArrayL[0];

                String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
                higheruomqtyAdj = Integer.parseInt(returnArrayHAdj[1]);
                HigherUOMnameAdj = returnArrayHAdj[3];
                HigherUOMnameidAdj = returnArrayHAdj[0];

                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
                hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
                LowerUOMnameAdj = returnArrayLAdj[3];
                LowerUOMnameidAdj = returnArrayLAdj[0];

            }

            if (higheruomqty > 0) {
                tvTotalHUom.setVisibility(View.VISIBLE);
                tvTotalHQty.setVisibility(View.VISIBLE);
                tvTotalHUom.setText(HigherUOMname + " : ");
                tvTotalHQty.setText(String.valueOf(higheruomqty));
                tvTotalHUom.setVisibility(View.VISIBLE);
                tvTotalHQty.setVisibility(View.VISIBLE);
            } else {
                tvTotalHUom.setVisibility(View.GONE);
                tvTotalHQty.setVisibility(View.GONE);
            }

            if (hloweruomqty > 0) {
                tvTotalLUom.setVisibility(View.VISIBLE);
                tvTotalLQty.setVisibility(View.VISIBLE);
                tvTotalLUom.setText(LowerUOMname + " : ");
                tvTotalLQty.setText(String.valueOf(hloweruomqty));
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
        }catch (Exception ex) {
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
    public void delete(int pos) {
//        ReturnSerialTableAdapter.deleteSerialData(serial_batch_List.get(pos).getDspSerialId());
//        serial_batch_List.remove(pos);
//        serialBatchList.remove(position);
//        notifyItemRemoved(position);
//        notifyItemRangeChanged(position, serialBatchList.size());

        updateTotal();
    }

    @Override
    public void SelectionChanged(int pos, int val) {
        try {
            if (val == -1) {
                batch_list.get(pos).setChecked("N");
                TempSerialReturnTableAdapter.deleteDetaildata(itemId,batch_list.get(pos).getBatch_Code());

            } else {
                batch_list.get(pos).setChecked("Y");
                TempSerialReturnTableAdapter.insertAllSerailDataScheduled(batch_list.get(pos));
            }

            serial_batch_Adapter.notifyItemChanged(pos);
            checkedCount();
            updateTotal();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void checkedCount() {


        try{

//            ArrayList<BatchArrayList> model;
//            if (TempScheduledReturnBatchTableAdapter.getAllBatchData(itemId, requestNumber, "S", customer_id).size() > 0) {
//                model = TempScheduledReturnBatchTableAdapter.getAllBatchData(itemId, requestNumber, "S", customer_id);
//            }else {
//                model = ScheduledReturnBatchSerialDataTableAdapter.getAllSerialData(itemId, requestNumber, "S", customer_id);
//            }

            int Count = totalReqQty;

            int CheckCount= TempSerialReturnTableAdapter.getCountNew(itemId,TransType);

            if (Count == CheckCount) {
                Checked = "Y";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));

            } else {
                Checked = "N";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }





//        try {
//            ArrayList<BatchArrayList> list = new ArrayList<>();
//            for (int i = 0; i < batch_list.size(); i++) {
//                BatchArrayList model1 = batch_list.get(i);
//                if (model1.getChecked().equals("Y")) {
//                    list.add(model1);
//                }
//            }
//
//            int Count = (list.size());
//            if (Count == batch_list.size()) {
//                Checked = "Y";
//                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
//
//            } else {
//                Checked = "N";
//                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
//            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }
//
//

    }
    public Boolean isExcess() {
//        if (Integer.parseInt(reqHqty) < higheruomqty) {
//            return true;
//        } else {
//            return false;
//        }

        String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, HigherUOMnameid);
        String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, LowerUOMnameid);

//        String batchUomReqHUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, model.getReq_h_uom_id());
//        String batchUomReqLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, model.getReq_l_uom_id());
//        int totalReqQty = Integer.parseInt(reqHQty) + Integer.parseInt(reqLQty);
        int totalRtnQty = (higheruomqty) * Integer.parseInt(batchUomUpc)  + (hloweruomqty) * Integer.parseInt(batchUomLUpc);
//        int totalRtnQty = (higheruomqty)  + (hloweruomqty) ;
        int adj= TempSerialReturnTableAdapter.getCountNew(itemId,TransType);
        if (totalReqQty < adj) {
            return true;
        } else {
            return false;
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
}