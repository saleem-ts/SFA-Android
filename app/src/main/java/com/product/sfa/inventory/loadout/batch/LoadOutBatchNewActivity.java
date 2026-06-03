package com.product.sfa.inventory.loadout.batch;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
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
import com.product.sfa.inventory.loadin.batch.ReasonFragment;
import com.product.sfa.inventory.loadin.batch.ReasonListener;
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

public class LoadOutBatchNewActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners, ReasonListener {

    View inventView;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty,tvHUomQtyNew,tvLUomQtyNew;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private LoadOutBatchNewAdapter loadInBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvHUom,tvLUom,tvLUomVal;
    LinearLayout llhuomval,llluomval,llhuom,llluom;;
    String ItemCode,ItemName,Type,Location,ItemId,ItemDesc,VanToVanFlag;
    String Index,status,reqQty,reqLowerUom,reqLowerQty;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem;
    String LowerUOMname =" ",LowerUOMnameId =" ",reqUom;
    int higheruomqty;
    int hloweruomqty;
    double higheruomqtyDb;
    double hloweruomqtyDb;
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,lineNumber,hUOM;
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ";
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    double AdjhigheruomqtyDb;
    double AdjhloweruomqtyDb,totalQtyD=0.0;
    int totalQty = 0,totalQtyLower=0;
    Spinner sp_Reason;
    RecyclerView rvItems;
    String reasonId;

    TextView tv_total_load_qty;
    String itemId,itemCode,itemName,vanStkTotal,vanStkHUom,vanStkHQty,vanStkLUom,vanStkLQty;
    String item;
    double totalQtyLowerDb=0.0,totalQtyDb=0.0;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{

            TempLoadOutBatchTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_load_out_batch_new);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            getItemData();
            if(weighingItem.equals("Y")){
                updateTotalDecimal();
            }else {
                updateTotal();
            }
            listner();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        try{

            if (getIntent().hasExtra("itemId")) {
                itemId = getIntent().getStringExtra("itemId");
                item = getIntent().getStringExtra("itemId");

                itemCode = getIntent().getStringExtra("itemCode");
                itemName = getIntent().getStringExtra("itemName");
                vanStkTotal = getIntent().getStringExtra("vanStkTotal");
                vanStkHUom = getIntent().getStringExtra("vanStkHUom");
                hUOM = getIntent().getStringExtra("vanStkHUom");
                vanStkHQty = getIntent().getStringExtra("vanStkHQty");
                Index = (getIntent().getStringExtra("index"));
                vanStkLUom = (getIntent().getStringExtra("vanStkLUom"));
                vanStkLQty = (getIntent().getStringExtra("vanStkLQty"));

                status = (getIntent().getStringExtra("status"));
                VanToVanFlag = (getIntent().getStringExtra("VanToVanFlag"));
                lineNumber = (getIntent().getStringExtra("lineNumber"));
                reqUom = (getIntent().getStringExtra("reqUom"));
                reqQty = (getIntent().getStringExtra("reqQty"));
                //  ItemDesc = (getIntent().getStringExtra("ItemDesc"));
                reasonId = (getIntent().getStringExtra("reasonId"));
                reqLowerUom = (getIntent().getStringExtra("reqLowerUom"));
                weighingItem = (getIntent().getStringExtra("weighingItem"));

            }
            else {
                throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void cast() {
        try {
            inventView = findViewById(R.id.abl_customer_selection);
            rl1 = inventView.findViewById(R.id.rl_title);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            tvNodata = findViewById(R.id.tv_nodata);
            tvTotal = findViewById(R.id.tvSelHQty);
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
            languageManager = new LanguageManager(this);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }


    }

    private void initValuesToViews(){
        try {
            String  isunload = LoginSharedPref.getRotIsunload();
            if (isunload.equals("Y")) {
                tv_total_load_qty.setText(getResources().getString(R.string.total_end_stock_Quantity));
            } else {
                tv_total_load_qty.setText(getResources().getString(R.string.total_Offload_Quantity)) ;
            }
            tvTitle.setText(getResources().getString(R.string.loadout_item_detail));
            tvItemName.setText(itemName);
            //  tvItemDesc.setText(ItemDesc);
            tvItemCode.setText(itemCode);
//            tvType.setText(Type);
//            if (Type.equals("0")) {
//                llPromotionType.setVisibility(View.GONE);
//            } else {
//                llPromotionType.setVisibility(View.VISIBLE);
//            }
//            tvLocation.setText(Location);
            if(weighingItem.equals("N")){
                String uomId = RouteItemsTableAdapter.getBaseUom(item);
                int qty = Integer.parseInt(vanStkHQty);
                totalQty = Integer.parseInt(vanStkHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom));


                if (Integer.parseInt(vanStkHQty) > 0) {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " - " + vanStkHQty);

                    if (vanStkHUom.equals(uomId)) {

//                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " - " + vanStkHQty);
                        tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom)+ " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        tvHUomQtyNew.setText(vanStkHQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                    } else {

                        tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom)+ " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        tvHUomQtyNew.setText(vanStkHQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                    }
                }else {
                    llhuomval.setVisibility(View.GONE);
                    llhuom.setVisibility(View.GONE);
                }

                totalQtyLower = Integer.parseInt(vanStkLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkLUom));

                if (Integer.parseInt(vanStkLQty) > 0) {

//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " - " + vanStkLQty);

//                if (vanStkLUom.equals(uomId)) {
//
//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " - " + vanStkLQty);
//                } else {

                    tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkLUom)+ " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                    tvLUomQtyNew.setText(vanStkLQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                    //  }
                }else {
                    llluomval.setVisibility(View.GONE);
                    llluom.setVisibility(View.GONE);
                }

            }else {
                String uomId = RouteItemsTableAdapter.getBaseUom(item);
                Double qty = Double.parseDouble(vanStkHQty);
                totalQtyDb = Double.parseDouble(vanStkHQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom));


                if (Double.parseDouble(vanStkHUom) > 0) {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " - " + vanStkHQty);

                    if (vanStkHUom.equals(uomId)) {

//                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " - " + vanStkHQty);
                        tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        tvHUomQtyNew.setText(vanStkHQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + String.valueOf(totalQtyDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                    } else {

                        tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        tvHUomQtyNew.setText(vanStkHQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkHUom) + " = " + String.valueOf(totalQtyDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                    }
                }

                totalQtyLowerDb = Double.parseDouble(vanStkLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkLUom));

                if (Double.parseDouble(vanStkLQty) > 0) {

//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " - " + vanStkLQty);

//                if (vanStkLUom.equals(uomId)) {
//
//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " - " + vanStkLQty);
//                } else {

                    tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkLUom)+ " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                    tvLUomQtyNew.setText(vanStkLQty + " " + ItemsUOMTableAdapter.getSingleUomName(vanStkLUom) + " = " + String.valueOf(totalQtyLowerDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                    //  }
                }else {
                    llluomval.setVisibility(View.GONE);
                    llluom.setVisibility(View.GONE);
                }
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

    }
    private void listner(){
        try {
            rl1.setOnClickListener(view -> {
                finish();
            });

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

//                    if (!(status.equals("LD") || status.equals("PL") || status.equals("ND") || VanToVanFlag.equals("TI"))) {
                    if (isDataChangeInAddNew()) {
                        int i=0;
                        for ( i = 0; i < batch_list.size(); i++) {
                            TempLoadOutBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), item, batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty());
                        }

                        String  isunload = LoginSharedPref.getRotIsunload();
                        if(weighingItem.equals("Y")){
                            if (i==batch_list.size()) {
                                Intent intent = new Intent();
                                if (isunload.equals("Y")) {
                                    intent.putExtra("endStkHUom", vanStkHUom);
                                    intent.putExtra("endStkHQty", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",higheruomqtyDb));
                                    intent.putExtra("endStkLUom", vanStkLUom);
                                    intent.putExtra("endStkLQty", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",hloweruomqtyDb));
                                    intent.putExtra("offloadHUom", "0");
                                    intent.putExtra("offloadHQty", "0");
                                    intent.putExtra("offloadLUom", "0");
                                    intent.putExtra("offloadLQty", "0");
                                } else {
                                    intent.putExtra("offloadHUom", vanStkHUom);
                                    intent.putExtra("offloadHQty", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",higheruomqtyDb));
                                    intent.putExtra("offloadLUom", vanStkLUom);
                                    intent.putExtra("offloadLQty", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",hloweruomqtyDb));
                                    intent.putExtra("endStkHUom", "0");
                                    intent.putExtra("endStkHQty", "0");
                                    intent.putExtra("endStkLUom", "0");
                                    intent.putExtra("endStkLQty", "0");
                                }
                                intent.putExtra("adjHUom", AdjHigherUOMnameId);
                                intent.putExtra("adjHQty", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",AdjhigheruomqtyDb));
                                intent.putExtra("adjLUom", AdjLowerUOMnameId);
                                intent.putExtra("adjLQty", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",AdjhloweruomqtyDb));
                                intent.putExtra("Index", Index);
                                // intent.putExtra("reasonId", reasonId);
                                setResult(RESULT_OK, intent);
                                finish();
                            }
                        }
                        else
                        {
                            if (i==batch_list.size()) {
                                Intent intent = new Intent();
                                if (isunload.equals("Y")) {
//                                    intent.putExtra("endStkHUom", vanStkHUom);
                                    intent.putExtra("endStkHUom", HigherUOMnameId);
                                    intent.putExtra("endStkHQty", String.valueOf(higheruomqty));
//                                    intent.putExtra("endStkLUom", vanStkLUom);
                                    intent.putExtra("endStkLUom", LowerUOMnameId);
                                    intent.putExtra("endStkLQty", String.valueOf(hloweruomqty));
                                    intent.putExtra("offloadHUom", "0");
                                    intent.putExtra("offloadHQty", "0");
                                    intent.putExtra("offloadLUom", "0");
                                    intent.putExtra("offloadLQty", "0");
                                } else {
//                                    intent.putExtra("offloadHUom", vanStkHUom);
                                    intent.putExtra("offloadHUom", HigherUOMnameId);
                                    intent.putExtra("offloadHQty", String.valueOf(higheruomqty));
//                                    intent.putExtra("offloadLUom", vanStkLUom);
                                    intent.putExtra("offloadLUom", LowerUOMnameId);
                                    intent.putExtra("offloadLQty", String.valueOf(hloweruomqty));
                                    intent.putExtra("endStkHUom", "0");
                                    intent.putExtra("endStkHQty", "0");
                                    intent.putExtra("endStkLUom", "0");
                                    intent.putExtra("endStkLQty", "0");
                                }
                                intent.putExtra("adjHUom", AdjHigherUOMnameId);
                                intent.putExtra("adjHQty", String.valueOf(Adjhigheruomqty));
                                intent.putExtra("adjLUom", AdjLowerUOMnameId);
                                intent.putExtra("adjLQty", String.valueOf(Adjhloweruomqty));
                                intent.putExtra("Index", Index);
                                // intent.putExtra("reasonId", reasonId);
                                setResult(RESULT_OK, intent);
                                finish();
                            }}
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_select_any_reason_for_not_loadin), getResources().getString(R.string.ok), "", "", "");
                    }

                    // }
//                    } else {
//                        showAlertDialog("Alert", "Total batches entered are not matching with the selling UOM, Try entering proper values",
//                                "Ok", "", "", null);
//                    }
                }

            });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }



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
        try {

            ArrayList<BatchArrayList> model = TempLoadOutBatchTableAdapter.getAllLoadoutBatchData(item);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setSpec(model.get(i).getSpec());
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, model.get(i).getBatch_Uom()));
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initItemsRecylerView() {
        try {
            rvItems = findViewById(R.id.rvbatch);
            setCustomerLayoutManager();
            loadInBatchAdapter = new LoadOutBatchNewAdapter(this, batch_list, weighingItem, status, VanToVanFlag, reasonId);
            rvItems.setAdapter(loadInBatchAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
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
//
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
            }
            tvTotal.setText(String.valueOf(total));
//            int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item, vanStkHUom));
//            picQty = total / uomUpc;
//            picLowerQty = total % uomUpc;
//            picQtyAdj = adjTotal / uomUpc;
//            picLowerQtyAdj = adjTotal % uomUpc;
//            higheruomqty = picQty;
//            HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(vanStkHUom);
//            HigherUOMnameId = vanStkHUom;
//
//            hloweruomqty = picLowerQty;
//            LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(vanStkLUom);
//            LowerUOMnameId = vanStkLUom;
//            Adjhigheruomqty = picQtyAdj;
//            AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(vanStkHUom);
//            AdjHigherUOMnameId = vanStkHUom;
//
//            Adjhloweruomqty = picLowerQtyAdj;
//            AdjLowerUOMname = LowerUOMname;
//            AdjLowerUOMnameId = vanStkLUom;
            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(item));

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




//            }
//
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            if(languageManager.getLang().equals("en"))
                tvHUom.setText(HigherUOMname);
            else
                tvHUom.setText(HigherUOMname);

                tvTotal.setText(String.valueOf(higheruomqty));
            if (higheruomqty==0){
                tvHUom.setVisibility(View.GONE);
                tvTotal.setVisibility(View.GONE);
            }
            else{
                tvHUom.setVisibility(View.VISIBLE);
                tvTotal.setVisibility(View.VISIBLE);
            }
//        }

            if (hloweruomqty == 0) {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            } else {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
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

    @Override
//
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
            }
            tvTotal.setText(String.valueOf(total));
//         int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
//                picQty = total / uomUpc;
//                picLowerQty = total % uomUpc;
//                picQtyAdj = adjTotal / uomUpc;
//                picLowerQtyAdj = adjTotal % uomUpc;

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(item));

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
//        tvHUomName.setText(HigherUOMname + " : ");
            //tvTotal.setText(String.valueOf(higheruomqtyDb));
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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