package com.product.sfa.actionhistory.outofstkah;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.RequestQueue;
import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock.KpiOutOfStkInitialmageAdapter;
import com.product.sfa.R;
import com.product.sfa.actionhistory.planogram.PlanogramImageDisplayAdapter;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchOutOfStockInitialAndFinalTag;

public class AHOutOfStocklmageActivity extends AppCompatActivity  implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    RecyclerView rv_imageTaken;
    RecyclerView.LayoutManager layoutManager;
    AHOutOfStocklmageAdapter captureImageMerchandisingAdaptor;
    private ArrayList<CaptureImageMerchandisingArrayList> captureImageMerchandisingArrayListList = new ArrayList<>();

    private ImageView ivBack;
    private TextView tvActivityTitle, tvCount,tvRemarks,tvSubmit;
    View lineView;
    TextView etNotes;
    private RequestQueue rQueue;
    int i = 0;
    String customerID, fromPage,brandName,accessPoint,headerId,accessLocationId,InitialImg,InitialRemark,FinalImage,FinalRemark;
    String ImageTaken;
    LanguageManager languageManager;
    RelativeLayout rlBack;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahout_of_stocklmage);
            getIntentValues();
            cast();
            initViews();
            action();
            initImageRecyclerView();
            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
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
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        fromPage = savedInstanceState.getString("fromPage");
        headerId = savedInstanceState.getString("headerId");
        accessLocationId = savedInstanceState.getString("accessLocationId");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("fromPage", fromPage);
        outState.putString("headerId", headerId);
        outState.putString("accessLocationId", accessLocationId);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("headerId")) {
            fromPage = getIntent().getStringExtra("fromPage");
            headerId = getIntent().getStringExtra("headerId");
            accessLocationId = getIntent().getStringExtra("accessLocationId");
            customerID = getIntent().getStringExtra("customer_id");
            FinalImage = getIntent().getStringExtra("FinalImage");
            FinalRemark = getIntent().getStringExtra("FinalRemark");
            InitialImg = getIntent().getStringExtra("InitialImg");
            InitialRemark = getIntent().getStringExtra("InitialRemark");
            brandName = getIntent().getStringExtra("brandName");
            accessPoint = getIntent().getStringExtra("accessPoint");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException("No intentFlag and customerID has been send via intent");
        }
    }


    @Override
    public void onBackPressed() {
        finish();
    }

    public void cast() {
        rv_imageTaken = findViewById(R.id.rv_imageTaken);
        tvSubmit = findViewById(R.id.tv_Submit);
        etNotes = findViewById(R.id.et_notes_capture);
        tvCount = findViewById(R.id.tv_note_count_image_capture);
        tvRemarks = findViewById(R.id.tv_Remarks_image_capture);
        lineView = findViewById(R.id.line_image_capture);


        View ablView = findViewById(R.id.abl_customer_selection);
        ivBack = ablView.findViewById(R.id.iv_back);
        rlBack = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);


        languageManager = new LanguageManager(this);
    }
    private void initImageRecyclerView() {
        layoutManager = new GridLayoutManager(this, 3);
        rv_imageTaken.setLayoutManager(layoutManager);
        rv_imageTaken.setAdapter(captureImageMerchandisingAdaptor);
        captureImageMerchandisingAdaptor = new AHOutOfStocklmageAdapter(this,ImageTaken);
        rv_imageTaken.setAdapter(captureImageMerchandisingAdaptor);
      ;
    }
    private void initViews() {

        tvActivityTitle.setText(getResources().getString(R.string.AH_Out_Of_Stock));
        if (fromPage.equals("Initial")) {
            if (InitialRemark.length() > 0) {
                etNotes.setText(InitialRemark);
            }
            if (InitialImg != null && !InitialImg.isEmpty()) {
                ImageTaken = InitialImg;
            }
        } else {
            if (FinalRemark.length() > 0) {
                etNotes.setText(FinalRemark);
            }
            if (FinalImage != null && !FinalImage.isEmpty()) {
                ImageTaken=FinalImage;

            }
        }
    }


    public void action() {

        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                finish();
            }
        });
    }




    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}