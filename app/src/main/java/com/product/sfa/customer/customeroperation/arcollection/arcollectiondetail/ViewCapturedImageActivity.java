package com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;

import org.checkerframework.checker.nullness.qual.NonNull;

public class ViewCapturedImageActivity extends AppCompact {

    private ImageView ivCapturedImage;
    View view, albView;
    private ImageView ivBack, ivClose;
    private TextView tvActivityTitle;
    private Button btnRetake, btnDelete;
    private View llButtons;
    private Bitmap bmp;
    RelativeLayout rlBack;
    private String intentFlag;
    private byte[] byteArray;
    public static Bitmap globalBitmap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_view_captured_image);
            cast();
            listeners();
            getIntentValues();
            initViewData();
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("intentFlag")) {
            intentFlag = getIntent().getStringExtra("intentFlag");
            //   byteArray = getIntent().getByteArrayExtra("image");
            if (globalBitmap != null) {
                bmp = globalBitmap;
                globalBitmap = null; // Clear to prevent memory leaks
            } else {
                bmp = getIntent().getParcelableExtra("BitmapImage");
            }
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_intentFlag_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        intentFlag = savedInstanceState.getString("intentFlag");
        //  byteArray = savedInstanceState.getByteArray("image");
        bmp = savedInstanceState.getParcelable("image");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("intentFlag", intentFlag);
        // outState.putByteArray("image", byteArray);
        outState.putParcelable("BitmapImage",bmp);
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivCapturedImage = findViewById(R.id.iv_captured_image);
        btnRetake = findViewById(R.id.btn_retake_image);
        btnDelete = findViewById(R.id.btn_delete_image);
        llButtons = findViewById(R.id.ll_buttons);
        rlBack = findViewById(R.id.rl_back);

    }

    private void listeners() {
        tvActivityTitle.setOnClickListener(v -> {
            finish();
        });
        rlBack.setOnClickListener(v -> {
            finish();
        });
        
        btnRetake.setOnClickListener(v -> {
            setResult(RESULT_OK);
            finish();
        });

        btnDelete.setOnClickListener(v -> {
            setResult(2); // Using 2 for Delete
            finish();
        });
    }

    private void initViewData() {
        tvActivityTitle.setText(getText(R.string.View_Image));
        // bmp = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
        ivCapturedImage.setImageBitmap(bmp);
        
        if ("after".equals(intentFlag)) {
            llButtons.setVisibility(View.VISIBLE);
        } else {
            llButtons.setVisibility(View.GONE);
        }
    }

}