package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;
import androidx.appcompat.app.AppCompatActivity;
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
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.serial.SerialBatchDataModel;
import com.product.sfa.inventory.loadin.serial.SerialTableAdapter;
import com.product.sfa.inventory.loadin.serial.serialListner;
import com.product.sfa.lmd.customer.customeroperation.delivery.serial.TempSerialDeliveryTableAdapter;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class SerialDispatchActivity extends AppCompatActivity implements serialListner, CustomAlertDialog.OnAlertButtonClickListeners{

    RelativeLayout rl_Back;
    RecyclerView rvSerialBatch;
    TextView tvActivityTittle, tvItemCode, tvItemName, tvCategory, tvPcCount, tvType,tvUom,tvLiQty,tvLiUom,tvLowerUom;
    View inventView;
    ImageView iv_un_checked, ivSelected;
    Button btn_Done;
    String Checked  = "N", ItemName, ItemCode, location, type, itemId,dspId,status="";
    private ArrayList<SerialBatchDataModel> serial_batch_List = new ArrayList<>();
    private SerialBatchDispatchAdapter serial_batch_Adapter;
    String HigherUOMname =" ",HigherUOMnameAdj =" ",sysHigherQty,sysLowerQty,sysHigherUom,sysLowerUom,sysHigherUomName,sysLowerUomName;
    String HigherUOMnameid =" ",HigherUOMnameidAdj =" ";
    String LowerUOMname =" ",LowerUOMnameAdj =" ";
    String LowerUOMnameid =" ",LowerUOMnameidAdj =" ", hUomUpc,lUomUpc;
    int higheruomqty,higheruomqtyAdj;
    int hloweruomqty,hloweruomqtyAdj;
    String Index,isPage="",approvalStatus="",reasonId="",transType,higherPrice,lowerPrice;
    int totalQty = 0,totalQtyLower=0;

    Spinner spReason;
    SpinnerAdapter spReasonAdapter;
    private ArrayList<SpinnerDataModel> spReasonList;
    private int checkedCount = 0;
    LanguageManager languageManager;

    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;


    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            itemId = getIntent().getStringExtra("itemId");
            Index = (getIntent().getStringExtra("Index"));
            sysHigherQty = (getIntent().getStringExtra("sysHigherQty"));
            sysLowerQty = (getIntent().getStringExtra("sysLowerQty"));
            sysLowerUom = (getIntent().getStringExtra("sysLowerUom"));
            sysHigherUom = (getIntent().getStringExtra("sysHigherUom"));
            dspId = (getIntent().getStringExtra("dspId"));
            sysHigherUomName = (getIntent().getStringExtra("sysHigherUomName"));
            isPage= (getIntent().getStringExtra("isPage"));
            approvalStatus= (getIntent().getStringExtra("ApprovalStatus"));
            reasonId= (getIntent().getStringExtra("reasonId"));
            sysLowerUomName= (getIntent().getStringExtra("sysLowerUomName"));
            transType= (getIntent().getStringExtra("transType"));
            higherPrice= (getIntent().getStringExtra("higherPrice"));
            lowerPrice= (getIntent().getStringExtra("lowerPrice"));

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        ItemCode = savedInstanceState.getString("ItemCode");
        ItemName = savedInstanceState.getString("ItemName");
        itemId = savedInstanceState.getString("itemId");
        Index = savedInstanceState.getString("Index");
        sysHigherQty = savedInstanceState.getString("sysHigherQty");
        sysLowerQty = savedInstanceState.getString("sysLowerQty");
        sysLowerUom = savedInstanceState.getString("sysLowerUom");
        sysHigherUom = savedInstanceState.getString("sysHigherUom");
        dspId = savedInstanceState.getString("dspId");
        sysHigherUomName = savedInstanceState.getString("sysHigherUomName");
        isPage = savedInstanceState.getString("isPage");
        approvalStatus = savedInstanceState.getString("ApprovalStatus");
        reasonId = savedInstanceState.getString("reasonId");
        sysLowerUomName = savedInstanceState.getString("sysLowerUomName");
        transType = savedInstanceState.getString("transType");
        higherPrice = savedInstanceState.getString("higherPrice");
        lowerPrice = savedInstanceState.getString("lowerPrice");

    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("ItemCode", ItemCode);
        outState.putString("ItemName", ItemName);
        outState.putString("itemId", itemId);
        outState.putString("Index", Index);
        outState.putString("sysHigherQty", sysHigherQty);
        outState.putString("sysLowerUom", sysLowerUom);
        outState.putString("sysHigherUom", sysHigherUom);
        outState.putString("dspId", dspId);
        outState.putString("sysHigherUomName", sysHigherUomName);
        outState.putString("isPage", isPage);
        outState.putString("ApprovalStatus", approvalStatus);
        outState.putString("reasonId",reasonId);
        outState.putString("sysLowerUomName",sysLowerUomName);
        outState.putString("transType",transType);
        outState.putString("higherPrice",higherPrice);
        outState.putString("lowerPrice",lowerPrice);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        SerialTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        TempSerialDeliveryTableAdapter.init(this);
        TempSerialDeliveryTableAdapter.deleteDetail();
        setContentView(R.layout.activity_serial_dispatch);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecyclerView();
        lisners();
        ArrayList<BatchArrayList> model1 = DeliverySerialTableAdapter.getAllBatchDataNewUncheckedData(itemId, dspId,transType);
        TempSerialDeliveryTableAdapter.insertAllBatchDataUpdated(model1,"N",transType);

//        getRequestHeaderData();
        setSpinnerOrders();
        checkedCount();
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
        try{
        super.onResume();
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

    private void cast() {
        try{
        inventView = findViewById(R.id.abl_customer_selection);
        rl_Back = inventView.findViewById(R.id.rl_back);
        tvActivityTittle = inventView.findViewById(R.id.tv_activity_title);
        tvItemCode = findViewById(R.id.tv_item_code_serial_delivery_details);
        tvItemName = findViewById(R.id.tv_item_name_serial_delivery_details);
        tvCategory = findViewById(R.id.tv_trans_type_load_in_details_adapter);
        iv_un_checked = findViewById(R.id.iv_un_checked_serial_delivery_details);
        btn_Done = findViewById(R.id.btn_done_serial_delivery_details);
        tvPcCount = findViewById(R.id.tv_total_load_qty_Uom_count_serial_delivery_details);
        tvUom = findViewById(R.id.tv_total_load_qty_Uom);
        ivSelected = findViewById(R.id.iv_un_checked_serial_delivery_details);
        tvLiUom = findViewById(R.id.tv_total_load_qty_Uom1);
        tvLiQty = findViewById(R.id.tv_total_load_qty_Uom_count_serial_delivery_details1);
        tvLowerUom = findViewById(R.id.tv_total_load_qty_Uom_lower);
        spReason = findViewById(R.id.sp_location);
        // tvType = findViewById(R.id.tv_type);
        spReasonList = new ArrayList<>();
        languageManager = new LanguageManager(this);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        try{
        TempSerialDeliveryTableAdapter.deleteDetail();
        Intent intent = new Intent("backSerialClick");
        intent.putExtra("isBack", "Y");
        intent.setPackage(getPackageName());
        sendBroadcast(intent);
        finish();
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
            tvActivityTittle.setText(R.string.Delivery_item_details);
            tvItemCode.setText(ItemCode);
            tvItemName.setText(ItemName);
            tvLiQty.setVisibility(View.GONE);
            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
            if (!sysHigherQty.equals("") && Integer.parseInt(sysHigherQty)>0) {
                totalQty = Integer.parseInt(sysHigherQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom));


                tvLiUom.setVisibility(View.VISIBLE);

                tvLiUom.setText(sysHigherUomName + " - " + sysHigherQty);

                if (sysHigherUom.equals(uomId)) {

                    tvLiUom.setText(sysHigherUomName + " - " + sysHigherQty);
                } else {

                    tvLiUom.setText(sysHigherUomName + " - " + sysHigherQty + " " + "(" + " 1 " + sysHigherUomName + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + sysHigherQty + " " + sysHigherUomName + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            } else {
                tvLiUom.setVisibility(View.GONE);
            }
            if (!sysLowerQty.equals("") && Integer.parseInt(sysLowerQty)>0) {
                totalQtyLower = Integer.parseInt(sysLowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom));


                tvLowerUom.setVisibility(View.VISIBLE);

                tvLowerUom.setText(sysLowerUomName+ " - " + sysLowerQty);

//            if (sysLuomId.equals(uomId)) {
//
//                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " +lowerQty);
//            } else {

                tvLowerUom.setText(sysLowerUomName + " - " + sysLowerQty + " " + "(" + " 1 " + sysLowerUomName + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + sysLowerQty + " " + sysLowerUomName + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


//            }

            }
            else {
                tvLowerUom.setVisibility(View.GONE);
            }


        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void setSpinnerOrders() {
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
                if (languageManager.getLang().equals("en"))
                data.setName(location.get(i).getReason());
                else
                data.setName(location.get(i).getArabicReason());
                spReasonList.add(data);
            }

          //  spReasonAdapter = new SpinnerAdapter(this, spReasonList);
            spReasonAdapter = new SpinnerAdapter(SerialDispatchActivity.this, spReasonList);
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

        for (int i = 0; i < spinner.getCount(); i++) {
            //if (spinner.getItemAtPosition(i).toString().equalsIgnoreCase(myString)){
            if (spReasonList.get(i).getId().equals(myString)) {
                return i;
            }
        }
        return 0;

    }


    private void checkedCount() {
//        try {
//            ArrayList<SerialBatchDataModel> list = new ArrayList<>();
//            for (int i = 0; i < serial_batch_List.size(); i++) {
//                SerialBatchDataModel model1 = serial_batch_List.get(i);
//                if (model1.getChecked().equals("Y")) {
//                    list.add(model1);
//                }
//            }
//
//            int Count = (list.size());
//
//        if (Count == serial_batch_List.size()) {
//                Checked = "Y";
//                ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
//
//        } else {
//                Checked = "N";
//                ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
//        }

        int check= TempSerialDeliveryTableAdapter.getCountNew(itemId,transType);
        if(check==0){
            Checked = "Y";
            ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
        }
        else {
            Checked = "N";
            ivSelected.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
        }

        if (getStatus().equals("N")) {
            spReason.setEnabled(false);
            spReason.setAlpha(0.5f);
        } else {
            spReason.setEnabled(true);
            spReason.setAlpha(1.0f);
        }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }



    }


//    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
//        String[] returnArray = {"0", "0", "0", "0","0"};
//        if (Integer.parseInt(totalQty) != 0) {
//            int total = Integer.parseInt(totalQty);
//            for (int i = 0; i < uomList.size(); i++) {
//                if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
//                    returnArray[0] = uomList.get(i).getUomID();
//                    returnArray[3] = uomList.get(i).getUomName();
//                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
//                    returnArray[4] = uomList.get(i).getUpc();
//                    break;
//                } else {
//                    if (total == 0) {
////                        returnArray[0] = uomList.get(i).getUomID();
////                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
////                        returnArray[2] = "0";
//                        // break;
//                    }
//                }
//            }
//        }
//
//        return returnArray;
//    }
//
//    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
//        String[] returnArray = {"0", "0", "0", "0","0"};
//        if (Integer.parseInt(totalQty) != 0) {
//            int total = Integer.parseInt(totalQty);
//            for (int i = 0; i < uomList.size(); i++) {
//                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
//                    returnArray[0] = uomList.get(i).getUomID();
//                    returnArray[3] = uomList.get(i).getUomName();
//                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
//                    returnArray[4] = uomList.get(i).getUpc();
//                    break;
//                } else {
//                    if (total == 0) {
//
//                    }
//                }
//            }
//        }
//
//        return returnArray;
//    }
    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
    String[] returnArray = {"0", "0", "0", "0","0"};
    if (Integer.parseInt(totalQty) != 0) {
        int total = Integer.parseInt(totalQty);
        for (int i = 0; i < uomList.size(); i++) {
            if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                returnArray[0] = uomList.get(i).getUomID();
                returnArray[3] = uomList.get(i).getUomName();
                returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                returnArray[4] = uomList.get(i).getUpc();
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
        String[] returnArray = {"0", "0", "0", "0","0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[4] = uomList.get(i).getUpc();
                    break;
                } else {
                    if (total == 0) {

                    }
                }
            }
        }

        return returnArray;
    }
    public void updateTotal() {


//        ArrayList<SerialBatchDataModel> list = new ArrayList<>();
//        for (int i = 0; i < serial_batch_List.size(); i++) {
//            SerialBatchDataModel model1 = serial_batch_List.get(i);
//            if (model1.getChecked().equals("Y")) {
//                list.add(model1);
//            }
//        }
//        Integer totalAdj = serial_batch_List.size() - list.size();
try{
        int adj= TempSerialDeliveryTableAdapter.getCountNew(itemId,transType);
        Integer totalFinal = (totalQty+totalQtyLower)-adj;
        Integer totalAdj = adj;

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
            //hloweruomqty = ((hloweruomqty));
            LowerUOMnameid = (returnArrayL[0]);
            LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);

            String[] returnArrayLAdj = getLQtyDistribution(uomList, String.valueOf(totalAdj));
            hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
            //hloweruomqty = ((hloweruomqty));
            LowerUOMnameidAdj = (returnArrayLAdj[0]);
            LowerUOMnameAdj = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
        }else {
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, hUom));


            ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
            uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(itemId, lUom));

            uomList.addAll(uomList1);

            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalFinal));
            higheruomqty = Integer.parseInt(returnArrayH[1]);
            HigherUOMnameid = (returnArrayH[0]);
            HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
            hloweruomqty = Integer.parseInt(returnArrayL[1]);
            LowerUOMnameid = (returnArrayL[0]);
            LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);


            String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
            higheruomqtyAdj = Integer.parseInt(returnArrayHAdj[1]);
            HigherUOMnameidAdj = (returnArrayHAdj[0]);
            HigherUOMnameAdj = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);

            String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
            hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
            LowerUOMnameidAdj = (returnArrayLAdj[0]);
            LowerUOMnameAdj = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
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
} catch (Exception ex) {
    ex.printStackTrace();
    StackTraceElement element = ex.getStackTrace()[0];
    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
    String fullMessage = String.valueOf(ex) + "\n" + location;
    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
}
    }
//    public void updateTotal2() {
////        try {
//            ArrayList<SerialBatchDataModel> list = new ArrayList<>();
//            for (int i = 0; i < serial_batch_List.size(); i++) {
//                SerialBatchDataModel model1 = serial_batch_List.get(i);
//                if (model1.getChecked().equals("Y")) {
//                    list.add(model1);
//                }
//            }
//            Integer totalAdj = serial_batch_List.size() - list.size();
//
//
//            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));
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
//            tvPcCount.setVisibility(View.GONE);
//            String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
//            higheruomqtyAdj = Integer.parseInt(returnArrayHAdj[1]);
//            HigherUOMnameAdj = returnArrayHAdj[3];
//            HigherUOMnameidAdj = returnArrayHAdj[0];
//
//            String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
//            hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
//            LowerUOMnameAdj = returnArrayLAdj[3];
//            LowerUOMnameidAdj = returnArrayLAdj[0];
//
//    }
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
        // Count occurrences of "Y" in serial_batch_List
//        for (int i = 0; i < serial_batch_List.size(); i++) {
//            if ("Y".equals(serial_batch_List.get(i).getChecked())) {
//                totalQty++; // Increment count for "Y"
//            }
//        }
        int count= DeliverySerialTableAdapter.getCount(itemId,dspId,transType);
        int countnew=TempSerialDeliveryTableAdapter.getCountNew(itemId,transType);
        totalQty=count-countnew;

        if (uomUPCH > 0 && totalQty % uomUPCH == 0) {
            return true;
        }
        else {
            if (sysLowerQty.equals("0")) {
                return false;
            } else {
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



    private void lisners() {
        try{
        rl_Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TempSerialDeliveryTableAdapter.deleteDetail();
                Intent intent = new Intent("backSerialClick");
                intent.putExtra("isBack", "Y");
                intent.setPackage(getPackageName());
                sendBroadcast(intent);
                finish();
            }
        });
        btn_Done.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new Handler().postDelayed(() -> {
                int liQty = 0;
                int adjQty = 0;
                String hPrice="0",lPrice="0";

//                try {
                    if(getTotalBatchQty()) {

                        if (getStatus().equals("Y")) {
                            if (spReasonList.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                            } else {

                                serial_batch_List.clear();
                                serial_batch_List = TempSerialDeliveryTableAdapter.getAllBatchData(itemId,transType);

                                liQty = 0;
                                adjQty = 1;
                                Checked = "Y";
                                DeliverySerialTableAdapter.UpdateCheckedStatus(itemId, dspId, Checked,transType);

                                for (int i = 0; i < serial_batch_List.size(); i++) {
                                    DeliverySerialTableAdapter.update_Total_qty_serial(serial_batch_List.get(i).getBatchCode(), dspId, String.valueOf(adjQty), String.valueOf(liQty), serial_batch_List.get(i).getDspSerialId(), serial_batch_List.get(i).getChecked(),transType);
                                }
                                if(sysLowerUom.equals(HigherUOMnameid)){
                                    hPrice=lowerPrice;
                                    lPrice="0.00";
                                }
                                else {
                                    hPrice=higherPrice;
                                    lPrice=lowerPrice;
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
                                intent.putExtra("PrdId", itemId);
                                intent.putExtra("DelHUomName", HigherUOMname);
                                intent.putExtra("DelLUomName", LowerUOMname);
                                intent.putExtra("higherPrice", hPrice);
                                intent.putExtra("lowerPrice", lPrice);
                                intent.putExtra("", LowerUOMname);
                                intent.putExtra("reasonId", spReasonList.get(spReason.getSelectedItemPosition()).getId());
                                setResult(RESULT_OK, intent);
                                finish();

                            }
                        } else {

                            serial_batch_List.clear();
                            serial_batch_List = TempSerialDeliveryTableAdapter.getAllBatchData(itemId,transType);

                            liQty = 0;
                            adjQty = 1;
                            Checked = "Y";
                            DeliverySerialTableAdapter.UpdateCheckedStatus(itemId, dspId, Checked,transType);
                            for (int i = 0; i < serial_batch_List.size(); i++) {
                                DeliverySerialTableAdapter.update_Total_qty_serial(serial_batch_List.get(i).getBatchCode(), dspId, String.valueOf(adjQty), String.valueOf(liQty), serial_batch_List.get(i).getDspSerialId(), serial_batch_List.get(i).getChecked(),transType);
                            }
                            if(sysLowerUom.equals(HigherUOMnameid)){
                                hPrice=lowerPrice;
                                lPrice="0.00";
                            }
                            else {
                                hPrice=higherPrice;
                                lPrice=lowerPrice;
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
                            intent.putExtra("PrdId", itemId);
                            intent.putExtra("DelHUomName", HigherUOMname);
                            intent.putExtra("DelLUomName", LowerUOMname);
                            intent.putExtra("reasonId", spReasonList.get(spReason.getSelectedItemPosition()).getId());
                            intent.putExtra("higherPrice", hPrice);
                            intent.putExtra("lowerPrice", lPrice);
                            setResult(RESULT_OK, intent);
                            finish();
                            // showAlertDialog("", getString(R.string.serial_not_checked), getString(R.string.ok),"", "Confirm", null);
                        }
                    }
                    else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.total_serial_entered_alert),
                                getResources().getString(R.string.ok), "", "", null);
                    }
//                }
//                catch (Exception e){
//                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//                }
                }, 500); // Optional delay

            }

        });

        iv_un_checked.setOnClickListener(new View.OnClickListener() {
            @TargetApi(Build.VERSION_CODES.N)
            @Override
            public void onClick(View v) {
                try {
                    if (Checked.equals("N")) {
                        new Handler().postDelayed(() -> {

                            Checked = "Y";
                        iv_un_checked.setImageDrawable(getDrawable(R.drawable.checked));

                        ArrayList<BatchArrayList> model1 = DeliverySerialTableAdapter.getAllBatchDataNewUnchecked(itemId, dspId,transType);
                        TempSerialDeliveryTableAdapter.insertAllBatchDataUpdated(model1,Checked,transType);

                        getRequestHeaderDataPagination(1,"normal");
                            checkedCount();
                            updateTotal();

                        }, 500); // Optional delay

                    }
                    else {
                        new Handler().postDelayed(() -> {

                        Checked = "N";
                        iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));

                        ArrayList<BatchArrayList> model1 = DeliverySerialTableAdapter.getAllBatchDataNewUnchecked(itemId, dspId,transType);
                        TempSerialDeliveryTableAdapter.insertAllBatchDataUpdated(model1,Checked,transType);

                        getRequestHeaderDataPagination(1,"normal");
                            checkedCount();
                            updateTotal();

                        }, 500); // Optional delay

                    }
                }
                catch (Exception e){
                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void getRequestHeaderDataPagination(int count,String type) {
    try{
        if (type.equals("normal")) {
            serial_batch_List.clear();
        }
        ArrayList<BatchArrayList> model = DeliverySerialTableAdapter.getAllBatchDataPagination(itemId, dspId,count,transType);

        for (int i = 0; i < model.size(); i++) {
            SerialBatchDataModel data = new SerialBatchDataModel();
            data.setBatchCode(model.get(i).getBatch_Code());
            data.setChecked(model.get(i).getChecked());
            data.setLiQty(model.get(i).getLiQty());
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

    private void getRequestHeaderData() {
        try {
            ArrayList<SerialBatchDataModel> list = DeliverySerialTableAdapter.getAllSerialData(itemId, dspId);
            for (int i = 0; i < list.size(); i++) {
                SerialBatchDataModel model = new SerialBatchDataModel();
                model.setBatchCode(list.get(i).getBatchCode());
                model.setBatchDate(list.get(i).getBatchDate());
                model.setChecked(list.get(i).getChecked());
                model.setDspSerialId(list.get(i).getDspSerialId());
                serial_batch_List.add(model);
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

        serial_batch_Adapter.notifyDataSetChanged();
        if (getStatus().equals("N")) {
            spReason.setEnabled(false);
            spReason.setAlpha(0.5f);
        } else {
            spReason.setEnabled(true);
            spReason.setAlpha(1.0f);
        }
        if(Checked.equals("N")) {
            iv_un_checked.setImageDrawable(getDrawable(R.drawable.checked));
        }
    }
    private String getStatus() {
        // if qty is adjusted status should be 'D', if no qty is altered status should be 'LD'
        String flag = "N";
        int tempcount;
        try {
//            for (int i = 0; i < serial_batch_List.size(); i++) {
//                if (serial_batch_List.get(i).getChecked().equals("N")) {
//                    flag = "Y";
//                    break;
//                }
//            }
            tempcount=TempSerialDeliveryTableAdapter.getCountNew(itemId,transType);
            if (tempcount>0)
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

//        rvSerialBatch = findViewById(R.id.rv_items_serial_delivery_details);
//        setCustomerLayoutManager();
//        serial_batch_Adapter = new SerialBatchDispatchAdapter( this, serial_batch_List,status,isPage);
//        rvSerialBatch.setAdapter(serial_batch_Adapter);


       try{
           rvSerialBatch = findViewById(R.id.rv_items_serial_delivery_details);

        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvSerialBatch.setLayoutManager(layoutManager);
        serial_batch_Adapter = new SerialBatchDispatchAdapter( this, serial_batch_List,status,isPage);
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
        try {
            if (val == -1) {
                serial_batch_List.get(pos).setChecked("N");
                TempSerialDeliveryTableAdapter.insertAllBatchDataDelivery(itemId,serial_batch_List.get(pos).getBatchCode(),serial_batch_List.get(pos).getDspSerialId(),"0","1","N",dspId,transType);

            } else {
                serial_batch_List.get(pos).setChecked("Y");
                TempSerialDeliveryTableAdapter.deleteDetaildata(serial_batch_List.get(pos).getItemId(),serial_batch_List.get(pos).getBatchCode(),serial_batch_List.get(pos).getDspSerialId(),transType);
            }
            serial_batch_Adapter.notifyItemChanged(pos);
            if (getStatus().equals("N")) {
                spReason.setEnabled(false);
                spReason.setAlpha(0.5f);
            } else {
                spReason.setEnabled(true);
                spReason.setAlpha(1.0f);
            }
            checkedCount();
            updateTotal();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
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
}
