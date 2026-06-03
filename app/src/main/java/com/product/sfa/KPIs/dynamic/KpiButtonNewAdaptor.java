package com.product.sfa.KPIs.dynamic;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.Dynamic.DynamicListener;

import java.util.ArrayList;
import java.util.List;

public class KpiButtonNewAdaptor extends RecyclerView.Adapter<KpiButtonNewAdaptor.MyViewHolder>{
    private List<ButtonArrayList> dynamicArrayLists;
    private Context context;
    DynamicListener listener;
    Animation fadeInAnimation;

    public KpiButtonNewAdaptor(Context context, List<ButtonArrayList> dynamicArrayLists) {
        this.dynamicArrayLists = dynamicArrayLists;
        this.context = context;
        listener = (DynamicListener) context;
        fadeInAnimation = AnimationUtils.loadAnimation(context, R.anim.dim_and_restore);
    }
    @NonNull
    @Override
    public KpiButtonNewAdaptor.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adaptor_dynamic_kpi_new, parent, false);

        return new KpiButtonNewAdaptor.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull KpiButtonNewAdaptor.MyViewHolder holder, int position) {
        ButtonArrayList list = dynamicArrayLists.get(position);
        holder.tvName.setText(list.getFnName());
        holder.iv_img.setImageDrawable(context.getResources().getDrawable(list.getImg()));
        holder.rl_card.setBackground(context.getResources().getDrawable(list.getBgColor()));

        if (!list.isEnable) {
            holder.cvParent.setEnabled(false);
            holder.cvParent.setAlpha(0.5f);
        } else {
            holder.cvParent.setEnabled(true);
            holder.cvParent.setAlpha(1f);
        }

        holder.cvParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                holder.cvParent.startAnimation(fadeInAnimation);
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
        RelativeLayout cvParent,rl_card;
        TextView tvName;


        public MyViewHolder(@org.checkerframework.checker.nullness.qual.NonNull View itemView) {
            super(itemView);
            iv_img = itemView.findViewById(R.id.iv_card_1);
            cvParent = itemView.findViewById(R.id.cvParent);
            tvName = itemView.findViewById(R.id.tv_card_1);
            rl_card = itemView.findViewById(R.id.rl_card);


        }
    }

    public void updateList(ArrayList<ButtonArrayList> list) {
        dynamicArrayLists = list;
        notifyDataSetChanged();

    }
}
