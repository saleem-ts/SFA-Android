package com.product.sfa.KPIs.MerchandisingDashBoard.MerchandisingDisputeNote;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchDisputeCompletedTag;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchDisputeTag;

public class MerchandisingDisputeNoteActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners,
        DatePickerDialog.OnDateSetListener{
    private RecyclerView rvOpenRequest;
    ImageView ivBack,ivMenu;
    TextView tvActivityTitle, tvArCount, tvArAmount,tvNoData,tvDate,tvCount;
    RelativeLayout rl_title, rlBack;
    View albView;
    ProgressBar progressBar;
    Animation fadeInAnimation;
    String page;
    String udp_id,captureDate;
    CardView cvDate;
    private MerchandisingDisputeNoteAdapter disputeRequestAdapter;
    private ArrayList<DisputeDataModel> requestList = new ArrayList<>();

    private Spinner spCategories;
    ArrayList<SpinnerDataModel> spinnerList;
    SpinnerAdapter SpinnerAdapter;
    String spinnerValue,customer_id;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_merchandising_dispute_note);
        cast();
        getIntentValues();
        initValuesToViews();
        initItemsRecyclerView();
        listners();
        setSpinnerData();

//        Calendar calendar = Calendar.getInstance();
//        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy", Locale.getDefault());
//        String todayDate = dateFormat.format(calendar.getTime());
//        tvDate.setText(todayDate);

    }

    private void getIntentValues() {

        if (getIntent().hasExtra("page")) {
            page = getIntent().getStringExtra("page");
            customer_id = getIntent().getStringExtra("customer_id");

        }

    }

    @Override
    protected void onResume() {
        super.onResume();
        if(page.equals("requested")) {
            getDisputeRequestedData();
        }
        else{
            getDisputecompletedData();
        }
    }
    private void setSpinnerData() {
        String[] sections = {getResources().getString(R.string.All), "Requested", getResources().getString(R.string.app)};
        spinnerList.clear();
        for (int i = 0; i < sections.length; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerList.add(model);
        }
        SpinnerAdapter = new SpinnerAdapter(MerchandisingDisputeNoteActivity.this, spinnerList);
        spCategories.setAdapter(SpinnerAdapter);
        if (page.equals("requested"))  {
            spCategories.setAdapter(SpinnerAdapter);
            spCategories.setSelection(1);


        } else if(page.equals("approved")){
            spCategories.setAdapter(SpinnerAdapter);
            spCategories.setSelection(2);

        }
        else {
            spCategories.setSelection(0);
            spCategories.setAdapter(SpinnerAdapter);
        }

    }

    private void getDisputeRequestedData() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetKPIMerchDisputePHP)
                    .setTag(GetKPIMerchDisputeTag)
                    .setListener(this)
                    .setKeys(Constants.GetKPIMerchDisputeRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
    private void getDisputecompletedData() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetKPIMerchDisputeCompletedPHP)
                    .setTag(GetKPIMerchDisputeCompletedTag)
                    .setListener(this)
                    .setKeys(Constants.GetKPIMerchDisputeCompletedRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    private void initValuesToViews() {
        if ("requested".equals(page)) {
            tvActivityTitle.setText(R.string.dispute_request);
        } else if ("approved".equals(page)) {
            tvActivityTitle.setText(R.string.Approved_dispute_requests);

        }
    }

    private void cast() {
        albView = findViewById(R.id.abl_DisputeRequest);
        ivBack = albView.findViewById(R.id.iv_back);
        ivMenu = albView.findViewById(R.id.iv_menu);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
        tvArAmount = findViewById(R.id.tv_collected_total_ar_collection_home);
        progressBar = new ProgressBar(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        spCategories=findViewById(R.id.sp_categories);
        cvDate=findViewById(R.id.cv_date);
        tvDate=findViewById(R.id.tv_date);
        tvCount=findViewById(R.id.tv_ar_collection_count_ar_collection_home);
        spinnerList = new ArrayList<>();
        tvNoData=findViewById(R.id.tv_nodata_return_retuest);

    }
    private void initItemsRecyclerView() {
        rvOpenRequest = findViewById(R.id.rv_add_open_request_home);
        setCustomerLayoutManager();
        disputeRequestAdapter = new MerchandisingDisputeNoteAdapter(this, requestList);
        rvOpenRequest.setAdapter(disputeRequestAdapter);
    }

    private void setCustomerLayoutManager() {
        rvOpenRequest.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void listners() {

        rlBack.setOnClickListener(view -> {
            finish();
        });
        spCategories.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                spinnerValue = spinnerList.get(position).getName();
                if (spinnerValue.equals("All")) {
                    disputeRequestAdapter.updateList(requestList);
                    tvArCount.setText(String.valueOf(requestList.size()));

                }
                else {

                    disputeRequestAdapter.updateList(spinner(position));


                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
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
        disputeRequestAdapter.updateList(filterDate(captureDate));
    }

    public ArrayList<DisputeDataModel> filterDate(String dateCapture) {
        ArrayList<DisputeDataModel> list = new ArrayList<>();
        for (int i = 0; i < requestList.size(); i++) {
            DisputeDataModel model = requestList.get(i);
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

    private ArrayList<DisputeDataModel> spinner(int position) {
        ArrayList<DisputeDataModel> spinnerList = new ArrayList<>();
        if (position == 1) {
            for (int i = 0; i < requestList.size(); i++) {
                if ( requestList.get(i).getStatus().equalsIgnoreCase("Pending")) {
                    spinnerList.add(requestList.get(i));
                }
            }
            tvArCount.setText(String.valueOf(spinnerList.size()));
            return spinnerList;
        }
        else if (position == 2) {
            for (int i = 0; i < requestList.size(); i++) {
                if (requestList.get(i).getStatus() != null && requestList.get(i).getStatus().equalsIgnoreCase("Approved")) {
                    spinnerList.add(requestList.get(i));
                }
            }
            tvArCount.setText(String.valueOf(spinnerList.size()));
            return spinnerList;
        }
        else {
            tvArCount.setText(String.valueOf(requestList.size()));
            return requestList;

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
            case GetKPIMerchDisputeTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    requestList.clear();
                    tvCount.setText("0");
                    tvNoData.setVisibility(View.VISIBLE);
                    disputeRequestAdapter.notifyDataSetChanged();
                }
                else {
                    tvCount.setVisibility(View.VISIBLE);
                    tvNoData.setVisibility(View.GONE);
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetKPIMerchDisputeJson, Constants.JSON_ARRAY_RESULT);
                    requestList.clear();

                    for (int i = 0; i < res.length; i++) {
                        DisputeDataModel model = new DisputeDataModel();
                        model.setTranscId(res[i][0]);
                        model.setAmount(res[i][1]);
                        model.setCreatedDate(res[i][2]);
                        model.setStatus(res[i][3]);
                        model.setOtherInfo(res[i][4]);
                        model.setRemarks(res[i][5]);
                        model.setImage(res[i][6]);
                        model.setDisputeTye(res[i][7]);
                        model.setCusId(res[i][8]);
                        model.setDrh_ID(res[i][9]);
                        requestList.add(model);
                    }

//                    if (page.equals("requested"))  {
//                        disputeRequestAdapter.updateList(spinner(1));
//
//
//                    } else if(page.equals("approved")){
//                        disputeRequestAdapter.updateList(spinner(2));
//                    }
//                    else {
//                        disputeRequestAdapter.updateList(spinner(0));
//                    }
//                    ArrayList<DisputeDataModel> todayData = filterDate(tvDate.getText().toString());
//
//                    disputeRequestAdapter.updateList(todayData);
                    disputeRequestAdapter.notifyDataSetChanged();
                    tvArCount.setText(String.valueOf(requestList.size()));

                }
            }
            break;

            case GetKPIMerchDisputeCompletedTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    requestList.clear();
                    tvCount.setText("0");
                    tvNoData.setVisibility(View.VISIBLE);

                    disputeRequestAdapter.notifyDataSetChanged();
                }
                else {
                    tvCount.setVisibility(View.VISIBLE);
                    tvNoData.setVisibility(View.GONE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetKPIMerchDisputeCompletedJson, Constants.JSON_ARRAY_RESULT);
                    requestList.clear();

                    for (int i = 0; i < res.length; i++) {
                        DisputeDataModel model = new DisputeDataModel();
                        model.setTranscId(res[i][0]);
                        model.setAmount(res[i][1]);
                        model.setCreatedDate(res[i][2]);
                        model.setStatus(res[i][3]);
                        model.setOtherInfo(res[i][4]);
                        model.setRemarks(res[i][5]);
                        model.setImage(res[i][6]);
                        model.setDisputeTye(res[i][7]);
                        model.setCusId(res[i][8]);
                        model.setDrh_ID(res[i][9]);
                        requestList.add(model);
                    }
                    disputeRequestAdapter.notifyDataSetChanged();
                    tvArCount.setText(String.valueOf(requestList.size()));
//                    ArrayList<DisputeDataModel> todayData = filterDate(tvDate.getText().toString());
//
//                    disputeRequestAdapter.updateList(todayData);

                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}