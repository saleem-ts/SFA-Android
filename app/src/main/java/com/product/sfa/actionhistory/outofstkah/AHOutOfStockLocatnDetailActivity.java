package com.product.sfa.actionhistory.outofstkah;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock.KpiOutOfStkDetailActivity;
import com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock.KpiOutOfStkInitialmageActivity;
import com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock.KpiOutOfStkItemsListActivity;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockHeaderTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.OutOfStockPricingHeaderDataModel;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.time.temporal.IsoFields;

public class AHOutOfStockLocatnDetailActivity extends AppCompatActivity {
    View inventView;
    RelativeLayout rl1, rlBack;
    ImageView ivBack, ivTickInitial, ivTickFinal, ivBrand, ivItemCheck;
    TextView tvTitle, tvBrand, tvAccessPoint;
    String brandName, accessPoint, cusId, transactionId, brdImg, pKey = "0", fromPage, brdId,headerId,accessLocationId;
    String isInitial,isFinal,InitialImage,InitialRemark,FinalImage,FinalRemark,ItemCheck;
    long PKey = 0;
    CardView cvInitialImg, cvFinalImg, cvItemCheck;
    TextView tvConfirm;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahout_of_stock_locatn_detail);
            setContentView(R.layout.activity_kpi_out_of_stk_detail);
            getIntentValues();
            cast();
            initValuesToViews();
    //        InsertHeaderData();
            listner();
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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
            isInitial = getIntent().getStringExtra("isInitial");
            isFinal = getIntent().getStringExtra("isFinal");
            InitialImage = getIntent().getStringExtra("InitialImage");
            FinalImage = getIntent().getStringExtra("FinalImage");
            InitialRemark = getIntent().getStringExtra("InitialRemark");
            FinalRemark = getIntent().getStringExtra("FinalRemark");
            ItemCheck = getIntent().getStringExtra("ItemCheck");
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
        isInitial = savedInstanceState.getString("isInitial");
        isFinal = savedInstanceState.getString("isFinal");
        InitialRemark = savedInstanceState.getString("InitialRemark");
        FinalImage = savedInstanceState.getString("FinalImage");
        FinalRemark = savedInstanceState.getString("FinalRemark");
        InitialImage = savedInstanceState.getString("InitialImage");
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
        outState.putString("isFinal", isFinal);
        outState.putString("isInitial", isInitial);
        outState.putString("InitialImage", InitialImage);
        outState.putString("InitialRemark", InitialRemark);
        outState.putString("FinalImage", FinalImage);
        outState.putString("FinalRemark", FinalRemark);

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


        tvTitle.setText(getResources().getString(R.string.AH_Out_Of_Stock));
        tvConfirm.setVisibility(View.GONE);

        if (isInitial.equals("Y")) {
            cvInitialImg.setBackground(getResources().getDrawable(R.drawable.button_home_white, null));
            cvInitialImg.setAlpha(1f);
            cvInitialImg.setClickable(true);
        } else {
            cvInitialImg.setBackground(getResources().getDrawable(R.drawable.button_home_grey, null));
            cvInitialImg.setAlpha(0.3f);
            cvInitialImg.setClickable(false);
        }
        if (isFinal.equals("Y")) {
            cvFinalImg.setBackground(getResources().getDrawable(R.drawable.button_home_white, null));
            cvFinalImg.setAlpha(1f);
            cvFinalImg.setClickable(true);
        } else {
            cvFinalImg.setBackground(getResources().getDrawable(R.drawable.button_home_grey, null));
            cvFinalImg.setAlpha(0.3f);
            cvFinalImg.setClickable(false);
        }
        if (ItemCheck .equals("Yes")) {
            cvItemCheck.setBackground(getResources().getDrawable(R.drawable.button_home_white, null));
            cvItemCheck.setAlpha(1f);
            cvItemCheck.setClickable(true);
        } else {
            cvItemCheck.setBackground(getResources().getDrawable(R.drawable.button_home_grey, null));
            cvItemCheck.setAlpha(0.3f);
            cvItemCheck.setClickable(false);
        }


    }

    private void listner() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();


            });
            cvInitialImg.setOnClickListener(v -> {
                Intent intent = new Intent(AHOutOfStockLocatnDetailActivity.this, AHOutOfStocklmageActivity.class);
                intent.putExtra("customer_id", cusId);
                intent.putExtra("transaction_id", transactionId);
                intent.putExtra("InitialImg", InitialImage);
                intent.putExtra("InitialRemark", InitialRemark);
                intent.putExtra("brandName", brandName);
                intent.putExtra("AccessPoint", accessPoint);
                intent.putExtra("headerId", headerId);
                intent.putExtra("accessLocationId", accessLocationId);
                intent.putExtra("fromPage", "Initial");
                startActivity(intent);
            });
            cvFinalImg.setOnClickListener(v -> {
                Intent intent = new Intent(AHOutOfStockLocatnDetailActivity.this, AHOutOfStocklmageActivity.class);
                intent.putExtra("customer_id", cusId);
                intent.putExtra("brdImg", brdImg);
                intent.putExtra("FinalImage", FinalImage);
                intent.putExtra("FinalRemark", FinalRemark);
                intent.putExtra("brandName", brandName);
                intent.putExtra("AccessPoint", accessPoint);
                intent.putExtra("headerId", headerId);
                intent.putExtra("accessLocationId", accessLocationId);
                intent.putExtra("fromPage", "Final");
                startActivity(intent);
            });
            cvItemCheck.setOnClickListener(v -> {
                Intent intent = new Intent(AHOutOfStockLocatnDetailActivity.this, AHOutOfStockItemcheckListActivity.class);
                intent.putExtra("customer_id", cusId);
                intent.putExtra("brandName", brandName);
                intent.putExtra("brdImg", brdImg);
                intent.putExtra("AccessPoint", accessPoint);
                intent.putExtra("fromPage", fromPage);
                intent.putExtra("headerId", headerId);
                intent.putExtra("accessLocationId", accessLocationId);
                startActivity(intent);
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(true)
                .show();
    }
}