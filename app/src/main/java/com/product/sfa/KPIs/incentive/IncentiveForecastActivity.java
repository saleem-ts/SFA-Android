package com.product.sfa.KPIs.incentive;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;
import com.product.sfa.KPIs.ExpiryNotification.NotificationArrayList;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.JsonArrayRequestWithBody;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

import static com.product.sfa.utils.MyApplication.URLAPI;

public class IncentiveForecastActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {


    TextView tv_Route_val,tv_selected_month,tv_lastSynced,tv_date_time,tv_rt_wrkingDays_val,tv_totSales_val,tv_IncentiveElgAmt_val,tv_worked_days_val,tv_incentive_cut_off_val,tv_Exp_sale_val,tv_total_salesday_val;
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rlBack;
    TextView tvAppBarTitle;
    LanguageManager languageManager;
    IncentiveForecastAdapter incentiveLastMonthAdapter;
    ProgressBar progressBar;

    private ArrayList<IncentiveArrayList> arList = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_incentive_forecast);
        cast();
        initValuesToViews();
        initItemsRecylerView();
        lisners();
    }
    private void lisners() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });}
    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        rlBack = inventView.findViewById(R.id.rl_back);

        tv_rt_wrkingDays_val = findViewById(R.id.tv_rt_wrkingDays_val);
        tv_date_time = findViewById(R.id.tv_date_time);
        tv_Route_val = findViewById(R.id.tv_Route_val);
        tv_selected_month = findViewById(R.id.tv_selected_month);
        tv_lastSynced = findViewById(R.id.tv_lastSynced);

        tv_worked_days_val = findViewById(R.id.tv_worked_days_val);
        tv_incentive_cut_off_val = findViewById(R.id.tv_incentive_cut_off_val);

        tv_Exp_sale_val = findViewById(R.id.tv_Exp_sale_val);
        tv_total_salesday_val = findViewById(R.id.tv_total_salesday_val);

        tv_totSales_val = findViewById(R.id.tv_totSales_val);
        tv_IncentiveElgAmt_val = findViewById(R.id.tv_IncentiveElgAmt_val);



        progressBar = new ProgressBar(this);

        languageManager = new LanguageManager(this);

    }

    private void initValuesToViews() {
        tvAppBarTitle.setText("Forecasted Incentive");
        SimpleDateFormat sdf = new SimpleDateFormat("MMMM yyyy", Locale.ENGLISH);
        String formattedDate = sdf.format(new Date()).toUpperCase();
        tv_selected_month.setText(formattedDate);

        tv_Route_val.setText(LoginSharedPref.getRouteCode());
    }

    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_Items);
        setCustomerLayoutManager();
        incentiveLastMonthAdapter = new IncentiveForecastAdapter(this, arList);
        rvItems.setAdapter(incentiveLastMonthAdapter);
    }

    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        Forecast_Incentive();
    }

    @TargetApi(Build.VERSION_CODES.O)
    private void Forecast_Incentive() {
        progressBar.setCancelable(false);
        progressBar.show();

        String routeCode = LoginSharedPref.getRouteCode();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

// Current month
        YearMonth currentYearMonth = YearMonth.now();
        LocalDate startOfCurrentMonth = currentYearMonth.atDay(1);
        Log.d("startOfCurrentMonth", String.valueOf(startOfCurrentMonth));
        LocalDate endOfCurrentMonth = currentYearMonth.atEndOfMonth();
        Log.d("endOfCurrentMonth", String.valueOf(endOfCurrentMonth));

        JSONObject jsonBody = new JSONObject();
        try {
            jsonBody.put("rot_Code", routeCode);
            jsonBody.put("fromDate", startOfCurrentMonth);
            jsonBody.put("toDate", endOfCurrentMonth);
//
//            jsonBody.put("rot_Code", "TFDB01");
//            jsonBody.put("fromDate", "2024-04-01");
//            jsonBody.put("toDate", "2025-04-30");

        } catch (JSONException e) {
            e.printStackTrace();
        }

        String url = URLAPI + ConstantsNew.KPIForecastedIncentivePHP;
        Log.d("URL", url);
        Log.d("JSON", jsonBody.toString());
        JsonArrayRequestWithBody request = new JsonArrayRequestWithBody(
                Request.Method.POST,
                url,
                jsonBody.toString(), // pass body as string
                response -> {
                    progressBar.dismiss();
                    Log.d("API_RESPONSE", response.toString());

                    try {
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject item = response.getJSONObject(i);
                            // Parse your data here
                            String month = item.getString("MonthYear");
                            tv_Route_val.setText( item.getString("rot_Code"));
                            tv_worked_days_val.setText( item.getString("WorkedDays"));
                            tv_incentive_cut_off_val.setText( item.getString("IncetiveCutOff"));
                            tv_totSales_val.setText( item.getString("TotalSales"));
                            tv_total_salesday_val.setText( item.getString("TotalSalesPerDay"));
                            tv_Exp_sale_val.setText( item.getString("ExpSalesbyMonthEnd"));
                            tv_Exp_sale_val.setText( item.getString("ExpSalesbyMonthEnd"));
                            tv_IncentiveElgAmt_val.setText( item.getString("IncEligibleAmt"));
                            // tv_rt_wrkingDays_val.setText( Integer.parseInt(item.getString("rmd_WorkingDays")));
                            tv_rt_wrkingDays_val.setText(String.valueOf((int) Double.parseDouble(item.getString("rmd_WorkingDays"))));

                            String inputDate = item.getString("LastSync");
                            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());

                            // Desired output format
                            SimpleDateFormat outputFormat = new SimpleDateFormat("d MMM yyyy | HH:mm", Locale.ENGLISH);

                            Date date = inputFormat.parse(inputDate); // Parse the input string
                            String formattedDate = outputFormat.format(date);


                            // tv_date_time.setText(item.getString("LastSync"));
                            tv_date_time.setText(formattedDate);
                            JSONArray slabsArray = item.getJSONArray("Slabs");
                            arList.clear();
                            // Loop through slabs and add to slabList
                            for (int j = 0; j < slabsArray.length(); j++) {
                                JSONObject slabItem = slabsArray.getJSONObject(j);

                                IncentiveArrayList slab = new IncentiveArrayList();
                                slab.setSlabLevel(slabItem.getString("SlabLevel"));
                                slab.setLevelWiseSales(slabItem.getString("LevelWiseSales"));
                                slab.setLevelWiseSalesPerc(slabItem.getString("LevelWiseSalesPerc"));
                                slab.setLevelWiseIncentiveEligibleAmount(slabItem.getString("LevelWiseIncentiveEligibleAmount"));
                                slab.setIncentivePercentage(slabItem.getString("IncentivePercentage"));
                                slab.setFinalIncentive(slabItem.getString("FinalIncentive"));

                                arList.add(slab);

//                                Log.d("SlabLevel", slabItem.getString("SlabLevel"));
                            }
                            incentiveLastMonthAdapter.notifyDataSetChanged();
                        }
                    } catch (JSONException | ParseException e) {
                        e.printStackTrace();
                    }
                },
                error -> {
                    progressBar.dismiss();
                    Log.e("API_ERROR", "Error: " + error.getMessage());
                }
        ) {
            @Override
            public java.util.Map<String, String> getHeaders() {
                Map<String, String> headers = new java.util.HashMap<>();
                headers.put("Content-Type", "application/json");
                headers.put("datakey", getString(R.string.datakey));
                return headers;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}