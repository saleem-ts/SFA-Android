package com.product.sfa.completedCreditnote;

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

public class CompletedCreditNoteRequestAdapter extends  RecyclerView.Adapter<CompletedCreditNoteRequestAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<CompletedCreditNoteRequestDataModel> invList;
    String customerId;
    Animation fadeInAnimation;


    public CompletedCreditNoteRequestAdapter(Context cContext, ArrayList<CompletedCreditNoteRequestDataModel> invList,String customerId) {
        this.cContext = cContext;
        this.invList = invList;
        this.customerId = customerId;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);


    }
    @Override
    public CompletedCreditNoteRequestAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.completedcreditnoterequest, parent, false);

        return new CompletedCreditNoteRequestAdapter.ViewHolderCustomer(view);


    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position)  {
        final CompletedCreditNoteRequestDataModel model = invList.get(position);
        try {
            holder.tvAmount.setText(model.getAmount());
            holder.tvRequestHeader.setText(model.getRequestNo());
            holder.tvdate.setText(model.getDate());
            holder.tvtime.setText(model.getTime());
            if (model.getStatus().equals("Rejected")) {
                holder.tvStatusRejected.setVisibility(View.VISIBLE);
                holder.tvStatusApproved.setVisibility(View.GONE);
            } else if (model.getStatus().equals("Approved")) {
                holder.tvStatusRejected.setVisibility(View.GONE);
                holder.tvStatusApproved.setVisibility(View.VISIBLE);
            }
            holder.cvParent.setOnClickListener(view -> {
                holder.cvParent.startAnimation(fadeInAnimation);

                Intent intent = new Intent(cContext, CompleteCreditNoteDetailedActivity.class);
                intent.putExtra("RequestNumber", model.getRequestNo());
                intent.putExtra("Status", model.getStatus());
                intent.putExtra("date", model.getDate());
                intent.putExtra("time", model.getTime());
                intent.putExtra("Amount", model.getAmount());
                intent.putExtra("Vat", model.getVat());
                intent.putExtra("SubTotal", model.getSubTotal());
                intent.putExtra("customerId", customerId);
                intent.putExtra("reqID", model.getOpenreqeuestId());
                intent.putExtra("page", "completed");
                cContext.startActivity(intent);

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public int getItemCount() {
        return invList.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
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

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvAmount, tvRequestHeader, tvdate, tvtime, tvStatusApproved,tvStatusRejected,tvStatus;
        CardView cvParent;

        public ViewHolderCustomer(@NonNull @NotNull View itemView) {
            super(itemView);
            tvAmount = itemView.findViewById(R.id.tv_amount);
            tvRequestHeader = itemView.findViewById(R.id.tv_open_request_header);
            tvdate = itemView.findViewById(R.id.tv_date);
            tvtime = itemView.findViewById(R.id.tv_time);
            tvStatusApproved = itemView.findViewById(R.id.tv_Request_status_approved);
            tvStatusRejected= itemView.findViewById(R.id.tv_Request_status_rejected);
            cvParent = itemView.findViewById(R.id.cv_credit_note_request);
        }
    }
    public void updateList(ArrayList<CompletedCreditNoteRequestDataModel> list) {
        invList = list;
        notifyDataSetChanged();

    }
}