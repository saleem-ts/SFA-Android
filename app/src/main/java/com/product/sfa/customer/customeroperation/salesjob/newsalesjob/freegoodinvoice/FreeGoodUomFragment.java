package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;

import org.checkerframework.checker.nullness.qual.NonNull;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.screenTextSize;

public class FreeGoodUomFragment extends DialogFragmentChild implements CustomAlertDialogOld.OnAlertButtonClickListeners {
    Button btnCancel, btnConfirm;
    View view;
    TextView tvItemName, tvItemCode, tvVanStkUomH, tvVanStkUomL, tvVanStkUomQtyH, tvVanStkUomQtyL,
            tvVanStkUomQtyTotal , tv_confirm, tvEligibleQtyUomH, tvEligibleQtyUomL, tvEligibleQtyUomQtyH, tvEligibleQtyUomQtyL,
            tvEligibleQtyUomQtyTotal, tvTotalQuantity;

    EditText etComments, etQuantityHUom, etQuantityLUom;

    ImageView ivQuantityHMinus, ivQuantityLMinus, ivQuantityHPlus, ivQuantityLPlus;

    Spinner spQtyHUom, spQtyLUom;

    FreeGoodListener listener;
    String itemName,itemCode,vanStockCase,vanStockPiece,eligibleCase,eligiblePiece,isPage;
    private FusedLocationProviderClient client;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        //  this.mContext = context;
        listener = (FreeGoodListener) context;
    }
    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }

    @Override
    public void onDestroy() {
        listener = null;
        //     mContext = null;
        client = null;
        super.onDestroy();

    }

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        //    LocationTableAdapter.init(mContext);
        view = inflater.inflate(R.layout.free_good_fragment, container, false);

        Bundle bundle = getArguments();
        try {
            getIntentData();
            cast(view);
            tv_confirm = view.findViewById(R.id.tv_confirm);
            btnConfirm.setOnClickListener(view -> {
                listener.SaveData(etComments.getText().toString(), isPage);
                dismiss();

            });
            btnCancel.setOnClickListener(view -> dismiss());
            fontSizeAssign(screenTextSize);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        return view;
    }

    private void cast(View view) {
        btnConfirm = view.findViewById(R.id.btn_confirm_sales_job_gud_fragment);
        tvItemName = view.findViewById(R.id.tv_item_name_sales_job);
        tvItemCode = view.findViewById(R.id.tv_item_code_sales_job);
        tvVanStkUomH = view.findViewById(R.id.tv_Uom_higher_sales_job_good_fragment);
        tvVanStkUomL = view.findViewById(R.id.tv_Uom_lower_sales_job_good_fragment);
        tvVanStkUomQtyH = view.findViewById(R.id.tv_Uom_higher_price_sales_job_good_fragment);
        tvVanStkUomQtyL = view.findViewById(R.id.tv_Uom_lower_qty_sales_job_good_fragment);
        tvVanStkUomQtyTotal = view.findViewById(R.id.tv_Uom_lower_total_sales_job_good_fragment);
        tvEligibleQtyUomH = view.findViewById(R.id.tv_eligable_qty_higher_sales_job_free_good_fragment);
        tvEligibleQtyUomL = view.findViewById(R.id.tv_eligable_qty_lower_sales_job_free_good_fragment);
        tvEligibleQtyUomQtyH = view.findViewById(R.id.tv_eligable_qty_higher_qty_sales_job_free_good_fragment);
        tvEligibleQtyUomQtyL = view.findViewById(R.id.tv_eligable_qty_lower_qty_sales_job_free_good_fragment);
        tvEligibleQtyUomQtyTotal = view.findViewById(R.id.tv_eligable_qty_lower_total_qty_sales_job_free_good_fragment);
        tvTotalQuantity = view.findViewById(R.id.tv_qty_Total_sales_job_free_gud_fragment);
        etQuantityHUom = view.findViewById(R.id.et_qty_higher_sales_job_free_gud_fragment);
        etQuantityLUom = view.findViewById(R.id.et_qty_lower_sales_job_free_gud_fragment);
        ivQuantityHMinus = view.findViewById(R.id.iv_minus_qty_higher_sales_job_free_gud_fragment);
        ivQuantityLMinus = view.findViewById(R.id.iv_minus_qty_lower_sales_job_free_gud_fragment);
        ivQuantityHPlus = view.findViewById(R.id.iv_plus_qty_higher_sales_job_free_gud_fragment);
        ivQuantityLPlus = view.findViewById(R.id.iv_plus_qty_lower_sales_job_free_gud_fragment);
        spQtyHUom = view.findViewById(R.id.sp_qty_higher_sales_job_free_gud_fragment);
        spQtyLUom = view.findViewById(R.id.sp_qty_lower_sales_job_gud_fragment);
    }

    private void getIntentData() {
        itemName = getArguments().getString("itemName");
        itemCode = getArguments().getString("itemCode");
        vanStockCase = getArguments().getString("vanStockCase");
        vanStockPiece =getArguments().getString("vanStockPiece");
        eligibleCase = getArguments().getString("eligibleCase");
        eligiblePiece = getArguments().getString("eligiblePiece");
    }

    private void fontSizeAssign(float i) {
        tv_confirm.setTextSize(i + 1);
        etComments.setTextSize(i + 2);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
                .with(requireContext())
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
}