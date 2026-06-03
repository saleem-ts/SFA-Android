package com.product.sfa.lmd.Inventory.lmdloadout.notprocessed.serial;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.spinner.SpinnerAdapter;

import android.annotation.TargetApi;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.loadin.serial.serialListner;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.LoadoutSerialTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialNPTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class NotProcessedSerialActivity extends AppCompatActivity implements serialListner,CustomAlertDialog.OnAlertButtonClickListeners{

    RelativeLayout rl_Back, rl_reason_serial_batch;
    RecyclerView rvSerialBatch;
    TextView tvActivityTittle, tvItemCode,tvItemDesc, tvItemName,tvUom,tvType, tvCategory, tvPcCount,tvLowerUomName,tvLocation,tvHUomName,tvHUomQty,tvLuomQty;
    View inventView;
    ImageView iv_un_checked;
    ImageView ivSelected,ivReason;
    String Index,Checked  = "N", ItemName, ItemCode, location, type, itemId,dspId,status,lineNumber,ItemDesc;
    Button btn_Done;
    private ArrayList<BatchArrayList> serial_batch_List = new ArrayList<>();
    private NotProcessedSerialAdapter serial_batch_Adapter;

    String[] batchCode = {"B123456","B657899"};
    String[] batchDate = {"12/12/2023","1/1/2023"};
    String[] checked = {"N","N"};
    String HigherUOMname =" ",HigherUOMnameAdj =" ",sysHigherQty,sysLowerQty,sysHigherUom,sysLowerUom;
    String HigherUOMnameid =" ",HigherUOMnameidAdj =" ";
    String LowerUOMname =" ",LowerUOMnameAdj =" ";
    String LowerUOMnameid =" ",LowerUOMnameidAdj =" ",reasonId;
    int higheruomqty,higheruomqtyAdj;
    int hloweruomqty,hloweruomqtyAdj;
    Spinner spReason;
    SpinnerAdapter spReasonAdapter;
    private ArrayList<SpinnerDataModel> spReasonList;
    int totalQty,totalQtyLower;

    //pagination
    public ProgressBar progressBar;
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        LoadoutSerialTableAdapter.init(this);
        TempSerialNPTableAdapter.init(this);
        setContentView(R.layout.activity_serial_batch_not);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecyclerView();
        lisners();

        ArrayList<BatchArrayList> model1 = LoadoutSerialTableAdapter.getAllBatchDataNewUncheckedData(itemId, dspId);
        TempSerialNPTableAdapter.insertAllBatchDataUpdated(model1);
        setSpinnerOrders();
//        getRequestHeaderData();
//        checkedCount();
        rvSerialBatch.scrollToPosition(0);
        getRequestHeaderData(1,"normal");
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
//        filteredData();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        TempSerialNPTableAdapter.deleteDetail();

    }

    private void initValuesToViews() {

try{
        tvActivityTittle.setText("Not Processed - Item Details");
        tvItemCode.setText(ItemCode);
        tvItemName.setText(ItemName);
        tvItemDesc.setText(ItemDesc);
        tvCategory.setText(location);
        tvType.setText(type);
        rl_reason_serial_batch.setVisibility(View.GONE);
//        if (getStatus().equals("N")) {
//            spReason.setEnabled(false);
//            spReason.setAlpha(0.5f);
//        } else {
//            spReason.setEnabled(true);
//            spReason.setAlpha(1.0f);
//        }


        String uomId = RouteItemsTableAdapter.getBaseUom(itemId);

        totalQty = Integer.parseInt(sysHigherQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom));
        if (Integer.parseInt(sysHigherQty) > 0) {

            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);

            if (sysHigherUom.equals(uomId)) {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);
            } else {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);
                tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + sysHigherQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


            }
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
} catch (Exception ex) {
    ex.printStackTrace();
    StackTraceElement element = ex.getStackTrace()[0];
    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
    String fullMessage = String.valueOf(ex) + "\n" + location;
    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
}
    }

    private void getIntentValues() {
        try{
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            location = getIntent().getStringExtra("Location");
            type = getIntent().getStringExtra("Type");
            itemId = getIntent().getStringExtra("ItemId");
            Index = (getIntent().getStringExtra("Index"));
            dspId = (getIntent().getStringExtra("dspId"));
            status = (getIntent().getStringExtra("status"));
            lineNumber = (getIntent().getStringExtra("lineNumber"));
            ItemDesc = (getIntent().getStringExtra("ItemDesc"));
            reasonId = (getIntent().getStringExtra("reason"));
            sysHigherQty = (getIntent().getStringExtra("sysHigherQty"));
            sysLowerQty = (getIntent().getStringExtra("sysLowerQty"));
            sysLowerUom = (getIntent().getStringExtra("sysLowerUom"));
            sysHigherUom = (getIntent().getStringExtra("sysHigherUom"));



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
        location = savedInstanceState.getString("Location");
        type = savedInstanceState.getString("Type");
        itemId = savedInstanceState.getString("ItemId");
        Index = savedInstanceState.getString("Index");
        dspId = savedInstanceState.getString("dspId");
        status = savedInstanceState.getString("status");
        lineNumber = savedInstanceState.getString("lineNumber");
        ItemDesc = savedInstanceState.getString("ItemDesc");
        reasonId = savedInstanceState.getString("reason");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("ItemCode", ItemCode);
        outState.putString("ItemName", ItemName);
        outState.putString("Location", location);
        outState.putString("Type", type);
        outState.putString("ItemId", itemId);
        outState.putString("Index", Index);
        outState.putString("dspId", dspId);
        outState.putString("status", status);
        outState.putString("lineNumber", lineNumber);
        outState.putString("ItemDesc", ItemDesc);
        outState.putString("reason", reasonId);

    }

    private void setSpinnerOrders() {
        try {
            spReasonList.clear();
            ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("RTN");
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
            spReasonAdapter = new SpinnerAdapter(this, spReasonList);
            spReason.setAdapter(spReasonAdapter);
            if (!(reasonId.equals("0"))) {
                spReason.setSelection(getIndex(spReason, reasonId));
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
    private void checkedCount() {
//        ArrayList<BatchArrayList> list = new ArrayList<>();
//        for (int i = 0; i < serial_batch_List.size(); i++) {
//            BatchArrayList model1 = serial_batch_List.get(i);
//            if (model1.getChecked().equals("Y")) {
//                list.add(model1);
//            }
//        }
//
//        int Count=(list.size());
//        if (Count==serial_batch_List.size()){
//            Checked="Y";
//            ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
//
//        }
//        else {
//            Checked="N";
//            ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
//        }

//        int check= TempSerialNPTableAdapter.getCountNew(itemId);
//        if(check==0){
//            Checked = "Y";
//            ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
//        }
//        else {
//            Checked = "N";
//            ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
//        }
//
//        if (getStatus().equals("N")) {
//            spReason.setEnabled(false);
//            spReason.setAlpha(0.5f);
//        } else {
//            spReason.setEnabled(true);
//            spReason.setAlpha(1.0f);
//        }
//


    }

//    public void updateTotal() {
//        try {
//            String lUom,hUom;
//            if(sysHigherQty.equals("0")){
//                hUom = "0";
//            }else {
//                hUom = sysHigherUom;
//            }
//            if(sysLowerQty.equals("0")){
//                lUom = "0";
//            }else {
//                lUom = sysLowerUom;
//            }
//
//
//            ArrayList<BatchArrayList> list = new ArrayList<>();
//            for (int i = 0; i < serial_batch_List.size(); i++) {
//                BatchArrayList model1 = serial_batch_List.get(i);
//                if (model1.getChecked().equals("Y")) {
//                    list.add(model1);
//                }
//            }
//
//            int Count = (list.size());
//
//            Integer totalAdj = serial_batch_List.size() - list.size();
//
//            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
////            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));
//
//
//
//            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, hUom));
//
//            ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
//            uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));
//
//            uomList.addAll(uomList1);
//
//
//            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(list.size()));
//            higheruomqty = Integer.parseInt(returnArrayH[1]);
//            HigherUOMname = returnArrayH[3];
//            HigherUOMnameid = returnArrayH[0];
//
//            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//            hloweruomqty = Integer.parseInt(returnArrayL[1]);
//            LowerUOMname = returnArrayL[3];
//            LowerUOMnameid = returnArrayL[0];
//            if (hloweruomqty > 0) {
//                tvUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
//            } else {
//                tvUom.setText(HigherUOMname + ":" + higheruomqty);
//            }
//            //tvUom.setText(HigherUOMname + ":"+higheruomqty + " "+LowerUOMname + ":"+hloweruomqty);
//            //tvPcCount.setText(String.valueOf(list.size()));
//            tvPcCount.setVisibility(View.GONE);
////        String higherUpc = RouteItemsSelUOMTableAdapter.getUPC(itemId,sysHigherUom);
////        String lowerUpc = RouteItemsSelUOMTableAdapter.getUPC(itemId,sysLowerUom);
////        Double totalQty = (Double.parseDouble(higherUpc)*Double.parseDouble(sysHigherQty)) + (Double.parseDouble(lowerUpc)*Double.parseDouble(sysLowerQty));
////        Double totalSerial = Double.parseDouble(String.valueOf(list.size()));
////        Double totalVal = totalQty - totalSerial;
//            String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
//            higheruomqtyAdj = Integer.parseInt(returnArrayHAdj[1]);
//            HigherUOMnameAdj = returnArrayHAdj[3];
//            HigherUOMnameidAdj = returnArrayHAdj[0];
//
//            String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
//            hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
//            LowerUOMnameAdj = returnArrayLAdj[3];
//            LowerUOMnameidAdj = returnArrayLAdj[0];
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }
//
//
//    }

    public void updateTotal() {
//        try {
//        ArrayList<BatchArrayList> list = new ArrayList<>();
//        for (int i = 0; i < serial_batch_List.size(); i++) {
//            BatchArrayList model1 = serial_batch_List.get(i);
//            if (model1.getChecked().equals("Y")) {
//                list.add(model1);
//            }
//        }
//        Integer totalAdj = serial_batch_List.size() - list.size();

        int adj= TempSerialNPTableAdapter.getCountNew(itemId);
        Integer totalFinal = (totalQty+totalQtyLower)-adj;
        Integer totalAdj = adj;

        int check= TempSerialNPTableAdapter.getCountNew(itemId);
        if(check==0){
            Checked = "Y";
            ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
        }
        else {
            Checked = "N";
            ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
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

//            String[] returnArrayL = getLQtyDistribution(uomList, String.valueOf(list.size()));
            String[] returnArrayL = getLQtyDistribution(uomList, String.valueOf(totalAdj));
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


//            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(list.size()));
            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalFinal));
            higheruomqty = Integer.parseInt(returnArrayH[1]);
            HigherUOMname = returnArrayH[3];
            HigherUOMnameid = returnArrayH[0];

            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
            hloweruomqty = Integer.parseInt(returnArrayL[1]);
            LowerUOMname = returnArrayL[3];
            LowerUOMnameid = returnArrayL[0];
            //tvUom.setText(HigherUOMname + ":"+higheruomqty + " "+LowerUOMname + ":"+hloweruomqty);
            //tvPcCount.setText(String.valueOf(list.size()));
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

        }

        if(higheruomqty > 0 && hloweruomqty > 0){
            tvUom.setVisibility(View.VISIBLE);
            tvUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
        }else if(higheruomqty > 0 && hloweruomqty == 0) {
            tvUom.setVisibility(View.VISIBLE);
            tvUom.setText(HigherUOMname + ":" + higheruomqty);
        }else if(higheruomqty == 0 && hloweruomqty > 0){
            tvUom.setVisibility(View.VISIBLE);
            tvUom.setText(LowerUOMname + ":" + hloweruomqty);
        }else if(higheruomqty == 0 && hloweruomqty == 0){
            tvUom.setVisibility(View.GONE);
        }
        tvPcCount.setVisibility(View.GONE);

//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }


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


    private void cast() {
        try{
        inventView = findViewById(R.id.abl_customer_selection);
        rl_Back = inventView.findViewById(R.id.rl_back);
        tvActivityTittle = inventView.findViewById(R.id.tv_activity_title);
        tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
        tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
        tvCategory = findViewById(R.id.tv_trans_type_load_in_details_adapter);
        iv_un_checked = findViewById(R.id.iv_un_checked);
        btn_Done = findViewById(R.id.btn_done_loadin_batch);
        tvPcCount = findViewById(R.id.tv_total_load_qty_Uom_count);
        tvUom = findViewById(R.id.tv_total_load_qty_Uom);
        tvType = findViewById(R.id.tv_type);

        ivSelected = findViewById(R.id.iv_un_checked);
        tvItemDesc = findViewById(R.id.tv_item_desc_load_in_details_adapter);
        spReason = findViewById(R.id.sp_location);
        tvHUomName = findViewById(R.id.tv_higher_uom_name_batch);
        tvLowerUomName = findViewById(R.id.tv_lower_uom_name_batch);
        tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_batch);
        tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_batch);
        spReasonList = new ArrayList<>();
        progressBar = new ProgressBar(this);
        rl_reason_serial_batch = findViewById(R.id.rl_reason_serial_batch);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
//        btn_Done.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                if(getTotalBatchQty()) {
//                    int liQty = 0;
//                    int adjQty = 0;
//
//                    // if (getStatus().equals("Y") ) {  // || !(reasonId.equals("0"))
//                    if (getStatus().equals("Y")) {
//                        if (spReasonList.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
//                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
//                        } else {
//                            String flag="N";
//                            for (int i = 0; i < serial_batch_List.size(); i++) {
//                                if (serial_batch_List.get(i).getChecked().equals("Y")) {
//                                    liQty = 1;
//                                    adjQty = 0;
//                                    flag="Y";
//                                } else {
//                                    liQty = 0;
//                                    adjQty = 1;
//                                    flag="N";
//                                }
//                                LoadoutSerialTableAdapter.updateSerial(flag, serial_batch_List.get(i).getBatchCode(), HigherUOMnameid, liQty, String.valueOf(adjQty), lineNumber, serial_batch_List.get(i).getDspSerialId());
//                            }
//                            Intent intent = new Intent();
//                            intent.putExtra("Huom", HigherUOMnameid);
//                            intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                            intent.putExtra("Luom", LowerUOMnameid);
//                            intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//                            intent.putExtra("AdjHuom", HigherUOMnameidAdj);
//                            intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
//                            intent.putExtra("AdjLuom", LowerUOMnameidAdj);
//                            intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
//                            intent.putExtra("Index", String.valueOf(Index));
//                            intent.putExtra("reasonId", spReasonList.get(spReason.getSelectedItemPosition()).getId());
//                            //intent.putExtra("reasonId", reasonId);
//
//                            setResult(RESULT_OK, intent);
//                            finish();
//                            //}
//                            //else {
//                            //    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_select_any_reason_for_not_loadin), getResources().getString(R.string.ok), "", "","");
//                            //}
//
//
//                        }
//                    } else {
//                        String flag="N";
//                        for (int i = 0; i < serial_batch_List.size(); i++) {
//                            if (serial_batch_List.get(i).getChecked().equals("Y")) {
//                                liQty = 1;
//                                adjQty = 0;
//                                flag="Y";
//                            } else {
//                                liQty = 0;
//                                adjQty = 1;
//                                flag="N";
//                            }
//                            LoadoutSerialTableAdapter.updateSerial(flag, serial_batch_List.get(i).getBatchCode(), HigherUOMnameid, liQty, String.valueOf(adjQty), lineNumber, serial_batch_List.get(i).getDspSerialId());
//                        }
//                        Intent intent = new Intent();
//                        intent.putExtra("Huom", HigherUOMnameid);
//                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                        intent.putExtra("Luom", LowerUOMnameid);
//                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//                        intent.putExtra("AdjHuom", HigherUOMnameidAdj);
//                        intent.putExtra("AdjHuomVal", String.valueOf(higheruomqtyAdj));
//                        intent.putExtra("AdjLuom", LowerUOMnameidAdj);
//                        intent.putExtra("AdjLuomVal", String.valueOf(hloweruomqtyAdj));
//                        intent.putExtra("Index", String.valueOf(Index));
//                        intent.putExtra("reasonId", spReasonList.get(spReason.getSelectedItemPosition()).getId());
//                        Log.d("serial", spReasonList.get(spReason.getSelectedItemPosition()).getId());
//                        //intent.putExtra("reasonId", reasonId);
//                        setResult(RESULT_OK, intent);
//                        finish();
//                    }
//                }
//                else {
//                    showAlertDialog("Alert", "Total serial entered are not matching with the selling UOM, Try entering proper values",
//                            "Ok", "", "", null);
//                }
//            }
//
//        });
        btn_Done.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new Handler().postDelayed(() -> {
                    int liQty = 0;
                    int adjQty = 0;

                    try {
                        if(getTotalBatchQty()) {

                            if (getStatus().equals("Y")) {
                                if (spReasonList.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                                } else {

                                    serial_batch_List.clear();
                                    serial_batch_List = TempSerialNPTableAdapter.getAllBatchData(itemId);

                                    liQty = 0;
                                    adjQty = 1;
                                    Checked = "Y";
                                    LoadoutSerialTableAdapter.UpdateCheckedNPStatus(itemId, dspId, Checked);

                                    for (int i = 0; i < serial_batch_List.size(); i++) {
                                        LoadoutSerialTableAdapter.update_Total_qty_serial(serial_batch_List.get(i).getBatch_Code(), dspId, String.valueOf(adjQty), String.valueOf(liQty), serial_batch_List.get(i).getDspSerialId(), serial_batch_List.get(i).getChecked());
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
                                    intent.putExtra("reasonId", spReasonList.get(spReason.getSelectedItemPosition()).getId());
                                    setResult(RESULT_OK, intent);
                                    finish();

                                }
                                TempSerialNPTableAdapter.deleteDetail();
                            } else {

                                serial_batch_List.clear();
                                serial_batch_List = TempSerialNPTableAdapter.getAllBatchData(itemId);

                                liQty = 0;
                                adjQty = 1;
                                Checked = "Y";
                                LoadoutSerialTableAdapter.UpdateCheckedNPStatus(itemId, dspId, Checked);
                                for (int i = 0; i < serial_batch_List.size(); i++) {
                                    LoadoutSerialTableAdapter.update_Total_qty_serial(serial_batch_List.get(i).getBatch_Code(), dspId, String.valueOf(adjQty), String.valueOf(liQty), serial_batch_List.get(i).getDspSerialId(), serial_batch_List.get(i).getChecked());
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
                                intent.putExtra("reasonId", spReasonList.get(spReason.getSelectedItemPosition()).getId());
                                setResult(RESULT_OK, intent);
                                finish();
                                // showAlertDialog("", getString(R.string.serial_not_checked), getString(R.string.ok),"", "Confirm", null);
                            }
                            TempSerialNPTableAdapter.deleteDetail();
                        }
                        else {
                            showAlertDialog("Alert", "Total serial entered are not matching with the selling UOM, Try entering proper values",
                                    "Ok", "", "", null);
                        }
                    }
                    catch (Exception e){
                        showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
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
                }, 500); // Optional delay

            }

        });
//        iv_un_checked.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//
//                if (Checked.equals("N")) {
//                    Checked = "Y";
//                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.checked));
//                    ArrayList<BatchArrayList> list = new ArrayList<>();
//                    for (int i = 0; i < serial_batch_List.size(); i++) {
//                        BatchArrayList model = serial_batch_List.get(i);
//                        model.setChecked("Y");
//                        //serial_batch_Adapter.notifyItemChanged(i);
//                        // adapter.updateList(item_list);
//                    }
//                    serial_batch_Adapter.notifyDataSetChanged();
//                    spReason.setEnabled(false);
//                    spReason.setAlpha(0.5f);
//                    checkedCount();
//                    updateTotal();
//                }
//                else{
//                    Checked = "N";
//
//                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
//                    ArrayList<BatchArrayList> list = new ArrayList<>();
//                    for (int i = 0; i < serial_batch_List.size(); i++) {
//                        BatchArrayList model = serial_batch_List.get(i);
//                        model.setChecked("N");
//                        //serial_batch_Adapter.notifyItemChanged(i);
//                        // adapter.updateList(item_list);
//                    }
//                    serial_batch_Adapter.notifyDataSetChanged();
//                    spReason.setEnabled(true);
//                    spReason.setAlpha(1.0f);
//                    checkedCount();
//                    updateTotal();
//                }
//
//            }
//        });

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
                            iv_un_checked.setImageDrawable(getDrawable(R.drawable.checked));

                            ArrayList<BatchArrayList> model1 = LoadoutSerialTableAdapter.getAllBatchDataNewUnchecked(itemId, dspId);
                            TempSerialNPTableAdapter.insertAllBatchDataUpdatedNew(model1,Checked);

                            getRequestHeaderData(1,"normal");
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
                            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));

                            ArrayList<BatchArrayList> model1 = LoadoutSerialTableAdapter.getAllBatchDataNewUnchecked(itemId, dspId);
                            TempSerialNPTableAdapter.insertAllBatchDataUpdatedNew(model1,Checked);

                            getRequestHeaderData(1,"normal");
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
                }
                catch (Exception e){
                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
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

                        getRequestHeaderData( i, "scroll");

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
//        for (int i = 0; i < serial_batch_List.size(); i++) {
//            if ("Y".equals(serial_batch_List.get(i).getChecked())) {
//                totalQty++; // Increment count for "Y"
//            }
//        }
        int checkCount = LoadoutSerialTableAdapter.getCountChecked(itemId);
        int checkCountNew =  TempSerialNPTableAdapter.getCountNew(itemId);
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
    private void getRequestHeaderData(int count,String type) {
        try{
//        for(int i = 0; i< batchCode.length; i++)
//        {
//            BatchArrayList model = new BatchArrayList();
//            model.setBatchCode(batchCode[i]);
//            model.setBatchDate(batchDate[i]);
//            model.setChecked(checked[i]);
//            serial_batch_List.add(model);
//        }
//        serial_batch_Adapter.notifyDataSetChanged();
        if (type.equals("normal")) {
            serial_batch_List.clear();
        }

        ArrayList<BatchArrayList> list = LoadoutSerialTableAdapter.getAllSerialDatanp(itemId,dspId,count);
        for (int i = 0; i < list.size(); i++) {
            BatchArrayList model = new BatchArrayList();
            model.setBatch_Code(list.get(i).getBatch_Code());
            model.setChecked(list.get(i).getChecked());
            model.setDspSerialId(list.get(i).getDspSerialId());
            model.setLiQty(list.get(i).getLiQty());
            serial_batch_List.add(model);
        }

        serial_batch_Adapter.notifyDataSetChanged();
        updateTotal();
        if (getStatus().equals("N")) {
            spReason.setEnabled(false);
            spReason.setAlpha(0.5f);
        } else {
            spReason.setEnabled(true);
            spReason.setAlpha(1.0f);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
            checkCount = TempSerialNPTableAdapter.getCountNew(itemId);
            if(checkCount > 0)
                flag = "Y";
            else
                flag = "N";
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
        return flag;
    }


    private void initItemsRecyclerView() {
        try{
        rvSerialBatch = findViewById(R.id.rv_items);
//        setCustomerLayoutManager();
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvSerialBatch.setLayoutManager(layoutManager);
        serial_batch_Adapter = new NotProcessedSerialAdapter( this, serial_batch_List);
        rvSerialBatch.setAdapter(serial_batch_Adapter);

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }  }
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
        try {
            if (val == -1) {
                serial_batch_List.get(pos).setChecked("N");
                TempSerialNPTableAdapter.insertAllBatchDataDelivery(itemId,serial_batch_List.get(pos).getBatch_Code(),serial_batch_List.get(pos).getDspSerialId(),"0","1","N",dspId);
            } else {
//                TempSerialNPTableAdapter.deleteDetaildata(itemId,serial_batch_List.get(pos).getBatchCode(),serial_batch_List.get(pos).getDspSerialId());
                TempSerialNPTableAdapter.insertAllBatchDataDelivery(itemId,serial_batch_List.get(pos).getBatch_Code(),serial_batch_List.get(pos).getDspSerialId(),"0","1","Y",dspId);

                serial_batch_List.get(pos).setChecked("Y");
            }
            serial_batch_Adapter.notifyItemChanged(pos);
//            if (getStatus().equals("N")) {
//                spReason.setEnabled(false);
//                spReason.setAlpha(0.5f);
//            } else {
//                spReason.setEnabled(true);
//                spReason.setAlpha(1.0f);
//            }
            checkedCount();
            updateTotal();
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}