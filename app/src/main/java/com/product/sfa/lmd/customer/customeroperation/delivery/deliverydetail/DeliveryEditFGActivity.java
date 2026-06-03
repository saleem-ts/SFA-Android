package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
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
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;
import java.util.Locale;

public class DeliveryEditFGActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners  {

    View inventView;
    RelativeLayout rl1;
    ImageView ivBack,ivSearch, ivClear, ivFilter;
    EditText etSearch;
    TextView tvTitle,tvNodata,tvHigherDelQty,tvhigherSysQty,tvLowerSysQty,tvHigherSysQtyUom,tvLowerSysQtyUom;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private DeliveryEditAdapter deliveryEditAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHDelUom,tvLDelUom,tvLDelUomVal,tvItemDesc;
    String ItemCode,ItemName,Type,Location,ItemId,isPage,ItemDesc,higherPrice,lowerPrice;
    String Index,status;
    String HigherUOMname =" ",HigherUOMnameId="",sysHUom,sysHUomName,sysHQty,sysLUom,sysLUomName,sysLQty,approvalStatus,sysLuomId;
    String LowerUOMname =" ",LowerUOMnameId =" ",lineNumber,weighingItem;
    int higheruomqty;
    int hloweruomqty;
    double higheruomqtyDb;
    double hloweruomqtyDb;
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,reasonId="";
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ",transType;
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    double AdjhigheruomqtyDb;
    double AdjhloweruomqtyDb;
    Spinner sp_Reason;
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    SpinnerAdapter spReasonAdapter;
    RecyclerView rvItems;
    String[] Item_Name = {"25/4/2023","25/4/2023"};
    String[] Item_Code={"PR72635","PR72635"};
    String[] Cs_Price={"PC","PC"};
    String[] Pc_Price={"10","6"};
    String[] Cs_Qty={"7777","5"};
    String[] Pc_Qty={"10","9."};
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        DeliveryBatchTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delivery_edit);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        setSpinnerReason();
        listner();
    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent("backClick");
        intent.putExtra("isBatch", "Y");
        intent.setPackage(getPackageName());
        sendBroadcast(intent);
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            Type = getIntent().getStringExtra("Type");
            ItemId = getIntent().getStringExtra("ItemId");
            Index = (getIntent().getStringExtra("Index"));
            dspId = (getIntent().getStringExtra("dspId"));
            sysHQty = (getIntent().getStringExtra("sysHQty"));
            sysHUomName = (getIntent().getStringExtra("sysHuomName"));
            sysLUomName = (getIntent().getStringExtra("sysLuom"));
            sysHUom = (getIntent().getStringExtra("sysHuomId"));
            sysLUom = (getIntent().getStringExtra("sysLuomId"));
            sysLQty = (getIntent().getStringExtra("sysLQty"));
            isPage = (getIntent().getStringExtra("isPage"));
            approvalStatus = (getIntent().getStringExtra("ApprovalStatus"));
            lineNumber = (getIntent().getStringExtra("lineNumber"));
            ItemDesc = (getIntent().getStringExtra("ItemDesc"));
            sysLuomId = (getIntent().getStringExtra("sysLuomId"));

            reasonId = (getIntent().getStringExtra("reasonId"));
            transType = (getIntent().getStringExtra("transType"));

            higherPrice = (getIntent().getStringExtra("higherPrice"));
            lowerPrice = (getIntent().getStringExtra("lowerPrice"));
            weighingItem = (getIntent().getStringExtra("weighingItem"));

        }
        else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
        getItemData();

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
            tvItemCode = findViewById(R.id.tv_item_code_delivery_edit);
            tvItemName = findViewById(R.id.tv_item_name_delivery_edit);
            tvItemDesc = findViewById(R.id.tv_item_desc_delivery_edit);
            //tvType = findViewById(R.id.tv_trans_load_in_details_adapter);
            // tvLocation = findViewById(R.id.tv_trans_type_load_in_details_adapter);
            sp_Reason = findViewById(R.id.sp_Reason);
            tvHigherSysQtyUom = findViewById(R.id.tv_total_sys_qty_Uom);
            tvhigherSysQty = findViewById(R.id.tv_total_sys_qty_Uom_count);
            tvLowerSysQtyUom = findViewById(R.id.tv_total_sys_qty_Uom1);
            tvLowerSysQty = findViewById(R.id.tv_total_load_sys_Uom_count1);
            languageManager = new LanguageManager(this);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

    }
    private void initValuesToViews(){
//        try {
            tvTitle.setText(R.string.Delivery_item_details);

        tvItemName.setText(ItemName);
            tvItemCode.setText(ItemCode);
            tvItemDesc.setText(ItemDesc);

               // String isDecimal = ItemsUOMTableAdapter.getUomIsDecimal(sysHUom);
//                String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
//                int qty = Integer.parseInt(sysHQty);
//                int totalQty = Integer.parseInt(sysHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
//
//                if (Integer.parseInt(sysHQty) > 0) {
//
//                    tvHigherSysQtyUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + sysHQty);
//
//                    if (sysHUom.equals(uomId)) {
//
//                        tvHigherSysQtyUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + sysHQty);
//                    } else {
//
//                        tvHigherSysQtyUom.setText(ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " - " + sysHQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + sysHQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHUom) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
//                    }
//                }
        ///
        int totalQty=0,totalQtyLower=0;
        double totalQtyDb=0,totalQtyLowerDb=0;
        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
        if (!sysHQty.equals("") && Double.parseDouble(sysHQty)>0) {
//            if(weighingItem.equals("Y")){
//                totalQtyDb = Double.parseDouble(sysHQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
//                tvHigherSysQtyUom.setVisibility(View.VISIBLE);
//
//                tvHigherSysQtyUom.setText(sysHUomName + " - " + sysHQty);
//                tvHigherSysQtyUom.setText(sysHUomName +" - " +String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(sysHQty)));
//                if (sysHUom.equals(uomId)) {
//                    tvHigherSysQtyUom.setText(sysHUomName +" - " +String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(sysHQty)));
//                } else {
//
//                    tvHigherSysQtyUom.setText(sysHUomName + " - " + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(sysHQty)) + " " + "(" + " 1 " + sysHUomName + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(sysHQty)) + " " + sysHUomName + " = " + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", totalQtyDb) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//                    tvHigherSysQtyUom.setText(sysHUomName + " - " + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(sysHQty)) + " " + "(" + " 1 " + sysHUomName + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(sysHQty)) + " " + sysHUomName + " = " + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", totalQtyDb) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//                }
//            }
//            else
            {
                totalQty = Integer.parseInt(sysHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));


                tvHigherSysQtyUom.setVisibility(View.VISIBLE);

                tvHigherSysQtyUom.setText(sysHUomName + " - " + sysHQty);

                if (sysHUom.equals(uomId)) {

                    tvHigherSysQtyUom.setText(sysHUomName + " - " + sysHQty);
                } else {

                    tvHigherSysQtyUom.setText(sysHUomName + " - " + sysHQty + " " + "(" + " 1 " + sysHUomName + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + sysHQty + " " + sysHUomName + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                }
            }
        } else {

            tvLowerSysQtyUom.setVisibility(View.GONE);
            tvHigherSysQtyUom.setVisibility(View.VISIBLE);
//            if(weighingItem.equals("Y")){
//                totalQtyLowerDb = Double.parseDouble(sysLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId));
//                tvHigherSysQtyUom.setText(sysLUomName + " - " + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(sysLQty)));
//                tvHigherSysQtyUom.setText(sysLUomName + " - " + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(sysLQty)) + " " + "(" + " 1 " + sysLUomName + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(sysLQty)) + " " + sysLUomName + " = " + String.valueOf(totalQtyLowerDb) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//            }
//            else
            {
                totalQtyLower = Integer.parseInt(sysLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId));
                tvHigherSysQtyUom.setText(sysLUomName + " - " + sysLQty);
                tvHigherSysQtyUom.setText(sysLUomName + " - " + sysLQty + " " + "(" + " 1 " + sysLUomName + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + sysLQty + " " + sysLUomName + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
            }

        }
        if (!sysLQty.equals("") && Double.parseDouble(sysLQty)>0) {
            if (!sysHQty.equals("") && Double.parseDouble(sysHQty)>0){
//                if(weighingItem.equals("Y")){
//                    totalQtyLowerDb = Double.parseDouble(sysLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId));
//                    tvLowerSysQtyUom.setVisibility(View.VISIBLE);
//                    tvLowerSysQtyUom.setText(sysLUomName + " - " + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(sysLQty)));
//                    tvLowerSysQtyUom.setText(sysLUomName + " - " + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(sysLQty)) + " " + "(" + " 1 " + sysLUomName + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(sysLQty)) + " " + sysLUomName + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//                }
//                else
                {
                    totalQtyLower = Integer.parseInt(sysLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId));
                    tvLowerSysQtyUom.setVisibility(View.VISIBLE);
                    tvLowerSysQtyUom.setText(sysLUomName + " - " + sysLQty);
                    tvLowerSysQtyUom.setText(sysLUomName + " - " + sysLQty + " " + "(" + " 1 " + sysLUomName + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + sysLQty + " " + sysLUomName + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                }

            }

        }
        else {
            tvLowerSysQtyUom.setVisibility(View.GONE);
        }

            if (isPage.equals("Approval")) {
                sp_Reason.setEnabled(false);
                sp_Reason.setAlpha(0.5f);
            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

    }
    private void setSpinnerReason() {
        try {
            spReasonList.clear();
            ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("OBD");
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.select_reasons));
            spReasonList.add(dataModel);
            for (int i = 0; i < location.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(location.get(i).getId());
                if(languageManager.getLang().equals("en"))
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
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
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
    public Boolean getTotalBatchQty() {
//        if(weighingItem.equals("Y")){
//            double totalQty = 0;
//            double uomUPCH;
//            double uomUPCL;
//            String Huom;
//            if (sysHQty.equals("0")) {
//                Huom = "0";
//            } else {
//                Huom = sysHUom;
//            }
//            uomUPCH = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, Huom));
//            uomUPCL = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLUom));
//            for (int i = 0; i < batch_list.size(); i++) {
//                totalQty = totalQty + Double.parseDouble(batch_list.get(i).getLiQty());
//            }
//            if (uomUPCH > 0 && totalQty % uomUPCH == 0) {
////            int rem = totalQty / uomUPCH ;
////            int l =totalQty-(rem * uomUPCL);
////            if (l % uomUPCL == 0)
//                return true;
////            else
////                return false;
//            } else {
//                if (sysLQty.equals("0"))
//                    return false;
//                else {
//                    if (sysHQty.equals("0")) {
//                        double rem = totalQty % uomUPCL;
//                        if (rem == 0)
//                            return true;
//                        else
//                            return false;
//                    } else {
//                        double rem = totalQty % uomUPCH;
//                        if (rem % uomUPCL == 0)
//                            return true;
//                        else
//                            return false;
//                    }
//                }
//            }
//        }
//        else
        {
            int totalQty = 0;
            int uomUPCH;
            int uomUPCL;
            String Huom;
            if (sysHQty.equals("0")) {
                Huom = "0";
            } else {
                Huom = sysHUom;
            }
            uomUPCH = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, Huom));
            uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLUom));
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
                if (sysLQty.equals("0"))
                    return false;
                else {
                    if (sysHQty.equals("0")) {
                        int rem = totalQty % uomUPCL;
                        if (rem == 0)
                            return true;
                        else
                            return false;
                    } else {
                        int rem = totalQty % uomUPCH;
                        if (rem % uomUPCL == 0)
                            return true;
                        else
                            return false;
                    }
                }
            }
        }

    }
    private void listner(){
        rl1.setOnClickListener(view -> {
            Intent intent = new Intent("backClick");
            intent.putExtra("isBatch", "Y");
            intent.setPackage(getPackageName());
            sendBroadcast(intent);
            finish();
        });

        btDone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    String uomUpc = RouteItemsSelUOMTableAdapter.getPrdUomUpc(ItemId, sysHUom);
                    String hPrice="0",lPrice="0";
                    int completeFlag=0;
//                    if(weighingItem.equals("N")){
                        if(getTotalBatchQty()) {
                            completeFlag=1;
                        }
                        else {
                            completeFlag=0;
                        }
//                    }
//                    else
//                    {
//                        completeFlag=1;
//                    }
                if(completeFlag==1) {
                    if (isDataChangeInAddNew()) {
                            if (isPage.equals("Approval")) {
                                for (int i = 0; i < batch_list.size(); i++) {
                                    DeliveryBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), spReasonList.get(sp_Reason.getSelectedItemPosition()).getId(), dspId, lineNumber, batch_list.get(i).getDspSerialId(),transType);
                                }
                                if(sysLUom.equals(HigherUOMnameId)){
                                    hPrice=lowerPrice;
                                    lPrice="0.00";
                                }
                                else {
                                    hPrice=higherPrice;
                                    lPrice=lowerPrice;
                                }
//                                if(weighingItem.equals("Y")){
//                                    Intent intent = new Intent();
//                                    intent.putExtra("Huom", HigherUOMnameId);
//                                    intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
//                                    intent.putExtra("Luom", LowerUOMnameId);
//                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
//                                    intent.putExtra("AdjHuom", AdjHigherUOMnameId);
//                                    intent.putExtra("AdjHuomVal", String.valueOf(AdjhigheruomqtyDb));
//                                    intent.putExtra("AdjLuom", AdjLowerUOMnameId);
//                                    intent.putExtra("AdjLuomVal", String.valueOf(AdjhloweruomqtyDb));
//                                    intent.putExtra("Index", String.valueOf(Index));
//                                    intent.putExtra("PrdId", ItemId);
//                                    intent.putExtra("DelHUomName", HigherUOMname);
//                                    intent.putExtra("DelLUomName", LowerUOMname);
//                                    intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
//                                    intent.putExtra("higherPrice", hPrice);
//                                    intent.putExtra("lowerPrice", lPrice);
//                                    setResult(RESULT_OK, intent);
//                                    finish();
//                                }
//                                else
                                {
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
                                    intent.putExtra("PrdId", ItemId);
                                    intent.putExtra("DelHUomName", HigherUOMname);
                                    intent.putExtra("DelLUomName", LowerUOMname);
                                    intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                    intent.putExtra("higherPrice", hPrice);
                                    intent.putExtra("lowerPrice", lPrice);
                                    setResult(RESULT_OK, intent);
                                    finish();
                                }
                            } else {
                                if (spReasonList.get(sp_Reason.getSelectedItemPosition()).getId().equals("0")) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                                } else {
                                    for (int i = 0; i < batch_list.size(); i++) {
                                        DeliveryBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), spReasonList.get(sp_Reason.getSelectedItemPosition()).getId(), dspId, lineNumber, batch_list.get(i).getDspSerialId(),transType);
                                    }
                                    if(sysLUom.equals(HigherUOMnameId)){
                                        hPrice=lowerPrice;
                                        lPrice="0.00";
                                    }
                                    else {
                                        hPrice=higherPrice;
                                        lPrice=lowerPrice;
                                    }
//                                    if(weighingItem.equals("Y")){
//                                        Intent intent = new Intent();
//                                        intent.putExtra("Huom", HigherUOMnameId);
//                                        intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
//                                        intent.putExtra("Luom", LowerUOMnameId);
//                                        intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
//                                        intent.putExtra("AdjHuom", AdjHigherUOMnameId);
//                                        intent.putExtra("AdjHuomVal", String.valueOf(AdjhigheruomqtyDb));
//                                        intent.putExtra("AdjLuom", AdjLowerUOMnameId);
//                                        intent.putExtra("AdjLuomVal", String.valueOf(AdjhloweruomqtyDb));
//                                        intent.putExtra("Index", String.valueOf(Index));
//                                        intent.putExtra("PrdId", ItemId);
//                                        intent.putExtra("DelHUomName", HigherUOMname);
//                                        intent.putExtra("DelLUomName", LowerUOMname);
//                                        intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
//                                        intent.putExtra("higherPrice", hPrice);
//                                        intent.putExtra("lowerPrice", lPrice);
//                                        setResult(RESULT_OK, intent);
//                                        finish();
//                                    }
//                                    else
                                    {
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
                                        intent.putExtra("PrdId", ItemId);
                                        intent.putExtra("DelHUomName", HigherUOMname);
                                        intent.putExtra("DelLUomName", LowerUOMname);
                                        intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                        intent.putExtra("higherPrice", hPrice);
                                        intent.putExtra("lowerPrice", lPrice);
                                        setResult(RESULT_OK, intent);
                                        finish();
                                    }

                                }
                            }
                        }
                    else {
                            for (int i = 0; i < batch_list.size(); i++) {
                                DeliveryBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), spReasonList.get(sp_Reason.getSelectedItemPosition()).getId(), dspId, lineNumber, batch_list.get(i).getDspSerialId(),transType);
                            }
                            if(sysLUom.equals(HigherUOMnameId)){
                            hPrice=lowerPrice;
                            lPrice="0.00";
                            }
                            else {
                            hPrice=higherPrice;
                            lPrice=lowerPrice;
                             }
//                            if(weighingItem.equals("Y")){
//                                Intent intent = new Intent();
//                                intent.putExtra("Huom", HigherUOMnameId);
//                                intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
//                                intent.putExtra("Luom", LowerUOMnameId);
//                                intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
//                                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
//                                intent.putExtra("AdjHuomVal", String.valueOf(AdjhigheruomqtyDb));
//                                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
//                                intent.putExtra("AdjLuomVal", String.valueOf(AdjhloweruomqtyDb));
//                                intent.putExtra("Index", String.valueOf(Index));
//                                intent.putExtra("PrdId", ItemId);
//                                intent.putExtra("DelHUomName", HigherUOMname);
//                                intent.putExtra("DelLUomName", LowerUOMname);
//                                intent.putExtra("higherPrice", hPrice);
//                                intent.putExtra("lowerPrice", lPrice);
//                                intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
//                                setResult(RESULT_OK, intent);
//                                finish();
//                            }
//                            else
                            {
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
                                intent.putExtra("PrdId", ItemId);
                                intent.putExtra("DelHUomName", HigherUOMname);
                                intent.putExtra("DelLUomName", LowerUOMname);
                                intent.putExtra("higherPrice", hPrice);
                                intent.putExtra("lowerPrice", lPrice);
                                intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                setResult(RESULT_OK, intent);
                                finish();
                            }

                        }
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.total_batches_entered_are_not_matching_with_the_selling_uom_try_entering_proper_values),
                                getResources().getString(R.string.ok), "", "", null);
                    }


                }
                catch (Exception e){
                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
                }
            }
        });

    }

//    public Boolean getTotalBatchQty() {
//        int totalQty = 0;
//        int uomUPCH;
//        int uomUPCL;
//        uomUPCH = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
//        uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLUom));
//        for (int i = 0; i < batch_list.size(); i++) {
//            totalQty = totalQty + Integer.parseInt(batch_list.get(i).getLiQty());
//        }
//        if (totalQty % uomUPCH == 0) {
////            int rem = totalQty / uomUPCH ;
////            int l =totalQty-(rem * uomUPCL);
////            if (l % uomUPCL == 0)
//            return true;
////            else
////                return false;
//        } else {
//            if(sysLQty.equals("0"))
//                return false;
//            else {
//                int rem = totalQty % uomUPCH;
//                if (rem % uomUPCL == 0)
//                    return true;
//                else
//                    return false;
//            }
//        }
//
//    }

    public Boolean getTotalBatchQty(String uomUpc) {
        int totalQty = 0;
        for (int i = 0; i < batch_list.size(); i++) {
            totalQty = totalQty + Integer.parseInt(batch_list.get(i).getLiQty());
        }
        if (totalQty % Integer.parseInt(uomUpc) == 0) {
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
            if (!((Double.parseDouble(batch_list.get(i).getAdjQty())==0) || (Double.parseDouble(batch_list.get(i).getAdjQty())==0))) {
                return true;
            }
        }
        return false;
    }


    private void getItemData() {
//        try {
            batch_list.clear();
            ArrayList<BatchArrayList> model = DeliveryBatchTableAdapter.getAllBatchData(ItemId, dspId,"FG");
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setDspSerialId(model.get(i).getDspSerialId());
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHUom));
                if (model.get(i).getBatch_Uom().equals("")) {
                    data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
                } else {
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                }
                data.setSysQty(model.get(i).getSysQty());
                data.setAdjQty(model.get(i).getAdjQty());
                data.setLiQty(model.get(i).getLiQty());
//                data.setWeighingItem(weighingItem);
                batch_list.add(data); //saving data into arraylist
            }
            deliveryEditAdapter.notifyDataSetChanged();
            //tvHigherSysQtyUom.setText();


//               if(weighingItem.equals("Y")){
//                   updateTotalDecimal();
//               }
//               else
               {
                   updateTotal();
               }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

    }

    private void initItemsRecylerView() {
        rvItems= findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        deliveryEditAdapter = new DeliveryEditAdapter(this, batch_list,isPage);
        rvItems.setAdapter(deliveryEditAdapter);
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
        try {
            String upc = "";
            String uomName = "";
            int total = 0;
            int adjTotal = 0;
            int picQtyAdj = 0, picLowerAdj = 0;
            int picQty = 0, picLowerQty = 0;

            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Integer.parseInt(batch_list.get(i).getLiQty());
                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
                batch_list.get(i).getLiQty();
            }
            tvHigherDelQty.setText(String.valueOf(total));

            String lUom, hUom;
            if (sysHQty.equals("0")) {
                hUom = "0";
            } else {
                hUom = sysHUom;
            }
            if (sysLQty.equals("0")) {
                lUom = "0";
            } else {
                lUom = sysLUom;
            }

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();

            if (sysHQty.equals("0")) {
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
            } else {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, hUom));


                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));

                uomList.addAll(uomList1);

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total));
                higheruomqty = Integer.parseInt(returnArrayH[1]);
                HigherUOMnameId = (returnArrayH[0]);
                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);


                String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(adjTotal));
                Adjhigheruomqty = Integer.parseInt(returnArrayHAdj[1]);
                AdjHigherUOMnameId = (returnArrayHAdj[0]);
                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);

                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
                Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
            }

            tvHDelUom.setVisibility(View.VISIBLE);
            tvHigherDelQty.setVisibility(View.VISIBLE);
            tvHDelUom.setText(HigherUOMname + " : ");
            tvHigherDelQty.setText(String.valueOf(higheruomqty));
//        }

            if (hloweruomqty == 0) {
                tvLDelUom.setVisibility(View.GONE);
                tvLDelUomVal.setVisibility(View.GONE);
            } else {
                tvLDelUom.setVisibility(View.VISIBLE);
                tvLDelUomVal.setVisibility(View.VISIBLE);
                tvLDelUom.setText(LowerUOMname + " : ");
                tvLDelUomVal.setText(String.valueOf(hloweruomqty));
            }
            if (!isDataChangeInAddNew()) {
                sp_Reason.setEnabled(false);
                sp_Reason.setAlpha(0.5f);
            } else {
                sp_Reason.setEnabled(true);
                sp_Reason.setAlpha(1.0f);
            }
        }
                catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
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
    public void updateTotalDecimal() {
        String upc = "";
        String uomName = "";
        double total = 0;
        double adjTotal = 0;


        for (int i = 0; i < batch_list.size(); i++) {
            total = total + Double.parseDouble(batch_list.get(i).getLiQty());
            adjTotal = adjTotal + Double.parseDouble(batch_list.get(i).getAdjQty());
            batch_list.get(i).getLiQty();
        }
        tvHigherDelQty.setText(String.valueOf(total));

        String lUom, hUom;
        if (sysHQty.equals("0")) {
            hUom = "0";
        } else {
            hUom = sysHUom;
        }
        if (sysLQty.equals("0")) {
            lUom = "0";
        } else {
            lUom = sysLUom;
        }

        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();

        if (sysHQty.equals("0")) {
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
        } else {
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, hUom));


            ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
            uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));

            uomList.addAll(uomList1);

            String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(total));
            higheruomqtyDb = Double.parseDouble(returnArrayH[1]);
            HigherUOMnameId = (returnArrayH[0]);
            HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

            String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
            hloweruomqtyDb = Double.parseDouble(returnArrayL[1]);
            LowerUOMnameId = (returnArrayL[0]);
            LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);


            String[] returnArrayHAdj = getQtyDistributionDb(uomList, String.valueOf(adjTotal));
            AdjhigheruomqtyDb = Double.parseDouble(returnArrayHAdj[1]);
            AdjHigherUOMnameId = (returnArrayHAdj[0]);
            AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);

            String[] returnArrayLAdj = getLQtyDistributionDb(uomList, returnArrayHAdj[2]);
            AdjhloweruomqtyDb = Double.parseDouble(returnArrayLAdj[1]);
            AdjLowerUOMnameId = (returnArrayLAdj[0]);
            AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
        }

        tvHDelUom.setVisibility(View.VISIBLE);
        tvHigherDelQty.setVisibility(View.VISIBLE);
        tvHDelUom.setText(HigherUOMname + " : ");
        //tvHigherDelQty.setText(String.valueOf(higheruomqtyDb));
        tvHigherDelQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", higheruomqtyDb));

//        }

        if (hloweruomqtyDb == 0) {
            tvLDelUom.setVisibility(View.GONE);
            tvLDelUomVal.setVisibility(View.GONE);
        } else {
            tvLDelUom.setVisibility(View.VISIBLE);
            tvLDelUomVal.setVisibility(View.VISIBLE);
            tvLDelUom.setText(LowerUOMname + " : ");
           // tvLDelUomVal.setText(String.valueOf(hloweruomqtyDb));
            tvLDelUomVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", hloweruomqtyDb));

        }
        if (!isDataChangeInAddNew()) {
            sp_Reason.setEnabled(false);
            sp_Reason.setAlpha(0.5f);
        } else {
            sp_Reason.setEnabled(true);
            sp_Reason.setAlpha(1.0f);
        }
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
//
}
