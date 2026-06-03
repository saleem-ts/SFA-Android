package com.product.sfa.lmd.Inventory.lmdloadout.notprocessed.batch;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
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
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.lmd.customer.customeroperation.Return.BatchTotal;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.LoadOutBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class NotProcessedBatchNewActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners{

    View inventView;
    RelativeLayout rl1;
    ImageView ivBack,ivSearch, ivClear, ivFilter;
    EditText etSearch;
    LinearLayout llhuomval,llluomval,llhuom,llluom;;
    TextView tvTitle,tvNodata,BatchCode,BatchName,tvTotal, tvHUom, tvLUom, tvLUomCount, tvLowerUomName,tvLocation,tvHUomName,tvHUomQty,tvLuomQty,tvTotalLabel;
    private ArrayList<NPBatchArrayList> batch_list = new ArrayList<>();
    private NotProcessedBatchNewAdapter loadInBatchAdapter;
    Button btDone;
    String code, name;
    String ItemCode,ItemName,Type,Location,ItemId,ItemDesc, page,sysLowerQty,sysHigherQty,sysLowerUom,sysHigherUom,getDsd_CaseUom;
    String Index,status,reqQty;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem;
    String LowerUOMname =" ",LowerUOMnameId =" ",reqUom;
    String reasonId;
    int higheruomqty,totalQty,totalQtyLower;
    int hloweruomqty;
    double higheruomqtyDb,totalQtyDb,totalQtyLowerDb;
    double hloweruomqtyDb;
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,lineNumber;
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ";
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    double AdjhigheruomqtyDb;
    double AdjhloweruomqtyDb;
    Spinner sp_Reason;
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    SpinnerAdapter spReasonAdapter;
    LanguageManager languageManager;

    RecyclerView rvItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            LoadOutBatchTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_not_processed_batch_new);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            setSpinnerReason();
            getItemData();
            listner();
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
    private void setSpinnerReason() {
           try {
        spReasonList.clear();
        ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("RTN");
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
        spReasonAdapter = new SpinnerAdapter(this, spReasonList);
        sp_Reason.setAdapter(spReasonAdapter);
        if (!(reasonId.equals("0"))) {
            sp_Reason.setSelection(getIndex(sp_Reason, reasonId));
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
                ItemDesc = (getIntent().getStringExtra("ItemDesc"));
                page = (getIntent().getStringExtra("page"));
                reasonId = (getIntent().getStringExtra("reason"));
                sysHigherQty = (getIntent().getStringExtra("sysHigherQty"));
                sysLowerQty = (getIntent().getStringExtra("sysLowerQty"));
                sysLowerUom = (getIntent().getStringExtra("sysLowerUom"));
                sysHigherUom = (getIntent().getStringExtra("sysHigherUom"));
                getDsd_CaseUom = (getIntent().getStringExtra("getDsd_CaseUom"));
                weighingItem = (getIntent().getStringExtra("WeighingItem"));

            }
            else {
                throw new RuntimeException(getString(R.string.No_customerID_has_been_send_via_intent));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void cast() {
        try {
            inventView = findViewById(R.id.abl_customer_selection);
            rl1 = inventView.findViewById(R.id.rl_title);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            tvNodata = findViewById(R.id.tv_nodata);
            BatchCode = findViewById(R.id.tv_product_code);
            BatchName = findViewById(R.id.tv_product_name);
            tvTotal = findViewById(R.id.tvSelHQty);
            tvHUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvLUom = findViewById(R.id.tvLuom);
            tvLUomCount = findViewById(R.id.tvSelLQty);

            tvHUomName = findViewById(R.id.huomqtyinpcs);
            tvLowerUomName = findViewById(R.id.luomqtyinpcs);
            tvHUomQty = findViewById(R.id.huomqty);
            tvLuomQty = findViewById(R.id.luomqty);
            llhuomval = findViewById(R.id.ll_huomval);
            llluomval = findViewById(R.id.ll_luomval);
            llhuom = findViewById(R.id.llhuom);
            llluom = findViewById(R.id.lluom);
            btDone = findViewById(R.id.btn_done_loadin_batch);
            tvTotalLabel = findViewById(R.id.tvTotalLabel);
            sp_Reason = findViewById(R.id.sp_Reason);
            languageManager = new LanguageManager(this);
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
            tvTitle.setText(getString(R.string.Np_itemdetail));
            BatchName.setText(ItemName);
            BatchCode.setText(ItemCode);
            tvTotalLabel.setText(getResources().getString(R.string.tot_Loadoutqty));

            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);




            if (weighingItem.equals("Y")){
                totalQtyDb = Double.parseDouble(sysHigherQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHigherUom));

                totalQtyLowerDb = Double.parseDouble(sysLowerQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLowerUom));
                double totalQtyDb = Double.parseDouble(reqQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));

                if (Double.parseDouble(sysHigherQty) > 0) {


                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);

                    if (sysHigherUom.equals(uomId)) {


                        tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHigherUom)+ " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        tvHUomQty.setText(sysHigherQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + String.valueOf(totalQtyDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));

                    } else {

                        tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHigherUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        tvHUomQty.setText(sysHigherQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + String.valueOf(totalQtyDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));

                    }
                }else {
                    llhuomval.setVisibility(View.GONE);
                    llhuom.setVisibility(View.GONE);
                }



                if (Double.parseDouble(sysLowerQty) > 0) {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);

                    if (sysHigherUom.equals(uomId)) {

                        tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        tvLuomQty.setText(sysLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + String.valueOf(totalQtyLowerDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                    } else {

                        tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        tvLuomQty.setText(sysLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + String.valueOf(totalQtyLowerDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                    }
                }else {
                    llluomval.setVisibility(View.GONE);
                    llluom.setVisibility(View.GONE);
                }

                //  String isDecimal = ItemsUOMTableAdapter.getUomIsDecimal(reqUom);


//                if (Double.parseDouble(reqQty) > 0) {
//
//                    tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
//
//                    if (reqUom.equals(uomId)) {
//
//                        tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
//                    } else {
//
//                        tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.valueOf(totalQtyDb) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
//                    }
//                }


            }
            else{
                totalQty = Integer.parseInt(sysHigherQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHigherUom));
                totalQtyLower = Integer.parseInt(sysLowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLowerUom));
                int qty = Integer.parseInt(reqQty);
                int totalQty = Integer.parseInt(reqQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));


                if (Integer.parseInt(sysHigherQty) > 0) {


                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);

                    if (sysHigherUom.equals(uomId)) {

                        tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHigherUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        tvHUomQty.setText(sysHigherQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));

                    } else {

                        tvHUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysHigherUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        tvHUomQty.setText(sysHigherQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));

                    }
                }else {
                    llhuomval.setVisibility(View.GONE);
                    llhuom.setVisibility(View.GONE);
                }


                if (Integer.parseInt(sysLowerQty) > 0) {

                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);
                    if (sysHigherUom.equals(uomId)) {

                        tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        tvLuomQty.setText(sysLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                    } else {

                        tvLowerUomName.setText(" 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, sysLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));
                        tvLuomQty.setText(sysLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                    }
                }else {
                    llluomval.setVisibility(View.GONE);
                    llluom.setVisibility(View.GONE);
                }

                //  String isDecimal = ItemsUOMTableAdapter.getUomIsDecimal(reqUom);


//                if (Integer.parseInt(reqQty) > 0) {
//
//
//                    tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
//                    tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
//
//                    if (reqUom.equals(uomId)) {
//
//                        tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
//                    } else {
//
//                        tvHUom.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
//                    }
//                }
            }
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
        String Huom,Luom;
        if(sysHigherQty.equals("0")){
            Huom = "0";
        }else {
            Huom =  sysHigherUom;
        }
        if(sysLowerQty.equals("0")){
            Luom = "0";
        }else {
            Luom =  sysLowerUom;
        }
        uomUPCH = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, Huom));
        uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, Luom));
        for (int i = 0; i < batch_list.size(); i++) {
            totalQty = totalQty + Integer.parseInt(batch_list.get(i).getLiQty());
        }
        if (uomUPCH > 0 && totalQty % uomUPCH == 0) {
            return true;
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

    public Boolean getTotalBatchQtyDb() {

        double totalQty = 0;
        double uomUPCH;
        double uomUPCL;
        String Huom,Luom;
        if(sysHigherQty.equals("0")){
            Huom = "0";
        }else {
            Huom =  sysHigherUom;
        }
        if(sysLowerQty.equals("0")){
            Luom = "0";
        }else {
            Luom =  sysLowerUom;
        }
        uomUPCH = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, Huom));
        uomUPCL = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, Luom));
        for (int i = 0; i < batch_list.size(); i++) {
            totalQty = totalQty + Double.parseDouble(batch_list.get(i).getLiQty());
        }
        if (totalQty>0)return true;
        else
            return false;
//        if (uomUPCH > 0 && totalQty % uomUPCH == 0) {
//            return true;
//        } else {
//            if(sysLowerQty.equals("0"))
//                return false;
//            else {
//                if(sysHigherQty.equals("0")){
//                    double rem = totalQty % uomUPCL;
//                    if (rem == 0)
//                        return true;
//                    else
//                        return false;
//                }else {
//                    double rem = totalQty % uomUPCH;
//                    if (rem % uomUPCL == 0)
//                        return true;
//                    else
//                        return false;
//                }
//            }
//        }


    }

    private void listner(){
        try{
            rl1.setOnClickListener(view -> {
                finish();
            });
//        btDone.setOnClickListener(view -> {
//            finish();
//        });
            btDone.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Boolean status=false;
                    if (weighingItem.equals("Y")){
                        status=getTotalBatchQtyDb();
                    }
                    else{
                        status=getTotalBatchQty();
                    }

                    if(status)
                    {
                        if (isDataChangeInAddNew()) {
                            if (spReasonList.get(sp_Reason.getSelectedItemPosition()).getId().equals("0")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                            } else {
                                for (int i = 0; i < batch_list.size(); i++) {
                                    LoadOutBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), dspId, batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), lineNumber, batch_list.get(i).getDspSerialId(), spReasonList.get(sp_Reason.getSelectedItemPosition()).getId(),Type);
                                    if (weighingItem.equals("Y")) {
                                        Intent intent = new Intent();
                                        intent.putExtra("Huom", HigherUOMnameId);
                                        intent.putExtra("HuomVal", String.format("%.3f", higheruomqtyDb));
                                        intent.putExtra("Luom", LowerUOMnameId);
                                        intent.putExtra("LuomVal", String.format("%.3f", hloweruomqtyDb));
                                        intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                        intent.putExtra("AdjHuomVal", String.format("%.3f", AdjhigheruomqtyDb));
                                        intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                        intent.putExtra("AdjLuomVal", String.format("%.3f", AdjhloweruomqtyDb));
                                        intent.putExtra("Index", String.valueOf(Index));
                                        intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                        setResult(RESULT_OK, intent);
                                        finish();
                                    } else{
                                        if (sysLowerUom.equals(HigherUOMnameId)){
                                            LowerUOMnameId=HigherUOMnameId;
                                            HigherUOMnameId="0";
                                            hloweruomqty=higheruomqty;
                                            higheruomqty=0;
                                        }
                                        if (sysLowerUom.equals(AdjHigherUOMnameId)){
                                            AdjLowerUOMnameId=AdjHigherUOMnameId;
                                            AdjHigherUOMnameId="0";
                                            Adjhloweruomqty=Adjhigheruomqty;
                                            Adjhigheruomqty=0;
                                        }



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
                            }
                        } else {
//                        sp_Reason.setEnabled(false);
//                        sp_Reason.setAlpha(0.5f);
                            for (int i = 0; i < batch_list.size(); i++) {
                                LoadOutBatchTableAdapter.update_Total_qty(batch_list.get(i).getBatch_Code(), dspId, batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), lineNumber, batch_list.get(i).getDspSerialId(), spReasonList.get(sp_Reason.getSelectedItemPosition()).getId(),Type);


                                if (weighingItem.equals("Y")) {
                                    Intent intent = new Intent();
                                    intent.putExtra("Huom", HigherUOMnameId);
                                    intent.putExtra("HuomVal", String.format("%.3f", higheruomqtyDb));
                                    intent.putExtra("Luom", LowerUOMnameId);
                                    intent.putExtra("LuomVal", String.format("%.3f", hloweruomqtyDb));
                                    intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                    intent.putExtra("AdjHuomVal", String.format("%.3f", AdjhigheruomqtyDb));
                                    intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                    intent.putExtra("AdjLuomVal", String.format("%.3f", AdjhloweruomqtyDb));
                                    intent.putExtra("Index", String.valueOf(Index));
                                    intent.putExtra("reasonId", "0");
                                    setResult(RESULT_OK, intent);
                                    finish();
                                } else
                                {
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
                                    intent.putExtra("reasonId", "0");


                                    setResult(RESULT_OK, intent);
                                    finish();
                                }
                            }
                        }
                    }
                    else {
                        showAlertDialog(getString(R.string.alert), getString(R.string.total_batches_entered_are_not_matching_with_the_selling_uom_try_entering_proper_values),
                                "Ok", "", "", null);
                    }
//                }
//                catch (Exception e){
//                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//                }
                }


//                    }
//                    else {
//
//
//
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "","");
//                    }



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
//    private void getItemData() {
//        for(int i=0;i< Item_Code.length;i++)
//        {
//            BatchArrayList model = new BatchArrayList();
//            model.setBatch_Code(Item_Name[i]);
//            model.setBatch_Date(Item_Code[i]);
//            model.setBatch_Uom(Cs_Price[i]);
//            model.setBatch_UomVal(Pc_Price[i]);
//            batch_list.add(model); //saving data into arraylist
//
//
//
//        }
//        loadInBatchAdapter.notifyDataSetChanged(); //notify to the adapater
//
//    }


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


    private void getItemData() {
        try {

            ArrayList<NPBatchArrayList> model = LoadOutBatchTableAdapter.getAllBatchDataForNPLoadOut(ItemId, dspId, lineNumber,Type);
            for (int i = 0; i < model.size(); i++) {
                NPBatchArrayList data = new NPBatchArrayList();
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
                data.setType(model.get(i).getType()); //transtype
                data.setBatchUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
                batch_list.add(data); //saving data into arraylist

            }
            loadInBatchAdapter.notifyDataSetChanged(); //notify to the adapater
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    public void updateTotal() {
        try {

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


            String upc = "";
            String uomName = "";
            int total = 0;
            int adjTotal = 0;
            int picQty = 0;
            int picQtyAdj = 0;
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

            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
            uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
            if (sysHigherUom.equals(uomId)) {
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
            } else {

                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                //     uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemId));


                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, hUom));

                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));

                uomList.addAll(uomList1);

                String[] returnArrayH = getQtyDistribution(uomList,String.valueOf(total),weighingItem );
                higheruomqty=Integer.parseInt(returnArrayH[1]);
                HigherUOMnameId=returnArrayH[0];
                HigherUOMname=ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);


                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2],weighingItem);
                hloweruomqty=Integer.parseInt(returnArrayL[1]);
                LowerUOMnameId=returnArrayL[0];
                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);


                String[] returnArrayHAdj = getQtyDistribution(uomList,String.valueOf(adjTotal) ,weighingItem);
                Adjhigheruomqty=Integer.parseInt(returnArrayHAdj[1]);
                AdjHigherUOMnameId=returnArrayHAdj[0];
                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);


                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2],weighingItem);
                Adjhloweruomqty=Integer.parseInt(returnArrayLAdj[1]);
                AdjLowerUOMnameId=returnArrayLAdj[0];
                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);


            }

            if(higheruomqty == 0) {
                tvHUom.setText("");
                tvTotal.setText("");
            }else {
                tvHUom.setText(HigherUOMname);
                tvTotal.setText(String.valueOf(higheruomqty));
            }

            if (hloweruomqty == 0) {
                tvLUom.setText("");
                tvLUomCount.setText("");
            } else {
                tvLUom.setText(LowerUOMname);
                tvLUomCount.setText(String.valueOf(hloweruomqty));
            }


        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

//
    }

    public void updateTotalDecimal() {
        try {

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


            String upc = "";
            String uomName = "";
            double total = 0;
            double adjTotal = 0;
            double picQty = 0;
            double picQtyAdj = 0;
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

            String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
            //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
            uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
            if (sysHigherUom.equals(uomId)) {
                higheruomqtyDb = total;
                HigherUOMname = uomName;
                HigherUOMnameId = uomId;

                hloweruomqtyDb = 0;
                LowerUOMname = "";
                LowerUOMnameId = "";

                AdjhigheruomqtyDb = adjTotal;
                AdjHigherUOMname = uomName;
                AdjHigherUOMnameId = uomId;

                Adjhloweruomqty = 0;
                AdjLowerUOMname = "";
                AdjLowerUOMnameId = "";
            } else {

                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                //     uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemId));


                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, hUom));

                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));

                uomList.addAll(uomList1);

                String[] returnArrayH = getQtyDistribution(uomList,String.valueOf(total),weighingItem );
                higheruomqtyDb=Double.parseDouble(returnArrayH[1]);
                HigherUOMnameId=returnArrayH[0];
                HigherUOMname=ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);


                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2],weighingItem );
                hloweruomqtyDb=Double.parseDouble(returnArrayL[1]);
                LowerUOMnameId=returnArrayL[0];
                LowerUOMname=ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);

                String[] returnArrayHAdj = getQtyDistribution(uomList,String.valueOf(adjTotal) ,weighingItem );
                AdjhigheruomqtyDb=Double.parseDouble(returnArrayHAdj[1]);
                AdjHigherUOMnameId=returnArrayHAdj[0];
                AdjHigherUOMname=ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);


                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2],weighingItem );
                AdjhloweruomqtyDb=Double.parseDouble(returnArrayLAdj[1]);
                AdjLowerUOMnameId=returnArrayLAdj[0];
                AdjLowerUOMname=ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);


            }

            if(higheruomqtyDb <= 0){
                tvHUom.setText("");
                tvTotal.setText("");
            }else {
                tvHUom.setText(HigherUOMname);
                tvTotal.setText(String.valueOf(higheruomqtyDb));
            }

            if (hloweruomqtyDb == 0) {
                tvLUom.setText("");
                tvLUomCount.setText("");
            } else {
                tvLUom.setText(LowerUOMname);
                tvLUomCount.setText(String.valueOf(hloweruomqtyDb));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void updateTotalLoadinQty(){

    }


    private void initItemsRecylerView() {
        try{
            rvItems= findViewById(R.id.rvbatch);
            setCustomerLayoutManager();
            loadInBatchAdapter = new NotProcessedBatchNewAdapter( this, batch_list, weighingItem, status);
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


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }



    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty,String weighingItem ) {
        String[] returnArray = {"0", "0", "0","-","0"};
        if (weighingItem.equals("Y")){
            if (Double.parseDouble(totalQty) != 0) {
                double total = Double.parseDouble(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total / Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[4] = uomList.get(i).getUpc();
                        returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                        break;
                    } else {
                        if (total == 0) {
//
                        }
                    }
                }
            }
        }
        else
        {
            if (Integer.parseInt(totalQty) != 0) {
                int total = Integer.parseInt(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[4] = uomList.get(i).getUpc();
                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                        break;
                    } else {
                        if (total == 0) {
//
                        }
                    }
                }
            }
        }
        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty,String weighingItem) {
        String[] returnArray = {"0", "0", "0", "-", "0"};
        if (weighingItem.equals("Y"))
        {
            if (Double.parseDouble(totalQty) != 0) {
                double total = Double.parseDouble(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0 ) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[4] = uomList.get(i).getUpc();
                        returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                        break;
                    } else {
                        if (total == 0) {
//
                        }
                    }
                }
            }
        }
        else
        {
            if (Integer.parseInt(totalQty) != 0) {
                int total = Integer.parseInt(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[4] = uomList.get(i).getUpc();
                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                        break;
                    } else {
                        if (total == 0) {
//
                        }
                    }
                }
            }
        }

        return returnArray;
    }
}