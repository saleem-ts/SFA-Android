package com.product.sfa.actionhistory.CreditNote;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.completedCreditnote.CompleteCreditnoteDetail.CompleteCreditNoteDetailedActivity;
import com.product.sfa.creditNoteRequest.CreditNoteRequestHeaderAdapter;
import com.product.sfa.creditNoteRequest.CreditNoteRequestHeaderDataModel;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CreditNoteHeaderAdapter extends RecyclerView.Adapter<CreditNoteHeaderAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<CreditNoteRequestHeaderDataModel> invList;
    String customerId;
    Animation fadeInAnimation;
    public CreditNoteHeaderAdapter(Context cContext, ArrayList<CreditNoteRequestHeaderDataModel> invList, String customerId) {
        this.cContext = cContext;
        this.invList = invList;
        this.customerId = customerId;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);

    }

    @NonNull
    @NotNull
    @Override
    public CreditNoteHeaderAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.cardnoterequestheaderadapter, parent, false);

        return new CreditNoteHeaderAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull CreditNoteHeaderAdapter.ViewHolderCustomer holder, int position) {
        final CreditNoteRequestHeaderDataModel model = invList.get(position);
        holder.tvRequestId.setText(model.getAmount());
        holder.tvRequestHeader.setText(model.getRequestNo());
        holder.tvdate.setText(model.getDate());
        holder.tvtime.setText(model.getTime());
        holder.cvParent.setOnClickListener(view -> {
            holder.cvParent.startAnimation(fadeInAnimation);

            Intent intent = new Intent(cContext, CreditNoteDetailActivity.class);
            intent.putExtra("reqID",model.getOpenreqeuestId());
            intent.putExtra("RequestNumber",model.getRequestNo());
            intent.putExtra("date",model.getDate());
            intent.putExtra("time",model.getTime());
            intent.putExtra("Vat",model.getVat());
            intent.putExtra("SubTotal",model.getSubtotal());
            intent.putExtra("Amount",model.getAmount());
            intent.putExtra("customerId",customerId);
            intent.putExtra("page","");
            cContext.startActivity(intent);

        });

    }

    @Override
    public int getItemCount() {
        return invList.size();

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
