package com.product.sfa.merchandising.competitoractivities;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageCompetitorTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompetitorActivitiesTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CaptureImageCompetitorDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompetitorActivityModels.CompetitorActivitiesDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;

public class CompetitorActivitesActionHistoryActivity extends AppCompact implements ImageCapturingCallBackListener,CustomAlertDialog.OnAlertButtonClickListeners{
    TextView tvCompetitor, tvActivity, tvStartDate, tvEndDate, tvSpace, tvTitle, tvCharacterCount, tvCharacterCountRemarks;
    ImageView ivBack;
    View albView;
    EditText etDescribe, etRemarks;
    RecyclerView rvImage;
    RelativeLayout rlTitle,rlBack;
    String id, transaction_id;
    ArrayList<CaptureImageMerchandisingArrayList> capture_list;
    private CaptureImageCompetitorAdaptor capture_adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            CompetitorActivitiesTableAdapter.init(this);
            CaptureImageCompetitorTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_competitor_activites_action_history);
            cast();
            getIntentValues();
            listeners();
            initValuesToViews();
            initCompetitorRecyclerView();
            loadData();
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    @Override
    public void onBackPressed() {
        finish();
    }


    // for getting intents
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        id = savedInstanceState.getString("id");
        transaction_id = savedInstanceState.getString("transaction_id");
    }
    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("id", id);
        outState.putString("transaction_id", transaction_id);

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("id")) {
            id = getIntent().getStringExtra("id");
            transaction_id = getIntent().getStringExtra("transaction_id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }
    private void initValuesToViews() {
        tvTitle.setText(getText(R.string.competitor_activities));
        etDescribe.setEnabled(false);
        etRemarks.setEnabled(false);
    }

    private void cast() {
        try {
            albView = findViewById(R.id.ab_competitorActivity);
            tvTitle = albView.findViewById(R.id.tv_activity_title);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            rlTitle = albView.findViewById(R.id.rl_title);
            tvCompetitor = findViewById(R.id.tv_competitor_text);
            tvActivity = findViewById(R.id.tv_activity_type_action_history);
            tvStartDate = findViewById(R.id.tv_start_date_text);
            tvEndDate = findViewById(R.id.tv_end_date_text);
            tvSpace = findViewById(R.id.tv_space_value);
            etDescribe = findViewById(R.id.et_notes_capture);
            etRemarks = findViewById(R.id.et_remarks_two);
            rvImage = findViewById(R.id.recyclerView);
            tvCharacterCount = findViewById(R.id.tv_character_count);
            tvCharacterCountRemarks = findViewById(R.id.tv_character_count2);
            capture_list = new ArrayList<>();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void initCompetitorRecyclerView() {
        try {
            rvImage = findViewById(R.id.recyclerView);
            rvImage.setLayoutManager(new GridLayoutManager(this, 4));
            capture_adapter = new CaptureImageCompetitorAdaptor(capture_list, this, "");
            rvImage.setAdapter(capture_adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }




    private void loadData() {
        try {

            ArrayList<CompetitorActivitiesDataModel> data = CompetitorActivitiesTableAdapter.getSingleActivityData(id);
            tvCompetitor.setText(data.get(0).getCom_Name());
            tvActivity.setText(data.get(0).getAct_name());
            tvStartDate.setText(data.get(0).getStartDay());
            tvEndDate.setText(data.get(0).getEndDay());
            etDescribe.setText(data.get(0).getDesc());
            tvSpace.setText(data.get(0).getSpace());
            etRemarks.setText(data.get(0).getRemarks());

            ArrayList<CaptureImageCompetitorDataModel> imgData = CaptureImageCompetitorTableAdapter.getImgData(id);
            capture_list.clear();
            for (int i = 0; i < imgData.size(); i++) {
                ByteArrayInputStream imageStream = new ByteArrayInputStream(imgData.get(i).getImage());
                Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
                CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
                model.setImage(bitmapImage);
                capture_list.add(model);
            }
            capture_adapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }


    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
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


    @Override
    public void captureImage() {

    }

    @Override
    public void showImage(int pos) {

    }

    @Override
    public void deleteImage(int pos) {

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
}

