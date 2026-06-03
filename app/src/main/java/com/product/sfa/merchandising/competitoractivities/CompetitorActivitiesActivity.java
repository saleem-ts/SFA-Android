package com.product.sfa.merchandising.competitoractivities;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.BuildConfig;
import com.product.sfa.R;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;
import com.product.sfa.merchandising.messagebroadcasting.SelectItemDialogFragment;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageCompetitorTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompetitorActivitiesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CompetitorActivityTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CompetitorBrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CompetitorsTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CaptureImageCompetitorDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompetitorActivityDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompetitorActivityModels.CompetitorActivitiesDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompetitorsDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static java.util.Calendar.DAY_OF_MONTH;
import static java.util.Calendar.MONTH;
import static java.util.Calendar.YEAR;
import static java.util.Calendar.getInstance;

public class CompetitorActivitiesActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, ImageCapturingCallBackListener {

    //SearchableSpinner spinnerCompetitor;
    Spinner spinnerCompetitor, spBrand;
    ArrayList<SpinnerDataModel> mListCompetitor, mListBrand;
    SpinnerAdapter adapter;
    String compitetor_name = "Select competitor", compitetor_id = "0";
    Spinner spinnerActivity;
    ArrayList<SpinnerDataModel> mListActivity;
    ArrayList<CompetitorActivitiesDataModel> editData;
    ImageView ivBack, ivCompetitorImage;
    TextView tvActivityTitle;

    TextView startDateTv, endDateTv, attachImageStaticTv, tvbtnSubmit;
    EditText etActivityDesc, etRemarks, etSpace;
    Button btnCompImgDelete;
    CardView btnSend;
    RelativeLayout btnChooseImage,rlBack;

    String customer_id = "", transaction_id, fromPage, id;
    Boolean isEdit;
    ProgressBar progressBar;
    private boolean imgSelected = false;
    long pkey;
    CheckNetworkStatus status;
    long rowId;
    SelectItemDialogFragment dialogFragment;
    TextView tvDescCharacterCount;
    TextView tvRemarkCharacterCount;
    RecyclerView rvImage;
    private CaptureImageCompetitorAdaptor capture_adapter;
    ArrayList<CaptureImageMerchandisingArrayList> capture_list;
    private LogFile logFile;

    RelativeLayout relSpCompitetor;
    TextView tvSpCompeitetor, tvSpType, tvBrand;
    LanguageManager languageManager;
    String currentPhotoPath = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            CompetitorsTableAdapter.init(this);
            CompetitorActivitiesTableAdapter.init(this);
            CompetitorActivityTableAdapter.init(this);
            CaptureImageCompetitorTableAdapter.init(this);
            CompetitorBrandTableAdapter.init(this);
            BrandTableAdapter.init(this);

            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_competitor_activities);

            getIntentValues();
            cast();
            initView();
            setBrandSpinner();

            setActivityListSpinner();
            action();
            initCompetitorRecyclerView();
            recyclerViewLoadData();
            new DismissKeyboard(this, findViewById(R.id.rel_cca_parent));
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


    private void initView() {
        try {
            if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                tvActivityTitle.setText(getText(R.string.AH_Competitor_Activities));
                btnSend.setVisibility(View.GONE);
                relSpCompitetor.setVisibility(View.GONE);
                tvSpCompeitetor.setVisibility(View.VISIBLE);
                tvBrand.setVisibility(View.VISIBLE);
                tvSpType.setVisibility(View.VISIBLE);
                spinnerActivity.setVisibility(View.GONE);
                spBrand.setVisibility(View.GONE);
                etRemarks.setFocusable(false);
                etSpace.setFocusable(false);
                etActivityDesc.setFocusable(false);


            } else if (fromPage.equals("kpi")) {
                tvActivityTitle.setText(getText(R.string.kpi_Competitor_Activities));
                btnSend.setVisibility(View.GONE);
                relSpCompitetor.setVisibility(View.GONE);
                tvSpCompeitetor.setVisibility(View.VISIBLE);
                tvBrand.setVisibility(View.VISIBLE);
                tvSpType.setVisibility(View.VISIBLE);
                spinnerActivity.setVisibility(View.GONE);
                spBrand.setVisibility(View.GONE);
                etRemarks.setFocusable(false);
                etSpace.setFocusable(false);
                etActivityDesc.setFocusable(false);


            } else {
                tvActivityTitle.setText(getText(R.string.competitor_activities));
                btnSend.setVisibility(View.VISIBLE);
                tvSpCompeitetor.setVisibility(View.GONE);
                tvBrand.setVisibility(View.GONE);
                tvSpType.setVisibility(View.GONE);
                spinnerActivity.setVisibility(View.VISIBLE);
            }

            tvbtnSubmit.setText(getString(R.string.submit));
            if (isEdit) {
                editData = new ArrayList<>();
                editData.addAll(CompetitorActivitiesTableAdapter.getSingleActivityData(id));
                startDateTv.setText(editData.get(0).getStartDay());
                endDateTv.setText(editData.get(0).getEndDay());
                etActivityDesc.setText(editData.get(0).getDesc());
                etRemarks.setText(editData.get(0).getRemarks());
                etSpace.setText(editData.get(0).getSpace());
                tvbtnSubmit.setText(getString(R.string.update));
                tvSpCompeitetor.setText(editData.get(0).getCom_Name());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    // for getting intents
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        currentPhotoPath = savedInstanceState.getString("currentPhotoPath");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
        isEdit = savedInstanceState.getBoolean("isEdit");
        id = savedInstanceState.getString("id");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("currentPhotoPath", currentPhotoPath);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
        outState.putBoolean("isEdit", isEdit);
        outState.putString("id", id);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
            isEdit = getIntent().getBooleanExtra("isEdit", false);
            id = getIntent().getStringExtra("id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }


    private void cast() {
        try {
            status = new CheckNetworkStatus(getApplicationContext());
            View ablView = findViewById(R.id.ab_competitorActivity);
            ivBack = ablView.findViewById(R.id.iv_back);
            rlBack = ablView.findViewById(R.id.rl_back);
            tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
            spinnerCompetitor = findViewById(R.id.sp_competitor);
            spinnerActivity = findViewById(R.id.sp_type);
            rvImage = findViewById(R.id.rv_competitor);
            //   attachImageStaticTv = ablView.findViewById(R.id.tv_staticAttachImageTv);
            startDateTv = findViewById(R.id.tv_start_day_text);
            endDateTv = findViewById(R.id.tv_end_date_text);
            etActivityDesc = findViewById(R.id.et_notes_capture);
            tvDescCharacterCount = findViewById(R.id.tv_desc_character_count);
            tvRemarkCharacterCount = findViewById(R.id.tv_remark_character_count);
            etRemarks = findViewById(R.id.et_remark);
            //   btnChooseImage = findViewById(R.id.rl_chooseAttachmentRl);
            btnSend = findViewById(R.id.btn_send);
            etSpace = findViewById(R.id.et_space_value);
            tvbtnSubmit = findViewById(R.id.tv_submit_comptiterActivity);
            relSpCompitetor = findViewById(R.id.rel_sp_compatitor);
            tvSpCompeitetor = findViewById(R.id.tv_sp_compitetor_data);
            tvSpType = findViewById(R.id.tv_sp_type_data);
            spBrand = findViewById(R.id.sp_competitor_brand);
            tvBrand = findViewById(R.id.tv_sp_compitetor_brand);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
            if (logFile == null)
                logFile = new LogFile(this);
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
        try {
            if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                finish();
            } else {
                new CustomAlertDialog.Builder()
                        .with(CompetitorActivitiesActivity.this)
                        .setTitle("")
                        .setDescription(getString(R.string.do_u_want_to_exit))
                        .setPositiveButtonText(getString(R.string.yes))
                        .setNegativeButtonText(getString(R.string.no))
                        .isCancelable(true)
                        .setListener(CompetitorActivitiesActivity.this)
                        .setTag("back")
                        .show();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void action() {
        try {
            etActivityDesc.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    tvDescCharacterCount.setText(s.toString().length() + "/120");
                }
            });
            etRemarks.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
                    tvRemarkCharacterCount.setText(s.toString().length() + "/120");
                }
            });

            startDateTv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (fromPage.equals("customerOperation")) {
                        showDatePicker(startDateTv, "start");
                    }


                }
            });

            endDateTv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (fromPage.equals("customerOperation")) {
                        if (startDateTv.getText().equals("dd-mm-yyyy")) {
                            Toast.makeText(CompetitorActivitiesActivity.this, getString(R.string.Select_start_date), Toast.LENGTH_SHORT).show();
                        } else {
                            showDatePicker(endDateTv, "end");
                        }
                    }
                }
            });

            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                        finish();
                    } else {
                        new CustomAlertDialog.Builder()
                                .with(CompetitorActivitiesActivity.this)
                                .setTitle("")
                                .setDescription(getString(R.string.do_u_want_to_exit))
                                .setPositiveButtonText(getString(R.string.yes))
                                .setNegativeButtonText(getString(R.string.no))
                                .isCancelable(true)
                                .setListener(CompetitorActivitiesActivity.this)
                                .setTag("back")
                                .show();
                    }

                }
            });
//        tvActivityTitle.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                if (fromPage.equals("ah")) {
//                    finish();
//                } else {
//                    new CustomAlertDialog.Builder()
//                            .with(CompetitorActivitiesActivity.this)
//                            .setTitle("")
//                            .setDescription(getString(R.string.do_u_want_to_exit))
//                            .setPositiveButtonText(getString(R.string.yes))
//                            .setNegativeButtonText(getString(R.string.no))
//                            .isCancelable(true)
//                            .setListener(CompetitorActivitiesActivity.this)
//                            .setTag("back")
//                            .show();
//                }
//
//            }
//        });
            btnSend.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (checkIdDataFilled()) {
                        new CustomAlertDialog.Builder()
                                .with(CompetitorActivitiesActivity.this)
                                .setTitle("")
                                .setDescription(getString(R.string.Do_you_want_to_proceed))
                                .setPositiveButtonText(getString(R.string.yes))
                                .setNegativeButtonText(getString(R.string.no))
                                .isCancelable(true)
                                .setListener(CompetitorActivitiesActivity.this)
                                .setTag("submit")
                                .show();

                    }
                }
            });

            spBrand.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    setCompetitorListSpinner();
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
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
            capture_list = new ArrayList<>();
            rvImage.setLayoutManager(new GridLayoutManager(this, 4));
            capture_adapter = new CaptureImageCompetitorAdaptor(capture_list, this, fromPage);
            rvImage.setAdapter(capture_adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void setBrandSpinner() {
        try {
            int pos = 0;
            mListBrand = new ArrayList<>();
            SpinnerDataModel model1 = new SpinnerDataModel();
            model1.setName(getString(R.string.select_brnd));
            model1.setId("0");
            mListBrand.add(model1);

            ArrayList<BrandDataModel> brandList = new ArrayList<>(BrandTableAdapter.getAllBrandsWithCompitetor1());
            for (int i = 0; i < brandList.size(); i++) {
                SpinnerDataModel model2 = new SpinnerDataModel();
                model2.setId(brandList.get(i).getBrd_id());
                if (languageManager.getLang().equals("en")) {
                    model2.setName(brandList.get(i).getBrd_name());
                } else if (languageManager.getLang().equals("ar")) {
                    model2.setName(brandList.get(i).getBrd_name_arabic());
                }


                if (isEdit) {
                    if (editData.get(0).getBrd_ID().equals(brandList.get(i).getBrd_id())) {
                        pos = i + 1;
                    }
                }
                mListBrand.add(model2);
            }
            adapter = new SpinnerAdapter(CompetitorActivitiesActivity.this, mListBrand);
            spBrand.setAdapter(adapter);
            if (isEdit) {
                spBrand.setSelection(pos);
                tvBrand.setText(mListBrand.get(pos).getName());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void setCompetitorListSpinner() {
        try {
            int pos = 0;
            mListCompetitor = new ArrayList<>();
            SpinnerDataModel model1 = new SpinnerDataModel();
            model1.setName(getString(R.string.Select_competitor));
            model1.setId("0");
            mListCompetitor.add(model1);
            ArrayList<CompetitorsDataModel> data = CompetitorsTableAdapter.getAllCompetitors(mListBrand.get(spBrand.getSelectedItemPosition()).getId());
            for (int i = 0; i < data.size(); i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setId(data.get(i).getComID());
                if (languageManager.getLang().equals("en")) {
                    model.setName(data.get(i).getComName());
                } else if (languageManager.getLang().equals("ar")) {
                    model.setName(data.get(i).getComName_arabic());
                }


                if (isEdit) {
                    if (editData.get(0).getCom_ID().equals(data.get(i).getComID())) {
                        pos = i + 1;
                    }
                }


                mListCompetitor.add(model);
            }
//        ArrayList<String> nameList = new ArrayList<>();
//
//        for (int i = 0; i < mListCompetitor.size(); i++) {
//            nameList.add(mListCompetitor.get(i).getName());
//        }

            //    spinnerCompetitor.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, nameList));
            adapter = new SpinnerAdapter(CompetitorActivitiesActivity.this, mListCompetitor);
            spinnerCompetitor.setAdapter(adapter);
            if (isEdit) {
                spinnerCompetitor.setSelection(pos);
                tvSpCompeitetor.setText(mListCompetitor.get(pos).getName());

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void setActivityListSpinner() {
        try {
            int pos = 0;
            mListActivity = new ArrayList<>();
            ArrayList<CompetitorActivityDataModel> data = CompetitorActivityTableAdapter.getAllCompetitorActivity();
            for (int i = -1; i < data.size(); i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                if (i == -1) {
                    model.setName(getString(R.string.Select_type));
                    model.setId("0");
                } else {
                    if (languageManager.getLang().equals("en")) {
                        model.setName(data.get(i).getCatName());
                    } else if (languageManager.getLang().equals("ar")) {
                        model.setName(data.get(i).getCatName_arabic());
                    }

                    model.setId(data.get(i).getCatID());
                    if (isEdit) {
                        if (editData.get(0).getAct_ID().equals(data.get(i).getCatID())) {
                            pos = i + 1;
                        }
                    }
                }
                mListActivity.add(model);
            }

            adapter = new SpinnerAdapter(CompetitorActivitiesActivity.this, mListActivity);
            spinnerActivity.setAdapter(adapter);
            if (isEdit) {
                spinnerActivity.setSelection(pos);
                tvSpType.setText(mListActivity.get(pos).getName());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }



    private void showDatePicker(final TextView textView, String flag) {
        changeLanguage("en");

        Calendar c = getInstance();
        final int mYear; //c.get(YEAR);
        final int mMonth; //c.get(MONTH);
        final int mDay;//c.get(DAY_OF_MONTH);
        if (isEdit && !textView.getText().equals(R.string.dd_mm_yyyy)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2,Locale.US);
            try {
                Date date = simpleDateFormat.parse(textView.getText().toString());
                c.setTime(date);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }


        mYear = c.get(YEAR);
        mMonth = c.get(MONTH);
        mDay = c.get(DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(this,
                AlertDialog.THEME_HOLO_LIGHT,
                (view, year, monthOfYear, dayOfMonth) -> {
                    if (languageManager.getLang().equals("ar")) {
                        changeLanguage("ar");
                    }
                    String dateTime = String.format(Locale.US, "%d-%02d-%02d",
                            year, (monthOfYear + 1), dayOfMonth);
                    DateTimeModel model = new DateTimeModel();
                    model.setValue(dateTime);
                    model.setFromFormat(DateTimeModel.YYYY_MM_DD);
                    model.setToFormat(DateTimeModel.DD_MMM_YYYY_2);
                    String parsedDate = DateTimeUtils.parseTwoDateFormats(model);
                    textView.setText(parsedDate);
                }, mYear, mMonth, mDay);
        if (flag.equals("end")) {
            SimpleDateFormat format = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2, Locale.US);
            Date date;
            try {
                date = format.parse(startDateTv.getText().toString());
                long c2 = date.getTime();
                dialog.getDatePicker().setMinDate(c2);
            } catch (ParseException e) {
                e.printStackTrace();
            }

        }

        dialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialogInterface) {
                if (languageManager.getLang().equals("ar")) {
                    changeLanguage("ar");
                }
            }
        });
        dialog.show();
    }
    private void changeLanguage(String langCode) {
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);
        Resources resources = this.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        configuration.setLayoutDirection(locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }

    private void recyclerViewLoadData() {
        try {
            clearListFromAdapter();
            if (fromPage.equals("customerOperation")) {
                Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                        R.drawable.ic_attach_image);
                CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
                model.setImage(icon);
                capture_list.add(model);
            }

            if (isEdit) {
                ArrayList<CaptureImageCompetitorDataModel> imgData = CaptureImageCompetitorTableAdapter.getImgData(id);
                for (int i = 0; i < imgData.size(); i++) {
                    ByteArrayInputStream imageStream = new ByteArrayInputStream(imgData.get(i).getImage());
                    Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
                    CaptureImageMerchandisingArrayList model12 = new CaptureImageMerchandisingArrayList();
                    model12.setImage(bitmapImage);
                    capture_list.add(model12);
                }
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

    private void clearListFromAdapter() {
        if (capture_adapter != null) {
            capture_list.clear();
            capture_adapter.notifyDataSetChanged();
        }
    }

    private boolean checkIdDataFilled() {

        int CompPosition = spinnerCompetitor.getSelectedItemPosition();
        String compID = mListCompetitor.get(CompPosition).getId();
        int BrandPosition = spBrand.getSelectedItemPosition();
        String brandID = mListBrand.get(BrandPosition).getId();

        int typePosition = spinnerActivity.getSelectedItemPosition();
        String typeID = mListActivity.get(typePosition).getId();

        if (brandID.equals("0")) {
            customAlert(getString(R.string.select_brnd));
            return false;
        } else if (compID.equals("0")) {
            customAlert(getString(R.string.Select_competitor));
            return false;
        } else if (typeID.equals("0")) {
            customAlert(getString(R.string.select_Activity));
            return false;
        } else if (startDateTv.getText().toString().equals("") || startDateTv.getText().toString().equals("dd-mm-yyyy")) {
            customAlert(getString(R.string.Select_start_date));
            return false;
        } else if (endDateTv.getText().toString().equals("") || endDateTv.getText().toString().equals("dd-mm-yyyy")) {
            customAlert(getString(R.string.select_End_date));
            return false;
        } else if (etActivityDesc.getText().toString().equals("")) {
            customAlert(getString(R.string.Enter_Activity_description));
            return false;
        } else if (capture_list.size() <= 1) {
            customAlert(getString(R.string.choose_img));
            return false;
        } else if (etSpace.getText().toString().equals("")) {
            customAlert(getString(R.string.Enter_Space_occupied));
            return false;
        } else if (etRemarks.getText().toString().equals("")) {
            customAlert(getString(R.string.Enter_Remarks));
            return false;
        } else {
            return true;
        }
    }


    private void saveActivityToDB() {
        try {
            CompetitorActivitiesDataModel data = new CompetitorActivitiesDataModel();
            int posActivity = spinnerActivity.getSelectedItemPosition();
//        Bitmap imageBitmap = ((BitmapDrawable) ivCompetitorImage.getDrawable()).getBitmap();
//        ByteArrayOutputStream stream = new ByteArrayOutputStream();
//        imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//        byte[] byteArray = stream.toByteArray();
//        String imgBase64 = Base64.encodeToString(byteArray, Base64.DEFAULT);
            int posCompetitor = spinnerCompetitor.getSelectedItemPosition();
            int posbrand = spBrand.getSelectedItemPosition();
            data.setBrd_ID(mListBrand.get(posbrand).getId());
            data.setBrd_name(mListBrand.get(posbrand).getId());
            data.setAct_ID(mListActivity.get(posActivity).getId());
            data.setAct_name(mListActivity.get(posActivity).getName());
            data.setCom_ID(mListCompetitor.get(posCompetitor).getId());
            data.setTransactionID(transaction_id);
            data.setCom_Name(mListCompetitor.get(posCompetitor).getName());
            data.setStartDay(String.valueOf(startDateTv.getText()));
            data.setEndDay(String.valueOf(endDateTv.getText()));
            data.setDesc(String.valueOf(etActivityDesc.getText()));
            data.setSpace(String.valueOf(etSpace.getText()));
            data.setRemarks(String.valueOf(etRemarks.getText()));
            data.setCusID(customer_id);
            data.setUsrID(LoginSharedPref.getUsrId());
            data.setDph_ID(StartEndDayProcessSharedPref.getUdpId());
            //CompetitorActivitiesTableAdapter.updatePendingSingleCompetitorActivityData(data, rowId);

            if (isEdit) {
                CompetitorActivitiesTableAdapter.updateSingleCompetitorActivityData(data, id);
            } else {
                pkey = CompetitorActivitiesTableAdapter.insertSingleCompetitorActivityData(data);
            }
            if (isEdit) {
                CaptureImageCompetitorTableAdapter.deleteOneRecord(id);
            }
            for (int i = 0; i < capture_list.size(); i++) {
                if (i != 0) {
                    CaptureImageCompetitorDataModel model = new CaptureImageCompetitorDataModel();
                    model.setTransactionId(transaction_id);
                    if (isEdit) {
                        model.setCompetitorId(String.valueOf(id));
                    } else {
                        model.setCompetitorId(String.valueOf(pkey));
                    }
                    model.setCustId(customer_id);
                    ByteArrayOutputStream streams = new ByteArrayOutputStream();
                    capture_list.get(i).getImage().compress(Bitmap.CompressFormat.JPEG, 100, streams);
                    byte[] byteArrays = streams.toByteArray();
                    model.setImage(byteArrays);
                    CaptureImageCompetitorTableAdapter.insertAllCaptureImage(model);
                }
            }

            Toast.makeText(this, getString(R.string.Competitor_Activity_successfully_done), Toast.LENGTH_SHORT).show();
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
//        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//        if (status.isConnected() != null) {
//            progressBar.show();
//            uploadImageToServer(imgBase64, pkey);
//
//        } else {
//            Toast.makeText(this, "No internet connection, saved offline.", Toast.LENGTH_SHORT).show();
//            finish();
//        }
    }


    private void uploadImageToServer(String base64, long id) {
        String[] inputValues = new String[]{base64, LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, getString(R.string.datakey)};
        new CustomVolleyRequest.Builder()
                .with(this)

                .setUrl(URL + Constants.uploadImagePHP)
                .setKeys(Constants.uploadImageRequestKeys)
                .setValues(inputValues)
                .setListener(this)
                .setTag(Constants.uploadImageTag)
                .setSupplementary(id)
                .setLogfile(true)
                .start();

    }


    private void insertActivityToPhp(long Pkey) {
        try {
            Loggable.d("insertActivityToPhp Pkey : " + Pkey);

            CompetitorActivitiesDataModel data = CompetitorActivitiesTableAdapter.getAllUserData(Pkey);
            Loggable.d("insertActivityToPhp ActId" + data.getAct_ID());

            String[] inputValues = new String[]{data.getCusID(), data.getUsrID(), data.getDph_ID(), data.getCom_ID(), data.getAct_ID(), data.getStartDay(), data.getEndDay(), data.getDesc(), data.getSpace(), data.getRemarks(), data.getUploadPath(), getString(R.string.datakey), LoginSharedPref.getRotCompanyCode()};
            Loggable.d("insertActivityToPhp inpuValues : " + data.getCusID() + "\n" +
                    data.getUsrID() + "\n" +
                    data.getDph_ID() + "\n" +
                    data.getCom_ID() + "\n" +
                    data.getAct_ID() + "\n" +
                    data.getStartDay() + "\n" +
                    data.getEndDay().toString() + "\n" +
                    data.getDesc() + "\n" +
                    data.getSpace() + "\n" +
                    data.getRemarks() + "\n" +
                    data.getUploadPath()
            );
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.insCompActPHP)
                    .setKeys(Constants.insCompActKeys)
                    .setValues(inputValues)
                    .setListener(this)
                    .setTag(Constants.insCompActTag)
                    .setSupplementary(data.getId())
                    .setLogfile(true)
                    .start();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    //image picker related function
    private void AskPermission() {
        Dexter.withActivity(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            showImagePickerOptions();
                        }
                        if (report.isAnyPermissionPermanentlyDenied()) {
                            //  showSettingsDialog();
                            openSettings();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }

    private void showImagePickerOptions() {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.choose));
        String[] options = {getString(R.string.Camera), getString(R.string.Gallery)};
        builder.setItems(options, (dialog, selection) -> {

            switch (selection) {
                case 0:
                    takeCameraImage();
                    break;
                case 1:
                    chooseImageFromGallery();
                    break;
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void takeCameraImage() {
        Dexter.withContext(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            //  fileName = System.currentTimeMillis() + ".jpg";
//                            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//                            //  takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, getCacheImagePath(fileName));
//                            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
//                                startActivityForResult(takePictureIntent, 101);
//                            }
                            dispatchTakePictureIntent();
                        }
                    }



                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }


                }).check();
    }

    private void chooseImageFromGallery() {
        Dexter.withActivity(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            Intent pickPhoto = new Intent(Intent.ACTION_PICK,
                                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                            startActivityForResult(pickPhoto, 102);
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }

                }).check();
    }

    private void setResultCancelled() {
        Intent intent = new Intent();
        setResult(Activity.RESULT_CANCELED, intent);
    }

    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
    }

    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        // Ensure that there's a camera activity to handle the intent
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            // Create the File where the photo should go
            File photoFile = null;
            try {
                photoFile = createImageFile();
            } catch (IOException ex) {
                // Error occurred while creating the File
                Loggable.d("Image Capture exception:", "" + ex);
            }
            // Continue only if the File was successfully created
            if (photoFile != null) {
                Uri photoURI = FileProvider.getUriForFile(this,
                        BuildConfig.APPLICATION_ID + ".fileprovider",
                        photoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(takePictureIntent, 101);
            }
        }

    }


    private File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        // String imageFileName = "JPEG_" + timeStamp + "_";
        String imageFileName = "JPEG_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );

        // Save a file: path for use with ACTION_VIEW intents
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }

    public static Bitmap rotateImage(Bitmap source, float angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(),
                matrix, true);
    }

    public Bitmap getResizedBitmap(Bitmap image, int maxSize) {
        int width = image.getWidth();
        int height = image.getHeight();

        float bitmapRatio = (float) width / (float) height;
        if (bitmapRatio > 1) {
            width = maxSize;
            height = (int) (width / bitmapRatio);
        } else {
            height = maxSize;
            width = (int) (height * bitmapRatio);
        }
        return Bitmap.createScaledBitmap(image, width, height, true);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            switch (requestCode) {
                case 101:
                    if (resultCode == RESULT_OK) {

                        File imgFile = new File(currentPhotoPath);
                        if (imgFile.exists()) {

                            Bitmap myBitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                            myBitmap = getResizedBitmap(myBitmap, 1024);
                            ExifInterface ei = null;
                            try {
                                ei = new ExifInterface(imgFile.getAbsolutePath());
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            int orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION,
                                    ExifInterface.ORIENTATION_UNDEFINED);

                            Bitmap rotatedBitmap = null;
                            switch (orientation) {

                                case ExifInterface.ORIENTATION_ROTATE_90:
                                    rotatedBitmap = rotateImage(myBitmap, 90);
                                    break;

                                case ExifInterface.ORIENTATION_ROTATE_180:
                                    rotatedBitmap = rotateImage(myBitmap, 180);
                                    break;

                                case ExifInterface.ORIENTATION_ROTATE_270:
                                    rotatedBitmap = rotateImage(myBitmap, 270);
                                    break;

                                case ExifInterface.ORIENTATION_NORMAL:
                                default:
                                    rotatedBitmap = myBitmap;
                            }
//                        myBitmap = rotateImage(myBitmap, 90);
                            CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
//                        model.setImage(myBitmap);
                            model.setImage(rotatedBitmap);
                            capture_list.add(model);
                            capture_adapter.notifyDataSetChanged();

                        }
                        //   Bundle extras = data.getExtras();
//                    if (extras != null) {
//                        Bitmap imageBitmap = (Bitmap) extras.get("data");
//                        if (imageBitmap != null) {
//                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                            byte[] byteArray = stream.toByteArray();
//                            CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
//                            model.setImage(imageBitmap);
//                            capture_list.add(model);
//                            capture_adapter.notifyDataSetChanged();
//                        } else {
//                            setResultCancelled();
//                        }
//                    } else {
//                        setResultCancelled();
//                    }
                    } else {
                        setResultCancelled();
                    }
                    break;
                case 102:
                    if (resultCode == RESULT_OK) {
                        Uri imageUri = data.getData();
                        try {
                            Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(),
                                    imageUri);
                            bitmap = getResizedBitmap(bitmap, 1024);
//                        bitmap = rotateImage(bitmap, 90);
                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
                            bitmap.compress(Bitmap.CompressFormat.JPEG, 50, stream);
                            byte[] byteArray = stream.toByteArray();
                            CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
                            model.setImage(bitmap);
                            capture_list.add(model);
                            capture_adapter.notifyDataSetChanged();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    } else {
                        setResultCancelled();
                    }
                    break;
                default:
                    setResultCancelled();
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
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {

            if (tag == Constants.uploadImageTag) {

                if (response.contains(Constants.JSON_NO_DATA)) {
                    Loggable.d(getString(R.string.no_data_available));
                    Toast.makeText(this, getString(R.string.no_data_available),
                            Toast.LENGTH_SHORT).show();
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        CompetitorActivitiesDataModel dataModel = new CompetitorActivitiesDataModel();
                        dataModel.setUploadPath(response);
                        dataModel.setId((int) ((long) supplementary));
                        int updateStatus = CompetitorActivitiesTableAdapter.updateImageUrl(dataModel);
                        if (updateStatus > 0) {
                            insertActivityToPhp((long) supplementary);
                        } else {
                            Loggable.d("image url update in db failed ");
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.uploadImagePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            } else if (tag == Constants.insCompActTag) {
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                if (response.contains(Constants.JSON_NO_DATA)) {
                    Loggable.d(getString(R.string.no_data_available));
                    Toast.makeText(this, getString(R.string.no_data_available),
                            Toast.LENGTH_SHORT).show();
                } else {
                    try {
                        if (response.contains(getString(R.string.Success))) {
                            Loggable.d(getString(R.string.Competitor_Activity_Added));
                            CompetitorActivitiesDataModel data = new CompetitorActivitiesDataModel();
                            data.setActStatus(Variables.DATA_IN_PHP_STATUS);
                            data.setId((int) supplementary);
                            //      CompetitorActivitiesTableAdapter.updateActivityUploadStatus(data);
                            Toast.makeText(this, getString(R.string.Competitor_Activity_Added), Toast.LENGTH_SHORT).show();


                        } else {
                            Loggable.d(getString(R.string.Competitor_Activity_Added));
                            Toast.makeText(this, getString(R.string.Competitor_Activity_failed_to_upload_saved_offline), Toast.LENGTH_SHORT).show();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.insCompActPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
                finish();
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
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
            progressBar.dismiss();
        }
        if (tag == Constants.uploadImageTag) {
            Loggable.d("The error in the request was : " + errorMessage + Constants.uploadImagePHP);
            Toast.makeText(this, "The error in the request was : " + errorMessage + ", " + Constants.uploadImagePHP,
                    Toast.LENGTH_SHORT).show();
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.uploadImagePHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        else if (tag == Constants.insCompActTag) {
            Loggable.d("The error in the request was : " + errorMessage + Constants.insCompActPHP);
            Toast.makeText(this, "The error in the request was : " + errorMessage + ", " + Constants.insCompActPHP,
                    Toast.LENGTH_SHORT).show();
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.insCompActPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        finish();
    }


    private void customAlert(String desc) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(getString(R.string.alert))
                .setDescription(desc)
                .setPositiveButtonText(getString(R.string.ok))
                .isCancelable(true)
                .setListener(CompetitorActivitiesActivity.this)
                .setTag("Mandatory")
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (tag.equals("Mandatory")) {

        } else if (String.valueOf(tag).equals("back")) {
            finish();
        } else if (String.valueOf(tag).equals("submit")) {
            saveActivityToDB();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }


    @Override
    public void captureImage() {
        AskPermission();
    }

    @Override
    public void showImage(int pos) {
        try {
            ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
            Bundle bundle = new Bundle();
            CaptureImageMerchandisingArrayList list = capture_list.get(pos);
            Bitmap imageBitmap = list.getImage();
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            bundle.putByteArray("image", byteArray);
            showImageDialogFragment.setArguments(bundle);
            showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void deleteImage(int pos) {
        try {
            capture_list.remove(pos);

            capture_adapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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
}