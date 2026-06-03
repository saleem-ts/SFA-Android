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
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.ArrayList;

public class BadNonBatchItemStockHistoryFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners {

    Context mContext;
    View view;
    Button btDone;
    private ArrayList<StockDataModel> StockList = new ArrayList<>();
    private ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();

    private double totalBadReturn = 0;
    private double totalOffload = 0;

    private TextView tvLoadInValue,tvProductCode,tvPrdName,tvGoodPcs,tvBadPcs,tvLoadTransfer,tvVantoVanTransOut,tvVanToVanTransIn;
    private TextView tvLtOffLoad,tv_Heading,tvBrValue;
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

        view = inflater.inflate(R.layout.bad_new_nonbatchitem_stockmovement_design, container, false);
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
                getBadcustomerdata();
            listeners();

        } catch (Exception ex) {
            ex.printStackTrace();

        }
        return view;
    }

    private void initValuesToValues() {
        tvProductCode.setText(ItemCode);
        tvPrdName.setText(Itemname);

            tv_Heading.setText(getResources().getString(R.string.bdstock_stockmovement));
            tvBadPcs.setVisibility(VISIBLE);
            tvBadPcs.setText(Totalpiece.replace("(", "").replace(")", ""));

            tvGoodPcs.setVisibility(GONE);
    }

    private void getBadcustomerdata() {

        try {


            totalOffload = 0;

            BadStockList.clear();
            BadStockList = BadStockTableAdapter.getAllItems();

            for (int i = 0; i < BadStockList.size(); i++) {

                // ✅ CHECK SELECTED ITEM
                if (BadStockList.get(i).getItem_id().equals(ItemId)) {

                    // ✅ GET VALUES ONLY FOR SELECTED ITEM
                    totalBadReturn = parseSafe(BadStockList.get(i).getQuantity());
                    totalOffload = parseSafe(BadStockList.get(i).getOffloadqty());


                    // ✅ SET VALUES TO TEXTVIEWS
                    setDashIfZero(tvBrValue, totalBadReturn);
                    setDashIfZero(tvLtOffLoad, totalOffload);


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
    private void cast() {

        tvBrValue = view.findViewById(R.id.tvBrValue);
        tvLtOffLoad = view.findViewById(R.id.tvltoffloadvalue);
//        tvInvReconExcessValue = view.findViewById(R.id.tvInvReconExcessValue);
//        tvGoodReturnValue = view.findViewById(R.id.tvGoodReturnValue);
//        tvInvReconShortageValue = view.findViewById(R.id.tvInvReconShortageValue);
//        tvLoadTransfer = view.findViewById(R.id.tvLoadtransferValue);
//        tvVantoVanTransOut = view.findViewById(R.id.tvVantovantransferoutValue);
//        tvSalesValue = view.findViewById(R.id.tvSalesValue);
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
