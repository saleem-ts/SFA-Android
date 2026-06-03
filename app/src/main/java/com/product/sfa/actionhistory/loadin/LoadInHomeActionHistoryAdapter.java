package com.product.sfa.actionhistory.loadin;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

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

import com.product.sfa.R;
import com.product.sfa.actionhistory.loadin.loadindetails.LoadInDetailsHistoryActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;

import java.util.ArrayList;

public class LoadInHomeActionHistoryAdapter extends RecyclerView.Adapter<LoadInHomeActionHistoryAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<LoadHeaderDataModel> transactionList;
    LoadInHistoryListener listener;




    public LoadInHomeActionHistoryAdapter(Context cContext, ArrayList<LoadHeaderDataModel> transactionList) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        this.listener = (LoadInHistoryListener) cContext;

    }


    @NonNull
    @Override
    public LoadInHomeActionHistoryAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_in_home_action_history_adapter, parent, false);
        return new LoadInHomeActionHistoryAdapter.ViewHolderCustomer(view);


    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull LoadInHomeActionHistoryAdapter.ViewHolderCustomer holder, int position) {

        final LoadHeaderDataModel model = transactionList.get(position);

        holder.tvTransactionId.setText( model.getLih_TransID());
        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());
        holder.ivDone.setVisibility(View.INVISIBLE);
        holder.rl_customer_detail.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, LoadInDetailsHistoryActivity.class);
            intent.putExtra("lih_id",String.valueOf(model.getLih_ID()));
            intent.putExtra("transaction_id",String.valueOf(model.getLih_TransID()));
            intent.putExtra("date",String.valueOf(model.getDate()));
            intent.putExtra("time",String.valueOf(model.getTime()));
            cContext.startActivity(intent);
        });

        holder.liEditImg.setOnClickListener(v -> {
            PopupMenu menuObject = new PopupMenu(cContext, v);
            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    menuObject.inflate(R.menu.my_options_void_menu);

            }else{
                    menuObject.inflate(R.menu.print_menu);
            }

            // Hide the document_upload menu item
            MenuItem documentUploadItem = menuObject.getMenu().findItem(R.id.document_upload);
            documentUploadItem.setVisible(false);  // Hide the menu item


            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem item) {
                    switch ((item.getItemId())) {
                        case R.id.pdf:
//                            listener.viewPdf(position);
                            listener.viewPdfLoadin(position,model.getLih_ID());
                            return true;
                    }
                    return true;
                }
            });
            menuObject.show();
        });

//        if (LoginSharedPref.getEnablePrinterInvMode().equals("pdf")) {
//            holder.liEditImg.setOnClickListener(v -> {
//                PopupMenu menuObject = new PopupMenu(cContext, v);
//                menuObject.inflate(R.menu.pdf_menu);
//                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                    @Override
//                    public boolean onMenuItemClick(MenuItem item) {
//                        switch ((item.getItemId())) {
//                            case R.id.pdf:
//                                listener.viewPdf(position);
//                                return true;
//                        }
//                        return true;
//                    }
//                });
//                menuObject.show();
//            });
//        }
//            else{
//                holder.liEditImg.setOnClickListener(v -> {
//                    PopupMenu menuObject = new PopupMenu(cContext,v);
//                    menuObject.inflate(R.menu.print_menu);
//                    menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                        @Override
//                        public boolean onMenuItemClick(MenuItem item) {
//                            switch ((item.getItemId())) {
//                                case R.id.pdf:
//                                    listener.viewPdf(position);
//                                    return true;
//                            }
//                            return true;
//                        }
//                    });
//                    menuObject.show();
//                });
//            }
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
    public void updateList(ArrayList<LoadHeaderDataModel> list) {
        transactionList = list;
        notifyDataSetChanged();
    }
}