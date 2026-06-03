package com.product.sfa.newHome;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartDayArrayList;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class RoutineCheckupAdapter extends RecyclerView.Adapter<RoutineCheckupAdapter.ViewHolderItem> {

    Context mContext;
    ArrayList<StartDayArrayList> checkLst;

    public RoutineCheckupAdapter(Context cContext, ArrayList<StartDayArrayList> checkLst){
        this.mContext = cContext;
        this.checkLst = checkLst;
    }


    @Override
    public ViewHolderItem onCreateViewHolder( ViewGroup parent, int viewType) {
        View view;
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.routine_adapter, parent, false);
            return new RoutineCheckupAdapter.ViewHolderItem(view);
    }

    @Override
    public void onBindViewHolder( ViewHolderItem holder, int position) {
        try{
        StartDayArrayList model = checkLst.get(position);
        holder.tvCkeckList.setText(model.getRoutineCheckList());
        if(model.getSelect()){
            holder.ivCheckBox.setImageResource(R.drawable.selected);
        }else {
            holder.ivCheckBox.setImageResource(R.drawable.unselected);
        }

        holder.rlparent.setOnClickListener(new View.OnClickListener() {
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
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }

    @Override
    public int getItemCount() {
        return checkLst.size();
    }

    public class ViewHolderItem extends RecyclerView.ViewHolder{
        TextView tvCkeckList;
        ImageView ivCheckBox;
        RelativeLayout rlparent;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);
                tvCkeckList = itemView.findViewById(R.id.tv_routine_checkups_start_day_adapter);
                ivCheckBox = itemView.findViewById(R.id.iv_checkbox_start_day_adapter);
                rlparent = itemView.findViewById(R.id.rel_start_day_adapter);
        }
    }
}