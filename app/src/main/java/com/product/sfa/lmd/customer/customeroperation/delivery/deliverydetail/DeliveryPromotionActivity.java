package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryDetailTableAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.TempReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class DeliveryPromotionActivity extends AppCompact implements DeliveryPromotionListener , CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<DeliveryPromotionDataModel> itemList = new ArrayList<>();
    private ArrayList<DeliveryPromotionDataModel> itemListSPA = new ArrayList<>();
    private ArrayList<DeliveryPromoDetailDataModel> ReturnPromoItemArray = new ArrayList<>();
    private RecyclerView rvItems;
    LanguageManager languageManager;
    //ReturnListener listener;
    ImageView ivBack;
    RelativeLayout rlTitle;
    TextView tvActivityTitle, tvNoData,tvInvoiceNumber,tvTotalBuyBack,tvCase,tvPiece,tvTotalBuyBackTotalQty;
    Button btnProceed;
    View albView;
    private DeliveryPromotionAdapter returnPromotionAdapter;
    String PageName = "",invoice_status;
    String dsp_id,isPage,header_id,trans_id,routeType,customer_id, transaction_id,sal_id,prm_id,inv_no,rsnid,rsn,newEQty,dspOrderId;
    String[] itemName = {"Item A","Item B","Item C","Item D","Item E"};
    String[] case_sales_qty = {"0","0","0","0","0"};
    String[] piece_sales_qty = {"50","40","10","10","0"};
    String[] case_qual_qty = {"0","0","0","0","0"};
    String[] piece_qual_qty = {"50","40","10","0","0"};
    String[] case_assign_qty = {"0","0","0","0","0"};
    String[] piece_assign_qty = {"4","0","0","0","10"};
    String[] case_bb_qty = {"0","0","0","0","0"};
    String[] piece_bb_qty = {"4","0","0","0","0"};
    String deliveryNumber,deliveryType,dlnId,type,deliveryTypeName,qtychange, payment_type,departmentId,isPickUpOrder,lpoNumber,deliveryNumberLoadIn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RouteItemsTableAdapter.init(this);
        DeliveryDetailTableAdapter.init(this);
        TempReturnDetailTableAdapter.init(this);
        setContentView(R.layout.activity_delivery_promotion);
        new DismissKeyboard(this, findViewById(R.id.rl_return_promotion));
        cast();
        getIntentValues();
        initValuesToViews();
        initCustomerRecyclerView();
        getItemData();
        listener();

        ArrayList<DeliveryDetailNewDataModel> list = DeliveryDetailTableAdapter.getAllDeliverDetailsFG(dsp_id);
        if(list.size()==0) {
            Intent intent = new Intent(DeliveryPromotionActivity.this, InvoiceSummaryDeliveryActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", trans_id);
            intent.putExtra("header_id", header_id);
            intent.putExtra("trans_id", transaction_id);
            intent.putExtra("dsp_id", dsp_id);
            intent.putExtra("isPage", isPage);
            intent.putExtra("routeType", "SL");
            intent.putExtra("qtychange", qtychange);
            intent.putExtra("deliveryNumber", deliveryNumber);
            intent.putExtra("deliveryType", deliveryType);
            intent.putExtra("deliveryTypeName", deliveryTypeName);
            intent.putExtra("payment_type", payment_type);
            intent.putExtra("departmentId", departmentId);
            intent.putExtra("isPickUpOrder", isPickUpOrder);
            intent.putExtra("lpoNumber", lpoNumber);
            intent.putExtra("dlnId", dlnId);
            intent.putExtra("type", type);
            intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);
            intent.putExtra("invoice_status", invoice_status);
            intent.putExtra("dsp_ord_id", dspOrderId);

            startActivity(intent);
            finish();
        }
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }


    private boolean Validate()
    {
        int tot=0;
        int Eligibletot=0;
        int upc=0;



        int TotalEligibletot=0;

        for(int i=0; i<itemList.size();i++) {

            upc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(itemList.get(i).getSal_itm_id()));
            int csQty = Integer.parseInt(itemList.get(i).getCase_bb_qty());
            int pcQty = Integer.parseInt(itemList.get(i).getPiece_bb_qty());
            tot =  (csQty * upc) + pcQty;

            int EcsQty = Integer.parseInt(itemList.get(i).getCase_assign_qty());
            int EpcQty = Integer.parseInt(itemList.get(i).getPiece_assign_qty());
            Eligibletot = (EcsQty * upc) + EpcQty;

            if(Eligibletot<tot)
            {
                return  false;
            }
            TotalEligibletot=TotalEligibletot+tot;

        }
        if(Integer.parseInt(tvTotalBuyBackTotalQty.getText().toString().trim())!=TotalEligibletot)
        {
            return  false;
        }
        return true;


    }



    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("isPage", isPage);
        outState.putString("trans_id", trans_id);
        outState.putString("header_id",header_id );
        outState.putString("routeType", routeType);
        outState.putString("dsp_id", dsp_id);
        outState.putString("deliveryNumber", deliveryNumber);
        outState.putString("deliveryType", deliveryType);
        outState.putString("deliveryTypeName", deliveryTypeName);
        outState.putString("qtychange", qtychange);
        outState.putString("payment_type", payment_type);
        outState.putString("departmentId", departmentId);
        outState.putString("isPickUpOrder", isPickUpOrder);
        outState.putString("deliveryNumberLoadIn", deliveryNumberLoadIn);
        outState.putString("dlnId", dlnId);
        outState.putString("type", type);
        outState.putString("invoice_status", invoice_status);
        outState.putString("dsp_ord_id", dspOrderId);


    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            header_id = getIntent().getStringExtra("header_id");
            isPage = getIntent().getStringExtra("isPage");
            trans_id = getIntent().getStringExtra("trans_id");
            routeType = getIntent().getStringExtra("routeType");
            dsp_id = getIntent().getStringExtra("dsp_id");
            deliveryNumber = getIntent().getStringExtra("deliveryNumber");
            deliveryType = getIntent().getStringExtra("deliveryType");
            deliveryTypeName = getIntent().getStringExtra("deliveryTypeName");
            qtychange = getIntent().getStringExtra("qtychange");
            payment_type = getIntent().getStringExtra("payment_type");
            departmentId = getIntent().getStringExtra("departmentId");
            isPickUpOrder = getIntent().getStringExtra("isPickUpOrder");
            deliveryNumberLoadIn = getIntent().getStringExtra("deliveryNumberLoadIn");
            dlnId = getIntent().getStringExtra("dlnId");
            type = getIntent().getStringExtra("type");
            invoice_status = getIntent().getStringExtra("invoice_status");
            dspOrderId = getIntent().getStringExtra("dsp_ord_id");



        } else {
            throw new RuntimeException("No Page Name has been send via intent");
        }

    }
    private void getItemData() {



        itemList.clear();

        ArrayList<DeliveryDetailNewDataModel> list = DeliveryDetailTableAdapter.getAllDeliverDetailsFG(dsp_id);
        for (int i = 0; i < list.size(); i++) {
            DeliveryPromotionDataModel model = new DeliveryPromotionDataModel();
            model.setSal_itm_id(list.get(i).getItem_id());
            if(languageManager.getLang().equals("en")) {
                model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItem_id()));
            }else {
                model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItem_id()));
            }
            model.setItem_code(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItem_id()));
            model.setCase_bb_qty(list.get(i).getFinal_qty());
            model.setPiece_bb_qty(list.get(i).getFinal_qty_Piece());


            model.setFinHUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getItem_id(),list.get(i).getFinal_h_uom()));
            model.setFinHUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getItem_id(),list.get(i).getFinal_h_uom()));
            model.setFinLUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getItem_id(),list.get(i).getFinal_l_uom()));
            model.setFinLUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getItem_id(),list.get(i).getFinal_l_uom()));
            model.setFinHUom(list.get(i).getFinal_h_uom());
            model.setFinLUom(list.get(i).getFinal_l_uom());
            model.setCollected(list.get(i).getCollected());
            model.setWeighing_item(list.get(i).getWeighing_item());
            model.setSpec(list.get(i).getSpec());



            model.setCase_bb_qty(list.get(i).getFinal_qty());
            model.setPiece_bb_qty(list.get(i).getFinal_qty_Piece());

            itemList.add(model);
        }
        returnPromotionAdapter.notifyDataSetChanged();


    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlTitle = albView.findViewById(R.id.rl_back);
        tvNoData = findViewById(R.id.tv_nodata);
        tvInvoiceNumber = findViewById(R.id.tv_invoice_number_return_promotion);
        tvTotalBuyBack = findViewById(R.id.tv_total_buy_back_return_promotion);
        tvTotalBuyBackTotalQty = findViewById(R.id.tv_total_buy_back_tot_return_promotion);
        tvCase = findViewById(R.id.tv_case);
        tvPiece = findViewById(R.id.tv_piece);
        btnProceed = findViewById(R.id.btn_proceed_return_promotion);
        languageManager = new LanguageManager(this);


    }

    private void initValuesToViews() {

        tvActivityTitle.setText(getString(R.string.Promotion_Qty));

    }


    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_return_promotion);
        rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        returnPromotionAdapter = new DeliveryPromotionAdapter(this, itemList);
        rvItems.setAdapter(returnPromotionAdapter);
    }


    private void clearData() {
        itemList.clear();
        returnPromotionAdapter.notifyDataSetChanged();
    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent(DeliveryPromotionActivity.this, DeliveryDetailActivity.class);
        intent.putExtra("customer_id", customer_id);
        intent.putExtra("header_id", header_id);
        intent.putExtra("trans_id", transaction_id);
        intent.putExtra("transaction_id", transaction_id);
        intent.putExtra("dsp_id", dsp_id);
        intent.putExtra("isPage", isPage);
        intent.putExtra("routeType", "SL");
        intent.putExtra("deliveryNumber", deliveryNumber);
        intent.putExtra("deliveryType",deliveryType );
        intent.putExtra("deliveryTypeName", deliveryTypeName);
        intent.putExtra("payment_type", payment_type);
        intent.putExtra("departmentId", departmentId);
        intent.putExtra("isPickUpOrder", isPickUpOrder);
        intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);



        startActivity(intent);
        finish();
    }


    private void listener() {

        rlTitle.setOnClickListener(view -> {
            Intent intent = new Intent(DeliveryPromotionActivity.this, DeliveryDetailActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("header_id", header_id);
            intent.putExtra("trans_id", transaction_id);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("dsp_id", dsp_id);
            intent.putExtra("isPage", isPage);
            intent.putExtra("routeType", "SL");
            intent.putExtra("deliveryNumber", deliveryNumber);
            intent.putExtra("deliveryType",deliveryType );
            intent.putExtra("deliveryTypeName", deliveryTypeName);
            intent.putExtra("payment_type", payment_type);
            intent.putExtra("departmentId", departmentId);
            intent.putExtra("isPickUpOrder", isPickUpOrder);
            intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);



            startActivity(intent);
            finish();

        });
        ivBack.setOnClickListener(view -> {

        });
        btnProceed.setOnClickListener(view -> {

            int pKey=Integer.parseInt(SalesTransactionDeliveryDetailTableAdapter.getTransctionkey());
            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
//            SalesTransactionDetailTableAdapter.deleteFG();
            for (int p = 0; p < itemList.size(); p++) {
                SalesDetailDataModel list = new SalesDetailDataModel();




                list.setCld_clr_id(String.valueOf(pKey));
                list.setCld_itm_id(itemList.get(p).getSal_itm_id());
                list.setCasePrice("0");
                list.setTransactionType("FG");
                list.setPiecePrice("0");

                list.setVatPercent("0");

                list.setLineTotal("0");

                list.setVatAmt("0");


                int tot = (Integer.parseInt(itemList.get(p).getCase_bb_qty()) * (Integer.parseInt(itemList.get(p).getFinHUomUpc()))) +
                        (Integer.parseInt(itemList.get(p).getPiece_bb_qty()) * (Integer.parseInt(itemList.get(p).getFinLUomUpc())));
                list.setOdd_TotalQty(String.valueOf(tot));;
                //list.setOdd_TotalQty(String.valueOf(tot));
                list.setCaseQty(itemList.get(p).getCase_bb_qty());
                list.setPieceQty(itemList.get(p).getPiece_bb_qty());

                list.setLo_qty(itemList.get(p).getCase_bb_qty());
                list.setLo_pc_qty(itemList.get(p).getPiece_bb_qty());
                list.setLiHuom(itemList.get(p).getFinHUom());
                list.setLiLUom(itemList.get(p).getFinLUom());
                list.setAdj_qty("0");
                list.setAdj_pc_qty("0");
                list.setAdjHUom(itemList.get(p).getFinHUom());
                list.setAdjLUom(itemList.get(p).getFinLUom());
                list.setCollected(itemList.get(p).getCollected());
                list.setH_uom_id(itemList.get(p).getFinHUom());
                list.setL_uom_id(itemList.get(p).getFinLUom());
                list.setWeighing_item(itemList.get(p).getWeighing_item());
                list.setSpec(itemList.get(p).getSpec());
                list.setDsp_id(dsp_id);


                model.add(list);
            }
            SalesTransactionDeliveryDetailTableAdapter.insertAllSalesDetails(model);

            Intent intent = new Intent(DeliveryPromotionActivity.this, InvoiceSummaryDeliveryActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", trans_id);
            intent.putExtra("header_id", header_id);
            intent.putExtra("trans_id", transaction_id);
            intent.putExtra("dsp_id", dsp_id);
            intent.putExtra("isPage", isPage);
            intent.putExtra("routeType", "SL");
            intent.putExtra("qtychange", qtychange);
            intent.putExtra("deliveryNumber", deliveryNumber);
            intent.putExtra("deliveryType",deliveryType );
            intent.putExtra("deliveryTypeName", deliveryTypeName);
            intent.putExtra("payment_type", payment_type);
            intent.putExtra("departmentId", departmentId);
            intent.putExtra("isPickUpOrder", isPickUpOrder);
            intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);
            intent.putExtra("invoice_status", invoice_status);
            startActivity(intent);
            finish();

        });
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void PlusPressed(int pos) {

    }

    @Override
    public void SaveData(String Comment, String isPage, String date) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}