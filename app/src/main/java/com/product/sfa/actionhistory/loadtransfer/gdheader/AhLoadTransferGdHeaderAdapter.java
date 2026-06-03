package com.product.sfa.actionhistory.loadtransfer.gdheader;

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

import com.product.sfa.actionhistory.loadin.LoadInHistoryListener;
import com.product.sfa.actionhistory.loadtransfer.gdheader.gddetails.AhLoadTransferGdDetailActivity;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;

import java.util.ArrayList;

public class AhLoadTransferGdHeaderAdapter extends  RecyclerView.Adapter<AhLoadTransferGdHeaderAdapter.ViewHolderCustomer>{

    private Context cContext;
    private ArrayList<LoadOutHeaderDataModel> transactionList;
    LoadInHistoryListener listener;


    public AhLoadTransferGdHeaderAdapter(Context cContext, ArrayList<LoadOutHeaderDataModel> transactionList) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        this.listener = (LoadInHistoryListener) cContext;
    }


    @NonNull
    @Override
    public AhLoadTransferGdHeaderAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_in_home_action_history_adapter, parent, false);
        return new AhLoadTransferGdHeaderAdapter.ViewHolderCustomer(view);


    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull AhLoadTransferGdHeaderAdapter.ViewHolderCustomer holder, int position) {

        final LoadOutHeaderDataModel model = transactionList.get(position);

        holder.tvTransactionId.setText(model.getHeaderId());
        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());
        holder.liEditImg.setVisibility(View.VISIBLE);
        holder.ivDone.setVisibility(View.INVISIBLE);

        holder.rl_customer_detail.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, AhLoadTransferGdDetailActivity.class);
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
        else{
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

    public void updateList(ArrayList<LoadOutHeaderDataModel> list) {
        transactionList = list;
        notifyDataSetChanged();

    }
}
