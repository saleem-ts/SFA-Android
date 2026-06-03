package com.product.sfa.fieldservice.servicejob;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

import android.widget.TextView;

import com.product.sfa.R;

import com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.ConsumedParts.AHPreviousInspectionConsumedPartsActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.PreviousInspectionDetail.AHServiceJobPreviousInspectionDetailActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.RequiredParts.AHPreviousInspectionRequiredPartsActivity;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import javax.annotation.Nullable;


public class ServiceJobPdfFragment extends DialogFragmentChild {

    View view;

    Context mContext;

    TextView tv_invoice,tv_job;

    LanguageManager languageManager;
    String JobId,transaction_id,customer_id;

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
                
                // Set a touch listener to dismiss the dialog when touched outside of it
                window.getDecorView().setOnTouchListener(new View.OnTouchListener() {
                    @Override
                    public boolean onTouch(View v, MotionEvent event) {
                        // Dismiss the dialog when touched outside of it
                        if (event.getAction() == MotionEvent.ACTION_DOWN) {
                            dismiss();
                            return true;
                        }
                        return false;
                    }
                });
            }

        }
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        ARCollectionHeaderTableAdapter.init(mContext);
//        NewPreviousReturnHeaderTableAdapter.init(mContext);
        NewCollectionHeaderTableAdapter.init(mContext);
        CustomerVisitStatusTableAdapter.init(mContext);
        ReasonTableAdapter.init(mContext);
        Bundle bundle = getArguments();
        if (bundle != null) {
            JobId = bundle.getString("JobId");
            customer_id = bundle.getString("customer_id");
            transaction_id = bundle.getString("transaction_id");

        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);


    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        view = inflater.inflate(R.layout.fragment_service_job_pdf, container, false);
        ReasonTableAdapter.init(mContext);
        tv_invoice= view.findViewById(R.id.tv_view_invoice);
        tv_job = view.findViewById(R.id.tv_view_job_summary);
        tv_invoice.setOnClickListener(v -> {
                try{
//                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://sfa-muom.dev-ts.online/UploadFiles/Invoice/Invoice.pdf"));
//                    intent.setPackage("com.google.android.apps.docs");
//                    startActivity(intent);
//                    Intent intent = new Intent(getActivity(), ServiceJobViewInvoiceActivity.class);
                    Intent intent = new Intent(getActivity(), ViewInvoiceSJActivity.class);
                    intent.putExtra("jobId", JobId);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }catch (Exception e){

                }
                dismiss();


        });
        tv_job.setOnClickListener(v -> {
            try{
//                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://sfa-muom.dev-ts.online/UploadFiles/Invoice/Invoice.pdf"));
//                intent.setPackage("com.google.android.apps.docs");
//                startActivity(intent);
                Intent intent = new Intent(getActivity(), ServiceJobViewSummaryActivity.class);
                intent.putExtra("jobId", JobId);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("customer_id", customer_id);
                startActivity(intent);

            }catch (Exception e){

            }
            dismiss();


        });
        return view;
    }


}
