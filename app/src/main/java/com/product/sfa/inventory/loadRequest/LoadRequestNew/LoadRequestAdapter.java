package com.product.sfa.inventory.loadRequest.LoadRequestNew;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadRequest.LoadRequestHeaderDataModel;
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
    public ViewHolderItem onCreateViewHolder( ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_request_adapter_new, parent, false);
        return new ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(ViewHolderItem holder, int position) {
        try{

        LoadRequestHeaderDataModel model = loadRequestlist.get(position);

        holder.tvHeader.setText(model.getHeaderid());
        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());
        if (model.getStatus().equals("c")){
            holder.iv_menu.setVisibility(View.VISIBLE);
            holder.tvCompleted.setVisibility(View.VISIBLE);
            holder.tvDraft.setVisibility(View.GONE);
        }else if(model.getStatus().equals("d")){
            holder.iv_menu.setVisibility(View.GONE);
            holder.tvCompleted.setVisibility(View.GONE);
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

        holder.layout_expand.setOnClickListener(v -> {


                                listener.viewPdf(position);





        });
            holder.iv_menu.setOnClickListener(v -> {

                if (holder.layout_expand.getVisibility() == View.GONE) {

                    // Expand
                    holder.layout_expand.setVisibility(View.VISIBLE);

                    // Apply background color
                    holder.RlHeader.setBackgroundColor(
                            ContextCompat.getColor(cContext, R.color.header_bg)
                    );
                    holder.layout_expand.setBackgroundColor(
                            ContextCompat.getColor(cContext, R.color.header_bg)
                    );

                } else {

                    // Collapse
                    holder.layout_expand.setVisibility(View.GONE);

                    // Remove background
                    holder.RlHeader.setBackgroundColor(
                            ContextCompat.getColor(cContext, android.R.color.transparent)
                    );
                }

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
        TextView tvHeader, tvDate, tvTime,tvDraft,tvCompleted;
        RelativeLayout rlLoadRequest,RlHeader;
        ImageView ivDone;
        LinearLayout layout_expand;
        ImageView iv_menu;
        View viewMiddle;



        public ViewHolderItem(View itemView) {
            super(itemView);

            tvHeader = itemView.findViewById(R.id.tv_header_id_load_request_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_load_request_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_load_request_adapter);
            rlLoadRequest = itemView.findViewById(R.id.rl_load_request_adapter);
            tvDraft = itemView.findViewById(R.id.tv_draft_load_request_adapter);
            ivDone = itemView.findViewById(R.id.iv_done_load_request_adapter);
            tvCompleted = itemView.findViewById(R.id.tv_completed_load_request_adapter);
            iv_menu = itemView.findViewById(R.id.iv_menu);
            layout_expand = itemView.findViewById(R.id.layout_expand);
            RlHeader = itemView.findViewById(R.id.rl_Header);
            viewMiddle = itemView.findViewById(R.id.view_middle);

        }
    }
}