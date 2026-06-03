package com.product.sfa.lmd.Inventory.lmdloadout.notprocessed.serial;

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
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.serialListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.loadin.batch.ReasonFragment;
import com.product.sfa.inventory.loadin.batch.ReasonListener;
import com.product.sfa.inventory.loadin.serial.serialListner;
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.inventory.loadout.batch.TempLoadOutBatchTableAdapter;
import com.product.sfa.inventory.loadout.serial.LoadOutGRNewSerialAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.LoadoutSerialTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustLoadOutTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialNPTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class NotProcessedSerialNewActivity extends AppCompatActivity implements serialListner, CustomAlertDialog.OnAlertButtonClickListeners, ReasonListener {
    RelativeLayout rl_Back;
    RecyclerView rvSerialBatch;
    CardView cvReason;
    TextView tvActivityTittle, tvItemCode, tvItemName, tvCategory, tvPcCount, tvType,tvUom,tvLUom,tvItemDesc,tvHUomName,tvHUomQty,tvUnChecked,tvLowerUomName,tvLuomQty,tvTotal, tvHUom, tvLUomVal;
    View inventView;
    View view_unselected;

    TextView tv_total_load_qty;

    LinearLayout iv_un_checked,llhuomval,llluomval,llhuom,llluom;
    Button btn_Done;
    public ProgressBar progressBar;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    String Checked  = "N", ItemName, ItemCode, location, transType, itemId,dspId,lineNumber,ItemDesc;
    private ArrayList<BatchArrayList> serial_batch_List = new ArrayList<>();
    private NotProcessedSerialNewAdapter serial_batch_Adapter;
    String HigherUOMname =" ",HigherUOMnameAdj =" ",sysHigherQty,sysLowerQty,sysHigherUom,sysLowerUom;
    String HigherUOMnameid =" ",HigherUOMnameidAdj =" ";
    String LowerUOMname =" ",LowerUOMnameAdj =" ";
    String LowerUOMnameid =" ",LowerUOMnameidAdj =" ";
    int higheruomqty,higheruomqtyAdj;
    int hloweruomqty,hloweruomqtyAdj;
    String Index,reasonId,vanToVanFlag;
    LinearLayout liPromotionType;
    int totalQty = 0,totalQtyLower=0;
    Spinner sp_Reason;
    LanguageManager languageManager;

    android.widget.SpinnerAdapter spReasonAdapter;
    private ArrayList<SpinnerDataModel> spReasonList;
    String serial;
    private int checkedCount = 0;

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            location = getIntent().getStringExtra("location");
            transType = getIntent().getStringExtra("transType");
            itemId = getIntent().getStringExtra("ItemId");
            Index = (getIntent().getStringExtra("Index"));
            sysHigherQty = (getIntent().getStringExtra("sysHigherQty"));
            sysLowerQty = (getIntent().getStringExtra("sysLowerQty"));
            sysLowerUom = (getIntent().getStringExtra("sysLowerUom"));
            sysHigherUom = (getIntent().getStringExtra("sysHigherUom"));
            dspId = (getIntent().getStringExtra("dspId"));
            lineNumber = (getIntent().getStringExtra("lineNumber"));
            ItemDesc = (getIntent().getStringExtra("ItemDesc"));
            reasonId = (getIntent().getStringExtra("reasonId"));
            vanToVanFlag = (getIntent().getStringExtra("VanToVanFlag"));

        } else {
            throw new RuntimeException(getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        ItemCode = savedInstanceState.getString("ItemCode");
        ItemName = savedInstanceState.getString("ItemName");
        location = savedInstanceState.getString("location");
        transType = savedInstanceState.getString("transType");
        itemId = savedInstanceState.getString("ItemId");
        Index = savedInstanceState.getString("Index");
        sysHigherQty = savedInstanceState.getString("sysHigherQty");
        sysLowerQty = savedInstanceState.getString("sysLowerQty");
        sysLowerUom = savedInstanceState.getString("sysLowerUom");
        sysHigherUom = savedInstanceState.getString("sysHigherUom");
        dspId = savedInstanceState.getString("dspId");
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
        outState.putString("transType", transType);
        outState.putString("ItemId", itemId);
        outState.putString("Index", Index);
        outState.putString("sysHigherQty", sysHigherQty);
        outState.putString("sysLowerUom", sysLowerUom);
        outState.putString("sysHigherUom", sysHigherUom);
        outState.putString("dspId", dspId);
        outState.putString("lineNumber", lineNumber);
        outState.putString("ItemDesc", ItemDesc);
        outState.putString("reasonId", reasonId);
        outState.putString("VanToVanFlag",vanToVanFlag);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_not_processed_serial_new);
        LoadoutSerialTableAdapter.init(this);
        TempSerialNPTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        TempSerialNPTableAdapter.deleteDetail();
        getIntentValues();
        cast();
        initValuesToViews();
        setSpinnerReason();
        lisners();
        ArrayList<BatchArrayList> model1 = LoadoutSerialTableAdapter.getAllBatchDataNewUncheckedData(itemId, dspId,transType);
        TempSerialNPTableAdapter.insertAllBatchDataUpdatedNPLO(model1);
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
        tvTotal = findViewById(R.id.tvSelHQty);
        tvHUom = findViewById(R.id.tv_total_load_qty_Uom);
        tvLUom = findViewById(R.id.tvLuom);
        tvLUomVal = findViewById(R.id.tvSelLQty);
        tv_total_load_qty = findViewById(R.id.tvTotalLabel);
        btn_Done = findViewById(R.id.btn_done_loadin_batch);
        tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
        tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
        sp_Reason = findViewById(R.id.cv_spinner_loc);
        tvHUomName = findViewById(R.id.tv_higher_uom_qty_name_serial);
        tvLowerUomName = findViewById(R.id.tv_lower_uom_qty_name_serial);
        tvHUomQty = findViewById(R.id.tv_totalHQty);
        tvLuomQty = findViewById(R.id.tv_totalLQty);
        cvReason = findViewById(R.id.cv_spinner_reason);
        rvSerialBatch = findViewById(R.id.rv_items);
        iv_un_checked = findViewById(R.id.iv_un_checked);
        view_unselected = findViewById(R.id.view_unselected);
        tvUnChecked = findViewById(R.id.tv_unselected);
        llhuomval = findViewById(R.id.ll_huomval);
        llluomval = findViewById(R.id.ll_lower_uom_total);
        llhuom = findViewById(R.id.llhuom);
        llluom = findViewById(R.id.ll_lower_uom);
        spReasonList = new ArrayList<>();
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void setSpinnerReason() {
        try {
            spReasonList.clear();
            ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("OBD");
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.select_reason_NotProcessedloadout));
            spReasonList.add(dataModel);
            for (int i = 0; i < location.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(location.get(i).getId());

                if (languageManager.getLang().equals("en")) {
                    data.setName(location.get(i).getReason());
                } else if (languageManager.getLang().equals("ar")) {
                    data.setName(location.get(i).getArabicReason());
                }
                spReasonList.add(data);
            }
            spReasonAdapter = new com.product.sfa.utils.spinner.SpinnerAdapter(this, spReasonList);
            sp_Reason.setAdapter(spReasonAdapter);
            if (!(reasonId.equals("0"))) {
                sp_Reason.setSelection(getIndex(sp_Reason, reasonId));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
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

    private void initValuesToViews() {
        try {
        tvActivityTittle.setText(getString(R.string.Np_itemdetail));

        tvItemCode.setText(ItemCode);
        tvItemName.setText(ItemName);
        tv_total_load_qty.setText(getResources().getString(R.string.tot_Loadoutqty));


        int check= TempSerialNPTableAdapter.getCount(itemId,transType);
        if(check==0){
            iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_container));
            view_unselected.setBackground(getDrawable(R.drawable.loadin_green_completed_sl));
            tvUnChecked.setText(getResources().getString(R.string.Unselect_all));
        }
        String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
        int qty = Integer.parseInt(sysHigherQty);
        totalQty = Integer.parseInt(sysHigherQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom));
        tvHUomName.setText("");
        tvHUomQty.setText("");
        tvLowerUomName.setText("");
        tvLuomQty.setText("");

        if (Integer.parseInt(sysHigherQty) > 0) {
            llhuomval.setVisibility(View.VISIBLE);
            llhuom.setVisibility(View.VISIBLE);

            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);

            if (sysHigherUom.equals(uomId)) {

                tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                tvHUomQty.setText(sysHigherQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
            } else {

                tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                tvHUomQty.setText(sysHigherQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


            }
        }
        else
        {
            llhuomval.setVisibility(View.GONE);
            llhuom.setVisibility(View.GONE);
        }

        totalQtyLower = Integer.parseInt(sysLowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom));

        if (Integer.parseInt(sysLowerQty) > 0) {
            llluomval.setVisibility(View.VISIBLE);
            llluom.setVisibility(View.VISIBLE);
            tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);

            if (sysHigherUom.equals(uomId)) {

                tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                tvLuomQty.setText(sysLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));

            } else {

                tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                tvLuomQty.setText(sysLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


            }
        }
        else
        {
            llluomval.setVisibility(View.GONE);
            llluom.setVisibility(View.GONE);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
            iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_container));
            view_unselected.setBackground(getDrawable(R.drawable.loadin_green_completed_sl));
            tvUnChecked.setText(getResources().getString(R.string.Unselect_all));
        } else {
            Checked = "N";
            iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_container));
            view_unselected.setBackground(getDrawable(R.drawable.ellipsenew));
            tvUnChecked.setText(getResources().getString(R.string.select_all));
        }
        if (getStatus().equals("N")) {
            sp_Reason.setEnabled(false);
            sp_Reason.setAlpha(0.5f);
        } else {
            sp_Reason.setEnabled(true);
            sp_Reason.setAlpha(1.0f);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
        try{
        int adj= TempSerialNPTableAdapter.getCountNew(itemId,transType);
        Integer totalFinal = (totalQty+totalQtyLower)-adj;
        Integer totalAdj = adj;
        int check= TempSerialNPTableAdapter.getCountNew(itemId,transType);
        if(check==0){
            Checked = "Y";
            iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_container));
            view_unselected.setBackground(getDrawable(R.drawable.loadin_green_completed_sl));
            tvUnChecked.setText(getResources().getString(R.string.Unselect_all));
        }
        else {
            Checked = "N";
            iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_container));
            view_unselected.setBackground(getDrawable(R.drawable.ellipsenew));
            tvUnChecked.setText(getResources().getString(R.string.select_all));
        }
        String lUom,hUom;
        if(sysHigherQty.equals("0")){
            hUom = "0";
        }else {
            hUom = sysHigherUom;
        }
        if(sysLowerQty.equals("0")){
            lUom = "0";
        }else {
            lUom = sysLowerUom;
        }

        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
        if(sysHigherQty.equals("0")){
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));

            String[] returnArrayL = getLQtyDistribution(uomList, String.valueOf(totalFinal));
            hloweruomqty = Integer.parseInt(returnArrayL[1]);
            LowerUOMnameid = returnArrayL[0];
            LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(returnArrayL[0]);

            String[] returnArrayLAdj = getLQtyDistribution(uomList, String.valueOf(totalAdj));
            hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
            LowerUOMnameidAdj = returnArrayLAdj[0];
            LowerUOMnameAdj = ItemsUOMTableAdapter.getUomNameFromID(returnArrayLAdj[0]);

        }else {
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, hUom));


            ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
            uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));

            uomList.addAll(uomList1);


            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalFinal));
            higheruomqty = Integer.parseInt(returnArrayH[1]);
            HigherUOMnameid = returnArrayH[0];
            HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(returnArrayH[0]);


            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
            hloweruomqty = Integer.parseInt(returnArrayL[1]);
            LowerUOMnameid = returnArrayL[0];
            LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(returnArrayL[0]);


            String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
            higheruomqtyAdj = Integer.parseInt(returnArrayHAdj[1]);
            HigherUOMnameidAdj = returnArrayHAdj[0];
            HigherUOMnameAdj = ItemsUOMTableAdapter.getUomNameFromID(returnArrayHAdj[0]);


            String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
            hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
            LowerUOMnameidAdj = returnArrayLAdj[0];
            LowerUOMnameAdj = ItemsUOMTableAdapter.getUomNameFromID(returnArrayLAdj[0]);
        }

//        if(higheruomqty > 0 && hloweruomqty > 0){
//            tvUom.setVisibility(View.VISIBLE);
//            tvUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
//        }else if(higheruomqty > 0 && hloweruomqty == 0) {
//            tvUom.setVisibility(View.VISIBLE);
//            tvUom.setText(HigherUOMname + ":" + higheruomqty);
//        }else if(higheruomqty == 0 && hloweruomqty > 0){
//            tvUom.setVisibility(View.VISIBLE);
//            tvUom.setText(LowerUOMname + ":" + hloweruomqty);
//        }else if(higheruomqty == 0 && hloweruomqty == 0){
//            tvUom.setVisibility(View.GONE);
//        }

        if (higheruomqty==0){
            tvHUom.setText("");
            tvTotal.setText("");
        }
        else{
            if(languageManager.getLang().equals("en"))
                tvHUom.setText(HigherUOMname);
            else
                tvHUom.setText(HigherUOMname);
            tvTotal.setText(String.valueOf(higheruomqty));
        }

        if (hloweruomqty == 0) {
            tvLUom.setText("");
            tvLUomVal.setText("");
        } else {
            if(languageManager.getLang().equals("en"))
                tvLUom.setText(LowerUOMname);
            else
                tvLUom.setText(LowerUOMname);
            tvLUomVal.setText(String.valueOf(hloweruomqty));
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void lisners() {
        try{
        rl_Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TempSerialNPTableAdapter.deleteDetail();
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
                        if(getTotalBatchQty()) {
                            if (getStatus().equals("Y")) {
                                if (spReasonList.get(sp_Reason.getSelectedItemPosition()).getId().equals("0")) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                                } else {
                                    serial_batch_List.clear();
                                    serial_batch_List = TempSerialNPTableAdapter.getAllBatchData(itemId,transType);

                                    liQty = 0;
                                    adjQTy = 1;
                                    Checked = "Y";
                                    LoadoutSerialTableAdapter.UpdateCheckedStatus(itemId,dspId,Checked,transType);
                                    for (int i = 0; i < serial_batch_List.size(); i++) {
                                        LoadoutSerialTableAdapter.update_Total_qty_serial(serial_batch_List.get(i).getBatch_Code(), dspId, String.valueOf(adjQTy), String.valueOf(liQty), serial_batch_List.get(i).getDspSerialId(), serial_batch_List.get(i).getChecked(),transType);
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
                                    intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                    //                                intent.putExtra("reasonId",  spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                    setResult(RESULT_OK, intent);
                                    finish();
                                }
                            }
                            else {
                                for (int i = 0; i < serial_batch_List.size(); i++) {
                                    if (serial_batch_List.get(i).getChecked().equals("Y")) {
                                        liQty = 1;
                                        adjQTy = 0;
                                    } else {
                                        liQty = 0;
                                        adjQTy = 1;
                                    }
                                    LoadoutSerialTableAdapter.update_Total_qty_serial(serial_batch_List.get(i).getBatch_Code(), dspId, String.valueOf(adjQTy), String.valueOf(liQty), serial_batch_List.get(i).getDspSerialId(), serial_batch_List.get(i).getChecked(),transType);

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
                                setResult(RESULT_OK, intent);
                                finish();
                            }

                        }
                        else {
                            showAlertDialog(getString(R.string.alert), getString(R.string.total_serial_entered_alert),
                                    getString(R.string.ok), "", "", null);
                        }
                    } catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                    }
                    finally {
                        // Hide ProgressBar after execution
                        if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                            progressBar.dismiss();
                        }
                    }
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                        progressBar.dismiss();
                    }
                }, 500);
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
                            iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_container));
                            view_unselected.setBackground(getDrawable(R.drawable.loadin_green_completed_sl));
                            tvUnChecked.setText(getResources().getString(R.string.Unselect_all));
                            ArrayList<BatchArrayList> model1 = LoadoutSerialTableAdapter.getAllBatchDataNewUnchecked(itemId, dspId,transType);
                            TempSerialNPTableAdapter.insertAllBatchDataUpdatedNewNPLO(model1,Checked);
                            getRequestHeaderDataPagination(1,"normal");
                            checkedCount();
                            updateTotal();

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
                            iv_un_checked.setBackground(getDrawable(R.drawable.bg_switch_container));
                            view_unselected.setBackground(getDrawable(R.drawable.ellipsenew));
                            tvUnChecked.setText(getResources().getString(R.string.select_all));
                            ArrayList<BatchArrayList> model1 = LoadoutSerialTableAdapter.getAllBatchDataNewUnchecked(itemId, dspId,transType);
                            TempSerialNPTableAdapter.insertAllBatchDataUpdatedNewNPLO(model1,Checked);
                            getRequestHeaderDataPagination(1,"normal");
                            checkedCount();
                            updateTotal();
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void getRequestHeaderDataPagination(int count,String type) {
        try{
        if (type.equals("normal")) {
            serial_batch_List.clear();
        }
        ArrayList<BatchArrayList> model = LoadoutSerialTableAdapter.getAllSerialDatanp(itemId, dspId,count,transType);

        for (int i = 0; i < model.size(); i++) {
            BatchArrayList data = new BatchArrayList();
            data.setBatch_Code(model.get(i).getBatch_Code());
            data.setChecked(model.get(i).getChecked());
            data.setDspSerialId(model.get(i).getDspSerialId());
            data.setTransType(model.get(i).getTransType());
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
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
            checkCount = TempSerialNPTableAdapter.getCountNew(itemId,transType);
            if(checkCount > 0)
                flag = "Y";
            else
                flag = "N";
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
        return flag;
    }




    private void initItemsRecyclerView() {

        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvSerialBatch.setLayoutManager(layoutManager);
        serial_batch_Adapter = new NotProcessedSerialNewAdapter( this, serial_batch_List);
        rvSerialBatch.setAdapter(serial_batch_Adapter);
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
        if (val==-1)
        {
            serial_batch_List.get(pos).setChecked("N");
            TempSerialNPTableAdapter.insertAllBatchDataDelivery(itemId,serial_batch_List.get(pos).getBatch_Code(),serial_batch_List.get(pos).getDspSerialId(),"0","1","N",dspId,transType);
        }
        else{
            serial_batch_List.get(pos).setChecked("Y");
//            TempSerialNPTableAdapter.insertAllBatchDataDelivery(itemId,serial_batch_List.get(pos).getBatch_Code(),serial_batch_List.get(pos).getDspSerialId(),"0","1","N",dspId);
            TempSerialNPTableAdapter.deleteDetaildata(serial_batch_List.get(pos).getItemId(),serial_batch_List.get(pos).getBatch_Code(),serial_batch_List.get(pos).getDspSerialId(),transType);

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
        reasonId = selectedId;
        if (reasonId.equals("0")) {
            iv_un_checked.setVisibility(View.VISIBLE);
        } else {
            iv_un_checked.setVisibility(View.GONE);
        }
        initItemsRecyclerView();
    }

    public Boolean getTotalBatchQty() {
        int totalQty = 0;
        int uomUPCH;
        int uomUPCL;
        String Huom,lUom;
        if(sysHigherQty.equals("0")){
            Huom = "0";
        }else {
            Huom =  sysHigherUom;
        }
        if(sysLowerQty.equals("0")){
            lUom = "0";
        }else {
            lUom =  sysLowerUom;
        }
        uomUPCH = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, Huom));
        uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, lUom));

        int checkCount = LoadoutSerialTableAdapter.getCountChecked(itemId,transType);
        int checkCountNew =  TempSerialNPTableAdapter.getCountNew(itemId,transType);
        totalQty = checkCount - checkCountNew;
        if (uomUPCH > 0 && totalQty % uomUPCH == 0) {
//            int rem = totalQty / uomUPCH ;
//            int l =totalQty-(rem * uomUPCL);
//            if (l % uomUPCL == 0)
            return true;
//            else
//                return false;
        } else {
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