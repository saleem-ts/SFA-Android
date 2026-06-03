package com.product.sfa.actionhistory.ahloadrequest;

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
import com.product.sfa.actionhistory.ahloadrequest.ahloadrequestdetail.AhLoadRequestDetailActivity;
import com.product.sfa.inventory.loadRequest.LoadRequestHeaderDataModel;
import com.product.sfa.inventory.loadRequest.ViewPdfListener;

import java.util.ArrayList;

public class AhLoadRequestHeaderAdapter extends RecyclerView.Adapter<AhLoadRequestHeaderAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<LoadRequestHeaderDataModel> loadList;
    ViewPdfListener listener;




    public AhLoadRequestHeaderAdapter(Context cContext, ArrayList<LoadRequestHeaderDataModel> loadList) {
        this.cContext = cContext;
        this.loadList = loadList;
        listener = (ViewPdfListener) cContext;

    }


    @NonNull
    @Override
    public AhLoadRequestHeaderAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_request_adapter, parent, false);
        return new AhLoadRequestHeaderAdapter.ViewHolderCustomer(view);


    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull AhLoadRequestHeaderAdapter.ViewHolderCustomer holder, int position) {

        final LoadRequestHeaderDataModel model = loadList.get(position);

        holder.tvHeader.setText(model.getHeaderid());
        holder.tvDate.setText(model.getDate());
        holder.tvTime.setText(model.getTime());
        holder.ivPdf.setVisibility(View.VISIBLE);
//        if(model.getFlag().equals("Approved")){
//            holder.tvApproved.setVisibility(View.VISIBLE);
//            holder.tvPending.setVisibility(View.INVISIBLE);
//            holder.tvReject.setVisibility(View.INVISIBLE);
//        } else if (model.getFlag().equals("Pending")) {
//            holder.tvApproved.setVisibility(View.INVISIBLE);
//            holder.tvPending.setVisibility(View.VISIBLE);
//            holder.tvReject.setVisibility(View.INVISIBLE);
//        }else if(model.getFlag().equals("Rejected")){
//            holder.tvApproved.setVisibility(View.INVISIBLE);
//            holder.tvPending.setVisibility(View.INVISIBLE);
//            holder.tvReject.setVisibility(View.VISIBLE);
//        }

        holder.rlLoadRequest.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, AhLoadRequestDetailActivity.class);
            intent.putExtra("id",String.valueOf(model.getId()));
            cContext.startActivity(intent);
        });

        holder.ivPdf.setOnClickListener(v -> {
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

    }

    @Override
    public int getItemCount() {
        return loadList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvHeader;
        TextView tvDate;
        ImageView ivPdf;
        TextView tvTime,tvReject,tvPending,tvApproved;
        RelativeLayout rlLoadRequest;




        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvHeader = itemView.findViewById(R.id.tv_header_id_load_request_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_load_request_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_load_request_adapter);
            rlLoadRequest = itemView.findViewById(R.id.rl_load_request_adapter);
            tvReject = itemView.findViewById(R.id.tv_Rejected_ah_load_request);
            tvApproved = itemView.findViewById(R.id.tv_Approved_ah_load_request);
            tvPending = itemView.findViewById(R.id.tv_Pending_ah_load_request);
            ivPdf = itemView.findViewById(R.id.iv_done_load_request_adapter);

        }

    }

    public void updateList(ArrayList<LoadRequestHeaderDataModel> list) {
        loadList = list;
        notifyDataSetChanged();

    }
}