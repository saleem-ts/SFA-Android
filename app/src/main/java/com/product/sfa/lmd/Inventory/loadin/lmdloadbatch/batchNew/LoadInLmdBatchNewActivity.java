package com.product.sfa.lmd.Inventory.loadin.lmdloadbatch.batchNew;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.ReasonFragment;
import com.product.sfa.inventory.loadin.batch.ReasonListener;
import com.product.sfa.lmd.Inventory.loadin.lmdloadbatch.LoadInLmdBatchAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class LoadInLmdBatchNewActivity extends AppCompatActivity implements BatchTotal, CustomAlertDialog.OnAlertButtonClickListeners, ReasonListener {

    View inventView,footerlayout,batch_header;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private LoadInLmdBatchNewAdapter loadInBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc,tvHUomQtypcs,tvLUomQtypcs;
    LinearLayout llPromotionType;
    String ItemCode,ItemName,ItemNameArabic,Type,Location,ItemId,ItemDesc,VanToVanFlag,SysActualLuom,SysActualHuom,SysActualHqty,SysActualLqty;
    String Index,status,reqQty,reqLowerUom,reqLowerQty;
    String HigherUOMname =" ",HigherUOMnameId="",weighingItem;
    String LowerUOMname =" ",LowerUOMnameId =" ",reqUom;
    LinearLayout llhuomval,llluomval,llhuom,llluom;
    int higheruomqty;
    int hloweruomqty;
    double higheruomqtyDb;
    double hloweruomqtyDb;
    String uomName;
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,lineNumber;
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ",higherPrice,lowerPrice;
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    double AdjhigheruomqtyDb;
    double AdjhloweruomqtyDb;
    int totalQty = 0,totalQtyLower=0;
    double totalQtyDb = 0,totalQtyLowerDb=0;
    Spinner sp_Reason;
    SpinnerAdapter spReasonAdapter;
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();
    RecyclerView rvItems;
    String reasonId,transType;
    LanguageManager languageManager;
    int pos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

//      try{
        LoadInBatchTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_load_in_lmd_batch_new);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        getItemData();
        setSpinnerReason();

//        if(weighingItem.equals("Y")){
//            updateTotalDecimal();
//        }
//        else {
//            updateTotal();
//
//        }
        listner();
//      } catch (Exception ex) {
//          ex.printStackTrace();
//          StackTraceElement element = ex.getStackTrace()[0];
//          String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//          String fullMessage = String.valueOf(ex) + "\n" + location;
//          showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//      }

    }

    private void getIntentValues() {
        try{
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            ItemNameArabic = getIntent().getStringExtra("ItemNameArabic");
            Type = getIntent().getStringExtra("Type");
            Location = getIntent().getStringExtra("Location");
            ItemId = getIntent().getStringExtra("ItemId");
            Index = (getIntent().getStringExtra("Index"));
            dspId = (getIntent().getStringExtra("dspId"));
            weighingItem = (getIntent().getStringExtra("weighingItem"));
            status = (getIntent().getStringExtra("status"));
            VanToVanFlag = (getIntent().getStringExtra("VanToVanFlag"));
            lineNumber = (getIntent().getStringExtra("lineNumber"));
            reqUom = (getIntent().getStringExtra("reqUom"));
            reqQty = (getIntent().getStringExtra("reqQty"));
            ItemDesc = (getIntent().getStringExtra("ItemDesc"));
            reasonId = (getIntent().getStringExtra("reasonId"));
            reqLowerUom = (getIntent().getStringExtra("reqLowerUom"));
            reqLowerQty = (getIntent().getStringExtra("reqLowerQty"));
            transType = (getIntent().getStringExtra("transType"));
            SysActualHqty = (getIntent().getStringExtra("SysActualHqty"));
            SysActualLqty = (getIntent().getStringExtra("SysActualLqty"));
            SysActualHuom = (getIntent().getStringExtra("SysActualHuom"));
            SysActualLuom = (getIntent().getStringExtra("SysActualLuom"));
            higherPrice = (getIntent().getStringExtra("higher_price"));
            lowerPrice = (getIntent().getStringExtra("lower_price"));


        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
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
//        try {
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
            rlReason = findViewById(R.id.rl_reason);
            ivReason = findViewById(R.id.iv_reason);
            sp_Reason = findViewById(R.id.sp_reason);
            footerlayout = findViewById(R.id.footerLayout);
            tvHUom  =footerlayout.findViewById(R.id.tv_total_load_qty_Uom);
            tvTotal  = footerlayout.findViewById(R.id.tvSelHQty);
            tvLUom =footerlayout.findViewById(R.id.tvLuom);
            tvLUomVal =footerlayout.findViewById(R.id.tvSelLQty);
            btDone = footerlayout.findViewById(R.id.btn_done_loadin_batch);
            batch_header = findViewById(R.id.batch_selection);
            tvItemCode = batch_header.findViewById(R.id.tv_product_code);
            tvItemName = batch_header.findViewById(R.id.tv_product_name);
            tvHUomQtypcs = batch_header.findViewById(R.id.huomqtyinpcs);
            tvLUomQtypcs = batch_header.findViewById(R.id.luomqtyinpcs);
            tvHUomQty = batch_header.findViewById(R.id.huomqty);
            tvLuomQty = batch_header.findViewById(R.id.luomqty);
            llhuomval = batch_header.findViewById(R.id.ll_huomval);
            llluomval = batch_header.findViewById(R.id.ll_luomval);
            llhuom = batch_header.findViewById(R.id.llhuom);
            llluom = batch_header.findViewById(R.id.lluom);

            languageManager = new LanguageManager(this);
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }



    }

    private void initValuesToViews() {
//try{
    tvTitle.setText(getResources().getString(R.string.load_in_item_detail));
        if (languageManager.getLang().equals("en"))
            tvItemName.setText(ItemName);
        else
            tvItemName.setText(ItemNameArabic);
        tvItemCode.setText(ItemCode);
//        if (Type.equals("0")) {
//            llPromotionType.setVisibility(View.GONE);
//        } else {
//            llPromotionType.setVisibility(View.VISIBLE);
//        }
//        tvLocation.setText(Location);

        String uomId = RouteItemsTableAdapter.getBaseUom(ItemId);
        if(weighingItem.equals("N")) {
            // int qty = Integer.parseInt(reqQty);
            totalQty = Integer.parseInt(reqQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));


            if (Integer.parseInt(reqQty) > 0) {

                if (reqUom.equals(uomId)) {

                    tvHUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
                } else {

                    tvHUomQtypcs.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                    tvHUomQty.setText(reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                }
            }

            totalQtyLower = Integer.parseInt(reqLowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom));

            if (Integer.parseInt(reqLowerQty) > 0) {


                if (reqUom.equals(uomId)) {

                    tvLUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
                } else {

                    tvLUomQtypcs.setText( " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId)  );
                    tvLuomQty.setText(reqLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                }
            }else{
                llluomval.setVisibility(View.GONE);
                llluom.setVisibility(View.GONE);
            }
        }
        else {
            llluomval.setVisibility(View.GONE);
            llhuomval.setVisibility(View.GONE);
            llluom.setVisibility(View.GONE);
            totalQtyDb = Double.parseDouble(reqQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));


            if (Double.parseDouble(reqQty) > 0) {

                if (reqUom.equals(uomId)) {

                    tvHUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + reqQty);
                } else {

                    tvHUomQtypcs.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) );
                    tvHUomQty.setText(reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                }
            }

            totalQtyLowerDb = Double.parseDouble(reqLowerQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom));

            if (Double.parseDouble(reqLowerQty) > 0) {

                if (reqUom.equals(uomId)) {

                    tvLUomQtypcs.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
                } else {

                    tvLUomQtypcs.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId)  );
                    tvLuomQty.setText(reqLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId));


                }
            }
        }
//        if (weighingItem.equals("Y")) {
//            totalQtyDb = Double.parseDouble(reqQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
//            if (Double.parseDouble(reqQty) > 0) {
//
//                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
//
//                if (reqUom.equals(uomId)) {
//                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
//                } else {
//                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
//                    tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", totalQtyDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//                }
//            } else if (Double.parseDouble(reqQty) == 0) {
//                if (Double.parseDouble(SysActualHqty) > 0) {
//
//                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualHuom) + " - " + SysActualHqty);
//
//                    if (reqQty.equals(uomId)) {
//
//                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualHuom) + " - " + SysActualHqty);
//                    } else {
//
//                        tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualHuom) + " - " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(SysActualHqty)));
//                        tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(SysActualHuom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, SysActualHuom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(SysActualHqty)) + " " + ItemsUOMTableAdapter.getSingleUomName(SysActualHuom) + " = " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", totalQtyDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//                    }
//                }
//            } else {
//                tvHUomName.setText("");
//                tvHUomQty.setText("");
//            }
//
//            totalQtyLowerDb = Double.parseDouble(reqLowerQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom));
//
//            if (Double.parseDouble(reqLowerQty) > 0) {
//
//                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
//
//                if (reqUom.equals(uomId)) {
//
//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
//                } else {
//
//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
//                    tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(reqLowerQty))+ " " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", totalQtyLowerDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
//                }
//            } else if (Double.parseDouble(reqLowerQty) == 0) {
//                if (Double.parseDouble(SysActualLqty) > 0) {
//                    totalQtyLowerDb = Double.parseDouble(SysActualLqty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, SysActualLuom));
//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualLuom) + " - " + SysActualLqty);
//
//                    if (reqLowerQty.equals(uomId)) {
//
//                        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualLuom) + " - " + SysActualLqty);
//                    } else {
//
//                        tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualLuom) + " - " + SysActualLqty);
//                        tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(SysActualLuom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, SysActualLuom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(SysActualLqty)) + " " + ItemsUOMTableAdapter.getSingleUomName(SysActualLuom) + " = " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", totalQtyLowerDb) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//                    }
//                }
//            } else {
//                tvLowerUomName.setText("");
//                tvLuomQty.setText("");
//            }
//        }
//        else {
//        totalQty = Integer.parseInt(reqQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
//
//
//        if (Integer.parseInt(reqQty) > 0) {
//
//            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
//
//            if (reqUom.equals(uomId)) {
//
//                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
//            } else {
//
//                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqUom) + " - " + reqQty);
//                tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
//            }
//        } else if (Integer.parseInt(reqQty) == 0) {
//            if (Integer.parseInt(SysActualHqty) > 0) {
//
//                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualHuom) + " - " + SysActualHqty);
//
//                if (reqQty.equals(uomId)) {
//
//                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualHuom) + " - " + SysActualHqty);
//                } else {
//
//                    tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualHuom) + " - " + SysActualHqty);
//                    tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(SysActualHuom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, SysActualHuom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + SysActualHqty + " " + ItemsUOMTableAdapter.getSingleUomName(SysActualHuom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
//                }
//            }
//        } else {
//            tvHUomName.setText("");
//            tvHUomQty.setText("");
//        }
//
//        totalQtyLower = Integer.parseInt(reqLowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom));
//
//        if (Integer.parseInt(reqLowerQty) > 0) {
//
//            tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
//
//            if (reqUom.equals(uomId)) {
//
//                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
//            } else {
//
//                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " - " + reqLowerQty);
//                tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + reqLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(reqLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//
//            }
//        } else if (Integer.parseInt(reqLowerQty) == 0) {
//            if (Integer.parseInt(SysActualLqty) > 0) {
//                totalQtyLower = Integer.parseInt(SysActualLqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, SysActualLuom));
//
//
//                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualLuom) + " - " + SysActualLqty);
//
//                if (reqLowerQty.equals(uomId)) {
//
//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualLuom) + " - " + SysActualLqty);
//                } else {
//
//                    tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(SysActualLuom) + " - " + SysActualLqty);
//                    tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(SysActualLuom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, SysActualLuom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + SysActualLqty + " " + ItemsUOMTableAdapter.getSingleUomName(SysActualLuom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");
//
//                }
//            }
//        } else {
//            tvLowerUomName.setText("");
//            tvLuomQty.setText("");
//        }
//    }

//        if (reasonId.equals("0")) {
//            ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
//        } else {
//            ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
//        }
//} catch (Exception ex) {
//    ex.printStackTrace();
//    StackTraceElement element = ex.getStackTrace()[0];
//    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//    String fullMessage = String.valueOf(ex) + "\n" + location;
//    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//}


    }
    private void listner(){
//        try {
        rl1.setOnClickListener(view -> {
            finish();
        });

        rlReason.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (Integer.parseInt(reasonId) > 0) {
                    ivReason.setImageDrawable(getResources().getDrawable(R.drawable.unselected));
                    reasonId = "0";
//                    rlAddBatch.setEnabled(true);
//                    rlAddBatch.setAlpha(1.0f);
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
                String hPrice="",lPrice="";
                //  String uomUpc = RouteItemsSelUOMTableAdapter.getPrdUomUpc(ItemId, HigherUOMnameId);
                 int completeFlag = 0;
                 if(weighingItem.equals("N")){
                     if(getTotalBatchQty()) {
                         completeFlag = 1;
                     }
                     else {
                         completeFlag = 0;
                     }
                 }
                 else {
                     completeFlag = 1;
                 }

                if (status.equals("LD") || status.equals("PL") || status.equals("ND") || VanToVanFlag.equals("TI")){
                    finish();

                }else {
                    if(completeFlag==1) {
                        if (!(status.equals("LD") || status.equals("PL") || status.equals("ND") || VanToVanFlag.equals("TI"))) {
                            if (isDataChangeInAddNew()) {
                                if (spReasonList.get(sp_Reason.getSelectedItemPosition()).getId().equals("0")) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                                }
                                else {
                                    for (int i = 0; i < batch_list.size(); i++) {
                                        LoadInBatchTableAdapter.update_Total_qtyLmd(batch_list.get(i).getBatch_Code(), dspId, batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(),transType);
                                    }
                                    if(SysActualLuom.equals(HigherUOMnameId)){
                                        hPrice =  "0.00";
                                        lPrice=  lowerPrice;
                                        LowerUOMnameId=HigherUOMnameId;
                                        HigherUOMnameId="0";
                                        hloweruomqty=higheruomqty;
                                        higheruomqty=0;
                                    }
                                    else {
                                        hPrice=higherPrice;
                                        lPrice=lowerPrice;
                                    }
                                    if(SysActualLuom.equals(AdjHigherUOMnameId)){
                                        AdjLowerUOMnameId=AdjHigherUOMnameId;
                                        AdjHigherUOMnameId="0";
                                        Adjhloweruomqty=Adjhigheruomqty;
                                        Adjhigheruomqty=0;
                                    }

                                    Intent intent = new Intent();
                                    intent.putExtra("Huom", HigherUOMnameId);
                                    if(weighingItem.equals("Y")){
                                        intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                                        intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                                        intent.putExtra("AdjHuomVal", String.valueOf(AdjhigheruomqtyDb));
                                        intent.putExtra("AdjLuomVal", String.valueOf(AdjhloweruomqtyDb));
                                    }
                                    else {
                                        intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                        intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                        intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
                                        intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                    }

                                    intent.putExtra("Luom", LowerUOMnameId);
                                    intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                    intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                    intent.putExtra("Index", String.valueOf(Index));
                                    intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                    intent.putExtra("higher_price", hPrice);
                                    intent.putExtra("lower_price", lPrice);
                                    // intent.putExtra("reasonId", reasonId);
                                    setResult(RESULT_OK, intent);
                                    finish();
                                }

                            }
                            else {
                                for (int i = 0; i < batch_list.size(); i++) {
                                    LoadInBatchTableAdapter.update_Total_qtyLmd(batch_list.get(i).getBatch_Code(), dspId, batch_list.get(i).getAdjQty(), batch_list.get(i).getLiQty(), batch_list.get(i).getDspSerialId(),transType);
                                }
                                if(SysActualLuom.equals(HigherUOMnameId)){
                                    hPrice = lowerPrice;
                                    lPrice= "0.00";
                                }
                                else {
                                    hPrice=higherPrice;
                                    lPrice=lowerPrice;
                                }
                                Intent intent = new Intent();
                                intent.putExtra("Huom", HigherUOMnameId);
                                if(weighingItem.equals("Y")){
                                    intent.putExtra("HuomVal", String.valueOf(higheruomqtyDb));
                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqtyDb));
                                    intent.putExtra("AdjHuomVal", String.valueOf(AdjhigheruomqtyDb));
                                    intent.putExtra("AdjLuomVal", String.valueOf(AdjhloweruomqtyDb));
                                }
                                else {
                                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                                    intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
                                    intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
                                }

                                intent.putExtra("Luom", LowerUOMnameId);
                                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
                                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
                                intent.putExtra("Index", String.valueOf(Index));
                                intent.putExtra("reasonId", spReasonList.get(sp_Reason.getSelectedItemPosition()).getId());
                                intent.putExtra("higher_price", hPrice);
                                intent.putExtra("lower_price", lPrice);
                                // intent.putExtra("reasonId", reasonId);
                                setResult(RESULT_OK, intent);
                                finish();
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_select_any_reason_for_not_loadin), getResources().getString(R.string.ok), "", "", "");
                            }

                        }
                    }
                    else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.total_batches_entered_are_not_matching_with_the_selling_uom_try_entering_proper_values),
                                getResources().getString(R.string.ok), "", "", null);
                    }
                }
            }

        });
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
            if (!(Double.parseDouble(batch_list.get(i).getAdjQty())==0) || Double.parseDouble(batch_list.get(i).getAdjQty())==0) {
                return true;
            }
        }
        return false;
    }

    private void getItemData() {
//        try {

            ArrayList<BatchArrayList> model = LoadInBatchTableAdapter.getAllBatchDataLmd(ItemId, dspId,"Y",transType);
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
                data.setWeighingItem(weighingItem);
                batch_list.add(data); //saving data into arraylist

            }
            loadInBatchAdapter.notifyDataSetChanged(); //notify to the adapater

        if(weighingItem.equals("Y")){
            updateTotalDecimal();
        }
        else {
            updateTotal();

        }

//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }



    }

    private void initItemsRecylerView() {
//        try {
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            loadInBatchAdapter = new LoadInLmdBatchNewAdapter(this, batch_list, weighingItem, status, VanToVanFlag, reasonId);
            rvItems.setAdapter(loadInBatchAdapter);
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
    private void setSpinnerReason() {
        try {
        spReasonList.clear();
        ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("OBD");
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.select_reason_for_partial_load_in));
        spReasonList.add(dataModel);
        for (int i = 0; i < location.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(location.get(i).getId());
            if(languageManager.getLang().equals("en"))
                data.setName(location.get(i).getReason());
            else
                data.setName(location.get(i).getArabicReason());
            if (reasonId.equals(location.get(i).getId())) {
                pos = i + 1;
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
    //code for uom distribution on given uoms only

//    @Override
//    public void updateTotal() {
//        try {
//
//            int total = 0;
//            int adjTotal = 0;
//            int picQty = 0,picLowerQty=0;
//            int picQtyAdj = 0,picLowerQtyAdj=0;
//            for (int i = 0; i < batch_list.size(); i++) {
//                total = total + Integer.parseInt(batch_list.get(i).getLiQty());
//                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
//                batch_list.get(i).getLiQty();
//                if (status.equals("LD") || status.equals("ND") || VanToVanFlag.equals("TI")) {
//                        rlReason.setEnabled(false);
//                        sp_Reason.setEnabled(false);
//                        sp_Reason.setAlpha(0.5f);
//                        rlReason.setAlpha(0.5f);
//                }else {
//                    if (adjTotal > 0) {
//                        sp_Reason.setEnabled(true);
//                        sp_Reason.setAlpha(1f);
//                        rlReason.setAlpha(1f);
//                    } else {
//                        sp_Reason.setEnabled(false);
//                        sp_Reason.setAlpha(0.5f);
//                    }
//                }
//
//            }
//            tvTotal.setText(String.valueOf(total));
////         int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
////                picQty = total / uomUpc;
////                picLowerQty = total % uomUpc;
////                picQtyAdj = adjTotal / uomUpc;
////                picLowerQtyAdj = adjTotal % uomUpc;
//
//            String lUom,hUom;
//            if(reqQty.equals("0")){
//                if(Integer.parseInt(SysActualHqty)>0&&reqQty.equals("0")) {
//                    hUom = SysActualHuom;
//                }
//                else
//                hUom = "0";
//            }else {
//                hUom = reqUom;
//            }
//            if(reqLowerQty.equals("0")){
//                if (Integer.parseInt(SysActualLqty) > 0 && reqLowerQty.equals("0")) {
//                    lUom = SysActualLuom;
//                } else
//                lUom = "0";
//            }else {
//                lUom = reqLowerUom;
//            }
//
//
//            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//
//            if(reqQty.equals("0")){
//                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));
//                String[] returnArrayL = getLQtyDistribution(uomList, String.valueOf(total));
//                hloweruomqty = Integer.parseInt(returnArrayL[1]);
//                //hloweruomqty = ((hloweruomqty));
//                LowerUOMnameId = (returnArrayL[0]);
//                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);
//
//                String[] returnArrayLAdj = getLQtyDistribution(uomList, String.valueOf(adjTotal));
//                Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
//                //hloweruomqty = ((hloweruomqty));
//                AdjLowerUOMnameId = (returnArrayLAdj[0]);
//                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
//            }else {
//
//                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, hUom));
//
//
//                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
//                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuom(ItemId, lUom));
//
//                uomList.addAll(uomList1);
//
//                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(total));
//                higheruomqty = Integer.parseInt(returnArrayH[1]);
//                // picQty = ((higheruomqty));
//                HigherUOMnameId = (returnArrayH[0]);
//                HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayH[0]);
//
//                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//                hloweruomqty = Integer.parseInt(returnArrayL[1]);
//                //hloweruomqty = ((hloweruomqty));
//                LowerUOMnameId = (returnArrayL[0]);
//                LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayL[0]);
//
//
//                String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(adjTotal));
//                Adjhigheruomqty = Integer.parseInt(returnArrayHAdj[1]);
//                // picQty = ((higheruomqty));
//                AdjHigherUOMnameId = (returnArrayHAdj[0]);
//                AdjHigherUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayHAdj[0]);
//
//                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
//                Adjhloweruomqty = Integer.parseInt(returnArrayLAdj[1]);
//                //hloweruomqty = ((hloweruomqty));
//                AdjLowerUOMnameId = (returnArrayLAdj[0]);
//                AdjLowerUOMname = ItemsUOMTableAdapter.getSingleUomName(returnArrayLAdj[0]);
//            }
//
//
////
//            tvHUom.setVisibility(View.VISIBLE);
//            tvTotal.setVisibility(View.VISIBLE);
//            tvHUom.setText(HigherUOMname + " : ");
//            tvTotal.setText(String.valueOf(higheruomqty));
////        }
//
//            if (hloweruomqty == 0) {
//                tvLUom.setVisibility(View.GONE);
//                tvLUomVal.setVisibility(View.GONE);
//            } else {
//                tvLUom.setVisibility(View.VISIBLE);
//                tvLUomVal.setVisibility(View.VISIBLE);
//                tvLUom.setText(LowerUOMname + " : ");
//                tvLUomVal.setText(String.valueOf(hloweruomqty));
//            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }
//
////
//    }
@Override
public void updateTotal() {
    try {
        int total = 0;
        int adjTotal = 0;

        for (int i = 0; i < batch_list.size(); i++) {
            total += Integer.parseInt(batch_list.get(i).getLiQty());
            adjTotal += Integer.parseInt(batch_list.get(i).getAdjQty());

            if (status.equals("LD") || status.equals("ND") || VanToVanFlag.equals("TI")) {
                rlReason.setEnabled(false);
                sp_Reason.setEnabled(false);
                sp_Reason.setAlpha(0.5f);
                rlReason.setAlpha(0.5f);
            } else {
                if (adjTotal > 0) {
                    sp_Reason.setEnabled(true);
                    sp_Reason.setAlpha(1f);
                    rlReason.setAlpha(1f);
                } else {
                    sp_Reason.setEnabled(false);
                    sp_Reason.setAlpha(0.5f);
                }
            }
        }

        tvTotal.setText(String.valueOf(total));


            String hUom = (reqQty.equals("0") && Integer.parseInt(SysActualHqty) > 0) ? SysActualHuom : reqUom;
            String lUom = (reqLowerQty.equals("0") && Integer.parseInt(SysActualLqty) > 0) ? SysActualLuom : reqLowerUom;

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuomLMD(ItemId, hUom));
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithhuomLMD(ItemId, lUom));

            // --- TOTAL UOMs ---
            LinkedHashMap<String, Integer> uomBreakdown = getUomBreakdown(uomList, total);
            Iterator<Map.Entry<String, Integer>> it = uomBreakdown.entrySet().iterator();

            if (it.hasNext()) {
                Map.Entry<String, Integer> first = it.next();
                HigherUOMname = first.getKey();
                higheruomqty = first.getValue();
                HigherUOMnameId = ItemsUOMTableAdapter.getUomIDFromName(HigherUOMname);
            } else {
                HigherUOMname = "";
                higheruomqty = 0;
                HigherUOMnameId = "0";
            }

            if (it.hasNext()) {
                Map.Entry<String, Integer> second = it.next();
                LowerUOMname = second.getKey();
                hloweruomqty = second.getValue();
                LowerUOMnameId = ItemsUOMTableAdapter.getUomIDFromName(LowerUOMname);
            } else {
                LowerUOMname = "";
                hloweruomqty = 0;
                LowerUOMnameId = "0";
            }

            // --- ADJUSTED UOMs ---
            LinkedHashMap<String, Integer> adjBreakdown = getUomBreakdown(uomList, adjTotal);
            Iterator<Map.Entry<String, Integer>> itAdj = adjBreakdown.entrySet().iterator();

            if (itAdj.hasNext()) {
                Map.Entry<String, Integer> first = itAdj.next();
                AdjHigherUOMname = first.getKey();
                Adjhigheruomqty = first.getValue();
                AdjHigherUOMnameId = ItemsUOMTableAdapter.getUomIDFromName(AdjHigherUOMname);
            } else {
                AdjHigherUOMname = "";
                Adjhigheruomqty = 0;
                AdjHigherUOMnameId = "0";
            }

            if (itAdj.hasNext()) {
                Map.Entry<String, Integer> second = itAdj.next();
                AdjLowerUOMname = second.getKey();
                Adjhloweruomqty = second.getValue();
                AdjLowerUOMnameId = ItemsUOMTableAdapter.getUomIDFromName(AdjLowerUOMname);
            } else {
                AdjLowerUOMname = "";
                Adjhloweruomqty = 0;
                AdjLowerUOMnameId = "0";
            }


        // --- UI Updates ---
        tvHUom.setVisibility(View.VISIBLE);
        tvTotal.setVisibility(View.VISIBLE);
        tvHUom.setText(HigherUOMname);

        tvTotal.setText(String.valueOf(higheruomqty));

        if (hloweruomqty == 0) {
            tvLUom.setVisibility(View.GONE);
            tvLUomVal.setVisibility(View.GONE);
        } else {
            tvLUom.setVisibility(View.VISIBLE);
            tvLUomVal.setVisibility(View.VISIBLE);
            tvLUom.setText(LowerUOMname);
            tvLUomVal.setText(String.valueOf(hloweruomqty));
        }

    } catch (Exception ex) {
        ex.printStackTrace();
        StackTraceElement element = ex.getStackTrace()[0];
        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
        String fullMessage = String.valueOf(ex) + "\n" + location;
        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
    }

}


    private LinkedHashMap<String, Integer> getUomBreakdown(ArrayList<SpinnerDataModelUOM> uomList, int totalQty) {
        LinkedHashMap<String, Integer> result = new LinkedHashMap<>();

        // Sort by UPC descending (largest unit first)
        Collections.sort(uomList, (a, b) -> Integer.parseInt(b.getUpc()) - Integer.parseInt(a.getUpc()));

        for (SpinnerDataModelUOM uom : uomList) {
            int upc = Integer.parseInt(uom.getUpc());
            if (upc == 0) continue;

            int count = totalQty / upc;
            if (count > 0) {
                result.put(uom.getUomName(), count);
                totalQty = totalQty % upc;
            }
        }

        return result;
    }
    private LinkedHashMap<String, Double> getUomBreakdownDb(ArrayList<SpinnerDataModelUOM> uomList, double totalQty) {
        LinkedHashMap<String, Double> result = new LinkedHashMap<>();

        // Sort by UPC descending (largest unit first)
        Collections.sort(uomList, (a, b) -> Integer.parseInt(b.getUpc()) - Integer.parseInt(a.getUpc()));

        for (SpinnerDataModelUOM uom : uomList) {
            int upc = Integer.parseInt(uom.getUpc());
            if (upc == 0) continue;

            double count = Math.floor(totalQty / upc); // how many full units fit
            if (count > 0) {
                result.put(uom.getUomName(), count);
                totalQty = totalQty % upc; // remainder (still double)
            }
        }

        // If anything left after all UOMs, keep as smallest unit
        if (totalQty > 0) {
            result.put("Remaining", totalQty);
        }

        return result;
    }
    @Override
//
    public void updateTotalDecimal() {
        try {
            double total = 0;
            double adjTotal = 0;

            for (int i = 0; i < batch_list.size(); i++) {
                total += Double.parseDouble(batch_list.get(i).getLiQty());
                adjTotal += Double.parseDouble(batch_list.get(i).getAdjQty());

                if (status.equals("LD") || status.equals("ND") || VanToVanFlag.equals("TI")) {
                    rlReason.setEnabled(false);
                    sp_Reason.setEnabled(false);
                    sp_Reason.setAlpha(0.5f);
                    rlReason.setAlpha(0.5f);
                } else {
                    if (adjTotal > 0) {
                        sp_Reason.setEnabled(true);
                        sp_Reason.setAlpha(1f);
                        rlReason.setAlpha(1f);
                    } else {
                        sp_Reason.setEnabled(false);
                        sp_Reason.setAlpha(0.5f);
                    }
                }
            }

           // tvTotal.setText(String.valueOf(total));
            tvTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", total));

            String uomId =RouteItemsTableAdapter.getBaseUom(ItemId);
            // upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
            uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
            if (reqUom.equals(uomId)) {
                higheruomqtyDb = total;
                HigherUOMname = uomName;
                HigherUOMnameId = uomId;

                hloweruomqtyDb = 0;
                LowerUOMname = "";
                LowerUOMnameId = "";

                AdjhigheruomqtyDb = adjTotal;
                AdjHigherUOMname = uomName;
                AdjHigherUOMnameId = uomId;

                AdjhloweruomqtyDb = 0;
                AdjLowerUOMname = "";
                AdjLowerUOMnameId = "";
            } else {

                double upcDb = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqUom));
                double value = total / upcDb;

//                if (isDecimal.equals("Y")) {
//                    picQty = value;
//                } else {
//                    picQty = (int) value;
//                }
                double valueAdj = adjTotal / upcDb;

//                if (isDecimal.equals("Y")) {
//                    picQtyAdj = valueAdj;
//                } else {
//                    picQtyAdj = (int) valueAdj;
//                }
                higheruomqtyDb = value;
                HigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
                HigherUOMnameId = reqUom;
                hloweruomqtyDb = 0;
                LowerUOMname = "";
                LowerUOMnameId = "";

                AdjhigheruomqtyDb = valueAdj;
                AdjHigherUOMname = ItemsUOMTableAdapter.getUomNameFromID(reqUom);
                AdjHigherUOMnameId = reqUom;

                AdjhloweruomqtyDb = 0;
                AdjLowerUOMname = "";
                AdjLowerUOMnameId = "";

            }
            // --- UI Updates ---
            tvHUom.setVisibility(View.VISIBLE);
            tvTotal.setVisibility(View.VISIBLE);
            tvHUom.setText(HigherUOMname);


        // tvTotal.setText(String.valueOf(higheruomqtyDb));
            tvTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", higheruomqtyDb));


        if (hloweruomqtyDb == 0) {
                tvLUom.setVisibility(View.GONE);
                tvLUomVal.setVisibility(View.GONE);
            } else {
                tvLUom.setVisibility(View.VISIBLE);
                tvLUomVal.setVisibility(View.VISIBLE);
                tvLUom.setText(LowerUOMname);
                tvLUomVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", hloweruomqtyDb));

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
            initItemsRecylerView();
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

    public Boolean getTotalBatchQty() {
        if(weighingItem.equals("Y")){
            double adjTotal=0;

            for (int i = 0; i < batch_list.size(); i++) {
                adjTotal = adjTotal + Double.parseDouble(batch_list.get(i).getAdjQty());
            }
            if(adjTotal==0){
                return true;
            }
            else {

                double totalQty = 0;
                double uomUPCH;
                double uomUPCL;
                String Huom, Luom;
                if (reqQty.equals("0")) {
                    if (Double.parseDouble(SysActualHqty) > 0 && reqQty.equals("0")) {
                        Huom = SysActualHuom;
                    } else
                        Huom = "0";
                } else {
                    Huom = reqUom;
                }
                if (reqLowerQty.equals("0")) {
                    if (Double.parseDouble(SysActualLqty) > 0 && reqLowerQty.equals("0")) {
                        Luom = SysActualLuom;
                    } else
                        Luom = "0";
                } else {
                    Luom = reqLowerUom;
                }
                uomUPCH = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, Huom));
//        uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom));
                uomUPCL = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, Luom));
                for (int i = 0; i < batch_list.size(); i++) {
                    totalQty = totalQty + Double.parseDouble(batch_list.get(i).getLiQty());
                }
                if (uomUPCH > 0 && totalQty % uomUPCH == 0) {
//            int rem = totalQty / uomUPCH ;
//            int l =totalQty-(rem * uomUPCL);
//            if (l % uomUPCL == 0)
                    return true;
//            else
//                return false;
                }
                if (uomUPCL > 0 && totalQty % uomUPCL == 0) {
//            int rem = totalQty / uomUPCH ;
//            int l =totalQty-(rem * uomUPCL);
//            if (l % uomUPCL == 0)
                    return true;
//            else
//                return false;
                } else {
                    if (reqLowerQty.equals("0"))
                        return false;
                    else {
                        if (reqQty.equals("0")) {
                            double rem = totalQty % uomUPCL;
                            if (rem == 0)
                                return true;
                            else
                                return false;
                        } else {
                            double rem = totalQty % uomUPCH;
                            if (rem % uomUPCL == 0)
                                return true;
                            else
                                return false;
                        }
                    }
                }

            }
        }
        else {
            int adjTotal = 0;

            for (int i = 0; i < batch_list.size(); i++) {
                adjTotal = adjTotal + Integer.parseInt(batch_list.get(i).getAdjQty());
            }
            if (adjTotal == 0) {
                return true;
            } else {

                int totalQty = 0;
                int uomUPCH;
                int uomUPCL;
                String Huom, Luom;
                if (reqQty.equals("0")) {
                    if (Integer.parseInt(SysActualHqty) > 0 && reqQty.equals("0")) {
                        Huom = SysActualHuom;
                    } else
                        Huom = "0";
                } else {
                    Huom = reqUom;
                }
                if (reqLowerQty.equals("0")) {
                    if (Integer.parseInt(SysActualLqty) > 0 && reqLowerQty.equals("0")) {
                        Luom = SysActualLuom;
                    } else
                        Luom = "0";
                } else {
                    Luom = reqLowerUom;
                }
                uomUPCH = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, Huom));
//        uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, reqLowerUom));
                uomUPCL = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, Luom));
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
                }
                if (uomUPCL > 0 && totalQty % uomUPCL == 0) {
//            int rem = totalQty / uomUPCH ;
//            int l =totalQty-(rem * uomUPCL);
//            if (l % uomUPCL == 0)
                    return true;
//            else
//                return false;
                } else {
                    if (reqLowerQty.equals("0"))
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
    }


}