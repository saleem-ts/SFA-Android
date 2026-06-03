package com.product.sfa.customer.customeroperation.salesjob;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnNewActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;

public class GoodReturnHomeActivity extends AppCompatActivity implements CustomAlertDialogOld.OnAlertButtonClickListeners{
    TextView tvActivityTitle;
    RelativeLayout rl_title, rlBack;
    View albView;
    CardView cvOpenRtn, cvRestrictRtn, cvShcedules;
    String GRSettings , customer_id, transaction_id, payment_type, PageName;
    Animation fadeInAnimation;

    private boolean returnOptionsEnabled = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_good_return_home);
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
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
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

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            PageName = getIntent().getStringExtra("PageName");
            payment_type = getIntent().getStringExtra("payment_type");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.Good_Return);

    }
    private void listners() {
        try {
            cvOpenRtn.setOnClickListener(view -> {
                cvOpenRtn.startAnimation(fadeInAnimation);
                if (returnOptionsEnabled) {
                    // Disable other return options
                    cvRestrictRtn.setEnabled(false);
                    cvShcedules.setEnabled(false);

                    Intent intent = new Intent(GoodReturnHomeActivity.this, ReturnNewActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("PageName", "GR");
                    intent.putExtra("retType", "OP");
                    intent.putExtra("returnOptionsEnabled", returnOptionsEnabled);
                    startActivity(intent);
                    finish();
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
                cvRestrictRtn.startAnimation(fadeInAnimation);

                if (returnOptionsEnabled) {
                    // Disable other return options
                    cvOpenRtn.setEnabled(false);
                    cvShcedules.setEnabled(false);

                    Intent intent = new Intent(GoodReturnHomeActivity.this, ReturnActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("PageName", "GR");
                    intent.putExtra("cusData", GRSettings);
                    intent.putExtra("retType", "RE");
                    startActivity(intent);
                    finish();
                }
            });

// cvShcedules.setOnClickListener(view -> {
//            Intent intent = new Intent(GoodReturnHomeActivity.this, ReturnScheduleActivity.class);
//            startActivity(intent);
//        });

            cvShcedules.setOnClickListener(view -> {
                cvShcedules.startAnimation(fadeInAnimation);

                if (returnOptionsEnabled) {
                    // Disable other return options
                    cvOpenRtn.setEnabled(false);
                    cvRestrictRtn.setEnabled(false);

                    Intent intent = new Intent(GoodReturnHomeActivity.this, ReturnScheduleActivity.class);
                    startActivity(intent);
                    finish();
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
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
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