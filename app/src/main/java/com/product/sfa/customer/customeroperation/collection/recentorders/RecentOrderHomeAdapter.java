package com.product.sfa.customer.customeroperation.collection.recentorders;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class RecentOrderHomeAdapter extends RecyclerView.Adapter<RecentOrderHomeAdapter.ViewHolderItem> {
    private Context cContext;
    private ArrayList<RecentOrderHomeModel> item_list;
    String isAdapter;
    RecentOrderListener listener;

    public RecentOrderHomeAdapter(Context cContext, ArrayList<RecentOrderHomeModel> item_list, String isAdapter) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.isAdapter = isAdapter;
        this.listener = (RecentOrderListener) cContext;
    }
    @Override
    public RecentOrderHomeAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_recent_home, parent, false);
        return new RecentOrderHomeAdapter.ViewHolderItem(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(RecentOrderHomeAdapter.@NonNull ViewHolderItem holder, int position) {
        try{

        RecentOrderHomeModel model = item_list.get(position);
            holder.tvOrdNumber.setText(model.getOrderId());
            holder.tvDate.setText(model.getOrderDate());
            holder.tvTime.setText(model.getOrderTime());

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
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }


    @Override
    public int getItemCount() {
        return item_list.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialogOld.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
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
