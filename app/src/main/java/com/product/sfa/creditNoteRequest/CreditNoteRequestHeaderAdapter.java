package com.product.sfa.creditNoteRequest;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.completedCreditnote.CompleteCreditnoteDetail.CompleteCreditNoteDetailedActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CreditNoteRequestHeaderAdapter extends  RecyclerView.Adapter<CreditNoteRequestHeaderAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<CreditNoteRequestHeaderDataModel> invList;
    String customerId;
    Animation fadeInAnimation;


    public CreditNoteRequestHeaderAdapter(Context cContext, ArrayList<CreditNoteRequestHeaderDataModel> invList,String customerId) {
        this.cContext = cContext;
        this.invList = invList;
        this.customerId = customerId;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);

    }
    @NotNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.cardnoterequestheaderadapter, parent, false);

        return new ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {
        final CreditNoteRequestHeaderDataModel model = invList.get(position);
        try {
            holder.tvRequestId.setText(model.getAmount());
            holder.tvRequestHeader.setText(model.getRequestNo());
            holder.tvdate.setText(model.getDate());
            holder.tvtime.setText(model.getTime());
            holder.cvParent.setOnClickListener(view -> {
                holder.cvParent.startAnimation(fadeInAnimation);

                Intent intent = new Intent(cContext, CompleteCreditNoteDetailedActivity.class);
                intent.putExtra("reqID", model.getOpenreqeuestId());
                intent.putExtra("RequestNumber", model.getRequestNo());
                intent.putExtra("date", model.getDate());
                intent.putExtra("time", model.getTime());
                intent.putExtra("Vat", model.getVat());
                intent.putExtra("SubTotal", model.getSubtotal());
                intent.putExtra("Amount", model.getAmount());
                intent.putExtra("customerId", customerId);
                intent.putExtra("page", "open");
                cContext.startActivity(intent);

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public int getItemCount() {
        return invList.size();
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) cContext)
                .isCancelable(false)
                .show();
    }


    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvRequestId,tvRequestHeader,tvdate,tvtime;
        CardView cvParent;
        public ViewHolderCustomer(@NonNull @NotNull View itemView) {
            super(itemView);
            tvRequestId = itemView.findViewById(R.id.tv_open_request_id);
            tvRequestHeader = itemView.findViewById(R.id.tv_open_request_header);
            tvdate = itemView.findViewById(R.id.tv_date);
            tvtime = itemView.findViewById(R.id.tv_time);
            cvParent = itemView.findViewById(R.id.cv_credit_note_request);
        }
    }
    public void updateList(ArrayList<CreditNoteRequestHeaderDataModel> list) {
        invList = list;
        notifyDataSetChanged();

    }



}
