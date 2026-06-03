package com.product.sfa.startdayenddayprocess;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class RouteDetailsActivity extends AppCompatActivity {
    View inventView;
    RelativeLayout rlBack;
    TextView tvTitle,tvRouteCode,tvRouteName,tvRouteType,tvStartDayTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_route_details);
        Cast();
        initValuesToViews();
        listners();
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.Route_Details));
        tvRouteCode.setText(LoginSharedPref.getRouteCode());
        tvRouteName.setText(LoginSharedPref.getRouteName());
        if(LoginSharedPref.getRouteType().equals("SL")){
            tvRouteType.setText(getResources().getString(R.string.Sales));
        }else if(LoginSharedPref.getRouteType().equals("MER")){
            tvRouteType.setText(getResources().getString(R.string.Merchandising));
        }else if(LoginSharedPref.getRouteType().equals("AR")){
            tvRouteType.setText(getResources().getString(R.string.AR));
        }else if(LoginSharedPref.getRouteType().equals("OA")){
            tvRouteType.setText(getResources().getString(R.string.order_ar));
        }else if(LoginSharedPref.getRouteType().equals("OR")){
            tvRouteType.setText(getResources().getString(R.string.Order));
        }else if(LoginSharedPref.getRouteType().equals("OD")){
            tvRouteType.setText(getResources().getString(R.string.Order_Delivery));
        }else if(LoginSharedPref.getRouteType().equals("DL")){
            tvRouteType.setText(getResources().getString(R.string.Delivery));
        }

        SimpleDateFormat fromFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
        SimpleDateFormat hhmmampmFormat = new SimpleDateFormat("HH:mm", Locale.US);
        try {
            Date oneWayTripDate = fromFormat.parse(StartEndDayProcessSharedPref.getStartTime());                 // parse input
            String startTime = hhmmampmFormat.format(oneWayTripDate);

            SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yy", Locale.US);
            String startDate = dateFormat.format(oneWayTripDate);

            tvStartDayTime.setText(startDate + " | " + startTime);
        }catch (Exception e) {
            tvStartDayTime.setText(" ..");
            Loggable.d("route", "TimeConvert Expc:: " + e + "  " + e.getLocalizedMessage());
        }
    }

    private void Cast() {
        inventView = findViewById(R.id.appbar);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        rlBack = inventView.findViewById(R.id.rl_back);
        tvRouteCode = findViewById(R.id.tv_route_code);
        tvRouteName = findViewById(R.id.tv_route_Name);
        tvRouteType = findViewById(R.id.tv_route_type);
        tvStartDayTime = findViewById(R.id.tv_start_day_time);
    }
    private void listners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }
}