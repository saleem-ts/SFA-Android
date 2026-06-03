package com.product.sfa.actionhistory.loadtransfer.badheader;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.loadin.LoadInHistoryListener;
import com.product.sfa.actionhistory.loadtransfer.badheader.bddetails.AhLoadTransferBadDetailsActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.sqlite.model.LoadOutBadHeaderDataModel;

import java.util.ArrayList;

public class AhLoadTransferBadHeaderAdapter extends RecyclerView.Adapter<AhLoadTransferBadHeaderAdapter.ViewHolderCustomer>{

    private Context cContext;
    private ArrayList<LoadOutBadHeaderDataModel> transactionList;
    LoadInHistoryListener listener;


    public AhLoadTransferBadHeaderAdapter(Context cContext, ArrayList<LoadOutBadHeaderDataModel> transactionList) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        this.listener = (LoadInHistoryListener) cContext;
    }


    @NonNull
    @Override
    public AhLoadTransferBadHeaderAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_in_home_action_history_adapter, parent, false);
        return new AhLoadTransferBadHeaderAdapter.ViewHolderCustomer(view);


    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull AhLoadTransferBadHeaderAdapter.ViewHolderCustomer holder, int position) {

        final LoadOutBadHeaderDataModel model = transactionList.get(position);

        holder.tvTransactionId.setText(model.getHeaderId());
        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());
        holder.liEditImg.setVisibility(View.VISIBLE);
        holder.ivDone.setVisibility(View.INVISIBLE);

        holder.rl_customer_detail.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, AhLoadTransferBadDetailsActivity.class);
            intent.putExtra("id",String.valueOf(model.getId()));
            intent.putExtra("date",String.valueOf(model.getDate()));
            intent.putExtra("time",String.valueOf(model.getTime()));
            cContext.startActivity(intent);
        });
        if(LoginSharedPref.getEnablePrinterInvMode().equals("pdf")) {
            holder.liEditImg.setOnClickListener(v -> {
                PopupMenu menuObject = new PopupMenu(cContext, v);
                menuObject.inflate(R.menu.pdf_menu);
                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.pdf:
                                listener.viewPdf(position);
                                return true;
                        }
                        return true;
                    }
                });
                menuObject.show();
            });
        }
        else {
            holder.liEditImg.setOnClickListener(v -> {
                PopupMenu menuObject = new PopupMenu(cContext, v);
                menuObject.inflate(R.menu.print_menu);
                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.pdf:
                                listener.viewPdf(position);
                                return true;
                        }
                        return true;
                    }
                });
                menuObject.show();
            });
        }
    }

    @Override
    public int getItemCount() {
        return transactionList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvTransactionId;
        TextView tvDate;
        TextView tvTime;
        RelativeLayout rl_customer_detail;
        RelativeLayout liEditImg;
        ImageView ivDone;




        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvTransactionId = itemView.findViewById(R.id.tv_transaction_id_loadin_home_history_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_loadin_home_history_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_home_history_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_loadin_home_history_adapter);
            liEditImg = itemView.findViewById(R.id.li_edit_img_loadin_home_history_adapter);
            ivDone = itemView.findViewById(R.id.iv_done_loadin_adapter);

        }

    }

    public void updateList(ArrayList<LoadOutBadHeaderDataModel> list) {
        transactionList = list;
        notifyDataSetChanged();

    }

}
