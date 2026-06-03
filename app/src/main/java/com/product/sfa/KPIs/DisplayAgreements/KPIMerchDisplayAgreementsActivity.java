package com.product.sfa.KPIs.DisplayAgreements;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.displayagreement.DisplayAgreementArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetActiveDisplayAgreementPHP;
import static com.product.sfa.utils.volley.Constants.GetActiveDisplayAgreementTag;
import static com.product.sfa.utils.volley.Constants.GetDisplayAgreementPHP;
import static com.product.sfa.utils.volley.Constants.GetDisplayAgreementTag;


public class KPIMerchDisplayAgreementsActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners,
        DatePickerDialog.OnDateSetListener{

    private RecyclerView rvAgreement;
    ImageView ivBack;
    TextView tvActivityTitle, tvNoData,tvCount,tvDate;
    RelativeLayout rlBack;
    View albView;
    String page,captureDate,customer_id;
    ProgressBar progressBar;
    CardView cvDate;
    private ArrayList<DisplayAgreementArrayList> item_list = new ArrayList<>();

    KPIMerchDisplayAgreementsAdapter displayAgreementsAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpimerch_display_agreements);
        cast();
        getIntentValues();
        initValuesToViews();
        inititemRecyclerView();
        listeners();

//        Calendar calendar = Calendar.getInstance();
//        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy", Locale.getDefault());
//        String todayDate = dateFormat.format(calendar.getTime());
//        tvDate.setText(todayDate);

    }
    @Override
    protected void onResume() {
        super.onResume();
        if (page.equals("New")) {
            getDisplayAgreement();
        }
        if (page.equals("Active")) {
            getActiveDisplayAgreement();
        }
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvNoData = findViewById(R.id.tv_nodata_display_agreement);
        tvCount=findViewById(R.id.tv_agreement_count);
        cvDate=findViewById(R.id.cv_date);
        tvDate=findViewById(R.id.tv_date);

    }
    private void initValuesToViews() {

        tvActivityTitle.setText(getResources().getString(R.string.Display_Agreements));


    }
    private void getIntentValues() {
        if (getIntent().hasExtra("page")) {
            page = getIntent().getStringExtra("page");
            customer_id = getIntent().getStringExtra("customer_id");

        }

    }

    private void inititemRecyclerView() {
        rvAgreement = findViewById(R.id.rv_Agreement);
        setCustomerLayoutManager();
        displayAgreementsAdapter=new KPIMerchDisplayAgreementsAdapter(this,item_list);
        rvAgreement.setAdapter(displayAgreementsAdapter);
    }


    private void setCustomerLayoutManager() {
        rvAgreement.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        cvDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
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
        model4.setToFormat(DateTimeModel.DD_MMM_YYYY);
//        tvDate.setText(date);
        String dateText = DateTimeUtils.parseTwoDateFormats(model4);
        tvDate.setText(dateText);
        captureDate = DateTimeUtils.parseTwoDateFormats(model4);
//        flag=1;
        displayAgreementsAdapter.updateList(filterDate(captureDate));
    }

    public ArrayList<DisplayAgreementArrayList> filterDate(String dateCapture) {
        ArrayList<DisplayAgreementArrayList> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            DisplayAgreementArrayList model = item_list.get(i);
            if (model.getCreatedDate().contains(dateCapture)) {
                list.add(model);
            }

        }
        tvCount.setText(String.valueOf(list.size()));

        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        }else {
            tvNoData.setVisibility(View.GONE);

        }


        return list;
    }
    private void getDisplayAgreement() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetDisplayAgreementPHP)
                    .setKeys(Constants.GetDisplayAgreementRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
                    .setTag(GetDisplayAgreementTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        }
    }
    private void getActiveDisplayAgreement() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetActiveDisplayAgreementPHP)
                    .setKeys(Constants.GetActiveDisplayAgreementRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
                    .setTag(GetActiveDisplayAgreementTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        }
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
            case GetDisplayAgreementTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetDisplayAgreementDetailJson, Constants.JSON_ARRAY_RESULT);
                    item_list.clear();
                    for (int i = 0; i < res.length; i++) {
                        DisplayAgreementArrayList list = new DisplayAgreementArrayList();
                        list.setAgreementId(res[i][0]);
                        list.setAgreementNumber(res[i][1]);
                        list.setAgreement_type(res[i][2]);
                        list.setDate(res[i][3]);
                        list.setEnddate(res[i][4]);
                       list.setStatus(res[i][5]);
                       list.setCreatedDate(res[i][6]);
                        item_list.add(list);
                    }
                    if (item_list.size() == 0) {
                        tvNoData.setVisibility(View.VISIBLE);
                    }

//                    ArrayList<DisplayAgreementArrayList> todayData = filterDate(tvDate.getText().toString());
//
//                    displayAgreementsAdapter.updateList(todayData);
                    tvCount.setText(String.valueOf(item_list.size()));
                    displayAgreementsAdapter.notifyDataSetChanged();

                }
            }
            break;
            case GetActiveDisplayAgreementTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetActiveDisplayAgreementDetailJson, Constants.JSON_ARRAY_RESULT);
                    item_list.clear();
                    for (int i = 0; i < res.length; i++) {
                        DisplayAgreementArrayList list = new DisplayAgreementArrayList();
                        list.setAgreementId(res[i][0]);
                        list.setAgreementNumber(res[i][1]);
                        list.setAgreement_type(res[i][2]);
                        list.setDate(res[i][3]);
                        list.setEnddate(res[i][4]);
                        list.setStatus(res[i][5]);
                        list.setCreatedDate(res[i][6]);
                        item_list.add(list);
                    }
                    if (item_list.size() == 0) {
                        tvNoData.setVisibility(View.VISIBLE);
                    }

//                    ArrayList<DisplayAgreementArrayList> todayData = filterDate(tvDate.getText().toString());
//
//                    displayAgreementsAdapter.updateList(todayData);
                    tvCount.setText(String.valueOf(item_list.size()));
                    displayAgreementsAdapter.notifyDataSetChanged();

                }
            }
            break;

        }


    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}