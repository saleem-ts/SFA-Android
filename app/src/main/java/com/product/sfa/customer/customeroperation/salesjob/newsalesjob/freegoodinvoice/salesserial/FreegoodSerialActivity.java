package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice.salesserial;

import android.annotation.TargetApi;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice.salesbatch.FreeGoodBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice.salesbatch.FreeGoodSerialAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice.salesbatch.FreeGoodSerialTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesSerialAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesSerialList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesSerialTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice.salesbatch.serialListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.loadindetails.StockSerialTableAdapter;
import com.product.sfa.merchandising.ItemPricing.PriceChangeDataModel;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.promotion.PromotionListItemActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialAdjustTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialSalesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class FreegoodSerialActivity extends AppCompact implements BatchTotal, serialListener,CustomAlertDialogOld.OnAlertButtonClickListeners{
    ImageView ivBack;
    RelativeLayout rlBack,rlLowerUom,rlHigherUom;
    TextView tvActivityTitle,tvSpec, tvNoData,tvItemCode,tvItemName,tvVanStockHuomName,tvVanStockLuomName,tvVanStockHuomQty,tvVanStockLUomQty, tvTotalPc,tvMinVal,tvMaxVal,tvHSellingPrice;
    TextView tvHUomPriceRange,tvTotalAmount,tvSelHiCs,etHigherPrice,etCaseQty,tvLSellingPrice,tvLUomPriceRange,tvSelHiPc,etLowerPrice,etPieceQty,tvPriceUpdateRange;
    TextView tvMustSell,tvPromo,tvHigherUom,tvLowerUom;
    TextView etHigherUom,etLowerUom;
    View albView;
    CardView cvCase,cvPiece,cvPromoDetail;
    Button btnConfirm;
    ImageView iv_un_checked;
    String Checked  = "N";
    String itemId,itemCode,itemName,Index,Type,sysHuomName,sysHuomId,sysHqty,sysLuom,sysLuomId,sysLqty,totalPiece,lowerUpc,higherUpc,
            isPage,vanStockHuom,vanStockLuom,vanStockHqty,vanStockLqty,totalCount,hLimit,lLimit,totEnteredPc,customerId,payType,item_image,
            mustsell,promo,hUomUpc="",lUomUpc="",HStokId,HStokName,HStock,LStokId,LStokName,LStock;
    Spinner spHigherUom,spLowerUom;
    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spLUomList = new ArrayList<>();
    SpinnerAdapterUOM spHUomAdapter;
    SpinnerAdapterUOM spLUomAdapter;
    ImageView rlHigherPlusIv,rlHigherMinusIv;
    ImageView ivHigherPlus,ivHigherMinus,ivLowerPlus,ivLowerMinus;
    ImageView rlLowerPlusIv,rlLowerMinusIv,ivImage;
    boolean hUomFlag = false,lUomFlag=false;
    LinearLayout liHigherPlusIv,liHigherMinusIv,liLowerPlusIv,liLowerMinusIv;
    double hPrice,lPrice;
    double csHuomHigherPercent=0.0,csHuomLowerPercent=0.0,csLuomHigherPercent=0.0,csLuomLowerPercent=0.0;
    TextView  tvTotalCaseQty ,
            tvTotalPieceQty ,
            tvTotalCount ;
    int totalCount1=0;
    private ArrayList<BatchArrayList> serial_batch_List = new ArrayList<>();
    private ArrayList<BatchArrayList> serial_batch_List_done = new ArrayList<>();
    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    String AdjHigherUOMname =" ",AdjHigherUOMnameId =" ",dspId,reasonId="";
    String AdjLowerUOMname =" ",AdjLowerUOMnameId =" ";
    int Adjhigheruomqty;
    int Adjhloweruomqty ;
    int higheruomqty;
    int hloweruomqty;
    String HigherUOMname =" ",weighingItem,sysHUomName,sysHQty,sysLUom,sysLQty,approvalStatus;
    String LowerUOMname =" ",totalPieceFOC,lineNumber,qtyAddedStatus="";
    RecyclerView rvItems;
    TextView tvHigherDelQty,tvHDelUom,tvLDelUom,tvLDelUomVal;
    RelativeLayout rlHeaader;
    private FreeGoodSerialAdapter serial_batch_Adapter;
    LanguageManager languageManager;
    //
    String HigherUOMnameAdj =" ",sysHigherQty,sysLowerQty,sysHigherUom,sysLowerUom,sysHigherUomName;
    String HigherUOMnameid =" ",HigherUOMnameidAdj =" ";
    String LowerUOMnameAdj =" ";
    String LowerUOMnameid =" ",LowerUOMnameidAdj =" ";
    int higheruomqtyAdj;
    int hloweruomqtyAdj;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            SalesBatchTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            PriceChangeTempTableAdapter.init(this);
            PromotionTableAdapter.init(this);
            SalesSerialTableAdapter.init(this);
            StockSerialTableAdapter.init(this);
            TempSerialReturnTableAdapter.init(this);
            TempSerialSalesTableAdapter.init(this);
            TemporarySalesRequestTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            setContentView(R.layout.activity_freegood_serial);
            TempSerialReturnTableAdapter.deleteDetail();
            getIntentValues();
            cast();
            initValuesToViews();

            TempSerialSalesTableAdapter.deleteDetail();
            if (!(SalesBatchTableAdapter.getCount(itemId, "FC") > 0)) {
                ArrayList<BatchArrayList> list = StockBatchTableAdapter.getAllBatchDataAllForSerialFC(itemId, "S");
                SalesBatchTableAdapter.insertAllBatchData(list);
            }


            ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllBatchDataNewcheckedData(itemId, "S", "FC");
            TempSerialSalesTableAdapter.insertAllBatchDataUpdatedFOC(model1);

            iv_un_checked.setEnabled(false);
            iv_un_checked.setAlpha(0.5f);
            Checked = "N";
            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));

            initItemsRecylerView(0);

            listeners();
            rvItems.scrollToPosition(0);
            getRequestHeaderDataPagination(1, "normal");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }



    }
    @Override
    protected void onResume() {
        super.onResume();

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("ItemId")) {
            itemId = getIntent().getStringExtra("ItemId");
            itemCode = getIntent().getStringExtra("ItemCode");
            itemName = getIntent().getStringExtra("ItemName");
            item_image = getIntent().getStringExtra("item_image");
            Index= getIntent().getStringExtra("Index");
            Type= getIntent().getStringExtra("Type");
            sysHuomName= getIntent().getStringExtra("sysHuomName");
            sysHuomId= getIntent().getStringExtra("sysHuomId");
            sysHqty= getIntent().getStringExtra("sysHQty");
            sysLuom= getIntent().getStringExtra("sysLuom");
            sysLuomId= getIntent().getStringExtra("sysLuomId");
            sysLqty= getIntent().getStringExtra("sysLQty");
            totalPiece= getIntent().getStringExtra("totalPiece");
            lowerUpc= getIntent().getStringExtra("lowerUpc");
            higherUpc= getIntent().getStringExtra("higherUpc");
            isPage= getIntent().getStringExtra("isPage");
            vanStockHuom= getIntent().getStringExtra("vanStockHuom");
            vanStockLuom= getIntent().getStringExtra("vanStockLuom");
            vanStockHqty= getIntent().getStringExtra("vanStockHqty");
            vanStockLqty= getIntent().getStringExtra("vanStockLqty");
            totalCount= getIntent().getStringExtra("totalCount");
            totEnteredPc= getIntent().getStringExtra("totEnteredPc");
            customerId= getIntent().getStringExtra("customerId");
            payType= getIntent().getStringExtra("payType");
            weighingItem= getIntent().getStringExtra("weighingItem");
            mustsell= getIntent().getStringExtra("mustsell");
            promo= getIntent().getStringExtra("promo");

            totalPieceFOC = (getIntent().getStringExtra("totalPieceFOC"));
            HStokId = (getIntent().getStringExtra("HStokId"));
            HStokName = (getIntent().getStringExtra("HStokName"));
            HStock = (getIntent().getStringExtra("HStock"));
            LStokId = (getIntent().getStringExtra("LStokId"));
            LStokName = (getIntent().getStringExtra("LStokName"));
            LStock = (getIntent().getStringExtra("LStock"));

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        itemId = savedInstanceState.getString("ItemId");
        itemCode = savedInstanceState.getString("ItemCode");
        itemName = savedInstanceState.getString("ItemName");
        item_image = savedInstanceState.getString("item_image");
        Type = savedInstanceState.getString("Type");
        sysHuomName = savedInstanceState.getString("sysHuomName");
        sysHuomId = savedInstanceState.getString("sysHuomId");
        sysHqty = savedInstanceState.getString("sysHQty");
        sysLuom = savedInstanceState.getString("sysLuom");
        sysLuomId = savedInstanceState.getString("sysLuomId");
        sysLqty = savedInstanceState.getString("sysLQty");
        totalPiece = savedInstanceState.getString("totalPiece");
        lowerUpc = savedInstanceState.getString("lowerUpc");
        higherUpc = savedInstanceState.getString("higherUpc");
        isPage = savedInstanceState.getString("isPage");
        vanStockHuom = savedInstanceState.getString("vanStockHuom");
        vanStockLuom = savedInstanceState.getString("vanStockLuom");
        vanStockHqty = savedInstanceState.getString("vanStockHqty");
        vanStockLqty = savedInstanceState.getString("vanStockLqty");
        totalCount = savedInstanceState.getString("totalCount");
        totEnteredPc = savedInstanceState.getString("totEnteredPc");
        customerId = savedInstanceState.getString("customerId");
        payType = savedInstanceState.getString("payType");
        mustsell= getIntent().getStringExtra("mustsell");
        promo= getIntent().getStringExtra("promo");

    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("ItemId", itemId);
        outState.putString("ItemCode", itemCode);
        outState.putString("ItemName", itemName);
        outState.putString("item_image", item_image);
        outState.putString("Index", Index);
        outState.putString("Type", Type);
        outState.putString("sysHuomName", sysHuomName);
        outState.putString("sysHuomId", sysHuomId);
        outState.putString("sysHQty", sysHqty);
        outState.putString("sysLuom", sysLuom);
        outState.putString("sysLuomId", sysLuomId);
        outState.putString("sysLQty", sysLqty);
        outState.putString("totalPiece", totalPiece);
        outState.putString("lowerUpc", lowerUpc);
        outState.putString("higherUpc", higherUpc);
        outState.putString("isPage", isPage);
        outState.putString("vanStockHuom", vanStockHuom);
        outState.putString("vanStockLuom", vanStockLuom);
        outState.putString("vanStockHqty", vanStockHqty);
        outState.putString("vanStockLqty", vanStockLqty);
        outState.putString("totalCount", totalCount);
        outState.putString("totEnteredPc", totEnteredPc);
        outState.putString("customerId", customerId);
        outState.putString("payType",payType);
        outState.putString("mustsell",mustsell);
        outState.putString("promo",promo);
    }
    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            iv_un_checked = findViewById(R.id.iv_un_checked);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvItemCode = findViewById(R.id.tv_transaction_id);
            tvItemName = findViewById(R.id.tv_item_name);
            tvVanStockHuomName = findViewById(R.id.tv_cs);
            tvVanStockLuomName = findViewById(R.id.tv_pc);
            tvVanStockHuomQty = findViewById(R.id.tv_cs_value);
            tvVanStockLUomQty = findViewById(R.id.tv_pc_value);
            tvTotalPc = findViewById(R.id.tv_total_pc);
            etHigherPrice = findViewById(R.id.update_price_value);
            etCaseQty = findViewById(R.id.et_qty);
            languageManager = new LanguageManager(this);
            etPieceQty = findViewById(R.id.et_qty_pc);
            tvNoData = findViewById(R.id.tv_nodata);
            cvCase = findViewById(R.id.cv_spinner1);
            cvPiece = findViewById(R.id.cv_spinner2);
            tvPriceUpdateRange = findViewById(R.id.tv_price_update_range);
            spHigherUom = findViewById(R.id.sp_cs_Free_gud_adapter);
            spLowerUom = findViewById(R.id.sp_pc_Free_gud_adapter);
            rlHigherMinusIv = findViewById(R.id.iv_case_minus);
            rlHigherPlusIv = findViewById(R.id.iv_case_plus);
            rlLowerMinusIv = findViewById(R.id.iv_piece_minus);
            rlLowerPlusIv = findViewById(R.id.iv_piece_plus);
            rlLowerUom = findViewById(R.id.ll_return_qty2);

            tvTotalAmount = findViewById(R.id.rv_total_amount_value);
            btnConfirm = findViewById(R.id.btn_done_dispatch_edit);
            spHUomList = new ArrayList<>();
            spLUomList = new ArrayList<>();
            tvTotalCaseQty = findViewById(R.id.tv_total_case_qty);
            tvTotalPieceQty = findViewById(R.id.tv_total_piece_qty);
            tvTotalCount = findViewById(R.id.tv_total_qty);
            tvSpec = findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvHigherDelQty = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvHDelUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvLDelUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvLDelUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
            rlHeaader = findViewById(R.id.layout9);
            cvPromoDetail = findViewById(R.id.cv_promo_details);
            ivImage = findViewById(R.id.iv_item);
            tvMustSell = findViewById(R.id.tv_mustsell_serial_loadin_details_adapter);
            tvPromo = findViewById(R.id.tv_promo_serial_loadin_details_adapter);
            tvHigherUom = findViewById(R.id.tv_H_uom_name);
            tvLowerUom = findViewById(R.id.tv_piece_uom_name);
            progressBar = new ProgressBar(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }
    private void initValuesToViews() {
        try {
            tvActivityTitle.setText(R.string.item_detail);
            tvItemCode.setText(itemCode);
            tvItemName.setText(itemName);
            tvVanStockHuomName.setText(HStokName);
            tvVanStockLuomName.setText(LStokName);
            tvVanStockHuomQty.setText(" : " + HStock);
            tvVanStockLUomQty.setText(" : " + LStock);
            tvTotalPc.setText("(" + totEnteredPc + "/" + totalCount + ")");
            tvHigherUom.setText(sysHigherUom);
            tvLowerUom.setText(sysLuom);
            etCaseQty.setText(sysHqty);
            etPieceQty.setText(sysLqty);
            hLimit = RouteItemsTableAdapter.getPrdHigherPercent(itemId);
            lLimit = RouteItemsTableAdapter.getPrdLowerPercent(itemId);
            if (Type.equals("Y") || Type.equals("S")) {
                tvSpec.setVisibility(View.VISIBLE);
                rlHeaader.setVisibility(View.VISIBLE);

            } else {
                tvSpec.setVisibility(View.GONE);
                rlHeaader.setVisibility(View.GONE);

            }
//        if(!item_image.equals("")) {
//            Picasso.get().load(item_image).into(ivImage);
//        }else {
//            ivImage.setImageDrawable(getResources().getDrawable(R.drawable.image,null) );
//
//        }
//        if(mustsell.equals("Y")){
//            tvMustSell.setVisibility(View.VISIBLE);
//        }else{
//            tvMustSell.setVisibility(View.INVISIBLE);
//        }
//        if(promo.equals("0")){
//            tvPromo.setVisibility(View.INVISIBLE);
//        }else{
//            tvPromo.setVisibility(View.VISIBLE);
//        }
            uomList.clear();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(itemId, customerId, payType));
            setHigherUomSpinner();
            updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void updateTotalPieces(String higherqty,String lowerQty){
        try {
            int totalQty = 0, totalQtyLower = 0;
            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
            if (!higherqty.equals("") && Integer.parseInt(higherqty) > 0) {
                totalQty = Integer.parseInt(higherqty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));


                tvTotalCaseQty.setVisibility(View.VISIBLE);

                tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty);

                if (sysHuomId.equals(uomId)) {

                    tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty);
                } else {

                    tvTotalCaseQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " - " + higherqty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + higherqty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHuomId) + " = " + String.valueOf(totalQty) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


                }
            } else {
                tvTotalCaseQty.setVisibility(View.GONE);
            }
            if (!lowerQty.equals("") && Integer.parseInt(lowerQty) > 0) {
                totalQtyLower = Integer.parseInt(lowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId));


                tvTotalPieceQty.setVisibility(View.VISIBLE);

                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty);


                tvTotalPieceQty.setText(ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " - " + lowerQty + " " + "(" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLuomId) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "    " + lowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLuomId) + " = " + String.valueOf(totalQtyLower) + "" + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");

            } else {
                tvTotalPieceQty.setVisibility(View.GONE);
            }
            totalCount1 = totalQty + totalQtyLower;
            if (totalCount1 > 0) {
                tvTotalCount.setVisibility(View.VISIBLE);
                tvTotalCount.setText(getResources().getString(R.string.total_qty_hyphen) + String.valueOf(totalCount1));
            } else {
                tvTotalCount.setVisibility(View.GONE);
            }

            initItemsRecylerView(totalCount1);
            Log.d("etHigherUom", String.valueOf(etCaseQty.getText()));
            Log.d("etLowerUom", String.valueOf(etPieceQty.getText()));
            if ((String.valueOf(etCaseQty.getText()).equals("0") || String.valueOf(etCaseQty.getText()).equals("")) && (String.valueOf(etPieceQty.getText()).equals("") || String.valueOf(etPieceQty.getText()).equals("0")))
                getRequestHeaderDataPagination(1, "normal");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initItemsRecylerView(int totalQty) {
        try {
            int hQty, lQty;
            if (etCaseQty.getText().toString().equals("")) {
                hQty = 0;
            } else {
                hQty = Integer.parseInt(etCaseQty.getText().toString());
            }
            if (etPieceQty.getText().toString().equals("")) {
                lQty = 0;
            } else {
                lQty = Integer.parseInt(etPieceQty.getText().toString());
            }
            if (hQty > 0 || lQty > 0) {
                qtyAddedStatus = "Y";
                iv_un_checked.setEnabled(true);
                iv_un_checked.setAlpha(1.0f);
            } else {
                qtyAddedStatus = "N";
                iv_un_checked.setEnabled(false);
                iv_un_checked.setAlpha(0.5f);
                TempSerialSalesTableAdapter.deleteDetail();
            }

            rvItems = findViewById(R.id.rv_items);
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            serial_batch_Adapter = new FreeGoodSerialAdapter(this, serial_batch_List, "", isPage, qtyAddedStatus, totalQty);
            rvItems.setAdapter(serial_batch_Adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
    protected void onDestroy() {
        if (progressBar != null && progressBar.isShowing()) {
            progressBar.dismiss();
        }
        super.onDestroy();
    }

    private void getRequestHeaderDataPagination(int count,String type) {
        try {

            if (type.equals("normal")) {
                serial_batch_List.clear();
            }
            ArrayList<BatchArrayList> modelNew = SalesBatchTableAdapter.getAllBatchDataPaginationSerialforFoc(itemId, count);
            if (modelNew.size() > 0) {
                for (int i = 0; i < modelNew.size(); i++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(modelNew.get(i).getBatch_Code());
                    data.setBatch_Date(modelNew.get(i).getBatch_Date());
                    data.setChecked(modelNew.get(i).getChecked());
                    data.setDspSerialId(modelNew.get(i).getDspSerialId());
                    data.setTransType(modelNew.get(i).getTransType());
                    data.setLiQty(modelNew.get(i).getLiQty());
                    data.setItemId(modelNew.get(i).getItemId());

                    serial_batch_List.add(data);
                }
                serial_batch_Adapter.notifyDataSetChanged();
                updateTotal();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getItemData() {
        serial_batch_List.clear();
        try{
        ArrayList<BatchArrayList> modelNew = SalesBatchTableAdapter.getAllBatchDataSerialforFoc(itemId);
        if(modelNew.size()>0) {
            for (int i = 0; i < modelNew.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(modelNew.get(i).getBatch_Code());
                data.setBatch_Date(modelNew.get(i).getBatch_Date());
                data.setChecked(modelNew.get(i).getChecked());
                data.setDspSerialId(modelNew.get(i).getDspSerialId());
                data.setTransType(modelNew.get(i).getTransType());
                data.setLiQty(modelNew.get(i).getLiQty());
                serial_batch_List.add(data);
            }
            serial_batch_Adapter.notifyDataSetChanged();
            updateTotal();
        }
        else {
            ArrayList<BatchArrayList> list = StockBatchTableAdapter.getAllBatchDataForSerialFoc(itemId,"S");
            for (int i = 0; i < list.size(); i++) {
                BatchArrayList model = new BatchArrayList();
                model.setBatch_Code(list.get(i).getBatch_Code());
                model.setBatch_Date(list.get(i).getBatch_Date());
                model.setChecked(list.get(i).getIsChecked());
                model.setSpec(list.get(i).getSpec());
                model.setItemId(itemId);
             //   model.setTransType("FC");
                model.setDspSerialId(list.get(i).getDspSerialId());
                model.setLiQty("0");
                if (!list.get(i).getLiQty().equals("0"))
                serial_batch_List.add(model);
            }
            SalesBatchTableAdapter.insertAllBatchData(serial_batch_List);


            serial_batch_Adapter.notifyDataSetChanged();
        }

        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private String getStatus() {
        // if qty is adjusted status should be 'D', if no qty is altered status should be 'LD'
        String flag = "N";
        try {
            for (int i = 0; i < serial_batch_List.size(); i++) {
                if (serial_batch_List.get(i).getChecked().equals("Y")) {
                    flag = "Y";
                    break;
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        return flag;
    }


    @Override
    public void updateTotal() {
        try {
            String uomName = "";
            int adjTotal = 0;
            int hQty = 0,lQty=0;

            if(etCaseQty.getText().toString().equals("")){
                hQty=1;
                higheruomqty=0;
            }
            if(etPieceQty.getText().toString().equals("")){
                lQty=1;
                hloweruomqty=0;
            }
            int adj= TempSerialSalesTableAdapter.getCountNew(itemId);
            Integer totalFinal = (totalCount1)-adj;
            Integer totalAdj = adj;



            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemId));
            String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
            //upc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(ItemId, uomId);
            uomName = ItemsUOMTableAdapter.getSingleUomName(uomId);
            if (sysHuomId.equals(uomId)) {
                higheruomqty = totalAdj;
                HigherUOMname = uomName;
                HigherUOMnameid = uomId;

                hloweruomqty = 0;
                LowerUOMname = "";
                LowerUOMnameid = "";

                Adjhigheruomqty = adjTotal;
                AdjHigherUOMname = uomName;
                AdjHigherUOMnameId = uomId;

                Adjhloweruomqty = 0;
                AdjLowerUOMname = "";
                AdjLowerUOMnameId = "";
//                if (hloweruomqty > 0) {
//                    tvHDelUom.setVisibility(View.VISIBLE);
//                    tvHDelUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
//                } else {
//                    tvHDelUom.setVisibility(View.VISIBLE);
//                    tvHDelUom.setText(HigherUOMname + ":" + higheruomqty);
//                }
            } else {

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalAdj));
                higheruomqty = Integer.parseInt(returnArrayH[1]);
                HigherUOMname = returnArrayH[3];
                HigherUOMnameid = returnArrayH[0];
                hUomUpc = returnArrayH[4];

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                hloweruomqty = Integer.parseInt(returnArrayL[1]);
                LowerUOMname = returnArrayL[3];
                LowerUOMnameid = returnArrayL[0];
                lUomUpc=returnArrayL[4];
//                if (hloweruomqty > 0) {
//                    tvHDelUom.setVisibility(View.VISIBLE);
//                    tvHDelUom.setText(HigherUOMname + ":" + higheruomqty + " " + LowerUOMname + ":" + hloweruomqty);
//                } else {
//                    tvHDelUom.setVisibility(View.VISIBLE);
//                    tvHDelUom.setText(HigherUOMname + ":" + higheruomqty);
//                }
                //tvPcCount.setVisibility(View.GONE);
                String[] returnArrayHAdj = getQtyDistribution(uomList, String.valueOf(totalAdj));
                higheruomqtyAdj = Integer.parseInt(returnArrayHAdj[1]);
                HigherUOMnameAdj = returnArrayHAdj[3];
                HigherUOMnameidAdj = returnArrayHAdj[0];

                String[] returnArrayLAdj = getLQtyDistribution(uomList, returnArrayHAdj[2]);
                hloweruomqtyAdj = Integer.parseInt(returnArrayLAdj[1]);
                LowerUOMnameAdj = returnArrayLAdj[3];
                LowerUOMnameidAdj = returnArrayLAdj[0];
            }

            if (higheruomqty==0|| hQty==1){
                tvHDelUom.setVisibility(View.GONE);
                tvHigherDelQty.setVisibility(View.GONE);
            }
            else{
                tvHDelUom.setVisibility(View.VISIBLE);
                tvHigherDelQty.setVisibility(View.VISIBLE);
                if(languageManager.getLang().equals("en"))
                    tvHDelUom.setText(HigherUOMname + " : ");
                else
                    tvHDelUom.setText( " : "+ HigherUOMname);

                tvHigherDelQty.setText(String.valueOf(higheruomqty));
            }
            if (hloweruomqty == 0|| lQty==1) {
                tvLDelUom.setVisibility(View.GONE);
                tvLDelUomVal.setVisibility(View.GONE);
            } else {
                tvLDelUom.setVisibility(View.VISIBLE);
                tvLDelUomVal.setVisibility(View.VISIBLE);
                if(languageManager.getLang().equals("en"))
                    tvLDelUom.setText(LowerUOMname + " : ");
                else
                    tvLDelUom.setText( " : "+ LowerUOMname);
                tvLDelUomVal.setText(String.valueOf(hloweruomqty));
            }


        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void updateTotalDecimal() {

    }

    private void setHigherUomSpinner() {
        try {
            spHUomList.clear();
            spHUomList.addAll(uomList);
            int pos = -1;
            for (int i = 0; i < uomList.size(); i++) {
                if (sysHuomId.equals(uomList.get(i).getUomID())) {
                    pos = i;
                }
            }
            spHUomAdapter = new SpinnerAdapterUOM(this, spHUomList);
            spHigherUom.setAdapter(spHUomAdapter);
            if (pos != -1) {
                spHigherUom.setSelection(pos);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void listeners() {
        try {
            rlBack.setOnClickListener(v -> {

                finish();

            });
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
                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));


//                                SalesBatchTableAdapter.UpdateCheckedStatus(itemId,"S",Checked,"FC");
                                    ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllBatchData(itemId, "S");
                                    TempSerialSalesTableAdapter.insertAllBatchDataUpdatedFOC(model1);
//                                for (int i = 0; i < serial_batch_List.size(); i++) {
//                                    BatchArrayList model = serial_batch_List.get(i);
//                                    model.setChecked("N");
//                                }
                                    serial_batch_List.forEach(model -> model.setChecked("Y"));
                                    serial_batch_Adapter.notifyDataSetChanged();


                                    checkedCount();
                                    updateTotal();
                                } finally {
                                    // Hide ProgressBar after execution
                                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                        progressBar.dismiss();
                                    }
                                }
                                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                    progressBar.dismiss();
                                }
                            }, 500); // Optional delay


                        } else {
                            if (!(isFinishing()) && !progressBar.isShowing()) {
                                progressBar.setCancelable(false);
                                progressBar.show();
                            }
                            new Handler().postDelayed(() -> {
                                try {

                                    Checked = "N";
                                    iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));


//                                SalesBatchTableAdapter.UpdateCheckedStatus(itemId,"S",Checked,"FC");
                                    //ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllBatchData(itemId,"S");
                                    TempSerialSalesTableAdapter.deleteDetail();
//                                for (int i = 0; i < serial_batch_List.size(); i++) {
//                                    BatchArrayList model = serial_batch_List.get(i);
//                                    model.setChecked("Y");
//                                }
                                    serial_batch_List.forEach(model -> model.setChecked("N"));

                                    serial_batch_Adapter.notifyDataSetChanged();
                                    checkedCount();
                                    updateTotal();
                                } finally {
                                    // Hide ProgressBar after execution
                                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                        progressBar.dismiss();
                                    }
                                }
                                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                    progressBar.dismiss();
                                }
                            }, 500); // Optional delay


                        }

//                        else {
//
//                            Checked = "N";
//                            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
//                            ArrayList<SerialBatchDataModel> list = new ArrayList<>();
//                            for (int i = 0; i < serial_batch_List.size(); i++) {
//                                BatchArrayList model = serial_batch_List.get(i);
//                                model.setChecked("N");
//                                TempSerialSalesTableAdapter.insertAllBatchData(itemId,serial_batch_List.get(i).getBatch_Code(),serial_batch_List.get(i).getDspSerialId());
//                            }
//
//                            serial_batch_Adapter.notifyDataSetChanged();
//                            checkedCount();
//                            updateTotal();
//                        }
                    } catch (Exception e) {
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
                    }
                }
            });
            rlHigherPlusIv.setOnClickListener(v -> {
                etCaseQty.clearFocus();
                if (etCaseQty.getText().length() > 0) {
                    int val = Integer.parseInt(etCaseQty.getText().toString());
                    if (etPieceQty.getText().length() > 0) {
                        int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
                        int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                        if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= vsPieceVal)) {

                            int focvsPieceVal = Integer.parseInt(totalPieceFOC) - (pieceVal * Integer.parseInt(lowerUpc));
                            if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= focvsPieceVal)) {
                                val = val + 1;
                                sysHqty = String.valueOf(val);
                                etCaseQty.setText(String.valueOf(val));
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_than_Assigned_FreeGood),
                                        getResources().getString(R.string.ok), "", "", "");
                            }


                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    } else {
                        if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {
                            if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPieceFOC))) {
                                val = val + 1;
                                sysHqty = String.valueOf(val);
                                etCaseQty.setText(String.valueOf(val));

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_than_Assigned_FreeGood),
                                        getResources().getString(R.string.ok), "", "", "");
                            }
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    }


                } else {
                    if (etPieceQty.getText().length() > 0) {
                        int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
                        int vsPieceVal = Integer.parseInt(totalPiece) - (pieceVal * Integer.parseInt(lowerUpc));
                        if (((Integer.parseInt("1") * Integer.parseInt(higherUpc)) <= vsPieceVal)) {

                            int focvsPieceVal = Integer.parseInt(totalPieceFOC) - (pieceVal * Integer.parseInt(lowerUpc));
                            if (((Integer.parseInt("1") * Integer.parseInt(higherUpc)) <= focvsPieceVal)) {
                                sysHqty = "1";
                                etCaseQty.setText("1");
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_than_Assigned_FreeGood),
                                        getResources().getString(R.string.ok), "", "", "");
                            }


                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    } else {
                        sysHqty = "1";
                        etCaseQty.setText("1");
                        int newVal = Integer.parseInt(etCaseQty.getText().toString());
                        if (((Integer.parseInt(String.valueOf(newVal)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {

                            if (((Integer.parseInt(String.valueOf(newVal)) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPieceFOC))) {

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_than_Assigned_FreeGood),
                                        getResources().getString(R.string.ok), "", "", "");
                                etCaseQty.setText("");
                                sysHqty = "0";
                            }

                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                            etCaseQty.setText("");
                            sysHqty = "0";
                        }
                    }

                }
                updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());

            });
            rlHigherMinusIv.setOnClickListener(v -> {
                etCaseQty.clearFocus();
                if (etCaseQty.getText().length() > 0) {
                    int val = Integer.parseInt(etCaseQty.getText().toString());
                    if (val > 0) {
                        val = val - 1;
                        if (val == 0) {
                            sysHqty = "0";
                            etCaseQty.setText("");
                        } else {
                            sysHqty = String.valueOf(val);
                            etCaseQty.setText(String.valueOf(val));
                        }
                    }

                } else {
                    sysHqty = "0";
                    etCaseQty.setText("");

                }
                updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());

            });
            rlLowerPlusIv.setOnClickListener(v -> {
                etPieceQty.clearFocus();

                if (etPieceQty.getText().length() > 0) {
                    int val = Integer.parseInt(etPieceQty.getText().toString());
                    if (etCaseQty.getText().length() > 0) {
                        int caseVal = Integer.parseInt(etCaseQty.getText().toString());
                        int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
                        if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {


                            int focvsPieceVal = Integer.parseInt(totalPieceFOC) - (caseVal * Integer.parseInt(higherUpc));
                            if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(lowerUpc)) <= focvsPieceVal)) {
                                val = val + 1;
                                sysLqty = String.valueOf(val);
                                etPieceQty.setText(String.valueOf(val));
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_than_Assigned_FreeGood),
                                        getResources().getString(R.string.ok), "", "", "");
                            }


                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    } else {
                        if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(totalPiece))) {

                            if ((Integer.parseInt(String.valueOf(val)) < Integer.parseInt(totalPieceFOC))) {
                                val = val + 1;
                                sysLqty = String.valueOf(val);
                                etPieceQty.setText(String.valueOf(val));


                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_than_Assigned_FreeGood),
                                        getResources().getString(R.string.ok), "", "", "");
                            }

                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    }

                } else {
                    if (etCaseQty.getText().length() > 0) {
                        int caseVal = Integer.parseInt(etCaseQty.getText().toString());
                        int pieceVsTot = Integer.parseInt(totalPiece) - (caseVal * Integer.parseInt(higherUpc));
                        if (((Integer.parseInt("1") * Integer.parseInt(lowerUpc)) <= pieceVsTot)) {

                            int focvsPieceVal = Integer.parseInt(totalPieceFOC) - (caseVal * Integer.parseInt(higherUpc));
                            if (((Integer.parseInt("1") * Integer.parseInt(lowerUpc)) <= focvsPieceVal)) {
                                sysLqty = "1";
                                etPieceQty.setText(String.valueOf(1));
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_qty_is_greater_than_Assigned_FreeGood),
                                        getResources().getString(R.string.ok), "", "", "");
                            }
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    } else {
                        sysLqty = "1";
                        etPieceQty.setText(String.valueOf(1));
                        int newPieceVal = Integer.parseInt(etPieceQty.getText().toString());
                        if (((Integer.parseInt(String.valueOf(newPieceVal)) * Integer.parseInt(lowerUpc)) <= Integer.parseInt(totalPiece))) {
                            if (((Integer.parseInt(String.valueOf(newPieceVal)) * Integer.parseInt(lowerUpc)) <= Integer.parseInt(totalPieceFOC))) {

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getString(R.string.Entered_qty_is_greater_than_Assigned_FreeGood),
                                        getResources().getString(R.string.ok), "", "", "");
                                sysLqty = "0";
                                etPieceQty.setText("");
                            }
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                            sysLqty = "0";
                            etPieceQty.setText("");
                        }
                    }

                }
                updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());

            });
            rlLowerMinusIv.setOnClickListener(v -> {
                etPieceQty.clearFocus();
                if (etPieceQty.getText().length() > 0) {
                    int val = Integer.parseInt(etPieceQty.getText().toString());
                    if (val > 0) {
                        val = val - 1;
                        if (val == 0) {
                            sysLqty = "0";
                            etPieceQty.setText("");
                        } else {
                            sysLqty = String.valueOf(val);
                            etPieceQty.setText(String.valueOf(val));
                        }
                    }

                } else {
                    sysLqty = "0";
                    etPieceQty.setText("");

                }
                updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());

            });
            spHigherUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    int flag = 0;
                    if (!hUomFlag) {
                        hUomFlag = true;
                        etCaseQty.setText(sysHqty);
                        flag = 1;
                    }
                    if (flag == 0) {
                        sysHqty = "0";
                        sysLqty = "0";
//                    etHigherPrice.setText("");
//                    etLowerPrice.setText("");
                        etCaseQty.setText(sysHqty);

                    }


                    int pos = getLUomList();
                    if (spLUomList.size() == 0) {

                        etPieceQty.setText("");
                        disableView(rlLowerUom);
                    } else {
                        enableView(rlLowerUom);
                    }
                    spLUomAdapter = new SpinnerAdapterUOM(getApplicationContext(), spLUomList);
                    spLowerUom.setAdapter(spLUomAdapter);
                    if (pos != -1) {
                        spLowerUom.setSelection(pos);
                    }
                    //hPrice = Double.parseDouble(spHUomList.get(spHigherUom.getSelectedItemPosition()).getPrice());
                    //tvHSellingPrice.setText(String.valueOf(hPrice));
                    higherUpc = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc();
                    //csHuomHigherPercent = hPrice + ((hPrice * Double.parseDouble(hLimit)) / 100.00);
                    //csHuomLowerPercent = hPrice - ((hPrice * Double.parseDouble(lLimit)) / 100.00);
                    //tvHUomPriceRange.setText((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHuomLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHuomHigherPercent)));
                    sysHuomId = spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            spLowerUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    int flag = 0;
                    if (!lUomFlag) {
                        lUomFlag = true;
                        etPieceQty.setText(sysLqty);
                        flag = 1;

                    } else {
                        flag = 0;
                    }
                    if (flag == 0) {
                        sysHqty = "0";
                        sysLqty = "0";
                        // etLowerPrice.setText("");
                        etPieceQty.setText(sysLqty);
                    }
                    lowerUpc = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc();

                    sysLuomId = spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            etCaseQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    if (etCaseQty.getText().length() > 0) {
                        if (etPieceQty.getText().length() > 0) {
                            int pieceVal = Integer.parseInt(etPieceQty.getText().toString());
                            int caseValVs = Integer.parseInt(totalPiece) - pieceVal * (Integer.parseInt(lowerUpc));
                            if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) <= caseValVs)) {
                                int fgcaseValVs = Integer.parseInt(totalPieceFOC) - pieceVal * (Integer.parseInt(lowerUpc));
                                if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) <= fgcaseValVs)) {

                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                            getResources().getString(R.string.ok), "", "", "");
                                    //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                    etCaseQty.setText("");
                                }
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                        getResources().getString(R.string.ok), "", "", "");
                                //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                etCaseQty.setText("");
                            }


                        } else if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPiece))) {

                            if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) <= Integer.parseInt(totalPieceFOC))) {

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                        getResources().getString(R.string.ok), "", "", "");
                                etCaseQty.setText("");
                            }
                        } else if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) > Integer.parseInt(totalPiece))) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                            etCaseQty.setText("");
                        } else {
                            if (((Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc)) > Integer.parseInt(totalPieceFOC))) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                        getResources().getString(R.string.ok), "", "", "");
                                etCaseQty.setText("");
                            } else {

                            }

                        }
                    }
                    updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());

                }
            });
            etPieceQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    if (etPieceQty.getText().length() > 0) {

                        if (etCaseQty.getText().length() > 0) {
                            int VsPieceVal = Integer.parseInt(totalPiece) - (Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc));
                            if (((Integer.parseInt(etPieceQty.getText().toString()) * Integer.parseInt(lowerUpc)) <= VsPieceVal)) {

                                int fgVsPieceVal = Integer.parseInt(totalPieceFOC) - (Integer.parseInt(etCaseQty.getText().toString()) * Integer.parseInt(higherUpc));
                                if (((Integer.parseInt(etPieceQty.getText().toString()) * Integer.parseInt(lowerUpc)) <= fgVsPieceVal)) {
                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                            getResources().getString(R.string.ok), "", "", "");
                                    etPieceQty.setText("");
                                }
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                        getResources().getString(R.string.ok), "", "", "");
                                etPieceQty.setText("");
                            }
                        } else if ((((Integer.parseInt(etPieceQty.getText().toString())) * Integer.parseInt(lowerUpc)) < Integer.parseInt(totalPiece))) {

                            if ((((Integer.parseInt(etPieceQty.getText().toString())) * Integer.parseInt(lowerUpc)) < Integer.parseInt(totalPieceFOC))) {

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                        getResources().getString(R.string.ok), "", "", "");
                                etPieceQty.setText("");
                            }
                        } else if ((Integer.parseInt(etPieceQty.getText().toString()) * Integer.parseInt(lowerUpc)) > Integer.parseInt(totalPiece)) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    getResources().getString(R.string.ok), "", "", "");
                            etPieceQty.setText("");

                        } else {
                            if ((Integer.parseInt(etPieceQty.getText().toString()) * Integer.parseInt(lowerUpc)) > Integer.parseInt(totalPieceFOC)) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_assigned_freegood),
                                        getResources().getString(R.string.ok), "", "", "");
                                etPieceQty.setText("");
                            } else {

                            }

                        }
                    }
                    updateTotalPieces(etCaseQty.getText().toString(), etPieceQty.getText().toString());

                }
                // }
            });
            btnConfirm.setOnClickListener(v -> {
                int liQty = 0;
                int adjQty = 0;

//            if((etCaseQty.getText().toString().equals("") || Double.parseDouble(etCaseQty.getText().toString())<=0) && (etPieceQty.getText().toString().equals("")||Double.parseDouble(etPieceQty.getText().toString())<=0)){
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "","");
//            }

                if (Type.equals("S")) {
                    if (getTotalCount()) {
                        if (!(isFinishing()) && !progressBar.isShowing()) {
                            progressBar.setCancelable(false);
                            progressBar.show();
                        }
                        new Handler().postDelayed(() -> {
                            try {
                                performFunction1();
                            } finally {
                                // Hide ProgressBar after execution
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                            }
                        }, 500); // Optional delay
                    } else {

                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.total_serials_entered_are_not_matching_with_the_sales_quantity_entered_try_entering_proper_values),
                                getResources().getString(R.string.ok), "", "", null);
                    }


                } else {
//                if((etCaseQty.getText().toString().equals("") || Double.parseDouble(etCaseQty.getText().toString())<=0) && (etPieceQty.getText().toString().equals("")||Double.parseDouble(etPieceQty.getText().toString())<=0)){
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "","");
//                }
//                else {
                    if (!(isFinishing()) && !progressBar.isShowing()) {
                        progressBar.setCancelable(false);
                        progressBar.show();
                    }
                    new Handler().postDelayed(() -> {
                        try {
                            saveData();
                        } finally {
                            // Hide ProgressBar after execution
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                        }
                    }, 500); // Optional delay

                }
            });

            //Pagination process
            rvItems.addOnScrollListener(new RecyclerView.OnScrollListener() {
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

                            getRequestHeaderDataPagination(i, "scroll");

                        }
                    }


                }

                public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                    super.onScrollStateChanged(recyclerView, newState);
                    switch (newState) {
                        case RecyclerView.SCROLL_STATE_IDLE:
                            //The RecyclerView is not scrolling
                            btnConfirm.setAlpha(1.0f);
                            btnConfirm.setEnabled(true);

                            break;
                        case RecyclerView.SCROLL_STATE_DRAGGING:
                            //Scrolling now
                            btnConfirm.setAlpha(0.5f);
                            btnConfirm.setEnabled(false);

                            break;
                        case RecyclerView.SCROLL_STATE_SETTLING:
                            //Scroll Settling
                            btnConfirm.setAlpha(0.5f);
                            btnConfirm.setEnabled(false);

                            break;
                    }
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void performFunction1() {
        try {
            int liQty = 0;
            int adjQty = 0;
            ArrayList<PriceChangeDataModel> model = new ArrayList<>();
            for (int i = 0; i < 2; i++) {
                if (i == 0) {
                    PriceChangeDataModel data = new PriceChangeDataModel();
                    data.setItemId(itemId);
                    //data.setSpclPrice(tvHSellingPrice.getText().toString());
                    if (spLUomList.size() > 0) {
                        data.setUomId(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
                        data.setUomName(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomName());
                        data.setUomUpc(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc());
                        data.setReturnPrice(spHUomList.get(spHigherUom.getSelectedItemPosition()).getReturnPrice());
//                                    if (etHigherPrice.getText().length() > 0) {
//                                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
//                                    } else {
//                                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(tvHSellingPrice.getText().toString())));
//                                    }
                        data.setUpdatePrice("0.00");
                    } else {
                        data.setUomId(sysHuomId);
                        data.setUomName(sysHuomName);
                        data.setUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));
                        data.setReturnPrice("");
                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(RouteItemsSelUOMTableAdapter.getSingleSellingPrice(itemId, customerId, sysHuomId))));
                    }

                    data.setIsApproved("N");


                    data.setIsChanged("N");

                    model.add(data);
                } else if (i == 1) {

                    PriceChangeDataModel data = new PriceChangeDataModel();
                    data.setItemId(itemId);

                    //data.setSpclPrice(tvLSellingPrice.getText().toString());
                    data.setSpclPrice("0");
                    if (spLUomList.size() > 0) {
                        data.setUomId(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID());
                        data.setUomName(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomName());
                        data.setUomUpc(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc());
                        data.setReturnPrice(spLUomList.get(spLowerUom.getSelectedItemPosition()).getReturnPrice());

                        data.setUpdatePrice("0");
                    } else {
                        data.setUomId(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
                        data.setUomName(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomName());
                        data.setUomUpc(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc());
                        data.setReturnPrice(spHUomList.get(spHigherUom.getSelectedItemPosition()).getReturnPrice());
                        data.setUpdatePrice("0");
                    }

                    data.setIsApproved("N");

                    data.setIsChanged("Y");

                    model.add(data);
                }
            }

            if (getStatus().equals("Y")) {
                serial_batch_List_done.clear();
                serial_batch_List_done = TempSerialSalesTableAdapter.getAllBatchDataFOC(itemId);

                for (int i = 0; i < serial_batch_List_done.size(); i++) {
                    if (serial_batch_List_done.get(i).getChecked().equals("Y")) {
                        liQty = 1;
                        adjQty = 0;
                    } else {
                        liQty = 0;
                        adjQty = 1;
                    }
                    // SalesSerialTableAdapter.updateSerial(serial_batch_List.get(i).getChecked(), serial_batch_List.get(i).getBatch_Code(), HigherUOMnameid, liQty, String.valueOf(adjQty));
                    SalesBatchTableAdapter.update_Total_qty_serial_foc(serial_batch_List.get(i).getBatch_Code(), serial_batch_List.get(i).getLiQty(), serial_batch_List.get(i).getDspSerialId(), serial_batch_List.get(i).getChecked(), "FC");
                }
                Intent intent = new Intent();
//                                if(HigherUOMnameid.equals("0")){
//                                    HigherUOMnameid=spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();
//                                }
                intent.putExtra("Huom", HigherUOMnameid);
                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                                if(LowerUOMnameid.equals("0")){
//                                    LowerUOMnameid=spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();
//                                }
                intent.putExtra("Luom", LowerUOMnameid);
                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                intent.putExtra("Index", String.valueOf(Index));
                intent.putExtra("PrdId", itemId);
                intent.putExtra("DelHUomName", HigherUOMname);
                intent.putExtra("DelLUomName", LowerUOMname);
                intent.putExtra("weighingItem", weighingItem);
                setResult(RESULT_OK, intent);
                finish();

            } else {
                for (int i = 0; i < serial_batch_List_done.size(); i++) {
                    if (serial_batch_List_done.get(i).getChecked().equals("Y")) {
                        liQty = 1;
                        adjQty = 0;
                    } else {
                        liQty = 0;
                        adjQty = 1;
                    }
                    // SalesSerialTableAdapter.updateSerial(serial_batch_List.get(i).getChecked(), serial_batch_List.get(i).getBatch_Code(), HigherUOMnameid, liQty, String.valueOf(adjQty));
                    SalesBatchTableAdapter.update_Total_qty_serial_foc(serial_batch_List_done.get(i).getBatch_Code(), serial_batch_List_done.get(i).getLiQty(), serial_batch_List_done.get(i).getDspSerialId(), serial_batch_List_done.get(i).getChecked(), "FC");
                }
                Intent intent = new Intent();
//                            if(HigherUOMnameid.equals("0")){
//                                HigherUOMnameid=spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID();
//                            }
                intent.putExtra("Huom", HigherUOMnameid);
                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                            if(LowerUOMnameid.equals("0")){
//                                LowerUOMnameid=spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID();
//                            }
                intent.putExtra("Luom", LowerUOMnameid);
                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                intent.putExtra("Index", String.valueOf(Index));
                intent.putExtra("PrdId", itemId);
                intent.putExtra("DelHUomName", HigherUOMname);
                intent.putExtra("DelLUomName", LowerUOMname);
                intent.putExtra("weighingItem", weighingItem);
                setResult(RESULT_OK, intent);
                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    public Boolean getTotalBatchQty(String uomUpc) {
        int totalQty = 0;
        try {
            for (int i = 0; i < serial_batch_List.size(); i++) {
                totalQty = totalQty + Integer.parseInt(serial_batch_List.get(i).getLiQty());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        if (totalQty % Integer.parseInt(uomUpc) == 0) {
            return true;
        } else {
            return false;
        }

    }
    public Boolean getTotalCount() {
        int totalQty = 0;
        try {
            serial_batch_List_done.clear();
            serial_batch_List_done = TempSerialSalesTableAdapter.getAllBatchDataFOC(itemId);
            for (int i = 0; i < serial_batch_List_done.size(); i++) {
                if (serial_batch_List_done.get(i).getChecked().equals("Y")) {
                    totalQty = totalQty + 1;
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        if (totalQty == totalCount1) {
            return true;
        } else {
            return false;
        }

    }

    private void saveData() {
        try {
            ArrayList<PriceChangeDataModel> model = new ArrayList<>();
            for (int i = 0; i < 2; i++) {
                if (i == 0) {

                    PriceChangeDataModel data = new PriceChangeDataModel();
                    data.setItemId(itemId);
                    data.setSpclPrice(tvHSellingPrice.getText().toString());
                    if (spLUomList.size() > 0) {
                        data.setUomId(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
                        data.setUomName(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomName());
                        data.setUomUpc(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc());
                        data.setReturnPrice(spHUomList.get(spHigherUom.getSelectedItemPosition()).getReturnPrice());
                        if (etHigherPrice.getText().length() > 0) {
                            data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                        } else {
                            data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(tvHSellingPrice.getText().toString())));
                        }
                    } else {
                        data.setUomId(sysHuomId);
                        data.setUomName(sysHuomName);
                        data.setUomUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHuomId));
                        data.setReturnPrice("");
                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(RouteItemsSelUOMTableAdapter.getSingleSellingPrice(itemId, customerId, sysHuomId))));
                    }
                    String priceChangeFlag = CustomerTableAdapter.getPriceChangeFlag(customerId);
                    if (priceChangeFlag.equals("Y")) {
                        data.setIsApproved("N");
                    } else {
                        data.setIsApproved("Y");
                    }
                    if (spLUomList.size() > 0) {
                        if (etHigherPrice.getText().length() == 0) {
                            data.setIsChanged("N");
                        } else if (Double.parseDouble(tvHSellingPrice.getText().toString()) == Double.parseDouble(etHigherPrice.getText().toString())) {
                            data.setIsChanged("N");
                        } else {
                            int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(itemId);
                            if (itemExist > 0) {
                                if (sysHuomId.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
                                    TemporarySalesRequestTableAdapter.updateHigherPrice(itemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                                }
                            }
                            data.setIsChanged("Y");
                        }
                    } else {
                        data.setIsChanged("N");
                    }
                    model.add(data);
                } else if (i == 1) {

                    PriceChangeDataModel data = new PriceChangeDataModel();
                    data.setItemId(itemId);

                    data.setSpclPrice(tvLSellingPrice.getText().toString());

                    if (spLUomList.size() > 0) {
                        data.setUomId(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID());
                        data.setUomName(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomName());
                        data.setUomUpc(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUpc());
                        data.setReturnPrice(spLUomList.get(spLowerUom.getSelectedItemPosition()).getReturnPrice());
//                    if (etLowerPrice.getText().length() > 0) {
//                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etLowerPrice.getText().toString())));
//                    }
//                    else {
//                        data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(tvLSellingPrice.getText().toString())));
//                    }
                    } else {
                        data.setUomId(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
                        data.setUomName(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomName());
                        data.setUomUpc(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc());
                        data.setReturnPrice(spHUomList.get(spHigherUom.getSelectedItemPosition()).getReturnPrice());
                        if (etHigherPrice.getText().length() > 0) {
                            data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
                        } else {
                            data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(tvLSellingPrice.getText().toString())));
                        }
                    }

                    String priceChangeFlag = CustomerTableAdapter.getPriceChangeFlag(customerId);
                    if (priceChangeFlag.equals("Y")) {
                        data.setIsApproved("N");
                    } else {
                        data.setIsApproved("Y");
                    }
                    if (spLUomList.size() > 0) {
                        //                   if (etLowerPrice.getText().length() == 0) {
                        data.setIsChanged("N");
//                    } else if (Double.parseDouble(tvLSellingPrice.getText().toString()) == Double.parseDouble(etLowerPrice.getText().toString())) {
//                        data.setIsChanged("N");
//                    } else {
//                        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(itemId);
//                        if (itemExist > 0) {
//                            if (sysLuomId.equals(spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID())) {
//                                TemporarySalesRequestTableAdapter.updateHigherPrice(itemId, spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etLowerPrice.getText().toString())));
//                            }
//                        }
//                        data.setIsChanged("Y");
//                    }
                    } else {
                        //                   if (etHigherPrice.getText().length() == 0) {
                        data.setIsChanged("N");
//                    } else if (Double.parseDouble(tvHSellingPrice.getText().toString()) == Double.parseDouble(etHigherPrice.getText().toString())) {
//                        data.setIsChanged("N");
//                    } else {
//                        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(itemId);
//                        if (itemExist > 0) {
//                            if (sysLuomId.equals(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID())) {
//                                TemporarySalesRequestTableAdapter.updateHigherPrice(itemId, spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(etHigherPrice.getText().toString())));
//                            }
//
//                        }
//                        data.setIsChanged("Y");
//                    }
                    }
                    model.add(data);
                }
            }
            if (model.size() > 0) {
                PriceChangeTempTableAdapter.insertPriceChange(model);
            }
            Intent intent = new Intent();

            if (spLUomList.size() > 0) {
                intent.putExtra("Luom", spLUomList.get(spLowerUom.getSelectedItemPosition()).getUomID());
                intent.putExtra("Huom", spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
                if (etCaseQty.getText().toString().equals("")) {
                    intent.putExtra("HuomVal", "0");
                } else {
                    intent.putExtra("HuomVal", etCaseQty.getText().toString());
                }
                if (etPieceQty.getText().toString().equals("")) {
                    intent.putExtra("LuomVal", "0");
                } else {
                    intent.putExtra("LuomVal", etPieceQty.getText().toString());
                }
            } else {
                intent.putExtra("Luom", spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID());
                intent.putExtra("LuomVal", etCaseQty.getText().toString());
                intent.putExtra("Huom", sysHuomId);
                intent.putExtra("HuomVal", "0");
            }
            intent.putExtra("Index", String.valueOf(Index));
            intent.putExtra("PrdId", itemId);
            intent.putExtra("weighingItem", weighingItem);
            setResult(RESULT_OK, intent);
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private boolean checkUpdatedHigherPrice() {
        String updatePrice;
        if(etHigherPrice.getText().toString().equals("")){
            updatePrice = "0";
        }
        else {
            updatePrice = etHigherPrice.getText().toString();
        }
        if(Double.parseDouble(updatePrice)>0) {
            if ((Double.parseDouble(updatePrice) >= csHuomLowerPercent) &&
                    (Double.parseDouble(updatePrice) <= csHuomHigherPercent)) {
                return  false;
            } else {
                return true;

            }
        }
        else {
            return false;
        }

    }
    private boolean checkUpdatedLowerPrice() {

        String updatePrice;
        if(etLowerPrice.getText().toString().equals("")){
            updatePrice = "0";
        }
        else {
            updatePrice = etLowerPrice.getText().toString();
        }
        if(Double.parseDouble(updatePrice)>0) {
            if ((Double.parseDouble(updatePrice) >= csLuomLowerPercent) &&
                    (Double.parseDouble(updatePrice) <= csLuomHigherPercent)) {
                return false;
            } else {
                return true;

            }
        }
        else{
            return false;
        }
    }

    private void disableView(ViewGroup layout) {
        layout.setAlpha(0.7f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(false);
            child.setClickable(false);
            if (child instanceof ViewGroup)
                disableView((ViewGroup) child);
        }
    }

    private void enableView(ViewGroup layout) {
        layout.setAlpha(1f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(true);
            child.setClickable(true);
            if (child instanceof ViewGroup)
                enableView((ViewGroup) child);
        }
    }
    public int getLUomList() {
        int pos = -1;
        spLUomList.clear();
        try {

            int HUpc = Integer.valueOf(spHUomList.get(spHigherUom.getSelectedItemPosition()).getUpc());
            for (int i = 0; i < uomList.size(); i++) {
                if (Integer.parseInt(uomList.get(i).getUpc()) <= HUpc) {
                    if (spHUomList.get(spHigherUom.getSelectedItemPosition()).getUomID().equals(uomList.get(i).getUomID())) {

                    } else {
                        spLUomList.add(uomList.get(i));
                    }
                }
            }

            for (int i = 0; i < spLUomList.size(); i++) {
                if (spLUomList.get(i).getUomID().equals(sysLuomId)) {
                    pos = i;
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        return pos;
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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
    public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < serial_batch_List.size(); i++) {
            if (!((serial_batch_List.get(i).getAdjQty().equals("0.000")) || (serial_batch_List.get(i).getAdjQty().equals("0")))) {
                return true;
            }
        }
        return false;
    }
    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0","0"};
        try {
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0","0"};
        try {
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        return returnArray;
    }
    @Override
    public void SelectionChanged(int pos, int val) {
        try {
            if (val == -1 ) {
                serial_batch_List.get(pos).setChecked("N");
                TempSerialSalesTableAdapter.insertAllBatchDataSales(itemId,serial_batch_List.get(pos).getBatch_Code(),serial_batch_List.get(pos).getDspSerialId(),serial_batch_List.get(pos).getLiQty(),"N");

                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unselected, null));

                serial_batch_List.get(pos).setLiQty("0");
            } else {
                serial_batch_List.get(pos).setChecked("Y");
                serial_batch_List.get(pos).setLiQty("1");

                TempSerialSalesTableAdapter.insertAllBatchDataSales(itemId,serial_batch_List.get(pos).getBatch_Code(),serial_batch_List.get(pos).getDspSerialId(),serial_batch_List.get(pos).getLiQty(),"Y");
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void SerialData() {

    }


    private void checkedCount() {
        try {
            ArrayList<BatchArrayList> list = new ArrayList<>();
            for (int i = 0; i < serial_batch_List.size(); i++) {
                BatchArrayList model1 = serial_batch_List.get(i);
                if (model1.getChecked().equals("Y")) {
                    list.add(model1);
                }
            }

            int Count = (list.size());
            if (Count == serial_batch_List.size()) {
                Checked = "Y";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));

            } else {
                Checked = "N";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unselected, null));

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }



    }
}