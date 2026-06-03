package com.product.sfa.actionhistory.FieldServiceActionHistory;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandising.home.merchandisingDynamic.DynamicArrayList;
import com.product.sfa.merchandising.home.merchandisingDynamic.DynamicListener;
import com.product.sfa.merchandising.home.merchandisingDynamic.DynamicMerchandiserAdapter;

import java.util.ArrayList;
import java.util.List;

public class FieldServiceDynamicAdapter extends RecyclerView.Adapter<FieldServiceDynamicAdapter.MyViewHolder>{
    private List<FSDynamicArrayList> dynamicArrayLists;
    private Context context;
    private String fromPage;
    FSDynamicListener listener;
    int viewHeight, viewWidth;

    public FieldServiceDynamicAdapter(Context context, List<FSDynamicArrayList> dynamicArrayLists) {
        this.dynamicArrayLists = dynamicArrayLists;
        this.context = context;
        listener = (FSDynamicListener) context;
    }

    @NonNull
    @Override
    public FieldServiceDynamicAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adaptor_field_service_dynamic, parent, false);
//        viewHeight = ((parent.getMeasuredHeight() / 3) - 20);
//        viewWidth = (parent.getMeasuredWidth() / 3);
        //  viewHeight =  viewWidth;

        return new FieldServiceDynamicAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FieldServiceDynamicAdapter.MyViewHolder holder, int position) {
//        holder.cvParent.setMinimumWidth(viewWidth);
//        holder.cvParent.setMinimumHeight(viewHeight);
        FSDynamicArrayList list = dynamicArrayLists.get(position);
        holder.tvName.setText(list.getFnName());
        holder.tvDesc.setText(list.getDesc());
        holder.iv_img.setImageDrawable(context.getResources().getDrawable(list.getImg()));

        if (!list.isEnable) {
            holder.cvParent.setEnabled(false);
            holder.cvParent.setAlpha(0.5f);

        } else {
            holder.cvParent.setEnabled(true);
            holder.cvParent.setAlpha(1f);
        }

        if (list.isDone) {
            holder.ivDoneImg.setVisibility(View.VISIBLE);
        } else {
            holder.ivDoneImg.setVisibility(View.GONE);
        }if (list.isMand) {
            holder.ivMandImg.setVisibility(View.VISIBLE);
        } else {
            holder.ivMandImg.setVisibility(View.GONE);
        }
        holder.cvParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.OnClick(list.getId());
            }
        });

    }

    @Override
    public int getItemCount() {
        return dynamicArrayLists.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView iv_img;
        CardView cvParent;
        ImageView ivDoneImg,ivMandImg;
        TextView tvName,tvDesc;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            iv_img = itemView.findViewById(R.id.iv_ar_collection);
            cvParent = itemView.findViewById(R.id.cv_adapter_parent);
            tvName = itemView.findViewById(R.id.tv_ar_collection);
            ivDoneImg = itemView.findViewById(R.id.iv_ar_collection_checked);
            ivMandImg = itemView.findViewById(R.id.iv_ar_mand);
            tvDesc = itemView.findViewById(R.id.tvDesc);
        }
    }

    public void updateList(ArrayList<FSDynamicArrayList> list) {
        dynamicArrayLists = list;
        notifyDataSetChanged();

    }
}
