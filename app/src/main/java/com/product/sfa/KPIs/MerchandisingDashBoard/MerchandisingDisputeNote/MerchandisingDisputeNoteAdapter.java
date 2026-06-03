package com.product.sfa.KPIs.MerchandisingDashBoard.MerchandisingDisputeNote;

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
import com.product.sfa.merchandising.DisputeRequest.DisputeRequestCompleted.DisputeRequestCompletedDetail.DisputeRequestCompletedDetailActivity;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class MerchandisingDisputeNoteAdapter extends RecyclerView.Adapter<MerchandisingDisputeNoteAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<DisputeDataModel> requestList;

    public MerchandisingDisputeNoteAdapter(Context cContext, ArrayList<DisputeDataModel> requestList) {
        this.cContext = cContext;
        this.requestList = requestList;
    }

    @NonNull
    @NotNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_merchandising_dispute_note_adapter, parent, false);
        return new ViewHolderCustomer(view);
    }
    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {
        final DisputeDataModel model = requestList.get(position);
        holder.tvDrNumber.setText(model.getTranscId());
        holder.tvDrAmount.setText(model.getAmount());
        holder.tvVoidFlag.setText(model.getStatus());
        holder.tvDrDate.setText(model.getCreatedDate());

        holder.rlDrHomeAdapter.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, DisputeRequestCompletedDetailActivity.class);
            intent.putExtra("RequestNumber",model.getTranscId());
            intent.putExtra("RequestID",model.getDrh_ID());
            intent.putExtra("customer_id",model.getCusId());
            intent.putExtra("OtherInfo",model.getOtherInfo());
            intent.putExtra("Remark",model.getRemarks());
            intent.putExtra("Image",model.getImage());
            intent.putExtra("Status",model.getStatus());
            intent.putExtra("Amount",model.getAmount());
            intent.putExtra("Type",model.getDisputeTye());
            intent.putExtra("ResponseRemark","");
            intent.putExtra("CreatedDate",model.getCreatedDate());
            intent.putExtra("frompage","kpiMerchandising");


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
    public void updateList(ArrayList<DisputeDataModel> list) {
        requestList = list;
        notifyDataSetChanged();

    }
}