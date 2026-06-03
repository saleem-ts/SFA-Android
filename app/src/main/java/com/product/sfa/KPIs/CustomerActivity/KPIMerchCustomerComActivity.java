package com.product.sfa.KPIs.CustomerActivity;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.DatePicker;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchOpenCustomerActivityTag;

public class KPIMerchCustomerComActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        DatePickerDialog.OnDateSetListener{
    private TextView tvActivityTitle,tvDate,tvCount,tvNodata;
    RecyclerView rv_Inventory;
    KPIMerchCustomerComAdapter item_Adapter;
    private ArrayList<CustomerActivityArrayList> item_list = new ArrayList<>();
    RelativeLayout rl_Back;
    LanguageManager languageManager;
    CardView cvDate;
    String captureDate,customer_id;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpimerch_customer_com);
        cast();
        getintentvalue();
        initView();
        initRecyclerView();
        listener();
        getOpenCustomerActivity();

//        Calendar calendar = Calendar.getInstance();
//        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
//        String todayDate = dateFormat.format(calendar.getTime());
//        tvDate.setText(todayDate);
    }

    private void getintentvalue() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
//            frompage = getIntent().getStringExtra("frompage");


        } else {
            customer_id = "0";
        }
    }

    private void listener() {
        rl_Back.setOnClickListener(view -> {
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
        model4.setToFormat(DateTimeModel.DDMMMYYYY);
//        tvDate.setText(date);
        String dateText = DateTimeUtils.parseTwoDateFormats(model4);
        tvDate.setText(dateText);
        captureDate = DateTimeUtils.parseTwoDateFormats(model4);
//        flag=1;
        item_Adapter.updateList(filterDate(captureDate));
    }

    public ArrayList<CustomerActivityArrayList> filterDate(String dateCapture) {
        ArrayList<CustomerActivityArrayList> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            CustomerActivityArrayList model = item_list.get(i);
            if (model.getTransDate().contains(dateCapture)) {
                list.add(model);
            }

        }
        tvCount.setText(String.valueOf(list.size()));

        if (list.size() == 0) {
            tvNodata.setVisibility(View.VISIBLE);
        }else {
            tvNodata.setVisibility(View.GONE);

        }
        return list;
    }
    private void cast() {
        View ablView = findViewById(R.id.abl_title);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        rv_Inventory = findViewById(R.id.cus_task);
        cvDate=findViewById(R.id.cv_date);
        tvDate=findViewById(R.id.tv_date);
        tvCount=findViewById(R.id.tv_request_count);
        tvNodata=findViewById(R.id.tv_nodata_task);
        rl_Back = ablView.findViewById(R.id.rl_back);
        languageManager = new LanguageManager(this);
    }
    private void initView() {
        tvActivityTitle.setText(getString(R.string.Cus_activity));
    }
    private void initRecyclerView() {
        LinearLayoutManager linearLayoutManager;
        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                false);
        rv_Inventory.setLayoutManager(linearLayoutManager);
        item_Adapter = new KPIMerchCustomerComAdapter(KPIMerchCustomerComActivity.this, item_list);
        rv_Inventory.setAdapter(item_Adapter);
    }
    private void getOpenCustomerActivity() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetKPIMerchOpenCustomerActivityPHP)
                    .setTag(GetKPIMerchOpenCustomerActivityTag)
                    .setListener(this)
                    .setKeys(Constants.GetKPIMerchOpenCustomerActivityKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetKPIMerchOpenCustomerActivityTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    tvNodata.setVisibility(View.VISIBLE);
                    tvCount.setText("0");
                    item_list.clear();
                    item_Adapter.notifyDataSetChanged();
                } else {
                    tvNodata.setVisibility(View.GONE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetKPIMerchOpenCustomerActivityJson, Constants.JSON_ARRAY_RESULT);

                    item_list.clear();

                    for (int i = 0; i < res.length; i++) {

                        CustomerActivityArrayList model = new CustomerActivityArrayList();
                        model.setCah_Code(res[i][0]);
                        model.setCah_Name(res[i][1]);
                        model.setCah_Description(res[i][2]);
                        model.setCah_StartDate(res[i][3]);
                        model.setCah_EndDate(res[i][4]);
                        model.setCus_Code(res[i][5]);
                        model.setCus_Name(res[i][6]);
                        model.setRot_Code(res[i][7]);
                        model.setRot_Name(res[i][8]);
                        model.setStatus(res[i][9]);
                        model.setTransDate(res[i][10]);
                        model.setCah_id(res[i][11]);
                        model.setDetailCount(res[i][12]);
                        model.setCompletedCount(res[i][13]);
                        item_list.add(model);
                    }

//                    ArrayList<CustomerActivityArrayList> todayData = filterDate(tvDate.getText().toString());
//
//                    item_Adapter.updateList(todayData);
                    item_Adapter.notifyDataSetChanged();
                    tvCount.setText(String.valueOf(item_list.size()));

                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}