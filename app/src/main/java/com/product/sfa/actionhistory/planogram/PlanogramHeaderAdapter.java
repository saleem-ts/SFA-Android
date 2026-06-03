package com.product.sfa.actionhistory.planogram;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.merchandisingnew.ActivityManagement.planogram.PlanogramsDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class PlanogramHeaderAdapter extends RecyclerView.Adapter<PlanogramHeaderAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<PlanogramsDataModel> item_list;
    public PlanogramHeaderAdapter(Context cContext, ArrayList<PlanogramsDataModel> item_list) {
        this.cContext = cContext;
        this.item_list = item_list;
    }
    @Override
    public PlanogramHeaderAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.planograms_ah_adapter, parent, false);
        return new PlanogramHeaderAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(PlanogramHeaderAdapter.ViewHolderCustomer holder, int position) {
        final PlanogramsDataModel model = item_list.get(position);
        holder.tvPlgCode.setText(model.getPlg_Code());
        holder.tvPlgName.setText(model.getPlg_Name());
        holder.tvCusCode.setText(model.getCus_Code());
        holder.tvCusName.setText(model.getCus_Name());
        holder.tvDate.setText(model.getDate());
        holder.rlParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(cContext, AHPlanogramDetailActivity.class);
                intent.putExtra("PlgId", model.getPlg_ID());
                intent.putExtra("cus_ID", model.getCus_Id());
                intent.putExtra("PlgCode", model.getPlg_Code());
                intent.putExtra("PlgName", model.getPlg_Name());
                intent.putExtra("remarks", model.getRemarks());
                intent.putExtra("PlgImg", model.getPlg_Img());
                intent.putExtra("PltImg", model.getHeaderImage());
                cContext.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }
    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvPlgCode,tvPlgName,tvCusCode,tvCusName,tvDate;
        RelativeLayout rlParent;
        ImageView ivTick;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvPlgCode= itemView.findViewById(R.id.tv_plg_code);
            tvPlgName= itemView.findViewById(R.id.tv_plg_name);
            tvCusCode= itemView.findViewById(R.id.tv_customer_code);
            tvCusName= itemView.findViewById(R.id.tv_customer_name);
            tvDate= itemView.findViewById(R.id.tv_sh_date_adapter);
            rlParent= itemView.findViewById(R.id.rl_Parent);
            ivTick= itemView.findViewById(R.id.iv_sh_tick);

        }
    }

    public void updateList(ArrayList<PlanogramsDataModel> list) {
        item_list = list;
        notifyDataSetChanged();

    }
}
