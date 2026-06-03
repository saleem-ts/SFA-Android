package com.product.sfa.merchandising.competitoractivities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompetitorActivitiesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CompetitorActivityTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CompetitorsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompetitorActivityModels.CompetitorActivitiesDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Nullable;

public class CompetitorActivitiesListingActivity extends AppCompact implements CompetitorListener,
        CustomAlertDialog.OnAlertButtonClickListeners {


    RelativeLayout rel_addButton,rlBack;
    RecyclerView rv_activityListing;
    ImageView ivBack;
    TextView tvActivityTitle,tvCount;
    RecyclerView.LayoutManager layoutManager;
    CompetitorActivityListAdapter competitorActivityListAdapter;
    private List<CompetitorActivitiesModel> list;
    LinearLayout liDivider;
    Animation fadeInAnimation;



    private String customer_id,transaction_id,fromPage;
    LanguageManager languageManager;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        try {
            CompetitorActivitiesTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            CompetitorsTableAdapter.init(this);
            CompetitorActivityTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_competitor_activity_listing);
            getIntentValues();
            cast();
            initView();
            initRecyclerView();
            action();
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
                rel_addButton.setVisibility(View.GONE);
                liDivider.setVisibility(View.GONE);
            } else if (fromPage.equals("kpi")) {
                tvActivityTitle.setText(getText(R.string.kpi_Competitor_Activities));
                rel_addButton.setVisibility(View.GONE);
                liDivider.setVisibility(View.GONE);
            } else {
                tvActivityTitle.setText(getText(R.string.competitor_activities));
                rel_addButton.setVisibility(View.VISIBLE);
                liDivider.setVisibility(View.VISIBLE);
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


    @Override
    protected void onResume() {
        super.onResume();
        try {
            loadDataRecyclerView();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    private void cast() {
        try {
            View ablView = findViewById(R.id.abl_title);
            ivBack = ablView.findViewById(R.id.iv_back);
            rlBack = ablView.findViewById(R.id.rl_back);
            tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
            rel_addButton = findViewById(R.id.rl_add_activity);
            rv_activityListing = findViewById(R.id.rv_competitor_activity_lisiting);
            tvCount = findViewById(R.id.tv_competitor_list_count);
            liDivider = findViewById(R.id.lin_divider_add);
            list = new ArrayList<>();
            languageManager = new LanguageManager(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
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
            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    finish();
                }
            });
//        tvActivityTitle.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                finish();
//            }
//        });

            rel_addButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    rel_addButton.startAnimation(fadeInAnimation);

                    Intent intent = new Intent(CompetitorActivitiesListingActivity.this, CompetitorActivitiesActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("id", "0");
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    intent.putExtra("isEdit", false);
                    startActivity(intent);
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

    private void loadDataRecyclerView() {
        try {
            list.clear();
            if (fromPage.equals("ahHome") || fromPage.equals("kpi")) {
                ArrayList<CompetitorActivitiesDataModel> data = CompetitorActivitiesTableAdapter.getAllActivityDataForAhHome();
                for (int i = 0; i < data.size(); i++) {
                    CompetitorActivitiesModel list1 = new CompetitorActivitiesModel();
                    list1.setId(data.get(i).getId());
                    list1.setTransactionID(data.get(i).getTransactionID());
                    if (languageManager.getLang().equals("en")) {
                        list1.setCompetitorName(CompetitorsTableAdapter.getSingleCompName(data.get(i).getCom_ID()));
                        list1.setActivity(CompetitorActivityTableAdapter.getSingleActivityName(data.get(i).getAct_ID()));
                        list1.setCusName(CustomerTableAdapter.getSingleCustomerName(data.get(i).getCusID()));
                    } else {
                        list1.setCompetitorName(CompetitorsTableAdapter.getSingleCompNameArabic(data.get(i).getCom_ID()));
                        list1.setActivity(CompetitorActivityTableAdapter.getSingleActivityNameArabic(data.get(i).getAct_ID()));
                        list1.setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(data.get(i).getCusID()));

                    }
                    list1.setCusCode(CustomerTableAdapter.getSingleCustomerCode(data.get(i).getCusID()));
                    list1.setDate(data.get(i).getDate());
                    list1.setTime(data.get(i).getDate());
//                list1.setActivity(data.get(i).getAct_name());
//                list1.setCompetitorName(data.get(i).getCom_Name());
//
//                list1.setCompetitorNameArabic(data.get(i).getComp_name_arabic());
//                list1.setActivityArabic(data.get(i).getAct_name_arabic());


                    list.add(list1);
                }
                tvCount.setText(String.valueOf(list.size()));
                competitorActivityListAdapter.notifyDataSetChanged();
            } else {
                ArrayList<CompetitorActivitiesDataModel> data = CompetitorActivitiesTableAdapter.getAllActivityData(transaction_id);
                for (int i = 0; i < data.size(); i++) {
                    CompetitorActivitiesModel list1 = new CompetitorActivitiesModel();
                    list1.setId(data.get(i).getId());
                    list1.setTransactionID(data.get(i).getTransactionID());
                    if (languageManager.getLang().equals("en")) {
                        list1.setCompetitorName(CompetitorsTableAdapter.getSingleCompName(data.get(i).getCom_ID()));
                        list1.setActivity(CompetitorActivityTableAdapter.getSingleActivityName(data.get(i).getAct_ID()));
                    } else {
                        list1.setCompetitorName(CompetitorsTableAdapter.getSingleCompNameArabic(data.get(i).getCom_ID()));
                        list1.setActivity(CompetitorActivityTableAdapter.getSingleActivityNameArabic(data.get(i).getAct_ID()));

                    }
//                list1.setActivity(data.get(i).getAct_name());
//                list1.setCompetitorName(data.get(i).getCom_Name());
//
//                list1.setCompetitorNameArabic(data.get(i).getComp_name_arabic());
//                list1.setActivityArabic(data.get(i).getAct_name_arabic());


                    list.add(list1);
                }
                tvCount.setText(String.valueOf(list.size()));
                competitorActivityListAdapter.notifyDataSetChanged();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void initRecyclerView() {
        try {
            setLayoutManager();
            competitorActivityListAdapter = new CompetitorActivityListAdapter(list, this, fromPage);
            rv_activityListing.setAdapter(competitorActivityListAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void setLayoutManager() {
        layoutManager = new LinearLayoutManager(this, RecyclerView.VERTICAL, false);
        rv_activityListing.setLayoutManager(layoutManager);
    }


    @Override
    public void delete(int pos) {
        try {
            new CustomAlertDialog.Builder()
                    .with(this)
                    .setTitle(getString(R.string.alert))
                    .setDescription(getString(R.string.do_u_want_to_delete))
                    .setPositiveButtonText(getString(R.string.yes))
                    .setNegativeButtonText(getString(R.string.no))
                    .isCancelable(true)
                    .setListener(this)
                    .setTag("delete")
                    .setSupplementValues(pos)
                    .show();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("delete")) {
                int pos = (int) supplementaryValues;
                CompetitorActivitiesTableAdapter.deleteOneRecord(String.valueOf(list.get(pos).getId()), list.get(pos).getTransactionID());
                loadDataRecyclerView();
                Toast.makeText(this, getString(R.string.Delete_successfully_done), Toast.LENGTH_SHORT).show();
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
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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
