package com.product.sfa.actionhistory.AHCustomerActivity;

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
import com.product.sfa.merchandisingothers.customerActivity.CustomerTaskDataModel;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHCustomerActivityDetailAdapter extends RecyclerView.Adapter<AHCustomerActivityDetailAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<AHCustomerActivityDataModel> CusList;
    String fromPage;
    String transaction_id;
    String customer_id;
    LanguageManager languageManager;


    public AHCustomerActivityDetailAdapter(Context cContext, ArrayList<AHCustomerActivityDataModel> collectionList) {
        this.cContext = cContext;
        this.CusList = collectionList;
        languageManager = new LanguageManager(cContext);

    }
    @Override
    public AHCustomerActivityDetailAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int ViewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_customer_activity_ah_detail, parent, false);
        return new AHCustomerActivityDetailAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(ViewHolderCustomer holder, int position) {
        final AHCustomerActivityDataModel model = CusList.get(position);
        holder.tvDueDate.setText(model.getCad_DueDate());
        holder.tvTask.setText(model.getCad_Name());
        holder.tvType.setText(model.getCad_Type());
       String status=model.getCadStatus();
       if(status.equals("Y")){
           holder.ivTick.setVisibility(View.VISIBLE);
       }else{
           holder.ivTick.setVisibility(View.GONE);

       }
        holder.rlParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(status.equals("Y")) {
                    Intent intent = new Intent(cContext, AHCustomerActivityImageActivity.class);
                    intent.putExtra("endDate", model.getCad_DueDate());
                    intent.putExtra("cadid", model.getCad_Id());
                    cContext.startActivity(intent);
                }
            }  });
    }


    @Override
    public int getItemCount() {

        return CusList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvTask,tvType,tvDueDate;
        ImageView ivTick;
        RelativeLayout rlParent;
        public ViewHolderCustomer(View itemView) {
            super(itemView);
            tvTask = itemView.findViewById(R.id.tv_task_customer_activity_adapter);
            tvType = itemView.findViewById(R.id.tv_type_customer_activity_adapter);
            tvDueDate = itemView.findViewById(R.id.tv_due_date_customer_activity_adapter);
            ivTick = itemView.findViewById(R.id.iv_done_loadin_adapter);
            rlParent = itemView.findViewById(R.id.rl_customer_activity_adapter);
        }
    }
}
