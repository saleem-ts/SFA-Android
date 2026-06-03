package com.product.sfa.inventory.loadRequest.previouslr;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.utils.sqlite.model.PreviousLoadRequestDataModel;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.recentorders.RecentOrderListener;

import java.util.ArrayList;

public class PreviousLoadRequestAdapter extends RecyclerView.Adapter<PreviousLoadRequestAdapter.ViewHolderItem>{
    private Context cContext;
    private ArrayList<PreviousLoadRequestDataModel> item_list;
    String isPage;
    RecentOrderListener listener;
    public PreviousLoadRequestAdapter(Context cContext, ArrayList<PreviousLoadRequestDataModel> item_list, String isPage) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.isPage = isPage;
        this.listener = (RecentOrderListener) cContext;


    }

    @NonNull
    @Override
    public PreviousLoadRequestAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_recent_home, parent, false);
        return new PreviousLoadRequestAdapter.ViewHolderItem(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(@NonNull PreviousLoadRequestAdapter.ViewHolderItem holder, int position) {
        try{

        PreviousLoadRequestDataModel model = item_list.get(position);
        holder.tvOrdNumber.setText(model.getLrdId());
        holder.tvDate.setText(model.getReqDate());
        holder.tvTime.setText(model.getReqTime());

        holder.rlRecent.setOnClickListener(v -> {
//                Intent intent = new Intent(cContext,CollectionDetailActivity.class);
//                intent.putExtra("customer_id", model.getCusID());
//                intent.putExtra("dlnId", model.getDlnId());
//                intent.putExtra("delNo", model.getDelNumber());
//                intent.putExtra("pkey", String.valueOf(model.getpKey()));
//                intent.putExtra("isPage","recent");
//                intent.putExtra("transaction_id", model.getTransactionID());
//                Log.d("pkey",model.getTransactionID());
//                cContext.startActivity(intent);
//                ((Activity)cContext).finish();
            listener.intentPage(position);
        });
        } catch (Exception ex) {
            ex.printStackTrace();
             }
    }


    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {

        TextView tvOrdNumber,tvDate,tvTime;
        RelativeLayout rlRecent;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvOrdNumber = itemView.findViewById(R.id.tv_ord_number_recent_home);
            rlRecent = itemView.findViewById(R.id.rl_recent_home);
            tvDate = itemView.findViewById(R.id.tv_date_recent_order);
            tvTime = itemView.findViewById(R.id.tv_time_recent_order);

        }
    }

}
