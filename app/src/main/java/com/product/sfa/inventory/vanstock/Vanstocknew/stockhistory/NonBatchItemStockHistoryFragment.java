package com.product.sfa.inventory.vanstock.Vanstocknew.stockhistory;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.ArrayList;
import java.util.Locale;

public class NonBatchItemStockHistoryFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners {
    Context mContext;
    View view;
    Button btDone;
    private ArrayList<StockDataModel> StockList = new ArrayList<>();
    private ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
    private double totalLoadIn = 0;
    private double totalGoodReturn = 0;
    private double totalSales = 0;
    private double totalOffload = 0;
    private double totalTrIn = 0;
    private double totalTrOut = 0;
    private double totalExcess = 0;
    private double totalShort = 0;
    private TextView tvLoadInValue,tvProductCode,tvPrdName,tvGoodPcs,tvBadPcs,tvLoadTransfer,tvVantoVanTransOut,tvVanToVanTransIn;
    private TextView tvInvReconExcessValue,tvInvReconShortageValue,tvGoodReturnValue,tvSalesValue,tv_Heading;
    private android.widget.LinearLayout ll_cancel;
    public ProgressBar progressBar;
    String ItemId,Itemname,ItemCode,Totalpiece,pageType;

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
    }
    @Override
    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
            setCancelable(true);
            Window window = dialog.getWindow();
            if (window != null) {

                window.setLayout(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

                // 👇 bottom position
                window.setGravity(Gravity.BOTTOM);

                // 👇 slide animation
                window.setWindowAnimations(R.style.BottomDialogAnimation);

                // 👇 DULL EFFECT (Dimming)
                android.view.WindowManager.LayoutParams params = window.getAttributes();
                params.dimAmount = 0.5f;
                params.flags |= android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND;
                window.setAttributes(params);
            }
        }
    }




    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.new_nonbatchitem_stockmovement_design, container, false);
        //  new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_emp_code_parent_layout));
        try{
            RouteItemsSelUOMTableAdapter.init(mContext);
            Bundle bundle = getArguments();
            ItemId = bundle.getString("ItemId");
            ItemCode = bundle.getString("ItemCode");
            Itemname = bundle.getString("ItemName");
            Totalpiece = bundle.getString("Totalpiece");
            pageType = bundle.getString("pageType");
//            getIntentData();
            cast();
            initValuesToValues();
                getcustomerdata();

            listeners();

        } catch (Exception ex) {
            ex.printStackTrace();

        }
        return view;
    }

    private void initValuesToValues() {
        tvProductCode.setText(ItemCode);
        tvPrdName.setText(Itemname);

            tv_Heading.setText(getResources().getString(R.string.gdstock_stockmovement));
            tvGoodPcs.setVisibility(VISIBLE);
            tvGoodPcs.setText(Totalpiece.replace("(", "").replace(")", ""));
            tvBadPcs.setVisibility(GONE);

    }


    private void cast() {

        tvLoadInValue = view.findViewById(R.id.tvLoadInValue);
        tvVanToVanTransIn = view.findViewById(R.id.tvVanToVanTransInValue);
        tvInvReconExcessValue = view.findViewById(R.id.tvInvReconExcessValue);
        tvGoodReturnValue = view.findViewById(R.id.tvGoodReturnValue);
        tvInvReconShortageValue = view.findViewById(R.id.tvInvReconShortageValue);
        tvLoadTransfer = view.findViewById(R.id.tvLoadtransferValue);
        tvVantoVanTransOut = view.findViewById(R.id.tvVantovantransferoutValue);
        tvSalesValue = view.findViewById(R.id.tvSalesValue);
        tvProductCode = view.findViewById(R.id.tv_product_code);
        tvPrdName = view.findViewById(R.id.tv_product_name);
        tvGoodPcs = view.findViewById(R.id.tv_total_goodpcs);
        tvBadPcs = view.findViewById(R.id.tv_total_badpcs);
        ll_cancel = view.findViewById(R.id.ll_cancel);
        tv_Heading = view.findViewById(R.id.tv_heading);
        btDone = view.findViewById(R.id.btn_done_batch);

    }

    private void listeners() {
        ll_cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
        btDone.setOnClickListener(view -> {
            dismiss();
        });


    }
    private void getcustomerdata() {

        try {

            // RESET TOTALS (important)
            totalLoadIn = 0;
            totalGoodReturn = 0;
            totalSales = 0;
            totalOffload = 0;
            totalTrIn = 0;
            totalTrOut = 0;
            totalExcess = 0;
            totalShort = 0;

            StockList.clear();
            StockList = StockTableAdapter.getAllItems();

            for (int i = 0; i < StockList.size(); i++) {

                // ✅ CHECK SELECTED ITEM
                if (StockList.get(i).getItem_id().equals(ItemId)) {

                    // ✅ GET VALUES ONLY FOR SELECTED ITEM
                    totalLoadIn = parseSafe(StockList.get(i).getLoadinqty());
                    totalGoodReturn = parseSafe(StockList.get(i).getGrqty());
                    totalSales = parseSafe(StockList.get(i).getSlqty());
                    totalOffload = parseSafe(StockList.get(i).getOffloadqty());
                    totalTrIn = parseSafe(StockList.get(i).getTr_in_qty());
                    totalTrOut = parseSafe(StockList.get(i).getTr_out_qty());
                    totalExcess = parseSafe(StockList.get(i).getInvExcess());
                    totalShort = parseSafe(StockList.get(i).getInvShort());

                    // ✅ SET VALUES TO TEXTVIEWS
                    setDashIfZero(tvLoadInValue, totalLoadIn);
                    setDashIfZero(tvGoodReturnValue, totalGoodReturn);
                    setDashIfZero(tvSalesValue, totalSales);
                    setDashIfZero(tvLoadTransfer, totalOffload);
                    setDashIfZero(tvVanToVanTransIn, totalTrIn);
                    setDashIfZero(tvVantoVanTransOut, totalTrOut);
                    setDashIfZero(tvInvReconExcessValue, totalExcess);
                    setDashIfZero(tvInvReconShortageValue, totalShort);

                    break; // ✅ STOP LOOP AFTER MATCH
                }
            }

            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }


    private double parseSafe(String value) {
        try {
            if (value == null || value.trim().isEmpty())
                return 0;
            return Double.parseDouble(value);
        } catch (Exception e) {
            return 0;
        }
    }
    private void setDashIfZero(TextView textView, double value) {

        if (value == 0) {
            textView.setText("-");
        } else {
            textView.setText(String.valueOf(value));
        }
    }
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}
