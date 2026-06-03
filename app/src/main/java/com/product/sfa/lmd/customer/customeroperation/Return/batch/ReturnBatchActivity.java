package com.product.sfa.lmd.customer.customeroperation.Return.batch;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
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
import com.product.sfa.lmd.customer.customeroperation.Return.BatchTotal;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.LoadOutBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class ReturnBatchActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners{

    View inventView;
    RelativeLayout rl1;
    ImageView ivBack,ivSearch, ivClear, ivFilter;
    EditText etSearch;
    TextView tvTitle,tvNodata,BatchCode,BatchName,tvType,tvTotal, tvHUom, tvLUom, tvLUomCount, tvLocation,tvReqHQTy,tvReqLQty,tvReqHUom,tvReqLUom,tvTotalHUom,tvTotalHQty,tvTotalLUom,tvTotalLQty,
            tvHUomName, tvHUomQty, tvLowerUomName, tvLuomQty;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private ReturnBatchAdapter loadInBatchAdapter;
    String code, name;
    SpinnerAdapter spReasonAdapter;
    private ArrayList<SpinnerDataModel> spReasonList;
    int totalReqQty = 0;
    int totalQty = 0, totalQtyLower = 0;
    double totalQtyDb,totalQtyLowerDb;

    RecyclerView rvItems;
    String[] Item_Name = {"25/4/2023","25/4/2023"};
    String[] Item_Code={"PR72635","PR72635"};
    String[] Cs_Price={"PC","PC"};
    String[] Pc_Price={"10","6"};
    String[] Cs_Qty={"7777","5"};
    String[] Pc_Qty={"10","9."};
    Button btDone;
    String ItemCode,ItemName,Type,Location,ItemId,ItemDesc,TransType;
    String Index,status,reqQty,reqLQty;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem;
    String LowerUOMname =" ",LowerUOMnameId =" ",reqUom,reqLUom;
    int higheruomqty;
    int hloweruomqty;
    double higheruomqtyDb;
    double hloweruomqtyDb;
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,lineNumber,reasonId="";
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ";
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    double AdjhigheruomqtyDb;
    double AdjhloweruomqtyDb;
    Spinner sp_Reason;
    LanguageManager languageManager;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        LoadOutBatchTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_return_batch);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        getItemData();
        listner();
        setSpinnerReason();
        if(weighingItem.equals("Y")){
            updateTotalDecimal();
        }
        else {
            updateTotal();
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
            Type = getIntent().getStringExtra("Type");
            Location = getIntent().getStringExtra("Location");
            ItemId = getIntent().getStringExtra("ItemId");
            Index = (getIntent().getStringExtra("Index"));
            dspId = (getIntent().getStringExtra("dspId"));
            weighingItem = (getIntent().getStringExtra("weighingItem"));
            status = (getIntent().getStringExtra("status"));
            lineNumber = (getIntent().getStringExtra("lineNumber"));
            reqUom = (getIntent().getStringExtra("reqUom"));
            reqQty = (getIntent().getStringExtra("reqQty"));
            reqLUom = (getIntent().getStringExtra("reqLUom"));
            reqLQty = (getIntent().getStringExtra("reqLQty"));
            ItemDesc = (getIntent().getStringExtra("ItemDesc"));
            reasonId = (getIntent().getStringExtra("reason"));
            TransType = (getIntent().getStringExtra("trans_type"));

        }
        else {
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
    public void updateTotal() {

//        String upc = "";
//        String uomName = "";
//        int total =0;
//        int adjTotal =0;
//        int picQty = 0;
//        for (int i=0;i<batch_list.size();i++){
//            total = total + Integer.parseInt(batch_list.get(i).getLiQty());
//            adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
//            batch_list.get(i).getLiQty();
//            if (adjTotal>0) {
//                sp_Reason.setEnabled(true);
//                sp_Reason.setAlpha(1f);
//            } else {
//                sp_Reason.setEnabled(false);
//                sp_Reason.setAlpha(0.5f);
//            }
//        }
//        tvTotal.setText(String.valueOf(total));
//
//        String uomId = ItemsTableAdapter.getBaseUom(ItemId);
//        upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
//        uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
//        if(reqUom.equals(uomId)){
//            higheruomqty = total;
//            HigherUOMname = uomName;
//            HigherUOMnameId=uomId;
//
//            hloweruomqty = 0;
//            LowerUOMname ="";
//            LowerUOMnameId="";
//
//            Adjhigheruomqty = adjTotal;
//            AdjHigherUOMname = uomName;
//            AdjHigherUOMnameId=uomId;
//
//            Adjhloweruomqty = 0;
//            AdjLowerUOMname = "";
//            AdjLowerUOMnameId = "";
//        }
//        else {
//            try {
//                picQty = total/Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
//                higheruomqty = picQty;
//                HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
//                HigherUOMnameId=reqUom;
//                hloweruomqty = 0;
//                LowerUOMname ="";
//                LowerUOMnameId="";
//                Adjhigheruomqty = adjTotal;
//                AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
//                AdjHigherUOMnameId=reqUom;
//
//                Adjhloweruomqty = 0;
//                AdjLowerUOMname = "";
//                AdjLowerUOMnameId = "";
//            }catch (Exception e){
//
//            }
//
//        }
////        if (higheruomqty==0){
////            tvHUom.setVisibility(View.GONE);
////            tvTotal.setVisibility(View.GONE);
////        }
////        else{
//        tvHUom.setVisibility(View.VISIBLE);
//        tvTotal.setVisibility(View.VISIBLE);
//        tvHUom.setText(HigherUOMname +" : ");
//        tvTotal.setText(String.valueOf(higheruomqty));
        try {
            String upc = "";
            String uomName = "";
            int total = 0;
            int adjTotal = 0;
            int picQty = 0,picLowerQty=0;
            int picQtyAdj = 0,picLowerQtyAdj=0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Integer.parseInt(batch_list.get(i).getLiQty());
                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
                batch_list.get(i).getLiQty();
                if (adjTotal > 0) {
                    sp_Reason.setEnabled(true);
                    sp_Reason.setAlpha(1f);
                } else {
                    sp_Reason.setEnabled(false);
                    sp_Reason.setAlpha(0.5f);
                }
            }
            tvTotal.setText(String.valueOf(total));
            String lUom,hUom;
            if(reqQty.equals("0")){
                hUom = "0";
            }else {
                hUom = reqUom;
            }
            if(reqLQty.equals("0")){
                lUom = "0";
            }else {
                lUom = reqLUom;
            }

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();

            if(reqQty.equals("0")){
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));
                String[] returnArrayL = getLQtyDistribution(uomList, String.valueOf(total),weighingItem);
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                //hloweruomqty = ((hloweruomqty));
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);

                String[] returnArrayLAdj = getLQtyDistribution(uomList, String.valueOf(adjTotal),weighingItem);
                Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
                //hloweruomqty = ((hloweruomqty));
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
            }else {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, hUom));


                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));

                uomList.addAll(uomList1);

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total),weighingItem);
                higheruomqty = Integer.parseInt(returnArrayH[1]);
                // picQty = ((higheruomqty));
                HigherUOMnameId = (returnArrayH[0]);
                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2],weighingItem);
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                //hloweruomqty = ((hloweruomqty));
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);


                String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(adjTotal),weighingItem);
                Adjhigheruomqty = Integer.parseInt(returnArrayHAdj[1]);
                // picQty = ((higheruomqty));
                AdjHigherUOMnameId = (returnArrayHAdj[0]);
                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);

                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2],weighingItem);
                Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
                //hloweruomqty = ((hloweruomqty));
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);



            }
//        if (higheruomqty==0){
//            tvHUom.setVisibility(View.GONE);
//            tvTotal.setVisibility(View.GONE);
//        }
//        else{
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            tvHUom.setText(HigherUOMname + " : ");
            tvTotal.setText(String.valueOf(higheruomqty));
            if (hloweruomqty == 0) {
                tvLUom.setVisibility(View.GONE);
                tvLUomCount.setVisibility(View.GONE);
            } else {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomCount.setVisibility(View.VISIBLE);
                tvLUom.setText(LowerUOMname + " : ");
                tvLUomCount.setText(String.valueOf(hloweruomqty));
            }
        }
        catch (Exception e){
            showAlertDialog("Alert1", String.valueOf(e), "OK", "", "","");
        }
//        }

//        if (hloweruomqty== 0){
//            tvLUom.setVisibility(View.GONE);
//            tvLUomCount.setVisibility(View.GONE);
//        }
//        else{
//            tvLUom.setVisibility(View.VISIBLE);
//            tvLUomCount.setVisibility(View.VISIBLE);
//            tvLUom.setText(LowerUOMname +" : ");
//            tvLUomCount.setText(String.valueOf(hloweruomqty));
//        }
    }

    public void updateTotalDecimal() {

        try {
            String upc = "";
            String uomName = "";
            double total = 0;
            double adjTotal = 0;
            int picQty = 0,picLowerQty=0;
            int picQtyAdj = 0,picLowerQtyAdj=0;
            for (int i = 0; i < batch_list.size(); i++) {
                total = total + Double.parseDouble(batch_list.get(i).getLiQty());
                adjTotal = adjTotal + Double.parseDouble(batch_list.get(i).getAdjQty());
                batch_list.get(i).getLiQty();
                if (adjTotal > 0) {
                    sp_Reason.setEnabled(true);
                    sp_Reason.setAlpha(1f);
                } else {
                    sp_Reason.setEnabled(false);
                    sp_Reason.setAlpha(0.5f);
                }
            }
            tvTotal.setText(String.valueOf(total));
            String lUom,hUom;
            if(reqQty.equals("0")){
                hUom = "0";
            }else {
                hUom = reqUom;
            }
            if(reqLQty.equals("0")){
                lUom = "0";
            }else {
                lUom = reqLUom;
            }

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            double reqQtyDb=Double.parseDouble(reqQty);

            if(reqQtyDb==0){
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));
                String[] returnArrayL = getLQtyDistribution(uomList, String.valueOf(total),weighingItem);
                hloweruomqtyDb = Double.parseDouble(returnArrayL[1]);
                //hloweruomqty = ((hloweruomqty));
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);

                String[] returnArrayLAdj = getLQtyDistribution(uomList, String.valueOf(adjTotal),weighingItem);
                AdjhloweruomqtyDb = Double.parseDouble(returnArrayLAdj[1]);
                //hloweruomqty = ((hloweruomqty));
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
            }else {
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, hUom));


                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));

                uomList.addAll(uomList1);

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total),weighingItem);
                higheruomqtyDb = Double.parseDouble(returnArrayH[1]);
                // picQty = ((higheruomqty));
                HigherUOMnameId = (returnArrayH[0]);
                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2],weighingItem);
                hloweruomqtyDb= Double.parseDouble(returnArrayL[1]);
                //hloweruomqty = ((hloweruomqty));
                LowerUOMnameId = (returnArrayL[0]);
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);


                String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(adjTotal),weighingItem);
                AdjhigheruomqtyDb = Double.parseDouble(returnArrayHAdj[1]);
                // picQty = ((higheruomqty));
                AdjHigherUOMnameId = (returnArrayHAdj[0]);
                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);

                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2],weighingItem);
                AdjhloweruomqtyDb = Double.parseDouble(returnArrayLAdj[1]);
                //hloweruomqty = ((hloweruomqty));
                AdjLowerUOMnameId = (returnArrayLAdj[0]);
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);



            }
//        if (higheruomqty==0){
//            tvHUom.setVisibility(View.GONE);
//            tvTotal.setVisibility(View.GONE);
//        }
//        else{
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            tvHUom.setText(HigherUOMname + " : ");
            tvTotal.setText(String.valueOf(higheruomqtyDb));
            if (hloweruomqty == 0) {
                tvLUom.setVisibility(View.GONE);
                tvLUomCount.setVisibility(View.GONE);
            } else {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomCount.setVisibility(View.VISIBLE);
                tvLUom.setText(LowerUOMname + " : ");
                tvLUomCount.setText(String.valueOf(hloweruomqtyDb));
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }



    }

    private void cast() {
        try {
            inventView = findViewById(R.id.abl_customer_selection);
            rl1 = inventView.findViewById(R.id.rl_title);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            tvNodata = findViewById(R.id.tv_nodata);
            BatchCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            BatchName = findViewById(R.id.tv_item_name_load_in_details_adapter);
            tvType = findViewById(R.id.tv_trans_load_in_details_adapter);
            btDone = findViewById(R.id.btn_done_loadin_batch);
//        spReason = findViewById(R.id.sp_location);
            tvTotal = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvHUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvLUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvLUomCount = findViewById(R.id.tv_total_load_qty_Uom_count1);
            tvLocation = findViewById(R.id.tv_trans_type_load_in_details_adapter);
            spReasonList = new ArrayList<>();
            sp_Reason = findViewById(R.id.sp_Reason);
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
            languageManager = new LanguageManager(this);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
    }
    private void initValuesToViews(){
        try {
            tvTitle.setText(getResources().getString(R.string.lo_itemdetail));
            BatchName.setText(ItemName);
            BatchCode.setText(ItemCode);
//        tvHUom.setVisibility(View.GONE);
//        tvLUom.setVisibility(View.GONE);
//        tvLUomCount.setVisibility(View.GONE);
            tvLocation.setText(Location);
            tvReqHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom));
            tvReqHQTy.setText(reqQty);
            tvReqLUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqLUom));
            tvReqLQty.setText(reqLQty);
            if (reqLQty.equals("0") || reqLQty.contains("0.00")) {
                tvReqLQty.setVisibility(View.GONE);
                tvReqLUom.setVisibility(View.GONE);
                tvTotalLQty.setVisibility(View.GONE);
                tvTotalLUom.setVisibility(View.GONE);
            } else {
                tvReqLQty.setVisibility(View.VISIBLE);
                tvReqLUom.setVisibility(View.VISIBLE);
                tvTotalLQty.setVisibility(View.VISIBLE);
                tvTotalLUom.setVisibility(View.VISIBLE);
            }
            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            if(!("Y".equals(weighingItem))){
                int qty = Integer.parseInt(reqQty);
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

                totalQtyLower = Integer.parseInt(reqLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLUom));

                if (Integer.parseInt(reqLQty) > 0) {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLUom) + " - " + reqLQty);

                    if (reqUom.equals(uomId)) {

                        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLUom) + " - " + reqLQty);
                    } else {

                        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLUom) + " - " + reqLQty);
                        tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqLQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                    }
                }
            }
            else{
                double qty = Double.parseDouble(reqQty);
                totalQtyDb = Double.parseDouble(reqQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));


                if (Double.parseDouble(reqQty) > 0) {

                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);

                    if (reqUom.equals(uomId)) {

                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
                    } else {

                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
                        tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                    }
                }

                totalQtyLowerDb = Double.parseDouble(reqLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLUom));

                if (Double.parseDouble(reqLQty) > 0) {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLUom) + " - " + reqLQty);

                    if (reqUom.equals(uomId)) {

                        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLUom) + " - " + reqLQty);
                    } else {

                        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLUom) + " - " + reqLQty);
                        tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqLQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                    }
                }
            }
//        sp_Reason.setEnabled(false);
//        sp_Reason.setAlpha(0.5f);
//            if (weighingItem.equals("Y")) {
//                String isDecimal = ItemsUOMTableAdapter.getUomIsDecimal(reqUom);
//                String uomId = ItemsTableAdapter.getBaseUom(ItemId);
//                double qty = Double.parseDouble(reqQty);
//                double totalQty = Double.parseDouble(reqQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
//                double ordqty = 0.0;
//                if (isDecimal.equals("Y")) {
//                    ordqty = qty;
//                } else {
//                    int i = (int) qty;
//                    ordqty = (double) i;
//                }
//
//                if (Double.parseDouble(reqQty) > 0) {
//                    if (isDecimal.equals("Y")) {
//                        tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + String.format("%.3f", ordqty));
//                    } else {
//                        tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + String.format("%.0f", ordqty));
//                    }
//                    if (reqUom.equals(uomId)) {
//                        if (isDecimal.equals("Y")) {
//                            tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + String.format("%.3f", ordqty));
//                        } else {
//                            tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + String.format("%.0f", ordqty));
//                        }
//                    } else {
//                        if (isDecimal.equals("Y")) {
//                            tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + String.format("%.3f", ordqty) + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "   " + String.format("%.3f", ordqty) + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.format("%.3f", totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//                        } else {
//                            tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + String.format("%.0f", ordqty) + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + String.format("%.0f", ordqty) + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.format("%.3f", totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//                        }
//
//                    }
//                }
//            } else {
//                String isDecimal = ItemsUOMTableAdapter.getUomIsDecimal(reqUom);
//                String uomId = ItemsTableAdapter.getBaseUom(ItemId);
//                int qty = Integer.parseInt(reqQty);
//                int totalQty = Integer.parseInt(reqQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
//
//            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
    }
    private void setSpinnerReason() {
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
                if(languageManager.getLang().equals("en"))
                    data.setName(location.get(i).getReason());
                else
                    data.setName(location.get(i).getArabicReason());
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
    private void setSpinnerOrders() {
        String[] sections = {"All Orders", "Dubai", "Qatar", "Iran", "Sudan", "Kuwait"};
        for (int i = 0; i < sections.length; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spReasonList.add(model);
        }
        spReasonAdapter = new com.product.sfa.utils.spinner.SpinnerAdapter(ReturnBatchActivity.this, spReasonList);
    }


    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {

        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }


    public Boolean getTotalBatchQty(String uomUpc) {
        int totalQty = 0;
            for (int i = 0; i < batch_list.size(); i++) {
                totalQty = totalQty + Integer.parseInt(batch_list.get(i).getAdjQty());
            }
            if (totalQty % Integer.parseInt(uomUpc) == 0) {
                return true;
            } else {
                return false;
            }


    }
    public Boolean getTotalBatchQty() {
        if("Y".equals(weighingItem)){
            double totalQty = 0;
            int uomUPCH;
            int uomUPCL;
            String Huom;
            if(reqQty.equals("0")||reqQty.equals("0.00")){
                Huom = "0";
            }else {
                Huom =  reqUom;
            }
            uomUPCH = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, Huom));
            uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLUom));
            for (int i = 0; i < batch_list.size(); i++) {
                totalQty = totalQty + Double.parseDouble(batch_list.get(i).getLiQty());
            }
        if(totalQty>0){
            return  true;
        }
        else
            return false;
        }
        else {


            int totalQty = 0;
            int uomUPCH;
            int uomUPCL;
            String Huom;
            if (reqQty.equals("0")) {
                Huom = "0";
            } else {
                Huom = reqUom;
            }
            uomUPCH = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, Huom));
            uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLUom));
            for (int i = 0; i < batch_list.size(); i++) {
                totalQty = totalQty + Integer.parseInt(batch_list.get(i).getLiQty());
            }
            if (uomUPCH > 0 && totalQty % uomUPCH == 0) {
//            int rem = totalQty / uomUPCH ;
//            int l =totalQty-(rem * uomUPCL);
//            if (l % uomUPCL == 0)
                return true;
//            else
//                return false;
            } else {
                if (reqLQty.equals("0"))
                    return false;
                else {
                    if (reqQty.equals("0")) {
                        int rem = totalQty % uomUPCL;
                        if (rem == 0)
                            return true;
                        else
                            return false;
                    } else {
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

    private void listner(){
        try{
        rl1.setOnClickListener(view -> {
            finish();
        });


        btDone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                try {
//                    if(isDataChangeInAddNew()) {
                    String uomUpc = RouteItemsSelUOMTableAdapter.getPrdUomUpc(ItemId, HigherUOMnameId);
                    int completeFlag = 0;
//                    if (weighingItem.equals("N")) {
//                        if (getTotalBatchQty(uomUpc)) {
//                            completeFlag = 1;
//                        } else {
//                            completeFlag = 0;
//                        }
//                    } else {
//                        completeFlag = 1;
//                    }
                    if (getTotalBatchQty()) {
                        if (isDataChangeInAddNew()) {
//                        sp_Reason.setEnabled(true);
//                        sp_Reason.setAlpha(1f);
                            if (spReasonList.get(sp_Reason.getSelectedItemPosition()).getId().equals("0")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                            } else {
                                for (int i = 0; i < batch_list.size(); i++) {
                                    LoadOutBatchTableAdapter.update_Total_qtyND(batch_list.get(i).getBatch_Code(), dspId, batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), spReasonList.get(sp_Reason.getSelectedItemPosition()).getId(),TransType);
                                    //LoadOutBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), dspId, batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), lineNumber, batch_list.get(i).getDspSerialId(), "");
//                                    LoadOutBatchTableAdapter.update_Total_qty_return(batch_list.get(i).getBatch_Code(), dspId, batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), ItemId, batch_list.get(i).getDspSerialId(), spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                }
                                if (weighingItem.equals("Y")) {
                                    Intent intent = new Intent();
                                    intent.putExtra("Huom", HigherUOMnameId);
                                    intent.putExtra("HuomVal", String.valueOf( higheruomqtyDb));
                                    intent.putExtra("Luom", LowerUOMnameId);
                                    intent.putExtra("LuomVal", String.valueOf( hloweruomqtyDb));
                                    intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                    intent.putExtra("AdjHuomVal", String.valueOf(AdjhigheruomqtyDb));
                                    intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                    intent.putExtra("AdjLuomVal", String.valueOf( AdjhloweruomqtyDb));
                                    intent.putExtra("Index", String.valueOf(Index));
                                    intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                    setResult(RESULT_OK, intent);
                                    finish();
                                } else {

                                    Intent intent = new Intent();
                                    intent.putExtra("Huom", HigherUOMnameId);
                                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                    intent.putExtra("Luom", LowerUOMnameId);
                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                    intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                    intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
                                    intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                    intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                    intent.putExtra("Index", String.valueOf(Index));
                                    intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                    setResult(RESULT_OK, intent);
                                    finish();
                                }

                            }

                        } else {
//                        sp_Reason.setEnabled(false);
//                        sp_Reason.setAlpha(0.5f);
                            for (int i = 0; i < batch_list.size(); i++) {
                                LoadOutBatchTableAdapter.update_Total_qtyND(batch_list.get(i).getBatch_Code(), dspId, batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(), spReasonList.get(sp_Reason.getSelectedItemPosition()).getId(),TransType);
                                // LoadOutBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), dspId, batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), lineNumber, batch_list.get(i).getDspSerialId(), "");
//                                LoadOutBatchTableAdapter.update_Total_qty_return(batch_list.get(i).getBatch_Code(), dspId, batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), ItemId, batch_list.get(i).getDspSerialId(), spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                            }
                            if (weighingItem.equals("Y")) {
                                Intent intent = new Intent();
                                intent.putExtra("Huom", HigherUOMnameId);
                                intent.putExtra("HuomVal", String.valueOf( higheruomqtyDb));
                                intent.putExtra("Luom", LowerUOMnameId);
                                intent.putExtra("LuomVal", String.valueOf( hloweruomqtyDb));
                                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                intent.putExtra("AdjHuomVal", String.valueOf(AdjhigheruomqtyDb));
                                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                intent.putExtra("AdjLuomVal", String.valueOf( AdjhloweruomqtyDb));
                                intent.putExtra("Index", String.valueOf(Index));
                                intent.putExtra("reasonId", "0");
                                setResult(RESULT_OK, intent);
                                finish();
                            } else {
                                Intent intent = new Intent();
                                intent.putExtra("Huom", HigherUOMnameId);
                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                intent.putExtra("Luom", LowerUOMnameId);
                                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
                                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                intent.putExtra("Index", "0");
                                intent.putExtra("reasonId", "0");
                                setResult(RESULT_OK, intent);
                                finish();
                            }
                        }

                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.total_batches_entered_are_not_matching_with_the_selling_uom_try_entering_proper_values),
                                getResources().getString(R.string.ok), "", "", null);
                    }
//                }
//                catch (Exception e){
//                    showAlertDialog("Alert7", String.valueOf(e), "OK", "", "","");
//                }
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
    public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < batch_list.size(); i++) {
            if (!(batch_list.get(i).getAdjQty().equals("0") || batch_list.get(i).getAdjQty().equals("0.000"))) {
                return true;
            }
        }
        return false;
    }
    private void getItemData() {
        try {

            ArrayList<com.product.sfa.inventory.loadout.batch.BatchArrayList> model = LoadOutBatchTableAdapter.getAllBatchDataForRtn(ItemId, dspId,TransType);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(model.get(i).getBatch_Code());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatchUomId(model.get(i).getBatch_Uom());
                if (model.get(i).getBatch_Uom().equals("")) {
                    data.setBatch_Uom(RouteItemsTableAdapter.getBaseUom(ItemId));
                } else {
                    data.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(model.get(i).getBatch_Uom()));
                }
                data.setSysQty(model.get(i).getSysQty());
                data.setAdjQty(model.get(i).getAdjQty());
                data.setLiQty(model.get(i).getLiQty());
                data.setDspSerialId(model.get(i).getDspSerialId());
                data.setTransType(model.get(i).getTransType());
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
                batch_list.add(data); //saving data into arraylist

            }
            loadInBatchAdapter.notifyDataSetChanged(); //notify to the adapater
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initItemsRecylerView() {
        try{
        rvItems= findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        loadInBatchAdapter = new ReturnBatchAdapter( this, batch_list, weighingItem, status);
        rvItems.setAdapter(loadInBatchAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty,String WeighingItem) {
        String[] returnArray = {"0", "0", "0", "0"};
        if("Y".equals(WeighingItem)){
            if (Double.parseDouble(totalQty) != 0) {
                Double total = Double.parseDouble(totalQty);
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

        }
        else {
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
        }

        return returnArray;
    }


    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty,String WeighingItem) {
        String[] returnArray = {"0", "0", "0", "0"};
        if("Y".equals(WeighingItem)){
            if (Double.parseDouble(totalQty) != 0) {
                Double total = Double.parseDouble(totalQty);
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
        }
        else {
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
        }

        return returnArray;
    }



    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }



    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}
