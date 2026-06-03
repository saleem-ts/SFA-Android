package com.product.sfa.actionhistory.ahAsset;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.FieldServiceActionHistory.FSDynamicArrayList;
import com.product.sfa.actionhistory.FieldServiceActionHistory.FSDynamicListener;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.List;

public class AHAssetDynamicAdapter extends RecyclerView.Adapter<AHAssetDynamicAdapter.MyViewHolder>{
    private List<FSDynamicArrayList> dynamicArrayLists;
    private Context context;
    private String fromPage;
    FSDynamicListener listener;
    int viewHeight, viewWidth;

    public AHAssetDynamicAdapter(Context context, List<FSDynamicArrayList> dynamicArrayLists) {
        this.dynamicArrayLists = dynamicArrayLists;
        this.context = context;
        listener = (FSDynamicListener) context;
    }

    @Override
    public AHAssetDynamicAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adaptor_ah_asset_dynamic, parent, false);

        return new AHAssetDynamicAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(AHAssetDynamicAdapter.@NonNull MyViewHolder holder, int position) {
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
