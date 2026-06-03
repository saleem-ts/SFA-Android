package com.product.sfa.lmd.Inventory.lmdloadout.notdelivered.Batch;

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

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.lmd.customer.customeroperation.Return.BatchTotal;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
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

public class NotDeliveredBatchNewActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners{
    View inventView,batch_selection,footerLayout;
    RelativeLayout rl1;
    ImageView ivBack,ivSearch, ivClear, ivFilter;
    EditText etSearch;
    LinearLayout llhuom,ll_huomval,lluom,ll_luomval;
    TextView tvTitle,tvNodata,BatchCode,BatchName,tvType, tvTotal, tvHUom, tvLUom,tvLUomVal, tvLUomCount, tvLocation, tvItemDesc,tvHUomName,tvLowerUomName,tvLuomQty,tvHUomQty;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private NotDeliveredBatchNewAdapter loadInBatchAdapter;
    Button btDone;
    String code, name;
    String ItemCode,ItemName,Type,Location,ItemId,ItemDesc, page,TransType;
    String Index,status,reqQty,reqLowerUom,reqLowerQty;;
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
    double AdjhloweruomqtyDb;
    String reason;
    int pos;
    int totalQty = 0,totalQtyLower=0;
    double totalQtyDb = 0,totalQtyLowerDb=0;


    RecyclerView rvItems;
    String[] Item_Name = {"25/4/2023","25/4/2023"};
    String[] Item_Code={"PR72635","PR72635"};
    String[] Cs_Price={"PC","PC"};
    String[] Pc_Price={"10","6"};
    String[] Cs_Qty={"7777","5"};
    String[] Pc_Qty={"10","9."};
    Spinner sp_Reason;
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    SpinnerAdapter spReasonAdapter;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        LoadOutBatchTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_not_delivered_batch);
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
            dataModel.setName(getResources().getString(R.string.select_reason_for_not_delivered));
            spReasonList.add(dataModel);
            for (int i = 0; i < location.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(location.get(i).getId());
                if(languageManager.getLang().equals("en")) {
                    data.setName(location.get(i).getReason());
                }else{
                    data.setName(location.get(i).getArabicReason());

                }
                if (reason.equals(location.get(i).getId())) {
                    pos = i + 1;
                }
                spReasonList.add(data);
            }
            spReasonAdapter = new SpinnerAdapter(this, spReasonList);
            sp_Reason.setAdapter(spReasonAdapter);
            sp_Reason.setSelection((pos));
            if (!(reason.equals("0"))) {
                sp_Reason.setSelection(getIndex(sp_Reason, reason));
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
            page = (getIntent().getStringExtra("page"));
            reason = (getIntent().getStringExtra("reasonId"));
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

        batch_selection = findViewById(R.id.batch_selection);
        BatchCode = batch_selection.findViewById(R.id.tv_product_code);
        BatchName = batch_selection.findViewById(R.id.tv_product_name);
        llhuom = batch_selection.findViewById(R.id.llhuom);
        ll_huomval = batch_selection.findViewById(R.id.ll_huomval);
        lluom = batch_selection.findViewById(R.id.lluom);
        ll_luomval = batch_selection.findViewById(R.id.ll_luomval);


        footerLayout = findViewById(R.id.footerLayout);
        btDone = footerLayout.findViewById(R.id.btn_done_loadin_batch);
        tvHUom =footerLayout.findViewById(R.id.tv_total_load_qty_Uom);
        tvTotal =footerLayout.findViewById(R.id.tvSelHQty);
        tvLUom = footerLayout.findViewById(R.id.tvLuom);
        tvLUomVal = footerLayout.findViewById(R.id.tvSelLQty);

//        tvType = findViewById(R.id.tv_trans_load_in_details_adapter);
        tvHUomName = findViewById(R.id.huomqtyinpcs);
        tvLowerUomName = findViewById(R.id.luomqtyinpcs);
        tvHUomQty = findViewById(R.id.huomqty);
        tvLuomQty = findViewById(R.id.luomqty);
//        tvLocation = findViewById(R.id.tv_trans_type_load_in_details_adapter);
//        tvItemDesc = findViewById(R.id.tv_item_desc_load_in_details_adapter);


            sp_Reason = findViewById(R.id.sp_Reason);
        languageManager=new LanguageManager(this);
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
        tvTitle.setText(R.string.Load_Out_Not_Delivered);
        BatchCode.setText(ItemCode);
        BatchName.setText(ItemName);
//        tvLocation.setText(Location);
//        tvType.setText(Type);
//        sp_Reason.setEnabled(false);
//        sp_Reason.setAlpha(0.5f);
        if(weighingItem.equals("Y")){
            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            double qty = Double.parseDouble(reqQty);
            totalQtyDb = Double.parseDouble(reqQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));


            if (Double.parseDouble(reqQty) > 0) {

                tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) );

                if (reqUom.equals(uomId)) {

                    tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) );
                } else {

                    tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) );
                    tvHUomQty.setText( ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.valueOf(totalQtyDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );


                }
            }else {
                tvHUomName.setVisibility(View.GONE);
                tvHUomQty.setVisibility(View.GONE);
            }

            totalQtyLowerDb = Double.parseDouble(reqLowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom));

            if (Double.parseDouble(reqLowerQty) > 0) {

                tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );

                if (reqUom.equals(uomId)) {

                    tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                } else {

                    tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                    tvLuomQty.setText( reqLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + String.valueOf(totalQtyLowerDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );


                }
            }else {
                tvLowerUomName.setVisibility(View.GONE);
                tvLuomQty.setVisibility(View.GONE);
                llhuom.setVisibility(View.GONE);
                ll_huomval.setVisibility(View.GONE);


            }

            ll_huomval.setVisibility(View.GONE);
            lluom.setVisibility(View.GONE);
            ll_luomval.setVisibility(View.GONE);
        }
        else {
//            String isDecimal = ItemsUOMTableAdapter.getUomIsDecimal(reqUom);
            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            int qty = Integer.parseInt(reqQty);
            totalQty = Integer.parseInt(reqQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));


            if (Integer.parseInt(reqQty) > 0) {

                tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom)+" "+ ItemsUOMTableAdapter.getSingleUomName(uomId) );

                if (reqUom.equals(uomId)) {

                    tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom)+" "+ ItemsUOMTableAdapter.getSingleUomName(uomId) );
                } else {

                    tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom)+" "+ ItemsUOMTableAdapter.getSingleUomName(uomId)  );
                    tvHUomQty.setText(  reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );


                }
            }else {
                tvHUomName.setVisibility(View.GONE);
                tvHUomQty.setVisibility(View.GONE);
                llhuom.setVisibility(View.GONE);
                ll_huomval.setVisibility(View.GONE);
            }

            totalQtyLower = Integer.parseInt(reqLowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom));

            if (Integer.parseInt(reqLowerQty) > 0) {

                tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );

                if (reqUom.equals(uomId)) {

                    tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                } else {

                    tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                    tvLuomQty.setText( reqLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                }
            }else {
                tvLowerUomName.setVisibility(View.GONE);
                tvLuomQty.setVisibility(View.GONE);
                lluom.setVisibility(View.GONE);
                ll_luomval.setVisibility(View.GONE);
            }

        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }
    private void listner(){

        try{
        rl1.setOnClickListener(view -> {
            finish();
        });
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
                Boolean status=false;
                if (weighingItem.equals("Y")){
                    status=getTotalBatchQtyDb();
                }
                else{
                    status=getTotalBatchQty();
                }

                if(status)
                    {
                        if (isDataChangeInAddNew()) {
                            if (spReasonList.get(sp_Reason.getSelectedItemPosition()).getId().equals("0")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                            } else {
                                for (int i = 0; i < batch_list.size(); i++) {
                                    LoadOutBatchTableAdapter.update_Total_qtyND(batch_list.get(i).getBatch_Code(), dspId, batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), spReasonList.get(sp_Reason.getSelectedItemPosition()).getId(), TransType);
                                }
                                if (reqLowerUom.equals(HigherUOMnameId)){
                                    LowerUOMnameId=HigherUOMnameId;
                                    HigherUOMnameId="0";
                                    hloweruomqty=higheruomqty;
                                    higheruomqty=0;
                                }
                                if (reqLowerUom.equals(AdjHigherUOMnameId)){
                                    AdjLowerUOMnameId=AdjHigherUOMnameId;
                                    AdjHigherUOMnameId="0";
                                    Adjhloweruomqty=Adjhigheruomqty;
                                    Adjhigheruomqty=0;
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
                        } else {
//                        sp_Reason.setEnabled(false);
//                        sp_Reason.setAlpha(0.5f);
                            for (int i = 0; i < batch_list.size(); i++) {
                                LoadOutBatchTableAdapter.update_Total_qtyND(batch_list.get(i).getBatch_Code(), dspId, batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), spReasonList.get(sp_Reason.getSelectedItemPosition()).getId(), TransType);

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
                    } else {
                        showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
                                "Ok", "", "", null);
                    }
//                }
//                catch (Exception e){
//                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//                }
            }


        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }
//    public Boolean isDataChangeInAddNew() {
//        for (int i = 0; i < batch_list.size(); i++) {
//            if (!(batch_list.get(i).getAdjQty().equals("0") || batch_list.get(i).getAdjQty().equals("0.000"))) {
//                return true;
//            }
//        }
//        return false;
//    }
    public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < batch_list.size(); i++) {
            if (!(batch_list.get(i).getAdjQty().equals("0") || batch_list.get(i).getAdjQty().equals("0.000") || batch_list.get(i).getAdjQty().equals("0.00"))) {
                return true;
            }
        }
        return false;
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
                    if(reqLowerQty.equals("0"))
                        return false;
                    else {
                        if(reqQty.equals("0")){
                            int rem = totalQty % uomUPCL;
                            return rem == 0;
                        } else {
                            if (uomUPCH == 0 || uomUPCL == 0)
                                return false;

                            int rem = totalQty % uomUPCH;
                            return (rem % uomUPCL == 0);
                        }
                    }
                }
            }
        }
    }
    public Boolean getTotalBatchQtyDb() {

        double totalQty = 0;
        double uomUPCH;
        double uomUPCL;
        String Huom,Luom;
        if(reqQty.equals("0")){
            Huom = "0";
        }else {
            Huom =  reqUom;
        }
        if(reqLowerQty.equals("0")){
            Luom = "0";
        }else {
            Luom =  reqLowerUom;
        }
        uomUPCH = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, Huom));
        uomUPCL = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, Luom));
        for (int i = 0; i < batch_list.size(); i++) {
            totalQty = totalQty + Double.parseDouble(batch_list.get(i).getLiQty());
        }
        if (totalQty>0)return true;
        else
            return false;
//        if (uomUPCH > 0 && totalQty % uomUPCH == 0) {
//            return true;
//        } else {
//            if(sysLowerQty.equals("0"))
//                return false;
//            else {
//                if(sysHigherQty.equals("0")){
//                    double rem = totalQty % uomUPCL;
//                    if (rem == 0)
//                        return true;
//                    else
//                        return false;
//                }else {
//                    double rem = totalQty % uomUPCH;
//                    if (rem % uomUPCL == 0)
//                        return true;
//                    else
//                        return false;
//                }
//            }
//        }


    }


    private void getItemData() {
        try{

        ArrayList<BatchArrayList> model = LoadOutBatchTableAdapter.getAllBatchDataForLoadOutND(ItemId,dspId,TransType);
        for(int i=0;i< model.size();i++)
        {
            BatchArrayList data = new BatchArrayList();
            data.setBatch_Code(model.get(i).getBatch_Code());
            data.setBatch_Date(model.get(i).getBatch_Date());
            data.setBatchUomId(model.get(i).getBatch_Uom());
            data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId,reqUom));
            if(model.get(i).getBatch_Uom().equals("")){
                data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
            }
            else {
                data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
            }
            data.setSysQty(model.get(i).getSysQty());
            data.setAdjQty(model.get(i).getAdjQty());
            data.setLiQty(model.get(i).getLiQty());
            data.setDspSerialId(model.get(i).getDspSerialId());
            data.setTransType(model.get(i).getTransType());
            batch_list.add(data); //saving data into arraylist

        }
        loadInBatchAdapter.notifyDataSetChanged(); //notify to the adapater
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }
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
                String[] returnArrayL = getLQtyDistribution(uomList, String.valueOf(total));
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                //hloweruomqty = ((hloweruomqty));
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);

                String[] returnArrayLAdj = getLQtyDistribution(uomList, String.valueOf(adjTotal));
                Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
                //hloweruomqty = ((hloweruomqty));
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
            }else {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, hUom));


                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));

                uomList.addAll(uomList1);

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total));
                higheruomqty = Integer.parseInt(returnArrayH[1]);
                // picQty = ((higheruomqty));
                HigherUOMnameId = (returnArrayH[0]);
                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                //hloweruomqty = ((hloweruomqty));
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);


                String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(adjTotal));
                Adjhigheruomqty = Integer.parseInt(returnArrayHAdj[1]);
                // picQty = ((higheruomqty));
                AdjHigherUOMnameId = (returnArrayHAdj[0]);
                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);

                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
                Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
                //hloweruomqty = ((hloweruomqty));
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
            }


//
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            tvHUom.setText(HigherUOMname + " : ");
            tvTotal.setText(String.valueOf(higheruomqty));
//        }

            if (hloweruomqty == 0) {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            } else {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
                tvLUom.setText(LowerUOMname + " : ");
                tvLUomVal.setText(String.valueOf(hloweruomqty));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


//
    }

//    public void updateTotal() {
//        try {
//
//            int total = 0;
//            int adjTotal = 0;
//            int picQty = 0,picLowerQty=0;
//            int picQtyAdj = 0,picLowerQtyAdj=0;
//            for (int i = 0; i < batch_list.size(); i++) {
//                total = total + Integer.parseInt(batch_list.get(i).getLiQty());
//                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
//                batch_list.get(i).getLiQty();
//                if (adjTotal > 0) {
//                    sp_Reason.setEnabled(true);
//                    sp_Reason.setAlpha(1f);
//                } else {
//                    sp_Reason.setEnabled(false);
//                    sp_Reason.setAlpha(0.5f);
//                }
//            }
//            tvTotal.setText(String.valueOf(total));
//            int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
//            picQty = total / uomUpc;
//            picLowerQty = total % uomUpc;
//            picQtyAdj = adjTotal / uomUpc;
//            picLowerQtyAdj = adjTotal % uomUpc;
//            higheruomqty = picQty;
//            HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
//            HigherUOMnameId = reqUom;
//
//            hloweruomqty = picLowerQty;
//            LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqLowerUom);
//            LowerUOMnameId = reqLowerUom;
//            Adjhigheruomqty = picQtyAdj;
//            AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
//            AdjHigherUOMnameId = reqUom;
//
//            Adjhloweruomqty = picLowerQtyAdj;
//            AdjLowerUOMname = LowerUOMname;
//            AdjLowerUOMnameId = reqLowerUom;
//
////            }
////
//            tvHUom.setVisibility(View.VISIBLE);
//            tvTotal.setVisibility(View.VISIBLE);
//            tvHUom.setText(HigherUOMname + " : ");
//            tvTotal.setText(String.valueOf(higheruomqty));
//            if (higheruomqty==0){
//                tvHUom.setVisibility(View.GONE);
//                tvTotal.setVisibility(View.GONE);
//            }
//            else{tvHUom.setVisibility(View.VISIBLE);
//                tvTotal.setVisibility(View.VISIBLE);}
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
//
////            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
////            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));
////
////            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total));
////            higheruomqty = Integer.parseInt(returnArrayH[1]);
////            // picQty = ((higheruomqty));
////            HigherUOMnameId = (returnArrayH[0]);
////            HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);
////
////            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
////            hloweruomqty = Integer.parseInt(returnArrayL[1]);
////            //hloweruomqty = ((hloweruomqty));
////            LowerUOMnameId = (returnArrayL[0]);
////            LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);
////
////
////            String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(adjTotal));
////            Adjhigheruomqty = Integer.parseInt(returnArrayHAdj[1]);
////            // picQty = ((higheruomqty));
////            AdjHigherUOMnameId = (returnArrayHAdj[0]);
////            AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);
////
////            String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
////            Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
////            //hloweruomqty = ((hloweruomqty));
////            AdjLowerUOMnameId = (returnArrayLAdj[0]);
////            AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
////
////            tvHUom.setVisibility(View.VISIBLE);
////            tvTotal.setVisibility(View.VISIBLE);
////            tvHUom.setText(HigherUOMname + " : ");
////            tvTotal.setText(String.valueOf(higheruomqty));
////            if (higheruomqty==0){
////                tvHUom.setVisibility(View.GONE);
////                tvTotal.setVisibility(View.GONE);
////            }
////            else{tvHUom.setVisibility(View.VISIBLE);
////                tvTotal.setVisibility(View.VISIBLE);}
//////        }
////
////            if (hloweruomqty == 0) {
////                tvLUom.setVisibility(View.GONE);
////                tvLUomVal.setVisibility(View.GONE);
////            } else {
////                tvLUom.setVisibility(View.VISIBLE);
////                tvLUomVal.setVisibility(View.VISIBLE);
////                tvLUom.setText(LowerUOMname + " : ");
////                tvLUomVal.setText(String.valueOf(hloweruomqty));
////            }
//
//        }
//        catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
//        }
//
////
//    }
//    public void updateTotal() {
//        String upc = "";
//        String uomName = "";
//        int total =0;
//        int adjTotal =0;
//        int picQty = 0;
//        for (int i=0;i<batch_list.size();i++){
//            total = total + Integer.parseInt(batch_list.get(i).getLiQty());
//            adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
//            batch_list.get(i).getLiQty();
//            if (adjTotal>0) {
//                sp_Reason.setEnabled(true);
//                sp_Reason.setAlpha(1f);
//            } else {
//                sp_Reason.setEnabled(false);
//                sp_Reason.setAlpha(0.5f);
//            }
//        }
//        tvTotal.setText(String.valueOf(total));
//
//        String uomId = ItemsTableAdapter.getBaseUom(ItemId);
//        upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
//        uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
//        if(reqUom.equals(uomId)){
//            higheruomqty = total;
//            HigherUOMname = uomName;
//            HigherUOMnameId=uomId;
//
//            hloweruomqty = 0;
//            LowerUOMname ="";
//            LowerUOMnameId="";
//
//            Adjhigheruomqty = adjTotal;
//            AdjHigherUOMname = uomName;
//            AdjHigherUOMnameId=uomId;
//
//            Adjhloweruomqty = 0;
//            AdjLowerUOMname = "";
//            AdjLowerUOMnameId = "";
//        }
//        else {
//            try {
//                picQty = total/Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
//                higheruomqty = picQty;
//                HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
//                HigherUOMnameId=reqUom;
//                hloweruomqty = 0;
//                LowerUOMname ="";
//                LowerUOMnameId="";
//                Adjhigheruomqty = adjTotal;
//                AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
//                AdjHigherUOMnameId=reqUom;
//
//                Adjhloweruomqty = 0;
//                AdjLowerUOMname = "";
//                AdjLowerUOMnameId = "";
//            }catch (Exception e){
//
//            }
//
//
//        }
////        if (higheruomqty==0){
////            tvHUom.setVisibility(View.GONE);
////            tvTotal.setVisibility(View.GONE);
////        }
////        else{
//        tvHUom.setVisibility(View.VISIBLE);
//        tvTotal.setVisibility(View.VISIBLE);
//        tvHUom.setText(HigherUOMname +" : ");
//        tvTotal.setText(String.valueOf(higheruomqty));
////        }
//
//        if (hloweruomqty== 0){
//            tvLUom.setVisibility(View.GONE);
//            tvLUomCount.setVisibility(View.GONE);
//        }
//        else{
//            tvLUom.setVisibility(View.VISIBLE);
//            tvLUomCount.setVisibility(View.VISIBLE);
//            tvLUom.setText(LowerUOMname +" : ");
//            tvLUomCount.setText(String.valueOf(hloweruomqty));
//        }
//        try {
//            String upc = "";
//            String uomName = "";
//            int total = 0;
//            int adjTotal = 0;
//            int picQty = 0;
//            int picQtyAdj = 0;
//            for (int i = 0; i < batch_list.size(); i++) {
//                total = total + Integer.parseInt(batch_list.get(i).getLiQty());
//                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
//                batch_list.get(i).getLiQty();
//                if (adjTotal > 0) {
//                    sp_Reason.setEnabled(true);
//                    sp_Reason.setAlpha(1f);
//                } else {
//                    sp_Reason.setEnabled(false);
//                    sp_Reason.setAlpha(0.5f);
//                }
//            }
//            tvTotal.setText(String.valueOf(total));
//
//            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
//            //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
//            uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
//            if (reqUom.equals(uomId)) {
//                higheruomqty = total;
//                HigherUOMname = uomName;
//                HigherUOMnameId = uomId;
//
//                hloweruomqty = 0;
//                LowerUOMname = "";
//                LowerUOMnameId = "";
//
//                Adjhigheruomqty = adjTotal;
//                AdjHigherUOMname = uomName;
//                AdjHigherUOMnameId = uomId;
//
//                Adjhloweruomqty = 0;
//                AdjLowerUOMname = "";
//                AdjLowerUOMnameId = "";
//            } else {
//                picQty = total / Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
//                picQtyAdj = adjTotal / Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
//                higheruomqty = picQty;
//                HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
//                HigherUOMnameId = reqUom;
//                hloweruomqty = 0;
//                LowerUOMname = "";
//                LowerUOMnameId = "";
//                Adjhigheruomqty = picQtyAdj;
//                AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
//                AdjHigherUOMnameId = reqUom;
//
//                Adjhloweruomqty = 0;
//                AdjLowerUOMname = "";
//                AdjLowerUOMnameId = "";
//
//            }
//        if (higheruomqty==0){
//            tvHUom.setVisibility(View.GONE);
//            tvTotal.setVisibility(View.GONE);
//        }
//        else{
//            tvHUom.setVisibility(View.VISIBLE);
//            tvTotal.setVisibility(View.VISIBLE);
//            tvHUom.setText(HigherUOMname + " : ");
//            tvTotal.setText(String.valueOf(higheruomqty));
//        }

//            if (hloweruomqty == 0) {
//                tvLUom.setVisibility(View.GONE);
//                tvLUomCount.setVisibility(View.GONE);
//            } else {
//                tvLUom.setVisibility(View.VISIBLE);
//                tvLUomCount.setVisibility(View.VISIBLE);
//                tvLUom.setText(LowerUOMname + " : ");
//                tvLUomCount.setText(String.valueOf(hloweruomqty));
//            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

//
//    }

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
                String[] returnArrayL = getLQtyDistributionDb(uomList, String.valueOf(total));
                hloweruomqtyDb = Double.parseDouble(returnArrayL[1]);
                //hloweruomqty = ((hloweruomqty));
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);

                String[] returnArrayLAdj = getLQtyDistributionDb(uomList, String.valueOf(adjTotal));
                AdjhloweruomqtyDb = Double.parseDouble(returnArrayLAdj[1]);
                //hloweruomqty = ((hloweruomqty));
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
            }else {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, hUom));


                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));

                uomList.addAll(uomList1);

                String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(total));
                higheruomqtyDb = Double.parseDouble(returnArrayH[1]);
                // picQty = ((higheruomqty));
                HigherUOMnameId = (returnArrayH[0]);
                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

                String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                hloweruomqtyDb = Double.parseDouble(returnArrayL[1]);
                //hloweruomqty = ((hloweruomqty));
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);


                String[] returnArrayHAdj = getQtyDistributionDb(uomList, String.valueOf(adjTotal));
                AdjhigheruomqtyDb = Double.parseDouble(returnArrayHAdj[1]);
                // picQty = ((higheruomqty));
                AdjHigherUOMnameId = (returnArrayHAdj[0]);
                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);

                String[] returnArrayLAdj = getLQtyDistributionDb(uomList, returnArrayHAdj[2]);
                AdjhloweruomqtyDb = Double.parseDouble(returnArrayLAdj[1]);
                //hloweruomqty = ((hloweruomqty));
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
            }


//
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            tvHUom.setText(HigherUOMname + " : ");
            tvTotal.setText(String.valueOf(higheruomqtyDb));
//        }

            if (hloweruomqtyDb == 0) {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            } else {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
                tvLUom.setText(LowerUOMname + " : ");
                tvLUomVal.setText(String.valueOf(hloweruomqtyDb));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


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
    private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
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

    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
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

    private void initItemsRecylerView() {
       try{
        rvItems= findViewById(R.id.rvbatch);
        setCustomerLayoutManager();
        loadInBatchAdapter = new NotDeliveredBatchNewAdapter( this, batch_list,weighingItem, status);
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

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}