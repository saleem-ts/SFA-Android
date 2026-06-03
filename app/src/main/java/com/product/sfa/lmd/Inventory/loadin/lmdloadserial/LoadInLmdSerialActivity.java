package com.product.sfa.lmd.Inventory.loadin.lmdloadserial;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.TargetApi;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.ReasonFragment;
import com.product.sfa.inventory.loadin.batch.ReasonListener;
import com.product.sfa.inventory.loadin.serial.serialListner;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadInLmdSerialActivity extends AppCompatActivity implements serialListner, CustomAlertDialog.OnAlertButtonClickListeners, ReasonListener {
    RelativeLayout rl_Back,rlReason;
    RecyclerView rvSerialBatch;
    CardView cvReason;
    TextView tvActivityTittle, tvItemCode, tvItemName, tvCategory, tvPcCount, tvType,tvUom,tvLUom,tvItemDesc,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty;
    View inventView;
    ImageView iv_un_checked, ivSelected,ivReason;
    Button btn_Done;
    public ProgressBar progressBar;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    String Checked  = "N", ItemName, ItemCode, location, type, itemId,dspId,status,lineNumber,ItemDesc;
    private ArrayList<BatchArrayList> serial_batch_List = new ArrayList<>();
    private LoadInLmdSerialAdapter serial_batch_Adapter;
    String HigherUOMname =" ",HigherUOMnameAdj =" ",sysHigherQty,sysLowerQty,sysHigherUom,sysLowerUom,SysActualLuom,SysActualHuom,SysActualHqty,SysActualLqty;
    String HigherUOMnameid =" ",HigherUOMnameidAdj =" ";
    String LowerUOMname =" ",LowerUOMnameAdj =" ";
    String LowerUOMnameid =" ",LowerUOMnameidAdj =" ",higher_price,lower_price;
    int higheruomqty,higheruomqtyAdj;
    int hloweruomqty,hloweruomqtyAdj;
    String Index,reasonId,vanToVanFlag,transType;
    LinearLayout liPromotionType;
    int totalQty = 0,totalQtyLower=0;
    Spinner sp_Reason;

    SpinnerAdapter spReasonAdapter;
    private ArrayList<SpinnerDataModel> spReasonList;
    String serial;
    private int checkedCount = 0;
    LanguageManager languageManager;

    private void getIntentValues() {
        try{
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            location = getIntent().getStringExtra("location");
            type = getIntent().getStringExtra("type");
            itemId = getIntent().getStringExtra("itemId");
            Index = (getIntent().getStringExtra("Index"));
            sysHigherQty = (getIntent().getStringExtra("sysHigherQty"));
            sysLowerQty = (getIntent().getStringExtra("sysLowerQty"));
            sysLowerUom = (getIntent().getStringExtra("sysLowerUom"));
            sysHigherUom = (getIntent().getStringExtra("sysHigherUom"));
            SysActualHqty = (getIntent().getStringExtra("SysActualHqty"));
            SysActualLqty = (getIntent().getStringExtra("SysActualLqty"));
            SysActualHuom = (getIntent().getStringExtra("SysActualHuom"));
            SysActualLuom = (getIntent().getStringExtra("SysActualLuom"));

            dspId = (getIntent().getStringExtra("dspId"));
            status = (getIntent().getStringExtra("status"));
            lineNumber = (getIntent().getStringExtra("lineNumber"));
            ItemDesc = (getIntent().getStringExtra("ItemDesc"));
            reasonId = (getIntent().getStringExtra("reasonId"));
            vanToVanFlag = (getIntent().getStringExtra("VanToVanFlag"));
            transType = (getIntent().getStringExtra("transType"));
            higher_price = (getIntent().getStringExtra("higher_price"));
            lower_price = (getIntent().getStringExtra("lower_price"));

        } else {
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

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        ItemCode = savedInstanceState.getString("ItemCode");
        ItemName = savedInstanceState.getString("ItemName");
        location = savedInstanceState.getString("location");
        type = savedInstanceState.getString("type");
        itemId = savedInstanceState.getString("itemId");
        Index = savedInstanceState.getString("Index");
        sysHigherQty = savedInstanceState.getString("sysHigherQty");
        sysLowerQty = savedInstanceState.getString("sysLowerQty");
        sysLowerUom = savedInstanceState.getString("sysLowerUom");
        sysHigherUom = savedInstanceState.getString("sysHigherUom");
        dspId = savedInstanceState.getString("dspId");
        status = savedInstanceState.getString("status");
        lineNumber = savedInstanceState.getString("lineNumber");
        ItemDesc = savedInstanceState.getString("ItemDesc");
        reasonId = savedInstanceState.getString("reasonId");
        vanToVanFlag = savedInstanceState.getString("VanToVanFlag");
        transType = savedInstanceState.getString("transType");
        higher_price = savedInstanceState.getString("higher_price");
        lower_price = savedInstanceState.getString("lower_price");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("ItemCode", ItemCode);
        outState.putString("ItemName", ItemName);
        outState.putString("location", location);
        outState.putString("type", type);
        outState.putString("itemId", itemId);
        outState.putString("Index", Index);
        outState.putString("sysHigherQty", sysHigherQty);
        outState.putString("sysLowerUom", sysLowerUom);
        outState.putString("sysHigherUom", sysHigherUom);
        outState.putString("dspId", dspId);
        outState.putString("status", status);
        outState.putString("lineNumber", lineNumber);
        outState.putString("ItemDesc", ItemDesc);
        outState.putString("reasonId", reasonId);
        outState.putString("VanToVanFlag",vanToVanFlag);
        outState.putString("higher_price",higher_price);
        outState.putString("lower_price",lower_price);
        outState.putString("transType",transType);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_load_in_lmd_serial);
        LoadInBatchTableAdapter.init(this);
        TempSerialAdjustTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        getIntentValues();
        cast();
        initValuesToViews();
        setSpinnerReason();
        lisners();
        ArrayList<BatchArrayList> model1 = LoadInBatchTableAdapter.getAllBatchDataNewUncheckedDataLmd(itemId, dspId,"S",transType);
        TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedLmd(model1);
        initItemsRecyclerView();
//        getRequestHeaderData();
//        checkedCount();
        rvSerialBatch.scrollToPosition(0);
        getRequestHeaderDataPagination(1,"normal");
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
//        checkedCount();
//        updateTotal();
    }

    private void cast() {
        try {
        inventView = findViewById(R.id.abl_customer_selection);
        rl_Back = inventView.findViewById(R.id.rl_back);
        tvActivityTittle = inventView.findViewById(R.id.tv_activity_title);
        tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
        tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
        tvItemDesc = findViewById(R.id.tv_item_desc_load_in_details_adapter);
        tvCategory = findViewById(R.id.tv_trans_type_load_in_details_adapter);
        iv_un_checked = findViewById(R.id.iv_un_checked);
        btn_Done = findViewById(R.id.btn_done_loadin_batch);
        tvPcCount = findViewById(R.id.tv_total_load_qty_Uom_count);
        tvUom = findViewById(R.id.tv_total_load_qty_Uom);
        tvLUom = findViewById(R.id.tv_total_load_H_uom_count_serial_delivery_details);
        ivSelected = findViewById(R.id.iv_un_checked);
        sp_Reason = findViewById(R.id.sp_location);
        tvType = findViewById(R.id.tv_type);
        rlReason = findViewById(R.id.rl_reason_serial_batch);
        ivReason = findViewById(R.id.iv_reason);
        tvHUomName = findViewById(R.id.tv_higher_uom_name_batch);
        tvLowerUomName = findViewById(R.id.tv_lower_uom_name_batch);
        tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_batch);
        tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_batch);
        liPromotionType = findViewById(R.id.li_promotion_type);
        cvReason = findViewById(R.id.cv_spinner_loc);
        rvSerialBatch = findViewById(R.id.rv_items);
        spReasonList = new ArrayList<>();
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);

        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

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
                data.setName(location.get(i).getReason());
                spReasonList.add(data);
            }
            spReasonAdapter = new com.product.sfa.utils.spinner.SpinnerAdapter(this, spReasonList);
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

    private void initValuesToViews() {
        try {
        tvActivityTittle.setText(getResources().getString(R.string.load_in_item_detail));

        tvItemCode.setText(ItemCode);
        tvItemName.setText(ItemName);
//            tvItemDesc.setText(ItemDesc);
        tvCategory.setText(location);
        tvType.setText(type);
        if (type.equals("0")) {
            liPromotionType.setVisibility(View.GONE);
        } else {
            liPromotionType.setVisibility(View.VISIBLE);
        }
        if (status.equals("LD") || status.equals("ND") || vanToVanFlag.equals("TI")) {
            rlReason.setEnabled(false);
            rlReason.setAlpha(0.5f);
            iv_un_checked.setVisibility(View.GONE);
           // btn_Done.setVisibility(View.GONE);
        } else {
            rlReason.setEnabled(true);
            rlReason.setAlpha(1.0f);
            iv_un_checked.setVisibility(View.VISIBLE);
            //btn_Done.setVisibility(View.VISIBLE);
        }

        if (reasonId.equals("0")) {
            ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
        } else {
            ivReason.setImageDrawable(getResources().getDrawable(R.drawable.checked));
        }
        int check= TempSerialAdjustTableAdapter.getCount(itemId);
        if(check==0){
            iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));
        }
        String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
        int qty = Integer.parseInt(sysHigherQty);
        totalQty = Integer.parseInt(sysHigherQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom));
        tvHUomName.setText("");
        tvHUomQty.setText("");
        tvLowerUomName.setText("");
        tvLuomQty.setText("");

        if (Integer.parseInt(sysHigherQty) > 0) {

            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);

            if (sysHigherUom.equals(uomId)) {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);
            } else {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);
                tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + sysHigherQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


            }
        }
       else if (Integer.parseInt(sysHigherQty) ==0) {
            if (Integer.parseInt(SysActualHqty) > 0) {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualHuom) + " - " + SysActualHqty);

                if (sysHigherUom.equals(uomId)) {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualHuom) + " - " + SysActualHqty);
                } else {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualHuom) + " - " + SysActualHqty);
                    tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(SysActualHuom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, SysActualHuom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + SysActualHqty + " " + ItemsUOMTableAdapter.getSingleUomName(SysActualHuom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            }
        }
        else
        {
            tvHUomName.setText("");
            tvHUomQty.setText("");
        }

        totalQtyLower = Integer.parseInt(sysLowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom));

        if (Integer.parseInt(sysLowerQty) > 0) {

            tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);

            if (sysHigherUom.equals(uomId)) {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);
            } else {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);
                tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + sysLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


            }
        }
        else   if (Integer.parseInt(sysLowerQty) == 0) {
            if(Integer.parseInt(SysActualLqty) >0){
                totalQtyLower = Integer.parseInt(SysActualLqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, SysActualLuom));


                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualLuom) + " - " + SysActualLqty);

            if (sysHigherUom.equals(uomId)) {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualLuom) + " - " + SysActualLqty);
            } else {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualLuom) + " - " + SysActualLqty);
                tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(SysActualLuom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, SysActualLuom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + SysActualLqty + " " + ItemsUOMTableAdapter.getSingleUomName(SysActualLuom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

            }
            }
        }
        else
        {
            tvLowerUomName.setText("");
            tvLuomQty.setText("");
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }


    private void checkedCount() {
        try {
        ArrayList<BatchArrayList> list = new ArrayList<>();
        for (int i = 0; i < serial_batch_List.size(); i++) {
            BatchArrayList model1 = serial_batch_List.get(i);
            if (model1.getChecked().equals("Y")) {
                list.add(model1);
            }
        }

        int Count = (list.size());
        if (Count == serial_batch_List.size()) {
            Checked = "Y";
            ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));

        } else {
            Checked = "N";
            ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
        }
        if (status.equals("LD") || status.equals("ND") || vanToVanFlag.equals("TI")) {
            sp_Reason.setEnabled(false);
            sp_Reason.setAlpha(0.5f);
        }
        else {
            if (getStatus().equals("N")) {
                sp_Reason.setEnabled(false);
                sp_Reason.setAlpha(0.5f);
            } else {
                sp_Reason.setEnabled(true);
                sp_Reason.setAlpha(1.0f);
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

    public void updateTotal() {
        try {
        int adj= TempSerialAdjustTableAdapter.getCountNewLmd(itemId,transType);
        Integer totalFinal = (totalQty+totalQtyLower)-adj;
        Integer totalAdj = adj;
        int check= TempSerialAdjustTableAdapter.getCountNewLmd(itemId,transType);
        if(check==0){
            Checked = "Y";
            iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));
        }
        else {
            Checked = "N";
            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
        }
        String lUom,hUom;

        if(sysHigherQty.equals("0")){
            if(Integer.parseInt(SysActualHqty)>0&&sysHigherQty.equals("0")) {
                hUom = SysActualHuom;
            }
            else
            hUom = "0";
        }
        else {
            hUom = sysHigherUom;
        }
        if(sysLowerQty.equals("0")){
            if (Integer.parseInt(SysActualLqty) > 0 && sysLowerQty.equals("0")) {
                lUom = SysActualLuom;
            } else
            lUom = "0";
        }else {
            lUom = sysLowerUom;
        }

        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
        if(sysHigherQty.equals("0")){
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));

            String[] returnArrayL = getLQtyDistribution(uomList, String.valueOf(totalFinal));
            hloweruomqty = Integer.parseInt(returnArrayL[1]);
            LowerUOMname = returnArrayL[3];
            LowerUOMnameid = returnArrayL[0];
            String[] returnArrayLAdj = getLQtyDistribution(uomList, String.valueOf(totalAdj));
            hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
            LowerUOMnameAdj = returnArrayLAdj[3];
            LowerUOMnameidAdj = returnArrayLAdj[0];
        }else {
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, hUom));


            ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
            uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));

            uomList.addAll(uomList1);


            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalFinal));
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
        if(languageManager.getLang().equals("en")) {
            if (higheruomqty > 0 && hloweruomqty > 0) {
                tvUom.setVisibility(View.VISIBLE);
                tvUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
            } else if (higheruomqty > 0 && hloweruomqty == 0) {
                tvUom.setVisibility(View.VISIBLE);
                tvUom.setText(HigherUOMname + ":" + higheruomqty);
            } else if (higheruomqty == 0 && hloweruomqty > 0) {
                tvUom.setVisibility(View.VISIBLE);
                tvUom.setText(LowerUOMname + ":" + hloweruomqty);
            } else if (higheruomqty == 0 && hloweruomqty == 0) {
                tvUom.setVisibility(View.GONE);
            }
        }
        else{
            if (higheruomqty > 0 && hloweruomqty > 0) {
                tvUom.setVisibility(View.VISIBLE);
                tvUom.setText(hloweruomqty+ ":" +LowerUOMname + " "+ higheruomqty + ":"+HigherUOMname);
            } else if (higheruomqty > 0 && hloweruomqty == 0) {
                tvUom.setVisibility(View.VISIBLE);
                tvUom.setText(higheruomqty + ":" + HigherUOMname);
            } else if (higheruomqty == 0 && hloweruomqty > 0) {
                tvUom.setVisibility(View.VISIBLE);
                tvUom.setText(LowerUOMname + ":" + hloweruomqty);
            } else if (higheruomqty == 0 && hloweruomqty == 0) {
                tvUom.setVisibility(View.GONE);
            }
        }

        tvPcCount.setVisibility(View.GONE);

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }



    }


//
//    public void updateTotal() {
////        try {
//        ArrayList<BatchArrayList> list = new ArrayList<>();
//        for (int i = 0; i < serial_batch_List.size(); i++) {
//            BatchArrayList model1 = serial_batch_List.get(i);
//            if (model1.getChecked().equals("Y")) {
//                list.add(model1);
//            }
//        }
//        Integer totalAdj = serial_batch_List.size() - list.size();
//
//        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));
//
//
//        String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(list.size()));
//        higheruomqty = Integer.parseInt(returnArrayH[1]);
//        HigherUOMname = returnArrayH[3];
//        HigherUOMnameid = returnArrayH[0];
//
//        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//        hloweruomqty = Integer.parseInt(returnArrayL[1]);
//        LowerUOMname = returnArrayL[3];
//        LowerUOMnameid = returnArrayL[0];
//        if (hloweruomqty > 0) {
//            tvUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
//        } else {
//            tvUom.setText(HigherUOMname + ":" + higheruomqty);
//        }
//        //tvUom.setText(HigherUOMname + ":"+higheruomqty + " "+LowerUOMname + ":"+hloweruomqty);
//        //tvPcCount.setText(String.valueOf(list.size()));
//        tvPcCount.setVisibility(View.GONE);
////        String higherUpc = RouteItemsSelUOMTableAdapter.getUPC(itemId,sysHigherUom);
////        String lowerUpc = RouteItemsSelUOMTableAdapter.getUPC(itemId,sysLowerUom);
////        Double totalQty = (Double.parseDouble(higherUpc)*Double.parseDouble(sysHigherQty)) + (Double.parseDouble(lowerUpc)*Double.parseDouble(sysLowerQty));
////        Double totalSerial = Double.parseDouble(String.valueOf(list.size()));
////        Double totalVal = totalQty - totalSerial;
//        String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
//        higheruomqtyAdj = Integer.parseInt(returnArrayHAdj[1]);
//        HigherUOMnameAdj = returnArrayHAdj[3];
//        HigherUOMnameidAdj = returnArrayHAdj[0];
//
//        String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
//        hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
//        LowerUOMnameAdj = returnArrayLAdj[3];
//        LowerUOMnameidAdj = returnArrayLAdj[0];
////        }
////        catch (Exception e){
////            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
////        }
//
//
//    }



    private void lisners() {
        try {
        rl_Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TempSerialAdjustTableAdapter.deleteDetail();
                finish();
            }
        });
        btn_Done.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                if ((status.equals("LD") || status.equals("PL") || status.equals("ND") || vanToVanFlag.equals("TI"))) {
                   finish();
                }
                else {
                    new Handler().postDelayed(() -> {
                    int liQty = 0;
                    int adjQTy = 0;
                    String hPrice = "", lPrice = "";
                    try {
                            if (getTotalBatchQty()) {
                                //                            if (getStatus().equals("Y") || !(spReasonList.get(sp_Reason.getSelectedItemPosition()).getId().equals("0"))) {
                                if (getStatus().equals("Y")) {
                                    if (spReasonList.get(sp_Reason.getSelectedItemPosition()).getId().equals("0")) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                                    } else {
//                                            for (int i = 0; i < serial_batch_List.size(); i++) {
//                                                if (serial_batch_List.get(i).getChecked().equals("Y")) {
//                                                    liQty = 1;
//                                                    adjQTy = 0;
//                                                } else {
//                                                    liQty = 0;
//                                                    adjQTy = 1;
//                                                }
//                                                LoadInBatchTableAdapter.update_Total_qty_serial(serial_batch_List.get(i).getBatch_Code(), dspId, String.valueOf(adjQTy), String.valueOf(liQty), serial_batch_List.get(i).getDspSerialId(), serial_batch_List.get(i).getChecked());
//
//                                        //LoadInBatchTableAdapter.updateSerial(serial_batch_List.get(i).getChecked(), serial_batch_List.get(i).getBatch_Code(), HigherUOMnameid, liQty, String.valueOf(adjQTy), lineNumber);
//                                    }
                                        serial_batch_List.clear();
                                        serial_batch_List = TempSerialAdjustTableAdapter.getAllBatchDataNewLmd(itemId, transType);

                                        liQty = 0;
                                        adjQTy = 1;
                                        Checked = "Y";
                                        LoadInBatchTableAdapter.UpdateCheckedStatusLmd(itemId, dspId, "S", Checked, transType);
                                        for (int i = 0; i < serial_batch_List.size(); i++) {
                                            LoadInBatchTableAdapter.update_Total_qty_serial_lmd(serial_batch_List.get(i).getBatch_Code(), dspId, String.valueOf(adjQTy), String.valueOf(liQty), serial_batch_List.get(i).getDspSerialId(), serial_batch_List.get(i).getChecked(), transType);
                                        }
                                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                            progressBar.dismiss();
                                        }
                                        if (sysLowerUom.equals(HigherUOMnameid)) {
                                            hPrice = lower_price;
                                            lPrice = "0.00";
                                        } else {
                                            hPrice = higher_price;
                                            lPrice = lower_price;
                                        }
                                        Intent intent = new Intent();
                                        intent.putExtra("Huom", HigherUOMnameid);
                                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                        intent.putExtra("Luom", LowerUOMnameid);
                                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                        intent.putExtra("AdjHuom", HigherUOMnameidAdj);
                                        intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
                                        intent.putExtra("AdjLuom", LowerUOMnameidAdj);
                                        intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
                                        intent.putExtra("Index", String.valueOf(Index));
                                        intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                        intent.putExtra("higher_price", hPrice);
                                        intent.putExtra("lower_price", lPrice);
                                        //                                intent.putExtra("reasonId",  spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                        setResult(RESULT_OK, intent);
                                        finish();
                                    }
                                } else {
                                    if (sysLowerUom.equals(HigherUOMnameid)) {
                                        hPrice = lower_price;
                                        lPrice = "0.00";
                                    } else {
                                        hPrice = higher_price;
                                        lPrice = lower_price;
                                    }
                                    for (int i = 0; i < serial_batch_List.size(); i++) {
                                        if (serial_batch_List.get(i).getChecked().equals("Y")) {
                                            liQty = 1;
                                            adjQTy = 0;
                                        } else {
                                            liQty = 0;
                                            adjQTy = 1;
                                        }
                                        LoadInBatchTableAdapter.update_Total_qty_serial_lmd(serial_batch_List.get(i).getBatch_Code(), dspId, String.valueOf(adjQTy), String.valueOf(liQty), serial_batch_List.get(i).getDspSerialId(), serial_batch_List.get(i).getChecked(), transType);

                                        //LoadInBatchTableAdapter.updateSerial(serial_batch_List.get(i).getChecked(), serial_batch_List.get(i).getBatch_Code(), HigherUOMnameid, liQty, String.valueOf(adjQTy), lineNumber);
                                    }
                                    Intent intent = new Intent();
                                    intent.putExtra("Huom", HigherUOMnameid);
                                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                    intent.putExtra("Luom", LowerUOMnameid);
                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                    intent.putExtra("AdjHuom", HigherUOMnameidAdj);
                                    intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
                                    intent.putExtra("AdjLuom", LowerUOMnameidAdj);
                                    intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
                                    intent.putExtra("Index", String.valueOf(Index));
                                    intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                    intent.putExtra("higher_price", hPrice);
                                    intent.putExtra("lower_price", lPrice);
                                    setResult(RESULT_OK, intent);
                                    finish();
                                    //                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_select_any_reason_for_not_loadin), getResources().getString(R.string.ok), "", "", "");
                                }

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.total_serials_entered_are_not_matching_with_the_selling_uom_try_entering_proper_values),
                                        getResources().getString(R.string.ok), "", "", null);
                            }
                    } catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                    }
                    //                    }
                    //                    else {
                    //                        showAlertDialog("", getString(R.string.serial_not_checked), getString(R.string.ok),"", "Confirm", null);
                    //                    }
                    finally {
                        // Hide ProgressBar after execution
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                }, 500);
            }
            }

        });

        iv_un_checked.setOnClickListener(new View.OnClickListener() {
            @TargetApi(Build.VERSION_CODES.N)
            @Override
            public void onClick(View v) {
                try {
                    if (Checked.equals("N")) {
                        if (!(isFinishing()) && !progressBar.isShowing()) {
                            progressBar.setCancelable(false);
                            progressBar.show();
                        }
                        new Handler().postDelayed(() -> {
                            Checked = "Y";
//                            iv_un_checked.setImageDrawable(getDrawable(R.drawable.checked));
                            iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));
//                            ArrayList<BatchArrayList> list = new ArrayList<>();
//                            TempSerialAdjustTableAdapter.deleteDetail();
//                            for (int i = 0; i < serial_batch_List.size(); i++) {
//                                BatchArrayList model = serial_batch_List.get(i);
//                                model.setChecked("Y");
//                            }
//                            serial_batch_List.forEach(model -> model.setChecked("Y"));
//                            serial_batch_Adapter.notifyDataSetChanged();
                            ArrayList<BatchArrayList> model1 = LoadInBatchTableAdapter.getAllBatchDataNewUncheckedLmd(itemId, dspId,"S",transType);
                            TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedNewLmd(model1,Checked,transType);
                            getRequestHeaderDataPagination(1,"normal");
//                            checkedCount();
//                            updateTotal();

                            if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                                progressBar.dismiss();
                            }
                        }, 500);
                    } else {
                        if (!(isFinishing()) && !progressBar.isShowing()) {
                            progressBar.setCancelable(false);
                            progressBar.show();
                        }
                        new Handler().postDelayed(() -> {
                            Checked = "N";
                            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
                            ArrayList<BatchArrayList> model1 = LoadInBatchTableAdapter.getAllBatchDataNewUncheckedLmd(itemId, dspId,"S",transType);
                            TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedNewLmd(model1,Checked,transType);
//                            for (int i = 0; i < serial_batch_List.size(); i++) {
//                                BatchArrayList model = serial_batch_List.get(i);
//                                model.setChecked("N");
//                                //serial_batch_Adapter.notifyItemChanged(i);
//                                // adapter.updateList(item_list);
//                            }
//                            serial_batch_List.forEach(model -> model.setChecked("N"));
//                            serial_batch_Adapter.notifyDataSetChanged();
                            getRequestHeaderDataPagination(1,"normal");
//                            checkedCount();
//                            updateTotal();
                            if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                                progressBar.dismiss();
                            }
                        }, 500);
                    }
                } catch (Exception e) {
                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                }
            }
        });
        rlReason.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                    try {
                if (Integer.parseInt(reasonId) > 0) {
                    ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
                    reasonId = "0";
                    initItemsRecyclerView();
                } else {
                    ReasonFragment reasonDialogFragment = new ReasonFragment();
                    Bundle bundle = new Bundle();
                    reasonDialogFragment.setArguments(bundle);
                    reasonDialogFragment.show(getSupportFragmentManager(), "showImage");
                }
//                    } catch (Exception e) {
//                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
//                    }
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

                        getRequestHeaderDataPagination( i, "scroll");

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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void getRequestHeaderDataPagination(int count,String type) {
        try {
//            ArrayList<SerialBatchDataModel> list = SerialTableAdapter.getAllSerialData(itemId, dspId, lineNumber);
//            for (int i = 0; i < list.size(); i++) {
//                SerialBatchDataModel model = new SerialBatchDataModel();
//                model.setBatchCode(list.get(i).getBatchCode());
//                model.setBatchDate(list.get(i).getBatchDate());
//                model.setChecked(list.get(i).getChecked());
//                serial_batch_List.add(model);
//            }
//
//            serial_batch_Adapter.notifyDataSetChanged();
//        ArrayList<BatchArrayList> model1= LoadInBatchTableAdapter.getAllBatchData(itemId, dspId,"S");
//        if(model1.get(i).getChecked().equals("N"))
//        {
//            TempSerialAdjustTableAdapter.insertAllBatchData(itemId,model1.get(i).getBatch_Code(),model1.get(i).getDspSerialId());
//        }

        if (type.equals("normal")) {
            serial_batch_List.clear();
        }
//        ArrayList<BatchArrayList> model = LoadInBatchTableAdapter.getAllBatchDataPagination(itemId, dspId,"S",count);
        ArrayList<BatchArrayList> model = LoadInBatchTableAdapter.getAllBatchDataPaginationLmd(itemId, dspId,"S",count,transType);

        for (int i = 0; i < model.size(); i++) {
            BatchArrayList data = new BatchArrayList();
            data.setBatch_Code(model.get(i).getBatch_Code());
            data.setBatch_Date(model.get(i).getBatch_Date());
            data.setChecked(model.get(i).getChecked());
//            if(model.get(i).getChecked().equals("N"))
//            {
////                if(!TempSerialAdjustTableAdapter.isdataexist(itemId, model.get(i).getBatch_Code(), model.get(i).getDspSerialId()))
////                {
////                    data.setChecked("Y");
////                }
//                //TempSerialAdjustTableAdapter.insertAllBatchData(itemId, model.get(i).getBatch_Code(), model.get(i).getDspSerialId());
//                TempSerialAdjustTableAdapter.insertAllBatchDataLoadin(itemId,serial_batch_List.get(i).getBatch_Code(),serial_batch_List.get(i).getDspSerialId(),"S","0","1","N",dspId);
//
//            }
//            else
//            {
//                if(TempSerialAdjustTableAdapter.isdataexist(itemId, model.get(i).getBatch_Code(), model.get(i).getDspSerialId()))
//                {
//                    data.setChecked("N");
//                }
//            }
            data.setDspSerialId(model.get(i).getDspSerialId());
            serial_batch_List.add(data); //saving data into arraylist

        }
        serial_batch_Adapter.notifyDataSetChanged();
        checkedCount();
        updateTotal();
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    //    private String getStatus() {
//        String flag = "N";
//        try {
//            // if qty is adjusted status should be 'D', if no qty is altered status should be 'LD'
//
//            for (int i = 0; i < serial_batch_List.size(); i++) {
//                if (serial_batch_List.get(i).getChecked().equals("N")) {
//                    flag = "Y";
//                    break;
//                }
//            }
//
//        }
//        catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
//        }
//        return flag;
//
//    }
//    private String getStatus() {
//        String flag = "N";
//        try {
//            // if qty is adjusted status should be 'D', if no qty is altered status should be 'LD'
//
//            for (int i = 0; i < serial_batch_List.size(); i++) {
//                if ("Y".equals(serial_batch_List.get(i).getChecked())) {
//                    flag = "Y";
//                    break;
//                }
//            }
//
//        } catch (Exception e) {
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
//        }
//        return flag;
//
//    }

    private String getStatus() {
        // if qty is adjusted status should be 'D', if no qty is altered status should be 'LD'
        String flag = "N";
        int checkCount;
        try {
//            for (int i = 0; i < serial_batch_List.size(); i++) {
//                if (serial_batch_List.get(i).getChecked().equals("N")) {
//                    flag = "Y";
//                    break;
//                }
//            }
            checkCount = TempSerialAdjustTableAdapter.getCountNewLmd(itemId,transType);
            if(checkCount > 0)
                flag = "Y";
            else
                flag = "N";
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
        return flag;
    }




    private void initItemsRecyclerView() {
        try{
//        rvSerialBatch = findViewById(R.id.rv_items);
//        setCustomerLayoutManager();
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvSerialBatch.setLayoutManager(layoutManager);
        serial_batch_Adapter = new LoadInLmdSerialAdapter( this, serial_batch_List,status,vanToVanFlag,reasonId);
        rvSerialBatch.setAdapter(serial_batch_Adapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
    public void SelectionChanged(int pos, int val) {
        try{
        if (val==-1)
        {
            serial_batch_List.get(pos).setChecked("N");
            TempSerialAdjustTableAdapter.insertAllBatchDataLoadinLmd(itemId,serial_batch_List.get(pos).getBatch_Code(),serial_batch_List.get(pos).getDspSerialId(),"S","0","1","N",dspId,transType);
        }
        else{
            serial_batch_List.get(pos).setChecked("Y");
            TempSerialAdjustTableAdapter.deleteDetaildataLmd(serial_batch_List.get(pos).getItemId(),serial_batch_List.get(pos).getBatch_Code(),serial_batch_List.get(pos).getDspSerialId(),transType);

        }
        serial_batch_Adapter.notifyItemChanged(pos);

        checkedCount();
        updateTotal();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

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
            iv_un_checked.setVisibility(View.VISIBLE);
        } else {
            ivReason.setImageDrawable(getResources().getDrawable(R.drawable.checked));
            iv_un_checked.setVisibility(View.GONE);
//            for(int i=0;i<serial_batch_List.size();i++){
//              serial_batch_List.get(i).setChecked("N");
//            }
        }
        initItemsRecyclerView();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

//    public Boolean getTotalBatchQty() {
//        int totalQty = 0;
//        int uomUPCH;
//        int uomUPCL;
//
//        String Huom;
//        if(sysHigherQty.equals("0")){
//            Huom = "0";
//        }else {
//            Huom =  sysHigherUom;
//        }
//        uomUPCH = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, Huom));
//        uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom));
//
//        // Count occurrences of "Y" in serial_batch_List
//        for (int i = 0; i < serial_batch_List.size(); i++) {
//            if ("Y".equals(serial_batch_List.get(i).getChecked())) {
//                totalQty++; // Increment count for "Y"
//            }
//        }
//
//        if (uomUPCH > 0 && totalQty % uomUPCH == 0) {
//            return true;
//        } else {
//            if (sysLowerQty.equals("0")) {
//                return false;
//            } else {
//                if(sysHigherQty.equals("0")){
//                    int rem = totalQty % uomUPCL;
//                    if (rem == 0)
//                        return true;
//                    else
//                        return false;
//                }else {
//                    int rem = totalQty % uomUPCH;
//                    if (rem % uomUPCL == 0)
//                        return true;
//                    else
//                        return false;
//                }
//            }
//        }
//    }

    public Boolean getTotalBatchQty() {
        int totalQty = 0;
        int uomUPCH;
        int uomUPCL;
        String Huom,lUom;
        if(sysHigherQty.equals("0")){
            if(Integer.parseInt(SysActualHqty)>0&&sysHigherQty.equals("0")) {
                Huom = SysActualHuom;
            }
            else
            Huom = "0";
        }
        else {
            Huom =  sysHigherUom;
        }
        if(sysLowerQty.equals("0")) {
            if (Integer.parseInt(SysActualLqty) > 0 && sysLowerQty.equals("0")) {
                lUom = SysActualLuom;
            } else
                lUom = "0";
        }
        else {
            lUom =  sysLowerUom;
        }
        uomUPCH = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, Huom));
        uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, lUom));
        int checkCount = LoadInBatchTableAdapter.getCountChecked(itemId,"S",transType,dspId);
        int checkCountNew =  TempSerialAdjustTableAdapter.getCountNewLmd(itemId,transType);
        totalQty = checkCount - checkCountNew;
        if (uomUPCH > 0 && totalQty % uomUPCH == 0) {
            return true;
        } else if (uomUPCL > 0 && totalQty % uomUPCL == 0) {
            return true;
        }
        else {
            if(sysLowerQty.equals("0"))
                return false;
            else {
                if(sysHigherQty.equals("0")){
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

}