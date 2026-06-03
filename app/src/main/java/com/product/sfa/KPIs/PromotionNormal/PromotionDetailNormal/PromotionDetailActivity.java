package com.product.sfa.KPIs.PromotionNormal.PromotionDetailNormal;


import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.PromotionNormal.PromotionAssignment.AssignmentActivity;
import com.product.sfa.KPIs.PromotionNormal.PromotionCustomer.CustomerActivity;
import com.product.sfa.KPIs.PromotionNormal.PromotionQualification.QualificationActivity;
import com.product.sfa.R;
import com.product.sfa.promotion.PromotionListDataModel;

import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.PromoRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.model.PromoRangeDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PromotionDetailActivity extends AppCompact {

    private ArrayList<PromoRangeDataModel> rangeList = new ArrayList<>();
    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    private ArrayList<PromoRangeDataModel> PromoRangeList = new ArrayList<>();
    private PromotionDetailAdapter promotionDetailAdapter;

    private RecyclerView rvRangeList;
    private CardView cvAssignDetail;
    RelativeLayout rl_title,rlQualificationDetails,rlAssignmentDetails,rlBack;
    TextView tvNoData,tvActivityTitle,tvPromotionDecr,tvPromotionId,tvStartDate,tvEndDate,tvQual,tvAssign;
    ImageView ivBack;
    View albView;
    String prm_id,prm_desc,prm_Number,prm_start_date,prm_end_date,prm_prt_id,PromoQualID,prm_arabic_name;

    //CustomerDetail
    TextView tvPromtionId,tvPromotionDesc,tvPromotionDate;
    RelativeLayout PromotionList;
    RelativeLayout rlDetails;
    Button customer_promotion;


    String[] minQuaQty = {"1","11","21","31"};
    String[] maxQuaQty = {"10","20","30","50"};
    String[] assignedQty = {"3","5","7","10"};
//    Button customer_promotion;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        PromotionTableAdapter.init(this);
        PromoRangeTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_promotion_detail);
        getIntentValues();
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        getcustomerdata();
        listeners();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("prm_id")) {
            prm_id = getIntent().getStringExtra("prm_id");
            prm_desc = getIntent().getStringExtra("prm_desc");
            prm_Number = getIntent().getStringExtra("prm_Number");
//            prm_start_date = getIntent().getStringExtra("prm_start_date");
//            prm_end_date = getIntent().getStringExtra("prm_end_date");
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
        prm_desc = savedInstanceState.getString("prm_desc");
        prm_Number = savedInstanceState.getString("prm_Number");
//        prm_start_date = savedInstanceState.getString("prm_start_date");
//        prm_end_date = savedInstanceState.getString("prm_end_date");
        prm_prt_id = savedInstanceState.getString("prm_prt_id");
        prm_arabic_name = savedInstanceState.getString("prm_arabic_name");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("prm_id", prm_id);
        outState.putString("prm_desc", prm_desc);
        outState.putString("prm_Number", prm_Number);
//        outState.putString("prm_start_date", prm_start_date);
//        outState.putString("prm_end_date", prm_end_date);
        outState.putString("prm_prt_id", prm_prt_id);
        outState.putString("prm_arabic_name", prm_arabic_name);
        outState.putString("PromoQualID", PromoQualID);

    }
    private void getcustomerdata() {

        clearData();
        tvPromotionId.setText(prm_Number);
        if (languageManager.getLang().equals("en")) {
            tvPromotionDesc.setText(prm_desc);
        }
        else {
            tvPromotionDesc.setText(prm_arabic_name);
        }
//        tvStartDate.setText(prm_start_date);
//        tvEndDate.setText(prm_end_date);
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
            //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
            customer_promotion.setBackgroundResource(R.drawable.plq);
        }
        if (prm_prt_id.equals("7")) {
            //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
            customer_promotion.setBackgroundResource(R.drawable.alq);
        }
        int Type=PromotionTableAdapter.GetType(prm_id);
        if(Type!=1)
        {
            cvAssignDetail.setVisibility(View.GONE);
        }
        else
        {
            cvAssignDetail.setVisibility(View.VISIBLE);
        }
        pomotionList.clear();
        pomotionList.addAll(PromotionTableAdapter.GetPromotionDetails(prm_id));
        for (int i = 0; i < pomotionList.size(); i++) {

            String promoQual = pomotionList.get(i).getPromoQualID();
            String promoAssign = pomotionList.get(i).getPromoAssignID();
            tvQual.setText(promoQual);
            tvAssign.setText(promoAssign);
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

        promotionDetailAdapter.notifyDataSetChanged();

        if(rangeList.size()>0){
            tvNoData.setVisibility(View.GONE);
        }
        else {
            tvNoData.setVisibility(View.VISIBLE);
        }


    }
    private void cast() {
        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
        tvNoData = findViewById(R.id.tv_nodata_promotion_details);
//        tvPromotionDecr = findViewById(R.id.tv_prm_description_promotion_details);
        tvPromotionId = findViewById(R.id.tv_prm_id_promotion_list_adaptera);
//        tvStartDate = findViewById(R.id.tv_start_date_promotion_details);
//        tvEndDate = findViewById(R.id.tv_end_date_promotion_details);
        rvRangeList = findViewById(R.id.rv_range_promotion_details);
        rlQualificationDetails = findViewById(R.id.rl_qualification_promotion_details);
        rlAssignmentDetails = findViewById(R.id.rl_assignment_promotion_details);
        tvQual=findViewById(R.id.tv_prm_id_promotion_list_adapter);
        tvAssign=findViewById(R.id.tv_assignment_id_promotion_list_adapter);
        cvAssignDetail=findViewById(R.id.cv_assignment_group_promotion_details);

//        customer_promotion = findViewById(R.id.btn_customer_icon_profile);
        new DismissKeyboard(this, findViewById(R.id.rl_promotion_details));
        languageManager = new LanguageManager(this);

        //CustomerDetail

        customer_promotion = findViewById(R.id.btn_customer_icon_profile);
//        tvPromtionId = findViewById(R.id.tv_prm_id_promotion_list_adaptera);
        tvPromotionDesc = findViewById(R.id.tv_prm_description_promotion_list_adapter);
//        tvPromotionDate = findViewById(R.id.tv_prm_date_promotion_list_adapter);
        PromotionList = findViewById(R.id.cv_promotion_list_adapter);
        rlDetails = findViewById(R.id.rl_details_promotion_list);



    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Promotion_Details));
    }

    private void initCustomerRecyclerView() {
        rvRangeList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        promotionDetailAdapter = new PromotionDetailAdapter(this, rangeList);
        rvRangeList.setAdapter(promotionDetailAdapter);
    }
    private void clearData() {
        rangeList.clear();
        promotionDetailAdapter.notifyDataSetChanged();
    }


    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        rlQualificationDetails.setOnClickListener(v -> {
            Intent intent = new Intent(PromotionDetailActivity.this, QualificationActivity.class);
            intent.putExtra("QualID", tvQual.getText().toString());
            intent.putExtra("prm_prt_id",prm_prt_id);
            intent.putExtra("prm_id",prm_id);
            intent.putExtra("prm_Number",prm_Number);
            intent.putExtra("prm_desc",prm_desc);
            intent.putExtra("prm_arabic_name",prm_arabic_name);

            startActivity(intent);
        });
        rlAssignmentDetails.setOnClickListener(v -> {
            Intent intent = new Intent(PromotionDetailActivity.this, AssignmentActivity.class);
            intent.putExtra("AssignID", tvAssign.getText().toString());
            intent.putExtra("prm_prt_id",prm_prt_id);
            intent.putExtra("prm_id",prm_id);
            intent.putExtra("prm_Number",prm_Number);
            intent.putExtra("prm_desc",prm_desc);
            intent.putExtra("prm_arabic_name",prm_arabic_name);

            startActivity(intent);
        });
        rlDetails.setOnClickListener(v -> {
            Intent intent = new Intent(PromotionDetailActivity.this, CustomerActivity.class);
            intent.putExtra("prm_prt_id",prm_prt_id);
            intent.putExtra("prm_id",prm_id);
            intent.putExtra("prm_Number",prm_Number);
            intent.putExtra("prm_desc",prm_desc);
            intent.putExtra("prm_arabic_name",prm_arabic_name);

            startActivity(intent);
        });

    }
}