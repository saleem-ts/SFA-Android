package com.product.sfa.inventory.loadin.serial;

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

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.ReasonFragment;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.inventory.loadin.batch.ReasonListener;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadinSerialNewActivity extends AppCompact implements serialListner,CustomAlertDialog.OnAlertButtonClickListeners, ReasonListener {
    RelativeLayout rl_Back,rlReason;
    RecyclerView rvSerialBatch;
    TextView tvActivityTittle, tvItemCode, tvItemName, tvCategory, tvUnChecked, tvPcCount, tvType,tvUom,tvItemDesc,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty,tvTotHqty,tvTotLQty,tvSelectedHqty,tvLuom,tvSelectedLqty;
    View inventView;
    ImageView ivReason;
    View view_unselected;
    LinearLayout iv_un_checked;
    Button btn_Done;
    public ProgressBar progressBar;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    String Checked  = "N", ItemName, ItemCode, location, type, itemId,dspId,status,lineNumber,ItemDesc;
    private ArrayList<BatchArrayList> serial_batch_List = new ArrayList<>();
    private LoadinSerialNewAdapter serial_batch_Adapter;
    String HigherUOMname =" ",HigherUOMnameAdj =" ",sysHigherQty,sysLowerQty,sysHigherUom,sysLowerUom;
    String HigherUOMnameid =" ",HigherUOMnameidAdj =" ";
    String LowerUOMname =" ",LowerUOMnameAdj =" ";
    String LowerUOMnameid =" ",LowerUOMnameidAdj =" ";
    int higheruomqty,higheruomqtyAdj;
    int hloweruomqty,hloweruomqtyAdj;
    String Index,reasonId,vanToVanFlag;
    //    LinearLayout liPromotionType;
    int totalQty = 0,totalQtyLower=0;
    Spinner spReason;
    SpinnerAdapter spReasonAdapter;
    private ArrayList<SpinnerDataModel> spReasonList;
    String serial;
    private int checkedCount = 0;

    LinearLayout llhuomval,llluomval,llhuom,llluom;;



    private void getIntentValues() {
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
            dspId = (getIntent().getStringExtra("dspId"));
            status = (getIntent().getStringExtra("status"));
            lineNumber = (getIntent().getStringExtra("lineNumber"));
            ItemDesc = (getIntent().getStringExtra("ItemDesc"));
            reasonId = (getIntent().getStringExtra("reasonId"));
            vanToVanFlag = (getIntent().getStringExtra("VanToVanFlag"));

        } else {
            throw new RuntimeException("No customerID has been send via intent");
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
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loadin_serial_new);
        LoadInBatchTableAdapter.init(this);
        TempSerialAdjustTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        TempSerialAdjustTableAdapter.deleteDetail();

        getIntentValues();
        cast();
        initValuesToViews();
        ArrayList<BatchArrayList> model1 = LoadInBatchTableAdapter.getAllBatchDataNewUncheckedData(itemId, dspId,"S");
        TempSerialAdjustTableAdapter.insertAllBatchDataUpdated(model1);
        initItemsRecyclerView();
        lisners();
        if (status.equals("LD") || status.equals("ND") || vanToVanFlag.equals("TI")) {
            ArrayList<BatchArrayList> model2 = LoadInBatchTableAdapter.getAllBatchDataCheckedDataToViewNew(itemId, dspId,"S");
            TempSerialAdjustTableAdapter.insertAllBatchDataUpdated(model2);
        }

        //getRequestHeaderData();
        rvSerialBatch.scrollToPosition(0);
        getRequestHeaderDataPagination(1,"normal");
//        checkedCount();
//        updateTotal();
        //  getRequestHeaderData();
        //   checkedCount();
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
        //checkedCount();
        //updateTotal();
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
        view_unselected = findViewById(R.id.view_unselected);
        tvUnChecked = findViewById(R.id.tv_unselected);
        btn_Done = findViewById(R.id.btn_done_loadin_batch);
//            tvPcCount = findViewById(R.id.tv_total_load_qty_Uom_count);
        tvUom = findViewById(R.id.tv_total_load_qty_Uom);
        tvLuom = findViewById(R.id.tvLuom);
        tvSelectedHqty = findViewById(R.id.tvSelHQty);
        tvSelectedLqty = findViewById(R.id.tvSelLQty);
//            ivSelected = findViewById(R.id.iv_checked);
//            spReason = findViewById(R.id.sp_location);
        tvType = findViewById(R.id.tv_type);
//            rlReason = findViewById(R.id.rl_reason_serial_batch);
//            ivReason = findViewById(R.id.iv_reason);
//            tvHUomName = findViewById(R.id.tv_higher_uom_name_serial);
//            tvLowerUomName = findViewById(R.id.tv_lower_uom_name_serial);
        tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_serial);
        tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_serial);
        tvTotHqty = findViewById(R.id.tv_totalHQty);
        tvTotLQty = findViewById(R.id.tv_totalLQty);
            llhuomval = findViewById(R.id.ll_huomval);
            llluomval = findViewById(R.id.ll_lower_uom_total);
            llhuom = findViewById(R.id.llhuom);
            llluom = findViewById(R.id.ll_lower_uom);
//            liPromotionType = findViewById(R.id.li_promotion_type);
//            spReasonList = new ArrayList<>();
        progressBar = new ProgressBar(this);

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void initValuesToViews() {
        try {
        tvActivityTittle.setText(getResources().getString(R.string.load_in_item_details_New));
        tvItemCode.setText(ItemCode);
        tvItemName.setText(ItemName);
//        tvItemDesc.setText(ItemDesc);
//        tvCategory.setText(location);
//        tvType.setText(type);
//        if (type.equals("0")) {
//            liPromotionType.setVisibility(View.GONE);
//        } else {
//            liPromotionType.setVisibility(View.VISIBLE);
//        }
        String editStatus= LoginSharedPref.getIsloadinedit();

        if (status.equals("LD") || status.equals("ND") || vanToVanFlag.equals("TI") || editStatus.equals("N")) {
//            rlReason.setEnabled(false);
//            rlReason.setAlpha(0.5f);
            iv_un_checked.setVisibility(View.GONE);
            btn_Done.setVisibility(View.GONE);
        } else {
//            rlReason.setEnabled(true);
//            rlReason.setAlpha(1.0f);
            iv_un_checked.setVisibility(View.VISIBLE);
            btn_Done.setVisibility(View.VISIBLE);
        }

//        if (reasonId.equals("0")) {
//            ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
//        } else {
//            ivReason.setImageDrawable(getResources().getDrawable(R.drawable.checked));
//        }
        int check= TempSerialAdjustTableAdapter.getCount(itemId);
        if(check==0){
            iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_container1));
            view_unselected.setBackground(getDrawable(R.drawable.loadin_green_completed_sl));
            tvUnChecked.setText(getResources().getString(R.string.Unselect_all));
        }
        String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
        int qty = Integer.parseInt(sysHigherQty);
        totalQty = Integer.parseInt(sysHigherQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom));


//        tvHUomName.setText("");
        tvHUomQty.setText("");
        tvTotHqty.setText("");
//        tvLowerUomName.setText("");
        tvLuomQty.setText("");
        tvTotLQty.setText("");
        if (Integer.parseInt(sysHigherQty) > 0) {

//            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);

            if (sysHigherUom.equals(uomId)) {

//                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);
                tvHUomQty.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                tvTotHqty.setText(sysHigherQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));

            } else {

//                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);
//                tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + sysHigherQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                tvHUomQty.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                tvTotHqty.setText(sysHigherQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


            }
        }
        else
        {
//            tvHUomName.setText("");
            llhuomval.setVisibility(View.GONE);
            llhuom.setVisibility(View.GONE);
        }

        totalQtyLower = Integer.parseInt(sysLowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom));

        if (Integer.parseInt(sysLowerQty) > 0) {

//            tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);

            if (sysHigherUom.equals(uomId)) {

//                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);
            } else {

//                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);
//                tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + sysLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
                tvLuomQty.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                tvTotLQty.setText(sysLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


            }
        }
        else
        {
//            tvLowerUomName.setText("");
            llluomval.setVisibility(View.GONE);
            llluom.setVisibility(View.GONE);
        }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }


    private void checkedCount() {
//        try {
//            ArrayList<BatchArrayList> list = new ArrayList<>();
//            for (int i = 0; i < serial_batch_List.size(); i++) {
//                BatchArrayList model1 = serial_batch_List.get(i);
//                if (model1.getChecked().equals("Y")) {
//                    list.add(model1);
//                }
//            }
//
//            int Count = (list.size());
//            if (Count == serial_batch_List.size()) {
//                Checked = "Y";
//                ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
//
//            } else {
//                Checked = "N";
//                ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
//            }
////        }
////        catch (Exception e){
////            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
////        }



    }


    private String[] getQtyDistribution(ArrayList< SpinnerDataModelUOM > uomList, String totalQty) {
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
//            ArrayList<BatchArrayList> list = new ArrayList<>();
//            for (int i = 0; i < serial_batch_List.size(); i++) {
//                BatchArrayList model1 = serial_batch_List.get(i);
//                if (model1.getChecked().equals("Y")) {
//                    list.add(model1);
//                }
//            }
//            Integer totalAdj = serial_batch_List.size() - list.size();

        int adj= TempSerialAdjustTableAdapter.getCountNew(itemId);
//           if(adj==0)
//           {
//               adj=LoadInBatchTableAdapter.getCount(itemId);
//           }
        Integer totalFinal = (totalQty+totalQtyLower)-adj;
        Integer totalAdj = adj;

        if(status.equals("LD")){
            totalFinal=totalFinal;
        }
        //if (totalFinal==(totalQty+totalQtyLower)) {
        int check= TempSerialAdjustTableAdapter.getCountNew(itemId);
        if(check==0){
            Checked = "Y";
            iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_container1));
            view_unselected.setBackground(getDrawable(R.drawable.loadin_green_completed_sl));
            tvUnChecked.setText(getResources().getString(R.string.Unselect_all));
        }
        else {
            Checked = "N";
            iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_container));
            view_unselected.setBackground(getDrawable(R.drawable.ellipsenew));
            tvUnChecked.setText(getResources().getString(R.string.select_all));
        }








        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));


        String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalFinal));
        higheruomqty = Integer.parseInt(returnArrayH[1]);
        HigherUOMnameid = returnArrayH[0];
        HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(HigherUOMnameid);

        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
        hloweruomqty = Integer.parseInt(returnArrayL[1]);
            LowerUOMnameid = returnArrayL[0];
            LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(LowerUOMnameid);
            if (higheruomqty == 0) {
                tvUom.setVisibility(View.GONE);
                tvSelectedHqty.setVisibility(View.GONE);
            } else {
                tvUom.setVisibility(View.VISIBLE);
                tvSelectedHqty.setVisibility(View.VISIBLE);
                tvUom.setText(HigherUOMname);
                tvSelectedHqty.setText(String.valueOf(higheruomqty));
            }
        if (hloweruomqty == 0) {
            tvLuom.setVisibility(View.GONE);
            tvSelectedLqty.setVisibility(View.GONE);
        } else {
            tvLuom.setVisibility(View.VISIBLE);
            tvSelectedLqty.setVisibility(View.VISIBLE);
            tvLuom.setText(LowerUOMname);
            tvSelectedLqty.setText(String.valueOf(hloweruomqty));
        }
        //tvUom.setText(HigherUOMname + ":"+higheruomqty + " "+LowerUOMname + ":"+hloweruomqty);
        //tvPcCount.setText(String.valueOf(list.size()));
//            tvPcCount.setVisibility(View.GONE);
//        String higherUpc = RouteItemsSelUOMTableAdapter.getUPC(itemId,sysHigherUom);
//        String lowerUpc = RouteItemsSelUOMTableAdapter.getUPC(itemId,sysLowerUom);
//        Double totalQty = (Double.parseDouble(higherUpc)*Double.parseDouble(sysHigherQty)) + (Double.parseDouble(lowerUpc)*Double.parseDouble(sysLowerQty));
//        Double totalSerial = Double.parseDouble(String.valueOf(list.size()));
//        Double totalVal = totalQty - totalSerial;
        String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
        higheruomqtyAdj = Integer.parseInt(returnArrayHAdj[1]);
        HigherUOMnameAdj = returnArrayHAdj[3];
        HigherUOMnameidAdj = returnArrayHAdj[0];

        String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
        hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
        LowerUOMnameAdj = returnArrayLAdj[3];
        LowerUOMnameidAdj = returnArrayLAdj[0];
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }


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
                new Handler().postDelayed(() -> {

                    int liQty = 0;
                    int adjQTy = 0;
                    try {

                        //   showAlertDialog("", getResources().getString(R.string.Do_you_want_to_complete), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Complete", null);

                        if (!(status.equals("LD") || status.equals("PL") || status.equals("ND") || vanToVanFlag.equals("TI"))) {
                            if (getStatus().equals("Y") || !(reasonId.equals("0"))) {
//                                for (int i = 0; i < serial_batch_List.size(); i++) {
//                                    if (serial_batch_List.get(i).getChecked().equals("Y")) {
//                                        liQty = 1;
//                                        adjQTy = 0;
//                                    } else {
//                                        liQty = 0;
//                                        adjQTy = 1;
//                                    }
//                                    LoadInBatchTableAdapter.update_Total_qty_serial(serial_batch_List.get(i).getBatch_Code(), dspId, String.valueOf(adjQTy), String.valueOf(liQty), serial_batch_List.get(i).getDspSerialId(),serial_batch_List.get(i).getChecked());
//
//                                    //LoadInBatchTableAdapter.updateSerial(serial_batch_List.get(i).getChecked(), serial_batch_List.get(i).getBatch_Code(), HigherUOMnameid, liQty, String.valueOf(adjQTy), lineNumber);
//                                }

                                serial_batch_List.clear();
                                serial_batch_List = TempSerialAdjustTableAdapter.getAllBatchDataNew(itemId);



                                liQty = 0;
                                adjQTy = 1;
                                Checked = "Y";
                                LoadInBatchTableAdapter.UpdateCheckedStatus(itemId, dspId, "S", Checked);
                                for (int i = 0; i < serial_batch_List.size(); i++) {
                                    LoadInBatchTableAdapter.update_Total_qty_serial(serial_batch_List.get(i).getBatch_Code(), dspId, String.valueOf(adjQTy), String.valueOf(liQty), serial_batch_List.get(i).getDspSerialId(), serial_batch_List.get(i).getChecked());
                                }

                                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                    progressBar.dismiss();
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
                                // intent.putExtra("reasonId", reasonId);
                                setResult(RESULT_OK, intent);
                                finish();
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_select_any_reason_for_not_loadin), getResources().getString(R.string.ok), "", "", "");
                            }
                        } else {
                            finish();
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
                        if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                            progressBar.dismiss();
                        }
                    }
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }

                }, 500); // Optional delay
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
                            try {
                                Checked = "Y";
//                                    iv_un_checked.setBackground(getDrawable(R.drawable.selected));

                                iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_container1));
                                view_unselected.setBackground(getDrawable(R.drawable.loadin_green_completed_sl));
                                tvUnChecked.setText(getResources().getString(R.string.Unselect_all));

                                //LoadInBatchTableAdapter.UpdateCheckedStatus(itemId,dspId,"S",Checked);
                                //ArrayList<BatchArrayList> model1 = LoadInBatchTableAdapter.getAllBatchDataNewchecked(itemId, dspId,"S");
                                //TempSerialAdjustTableAdapter.deleteDetail();
//                                    for (int i = 0; i < serial_batch_List.size(); i++) {
//                                        BatchArrayList model = serial_batch_List.get(i);
//                                        model.setChecked("Y");
//                                    }
//                                    serial_batch_List.forEach(model -> model.setChecked("Y"));
//                                    serial_batch_Adapter.notifyDataSetChanged();

                                ArrayList<BatchArrayList> model1 = LoadInBatchTableAdapter.getAllBatchDataNewUnchecked(itemId, dspId,"S");
                                TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedNew(model1,Checked);
                                getRequestHeaderDataPagination(1,"normal");
                                checkedCount();
                                updateTotal();


                            } finally {
                                // Hide ProgressBar after execution
                                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                                    progressBar.dismiss();
                                }
                            }
                            if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                                progressBar.dismiss();
                            }
                        }, 500); // Optional delay




                    }
                    else {
                        if (!(isFinishing()) && !progressBar.isShowing()) {
                            progressBar.setCancelable(false);
                            progressBar.show();
                        }
                        new Handler().postDelayed(() -> {
                            try {
                                Checked = "N";
//                                    iv_un_checked.setBackground(getDrawable(R.drawable.unselected));

                                iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_container));
                                view_unselected.setBackground(getDrawable(R.drawable.ellipsenew));
                                tvUnChecked.setText(getResources().getString(R.string.select_all));
                                //LoadInBatchTableAdapter.UpdateCheckedStatus(itemId,dspId,"S",Checked);

                                ArrayList<BatchArrayList> model1 = LoadInBatchTableAdapter.getAllBatchDataNewUnchecked(itemId, dspId,"S");
                                TempSerialAdjustTableAdapter.insertAllBatchDataUpdatedNew(model1,Checked);
//                                    for (int i = 0; i < serial_batch_List.size(); i++) {
//                                        BatchArrayList model = serial_batch_List.get(i);
//                                        model.setChecked("N");
//                                    }
//                                    serial_batch_List.forEach(model -> model.setChecked("N"));
//                                    serial_batch_Adapter.notifyDataSetChanged();
                                getRequestHeaderDataPagination(1,"normal");
                                checkedCount();
                                updateTotal();

                            } finally {
                                // Hide ProgressBar after execution
                                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                    progressBar.dismiss();
                                }
                            }

                            if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                                progressBar.dismiss();
                            }
                        }, 500); // Optional delay



                    }

//                        else {
//
//                            Checked = "N";
//                            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
//                            ArrayList<SerialBatchDataModel> list = new ArrayList<>();
//                            for (int i = 0; i < serial_batch_List.size(); i++) {
//                                BatchArrayList model = serial_batch_List.get(i);
//                                model.setChecked("N");
//                                TempSerialAdjustTableAdapter.insertAllBatchData(itemId,serial_batch_List.get(i).getBatch_Code(),serial_batch_List.get(i).getDspSerialId());
//                            }
//
//                            serial_batch_Adapter.notifyDataSetChanged();
//                            checkedCount();
//                            updateTotal();
//                        }
                } catch (Exception e) {
                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                }
            }
        });
//            rlReason.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    try {
//                        if (Integer.parseInt(reasonId) > 0) {
//                            ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
//                            reasonId = "0";
//                            initItemsRecyclerView();
//                        } else {
//                            ReasonFragment reasonDialogFragment = new ReasonFragment();
//                            Bundle bundle = new Bundle();
//                            reasonDialogFragment.setArguments(bundle);
//                            reasonDialogFragment.show(getSupportFragmentManager(), "showImage");
//                        }
//                    } catch (Exception e) {
//                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
//                    }
//                }
//            });
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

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

    private void getRequestHeaderData() {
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
        // ArrayList<BatchArrayList> model = LoadInBatchTableAdapter.getAllBatchData(itemId, dspId,"S");
        ArrayList<BatchArrayList> model = LoadInBatchTableAdapter.getAllBatchData(itemId, dspId,"S");
        for (int i = 0; i < model.size(); i++) {
            BatchArrayList data = new BatchArrayList();
            data.setBatch_Code(model.get(i).getBatch_Code());
            data.setBatch_Date(model.get(i).getBatch_Date());
            data.setChecked(model.get(i).getChecked());
            data.setDspSerialId(model.get(i).getDspSerialId());
            serial_batch_List.add(data); //saving data into arraylist

        }
        serial_batch_Adapter.notifyDataSetChanged();
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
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
        ArrayList<BatchArrayList> model = LoadInBatchTableAdapter.getAllBatchDataPagination(itemId, dspId,"S",count);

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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private String getStatus() {
        String flag = "N";
        try {
            // if qty is adjusted status should be 'D', if no qty is altered status should be 'LD'

            for (int i = 0; i < serial_batch_List.size(); i++) {
                if (serial_batch_List.get(i).getChecked().equals("Y")) {
                    flag = "Y";
                    break;
                }
            }

        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
        return flag;

    }


    private void initItemsRecyclerView() {
        rvSerialBatch = findViewById(R.id.rv_items);
        //setCustomerLayoutManager();
//        SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rvSerialBatch.getItemAnimator();
//        itemAnimator.setSupportsChangeAnimations(false);
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvSerialBatch.setLayoutManager(layoutManager);
        serial_batch_Adapter = new LoadinSerialNewAdapter( this, serial_batch_List,status,vanToVanFlag,reasonId);
        rvSerialBatch.setAdapter(serial_batch_Adapter);
    }
//    private void setCustomerLayoutManager() {
//        rvSerialBatch.setLayoutManager(
//                new LinearLayoutManager(
//                        this,
//                        LinearLayoutManager.VERTICAL,
//                        false
//                )
//        );
//    }

    @Override
    public void SelectionChanged(int pos, int val) {
        if (val==-1)
        {
            serial_batch_List.get(pos).setChecked("N");
            TempSerialAdjustTableAdapter.insertAllBatchDataLoadin(itemId,serial_batch_List.get(pos).getBatch_Code(),serial_batch_List.get(pos).getDspSerialId(),"S","0","1","N",dspId);
        }
        else{
            serial_batch_List.get(pos).setChecked("Y");
            TempSerialAdjustTableAdapter.deleteDetaildata(serial_batch_List.get(pos).getItemId(),serial_batch_List.get(pos).getBatch_Code(),serial_batch_List.get(pos).getDspSerialId());

        }
        serial_batch_Adapter.notifyItemChanged(pos);
        checkedCount();
        updateTotal();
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
//                ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unchecked));
                iv_un_checked.setVisibility(View.VISIBLE);
            } else {
//                ivReason.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                iv_un_checked.setVisibility(View.GONE);
//            for(int i=0;i<serial_batch_List.size();i++){
//              serial_batch_List.get(i).setChecked("N");
//            }
            }
            initItemsRecyclerView();
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }
}