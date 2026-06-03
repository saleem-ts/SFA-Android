package com.product.sfa.promotion.promotiondetails.qualificationgroup;


import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.PromoQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.PromoQualificationDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class QualificationGroupActivity extends AppCompact implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private ArrayList<QualificationGroupDataModel> itemList = new ArrayList<>();
    private RecyclerView rvQualificationGroup;
    private ArrayList<PromoQualificationDataModel> PromoQualList = new ArrayList<>();
    TextView tvGroupID,tvGroupDesc;
    String QualID;
    ImageView ivBack;
    RelativeLayout rlTitle,rlBack;
    TextView tvActivityTitle,tvNoData;
    View albView;
    private QualificationGroupAdapter qualificationGroupAdapter;
    LanguageManager languageManager;

    String[] prdCode = {"ITCBJ3453","ITCBJ3643","ITCBJ4247","ITCBJ7674","ITCBJ9271"};
    String[] prdBrand = {"Woodpecker","Woodpecker","Woodpecker","Woodpecker","Woodpecker"};
    String[] prdDescription = {"Licensed Soft Ball","Handcrafted Wooden Computer","Awesome Rubber Pants","Ergonomic Plastic Bacon","Sleek Plastic Fish"};
    String[] prdCategory = {"Furniture","Furniture","Furniture","Furniture","Furniture"};
    String[] prdSubCategory = {"Chair","Chair","Chair","Chair","Chair"};


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        PromoQualificationTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_qualification_group);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getCustomerData();
            listener();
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

    @Override
    public void onBackPressed() {
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("QualID")) {
            QualID = getIntent().getStringExtra("QualID");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        QualID = savedInstanceState.getString("QualID");



    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("QualID", QualID);


    }
    private void getCustomerData() {
        clearData();
        try {
            tvGroupID.setText(PromoQualificationTableAdapter.getNumber(QualID).toString());
            //PromoAssignmentTableAdapter.getDesc(QualID);
            if (languageManager.getLang().equals("en")) {
                tvGroupDesc.setText(PromoQualificationTableAdapter.getDesc(QualID).toString());
            } else {
                tvGroupDesc.setText(PromoQualificationTableAdapter.getDescArabic(QualID).toString());
            }
            //tvGroupDesc.setText("");
            PromoQualList.clear();
            PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItem(QualID));
            ArrayList<PromoQualificationDataModel> PromoQualArray = new ArrayList<>();
            for (int l = 0; l < PromoQualList.size(); l++) {
                QualificationGroupDataModel model = new QualificationGroupDataModel();
                model.setPrdCode(PromoQualList.get(l).getPrd_code());
                model.setPrdBrand(PromoQualList.get(l).getBrand());
                model.setPrdDescription(PromoQualList.get(l).getItemname());
                model.setPrdCategory(PromoQualList.get(l).getCategory());
                model.setPrdSubCategory(PromoQualList.get(l).getSubcategory());
                model.setPrdBrandArabic(PromoQualList.get(l).getBrandNameArabic());
                model.setPrdDescriptionArabic(PromoQualList.get(l).getItemNameArabic());
                model.setPrdCategoryArabic(PromoQualList.get(l).getCategoryArabicName());
                model.setPrdSubCategoryArabic(PromoQualList.get(l).getSubcategoryNameArabic());
                itemList.add(model);

            }
            qualificationGroupAdapter.notifyDataSetChanged();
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
            tvNoData = findViewById(R.id.tv_nodata_qualification_group);
            rlTitle = albView.findViewById(R.id.rl_title);
            tvGroupDesc = findViewById(R.id.tv_prm_description_qualification_group);
            tvGroupID = findViewById(R.id.tv_prm_id_qualification_group);
            new DismissKeyboard(this, findViewById(R.id.rl_qualification_group));
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void initValuesToViews() {

        tvActivityTitle.setText(getResources().getString(R.string.Qualification_Group));

    }

    private void initCustomerRecyclerView() {
        try {
            rvQualificationGroup = findViewById(R.id.rv_qualification_group);
            setCustomerLayoutManager();
            qualificationGroupAdapter = new QualificationGroupAdapter(this, itemList);
            rvQualificationGroup.setAdapter(qualificationGroupAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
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
        qualificationGroupAdapter.notifyDataSetChanged();
    }

    private void listener() {
        try {

            rlBack.setOnClickListener(view -> {
                finish();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}