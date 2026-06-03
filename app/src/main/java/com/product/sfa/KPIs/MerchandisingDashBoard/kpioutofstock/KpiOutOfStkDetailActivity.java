package com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OuOfStockItemPricingHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockCaptureImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockHeaderTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.OutOfStockPricingHeaderDataModel;
import com.squareup.picasso.Picasso;

public class KpiOutOfStkDetailActivity extends AppCompact {
    View inventView;
    RelativeLayout rl1, rlBack;
    ImageView ivBack, ivTickInitial, ivTickFinal, ivBrand, ivItemCheck;
    TextView tvTitle, tvBrand, tvAccessPoint;
    String brandName, accessPoint, cusId, transactionId, brdImg, pKey = "0", fromPage, brdId,headerId,accessLocationId;
    long PKey = 0;
    CardView cvInitialImg, cvFinalImg, cvItemCheck;
    TextView tvConfirm;
    LanguageManager languageManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        OutOfStockCaptureImageTableAdapter.init(this);
        OuOfStockItemPricingHeaderTableAdapter.init(this);
        OutOfStockHeaderTableAdapter.init(this);
        BrandTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpi_out_of_stk_detail);
        getIntentValues();
        cast();
        initValuesToViews();
//        InsertHeaderData();
        listner();
        if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("brandName")) {
            brandName = getIntent().getStringExtra("brandName");
            accessPoint = getIntent().getStringExtra("accessPoints");
            cusId = getIntent().getStringExtra("customer_id");
            transactionId = getIntent().getStringExtra("transaction_id");
            brdImg = getIntent().getStringExtra("brdImg");
            pKey = getIntent().getStringExtra("pKey");
            fromPage = getIntent().getStringExtra("fromPage");
            brdId = getIntent().getStringExtra("brdId");
            headerId = getIntent().getStringExtra("headerId");
            accessLocationId = getIntent().getStringExtra("accessLocationId");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        brandName = savedInstanceState.getString("brandName");
        accessPoint = savedInstanceState.getString("accessPoints");
        cusId = savedInstanceState.getString("customer_id");
        transactionId = savedInstanceState.getString("transaction_id");
        brdImg = savedInstanceState.getString("brdImg");
        pKey = savedInstanceState.getString("pKey");
        fromPage = savedInstanceState.getString("fromPage");
        brdId = savedInstanceState.getString("brdId");
        headerId = savedInstanceState.getString("headerId");
        accessLocationId = savedInstanceState.getString("accessLocationId");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("brandName", brandName);
        outState.putString("accessPoints", accessPoint);
        outState.putString("customer_id", cusId);
        outState.putString("transaction_id", transactionId);
        outState.putString("brdImg", brdImg);
        outState.putString("pKey", pKey);
        outState.putString("fromPage", fromPage);
        outState.putString("brdId", brdId);
        outState.putString("headerId", headerId);
        outState.putString("accessLocationId", accessLocationId);

    }

    @Override
    protected void onResume() {
        super.onResume();
        initValuesToViews();
    }

    @Override
    public void onBackPressed() {
//        if ((ivTickInitial.getVisibility() == View.GONE) && (ivTickFinal.getVisibility() == View.GONE) && (ivItemCheck.getVisibility() == View.GONE)) {
//            String brandId = BrandTableAdapter.getBrandIDFromName(brandName);
//            OutOfStockHeaderTableAdapter.deleteOutOfStockHeader(transactionId, brandId);
//            finish();
//        } else {
            finish();
//        }
    }

    private void InsertHeaderData() {
        String brandId;
        if (languageManager.getLang().equals("en")) {
            brandId = BrandTableAdapter.getBrandIDFromName(brandName);
        } else {
            brandId = BrandTableAdapter.getBrandIDFromNameArabic(brandName);
        }
//        String ucpID = CustomerVisitStatusTableAdapter.getUCPID(transactionId);
        Log.d("dcp", StartEndDayProcessSharedPref.getUdpId());
        OutOfStockPricingHeaderDataModel chmodel = new OutOfStockPricingHeaderDataModel();
        chmodel.setTransactionID(transactionId);
        chmodel.setCusId(cusId);
        chmodel.setUsrId(LoginSharedPref.getUsrId());
        chmodel.setBrandId(brandId);
        chmodel.setBrandName(brandName);
        chmodel.setDphId(StartEndDayProcessSharedPref.getUdpId());
//        chmodel.setUcpId(ucpID);
        chmodel.setRotId(LoginSharedPref.getRouteId());
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            chmodel.setMode(Variables.ONLINE);
        } else {
            chmodel.setMode(Variables.OFFLINE);
        }

        PKey = OutOfStockHeaderTableAdapter.insertOutOfStockHeader(chmodel);
    }

    private void cast() {
        inventView = findViewById(R.id.bar_outofstock_top);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        ivBack = inventView.findViewById(R.id.iv_back);
        rlBack = inventView.findViewById(R.id.rl_back);
        tvBrand = findViewById(R.id.tv_brand_out_of_stock_access);
        tvAccessPoint = findViewById(R.id.tv_access_point_out_of_stock_access);
        cvInitialImg = findViewById(R.id.cv_init_img_capture_out_stk_dtl);
        cvFinalImg = findViewById(R.id.cv_fin_img_capture_out_stk_dtl);
        cvItemCheck = findViewById(R.id.cv_item_check_out_stk_dtl);
        ivTickInitial = findViewById(R.id.iv_init_img_capture_tick);
        ivTickFinal = findViewById(R.id.iv_fin_img_capture_tick);
        ivBrand = findViewById(R.id.iv_brd_img_oos);
        ivItemCheck = findViewById(R.id.iv_item_check_tick);
        tvConfirm = findViewById(R.id.tv_confirm);
        languageManager = new LanguageManager(this);
    }

    private void initValuesToViews() {


        tvBrand.setText(brandName);
        tvAccessPoint.setText(accessPoint);
//        Picasso.get().load(brdImg).into(ivBrand);
        if(!brdImg.equals("")) {
            Picasso.get().load(brdImg).into(ivBrand);
        }else {
            ivBrand.setImageDrawable(getResources().getDrawable(R.drawable.image,null) );

        }

        if(fromPage.equals("ItemHeader")){
            cvItemCheck.setVisibility(View.GONE);
        }else {
            cvItemCheck.setVisibility(View.VISIBLE);
        }
//        int initialCount = OutOfStockCaptureImageTableAdapter.getImageAHCountInitial(transactionId, brandName, cusId, accessPoint);
//        int finalCount = OutOfStockCaptureImageTableAdapter.getImageAhCountFinal(transactionId, brandName, cusId, accessPoint);
//        int pricingCount = OuOfStockItemPricingHeaderTableAdapter.getAHPricingCount(transactionId, brandName, cusId, accessPoint);


        tvTitle.setText(getResources().getString(R.string.KPI_Out_Of_Stock));
        tvConfirm.setVisibility(View.GONE);
//        if (initialCount > 0) {
//            cvInitialImg.setBackground(getResources().getDrawable(R.drawable.button_home_white, null));
//            cvInitialImg.setAlpha(1f);
//            cvInitialImg.setClickable(true);
//        } else {
//            cvInitialImg.setBackground(getResources().getDrawable(R.drawable.button_home_grey, null));
//            cvInitialImg.setAlpha(0.3f);
//            cvInitialImg.setClickable(false);
//        }
//        if (finalCount > 0) {
//            cvFinalImg.setBackground(getResources().getDrawable(R.drawable.button_home_white, null));
//            cvFinalImg.setAlpha(1f);
//            cvFinalImg.setClickable(true);
//        } else {
//            cvFinalImg.setBackground(getResources().getDrawable(R.drawable.button_home_grey, null));
//            cvFinalImg.setAlpha(0.3f);
//            cvFinalImg.setClickable(false);
//        }
//        if (pricingCount > 0) {
//            cvItemCheck.setBackground(getResources().getDrawable(R.drawable.button_home_white, null));
//            cvItemCheck.setAlpha(1f);
//            cvItemCheck.setClickable(true);
//        } else {
//            cvItemCheck.setBackground(getResources().getDrawable(R.drawable.button_home_grey, null));
//            cvItemCheck.setAlpha(0.3f);
//            cvItemCheck.setClickable(false);
//        }


    }

    private void listner() {
        rlBack.setOnClickListener(view -> {
                finish();


        });
        cvInitialImg.setOnClickListener(v -> {
            Intent intent = new Intent(KpiOutOfStkDetailActivity.this, KpiOutOfStkInitialmageActivity.class);
            intent.putExtra("customer_id", cusId);
            intent.putExtra("transaction_id", transactionId);
            intent.putExtra("intentFlag", "InitialImg");
            intent.putExtra("brandName", brandName);
            intent.putExtra("AccessPoint", accessPoint);
            intent.putExtra("headerId", headerId);
            intent.putExtra("accessLocationId", accessLocationId);
            intent.putExtra("fromPage", "Initial");
            startActivity(intent);
        });
        cvFinalImg.setOnClickListener(v -> {
            Intent intent = new Intent(KpiOutOfStkDetailActivity.this, KpiOutOfStkInitialmageActivity.class);
            intent.putExtra("customer_id", cusId);
            intent.putExtra("brdImg", brdImg);
            intent.putExtra("intentFlag", "FinalImg");
            intent.putExtra("brandName", brandName);
            intent.putExtra("AccessPoint", accessPoint);
            intent.putExtra("headerId", headerId);
            intent.putExtra("accessLocationId", accessLocationId);
            intent.putExtra("fromPage", "Final");
            startActivity(intent);
        });
        cvItemCheck.setOnClickListener(v -> {
            Intent intent = new Intent(KpiOutOfStkDetailActivity.this, KpiOutOfStkItemsListActivity.class);
            intent.putExtra("customer_id", cusId);
            intent.putExtra("brandName", brandName);
            intent.putExtra("brdImg", brdImg);
            intent.putExtra("AccessPoint", accessPoint);
            intent.putExtra("fromPage", fromPage);
            intent.putExtra("headerId", headerId);
            intent.putExtra("accessLocationId", accessLocationId);
            startActivity(intent);
        });
        tvConfirm.setOnClickListener(v -> {
//            float initialCount = OutOfStockCaptureImageTableAdapter.getImageCountInitial(brandName,cusId,accessPoint);
//            float finalCount = OutOfStockCaptureImageTableAdapter.getImageCountFinal(brandName,cusId,accessPoint);
//            float pricingCount = OuOfStockItemPricingHeaderTableAdapter.getPricingCount(brandName,cusId,accessPoint);
//            if(initialCount > 0 & finalCount > 0 & pricingCount > 0){
//                Intent intent = new Intent(OutOfStockDetailList.this, OutOfStockDetailActivity.class);
//                intent.putExtra("customer_id", cusId);
//                intent.putExtra("brandName", brandName);
//                intent.putExtra("flag","Y");
//                intent.putExtra("brdImage",brdImg);
//                intent.putExtra("transaction_id", transactionId);
//                intent.putExtra("access_point", accessPoint);
//                startActivity(intent);
//            }
//            else if(initialCount <= 0 & finalCount <= 0 & pricingCount <= 0){
//                Intent intent = new Intent(OutOfStockDetailList.this, OutOfStockDetailActivity.class);
//                intent.putExtra("customer_id", cusId);
//                intent.putExtra("brandName", brandName);
//                intent.putExtra("flag","N");
//                intent.putExtra("brdImage",brdImg);
//                intent.putExtra("transaction_id", transactionId);
//                intent.putExtra("access_point", accessPoint);
//                startActivity(intent);
//            }
//            else {
//                Intent intent = new Intent(OutOfStockDetailList.this, OutOfStockDetailActivity.class);
//                intent.putExtra("customer_id", cusId);
//                intent.putExtra("brandName", brandName);
//                intent.putExtra("flag","M");
//                intent.putExtra("brdImage",brdImg);
//                intent.putExtra("transaction_id", transactionId);
//                intent.putExtra("access_point", accessPoint);
//                startActivity(intent);
//            }
            if ((ivTickInitial.getVisibility() == View.GONE) && (ivTickFinal.getVisibility() == View.GONE) && (ivItemCheck.getVisibility() == View.GONE)) {
                String brandId = BrandTableAdapter.getBrandIDFromName(brandName);
                OutOfStockHeaderTableAdapter.deleteOutOfStockHeader(transactionId, brandId);
                finish();
            } else {
                finish();
            }

        });

    }
}