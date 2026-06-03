package com.product.sfa.KPIs.MerchandisingDashBoard.MerchandisingCreditNote;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.CreditNote.CreditNoteDetailActivity;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class MerchandisingCreditNoteAdapter extends RecyclerView.Adapter<MerchandisingCreditNoteAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<CreditNoteDataModel> requestList;
    private String page;

    public MerchandisingCreditNoteAdapter(Context cContext, ArrayList<CreditNoteDataModel> requestList,String page) {
        this.cContext = cContext;
        this.requestList = requestList;
        this.page=page;
    }

    @NonNull
    @NotNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_merchandising_credit_note_adapter, parent, false);
        return new ViewHolderCustomer(view);
    }
    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {
        final CreditNoteDataModel model = requestList.get(position);
        holder.tvDrNumber.setText(model.getTransNumber());
        holder.tvDrAmount.setText(model.getAmount());
        holder.tvVoidFlag.setText(model.getStatus());
        holder.tvDrDate.setText(model.getCreatedDate());



        holder.rlDrHomeAdapter.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, CreditNoteDetailActivity.class);
             intent.putExtra("reqID",model.getTranscId());
            intent.putExtra("RequestNumber",model.getTransNumber());
            intent.putExtra("date",model.getCreatedDate());
            intent.putExtra("Status",model.getStatus());
            intent.putExtra("Vat",model.getVat());
            intent.putExtra("SubTotal",model.getSubTotal());
            intent.putExtra("Amount",model.getAmount());
            intent.putExtra("page",page);
//            intent.putExtra("customerId",model.getCusID());


            cContext.startActivity(intent);

        });
    }

    @Override
    public int getItemCount() {
        return requestList.size();
    }
    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvDrNumber, tvDrDate, tvDrTime,tvDrAmount,tvVoidFlag;
        RelativeLayout rlDrHomeAdapter;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvDrNumber = itemView.findViewById(R.id.tv_open_number_request);
            tvDrAmount = itemView.findViewById(R.id.tv_amount_section_top);
            tvDrDate = itemView.findViewById(R.id.tv_date_ar_collection_home_adapter);
            tvDrTime = itemView.findViewById(R.id.tv_time_ar_collection_home_adapter);

            rlDrHomeAdapter = itemView.findViewById(R.id.rl_ar_collection_home_adapter);
            tvVoidFlag = itemView.findViewById(R.id.tv_void_flag_ar_collection);

        }
    }
    public void updateList(ArrayList<CreditNoteDataModel> list) {
        requestList = list;
        notifyDataSetChanged();

    }
}