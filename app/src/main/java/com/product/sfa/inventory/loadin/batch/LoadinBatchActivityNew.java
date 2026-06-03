package com.product.sfa.inventory.loadin.batch;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;
import java.util.Locale;

public class LoadinBatchActivityNew extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners,ReasonListener  {

    View inventView,batch_header,footerlayout;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty;
    LinearLayout llhuomval,llluomval,llhuom,llluom;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private LoadInBatchAdapterNew loadInBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc;
    TextView tvHUomQtypcs,tvLUomQtypcs,tvLUomQty;
    LinearLayout llPromotionType;
    String ItemCode,ItemName,ItemNameArabic,Type,Location,ItemId,ItemDesc,VanToVanFlag;
    String Index,status,reqQty,reqLowerUom,reqLowerQty;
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
    double AdjhloweruomqtyDb,totalQtyD=0.0;
    int totalQty = 0,totalQtyLower=0;
    double totalQtyLowerDb=0.0,totalQtyDb=0.0;
    Spinner sp_Reason;
    RecyclerView rvItems;
    String reasonId;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
//        try {
        LoadInBatchTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loadin_batch_new);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        getItemData();
        if(weighingItem.equals("Y")){
            updateTotalDecimal();
        }
        else {
            updateTotal();
        }
////        updateTotal();
        listner();
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            ItemNameArabic = getIntent().getStringExtra("ItemNameArabic");
            Type = getIntent().getStringExtra("Type");
            Location = getIntent().getStringExtra("Location");
            ItemId = getIntent().getStringExtra("ItemId");
            Index = (getIntent().getStringExtra("Index"));
            dspId = (getIntent().getStringExtra("dspId"));
            weighingItem = (getIntent().getStringExtra("weighingItem"));
            status = (getIntent().getStringExtra("status"));
            VanToVanFlag = (getIntent().getStringExtra("VanToVanFlag"));
            lineNumber = (getIntent().getStringExtra("lineNumber"));
            reqUom = (getIntent().getStringExtra("reqUom"));
            reqQty = (getIntent().getStringExtra("reqQty"));
            ItemDesc = (getIntent().getStringExtra("ItemDesc"));
            reasonId = (getIntent().getStringExtra("reasonId"));
            reqLowerUom = (getIntent().getStringExtra("reqLowerUom"));
            reqLowerQty = (getIntent().getStringExtra("reqLowerQty"));

        }
        else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    private void cast() {
//        try {
            inventView = findViewById(R.id.abl_customer_selection);
            footerlayout = findViewById(R.id.footerLayout);
            rl1 = inventView.findViewById(R.id.rl_title);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            tvNodata = findViewById(R.id.tv_nodata);
        tvHUom  =footerlayout.findViewById(R.id.tv_total_load_qty_Uom);
        tvTotal  = footerlayout.findViewById(R.id.tvSelHQty);
            tvLUom =footerlayout.findViewById(R.id.tvLuom);
            tvLUomVal =footerlayout.findViewById(R.id.tvSelLQty);
            btDone = footerlayout.findViewById(R.id.btn_done_loadin_batch);
            batch_header = findViewById(R.id.batch_selection);
            tvItemCode = batch_header.findViewById(R.id.tv_product_code);
            tvItemName = batch_header.findViewById(R.id.tv_product_name);
            tvHUomQtypcs = batch_header.findViewById(R.id.huomqtyinpcs);
            tvLUomQtypcs = batch_header.findViewById(R.id.luomqtyinpcs);
            tvHUomQty = batch_header.findViewById(R.id.huomqty);
            tvLuomQty = batch_header.findViewById(R.id.luomqty);
             llhuomval = batch_header.findViewById(R.id.ll_huomval);
             llluomval = batch_header.findViewById(R.id.ll_luomval);
             llhuom = batch_header.findViewById(R.id.llhuom);
             llluom = batch_header.findViewById(R.id.lluom);
//            tvType = findViewById(R.id.tv_trans_load_in_details_adapter);
//            llPromotionType = findViewById(R.id.li_promotion_type);
//            tvLocation = findViewById(R.id.tv_trans_type_load_in_details_adapter);
//            tvHUomName = findViewById(R.id.tv_higher_uom_name_batch);
//            tvLowerUomName = findViewById(R.id.tv_lower_uom_name_batch);
//            tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_batch);
//            tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_batch);
            //sp_Reason = findViewById(R.id.sp_Reason);
//            rlReason = findViewById(R.id.rl_reason);
//            ivReason = findViewById(R.id.iv_reason);
            languageManager = new LanguageManager(this);
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }



    }

    private void initValuesToViews(){
//        try {
            tvTitle.setText(getResources().getString(R.string.load_in_item_detail));
            if(languageManager.getLang().equals("en"))
                tvItemName.setText(ItemName);
            else
                tvItemName.setText(ItemNameArabic);
            tvItemCode.setText(ItemCode);
//            tvType.setText(Type);
//            if (Type.equals("0")) {
//                llPromotionType.setVisibility(View.GONE);
//            } else {
//                llPromotionType.setVisibility(View.VISIBLE);
//            }
//            tvLocation.setText(Location);

            if(weighingItem.equals("N")) {
                String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
               // int qty = Integer.parseInt(reqQty);
                totalQty = Integer.parseInt(reqQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));


                if (Integer.parseInt(reqQty) > 0) {

//                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);

                    if (reqUom.equals(uomId)) {

                        tvHUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
                    } else {

//                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
                        tvHUomQtypcs.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                        tvHUomQty.setText(reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                    }
                }

                totalQtyLower = Integer.parseInt(reqLowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom));

                if (Integer.parseInt(reqLowerQty) > 0) {

//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);

                    if (reqUom.equals(uomId)) {

                        tvLUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
                    } else {

//                        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
                        tvLUomQtypcs.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId)  );
                        tvLuomQty.setText(reqLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                    }
                }else{
                    llluomval.setVisibility(View.GONE);
                    llluom.setVisibility(View.GONE);
                }
            }
            else {
                String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
               // int qty = Integer.parseInt(reqQty);
                llluomval.setVisibility(View.GONE);
                llhuomval.setVisibility(View.GONE);
                llluom.setVisibility(View.GONE);
                totalQtyDb = Double.parseDouble(reqQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));


                if (Double.parseDouble(reqQty) > 0) {

//                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);

                    if (reqUom.equals(uomId)) {

                        tvHUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + reqQty);
                    } else {

                        tvHUomQtypcs.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                        tvHUomQty.setText(reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                    }
                }

                totalQtyLowerDb = Double.parseDouble(reqLowerQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom));

                if (Double.parseDouble(reqLowerQty) > 0) {

//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);

                    if (reqUom.equals(uomId)) {

                        tvLUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
                    } else {

                        tvLUomQtypcs.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId)  );
                        tvLuomQty.setText(reqLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                    }
                }
            }
        String editStatus= LoginSharedPref.getIsloadinedit();
            if (status.equals("LD") || status.equals("ND") || VanToVanFlag.equals("TI") ||editStatus.equals("N")) {
//                rlReason.setEnabled(false);
                btDone.setVisibility(View.GONE);
//                rlReason.setAlpha(0.5f);
            } else {
//                rlReason.setEnabled(true);
//                rlReason.setAlpha(1.0f);
            }

//            if (reasonId.equals("0")) {
//                ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
//            } else {
//                ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
//            }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }


    }
    private void listner(){
//        try {
            rl1.setOnClickListener(view -> {
                finish();
            });

//            rlReason.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    if (Integer.parseInt(reasonId) > 0) {
//                        ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
//                        reasonId = "0";
////                    rlAddBatch.setEnabled(true);
////                    rlAddBatch.setAlpha(1.0f);
//                        initItemsRecylerView();
//                    } else {
//                        ReasonFragment reasonDialogFragment = new ReasonFragment();
//                        Bundle bundle = new Bundle();
//                        reasonDialogFragment.setArguments(bundle);
//                        reasonDialogFragment.show(getSupportFragmentManager(), "showImage");
//                    }
//                }
//            });

            btDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                  //  String uomUpc = RouteItemsSelUOMTableAdapter.getPrdUomUpc(ItemId, HigherUOMnameId);
                   // int completeFlag = 0;
//                        if (getTotalBatchQty(uomUpc)) {
//                            completeFlag = 1;
//                        } else {
//                            completeFlag = 0;
//                        }

//                    if (completeFlag == 1) {
                    if (status.equals("LD")){
                        finish();

                    }else {

                        if (!(status.equals("LD") || status.equals("PL") || status.equals("ND") || VanToVanFlag.equals("TI"))) {
//                            if (isDataChangeInAddNew() || !(reasonId.equals("0"))) {
                                for (int i = 0; i < batch_list.size(); i++) {
                                    LoadInBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), dspId, batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId());
                                }
                                if(weighingItem.equals("Y")){
                                    Intent intent = new Intent();
                                    intent.putExtra("Huom", HigherUOMnameId);
                                    intent.putExtra("HuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", higheruomqtyDb));
                                    intent.putExtra("Luom", LowerUOMnameId);
                                    intent.putExtra("LuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", hloweruomqtyDb));
                                    intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                    intent.putExtra("AdjHuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", AdjhigheruomqtyDb));
                                    intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                    intent.putExtra("AdjLuomVal", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", AdjhloweruomqtyDb));

                                    intent.putExtra("Index", String.valueOf(Index));
                                    // intent.putExtra("reasonId", reasonId);
                                    setResult(RESULT_OK, intent);
                                    finish();
                                }
                                else {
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
                                    // intent.putExtra("reasonId", reasonId);
                                    setResult(RESULT_OK, intent);
                                    finish();
                                }

//                            } else {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_select_any_reason_for_not_loadin), getResources().getString(R.string.ok), "", "", "");
//                            }

                        }
//                    } else {
//                        showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
//                                "Ok", "", "", null);
//                    }
                    }
                }

            });
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }




//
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
            if (!(batch_list.get(i).getLiQty().equals("0") || batch_list.get(i).getLiQty().equals("0.000"))) {
                return true;
            }
        }
        return false;
    }

    private void getItemData() {
//        try {

            ArrayList<BatchArrayList> model = LoadInBatchTableAdapter.getAllBatchData(ItemId, dspId,"Y");
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
//                if (model.get(i).getBatch_Uom().equals("")) {
//                    data.setBatch_Uom(ItemsTableAdapter.getBaseUom(ItemId));
//                } else {
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
//                }
                data.setSysQty(model.get(i).getSysQty());
                data.setAdjQty(model.get(i).getAdjQty());
                data.setLiQty(model.get(i).getLiQty());
                data.setDspSerialId(model.get(i).getDspSerialId());
                data.setDspDetailId(model.get(i).getDspDetailId());
                batch_list.add(data); //saving data into arraylist

            }
            loadInBatchAdapter.notifyDataSetChanged(); //notify to the adapater
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }


    }

    private void initItemsRecylerView() {
//        try {
            rvItems = findViewById(R.id.rvbatch);
            setCustomerLayoutManager();
            loadInBatchAdapter = new LoadInBatchAdapterNew(this, batch_list, weighingItem, status, VanToVanFlag, reasonId);
            rvItems.setAdapter(loadInBatchAdapter);
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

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
//
    public void updateTotal() {
//        try {

            int total = 0;
            int adjTotal = 0;
            int picQty = 0,picLowerQty=0;
            int picQtyAdj = 0,picLowerQtyAdj=0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Integer.parseInt(batch_list.get(i).getLiQty());
                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
                batch_list.get(i).getLiQty();
            }
            tvTotal.setText(String.valueOf(total));
//         int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
//                picQty = total / uomUpc;
//                picLowerQty = total % uomUpc;
//                picQtyAdj = adjTotal / uomUpc;
//                picLowerQtyAdj = adjTotal % uomUpc;

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));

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




//
//            higheruomqty = picQty;
//                HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
//                HigherUOMnameId = reqUom;
//
//                hloweruomqty = picLowerQty;
//                LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqLowerUom);
//                LowerUOMnameId = reqLowerUom;
//                Adjhigheruomqty = picQtyAdj;
//                AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
//                AdjHigherUOMnameId = reqUom;
//
//                Adjhloweruomqty = picLowerQtyAdj;
//                AdjLowerUOMname = LowerUOMname;
//                AdjLowerUOMnameId = reqLowerUom;

//            }
//
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            tvHUom.setText(HigherUOMname + "  ");
            tvTotal.setText(String.valueOf(higheruomqty));
//        }

            if (hloweruomqty == 0) {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            } else {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
                tvLUom.setText(LowerUOMname + "  ");
                tvLUomVal.setText(String.valueOf(hloweruomqty));
            }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }

//
    }

    @Override
//
    public void updateTotalDecimal() {
//        try {

            double total = 0;
            double adjTotal = 0;
            double picQty = 0,picLowerQty=0;
            double picQtyAdj = 0,picLowerQtyAdj=0;
            for (int i = 0; i < batch_list.size(); i++) {
                String liQtyStr = batch_list.get(i).getLiQty();
                String adjQtyStr = batch_list.get(i).getAdjQty();

                if (liQtyStr.equals(".")) liQtyStr = "0";
                if (adjQtyStr.equals(".")) adjQtyStr = "0";

                if (liQtyStr.isEmpty()) liQtyStr = "0";
                if (adjQtyStr.isEmpty()) adjQtyStr = "0";
//                total = total + Double.parseDouble(batch_list.get(i).getLiQty());
//                adjTotal = adjTotal + Double.parseDouble(batch_list.get(i).getAdjQty());
                total = total + Double.parseDouble(liQtyStr);
                adjTotal = adjTotal + Double.parseDouble(adjQtyStr);
                batch_list.get(i).getLiQty();
            }
            tvTotal.setText(String.valueOf(total));
//         int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
//                picQty = total / uomUpc;
//                picLowerQty = total % uomUpc;
//                picQtyAdj = adjTotal / uomUpc;
//                picLowerQtyAdj = adjTotal % uomUpc;

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));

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




//
//            higheruomqty = picQty;
//                HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
//                HigherUOMnameId = reqUom;
//
//                hloweruomqty = picLowerQty;
//                LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqLowerUom);
//                LowerUOMnameId = reqLowerUom;
//                Adjhigheruomqty = picQtyAdj;
//                AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
//                AdjHigherUOMnameId = reqUom;
//
//                Adjhloweruomqty = picLowerQtyAdj;
//                AdjLowerUOMname = LowerUOMname;
//                AdjLowerUOMnameId = reqLowerUom;

//            }
//
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            tvHUom.setText(HigherUOMname + "  ");
            //tvTotal.setText(String.valueOf(higheruomqtyDb));
            tvTotal.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", higheruomqtyDb));


//        }

            if (hloweruomqtyDb == 0) {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            } else {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
                tvLUom.setText(LowerUOMname + "  ");
                tvLUomVal.setText(String.valueOf(hloweruomqtyDb));
                tvLUomVal.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", hloweruomqtyDb));

            }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }


    }


    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Complete")) {
//
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void reasonconfirm(String selectedId) {
        try {
            reasonId = selectedId;
            if (reasonId.equals("0")) {
                ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unchecked));
//
            } else {
                ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
//
            }
            initItemsRecylerView();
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

}
