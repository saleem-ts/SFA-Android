package com.product.sfa.KPIs.FieldserviceKpi.ServiceRequestKpi.ServiceRequestPreviousDetailKpi.consumedpartsKpi;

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
import com.product.sfa.fieldservice.servicejob.previousinspection.consumedparts.PreviousInspectionConsumedPartsAdapter;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

public class PreviousInspectionConsumedPartsKpiActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    View ablCustomerSelection;
    CardView cvSpinnerCat,cvSpinnerSubCat,cvSearch;
    TextView tvCategory,tvNoData,tvBrand,tvItem,tvUom,tvTitle,tvQty,tvChargeable,tvTotalItem,tvTotalVal,tvDisc,tvSubtotal,tvSubtotalVal,tvVat,tvVatVal,tvGrandTotal,tvGrandTotalVal;
    Button btnConfirm,btnPendingApproval,btnOverride;
    RecyclerView rvItemInvoice;
    RelativeLayout rlBack;
    String customerId,transaction_id,reqId,isPage="",jobId;
    ImageView ivClear,ivMenu;
    EditText etSearch,etDiscVal;
    public ProgressBar progressBar;

    LanguageManager languageManager;

    private Spinner categorySpinner, subCatSpinner;
    ArrayList<SpinnerDataModel> categoryList, subCatList;
    SpinnerAdapter categoryAdapter,subCatAdapter;


    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    private PreviousInspectionConsumedPartsAdapter serviceJobItemPartAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_previous_inspection_consumed_parts_kpi);
        cast();
        initValuesToViews();
    }
    private void initValuesToViews() {

        tvTitle.setText(getString(R.string.Consumed_Parts));
    }
    private void cast() {
        try {
            ablCustomerSelection = findViewById(R.id.abl_customer_selection);
            rlBack = ablCustomerSelection.findViewById(R.id.rl_back);
            tvTitle = ablCustomerSelection.findViewById(R.id.tv_activity_title);
            cvSearch = findViewById(R.id.cv_search);
            cvSpinnerCat = findViewById(R.id.cv_spinner_cat);
            cvSpinnerSubCat = findViewById(R.id.cv_spinner_subCat);
            tvBrand = findViewById(R.id.tv_select_part_brand);
            tvCategory = findViewById(R.id.tv_select_part_category);
            tvNoData = findViewById(R.id.tv_nodata);
            tvItem = findViewById(R.id.tv_item);
            tvUom = findViewById(R.id.tv_uom);
            tvQty = findViewById(R.id.tv_qty);
            ivClear = findViewById(R.id.iv_clear);
            tvChargeable = findViewById(R.id.tv_chargeable);
            tvTotalItem = findViewById(R.id.tv_total_item_part);
            tvTotalVal = findViewById(R.id.tv_total_val_invoice_details_history);
            tvDisc = findViewById(R.id.tv_discount_invoice_details_history);
            etDiscVal = findViewById(R.id.et_discount_val_invoice_details_history);
            tvSubtotal = findViewById(R.id.tv_subtotal_details_history);
            tvSubtotalVal = findViewById(R.id.tv_sub_total_val_invoice_details_history);
            tvVat = findViewById(R.id.tv_vat_details_history);
            tvVatVal = findViewById(R.id.tv_vat_val_invoice_details_history);
            tvGrandTotal = findViewById(R.id.tv_grand_total_invoice_detail_history);
            tvGrandTotalVal = findViewById(R.id.tv_grand_total_val_invoice_detail_history);
            btnOverride = findViewById(R.id.btn_override);
            btnPendingApproval = findViewById(R.id.btn_send_for_approval);
            btnConfirm = findViewById(R.id.btn_confirm_loadin);
            etSearch = findViewById(R.id.et_search);
            ivMenu = findViewById(R.id.iv_menu);
            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
            categoryList = new ArrayList<>();
            subCatList = new ArrayList<>();
            languageManager = new LanguageManager(this);
            progressBar = new ProgressBar(this);
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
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

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}