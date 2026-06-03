package com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.newpartiallydelivered.batchnew;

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

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.partiallydelivereddetail.batch.PartiallyDeliveredBatchAdapter;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.partiallydelivereddetail.batch.PartiallyDeliveredBatchArrayList;
import com.product.sfa.lmd.customer.customeroperation.Return.BatchTotal;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.LoadOutBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;
import java.util.Locale;

public class PartiallyDeliveredBatchNewActivity extends AppCompact implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners{


    View inventView;
    RelativeLayout rl1;
    ImageView ivBack,ivSearch, ivClear, ivFilter;
    EditText etSearch;
    LinearLayout llhuomval,llluomval,llhuom,llluom;;
    TextView tvTitle,tvNodata,BatchCode,BatchName,tvType,tvHUomName,tvHUomQty,tvLuomQty,tv_total_load_qty,tvItemCode,tvItemName,tvHUomQtyNew,tvLUomQtyNew;
    private ArrayList<PartiallyDeliveredBatchArrayList> batch_list = new ArrayList<>();
    private PartiallyDeliveredBatchNewAdapter loadInBatchAdapter;
    LanguageManager languageManager;

    Button btDone;
    String code, name,TransType;
    TextView tvTotal, tvHUom, tvLUom,tvLUomVal, tvLUomCount, tvLocation,tvDesc,tvLowerUomName,tvLabel;

    RecyclerView rvItems;

    String ItemCode,ItemName,Type,Location,ItemId,ItemDesc;
    String Index,status,reqQty,reqLowerUom,reqLowerQty;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem;
    String LowerUOMname =" ",LowerUOMnameId =" ",reqUom;
    int higheruomqty;
    int hloweruomqty;
    double higheruomqtyDb;
    double hloweruomqtyDb;
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,lineNumber,reasonId= "";
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ";
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    double AdjhigheruomqtyDb;
    double AdjhloweruomqtyDb;
    Spinner sp_Reason;
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    SpinnerAdapter spReasonAdapter;
    double totalQtyDb = 0,totalQtyLowerDb=0;
    int totalQty = 0,totalQtyLower=0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            LoadOutBatchTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_partially_delivered_batch_new);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            setSpinnerReason();
            getItemData();
            listner();
            if(weighingItem.equals("Y")){
                updateTotalDecimal();
            }
            else {
                updateTotal();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void setSpinnerReason() {
        try {
            spReasonList.clear();
            ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("RTN");
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.select_reasons_partial_loadout));
            spReasonList.add(dataModel);
            for (int i = 0; i < location.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(location.get(i).getId());
                if (languageManager.getLang().equals("en"))
                    data.setName(location.get(i).getReason());
                else
                    data.setName(location.get(i).getArabicReason());
                spReasonList.add(data);
            }
            spReasonAdapter = new SpinnerAdapter(this, spReasonList);
            sp_Reason.setAdapter(spReasonAdapter);
            if (!(reasonId.equals("0"))) {
                sp_Reason.setSelection(getIndex(sp_Reason, reasonId));
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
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
    private void getIntentValues() {
        try{
            if (getIntent().hasExtra("ItemCode")) {
                ItemCode = getIntent().getStringExtra("ItemCode");
                ItemName = getIntent().getStringExtra("ItemName");
                Type = getIntent().getStringExtra("Type");
                Location = getIntent().getStringExtra("Location");
                ItemId = getIntent().getStringExtra("ItemId");
                Index = (getIntent().getStringExtra("Index"));
                dspId = (getIntent().getStringExtra("dspId"));
                weighingItem = (getIntent().getStringExtra("weighingItem"));
                status = (getIntent().getStringExtra("status"));
                lineNumber = (getIntent().getStringExtra("lineNumber"));
                reqUom = (getIntent().getStringExtra("reqUom"));
                reqQty = (getIntent().getStringExtra("reqQty"));
                ItemDesc = (getIntent().getStringExtra("ItemDesc"));
                reasonId = (getIntent().getStringExtra("reason"));
                reqLowerUom = (getIntent().getStringExtra("reqLowerUom"));
                reqLowerQty = (getIntent().getStringExtra("reqLowerQty"));
                TransType = (getIntent().getStringExtra("TransType"));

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
        try{

            inventView = findViewById(R.id.abl_customer_selection);
            rl1 = inventView.findViewById(R.id.rl_title);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            tvNodata = findViewById(R.id.tv_nodata);
            tvTotal = findViewById(R.id.tvSelHQty);
            tvLabel = findViewById(R.id.tvTotalLabel);
            tvHUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvLUom = findViewById(R.id.tvLuom);
            tvLUomVal = findViewById(R.id.tvSelLQty);
            tv_total_load_qty = findViewById(R.id.tvTotalLabel);
            btDone = findViewById(R.id.btn_done_loadin_batch);
            tvItemCode = findViewById(R.id.tv_product_code);
            tvItemName = findViewById(R.id.tv_product_name);
            tvHUomName = findViewById(R.id.huomqtyinpcs);
            tvHUomQtyNew = findViewById(R.id.huomqty);
            tvLUomQtyNew = findViewById(R.id.luomqty);
            tvLowerUomName = findViewById(R.id.luomqtyinpcs);
            tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_batch);
            tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_batch);
            llhuomval = findViewById(R.id.ll_huomval);
            llluomval = findViewById(R.id.ll_luomval);
            llhuom = findViewById(R.id.llhuom);
            llluom = findViewById(R.id.lluom);
            sp_Reason = findViewById(R.id.sp_Reason);
            languageManager = new LanguageManager(this);



//            inventView = findViewById(R.id.abl_customer_selection);
//            rl1 = inventView.findViewById(R.id.rl_title);
//            tvTitle = inventView.findViewById(R.id.tv_activity_title);
//            tvNodata = findViewById(R.id.tv_nodata);
//            BatchCode = findViewById(R.id.tv_item_code_loadin_details_batch);
//            tvType = findViewById(R.id.tv_trans_load_in_details_adapter);
//            tvTotal = findViewById(R.id.tv_total_load_qty_Uom_count);
//            tvHUom = findViewById(R.id.tv_total_load_qty_Uom);
//            tvLUom = findViewById(R.id.tv_total_load_qty_Uom1);
//            tvLocation = findViewById(R.id.tv_trans_type_load_in_details_adapter);
//            tvLUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
//            btDone = findViewById(R.id.btn_done_dispatch_edit);
//            sp_Reason = findViewById(R.id.sp_Reason);
//            tvHUomName = findViewById(R.id.tv_higher_uom_name_batch);
//            tvLowerUomName = findViewById(R.id.tv_lower_uom_name_batch);
//            tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_batch);
//            tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_batch);
//            tvDesc = findViewById(R.id.tv_item_name_load_in_details_adapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void initValuesToViews(){
        try{
            tvTitle.setText(getString(R.string.LOpartially_delivered));
            tvLabel.setText(getString(R.string.total_transfer_quantity));
            tvItemName.setText(ItemName);
            //  tvItemDesc.setText(ItemDesc);
            tvItemCode.setText(ItemCode);

            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            //    int qty = Integer.parseInt(reqQty);

            if (weighingItem.equals("Y")){
                    totalQtyDb = Double.parseDouble(reqQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));

                    if (Double.parseDouble(reqQty) > 0) {
                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);



                        if (reqUom.equals(uomId)) {

                            tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                            tvHUomQtyNew.setText(reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.valueOf(totalQtyDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        } else {

                            tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                            tvHUomQtyNew.setText(reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.valueOf(totalQtyDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                        }
                    }

                    totalQtyLowerDb = Double.parseDouble(reqLowerQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom));

                    if (Double.parseDouble(reqLowerQty) > 0) {

                        tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom)+ " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        tvLUomQtyNew.setText(reqLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + String.valueOf(totalQtyLowerDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));

                    }
                    else {
                        llluomval.setVisibility(View.GONE);
                        llluom.setVisibility(View.GONE);
                    }
            }
            else

            {
                totalQty = Integer.parseInt(reqQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));

                if (Integer.parseInt(reqQty) > 0) {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);

                    if (reqUom.equals(uomId)) {

//                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
                        tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom)+ " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        tvHUomQtyNew.setText(reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));



                    } else {
                        tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom)+ " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        tvHUomQtyNew.setText(reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));

//                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
//                        tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//

                    }
                } else {
                    llhuomval.setVisibility(View.GONE);
                    llhuom.setVisibility(View.GONE);
                }

                totalQtyLower = Integer.parseInt(reqLowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom));

                if (Integer.parseInt(reqLowerQty) > 0) {

                        tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom)+ " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        tvLUomQtyNew.setText(reqLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                    }
                else {
                    llluomval.setVisibility(View.GONE);
                    llluom.setVisibility(View.GONE);
                }

            }
            if(weighingItem.equals("Y")){
                updateTotalDecimal();
            }
            else {
                updateTotal();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

//        sp_Reason.setEnabled(false);
//        sp_Reason.setAlpha(0.5f);


    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {

        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }
    public Boolean getTotalBatchQty(String uomUpc) {
        int totalQty = 0;
        for (int i = 0; i < batch_list.size(); i++) {
            totalQty = totalQty + Integer.parseInt(batch_list.get(i).getAdjQty());
        }
        if (totalQty % Integer.parseInt(uomUpc) == 0) {
            return true;
        } else {
            return false;
        }

    }
    private void listner(){
        rl1.setOnClickListener(view -> {
            finish();
        });
//        btDone.setOnClickListener(view -> {
//            finish();
//        });
        btDone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                try {


                String uomUpc = RouteItemsSelUOMTableAdapter.getPrdUomUpc(ItemId, HigherUOMnameId);
                int completeFlag = 0;
//                    if (weighingItem.equals("N")) {
//                        if (getTotalBatchQty(uomUpc)) {
//                            completeFlag = 1;
//                        } else {
//                            completeFlag = 0;
//                        }
//                    } else {
//                        completeFlag = 1;
//                    }
//                    if (completeFlag == 1) {
                boolean total =false;
                if (weighingItem.equals("Y")){
                    total=getTotalBatchQtyDecimal();
                }
                else {

                    total=getTotalBatchQty();
                }
                if(total) {
                    if (isDataChangeInAddNew()) {
//                        sp_Reason.setEnabled(true);
//                        sp_Reason.setAlpha(1f);
                        if (spReasonList.get(sp_Reason.getSelectedItemPosition()).getId().equals("0")) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                        } else {
                            for (int i = 0; i < batch_list.size(); i++) {
                                LoadOutBatchTableAdapter.update_Total_qtyND(batch_list.get(i).getBatch_Code(), dspId, batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), spReasonList.get(sp_Reason.getSelectedItemPosition()).getId(),TransType);

                            }
                            if (weighingItem.equals("Y")) {
                                Intent intent = new Intent();
                                intent.putExtra("Huom", HigherUOMnameId);
                                intent.putExtra("HuomVal", String.format("%.3f", higheruomqtyDb));
                                intent.putExtra("Luom", LowerUOMnameId);
                                intent.putExtra("LuomVal", String.format("%.3f", hloweruomqtyDb));
                                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                intent.putExtra("AdjHuomVal", String.format("%.3f", AdjhigheruomqtyDb));
                                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                intent.putExtra("AdjLuomVal", String.format("%.3f", AdjhloweruomqtyDb));
                                intent.putExtra("Index", String.valueOf(Index));
                                intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                setResult(RESULT_OK, intent);
                                finish();
                            } else {
                                Intent intent = new Intent();
                                intent.putExtra("Huom", HigherUOMnameId);
                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                intent.putExtra("Luom", LowerUOMnameId);
                                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
                                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                intent.putExtra("Index", String.valueOf(Index));
                                intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                setResult(RESULT_OK, intent);
                                finish();
                            }
                        }
//                    }
//                    else {
//
//
//
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "","");
//                    }


                    } else {
//                        sp_Reason.setEnabled(false);
//                        sp_Reason.setAlpha(0.5f);
                        for (int i = 0; i < batch_list.size(); i++) {
                            LoadOutBatchTableAdapter.update_Total_qtyND(batch_list.get(i).getBatch_Code(), dspId, batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), "",TransType);

                        }
                        if (weighingItem.equals("Y")) {
                            Intent intent = new Intent();
                            intent.putExtra("Huom", HigherUOMnameId);
                            intent.putExtra("HuomVal", String.format("%.3f", higheruomqtyDb));
                            intent.putExtra("Luom", LowerUOMnameId);
                            intent.putExtra("LuomVal", String.format("%.3f", hloweruomqtyDb));
                            intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                            intent.putExtra("AdjHuomVal", String.format("%.3f", AdjhigheruomqtyDb));
                            intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                            intent.putExtra("AdjLuomVal", String.format("%.3f", AdjhloweruomqtyDb));
                            intent.putExtra("Index", String.valueOf(Index));
                            intent.putExtra("reasonId", "0");
                            setResult(RESULT_OK, intent);
                            finish();
                        } else {
                            Intent intent = new Intent();
                            intent.putExtra("Huom", HigherUOMnameId);
                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                            intent.putExtra("Luom", LowerUOMnameId);
                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                            intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                            intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
                            intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                            intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                            intent.putExtra("Index", String.valueOf(Index));
                            intent.putExtra("reasonId", "0");
                            setResult(RESULT_OK, intent);
                            finish();
                        }
                    }
                }
                else {
                    showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
                            "Ok", "", "", null);
                }
//                }
//                catch (Exception e){
//                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//                }

            }



        });
    }

    public Boolean getTotalBatchQty() {
        int totalQty = 0;
        int uomUPCH;
        int uomUPCL;
        String Huom;
        if(reqQty.equals("0")){
            Huom = "0";
        }else {
            Huom =  reqUom;
        }
        uomUPCH = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, Huom));
        uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom));
        for (int i = 0; i < batch_list.size(); i++) {
            totalQty = totalQty + Integer.parseInt(batch_list.get(i).getLiQty());
        }
        if (uomUPCH > 0 && totalQty % uomUPCH == 0) {
//            int rem = totalQty / uomUPCH ;
//            int l =totalQty-(rem * uomUPCL);
//            if (l % uomUPCL == 0)
            return true;
//            else
//                return false;
        } else {
            if(reqLowerQty.equals("0"))
                return false;
            else {
                if(reqQty.equals("0")){
                    int rem = totalQty % uomUPCL;
                    if (rem == 0)
                        return true;
                    else
                        return false;
                }else {
                    int rem = totalQty % uomUPCH;
                    if (rem % uomUPCL == 0)
                        return true;
                    else
                        return false;
                }
            }
        }

    }
    public Boolean getTotalBatchQtyDecimal() {
        double totalQty = 0;
        double uomUPCH;
        double uomUPCL;
        String Huom;
        if(reqQty.equals("0")){
            Huom = "0";
        }else {
            Huom =  reqUom;
        }
        uomUPCH = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, Huom));
        uomUPCL = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom));
        for (int i = 0; i < batch_list.size(); i++) {
            totalQty = totalQty + Double.parseDouble(batch_list.get(i).getLiQty());
        }
        if ( totalQty > 0) {
//            int rem = totalQty / uomUPCH ;
//            int l =totalQty-(rem * uomUPCL);
//            if (l % uomUPCL == 0)
            return true;
//            else
//                return false;
        } else {
            //   if(reqLowerQty.equals("0"))
            return false;

        }


    }

    public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < batch_list.size(); i++) {
            if (!(Double.parseDouble(batch_list.get(i).getAdjQty())==0 )) {
                return true;
            }
        }
        return false;
    }
    private void getItemData() {
        //   try {

        ArrayList<PartiallyDeliveredBatchArrayList> model = LoadOutBatchTableAdapter.getAllBatchDataForPDLoadOut(ItemId, dspId,TransType);
        for (int i = 0; i < model.size(); i++) {
            PartiallyDeliveredBatchArrayList data = new PartiallyDeliveredBatchArrayList();
            data.setBatch_Code(model.get(i).getBatch_Code());
            data.setBatch_Date(model.get(i).getBatch_Date());
            data.setBatchUomId(model.get(i).getBatch_Uom());
            if (model.get(i).getBatch_Uom().equals("")) {
                data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
            } else {
                data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
            }
            data.setSysQty(model.get(i).getSysQty());
            data.setAdjQty(model.get(i).getAdjQty());
            data.setLiQty(model.get(i).getLiQty());
            data.setDspSerialId(model.get(i).getDspSerialId());
            data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
            data.setTransType(model.get(i).getTransType());
            batch_list.add(data); //saving data into arraylist

        }
        loadInBatchAdapter.notifyDataSetChanged(); //notify to the adapater
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

    }

    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty,String weighingItem) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (weighingItem.equals("Y")){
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

        }
        else {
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

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty,String weighingItem) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (weighingItem.equals("Y")){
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
        }
        else {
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
        return returnArray;
    }








    @Override
    public void updateTotal() {
        try {

            int total = 0;
            int adjTotal = 0;
            int picQty = 0,picLowerQty=0;
            int picQtyAdj = 0,picLowerQtyAdj=0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Integer.parseInt(batch_list.get(i).getLiQty());
                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
                batch_list.get(i).getLiQty();

                if (adjTotal > 0) {
                    sp_Reason.setEnabled(true);
                    sp_Reason.setAlpha(1f);
                } else {
                    sp_Reason.setEnabled(false);
                    sp_Reason.setAlpha(0.5f);
                }
            }
            tvTotal.setText(String.valueOf(total));
//         int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
//                picQty = total / uomUpc;
//                picLowerQty = total % uomUpc;
//                picQtyAdj = adjTotal / uomUpc;
//                picLowerQtyAdj = adjTotal % uomUpc;


            String lUom,hUom;
            if(reqQty.equals("0")){
                hUom = "0";
            }else {
                hUom = reqUom;
            }
            if(reqLowerQty.equals("0")){
                lUom = "0";
            }else {
                lUom = reqLowerUom;
            }

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            if(reqQty.equals("0")){
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));

                String[] returnArrayL = getLQtyDistribution(uomList, String.valueOf(total),weighingItem);
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                //hloweruomqty = ((hloweruomqty));
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);



                String[] returnArrayLAdj = getLQtyDistribution(uomList,  String.valueOf(adjTotal),weighingItem);
                Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
                //hloweruomqty = ((hloweruomqty));
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);

            }else {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, hUom));

                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));

                uomList.addAll(uomList1);

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total),weighingItem);
                higheruomqty = Integer.parseInt(returnArrayH[1]);
                // picQty = ((higheruomqty));
                HigherUOMnameId = (returnArrayH[0]);
                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2],weighingItem);
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                //hloweruomqty = ((hloweruomqty));
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);


                String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(adjTotal),weighingItem);
                Adjhigheruomqty = Integer.parseInt(returnArrayHAdj[1]);
                // picQty = ((higheruomqty));
                AdjHigherUOMnameId = (returnArrayHAdj[0]);
                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);

                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2],weighingItem);
                Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
                //hloweruomqty = ((hloweruomqty));
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);

            }

//
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            tvHUom.setText(HigherUOMname);
            tvTotal.setText(String.valueOf(higheruomqty));
//        }

            if (hloweruomqty == 0) {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            } else {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
                tvLUom.setText(LowerUOMname);
                tvLUomVal.setText(String.valueOf(hloweruomqty));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void updateTotalDecimal() {
        try {

            double total = 0;
            double adjTotal = 0;
            double picQty = 0,picLowerQty=0;
            double picQtyAdj = 0,picLowerQtyAdj=0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Double.parseDouble(batch_list.get(i).getLiQty());
                adjTotal = adjTotal + Double.parseDouble(batch_list.get(i).getAdjQty());
                batch_list.get(i).getLiQty();

                if (adjTotal > 0) {
                    sp_Reason.setEnabled(true);
                    sp_Reason.setAlpha(1f);
                } else {
                    sp_Reason.setEnabled(false);
                    sp_Reason.setAlpha(0.5f);
                }
            }
            tvTotal.setText(String.valueOf(total));
//         int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
//                picQty = total / uomUpc;
//                picLowerQty = total % uomUpc;
//                picQtyAdj = adjTotal / uomUpc;
//                picLowerQtyAdj = adjTotal % uomUpc;


            String lUom,hUom;
            if(reqQty.equals("0")){
                hUom = "0";
            }else {
                hUom = reqUom;
            }
            if(reqLowerQty.equals("0")){
                lUom = "0";
            }else {
                lUom = reqLowerUom;
            }

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            if(reqQty.equals("0")){
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));

                String[] returnArrayL = getLQtyDistribution(uomList, String.valueOf(total),weighingItem);
                hloweruomqtyDb = Double.parseDouble(returnArrayL[1]);
                //hloweruomqty = ((hloweruomqty));
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);



                String[] returnArrayLAdj = getLQtyDistribution(uomList,  String.valueOf(adjTotal),weighingItem);
                AdjhloweruomqtyDb = Double.parseDouble(returnArrayLAdj[1]);
                //hloweruomqty = ((hloweruomqty));
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);

            }else {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, hUom));

                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));

                uomList.addAll(uomList1);

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total),weighingItem);
                higheruomqtyDb = Double.parseDouble(returnArrayH[1]);
                // picQty = ((higheruomqty));
                HigherUOMnameId = (returnArrayH[0]);
                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2],weighingItem);
                hloweruomqtyDb = Double.parseDouble(returnArrayL[1]);
                //hloweruomqty = ((hloweruomqty));
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);


                String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(adjTotal),weighingItem);
                AdjhigheruomqtyDb = Double.parseDouble(returnArrayHAdj[1]);
                // picQty = ((higheruomqty));
                AdjHigherUOMnameId = (returnArrayHAdj[0]);
                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);

                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2],weighingItem);
                AdjhloweruomqtyDb = Double.parseDouble(returnArrayLAdj[1]);
                //hloweruomqty = ((hloweruomqty));
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);

            }

//
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            tvHUom.setText(HigherUOMname);
            tvTotal.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", higheruomqtyDb));

//        }

            if (hloweruomqtyDb == 0) {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            } else {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
                tvLUom.setText(LowerUOMname);
                tvLUomVal.setText(String.valueOf(hloweruomqtyDb));
                tvLUomVal.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", hloweruomqtyDb));

            }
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
            rvItems= findViewById(R.id.rvbatch);
            setCustomerLayoutManager();
            loadInBatchAdapter = new PartiallyDeliveredBatchNewAdapter( this, batch_list,weighingItem, status);
            rvItems.setAdapter(loadInBatchAdapter);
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}