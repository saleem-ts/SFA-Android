package com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.RequestQueue;
import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchOutOfStockInitialAndFinalTag;

public class KpiOutOfStkInitialmageActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    RecyclerView rv_imageTaken;
    RecyclerView.LayoutManager layoutManager;
    KpiOutOfStkInitialmageAdapter captureImageMerchandisingAdaptor;
    private ArrayList<CaptureImageMerchandisingArrayList> captureImageMerchandisingArrayListList = new ArrayList<>();

    private ImageView ivBack;
    private TextView tvActivityTitle, tvCount,tvRemarks,tvSubmit;
    View lineView;
    TextView etNotes;
    private RequestQueue rQueue;
    int i = 0;
    String customerID, transaction_id, fromPage, note,intentFlag,brandName,accessPoint,pKey = "0",headerId,accessLocationId;
    LanguageManager languageManager;
    RelativeLayout rlBack;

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
        } else {
            throw new RuntimeException("No intentFlag and customerID has been send via intent");
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpi_out_of_stk_initialmage);

//        new DismissKeyboard(this, findViewById(R.id.rl_OutOfStk_ImageCapture));
        getIntentValues();
        cast();
        initViews();
        action();
        recyclerViewLoadData();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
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
        layoutManager = new GridLayoutManager(this, 4);
        rv_imageTaken.setLayoutManager(layoutManager);
        rv_imageTaken.setAdapter(captureImageMerchandisingAdaptor);
        captureImageMerchandisingAdaptor = new KpiOutOfStkInitialmageAdapter(this,captureImageMerchandisingArrayListList);
        rv_imageTaken.setAdapter(captureImageMerchandisingAdaptor);

        View ablView = findViewById(R.id.abl_customer_selection);
        ivBack = ablView.findViewById(R.id.iv_back);
        rlBack = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);


        languageManager = new LanguageManager(this);
    }

    private void initViews() {

            tvActivityTitle.setText(getResources().getString(R.string.KPI_Out_Of_Stock));

    }

    public void action() {

        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                    finish();
            }
        });
    }

    //load image to recyclerView
    private void recyclerViewLoadData() {
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetKPIMerchOutOfStockInitialAndFinalPHP)
                        .setTag(GetKPIMerchOutOfStockInitialAndFinalTag)
                        .setListener(this)
                        .setKeys(Constants.GetKPIMerchOutOfStockInitialAndFinalKeys)
                        .setValues(new String[]{headerId,accessLocationId})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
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
        switch (String.valueOf(tag)) {
            case GetKPIMerchOutOfStockInitialAndFinalTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    captureImageMerchandisingArrayListList.clear();
                    captureImageMerchandisingAdaptor.notifyDataSetChanged();
                } else {


                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetKPIMerchOutOfStockInitialAndFinalJson, Constants.JSON_ARRAY_RESULT);

                    captureImageMerchandisingArrayListList.clear();

                    for (int i = 0; i < res.length; i++) {

                        CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
                        if(fromPage.equals("Initial")) {
                            model.setImageUrl(res[0][0]);
                            if (res[0][2].equals("")) {
                                lineView.setVisibility(View.GONE);
                                tvRemarks.setVisibility(View.GONE);
                                etNotes.setVisibility(View.GONE);
                            } else {
                                lineView.setVisibility(View.VISIBLE);
                                tvRemarks.setVisibility(View.VISIBLE);
                                etNotes.setVisibility(View.VISIBLE);
                                etNotes.setText(res[i][2]);

                            }
                        }else {
                            model.setImageUrl(res[0][1]);
                            if (res[0][3].equals("")) {
                                lineView.setVisibility(View.GONE);
                                tvRemarks.setVisibility(View.GONE);
                                etNotes.setVisibility(View.GONE);
                            } else {
                                lineView.setVisibility(View.VISIBLE);
                                tvRemarks.setVisibility(View.VISIBLE);
                                etNotes.setVisibility(View.VISIBLE);
                                etNotes.setText(res[i][3]);

                            }
                        }
                        captureImageMerchandisingArrayListList.add(model);
                    }
                    captureImageMerchandisingAdaptor.notifyDataSetChanged();
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case GetKPIMerchOutOfStockInitialAndFinalTag: {

                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
            }
        }
    }
}