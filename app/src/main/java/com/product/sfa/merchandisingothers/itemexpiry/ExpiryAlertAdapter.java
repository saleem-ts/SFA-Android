package com.product.sfa.merchandisingothers.itemexpiry;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.completedCreditnote.CompleteCreditnoteDetail.CompleteCreditNoteDetailedActivity;
import com.product.sfa.merchandisingothers.itemexpiry.expiryitemdetail.ExpiryAlertItemDetailActivity;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ExpiryAlertAdapter extends RecyclerView.Adapter<ExpiryAlertAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<ExpiryAlertDataModel> invList;
    Animation fadeInAnimation;
    String days,customerId;




    public ExpiryAlertAdapter(Context cContext, ArrayList<ExpiryAlertDataModel> invList,String days,String customerId) {
        this.cContext = cContext;
        this.invList = invList;
        this.days = days;
        this.customerId = customerId;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);

    }

    @NonNull
    @NotNull
    @Override
    public ExpiryAlertAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.expiry_alert_adapter, parent, false);

        return new ExpiryAlertAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ExpiryAlertAdapter.ViewHolderCustomer holder, int position) {
        final ExpiryAlertDataModel model = invList.get(position);
        holder.tvItemCode.setText(model.getItemCode());
        holder.tvItemName.setText(model.getItemName());
        holder.tvNoOfBatches.setText(model.getBatchCount());
        holder.tvTotalPieces.setText(model.getItemCount());


        holder.rl_layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.rl_layout.startAnimation(fadeInAnimation);

                Intent intent = new Intent(cContext, ExpiryAlertItemDetailActivity.class);
                intent.putExtra("itemCode",model.getItemCode());
                intent.putExtra("itemName",model.getItemName());
                intent.putExtra("itemId",model.getItemId());
                intent.putExtra("batchCount",model.getBatchCount());
                intent.putExtra("itemCount",model.getItemCount());
                intent.putExtra("days",days);
                intent.putExtra("customerId",customerId);
//                intent.putExtra("Amount",model.getAmount());
//                intent.putExtra("customerId",customerId);
//                intent.putExtra("page","open");
                cContext.startActivity(intent);

            }
        });
    }

    @Override
    public int getItemCount() {
        return invList.size();
    }
    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        RelativeLayout rl_layout;
        TextView tvItemCode, tvItemName, tvNoOfBatches, tvTotalPieces;
        public ViewHolderCustomer(View itemView) {
            super(itemView);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_good_stock_adapter);
            tvItemName = itemView.findViewById(R.id.tv_item_name_good_stock_adapter);
            tvNoOfBatches = itemView.findViewById(R.id.tv_number_of_batches);
            tvTotalPieces =itemView.findViewById(R.id.tv_piece_count_adapter);
            rl_layout=itemView.findViewById(R.id.rl_item_list_loadin_details_adapter);
        }
    }
}
