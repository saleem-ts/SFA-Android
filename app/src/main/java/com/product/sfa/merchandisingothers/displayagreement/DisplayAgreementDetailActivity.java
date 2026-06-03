package com.product.sfa.merchandisingothers.displayagreement;

import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.utils.LogFile;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
import com.product.sfa.R;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.selAgreementDetailRequestKeys;
import static com.product.sfa.utils.volley.Constants.selAgreementDetailTag;

public class DisplayAgreementDetailActivity extends AppCompact implements
        CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    View inventView;
    RelativeLayout rl1, rlBack;
    ImageView ivBack, ivMenu;
    TextView tvAppBarTitle;
    String agreementNumber, agreementId;
    ProgressBar progressBar;
    TextView tvRemarks;
    private Target mTarget;
    Bitmap imgBitmap = null;
    String pdfUrl = "";
    CardView cvAttach;

    TextView tvAgreementTitle;
    TextView tvCategoryTitle;
    TextView tvSubCategoryTitle;
    TextView tvBrandTitle;
    TextView tvPaymentTitle;
    TextView tvOfferTitle;
    TextView tvRemarksTitle;
    CardView cvRemarks;
    TextView tvStartDateTitle;
    TextView tvEndDateTitle;
    TextView tvTotalAmountTitle;
    TextView tvMonthlyAmountTitle;
    TextView tvAttachDocumentTitle;
    TextView tvAgreementType;
    TextView tvCategoryType;
    TextView tvSubCategoryType;
    TextView tvBrandType;
    TextView tvStartDate;
    TextView tvEndDate;
    TextView tvPaymentType;
    TextView tvOfferType;
    TextView tvTotalAmount;
    TextView tvMonthlyAmount;
    ImageView ivCaptureImg;
    TextView tvDocument;
    ImageView ivStartDate;
    ImageView ivEndDate;
    ImageView ivDocument;
    LanguageManager languageManager;
    String fromPage;
    private LogFile logFile;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display_agreement_detail);
        getIntentValues();
        cast();
        initValuesToViews();
        action();
        agreementDetailPhpCall();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("agreementId")) {
            agreementId = getIntent().getStringExtra("agreementId");
            agreementNumber = getIntent().getStringExtra("agreementNumber");
            fromPage = getIntent().getStringExtra("fromPage");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        agreementId = savedInstanceState.getString("agreementId");
        agreementNumber = savedInstanceState.getString("agreementNumber");
        fromPage = savedInstanceState.getString("fromPage");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("agreementId", agreementId);
        outState.putString("agreementNumber", agreementNumber);
        outState.putString("fromPage", fromPage);
    }

    @Override
    public void onBackPressed() {
        finish();
    }


    private void cast() {
        inventView = findViewById(R.id.ab_NewAgreement);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        ivBack = inventView.findViewById(R.id.iv_back);
        rlBack = inventView.findViewById(R.id.rl_back);
        ivMenu = inventView.findViewById(R.id.iv_menu);
        progressBar = new ProgressBar(this);
        tvAgreementType = findViewById(R.id.tv_NewAgreementType);
        tvCategoryType = findViewById(R.id.tv_Category_type_data);
        tvSubCategoryType = findViewById(R.id.tv_subCategory_Type);
        tvBrandType = findViewById(R.id.tv_Brand_type);
        tvStartDate = findViewById(R.id.tv_start_day_text);
        tvEndDate = findViewById(R.id.tv_end_date_text);
        tvPaymentType = findViewById(R.id.tv_Payment_type);
        tvOfferType = findViewById(R.id.tv_ofr_type);
        tvTotalAmount = findViewById(R.id.tv_totalAmount_type);
        tvMonthlyAmount = findViewById(R.id.tv_monthly_hint);
        tvRemarks = findViewById(R.id.tv_remark);
        cvAttach = findViewById(R.id.cv_attach);


        tvAgreementTitle = findViewById(R.id.tv_AgreementName);

        tvCategoryTitle = findViewById(R.id.tv_Category_title);

        tvBrandTitle = findViewById(R.id.tv_Brand_title);


        tvSubCategoryTitle = findViewById(R.id.tv_Subcategory_title);
        tvStartDateTitle = findViewById(R.id.tv_start_date);

        tvEndDateTitle = findViewById(R.id.tv_end_date);

        tvPaymentTitle = findViewById(R.id.tv_Payment_title);


        tvTotalAmountTitle = findViewById(R.id.tv_total_Amount);


        tvMonthlyAmountTitle = findViewById(R.id.tv_monthly);
        tvAttachDocumentTitle = findViewById(R.id.tv_attach_doc);
        ivCaptureImg = findViewById(R.id.iv_capture_img);
        tvRemarksTitle = findViewById(R.id.tv_remarks);
        cvRemarks = findViewById(R.id.cv_remark);
        tvDocument = findViewById(R.id.tv_attachDocument);
        ivStartDate = findViewById(R.id.iv_start_date);
        ivEndDate = findViewById(R.id.iv_end_date);
        ivDocument = findViewById(R.id.iv_Document);

        languageManager = new LanguageManager(this);

        if (logFile == null)
            logFile = new LogFile(this);



    }

    private void initValuesToViews() {
        tvAppBarTitle.setText(agreementNumber);
        ivMenu.setVisibility(View.INVISIBLE);
    }

    private void action() {
//        tvAppBarTitle.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                finish();
//            }
//        });
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        mTarget = new Target() {
            @Override
            public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                imgBitmap = bitmap;
                ivCaptureImg.setImageBitmap(bitmap);
            }

            @Override
            public void onBitmapFailed(Exception e, Drawable errorDrawable) {

            }

            @Override
            public void onPrepareLoad(Drawable placeHolderDrawable) {

            }
        };
        ivCaptureImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (imgBitmap != null) {
                    showImage();
                }

            }
        });

        cvAttach.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openPdf();

            }
        });

        ivMenu.setOnClickListener(v -> {
            PopupMenu menuObject = new PopupMenu(this, v);
            menuObject.inflate(R.menu.view_pdf);
            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem item) {
                    switch ((item.getItemId())) {
                        case R.id.pdf:
                            if (URLUtil.isValidUrl("https://merch.dev-ts.online/UploadFiles/DE.pdf")) {
                                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://merch.dev-ts.online/UploadFiles/DE.pdf"));
                                startActivity(intent);
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Invalid_file_formate),
                                        getResources().getString(R.string.ok), "", "");
                            }
                            return true;
                    }
                    return true;
                }
            });
            menuObject.show();
        });
    }


    private void agreementDetailPhpCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.selAgreementDetailPHP)
                    .setKeys(selAgreementDetailRequestKeys)
                    .setValues(new String[]{
                            agreementId,
                            getString(R.string.datakey)
                    })
                    .setTag(selAgreementDetailTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setExcludePrinting("dag_Image")
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }





    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case selAgreementDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.selAgreementDetailJson, Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            if (languageManager.getLang().equals("en")) {
                                tvAgreementType.setText(res[0][0]);
                                tvCategoryType.setText(res[0][2]);
                                tvSubCategoryType.setText(res[0][4]);
                                tvBrandType.setText(res[0][6]);
                                tvOfferType.setText(res[0][8]);
                                tvPaymentType.setText(res[0][12]);
                            } else {
                                tvAgreementType.setText(res[0][1]);
                                tvCategoryType.setText(res[0][3]);
                                tvSubCategoryType.setText(res[0][5]);
                                tvBrandType.setText(res[0][7]);
                                tvOfferType.setText(res[0][9]);
                                tvPaymentType.setText(res[0][13]);
                            }

                            tvStartDate.setText(res[0][10]);
                            tvEndDate.setText(res[0][11]);
                            tvTotalAmount.setText(res[0][14]);
                            tvMonthlyAmount.setText(res[0][15]);
                            tvRemarks.setText(res[0][18]);
                            pdfUrl = res[0][17];
                            Picasso.get().load(res[0][16]).into(mTarget);
                        }

                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.selAgreementDetailPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }

            }
            break;

        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case selAgreementDetailTag: {
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.selAgreementDetailPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "");
            }
            break;


        }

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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }


    public void showImage() {
        ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
        Bundle bundle = new Bundle();
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        imgBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        bundle.putByteArray("image", byteArray);
        showImageDialogFragment.setArguments(bundle);
        showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
    }

    private void openPdf() {
        if (URLUtil.isValidUrl(pdfUrl)) {
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(pdfUrl));
                intent.setPackage("com.google.android.apps.docs");
                this.startActivity(intent);

            } catch (Exception e) {
                Toast.makeText(this, getResources().getString(R.string.Invalid_file_format), Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, getResources().getString(R.string.Invalid_file_format), Toast.LENGTH_SHORT).show();
        }

    }
}