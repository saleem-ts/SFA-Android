package com.product.sfa.lmd.Inventory.lmdloadout.good.Serial;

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
import android.widget.SpinnerAdapter;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.loadin.serial.serialListner;
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.LoadoutSerialTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustLoadOutTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class GoodReturnSerialActivity extends AppCompatActivity implements serialListner, CustomAlertDialog.OnAlertButtonClickListeners{
    RelativeLayout rl_Back, rl_reason_serial_batch;
    RecyclerView rvSerialBatch;
    TextView tvActivityTittle, tvItemCode, tvItemName, tvCategory, tvPcCount,tvReqHQTy,tvReqLQty,tvReqHUom,tvReqLUom,tvTotalHUom,tvTotalHQty,tvTotalLUom,tvTotalLQty,
            tvHUomName, tvHUomQty, tvLowerUomName, tvLuomQty;
    TextView tvUom;
    TextView tvItemDesc, tvType;
    View inventView;
    ImageView iv_un_checked;
    ImageView ivSelected,ivReason;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    String Index,Checked  = "N", ItemName, ItemCode, location, type, itemId,dspId,status,lineNumber,ItemDesc;
    Button btn_Done;
    private ArrayList<BatchArrayList> serial_batch_List = new ArrayList<BatchArrayList>();
    private BadReturnSerialAdapter serial_batch_Adapter;
    String HigherUOMname =" ",HigherUOMnameAdj =" ",sysHigherQty,sysLowerQty,sysHigherUom,sysLowerUom;
    String HigherUOMnameid =" ",HigherUOMnameidAdj =" ";
    String LowerUOMname =" ",LowerUOMnameAdj =" ";
    String LowerUOMnameid =" ",LowerUOMnameidAdj =" ",reasonId="";
    int higheruomqty,higheruomqtyAdj;
    int hloweruomqty,hloweruomqtyAdj;
    String[] batchCode = {"B123456","B657899"};
    String[] batchDate = {"12/12/2023","1/1/2023"};
    String[] checked = {"N","N"};
    int totalReqQty = 0;
    int totalQty = 0, totalQtyLower = 0;
    Spinner spReason;
    SpinnerAdapter spReasonAdapter;
    private ArrayList<SpinnerDataModel> spReasonList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        LoadoutSerialTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        TempSerialAdjustLoadOutTableAdapter.init(this);
        setContentView(R.layout.activity_bad_return_serial);
        TempSerialAdjustLoadOutTableAdapter.deleteDetail();
        getIntentValues();
        cast();
        ArrayList<BatchArrayList> model1 = LoadoutSerialTableAdapter.getAllBatchDataNewUncheckedData(itemId);
        TempSerialAdjustLoadOutTableAdapter.insertAllBatchDataUpdatedLoadout(model1);

        initValuesToViews();
        lisners();
        initItemsRecyclerView();
        setSpinnerOrders();
        rvSerialBatch.scrollToPosition(0);
        getItemDataPagination( 1,"normal");
//        getRequestHeaderData();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
//    @Override
//    protected void onResume() {
//        super.onResume();
//        checkedCount();
//        updateTotal();
////        filteredData();
//    }

    private String getStatus() {
        // if qty is adjusted status should be 'D', if no qty is altered status should be 'LD'
        String flag = "N";
        try {
            for (int i = 0; i < serial_batch_List.size(); i++) {
                if ("N".equals(serial_batch_List.get(i).getChecked())) {
                    flag = "Y";
                    break;
                }
            }
        }
        catch (Exception e){
            showAlertDialog("Alert7", String.valueOf(e), "OK", "", "","");
        }
        return flag;
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            location = getIntent().getStringExtra("location");
            type = getIntent().getStringExtra("type");
            itemId = getIntent().getStringExtra("itemId");
            Index = (getIntent().getStringExtra("Index"));
            sysHigherQty = (getIntent().getStringExtra("reqQty"));
            sysLowerQty = (getIntent().getStringExtra("reqLQty"));
            sysLowerUom = (getIntent().getStringExtra("reqLUom"));
            sysHigherUom = (getIntent().getStringExtra("reqUom"));
            dspId = (getIntent().getStringExtra("dspId"));
            status = (getIntent().getStringExtra("status"));
            lineNumber = (getIntent().getStringExtra("lineNumber"));
            ItemDesc = (getIntent().getStringExtra("ItemDesc"));
            reasonId = (getIntent().getStringExtra("reason"));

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
        sysHigherQty = savedInstanceState.getString("reqQty");
        sysLowerQty = savedInstanceState.getString("reqLQty");
        sysLowerUom = savedInstanceState.getString("reqLUom");
        sysHigherUom = savedInstanceState.getString("reqUom");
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
        outState.putString("location", location);
        outState.putString("type", type);
        outState.putString("itemId", itemId);
        outState.putString("Index", Index);
        outState.putString("reqQty", sysHigherQty);
        outState.putString("reqLQty", sysLowerQty);
        outState.putString("reqLUom", sysLowerUom);
        outState.putString("reqUom", sysHigherUom);
        outState.putString("dspId", dspId);
        outState.putString("status", status);
        outState.putString("lineNumber", lineNumber);
        outState.putString("ItemDesc", ItemDesc);
        outState.putString("reason", reasonId);
    }

    private void cast() {
        try {
            inventView = findViewById(R.id.abl_customer_selection);
            rl_Back = inventView.findViewById(R.id.rl_back);
            tvActivityTittle = inventView.findViewById(R.id.tv_activity_title);
            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
            tvCategory = findViewById(R.id.tv_trans_type_load_in_details_adapter);
            iv_un_checked = findViewById(R.id.iv_un_checked);
            btn_Done = findViewById(R.id.btn_done_loadin_batch);
            tvPcCount = findViewById(R.id.tv_total_load_qty_Uom_count);

            tvType = findViewById(R.id.tv_type);

            ivSelected = findViewById(R.id.iv_checked);
            tvItemDesc = findViewById(R.id.tv_item_desc_load_in_details_adapter);

            tvUom = findViewById(R.id.tv_total_load_qty_Uom);
            spReason = findViewById(R.id.sp_location);
            spReasonList = new ArrayList<>();
            rl_reason_serial_batch = findViewById(R.id.rl_reason_serial_batch);
            tvReqHQTy = findViewById(R.id.tvUOMval);
            tvReqHUom = findViewById(R.id.tvUom);
            tvReqLUom = findViewById(R.id.tvLUom);
            tvReqLQty = findViewById(R.id.tvLUOMval);
            tvTotalHUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvTotalHQty = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvTotalLUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvTotalLQty = findViewById(R.id.tv_total_load_qty_Uom_count1);
            tvHUomName = findViewById(R.id.tv_higher_uom_name_serial);
            tvLowerUomName = findViewById(R.id.tv_lower_uom_name_serial);
            tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_serial);
            tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_serial);
            rvSerialBatch = findViewById(R.id.rv_items);
        }
        catch (Exception e){
            showAlertDialog("Alert1", String.valueOf(e), getString(R.string.ok), "", "",null);

        }

    }

    private void initValuesToViews() {

        try {
            tvActivityTittle.setText("Item Details");
            tvItemCode.setText(ItemCode);
            tvItemName.setText(ItemName);
            tvItemDesc.setText(ItemDesc);
            tvCategory.setText(location);
            tvType.setText(type);
            rl_reason_serial_batch.setVisibility(View.GONE);
            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
            int value;
            if (sysHigherQty != null && !sysHigherQty.isEmpty()) {
                value = Integer.parseInt(sysHigherQty);
            } else {
                value = 0;
            }
//            int qty = Integer.parseInt(sysHigherQty);



            if (value > 0) {
                totalQty = value * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom));
                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);

                if (sysHigherUom.equals(uomId)) {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);
                } else {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);
                    tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + sysHigherQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            }

            int lvalue;
            if (sysLowerQty != null && !sysLowerQty.isEmpty()) {
                lvalue = Integer.parseInt(sysLowerQty);
            } else {
                lvalue = 0;
            }
            if (lvalue > 0) {
                totalQtyLower = Integer.parseInt(sysLowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom));

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);

                if (sysHigherUom.equals(uomId)) {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);
                } else {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);
                    tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + sysLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            }
            totalReqQty = value * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId,sysHigherUom)) +
                    lvalue * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom));

            tvReqHUom.setText(totalReqQty+" PCS");
//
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
    private void setSpinnerOrders() {
        try{
        spReasonList.clear();
//            ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("OCN");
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
        spReasonAdapter = new com.product.sfa.utils.spinner.SpinnerAdapter(this,spReasonList);
        spReason.setAdapter(spReasonAdapter);
        if (!(reasonId.equals("0"))) {
            spReason.setSelection(getIndex(spReason, reasonId));
        }
} catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
    private void lisners() {
        try{
        rl_Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        btn_Done.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

//                try {
                new Handler().postDelayed(() -> {
                    if(getTotalBatchQty()) {
                        int liQty = 0;
                        int adjQty = 0;

                        // if (getStatus().equals("Y") ) {  // || !(reasonId.equals("0"))
                        if (getStatus().equals("Y")) {
                            if (spReasonList.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                            } else {
                                serial_batch_List.clear();
                                serial_batch_List = TempSerialAdjustLoadOutTableAdapter.getAllBatchDataArr(itemId);

                                int i = 0;
                                Checked = "Y";
                                LoadoutSerialTableAdapter.UpdateCheckedStatus(itemId, dspId, Checked);
                                for (i = 0; i < serial_batch_List.size(); i++) {
                                    LoadoutSerialTableAdapter.update_Total_qty_serial(serial_batch_List.get(i).getBatch_Code(), itemId, "1", serial_batch_List.get(i).getLiQty(), "N");
                                }
//                                for (int i = 0; i < serial_batch_List.size(); i++) {
//
//                                    if ("Y".equals(serial_batch_List.get(i).getChecked())) {
//                                        liQty = 1;
//                                        adjQty = 0;
//                                    } else {
//                                        liQty = 0;
//                                        adjQty = 1;
//                                    }
//                                    LoadoutSerialTableAdapter.updateSerialforreturn(serial_batch_List.get(i).getChecked(), serial_batch_List.get(i).getBatch_Code(), HigherUOMnameid, liQty, String.valueOf(adjQty),serial_batch_List.get(i).getDspSerialId(),itemId);
//                                }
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
                                intent.putExtra("reasonId",spReasonList.get(spReason.getSelectedItemPosition()).getId());
                                //intent.putExtra("reasonId", reasonId);
                                setResult(RESULT_OK, intent);
                                finish();
                            }
                            //}
                            //else {
                            //    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_select_any_reason_for_not_loadin), getResources().getString(R.string.ok), "", "","");
                            //}


                        }
                        else{
                            serial_batch_List.clear();
                            serial_batch_List = TempSerialAdjustLoadOutTableAdapter.getAllBatchDataArr(itemId);

                            int i = 0;
                            Checked = "Y";
                            LoadoutSerialTableAdapter.UpdateCheckedStatus(itemId, dspId, Checked);
                            for (i = 0; i < serial_batch_List.size(); i++) {
                                LoadoutSerialTableAdapter.update_Total_qty_serial(serial_batch_List.get(i).getBatch_Code(), itemId, "1", serial_batch_List.get(i).getLiQty(), "N");
                            }
//                            for (int i = 0; i < serial_batch_List.size(); i++) {
//                                if ("Y".equals(serial_batch_List.get(i).getChecked())) {
//                                    liQty = 1;
//                                    adjQty = 0;
//                                } else {
//                                    liQty = 0;
//                                    adjQty=1;
//                                }
//                                LoadoutSerialTableAdapter.updateSerialforreturn(serial_batch_List.get(i).getChecked(), serial_batch_List.get(i).getBatch_Code(), HigherUOMnameid, liQty, String.valueOf(adjQty),serial_batch_List.get(i).getDspSerialId(),itemId);
//                            }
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
                            intent.putExtra("reasonId",spReasonList.get(spReason.getSelectedItemPosition()).getId());
                            //intent.putExtra("reasonId", reasonId);
                            setResult(RESULT_OK, intent);
                            finish();
                        }
                    } else {
                        showAlertDialog("Alert", "Total serial entered are not matching with the selling UOM, Try entering proper values",
                                "Ok", "", "", null);
                    }
    //
    //                }
    //                catch (Exception e){
    //                    showAlertDialog("Alert4", String.valueOf(e), getString(R.string.ok), "", "",null);
    //                }
                }, 500); // Optional delay
            }

        });

        iv_un_checked.setOnClickListener(new View.OnClickListener() {
            @TargetApi(Build.VERSION_CODES.N)
            @Override
            public void onClick(View v) {
                if (Checked.equals("N")) {
                    new Handler().postDelayed(() -> {
                        Checked = "Y";
                        iv_un_checked.setImageDrawable(getDrawable(R.drawable.checked));
                        TempSerialAdjustLoadOutTableAdapter.deleteDetail();
//                        ArrayList<BadReturnSerialDataModel> list = new ArrayList<>();
//                        for (int i = 0; i < serial_batch_List.size(); i++) {
//                            BatchArrayList model = serial_batch_List.get(i);
//                            model.setChecked("Y");
//                            //serial_batch_Adapter.notifyItemChanged(i);
//                            // adapter.updateList(item_list);
//                        }
                        serial_batch_List.forEach(model -> model.setChecked("Y"));
                        serial_batch_Adapter.notifyDataSetChanged();
                        checkedCount();
                        updateTotal();
                    }, 500); // Optional delay
                }
                else{
                    new Handler().postDelayed(() -> {
                        Checked = "N";

                        iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
                        ArrayList<BatchArrayList> model1 = LoadoutSerialTableAdapter.getAllBatchDataNewUnchecked(itemId);
//                        ArrayList<BadReturnSerialDataModel> list = new ArrayList<>();
//                        for (int i = 0; i < serial_batch_List.size(); i++) {
//                            BatchArrayList model = serial_batch_List.get(i);
//                            model.setChecked("N");
//                            //serial_batch_Adapter.notifyItemChanged(i);
//                            // adapter.updateList(item_list);
//                        }
//                        ArrayList<BatchArrayList> model1 = LoadoutSerialTableAdapter.getAllBatchData(itemId);
//                        TempSerialAdjustLoadOutTableAdapter.insertAllBatchDataUpdatedLoadoutAll(model1,Checked);
//                        getItemDataPagination( 1,"normal");
                        serial_batch_List.forEach(model -> model.setChecked("N"));
                        serial_batch_Adapter.notifyDataSetChanged();
                        checkedCount();
                        updateTotal();
                    }, 500); // Optional delay

                }}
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

                        getItemDataPagination( i, "scroll");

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

    private void checkedCount() {
        try{
        ArrayList<BatchArrayList> list = new ArrayList<>();
        for (int i = 0; i < serial_batch_List.size(); i++) {
            BatchArrayList model1 = serial_batch_List.get(i);
            if ("Y".equals(model1.getChecked())) {
                list.add(model1);
            }
        }

        int Count=(list.size());
//        if (Count>0){
//            spReason.setEnabled(true);
//            spReason.setAlpha(1f);
//        }
//        else {
//            spReason.setEnabled(false);
//            spReason.setAlpha(0.5f);
//        }
        if (Count==serial_batch_List.size()){
            Checked="Y";
            iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));

        }
        else {
            Checked="N";
            iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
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
            int adj= TempSerialAdjustLoadOutTableAdapter.getCount(itemId);
            Integer totalFinal = (totalQty+totalQtyLower)-adj;
            Integer totalAdj = adj;
            if(adj==0){
                Checked = "Y";
                iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));
            }
            else {
                Checked = "N";
                iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
            }

//            ArrayList<BatchArrayList> list = new ArrayList<>();
//            for (int i = 0; i < serial_batch_List.size(); i++) {
//                BatchArrayList model1 = serial_batch_List.get(i);
//                if ("Y".equals(model1.getChecked())) {
//                    list.add(model1);
//                }
//            }
//            int Count=(list.size());
//            if (Count>0){
//                spReason.setEnabled(true);
//                spReason.setAlpha(1f);
//            }
//            else {
//                spReason.setEnabled(false);
//                spReason.setAlpha(0.5f);
//            }
//            Integer totalAdj = serial_batch_List.size() - list.size();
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
            if (hloweruomqty > 0) {
                tvUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
            } else {
                tvUom.setText(HigherUOMname + ":" + higheruomqty);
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

//    private void getRequestHeaderData() {
////        for(int i = 0; i< batchCode.length; i++)
////        {
////            GoodReturnSerialDataModel model = new GoodReturnSerialDataModel();
////            model.setBatchCode(batchCode[i]);
////            model.setBatchDate(batchDate[i]);
////            model.setChecked(checked[i]);
////            serial_batch_List.add(model);
////        }
////        serial_batch_Adapter.notifyDataSetChanged();
//
//        ArrayList<SerialBatchDataModel> list = LoadoutSerialTableAdapter.getAllSerialDataReturn(itemId,dspId);
//        for (int i = 0; i < list.size(); i++) {
//            BatchArrayList model = new BadReturnSerialDataModel();
//            model.setBatchCode(list.get(i).getBatchCode());
//            model.setBatchDate(list.get(i).getBatchDate());
//            model.setChecked(list.get(i).getChecked());
//            model.setDspSerialId(list.get(i).getDspSerialId());
//            serial_batch_List.add(model);
//        }
//
//        serial_batch_Adapter.notifyDataSetChanged();
//        if (getStatus().equals("N")) {
//            spReason.setEnabled(false);
//            spReason.setAlpha(0.5f);
//        } else {
//            spReason.setEnabled(true);
//            spReason.setAlpha(1.0f);
//        }
//    }

    private void initItemsRecyclerView() {
        try{
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvSerialBatch.setLayoutManager(layoutManager);
        serial_batch_Adapter = new BadReturnSerialAdapter( this, serial_batch_List);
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
                TempSerialAdjustLoadOutTableAdapter.insertAllBatchDataSalesBad(itemId,serial_batch_List.get(pos).getBatch_Code(),serial_batch_List.get(pos).getDspSerialId(),"","N");
            } else {
                serial_batch_List.get(pos).setChecked("Y");
                TempSerialAdjustLoadOutTableAdapter.deleteDetaildataserial(serial_batch_List.get(pos).getItemId(),serial_batch_List.get(pos).getBatch_Code(),serial_batch_List.get(pos).getDspSerialId());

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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    public Boolean getTotalBatchQty() {
        int totalQty = 0;
        int uomUPCH;
        int uomUPCL;

        String Huom;
        if(sysHigherQty.equals("0")){
            Huom = "0";
        }else {
            Huom =  sysHigherUom;
        }
        uomUPCH = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, Huom));
        uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom));

        // Count occurrences of "Y" in serial_batch_List
        for (int i = 0; i < serial_batch_List.size(); i++) {
            if ("Y".equals(serial_batch_List.get(i).getChecked())) {
                totalQty++; // Increment count for "Y"
            }
        }

        if (uomUPCH > 0 && totalQty % uomUPCH == 0) {
            return true;
        } else {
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
    private void getItemDataPagination(int count,String type) {
        try {
        if (type.equals("normal")) {
            serial_batch_List.clear();
        }

        ArrayList<BatchArrayList> model = LoadoutSerialTableAdapter.getAllBatchDataPagination(itemId,count);
        for (int i = 0; i < model.size(); i++) {

            BatchArrayList data = new BatchArrayList();
            data.setBatch_Code(model.get(i).getBatch_Code());
            data.setBatch_Date(model.get(i).getBatch_Date());
            data.setBatchUomId(model.get(i).getBatch_Uom());
//            data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, model.get(i).getBatch_Uom()));
//            data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
            data.setSysQty(model.get(i).getSysQty());
            data.setAdjQty(model.get(i).getAdjQty());
            data.setLiQty(model.get(i).getLiQty());
            data.setDspSerialId(model.get(i).getDspSerialId());
            data.setDspDetailId(model.get(i).getDspDetailId());
            data.setChecked(model.get(i).getChecked());
//                if(model.get(i).getChecked().equals("N"))
//                {
//                    TempSerialAdjustLoadOutTableAdapter.insertAllBatchDataSales(itemId,model.get(i).getBatch_Code(),model.get(i).getDspSerialId(),"","N");
//                }
            data.setSpec(model.get(i).getSpec());
            TempSerialAdjustLoadOutTableAdapter.insertAllBatchDataSales(itemId,model.get(i).getBatch_Code(),model.get(i).getDspSerialId(),"",model.get(i).getChecked());

            serial_batch_List.add(data); //saving data into arraylist

        }
        serial_batch_Adapter.notifyDataSetChanged(); //notify to the adapater
        updateTotal();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }



    }
}