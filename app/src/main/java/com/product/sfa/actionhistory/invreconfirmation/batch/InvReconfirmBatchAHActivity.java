package com.product.sfa.actionhistory.invreconfirmation.batch;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvRTemporaryBatchTableAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.ReasonListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class InvReconfirmBatchAHActivity extends AppCompatActivity implements  CustomAlertDialog.OnAlertButtonClickListeners, ReasonListener {

        View inventView;
        RelativeLayout rl1,rlReason,rlAddBatch;
        ImageView ivReason;
        TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty,tvSysQtyHeading,tvAdjQtyHeading;
        private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
        private InvReconfirmBatchAHAdapter batchAdapter;
        Button btDone;
        String ItemID,ItemCode,ItemName,currHQty,currLQty,currHUom,currLUom,phyHQty,phyLQty,phyHUom,phyLUom,descHQty,descLQty,descHUom,descLUom,index,pos;
        TextView tvHUom,tvLUom,tvLUomVal,tvItemCode,tvItemName,tvItemDesc,tvType,tvLocation;
        LinearLayout llPromotionType,llQtySection;
        RecyclerView rvItems;

        String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,lineNumber;
        String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ";
        int Adjhigheruomqty;
        int Adjhloweruomqty ;
        String HigherUOMname =" ",HigherUOMnameId="",weighingItem;
        String LowerUOMname =" ",LowerUOMnameId =" ";
        int higheruomqty;
        int hloweruomqty;

        String spec,headerId,excess,uomId;

        int totalQty = 0,totalQtyLower=0;
        String PhyHuom="",PhyLuom="",PhyHQty="",PhyLQty="";
        String AdjHuom="",AdjLuom="",AdjHQty="",AdjLQty="";



        @Override
        protected void onCreate(Bundle savedInstanceState) {
            try {
                InvRTemporaryBatchTableAdapter.init(this);
                InvReconfirmBatchTableAdapter.init(this);
                LoadInBatchTableAdapter.init(this);
                StockBatchTableAdapter.init(this);
                ItemsUOMTableAdapter.init(this);
                RouteItemsTableAdapter.init(this);
                super.onCreate(savedInstanceState);
                setContentView(R.layout.activity_inv_reconfirm_batch_ah);
                getIntentValues();
                cast();
                initValuesToViews();
                initItemsRecylerView();
                listner();
            }
            catch (Exception e){
                showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
            }
        }
    @Override
    protected void onResume() {
        super.onResume();
        try {
            getItemData();
            if (weighingItem.equals("Y"))
                updateTotalDecimal();
            else
                updateTotal();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
    }

        private void getIntentValues() {
            if (getIntent().hasExtra("ItemCode")) {
                ItemID = getIntent().getStringExtra("ItemID");
                ItemCode = getIntent().getStringExtra("ItemCode");
                ItemName = getIntent().getStringExtra("ItemName");
                currHQty = getIntent().getStringExtra("currHQty");
                currLQty = getIntent().getStringExtra("currLQty");
                currHUom = getIntent().getStringExtra("currHUom");
                currLUom = (getIntent().getStringExtra("currLUom"));
                phyHQty = (getIntent().getStringExtra("phyHQty"));
                phyLQty = (getIntent().getStringExtra("phyLQty"));
                phyHUom = (getIntent().getStringExtra("phyHUom"));
                phyLUom = (getIntent().getStringExtra("phyLUom"));
                descHQty = (getIntent().getStringExtra("descHQty"));
                descLQty = (getIntent().getStringExtra("descLQty"));
                descHUom = (getIntent().getStringExtra("descHUom"));
                descLUom = (getIntent().getStringExtra("descLUom"));
                index = (getIntent().getStringExtra("index"));
                pos = (getIntent().getStringExtra("pos"));
                spec = (getIntent().getStringExtra("spec"));
                headerId = (getIntent().getStringExtra("headerId"));
                weighingItem = (getIntent().getStringExtra("weighingItem"));

            }
            else {
                throw new RuntimeException("No ItemCode has been send via intent");
            }

        }

        @Override
        public void onBackPressed() {
            finish();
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
                llQtySection = findViewById(R.id.ll_qty_section);
                //sp_Reason = findViewById(R.id.sp_Reason);
                rlReason = findViewById(R.id.rl_reason);
                ivReason = findViewById(R.id.iv_reason);
                rlAddBatch = findViewById(R.id.rl_add_batch);
                tvSysQtyHeading = findViewById(R.id.sys_qty);
                tvAdjQtyHeading = findViewById(R.id.fin_qty);
            }
            catch (Exception e){
                showAlertDialog(getResources().getString(R.string.alert)
                        , String.valueOf(e), getResources().getString(R.string.ok)
                        , "", "","");
            }


        }

        private void initValuesToViews(){
        try {
            tvTitle.setText(R.string.inv_reconfirmation_item_detail);
            tvItemName.setText(ItemName);
            tvItemCode.setText(ItemCode);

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
            }
            catch (Exception e){
                showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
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


        private void getItemData() {
            try {
                batch_list.clear();
                ArrayList<BatchArrayList> model = InvRTemporaryBatchTableAdapter.getAllBatchData(headerId, ItemID);
                for (int i = 0; i < model.size(); i++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatchNumber(model.get(i).getBatchNumber());
                    data.setBatch_Date(model.get(i).getBatch_Date());
                    data.setBatch_Uom(model.get(i).getBatch_Uom());
                    data.setBatchUomId(model.get(i).getBatchUomId());
                    data.setBatchQty(model.get(i).getBatchQty());

                    data.setPhy_stk(model.get(i).getPhy_stk());
                    data.setPhy_StkH(model.get(i).getPhy_StkH());
                    data.setPhy_StkL(model.get(i).getPhy_StkL());

                    data.setAdjQty(model.get(i).getAdjQty());
                    data.setAdj_QtyH(model.get(i).getAdj_QtyH());
                    data.setAdj_QtyL(model.get(i).getAdj_QtyL());

                    batch_list.add(data); //saving data into arraylist

                }
                batchAdapter.notifyDataSetChanged(); //notify to the adapater
            }
            catch (Exception e){
                showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
            }

        }

        private void initItemsRecylerView() {

            try {
                rvItems = findViewById(R.id.rv_items);
                setCustomerLayoutManager();
                batchAdapter = new InvReconfirmBatchAHAdapter(this, batch_list,ItemID);
                rvItems.setAdapter(batchAdapter);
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
        public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

        }

        @Override
        public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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

                        }
                    }
                }
            }

            return returnArray;
        }
        private String[] getQtyDistributionDb(ArrayList< SpinnerDataModelUOM > uomList, String totalQty) {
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

                        }
                    }
                }
            }

            return returnArray;
        }

        private void  updateTotal() {
        try {

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemID));

            int total = 0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Integer.parseInt(batch_list.get(i).getPhy_stk());
            }


            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total));
            int higheruomqty = Integer.parseInt(returnArrayH[1]);
            PhyHQty = (String.valueOf(higheruomqty));
            PhyHuom = (returnArrayH[0]);


            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
            int hloweruomqty = Integer.parseInt(returnArrayL[1]);
            PhyLQty = (String.valueOf(hloweruomqty));
            PhyLuom = (returnArrayL[0]);

            if (higheruomqty > 0) {
                tvHUom.setVisibility(View.VISIBLE);
                tvTotal.setVisibility(View.VISIBLE);
            }
            tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyHuom) + " : ");
            tvTotal.setText(String.valueOf(PhyHQty));


            if (hloweruomqty > 0) {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
            }
            if (!PhyLQty.equals("0")) {
                tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyLuom) + " : ");
                tvLUomVal.setText(String.valueOf(PhyLQty));
            } else {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            }

            int adjtotal = 0;
            for (int i = 0; i < batch_list.size(); i++) {
                adjtotal = adjtotal + Integer.parseInt(batch_list.get(i).getAdjQty());
            }
            String[] returnArrayHadj = getQtyDistribution(uomList, String.valueOf(adjtotal));
            int higheruomqtyAdj = Integer.parseInt(returnArrayHadj[1]);
            AdjHQty = (String.valueOf(higheruomqtyAdj));
            AdjHuom = (returnArrayH[0]);


            String[] returnArrayLadj = getLQtyDistribution(uomList, returnArrayHadj[2]);
            int hloweruomqtyAdj = Integer.parseInt(returnArrayLadj[1]);
            AdjLQty = (String.valueOf(hloweruomqtyAdj));
            AdjLuom = (returnArrayLadj[0]);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
        }
         private void  updateTotalDecimal() {
        try {

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItemID));

            double total = 0.0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Double.parseDouble(batch_list.get(i).getPhy_stk());
            }


            String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(total));
            double higheruomqty = Double.parseDouble(returnArrayH[1]);
            PhyHQty = (String.valueOf(higheruomqty));
            PhyHuom = (returnArrayH[0]);


            String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
            double hloweruomqty = Double.parseDouble(returnArrayL[1]);
            PhyLQty = (String.valueOf(hloweruomqty));
            PhyLuom = (returnArrayL[0]);

            if (higheruomqty > 0) {
                tvHUom.setVisibility(View.VISIBLE);
                tvTotal.setVisibility(View.VISIBLE);
            }
            tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyHuom) + " : ");
            tvTotal.setText(String.valueOf(PhyHQty));


            if (hloweruomqty > 0) {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
            }
            if (!PhyLQty.equals("0")) {
                tvLUom.setText(ItemsUOMTableAdapter.getSingleUomName(PhyLuom) + " : ");
                tvLUomVal.setText(String.valueOf(PhyLQty));
            } else {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            }

            double adjtotal = 0.0;
            for (int i = 0; i < batch_list.size(); i++) {
                adjtotal = adjtotal + Double.parseDouble(batch_list.get(i).getAdjQty());
            }
            String[] returnArrayHadj = getQtyDistributionDb(uomList, String.valueOf(adjtotal));
            double higheruomqtyAdj = Double.parseDouble(returnArrayHadj[1]);
            AdjHQty = (String.valueOf(higheruomqtyAdj));
            AdjHuom = (returnArrayH[0]);


            String[] returnArrayLadj = getLQtyDistributionDb(uomList, returnArrayHadj[2]);
            double hloweruomqtyAdj = Double.parseDouble(returnArrayLadj[1]);
            AdjLQty = (String.valueOf(hloweruomqtyAdj));
            AdjLuom = (returnArrayLadj[0]);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
        }

        @Override
        public void reasonconfirm(String selectedId) {

        }

}