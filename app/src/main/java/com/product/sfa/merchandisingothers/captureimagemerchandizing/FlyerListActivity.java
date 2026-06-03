package com.product.sfa.merchandisingothers.captureimagemerchandizing;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CaptureImageMerchandizingDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.ImageCaptureListTag;
import static java.util.Calendar.getInstance;

public class FlyerListActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners,DatePickerDialog.OnDateSetListener{

    ArrayList<CaptureImageMerchandizingDataModel> captureImageMerchandizingDataModels = new ArrayList<>();
    RecyclerView rvFlyerList;
    View inventView;
    RelativeLayout rlBack,rlDateClose;
    CardView cvDate;
    TextView tvAppBarTitle, tvDate,tvNoData;
    FlyerListAdapter flyerListAdapter;
    LanguageManager languageManager;
    String customerID,spinner, captureDate;
    public ProgressBar progressBar;
    private Spinner spType;
    ArrayList<SpinnerDataModel> spTypeList;
    SpinnerAdapter spTypeAdapter;
    int flag=0;
    private LogFile logFile;



    String expDate ="";
    String orderStatus;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_flyer_list);
        getIntentValues();
        cast();
//        Calendar calendar = Calendar.getInstance();
//
//        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd", Locale.US);
//        expDate = dateFormat.format(calendar.getTime());
//
//        SimpleDateFormat displayFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
//        String startDateText = displayFormat.format(calendar.getTime());
//        tvDate.setText(startDateText);
        initItemsRecylerView();
        callFlyerListPhp();
        initValuestoviews();
        lisners();
        setSpinnerType();
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customerID = savedInstanceState.getString("custID");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("custID", customerID);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("custID")) {
            customerID = getIntent().getStringExtra("custID");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }
    private void initValuestoviews() {
        tvAppBarTitle.setText(R.string.Previous_Captures);
    }

    private void cast() {
        inventView =findViewById(R.id.abl_customer_selection);
        tvAppBarTitle=inventView.findViewById(R.id.tv_activity_title);
        rlBack=inventView.findViewById(R.id.rl_back);
        tvNoData=findViewById(R.id.tv_no_data);
        tvDate=findViewById(R.id.tv_date);
        cvDate=findViewById(R.id.cv_date);
        spType =findViewById(R.id.sp_type);
        rlDateClose =findViewById(R.id.rl_close);
        spTypeList = new ArrayList<>();
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);

    }

    private void callFlyerListPhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.ImageCaptureListPHP)
                    .setTag(ImageCaptureListTag)
                    .setListener(this)
                    .setKeys(Constants.ImageCaptureListRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customerID})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

    }


    private void initItemsRecylerView() {
        rvFlyerList = findViewById(R.id.rv_flyer_list);
        setCustomerLayoutManager();
        flyerListAdapter = new FlyerListAdapter( this, captureImageMerchandizingDataModels);
        rvFlyerList.setAdapter(flyerListAdapter);
    }

    private void setCustomerLayoutManager() {
        rvFlyerList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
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

    private void setSpinnerType() {
        String[] sections = {getResources().getString(R.string.Select_type), getResources().getString(R.string.General), getResources().getString(R.string.Flyer)};
        spTypeList.clear();;
        for (int i = 0; i < 3; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spTypeList.add(model);
        }
        spTypeAdapter = new SpinnerAdapter(FlyerListActivity.this, spTypeList);
        spType.setAdapter(spTypeAdapter);
    }


    private void lisners() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        rlDateClose.setOnClickListener(v -> {
            tvDate.setText("");
            flag = 0;
            flyerListAdapter.updateList(filter());
        });

        cvDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });
        spType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if(spTypeList.get(spType.getSelectedItemPosition()).getName().equals(getResources().getString(R.string.General))){
                    spinner = "G";
                }else if(spTypeList.get(spType.getSelectedItemPosition()).getName().equals(getResources().getString(R.string.Flyer))){
                    spinner = "F";
                }else {
                    spinner = getResources().getString(R.string.Select_type);
                }
                if(spinner.equals(getResources().getString(R.string.Select_type))){
                    flyerListAdapter.updateList(captureImageMerchandizingDataModels);
                }
                else{
                    flyerListAdapter.updateList(filter());
                }
                if(flag == 1){
                    Log.d("date", captureDate);
                    String spinner2;
                    if(spTypeList.get(spType.getSelectedItemPosition()).getName().equals(getResources().getString(R.string.General))){
                        spinner2 = "G";
                    }else if(spTypeList.get(spType.getSelectedItemPosition()).getName().equals(getResources().getString(R.string.Flyer))){
                        spinner2 = "F";
                    }else {
                        spinner2 = getResources().getString(R.string.Select_type);
                    }
                    Log.d("spinner",spinner);
                    flyerListAdapter.updateList(filterDate(captureDate,spinner2));
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

    }

    private void showDatePickerDialog(){

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                this,
                Calendar.getInstance().get(Calendar.YEAR),
                Calendar.getInstance().get(Calendar.MONTH),
                Calendar.getInstance().get(Calendar.DAY_OF_MONTH)
        );
//        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis()+24*60*60*1000);
        Calendar currentDate = Calendar.getInstance();
        currentDate.add(Calendar.DAY_OF_MONTH, -30);
        Date minimumDate = currentDate.getTime();
//
//            // Set the minimum date to the calculated minimumDate
        datePickerDialog.getDatePicker().setMinDate(minimumDate.getTime());
        datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());


        datePickerDialog.show();
    }


    @Override
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {

        String date = + dayOfMonth + "/" + (month+1) + "/" + year;
        DateTimeModel model4 = new DateTimeModel();
        model4.setValue(date);
        model4.setFromFormat(DateTimeModel.DD_MM_YYYY3);
        model4.setToFormat(DateTimeModel.DDMMMYYYY);
//        tvDate.setText(date);
        String dateText = DateTimeUtils.parseTwoDateFormats(model4);
        tvDate.setText(dateText);
        captureDate = DateTimeUtils.parseTwoDateFormats(model4);
        flag=1;
        flyerListAdapter.updateList(filterDate(captureDate,spinner));
    }
    public ArrayList<CaptureImageMerchandizingDataModel> filterDate(String dateCapture, String spinner1) {
        ArrayList<CaptureImageMerchandizingDataModel> list = new ArrayList<>();
        for (int i = 0; i < captureImageMerchandizingDataModels.size(); i++) {
            CaptureImageMerchandizingDataModel model = captureImageMerchandizingDataModels.get(i);
            if (model.getDate().contains(dateCapture) && model.getCaptureType().equalsIgnoreCase(spinner1)) {
                list.add(model);
            }
            if(model.getDate().contains(dateCapture) && spinner1.contains(getResources().getString(R.string.Select_type))){
                list.add(model);
            }
        }
        return list;
    }
    public ArrayList<CaptureImageMerchandizingDataModel> filter() {
        ArrayList<CaptureImageMerchandizingDataModel> list = new ArrayList<>();
        for (int i = 0; i < captureImageMerchandizingDataModels.size(); i++) {
            CaptureImageMerchandizingDataModel model = captureImageMerchandizingDataModels.get(i);
            if (model.getCaptureType().equalsIgnoreCase(spinner)) {
                list.add(model);
            }
            else if(spinner.equals(getResources().getString(R.string.Select_type))){
                list.add(model);
            }
        }
        return list;
    }
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(ImageCaptureListTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }

                tvNoData.setVisibility(View.VISIBLE);
                captureImageMerchandizingDataModels.clear();
                flyerListAdapter.notifyDataSetChanged();
            } else {

                try {
                    tvNoData.setVisibility(View.GONE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.ImageCaptureListJson,
                            Constants.JSON_ARRAY_RESULT);
                    captureImageMerchandizingDataModels.clear();
                    for (int i = 0; i < res.length; i++) {
                        CaptureImageMerchandizingDataModel model = new CaptureImageMerchandizingDataModel();
                        model.setDate(res[i][1]);
                        model.setCaptureType(res[i][2]);
                        model.setImgUrl(res[i][3]);
                        model.setRemark(res[i][4]);

                        String[] imageUrlArray = res[i][3].split(",");

// Create a list to hold image URLs
                        ArrayList<String> imageUrlList = new ArrayList<>(Arrays.asList(imageUrlArray));
                        model.setImgUrls(imageUrlList);


                        captureImageMerchandizingDataModels.add(model);
                    }
                    flyerListAdapter.notifyDataSetChanged();
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                }catch (Exception e){
                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.ImageCaptureListPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }
                }

            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case ImageCaptureListTag: {

                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.ImageCaptureListPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
            }
        }
    }
}