package com.product.sfa.KPIs.cashsummary;

import android.os.Build;
import android.os.Bundle;

import android.view.View;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;

import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.PettyCashTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SettlementReceiptImageTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;

import static com.product.sfa.utils.volley.Constants.settlementTotalPHP;
import static com.product.sfa.utils.volley.Constants.settlementTotalRequestKeys;
import static com.product.sfa.utils.volley.Constants.settlementTotalTag;

public class CashSummaryActivity extends AppCompact implements  CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    ImageView ivBack;
    RelativeLayout rl_title,rlBack;
    TextView tvStrInvCash, tvStrArCash, tvStrAdvCash, tvStrTotCash, tvStrLoadOutDebitCash,tvCummulativeCash, tvLoadOutDebitNote,tvCumulativeVariance;
    TextView tvActivityTitle, tvCashInvoice, tvArCash,tvAdvPaymentCash, tvTotalCash;
    View albView;
    ProgressBar progressBar;
    String stvCashInvoice,stvArCash,stvTotalCash;
    String totalCash;




    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        SettlementReceiptImageTableAdapter.init(this);
        PettyCashTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cash_summary);
        cast();
        initValuesToViews();
        getcustomerdata();
        listener();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        tvStrInvCash.setText(StartEndDayProcessSharedPref.getCurrency());
        tvStrArCash.setText(StartEndDayProcessSharedPref.getCurrency());
        tvStrAdvCash.setText(StartEndDayProcessSharedPref.getCurrency());
        tvStrTotCash.setText(StartEndDayProcessSharedPref.getCurrency());
        tvStrLoadOutDebitCash.setText(StartEndDayProcessSharedPref.getCurrency());
        new DismissKeyboard(this, findViewById(R.id.rel_payment_parent));

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }


    @Override
    public void onBackPressed() {
        finish();
    }

    private void getcustomerdata() {
        try{

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + settlementTotalPHP)
                    .setListener(this)
                    .setKeys(settlementTotalRequestKeys)
                    .setValues(new String[]{
                            StartEndDayProcessSharedPref.getUdpId(),
                            getString(R.string.datakey)
                    })
                    .setTag(settlementTotalTag)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "");
        }
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
        tvCashInvoice = findViewById(R.id.tv_cash_invoice_amount_payment);
        tvArCash = findViewById(R.id.tv_ar_collection_cash_qty_payment);
        tvAdvPaymentCash = findViewById(R.id.tv_adv_payment_value_payment);
        tvLoadOutDebitNote = findViewById(R.id.tv_price_load_out_debit_note);
        tvCumulativeVariance = findViewById(R.id.tv_cumulative_varaiance);
        tvTotalCash = findViewById(R.id.tv_total_cash_value_payment);








        tvStrInvCash = findViewById(R.id.tv_aed1_amount_payment);
        tvStrArCash = findViewById(R.id.tv_aed2_cash_qty_payment);
        tvStrAdvCash = findViewById(R.id.tv_aed5__payment);
        tvStrTotCash = findViewById(R.id.tv_aed3_payment);
        tvStrLoadOutDebitCash = findViewById(R.id.tv_aed5_load_out_debit_note);
        tvCummulativeCash = findViewById(R.id.tv_aed6_load_out_debit_note);


        progressBar = new ProgressBar(this);



    }


    private void initValuesToViews() {

        tvActivityTitle.setText(getText(R.string.Cash_summary));
    }





    private void listener() {
        rlBack.setOnClickListener(view -> {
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        try{
        switch ((String) tag) {

            case settlementTotalTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    showAlertDialog("", getResources().getString(R.string.No_data_available), getResources().getString(R.string.ok), "", "");
                    tvCashInvoice.setText("0.00");
                    tvArCash.setText("0.00");
                    tvTotalCash.setText("0.00");
                    tvAdvPaymentCash.setText("0.00");
                    tvLoadOutDebitNote.setText("0.00");
                    tvCumulativeVariance.setText("0.00");

                    progressBar.dismiss();

                } else {
                    progressBar.dismiss();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.settlementTotalJson,
                            Constants.JSON_ARRAY_RESULT);

                    try {
                        totalCash =res[0][2];
                        tvCashInvoice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][0]))));
                        stvCashInvoice = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][0]))));
                        tvArCash.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][1]))));
                        stvArCash = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][1]))));
                        tvTotalCash.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][2]))));
                        stvTotalCash = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][2]))));
                        tvAdvPaymentCash.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][3]))));
                        tvLoadOutDebitNote.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][4]))));
                        tvCumulativeVariance.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[0][5]))));
                    }catch (NumberFormatException e){
                    }

                }
            }
            break;

        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case settlementTotalTag: {
                tvCashInvoice.setText("0.00");
                tvArCash.setText("0.00");
                tvTotalCash.setText("0.00");
                tvAdvPaymentCash.setText("0.00");
                tvLoadOutDebitNote.setText("0.00");
                tvCumulativeVariance.setText("0.00");

                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "eee");
                progressBar.dismiss();
            }
            break;

        }
    }
}