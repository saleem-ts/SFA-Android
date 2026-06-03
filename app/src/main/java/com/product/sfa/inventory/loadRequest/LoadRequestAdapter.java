package com.product.sfa.inventory.loadRequest;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;

import com.product.sfa.inventory.loadRequest.loadrequestdetail.loadRequestDetailNew.NewLoadRequestDetailActivity;
import com.product.sfa.utils.sqlite.adapter.TempLoadRequestDetailTableAdapter;


import java.util.ArrayList;

public class LoadRequestAdapter extends RecyclerView.Adapter<LoadRequestAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<LoadRequestHeaderDataModel> loadRequestlist;
    ViewPdfListener listener;

    public LoadRequestAdapter(Context cContext, ArrayList<LoadRequestHeaderDataModel> loadRequestlist) {
        this.cContext = cContext;
        this.loadRequestlist = loadRequestlist;
        listener = (ViewPdfListener) cContext;

        TempLoadRequestDetailTableAdapter.init(cContext);

    }


    @Override
    public LoadRequestAdapter.ViewHolderItem onCreateViewHolder( ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_request_adapter, parent, false);
        return new LoadRequestAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(LoadRequestAdapter.ViewHolderItem holder, int position) {
        try{

        LoadRequestHeaderDataModel model = loadRequestlist.get(position);

        holder.tvHeader.setText(model.getHeaderid());
        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());
        if (model.getStatus().equals("c")){
            holder.ivDone.setVisibility(View.VISIBLE);
            holder.tvDraft.setVisibility(View.GONE);
        }else if(model.getStatus().equals("d")){
            holder.ivDone.setVisibility(View.GONE);
            holder.tvDraft.setVisibility(View.VISIBLE);
        }

        Log.d("headerId",String.valueOf(model.getHeaderid()));
        holder.rlLoadRequest.setOnClickListener(view -> {
//            TempLoadRequestDetailTableAdapter.deleteTempLoadReqTable();
            Intent intent = new Intent(cContext, NewLoadRequestDetailActivity.class);
            if (model.getStatus().equals("c")){
                TempLoadRequestDetailTableAdapter.deleteTempLoadReqTable();
                intent.putExtra("isPage", "confirm");
            }
            else {
                intent.putExtra("isPage", "draft");
            }
            intent.putExtra("Id", String.valueOf(model.getId()));
            intent.putExtra("HeaderId", String.valueOf(model.getHeaderid()));
            cContext.startActivity(intent);
        });

        holder.ivDone.setOnClickListener(v -> {
            PopupMenu menuObject = new PopupMenu(holder.itemView.getContext(), v);
            menuObject.inflate(R.menu.view_as_pdf);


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
        } catch (Exception ex) {
            ex.printStackTrace();
              }
    }


    @Override
    public int getItemCount() {
        return loadRequestlist.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvHeader, tvDate, tvTime,tvDraft;
        RelativeLayout rlLoadRequest;
        ImageView ivDone;


        public ViewHolderItem(View itemView) {
            super(itemView);

            tvHeader = itemView.findViewById(R.id.tv_header_id_load_request_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_load_request_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_load_request_adapter);
            rlLoadRequest = itemView.findViewById(R.id.rl_load_request_adapter);
            tvDraft = itemView.findViewById(R.id.tv_draft_load_request_adapter);
            ivDone = itemView.findViewById(R.id.iv_done_load_request_adapter);

        }
    }
}