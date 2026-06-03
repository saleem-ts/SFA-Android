package com.product.sfa.KPIs.PromotionNormal.PromotionAssignment;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.promotion.promotiondetails.qualificationgroup.QualificationGroupDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.PromoAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.model.PromoAssignmentDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AssignmentActivity extends AppCompatActivity {
    private ArrayList<QualificationGroupDataModel> itemList = new ArrayList<>();
    private RecyclerView rvQualificationGroup;
    private ArrayList<PromoAssignmentDataModel> PromoAssignList = new ArrayList<>();
    TextView tvGroupID,tvGroupDesc;
    String AssignID;
    ImageView ivBack;
    RelativeLayout rlTitle,rlBack;
    TextView tvActivityTitle,tvNoData,tvItemCount;
    View albView;
    String  prm_id,prm_desc,prm_prt_id,prm_arabic_name,prm_Number,prmPrtId;

    //CustomerDetail
    TextView tvPromtionId,tvPromotionDesc,tvPromotionDate;
    CardView PromotionList;
    RelativeLayout rlDetails;
    Button customer_promotion;

    private AssignmentAdapter assignmentAdapter;
    LanguageManager languageManager;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        PromoAssignmentTableAdapter.init(this);
        setContentView(R.layout.activity_assignment);
        getIntentValues();
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        getCustomerData();
        listener();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("AssignID")) {
            AssignID = getIntent().getStringExtra("AssignID");
            prm_prt_id = getIntent().getStringExtra("prm_prt_id");
            prm_id = getIntent().getStringExtra("prm_id");
            prm_Number = getIntent().getStringExtra("prm_Number");
            prm_desc = getIntent().getStringExtra("prm_desc");
            prm_arabic_name = getIntent().getStringExtra("prm_arabic_name");


        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        AssignID = savedInstanceState.getString("AssignID");
        prm_prt_id = getIntent().getStringExtra("prm_prt_id");
        prm_id = getIntent().getStringExtra("prm_id");
        prm_Number = getIntent().getStringExtra("prm_Number");
        prm_desc = getIntent().getStringExtra("prm_desc");
        prm_arabic_name = getIntent().getStringExtra("prm_arabic_name");



    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("AssignID", AssignID);
        outState.putString("prm_prt_id", prm_prt_id);
        outState.putString("prm_id", prm_id);
        outState.putString("prm_Number", prm_Number);
        outState.putString("prm_desc", prm_desc);
        outState.putString("prm_arabic_name", prm_arabic_name);


    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void getCustomerData() {
        tvGroupID.setText(prm_Number);
        PromoAssignmentTableAdapter.getDesc(AssignID);
        if (languageManager.getLang().equals("en")) {
            tvGroupDesc.setText(prm_desc);
        }
        else {
            tvGroupDesc.setText(prm_arabic_name);
        }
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
        PromoAssignList.clear();
        PromoAssignList.addAll(PromoAssignmentTableAdapter.GetAllAssignmentItem(AssignID));
        ArrayList<QualificationGroupDataModel> PromoQualArray = new ArrayList<>();
        for (int l = 0; l < PromoAssignList.size(); l++) {
            QualificationGroupDataModel model = new QualificationGroupDataModel();
            model.setPrdCode(PromoAssignList.get(l).getPrd_code());
            model.setPrdBrand(PromoAssignList.get(l).getBrand());
            model.setPrdDescription(PromoAssignList.get(l).getItemname());
            model.setPrdCategory(PromoAssignList.get(l).getCategory());
            model.setPrdSubCategory(PromoAssignList.get(l).getSubcategory());
            model.setPrdBrandArabic(PromoAssignList.get(l).getBrandNameArabic());
            model.setPrdDescriptionArabic(PromoAssignList.get(l).getItemNameArabic());
            model.setPrdCategoryArabic(PromoAssignList.get(l).getCategoryNameArabic());
            model.setPrdSubCategoryArabic(PromoAssignList.get(l).getSubcategoryNameArabic());
            itemList.add(model);

        }
        tvItemCount.setText(String.valueOf(itemList.size()));
        assignmentAdapter.notifyDataSetChanged();
    }

    private void cast() {
        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvNoData = findViewById(R.id.tv_nodata_qualification_group);
        rlTitle = albView.findViewById(R.id.rl_title);
        tvGroupDesc=findViewById(R.id.tv_prm_description_promotion_list_adapter);
        tvItemCount = findViewById(R.id.tv_In_Range_items_count);
        tvGroupID=findViewById(R.id.tv_prm_id_promotion_list_adapter);
        //CustomerDetail
        customer_promotion = findViewById(R.id.btn_customer_icon_profile);
//        tvPromtionId = findViewById(R.id.tv_prm_id_promotion_list_adapter);
//        tvPromotionDesc = findViewById(R.id.tv_prm_description_promotion_list_adapter);
        tvPromotionDate = findViewById(R.id.tv_prm_date_promotion_list_adapter);
        PromotionList = findViewById(R.id.cv_promotion_list_adapter);
        rlDetails = findViewById(R.id.rl_details_promotion_list);

        new DismissKeyboard(this, findViewById(R.id.rl_qualification_group));
        languageManager = new LanguageManager(this);

    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void initValuesToViews() {

        tvActivityTitle.setText(getResources().getString(R.string.Assignment_Group));

    }

    private void initCustomerRecyclerView() {
        rvQualificationGroup = findViewById(R.id.rv_qualification_group);
        setCustomerLayoutManager();
        assignmentAdapter = new AssignmentAdapter(this, itemList);
        rvQualificationGroup.setAdapter(assignmentAdapter);
    }

    private void setCustomerLayoutManager() {
        rvQualificationGroup.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData() {
        tvGroupID.setText("");
        tvGroupDesc.setText("");
        itemList.clear();
        assignmentAdapter.notifyDataSetChanged();
    }

    private void listener() {

        rlBack.setOnClickListener(view -> {
            finish();
        });
    }
}