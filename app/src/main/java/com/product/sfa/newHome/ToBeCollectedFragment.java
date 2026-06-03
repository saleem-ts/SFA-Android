package com.product.sfa.newHome;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;

import com.product.sfa.KPIs.KPIsActivity;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;


import javax.annotation.Nullable;

public class ToBeCollectedFragment extends DialogFragment {
    View view;
    Context mContext;
    ProgressBar progressBar;
    LinearLayout ll_kpi_details;
    TextView tv_schedule_customer_value,tv_over_due_amount,tv_total_outstanding,tv_over_due_count,tv_out_standing_count;
    ImageView iv_close;
    LanguageManager languageManager;
    String over_due_amt,outstanding_amt,planned_count;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(mContext);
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
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle bundle = getArguments();
        if (bundle != null) {
            planned_count = bundle.getString("planned_count");
            over_due_amt = bundle.getString("over_due_amt");
            outstanding_amt = bundle.getString("outstanding_amt");

        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
//        outState.putString("reasonType", reasonType);
        outState.putString("planned_count", planned_count);
        outState.putString("over_due_amt", over_due_amt);
        outState.putString("outstanding_amt", outstanding_amt);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.fragment_to_be_collected, container, false);
        try{
        tv_schedule_customer_value = view.findViewById(R.id.tv_schedule_customer_value);
        tv_over_due_amount = view.findViewById(R.id.tv_over_due_amount);
        tv_total_outstanding = view.findViewById(R.id.tv_total_outstanding);
        tv_over_due_count = view.findViewById(R.id.tv_over_due_count);
        tv_out_standing_count = view.findViewById(R.id.tv_out_standing_count);
        ll_kpi_details = view.findViewById(R.id.ll_kpi_details);
        iv_close = view.findViewById(R.id.iv_close_fragment);

        progressBar = new ProgressBar(getActivity());

        tv_over_due_amount.setText(over_due_amt);
        tv_total_outstanding.setText(outstanding_amt);
        tv_schedule_customer_value.setText(planned_count);
        iv_close.setOnClickListener(view -> dismiss());


        ll_kpi_details.setOnClickListener(v -> {
            if(StartEndDayProcessSharedPref.getIsStartDay()) {

                Intent intent = new Intent(mContext, KPIsActivity.class);
                intent.putExtra("frompage", "toBeCollected");
                startActivity(intent);
                dismiss();

            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();

        }

        return view;
    }
}
