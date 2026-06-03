package com.product.sfa.actionhistory.loadin.batch;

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
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.ReasonFragment;
import com.product.sfa.inventory.loadin.batch.ReasonListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;
import java.util.Locale;

public class LoadinBatchAHActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners, ReasonListener {

    View inventView;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private LoadInBatchAHAdapter loadInBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc,tvBatch,tvItemLabel,tvLiQty,tvAdjQty,tvFinQty;
    LinearLayout llPromotionType;
    String ItemCode,ItemName,Type,Location,ItemId,ItemDesc,VanToVanFlag,batchId,spec,lih_id;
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
    double totalQtyDecimal = 0,totalQtyLowerDecimal=0;
    RecyclerView rvItems;
    String reasonId;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            LoadInBatchTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_loadin_batch_ah);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            getItemDataBatch();
            if ("Y".equals(weighingItem)) {
                updateTotalDecimal();
            } else {
                updateTotal();
            }
            listner();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            Type = getIntent().getStringExtra("Type");
            Location = getIntent().getStringExtra("Location");
            ItemId = getIntent().getStringExtra("ItemId");
            Index = (getIntent().getStringExtra("Index"));
            dspId = (getIntent().getStringExtra("dspId"));
            batchId = (getIntent().getStringExtra("batchId"));
            weighingItem = (getIntent().getStringExtra("weighingItem"));
//            status = (getIntent().getStringExtra("status"));
            VanToVanFlag = (getIntent().getStringExtra("VanToVanFlag"));
            lineNumber = (getIntent().getStringExtra("lineNumber"));
            reqUom = (getIntent().getStringExtra("reqUom"));
            reqQty = (getIntent().getStringExtra("reqQty"));
            ItemDesc = (getIntent().getStringExtra("ItemDesc"));
            reasonId = (getIntent().getStringExtra("reasonId"));
            reqLowerUom = (getIntent().getStringExtra("reqLowerUom"));
            reqLowerQty = (getIntent().getStringExtra("reqLowerQty"));
            spec = (getIntent().getStringExtra("spec"));
            lih_id = (getIntent().getStringExtra("lih_id"));

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }

    }

    private void cast() {
        try {
            inventView = findViewById(R.id.abl_customer_selection);
            rl1 = inventView.findViewById(R.id.rl_title);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            tvNodata = findViewById(R.id.tv_nodata);
            tvTotal = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvHUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvLUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvLUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
            btDone = findViewById(R.id.btn_done_loadin_batch);
            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
            tvItemDesc = findViewById(R.id.tv_item_desc_load_in_details_adapter);
            tvType = findViewById(R.id.tv_trans_load_in_details_adapter);
            llPromotionType = findViewById(R.id.li_promotion_type);
            tvLocation = findViewById(R.id.tv_trans_type_load_in_details_adapter);
            tvHUomName = findViewById(R.id.tv_higher_uom_name_batch);
            tvLowerUomName = findViewById(R.id.tv_lower_uom_name_batch);
            tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_batch);
            tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_batch);
            tvBatch = findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            rlReason = findViewById(R.id.rl_reason);
            ivReason = findViewById(R.id.iv_reason);
            tvItemLabel = findViewById(R.id.tv_item);
            tvLiQty = findViewById(R.id.sys_qty);
            tvAdjQty = findViewById(R.id.adj_qty);
            tvFinQty = findViewById(R.id.fin_qty);
            languageManager = new LanguageManager(this);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert)
                    , String.valueOf(e), getResources().getString(R.string.ok)
                    , "", "","");
        }


    }

    private void initValuesToViews(){
        try {
            tvTitle.setText(R.string.AH_Load_In_Detail);
            tvItemName.setText(ItemName);
            tvItemCode.setText(ItemCode);

            tvBatch.setVisibility(View.VISIBLE);
            tvBatch.setBackground(getResources().getDrawable(R.drawable.batch_bg));
            tvBatch.setTextColor(getResources().getColor(R.color.white));
            tvBatch.setText(R.string.batch);
            tvItemLabel.setText(getResources().getString(R.string.Batch_No_Exp));

            if (Type.equals("0")) {
                llPromotionType.setVisibility(View.GONE);
            } else {
                llPromotionType.setVisibility(View.VISIBLE);
            }
            tvLocation.setText(Location);

                String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
             //   int qty = Integer.parseInt(reqQty);
            if (weighingItem.equals("Y")){

                totalQtyDecimal = Double.parseDouble(reqQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));


                if (Double.parseDouble(reqQty) > 0) {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);

                    if (reqUom.equals(uomId)) {

                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
                    } else {

                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
                        tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.valueOf(totalQtyDecimal) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                    }
                }

                totalQtyLowerDecimal = Double.parseDouble(reqLowerQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom));

                if (Double.parseDouble(reqLowerQty) > 0) {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);

                    if (reqUom.equals(uomId)) {

                        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
                    } else {

                        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
                        tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + String.valueOf(totalQtyLowerDecimal) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                    }
                }

            }
            else
            {
                totalQty = Integer.parseInt(reqQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));


                if (Integer.parseInt(reqQty) > 0) {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);

                    if (reqUom.equals(uomId)) {

                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
                    } else {

                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
                        tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                    }
                }

                totalQtyLower = Integer.parseInt(reqLowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom));

                if (Integer.parseInt(reqLowerQty) > 0) {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);

                    if (reqUom.equals(uomId)) {

                        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
                    } else {

                        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
                        tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                    }
                }
            }

            if (reasonId.equals("0")) {
                ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
            } else {
                ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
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

            rlReason.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (Integer.parseInt(reasonId) > 0) {
                        ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
                        reasonId = "0";

                        initItemsRecylerView();
                    } else {
                        ReasonFragment reasonDialogFragment = new ReasonFragment();
                        Bundle bundle = new Bundle();
                        reasonDialogFragment.setArguments(bundle);
                        reasonDialogFragment.show(getSupportFragmentManager(), "showImage");
                    }
                }
            });

            btDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }

            });
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert)
                    , String.valueOf(e), getResources().getString(R.string.ok)
                    , "", "","");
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
            if (!(batch_list.get(i).getLiQty().equals("0") || batch_list.get(i).getLiQty().equals("0.000"))) {
                return true;
            }
        }
        return false;
    }
    private void getItemDataBatch() {
        try{
            ArrayList<BatchArrayList> model = LoadInBatchTableAdapter.getAllBatchData(ItemId,lih_id);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchUomId(model.get(i).getBatch_Uom());
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
                data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                data.setSysQty(model.get(i).getSysQty());
                data.setAdjQty(model.get(i).getAdjQty());
                data.setLiQty(model.get(i).getLiQty());
                data.setDspSerialId(model.get(i).getDspSerialId());
                data.setDspDetailId(model.get(i).getDspDetailId());
                batch_list.add(data); //saving data into arraylist

            }
            loadInBatchAdapter.notifyDataSetChanged(); //notify to the adapater
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void initItemsRecylerView() {
        try {
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            loadInBatchAdapter = new LoadInBatchAHAdapter(this, batch_list, weighingItem, status, VanToVanFlag, reasonId,spec);
            rvItems.setAdapter(loadInBatchAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert)
                    , String.valueOf(e), getResources().getString(R.string.ok)
                    , "", "","");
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
         int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
                picQty = total / uomUpc;
                picLowerQty = total % uomUpc;
                picQtyAdj = adjTotal / uomUpc;
                picLowerQtyAdj = adjTotal % uomUpc;
                higheruomqty = picQty;
                HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
                HigherUOMnameId = reqUom;

                hloweruomqty = picLowerQty;
                LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqLowerUom);
                LowerUOMnameId = reqLowerUom;
                Adjhigheruomqty = picQtyAdj;
                AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
                AdjHigherUOMnameId = reqUom;

                Adjhloweruomqty = picLowerQtyAdj;
                AdjLowerUOMname = LowerUOMname;
                AdjLowerUOMnameId = reqLowerUom;

            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            if(languageManager.getLang().equals("en"))
                tvHUom.setText(HigherUOMname + " : ");
            else
                tvHUom.setText(" : " + HigherUOMname);
            tvTotal.setText(String.valueOf(higheruomqty));


            if (hloweruomqty == 0) {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            } else {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
                if(languageManager.getLang().equals("en"))
                    tvLUom.setText(LowerUOMname + " : ");
                else
                    tvLUom.setText(" : " + LowerUOMname);
                tvLUomVal.setText(String.valueOf(hloweruomqty));
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert)
                    , String.valueOf(e), getResources().getString(R.string.ok)
                    , "", "","");
        }

//
    }

    @Override
//
    public void updateTotalDecimal() {

        try {

            double total = 0.0;
            double adjTotal = 0.0;

            double picQty = 0.0, picLowerQty = 0.0;
            double picQtyAdj = 0.0, picLowerQtyAdj = 0.0;

            for (int i = 0; i < batch_list.size(); i++) {

                // Convert LI Qty to decimal
                String liQtyStr = batch_list.get(i).getLiQty();
                double liQty = 0.0;
                if (liQtyStr != null && !liQtyStr.trim().isEmpty()) {
                    liQty = Double.parseDouble(liQtyStr);
                }
                total += liQty;

                // Convert Adj Qty to decimal
                String adjQtyStr = batch_list.get(i).getAdjQty();
                double adjQty = 0.0;
                if (adjQtyStr != null && !adjQtyStr.trim().isEmpty()) {
                    adjQty = Double.parseDouble(adjQtyStr);
                }
                adjTotal += adjQty;
            }

            tvTotal.setText(String.valueOf(total));

            // UPC decimal conversion
            double uomUpc = Double.parseDouble(
                    RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom)
            );

            picQty = total / uomUpc;
            picLowerQty = total % uomUpc;

            picQtyAdj = adjTotal / uomUpc;
            picLowerQtyAdj = adjTotal % uomUpc;

            higheruomqtyDb = picQty;
            HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
            HigherUOMnameId = reqUom;

            hloweruomqtyDb = picLowerQty;
            LowerUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqLowerUom);
            LowerUOMnameId = reqLowerUom;

            AdjhigheruomqtyDb = picQtyAdj;
            AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
            AdjHigherUOMnameId = reqUom;

            AdjhloweruomqtyDb = picLowerQtyAdj;
            AdjLowerUOMname = LowerUOMname;
            AdjLowerUOMnameId = reqLowerUom;

            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);

            if (languageManager.getLang().equals("en"))
                tvHUom.setText(HigherUOMname + " : ");
            else
                tvHUom.setText(" : " + HigherUOMname);

            tvTotal.setText(String.format(Locale.getDefault(), "%.2f", higheruomqtyDb));

            if (hloweruomqty == 0) {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            } else {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);

                if (languageManager.getLang().equals("en"))
                    tvLUom.setText(LowerUOMname + " : ");
                else
                    tvLUom.setText(" : " + LowerUOMname);

                tvLUomVal.setText(String.format(Locale.getDefault(), "%.2f", hloweruomqtyDb));
            }

        } catch (Exception e) {
            showAlertDialog(
                    getResources().getString(R.string.alert),
                    String.valueOf(e),
                    getResources().getString(R.string.ok),
                    "",
                    "",
                    ""
            );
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
            } else {
                ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
            }
            initItemsRecylerView();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert)
                    , String.valueOf(e), getResources().getString(R.string.ok)
                    , "", "","");
        }

    }
}
