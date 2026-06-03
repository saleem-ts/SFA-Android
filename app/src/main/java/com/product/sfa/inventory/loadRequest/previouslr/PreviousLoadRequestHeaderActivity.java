package com.product.sfa.inventory.loadRequest.previouslr;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.loadRequestDetailNew.NewLoadRequestDetailActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.model.PreviousLoadRequestDataModel;
import com.product.sfa.utils.sqlite.adapter.master.PreviousLoadRequestTableAdapter;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.recentorders.RecentOrderListener;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class PreviousLoadRequestHeaderActivity extends AppCompact implements RecentOrderListener ,CustomAlertDialog.OnAlertButtonClickListeners{
    View albView;
    ImageView ivBack,ivmenu,ivcalender;
    TextView tvActivityTitle,tvNoData;
    RecyclerView rvItems;
    RelativeLayout rlTitle,rlBack;
    String  isPage;
    private PreviousLoadRequestAdapter previousLoadRequestAdapter;
    private ArrayList<PreviousLoadRequestDataModel> recent_list = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        PreviousLoadRequestTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recent_orders_home);
        getIntentValues();
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        getRecentData();
        listeners();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("isPage")) {
            isPage = getIntent().getStringExtra("isPage");
        }else{
            throw new RuntimeException("No customerID has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        isPage = savedInstanceState.getString("isPage");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("isPage", isPage);
    }

    private void getRecentData() {
        try{
        recent_list.addAll(PreviousLoadRequestTableAdapter.getAllPreviousHeaderData());
        previousLoadRequestAdapter.notifyDataSetChanged();

        if(recent_list.size()>0){
            tvNoData.setVisibility(View.GONE);
        }
        else {
            tvNoData.setVisibility(View.VISIBLE);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }

    private void initCustomerRecyclerView() {
        try{
        rvItems = findViewById(R.id.rv_recent_orders_home);
        rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        previousLoadRequestAdapter = new PreviousLoadRequestAdapter(this, recent_list, isPage);
        rvItems.setAdapter(previousLoadRequestAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.select_pre_load_Req));
    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_title_recent_orders_home);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
            ivmenu = albView.findViewById(R.id.iv_menu);
            ivcalender = albView.findViewById(R.id.iv_calender);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlTitle = albView.findViewById(R.id.rl_title);
        tvNoData = findViewById(R.id.tv_nodata_orders_home);
            ivcalender.setVisibility(View.GONE);
            ivmenu.setVisibility(View.GONE);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void intentPage(int pos) {
        Intent intent = new Intent(PreviousLoadRequestHeaderActivity.this, NewLoadRequestDetailActivity.class);
        intent.putExtra("lrdId", recent_list.get(pos).getLrdId());
        intent.putExtra("lrdLrhId", recent_list.get(pos).getLrdLrhId());
        intent.putExtra("pkey", String.valueOf(recent_list.get(pos).getpKey()));
        intent.putExtra("isPage","recent");
        intent.putExtra("id","recent");
        intent.putExtra("type",recent_list.get(pos).getType());
        intent.putExtra("HeaderId", "");

        startActivity(intent);
        finish();
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}
