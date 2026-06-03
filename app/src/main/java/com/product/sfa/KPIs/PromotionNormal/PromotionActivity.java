package com.product.sfa.KPIs.PromotionNormal;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.promotion.PromotinListAdapter;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.promotion.PromotionListListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.model.PromoAssignmentDataModel;
import com.product.sfa.utils.sqlite.model.PromoQualificationDataModel;
import com.product.sfa.utils.sqlite.model.PromoRangeDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PromotionActivity extends AppCompatActivity implements PromotionListListener, CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    private ArrayList<PromotionListDataModel> pomotionListNew = new ArrayList<>();
    private ArrayList<PromoQualificationDataModel> PromoQualList = new ArrayList<>();
    private ArrayList<PromoAssignmentDataModel> PromoAssignList = new ArrayList<>();
    private ArrayList<PromoRangeDataModel> PromoRangeList = new ArrayList<>();


    private RecyclerView rvPromotionList;
    Button cvContinue;
    RelativeLayout rl_title,rlBack;
    TextView tvNoData,tvActivityTitle;
    ImageView ivBack;
    View albView;
    String customer_id,header_id,isPage,routeType,comments,trans_id,is_order_promo;

    private ArrayList<SalesOrderDetailsDataModel> item_list = new ArrayList<>();
    private ArrayList<SalesOrderHeaderDataModel> item_header_list = new ArrayList<>();

    private PromotionAdapter promotionAdapter;

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);


    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        PromotionTableAdapter.init(this);
        PromoQualificationTableAdapter.init(this);
        PromoAssignmentTableAdapter.init(this);
        PromoRangeTableAdapter.init(this);
        SalesOrderHeaderTableAdapter.init(this);
        SalesOrderDetailTableAdapter.init(this);
        NewCollectionHeaderTableAdapter.init(this);
        NewCollectionDetailTableAdapter.init(this);
        SalesTransactionDetailTableAdapter.init(this);
        AssignmentQtyTableAdapter.init(this);
        QualificationQtyTableAdapter.init(this);
        LineItemDiscTableAdapter.init(this);
        setContentView(R.layout.activity_promotion);
//        getIntentValues();
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        getcustomerdata();
        listeners();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }
    private void getcustomerdata() {

        pomotionList.clear();

        clearData();
        pomotionList.addAll(PromotionTableAdapter.GetAllKPiPromotions());
        for (int i = 0; i < pomotionList.size(); i++) {
            String prmID = pomotionList.get(i).getPrmId();
            String promoQual = pomotionList.get(i).getPromoQualID();
            String promoAssign = pomotionList.get(i).getPromoAssignID();
            PromoQualList.clear();
            PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItem(promoQual));
            pomotionList.get(i).setPromoQualification(PromoQualList);
            PromoAssignList.clear();
            PromoAssignList.addAll(PromoAssignmentTableAdapter.GetAllAssignmentItem(promoQual));
            pomotionList.get(i).setPromoAssignment(PromoAssignList);
            PromoRangeList.clear();
            PromoRangeList.addAll(PromoRangeTableAdapter.GetRangeValue(prmID));
            pomotionList.get(i).setPromoRange(PromoRangeList);


        }
        promotionAdapter.notifyDataSetChanged();
        /*
        for (int i = 0; i < prmDescription.length; i++) {
            PromotionListDataModel model = new PromotionListDataModel();
            model.setPrmDescription(prmDescription[i]);
            model.setPrmId(prmId[i]);
            model.setPrmDate(prmDate[i]);

            pomotionList.add(model);

        }

         */


        if(pomotionList.size()>0){
            tvNoData.setVisibility(View.GONE);
        }
        else {
            tvNoData.setVisibility(View.VISIBLE);
        }


    }
    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
        tvNoData = findViewById(R.id.tv_nodata_promotion_list);

        rvPromotionList = findViewById(R.id.rv_promotion_list);
        new DismissKeyboard(this, findViewById(R.id.rl_promotion_list));


    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.Eligible_Promotions));

    }

    private void initCustomerRecyclerView() {
        rvPromotionList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        promotionAdapter = new PromotionAdapter(this, pomotionList);
        rvPromotionList.setAdapter(promotionAdapter);
    }
    private void clearData() {
        pomotionList.clear();
        promotionAdapter.notifyDataSetChanged();
    }

    @Override
    public void onBackPressed() {
        finish();

    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {

            finish();

        });


    }


    @Override
    public void PlusPressed(int pos) {

    }

    @Override
    public void SaveData(String Comment, String isPage, String date,String pkey) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}