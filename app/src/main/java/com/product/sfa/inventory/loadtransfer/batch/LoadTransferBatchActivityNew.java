package com.product.sfa.inventory.loadtransfer.batch;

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
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.ReasonFragment;
import com.product.sfa.inventory.loadin.batch.ReasonListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;
import java.util.Locale;

public class LoadTransferBatchActivityNew extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners, ReasonListener {

    View inventView,batchInfo,detailFooter;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvBalvan,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvBalHuomQty,tvBalLuomQty,tvBalHuomname,tvBalLuomname,tvLuomQty;
    private ArrayList<LoadTransferBatchDataModel> batch_list = new ArrayList<>();
    private LoadTransferBatchAdapterNew loadTransferBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc;
    TextView tvHUomQtypcs,tvLUomQtypcs,tvadjhuom,tvadjluom;
    LinearLayout llhuomval,llluomval,llhuom,llluom,ll_right_qty;
    LinearLayout llPromotionType;
    String ItemCode,ItemName,ItemId;
    String curntUomH,curntUomL,curntUomHQty,curntUomLQty,currentTotal,offloadUomH,offloadUomL,offloadHQty,offloadLQty,sysHUomName,sysLUomName;
    String ExpVanStkUomH,ExpVanStkUomL,ExpVanStkHQty,ExpVanStkLQty,index,pos;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem;
    String LowerUOMname =" ",LowerUOMnameId =" ",reqUom;
    int higheruomqty;
    int hloweruomqty;
    double higheruomqtyDb;
    double hloweruomqtyDb;
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ";
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ";
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    double AdjhigheruomqtyDb;
    double AdjhloweruomqtyDb,totalQtyD=0.0;
    int totalQty = 0,totalQtyLower=0;
    double totalQtyLowerDb=0.0,totalQtyDb=0.0;

    double decTotalQty = 0.00,decTotalQtyLower=0.0;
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
            StockBatchTableAdapter.init(this);
            LoadTransferBatchTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_loadtransfer_batch_new);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            getItemData();
            if ("Y".equals(weighingItem))
                updateTotalDecimal();
            else
                updateTotal();
            listner();
//        }
//        catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
//        }
    }

    private void getIntentValues() {
        try{
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemId = getIntent().getStringExtra("ItemId");
            ItemName = getIntent().getStringExtra("ItemName");
            curntUomH = getIntent().getStringExtra("curntUomH");
            curntUomL = getIntent().getStringExtra("curntUomL");
            curntUomHQty = getIntent().getStringExtra("curntUomHQty");
            curntUomLQty = getIntent().getStringExtra("curntUomLQty");
            currentTotal = getIntent().getStringExtra("currentTotal");
            offloadUomH = getIntent().getStringExtra("offloadUomH");
            offloadUomL = getIntent().getStringExtra("offloadUomL");
            offloadHQty = getIntent().getStringExtra("offloadHQty");
            offloadLQty = getIntent().getStringExtra("offloadLQty");
            ExpVanStkUomH = getIntent().getStringExtra("ExpVanStkUomH");
            ExpVanStkUomL = getIntent().getStringExtra("ExpVanStkUomL");
            ExpVanStkHQty = getIntent().getStringExtra("ExpVanStkHQty");
            ExpVanStkLQty = getIntent().getStringExtra("ExpVanStkLQty");
            weighingItem = getIntent().getStringExtra("isWeighing");
            index = getIntent().getStringExtra("index");
            pos = getIntent().getStringExtra("pos");



        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void cast() {
//        try {
            inventView = findViewById(R.id.abl_customer_selection);
            rl1 = inventView.findViewById(R.id.rl_title);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            tvNodata = findViewById(R.id.tv_nodata);
            tvBalvan = findViewById(R.id.tv_bal_van_qty);


            tvItemDesc = findViewById(R.id.tv_item_desc_load_in_details_adapter);
            tvType = findViewById(R.id.tv_trans_load_in_details_adapter);
            llPromotionType = findViewById(R.id.li_promotion_type);
            tvLocation = findViewById(R.id.tv_trans_type_load_in_details_adapter);
            tvHUomName = findViewById(R.id.tv_higher_uom_name_batch);
            tvLowerUomName = findViewById(R.id.tv_lower_uom_name_batch);
//            tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_batch);
//            tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_batch);
            tvBalHuomQty = findViewById(R.id.tv_bal_van_qty_Uom_count);
            tvBalLuomQty = findViewById(R.id.tv_bal_van_qty_pcsc);
            tvBalHuomname = findViewById(R.id.tv_bal_van_qty_Uom);
            tvBalLuomname = findViewById(R.id.tv_bal_van_qty_pcs);
            batchInfo = findViewById(R.id.batch_selection);
            tvItemCode = batchInfo.findViewById(R.id.tv_product_code);
//            tv_batch = batchInfo.findViewById(R.id.tv_batch);
            tvItemName = batchInfo.findViewById(R.id.tv_product_name);
//            batchInfo = batchInfo.findViewById(R.id.tv_higher_uom_name_batch);
//            batchInfo = batchInfo.findViewById(R.id.tv_higher_uom_qty_name_batch);
//            batchInfo = batchInfo.findViewById(R.id.tv_lower_uom_name_batch);
//            batchInfo = batchInfo.findViewById(R.id.tv_lower_uom_qty_name_batch);
            detailFooter = findViewById(R.id.footerLayout);
            tvHUom = detailFooter.findViewById(R.id.tv_total_load_qty_Uom);
            tvLUom = detailFooter.findViewById(R.id.tv_total_load_qty_Uom1);
            tvLUomVal = detailFooter.findViewById(R.id.tv_total_load_qty_Uom_count1);
            tvTotal = detailFooter.findViewById(R.id.tv_total_load_qty_Uom_count);
            btDone = detailFooter.findViewById(R.id.btn_done_loadin_batch);


        tvHUomQtypcs = batchInfo.findViewById(R.id.huomqtyinpcs);
        tvLUomQtypcs = batchInfo.findViewById(R.id.luomqtyinpcs);
        tvHUomQty = batchInfo.findViewById(R.id.huomqty);
        tvLuomQty = batchInfo.findViewById(R.id.luomqty);
        llhuomval = batchInfo.findViewById(R.id.ll_huomval);
        llluomval = batchInfo.findViewById(R.id.ll_luomval);
        llhuom = batchInfo.findViewById(R.id.llhuom);
        llluom = batchInfo.findViewById(R.id.lluom);
        ll_right_qty = batchInfo.findViewById(R.id.ll_right_qty);

//            rlReason = findViewById(R.id.rl_reason);
//            ivReason = findViewById(R.id.iv_reason);
            languageManager=new LanguageManager(this);
//        }
//        catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
//        }


    }

    private void initValuesToViews(){
//        try {
        tvTitle.setText(getResources().getString(R.string.load_transfer_item_detail));
        tvItemName.setText(ItemName);
        tvItemCode.setText(ItemCode);

        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            if(weighingItem.equals("N")) {
                totalQty = Integer.parseInt(curntUomHQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomH));

                if (Integer.parseInt(curntUomHQty) > 0) {
                    if (curntUomH.equals(uomId)) {
                        tvHUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " - " + curntUomHQty);
                    } else {
                        tvHUomQtypcs.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomH) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                        tvHUomQty.setText(curntUomHQty + " " + ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                    }
                }

                totalQtyLower = Integer.parseInt(curntUomLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomL));

                if (Integer.parseInt(curntUomLQty) > 0) {

                    if (curntUomH.equals(uomId)) {

                        tvLUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " - " + curntUomLQty);
                    } else {
                        tvLUomQtypcs.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomL) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId)  );
                        tvLuomQty.setText(curntUomLQty + " " + ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                    }
                }
                else{
                    llluomval.setVisibility(View.GONE);
                    llluom.setVisibility(View.GONE);
                }
            }
            else {
                totalQtyDb = Double.parseDouble(curntUomHQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomH));
                llhuomval.setVisibility(View.GONE);
                llluomval.setVisibility(View.GONE);
                llluom.setVisibility(View.GONE);

                if (Double.parseDouble(curntUomHQty) > 0) {

                    if (curntUomH.equals(uomId)) {

                        tvHUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + curntUomHQty);
                    } else {

                        tvHUomQtypcs.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomH) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                        tvHUomQty.setText(curntUomHQty + " " + ItemsUOMTableAdapter.getSingleUomName(curntUomH) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                    }
                }

                totalQtyLowerDb = Double.parseDouble(curntUomLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomL));

                if (Double.parseDouble(curntUomLQty) > 0) {


                    if (curntUomH.equals(uomId)) {

                        tvLUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " - " + curntUomLQty);
                    } else {

                        tvLUomQtypcs.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, curntUomL) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId)  );
                        tvLuomQty.setText(curntUomLQty + " " + ItemsUOMTableAdapter.getSingleUomName(curntUomL) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                    }
                }
            }
        tvHUom.setVisibility(View.VISIBLE);
        tvTotal.setVisibility(View.VISIBLE);
        tvHUom.setText(HigherUOMname);

        tvTotal.setText(String.valueOf(curntUomHQty));

        if (curntUomLQty.equals(0)) {
            tvLUom.setVisibility(View.GONE);
            tvLUomVal.setVisibility(View.GONE);
        } else {
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
            tvLUom.setText(LowerUOMname);


            tvLUomVal.setText(String.valueOf(curntUomLQty));
        }

//        }
//        catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
//        }

    }
    private void listner(){
//        try {
        rl1.setOnClickListener(view -> {
            finish();
        });

//        rlReason.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (Integer.parseInt(reasonId) > 0) {
//                    ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
//                    reasonId = "0";
//
//                } else {
//                    ReasonFragment reasonDialogFragment = new ReasonFragment();
//                    Bundle bundle = new Bundle();
//                    reasonDialogFragment.setArguments(bundle);
//                    reasonDialogFragment.show(getSupportFragmentManager(), "showImage");
//                }
//            }
//        });

        btDone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                for (int i = 0; i < batch_list.size(); i++) {

                    LoadTransferBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_no(),ItemId ,batch_list.get(i).getAdj_qty(), batch_list.get(i).getVan_stk_qty());
                }
                if ("Y".equals(weighingItem)) {
                    Intent intent = new Intent();
                    intent.putExtra("Huom", HigherUOMnameId);
                    intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                    intent.putExtra("Luom", LowerUOMnameId);
                    intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                    intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                    intent.putExtra("AdjHuomVal", String.valueOf(AdjhigheruomqtyDb));
                    intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                    intent.putExtra("AdjLuomVal", String.valueOf(AdjhloweruomqtyDb));
                    intent.putExtra("Index", String.valueOf(index));
                    intent.putExtra("pos", String.valueOf(pos));
                    // intent.putExtra("reasonId", reasonId);
                    setResult(RESULT_OK, intent);
                    finish();
                }else {
                    Intent intent = new Intent();
                    intent.putExtra("Huom", HigherUOMnameId);
                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                    intent.putExtra("Luom", LowerUOMnameId);
                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                    intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                    intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
                    intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                    intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                    intent.putExtra("Index", String.valueOf(index));
                    intent.putExtra("pos", String.valueOf(pos));
                    // intent.putExtra("reasonId", reasonId);
                    setResult(RESULT_OK, intent);
                    finish();
                }
            }

        });
//        }
//        catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
//        }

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
            if (!(batch_list.get(i).getLi_qty().equals("0") || batch_list.get(i).getLi_qty().equals("0.000"))) {
                return true;
            }
        }
        return false;
    }

    private void getItemData() {
//        try {

        ArrayList<LoadTransferBatchDataModel> model = LoadTransferBatchTableAdapter.getAllBatchDataLoadnew(ItemId);
        for (int i = 0; i < model.size(); i++) {
            LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
            data.setBatch_no(model.get(i).getBatch_no());
            data.setBatch_date(model.get(i).getBatch_date());
            data.setBatch_uom(model.get(i).getBatch_uom());
            data.setItem_id(model.get(i).getItem_id());
            data.setAdj_qty(model.get(i).getAdj_qty());
            data.setBatchqty(model.get(i).getBatchqty());
            data.setVan_stk_qty(model.get(i).getVan_stk_qty());


            batch_list.add(data); //saving data into arraylist

        }
//        }
//        catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
//        }


    }

    private void initItemsRecylerView() {
//        try {
        rvItems = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        loadTransferBatchAdapter = new LoadTransferBatchAdapterNew(this, batch_list,weighingItem);
        rvItems.setAdapter(loadTransferBatchAdapter);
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

                    }
                }
            }
        }

        return returnArray;
    }

    public void updateTotal() {


        int total = 0;
        int adjTotal = 0;
        double decTotal = 0;
        double decAdjTotal = 0;
        int picQtyAdj = 0,picLowerAdj=0;


        for (int i = 0; i < batch_list.size(); i++) {
            if ("Y".equals(weighingItem)){
                decTotal = decTotal + Double.parseDouble(batch_list.get(i).getVan_stk_qty());
                decAdjTotal = decAdjTotal + Double.parseDouble(batch_list.get(i).getAdj_qty());}
            else{
                total = total + Integer.parseInt(batch_list.get(i).getVan_stk_qty());
                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdj_qty());
            }
            batch_list.get(i).getVan_stk_qty();
        }
        if ("Y".equals(weighingItem)){
            tvTotal.setText(String.valueOf(decTotal));
        }
        else{
            tvTotal.setText(String.valueOf(total));
        }
        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
       String uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
        if (ExpVanStkUomH.equals(uomId)) {
            higheruomqty = total;
            HigherUOMname = uomName;
            HigherUOMnameId = uomId;

            hloweruomqty = 0;
            LowerUOMname = "";
            LowerUOMnameId = "";

            Adjhigheruomqty = adjTotal;
            AdjHigherUOMname = uomName;
            AdjHigherUOMnameId = uomId;

            Adjhloweruomqty = 0;
            AdjLowerUOMname = "";
            AdjLowerUOMnameId = "";
        }else {
            Adjhigheruomqty = picQtyAdj;
            AdjHigherUOMname = sysHUomName;
            AdjHigherUOMnameId = ExpVanStkUomH;

            Adjhloweruomqty = picLowerAdj;
            AdjLowerUOMname = LowerUOMname;
            AdjLowerUOMnameId = ExpVanStkUomL;

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));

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

                tvHUom.setVisibility(View.VISIBLE);
                tvTotal.setVisibility(View.VISIBLE);
//                tvBalHuomname.setVisibility(View.VISIBLE);
//                tvBalHuomQty.setVisibility(View.VISIBLE);
                tvHUom.setText(AdjHigherUOMname);
                tvTotal.setText(String.valueOf(Adjhigheruomqty));
//                tvBalHuomname.setText(HigherUOMname + " : ");
//                tvBalHuomQty.setText(String.valueOf(higheruomqty));
//
//                   tvBalLuomname.setVisibility(View.VISIBLE);
//                   tvBalLuomQty.setVisibility(View.VISIBLE);
                    tvLUom.setVisibility(View.VISIBLE);
                    tvLUomVal.setVisibility(View.VISIBLE);
                    tvLUom.setText(AdjLowerUOMname);
                    tvLUomVal.setText(String.valueOf(Adjhloweruomqty));
//                    tvBalLuomname.setText(LowerUOMname + " : ");
//                    tvBalLuomQty.setText(String.valueOf(hloweruomqty));



    }

    @Override
    public void updateTotalDecimal() {
        try{
        double decTotal = 0;
        double decAdjTotal = 0;
        double picQtyAdjDb = 0,picLowerAdjDb=0;


        for (int i = 0; i < batch_list.size(); i++) {

                decTotal = decTotal + Double.parseDouble(batch_list.get(i).getVan_stk_qty());
                decAdjTotal = decAdjTotal + Double.parseDouble(batch_list.get(i).getAdj_qty());

            batch_list.get(i).getVan_stk_qty();
        }

        tvTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", decTotal));

        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
        String uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
        if (ExpVanStkUomH.equals(uomId)) {
            higheruomqtyDb = decTotal;
            HigherUOMname = uomName;
            HigherUOMnameId = uomId;

            hloweruomqtyDb = 0;
            LowerUOMname = "";
            LowerUOMnameId = "";

            AdjhigheruomqtyDb =  decAdjTotal;
            AdjHigherUOMname = uomName;
            AdjHigherUOMnameId = uomId;

            AdjhloweruomqtyDb = 0;
            AdjLowerUOMname = "";
            AdjLowerUOMnameId = "";
        }else {
            AdjhigheruomqtyDb = picQtyAdjDb;
            AdjHigherUOMname = sysHUomName;
            AdjHigherUOMnameId = ExpVanStkUomH;

            AdjhloweruomqtyDb = picLowerAdjDb;
            AdjLowerUOMname = LowerUOMname;
            AdjLowerUOMnameId = ExpVanStkUomL;

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemId));

            String[] returnArrayH = getQtyDistribution(uomList, String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", decTotal));
            higheruomqtyDb = Double.parseDouble(returnArrayH[1]);
            HigherUOMnameId = (returnArrayH[0]);
            HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
            hloweruomqtyDb = Double.parseDouble(returnArrayL[1]);
            LowerUOMnameId = (returnArrayL[0]);
            LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);


            String[] returnArrayHAdj = getQtyDistribution(uomList, (  String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", decAdjTotal)));
            AdjhigheruomqtyDb = Double.parseDouble(returnArrayHAdj[1]);
            AdjHigherUOMnameId = (returnArrayHAdj[0]);
            AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);

            String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
            AdjhloweruomqtyDb = Double.parseDouble(returnArrayLAdj[1]);
            AdjLowerUOMnameId = (returnArrayLAdj[0]);
            AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
        }

        tvHUom.setText(AdjHigherUOMname);
        tvTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", AdjhigheruomqtyDb));
//
//        tvBalHuomname.setText(HigherUOMname + " : ");
//        tvBalHuomQty.setText(String.valueOf(higheruomqtyDb));
//        tvBalHuomQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", higheruomqtyDb));
//
//        tvBalLuomname.setVisibility(View.VISIBLE);
//
//
        tvLUom.setText(AdjLowerUOMname);
        tvLUomVal.setText(String.valueOf(AdjhloweruomqtyDb));
//        tvBalLuomname.setText(LowerUOMname + " : ");
//        tvBalLuomQty.setText(String.valueOf(hloweruomqtyDb));
//
//        if (hloweruomqtyDb>0.0) {
//            tvBalLuomQty.setVisibility(View.VISIBLE);
//            tvBalLuomname.setVisibility(View.VISIBLE);
//        }
//        else{
//            tvBalLuomQty.setVisibility(View.GONE);
//            tvBalLuomname.setVisibility(View.GONE);
//        }
//        if (higheruomqtyDb>0){
//            tvBalHuomQty.setVisibility(View.VISIBLE);
//            tvBalHuomname.setVisibility(View.VISIBLE);}
//        else{
//            tvBalHuomQty.setVisibility(View.GONE);
//            tvBalHuomname.setVisibility(View.GONE);
//        }

        if (AdjhloweruomqtyDb>0.0) {
            tvLUomVal.setVisibility(View.VISIBLE);
            tvLUom.setVisibility(View.VISIBLE);
        }
        else{
            tvLUomVal.setVisibility(View.GONE);
            tvLUom.setVisibility(View.GONE);
        }
        if (AdjhigheruomqtyDb>0){
            tvTotal.setVisibility(View.VISIBLE);
            tvHUom.setVisibility(View.VISIBLE);}
        else{
            tvTotal.setVisibility(View.GONE);
            tvHUom.setVisibility(View.GONE);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }


    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Complete")) {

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

        } else {
            ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));

        }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }
}
