package com.product.sfa.startdayenddayprocess;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.product.sfa.R;


import java.util.ArrayList;

public class StartDayAdapter extends RecyclerView.Adapter<StartDayAdapter.ViewHolderItem> {

    Context mContext;
    ArrayList<StartDayArrayList> checkLst;

    public StartDayAdapter(Context cContext,ArrayList<StartDayArrayList> checkLst){
        this.mContext = cContext;
        this.checkLst = checkLst;
    }

    @NonNull
    @Override
    public ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.start_day_adapter, parent, false);
            return new StartDayAdapter.ViewHolderItem(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderItem holder, int position) {
        StartDayArrayList model = checkLst.get(position);
        holder.tvCkeckList.setText(model.getRoutineCheckList());
        if(model.getSelect()){
            holder.ivCheckBox.setImageResource(R.drawable.selected);
        }else {
            holder.ivCheckBox.setImageResource(R.drawable.unselected);
        }

        holder.ivCheckBox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            if(model.getSelect()) {
                model.setSelect(false);
            }else{
                model.setSelect(true);
            }
                notifyItemChanged(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return checkLst.size();
    }

    public class ViewHolderItem extends RecyclerView.ViewHolder{
        TextView tvCkeckList;
        ImageView ivCheckBox;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);
                tvCkeckList = itemView.findViewById(R.id.tv_routine_checkups_start_day_adapter);
                ivCheckBox = itemView.findViewById(R.id.iv_checkbox_start_day_adapter);
        }
    }
}