package com.product.sfa.KPIs.FieldserviceKpi.ServiceRequestKpi.ServiceRequestPreviousDetailKpi.requiredpartsKpi;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.fieldservice.servicejob.previousinspection.requiredparts.PreviousInspectionRequiredPartsAdapter;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import java.util.ArrayList;

public class PreviousInspectionRequiredPartsKpiActivity extends AppCompatActivity {

    String jobId;
    EditText etSearch;
    ImageView ivClear;
    View ablCustomerSelection;
    CardView cvSpinnerCat,cvSpinnerSubCat,cvSearch;
    TextView tvCategory,tvBrand,tvItem,tvUom,tvTitle,tvQty,tvNoData,etRemarks;
    Button btnConfirm;
    RecyclerView rvItemInvoice;
    RelativeLayout rlBack,rlBottom;
    ImageView ivMenu;
    LanguageManager languageManager;
    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    ProgressBar progressBar;

    private Spinner categorySpinner, subCatSpinner;
    ArrayList<SpinnerDataModel> categoryList, subCatList;
    SpinnerAdapter categoryAdapter,subCatAdapter;


    private PreviousInspectionRequiredPartsAdapter requiredPartsAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_previous_inspection_required_parts_kpi);
        cast();
        initValuesToViews();
    }
    private void cast(){
        ablCustomerSelection = findViewById(R.id.abl_customer_selection);
        rlBack = ablCustomerSelection.findViewById(R.id.rl_back);
        tvTitle = ablCustomerSelection.findViewById(R.id.tv_activity_title);
        ivMenu = findViewById(R.id.iv_menu);
        cvSearch = findViewById(R.id.cv_search);
        rlBottom = findViewById(R.id.rl_bottom);
        cvSpinnerCat = findViewById(R.id.cv_spinner_cat);
        cvSpinnerSubCat = findViewById(R.id.cv_spinner_subCat);
        tvBrand = findViewById(R.id.tv_select_part_brand);
        tvCategory = findViewById(R.id.tv_select_part_category);
        tvItem = findViewById(R.id.tv_item);
        tvUom = findViewById(R.id.tv_uom);
        tvQty = findViewById(R.id.tv_qty);
        ivClear = findViewById(R.id.iv_clear);
        btnConfirm = findViewById(R.id.btn_confirm_loadin);
        etSearch = findViewById(R.id.et_search);
        ivMenu = findViewById(R.id.iv_menu);
        rvItemInvoice = findViewById(R.id.rv_items_invoice);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        tvNoData = findViewById(R.id.tv_nodata);
        etRemarks = findViewById(R.id.et_comment_details);
        categoryList = new ArrayList<>();
        subCatList = new ArrayList<>();
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);

    }
    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.required_parts));
        ivMenu.setVisibility(View.INVISIBLE);
    }
}