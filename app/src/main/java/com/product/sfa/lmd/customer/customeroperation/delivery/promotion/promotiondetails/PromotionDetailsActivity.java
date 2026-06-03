package com.product.sfa.lmd.customer.customeroperation.delivery.promotion.promotiondetails;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.lmd.customer.customeroperation.delivery.promotion.promotiondetails.assignmentgroup.AssignmentGroupActivity;
import com.product.sfa.lmd.customer.customeroperation.delivery.promotion.promotiondetails.qualificationgroup.QualificationGroupActivity;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.PromoAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.model.PromoRangeDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PromotionDetailsActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners{

    private ArrayList<PromoRangeDataModel> rangeList = new ArrayList<>();
    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    private ArrayList<PromoRangeDataModel> PromoRangeList = new ArrayList<>();
    private RecyclerView rvRangeList;
    private CardView cvAssignDetail;
    RelativeLayout rl_title,rlQualificationDetails,rlAssignmentDetails,rlBack;
    TextView tvNoData,tvActivityTitle,tvPromotionDecr,tvPromotionId,tvStartDate,tvEndDate,tvQual,tvAssign,tvMin,tvMax,tvValue;
    ImageView ivBack;
    View albView;
    String prm_id,prm_desc,prm_start_date,prm_end_date,prm_prt_id,prm_arabic_name,prm_number;
    private PromotionRangeAdapter promotionRangeAdapter;
    Animation fadeInAnimation;

    String[] minQuaQty = {"1","11","21","31"};
    String[] maxQuaQty = {"10","20","30","50"};
    String[] assignedQty = {"3","5","7","10"};
    Button customer_promotion;
    LanguageManager languageManager;
    String promoQual = "";
    String promoAssign = "";
    String promoEligibility = "Q";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        PromotionTableAdapter.init(this);
        PromoRangeTableAdapter.init(this);
        PromoAssignmentTableAdapter.init(this);
        PromoQualificationTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_promotion_details);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getcustomerdata();
            listeners();
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onBackPressed() {
        finish();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("prm_id")) {
            prm_id = getIntent().getStringExtra("prm_id");
            prm_number= getIntent().getStringExtra("prm_number");
            prm_desc = getIntent().getStringExtra("prm_desc");
            prm_start_date = getIntent().getStringExtra("prm_start_date");
            prm_end_date = getIntent().getStringExtra("prm_end_date");
            prm_prt_id = getIntent().getStringExtra("prm_prt_id");
            prm_arabic_name = getIntent().getStringExtra("prm_arabic_name");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        prm_id = savedInstanceState.getString("prm_id");
        prm_number = savedInstanceState.getString("prm_number");
        prm_desc = savedInstanceState.getString("prm_desc");
        prm_start_date = savedInstanceState.getString("prm_start_date");
        prm_end_date = savedInstanceState.getString("prm_end_date");
        prm_prt_id = savedInstanceState.getString("prm_prt_id");
        prm_arabic_name = savedInstanceState.getString("prm_arabic_name");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("prm_id", prm_id);
        outState.putString("prm_number", prm_number);
        outState.putString("prm_desc", prm_desc);
        outState.putString("prm_start_date", prm_start_date);
        outState.putString("prm_end_date", prm_end_date);
        outState.putString("prm_prt_id", prm_prt_id);
        outState.putString("prm_arabic_name", prm_arabic_name);

    }
    private void getcustomerdata() {
        try {

            clearData();
            tvPromotionId.setText(prm_number);
            if (languageManager.getLang().equals("en")) {
                tvPromotionDecr.setText(prm_desc);
            } else {
                tvPromotionDecr.setText(prm_arabic_name);
            }
            tvStartDate.setText(prm_start_date);
            tvEndDate.setText(prm_end_date);
            if (prm_prt_id.equals("1")) {
                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                customer_promotion.setBackgroundResource(R.drawable.fg);
            }
            if (prm_prt_id.equals("2")) {
                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                customer_promotion.setBackgroundResource(R.drawable.pl);
            }
            if (prm_prt_id.equals("3")) {
                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                customer_promotion.setBackgroundResource(R.drawable.al);
            }
            if (prm_prt_id.equals("4")) {
                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                customer_promotion.setBackgroundResource(R.drawable.pl1);
            }
            if (prm_prt_id.equals("5")) {
                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                customer_promotion.setBackgroundResource(R.drawable.al1);
            }
            if (prm_prt_id.equals("6")) {
                //holder.customer_alphabet.setBackgroundColor(
                // cContext.getResources().getColor(R.color.green_one));
                customer_promotion.setBackgroundResource(R.drawable.plq);
            }
            if (prm_prt_id.equals("7")) {
                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                customer_promotion.setBackgroundResource(R.drawable.alq);
            }
            int Type = PromotionTableAdapter.GetType(prm_id);
            if (Type != 1) {
                cvAssignDetail.setVisibility(View.GONE);
            } else {
                cvAssignDetail.setVisibility(View.VISIBLE);
            }
            pomotionList.clear();
            pomotionList.addAll(PromotionTableAdapter.GetPromotionDetails(prm_id));
            promoQual = "";
            promoAssign = "";
            promoEligibility = "Q";
            for (int i = 0; i < pomotionList.size(); i++) {
                promoEligibility = pomotionList.get(i).getPrm_Eligibility();
                promoQual = pomotionList.get(i).getPromoQualID();
                promoAssign = pomotionList.get(i).getPromoAssignID();
                tvQual.setText(PromoQualificationTableAdapter.getNumber(pomotionList.get(i).getPromoQualID()));
                tvAssign.setText(PromoAssignmentTableAdapter.getNumber(pomotionList.get(i).getPromoAssignID()));
            }
            PromoRangeList.clear();
            PromoRangeList.addAll(PromoRangeTableAdapter.GetRangeValue(prm_id));
            ArrayList<PromoRangeDataModel> PromoRangeArray = new ArrayList<>();
            for (int j = 0; j < PromoRangeList.size(); j++) {
                PromoRangeDataModel model = new PromoRangeDataModel();
                model.setPrr_MinValue(PromoRangeList.get(j).getPrr_MinValue());
                model.setPrr_MaxValue(PromoRangeList.get(j).getPrr_MaxValue());
                model.setPrr_Value(PromoRangeList.get(j).getPrr_Value());
                rangeList.add(model);

            }

            if (prm_prt_id.equals("1") && promoEligibility.equals("Q")) {
                tvMin.setText(getResources().getString(R.string.Min_Qua__Qty));
                tvMax.setText(getResources().getString(R.string.Max_Qua__Qty));
                tvValue.setText(getResources().getString(R.string.ass_qty));
            } else {
                tvMin.setText(getResources().getString(R.string.Min_Qua__Value));
                tvMax.setText(getResources().getString(R.string.Max_Qua__Value));
                tvValue.setText(getResources().getString(R.string.ass_Value));
            }

            promotionRangeAdapter.notifyDataSetChanged();

            if (rangeList.size() > 0) {
                tvNoData.setVisibility(View.GONE);
            } else {
                tvNoData.setVisibility(View.VISIBLE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }
    private void cast() {
        try {
            albView = findViewById(R.id.abl_title);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            tvNoData = findViewById(R.id.tv_nodata_promotion_details);
            tvPromotionDecr = findViewById(R.id.tv_prm_description_promotion_details);
            tvPromotionId = findViewById(R.id.tv_prm_id_promotion_details);
            tvStartDate = findViewById(R.id.tv_start_date_promotion_details);
            tvEndDate = findViewById(R.id.tv_end_date_promotion_details);
            tvMin = findViewById(R.id.tv_prm_min);
            tvMax = findViewById(R.id.tv_prm_max);
            tvValue = findViewById(R.id.tv_prm_value);
            rvRangeList = findViewById(R.id.rv_range_promotion_details);
            rlQualificationDetails = findViewById(R.id.rl_qualification_promotion_details);
            rlAssignmentDetails = findViewById(R.id.rl_assignment_promotion_details);
            tvQual = findViewById(R.id.tv_prm_id_promotion_list_adapter);
            tvAssign = findViewById(R.id.tv_assignment_id_promotion_list_adapter);
            cvAssignDetail = findViewById(R.id.cv_assignment_group_promotion_details);
            customer_promotion = findViewById(R.id.btn_customer_icon_profile);
            new DismissKeyboard(this, findViewById(R.id.rl_promotion_details));
            languageManager = new LanguageManager(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Promotion_Details));
    }

    private void initCustomerRecyclerView() {
        try {
            rvRangeList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            promotionRangeAdapter = new PromotionRangeAdapter(this, rangeList);
            rvRangeList.setAdapter(promotionRangeAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void clearData() {
        rangeList.clear();
        promotionRangeAdapter.notifyDataSetChanged();
    }


    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            rlQualificationDetails.setOnClickListener(v -> {
                rlQualificationDetails.startAnimation(fadeInAnimation);
                Intent intent = new Intent(PromotionDetailsActivity.this, QualificationGroupActivity.class);
                intent.putExtra("QualID", promoQual);
                startActivity(intent);
            });
            rlAssignmentDetails.setOnClickListener(v -> {
                rlAssignmentDetails.startAnimation(fadeInAnimation);
                Intent intent = new Intent(PromotionDetailsActivity.this, AssignmentGroupActivity.class);
                intent.putExtra("AssignID", promoAssign);
                startActivity(intent);
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}