package com.product.sfa.customer.customeroperation.salesjob;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnNewActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;

public class BadReturnHomeActivity extends AppCompatActivity implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    TextView tvActivityTitle;
    RelativeLayout rl_title, rlBack;
    View albView;
    CardView cvOpenRtn, cvRestrictRtn, cvShcedules;
    private boolean returnOptionsEnabled = true;
    String customer_id, transaction_id, payment_type, PageName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_bad_return_home);
            getIntentValues();
            cast();
            listners();
            initValuesToViews();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            PageName = getIntent().getStringExtra("PageName");
            payment_type = getIntent().getStringExtra("payment_type");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.bad_return));
    }
//    private void listners() {
//        cvOpenRtn.setOnClickListener(view -> {
//            Intent intent = new Intent(BadReturnHomeActivity.this, ReturnNewActivity.class);
//            intent.putExtra("customer_id", "");
//            intent.putExtra("transaction_id", "");
//            intent.putExtra("payment_type", "");
//            intent.putExtra("PageName","BR");
//            intent.putExtra("retType","OP");
//            startActivity(intent);
//        });
//        cvRestrictRtn.setOnClickListener(view -> {
//            Intent intent = new Intent(BadReturnHomeActivity.this, ReturnActivity.class);
//            intent.putExtra("customer_id", "");
//            intent.putExtra("transaction_id", "");
//            intent.putExtra("payment_type", "");
//            intent.putExtra("PageName","BR");
//            intent.putExtra("retType","RE");
//            startActivity(intent);
//        });
//
//        cvShcedules.setOnClickListener(view -> {
//            Intent intent = new Intent(BadReturnHomeActivity.this, ReturnScheduleActivity.class);
//            startActivity(intent);
//        });
//        rlBack.setOnClickListener(view -> {
//           finish();
//        });
//
//
//    }


    private void listners() {
        try {

            cvOpenRtn.setOnClickListener(view -> {
                if (returnOptionsEnabled) {
                    // Disable other return options
                    cvRestrictRtn.setEnabled(false);
                    cvShcedules.setEnabled(false);

                    Intent intent = new Intent(BadReturnHomeActivity.this, ReturnNewActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("PageName", "GR");
                    intent.putExtra("retType", "OP");
                    intent.putExtra("returnOptionsEnabled", returnOptionsEnabled);
                    startActivity(intent);
                }
            });
//        cvRestrictRtn.setOnClickListener(view -> {
//            Intent intent = new Intent(GoodReturnHomeActivity.this, ReturnActivity.class);
//            intent.putExtra("customer_id", customer_id);
//            intent.putExtra("transaction_id", transaction_id);
//            intent.putExtra("payment_type", payment_type);
//            intent.putExtra("PageName","GR");
//            intent.putExtra("cusData",GRSettings);
//            intent.putExtra("retType","RE");
//            startActivity(intent);
//        });

            cvRestrictRtn.setOnClickListener(view -> {
                if (returnOptionsEnabled) {
                    // Disable other return options
                    cvOpenRtn.setEnabled(false);
                    cvShcedules.setEnabled(false);

                    Intent intent = new Intent(BadReturnHomeActivity.this, ReturnActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("PageName", "GR");
                    intent.putExtra("retType", "RE");
                    startActivity(intent);
                }
            });

// cvShcedules.setOnClickListener(view -> {
//            Intent intent = new Intent(GoodReturnHomeActivity.this, ReturnScheduleActivity.class);
//            startActivity(intent);
//        });

            cvShcedules.setOnClickListener(view -> {
                if (returnOptionsEnabled) {
                    // Disable other return options
                    cvOpenRtn.setEnabled(false);
                    cvRestrictRtn.setEnabled(false);

                    Intent intent = new Intent(BadReturnHomeActivity.this, ReturnScheduleActivity.class);
                    startActivity(intent);
                }
            });
            rlBack.setOnClickListener(view -> {
                // Enable all return options when going back
                cvOpenRtn.setEnabled(true);
                cvRestrictRtn.setEnabled(true);
                cvShcedules.setEnabled(true);

                finish();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void cast() {
        try {
            cvOpenRtn = findViewById(R.id.cv_not_processed_loadout);
            cvRestrictRtn = findViewById(R.id.cv_partial_delivered_loadout);
            cvShcedules = findViewById(R.id.cv_not_delivered_loadout);
            albView = findViewById(R.id.abl_customer_selection);
            rl_title = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rlBack = albView.findViewById(R.id.rl_back);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}