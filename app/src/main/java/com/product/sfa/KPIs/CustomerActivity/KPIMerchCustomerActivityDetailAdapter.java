package com.product.sfa.KPIs.CustomerActivity;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class KPIMerchCustomerActivityDetailAdapter extends RecyclerView.Adapter<KPIMerchCustomerActivityDetailAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<CustomerActivityArrayList> CusList;
    String frompage,taskId;
    LanguageManager languageManager;


    public KPIMerchCustomerActivityDetailAdapter(Context cContext, ArrayList<CustomerActivityArrayList> collectionList,String frompage,String taskId) {
        this.cContext = cContext;
        this.CusList = collectionList;
        this.frompage=frompage;
        this.taskId=taskId;
        languageManager = new LanguageManager(cContext);

    }


    @NonNull
    @NotNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_kpi_customeractivity_detail, parent, false);
        return new ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {

        final CustomerActivityArrayList model = CusList.get(position);
        holder.tvTask.setText(model.getCad_Name());
        holder.tvType.setText(model.getCad_Type());
        holder.tvDueDate.setText(model.getCad_DueDate());

        if(model.getStatus().equals("Completed")){
            holder.ivTick.setVisibility(View.VISIBLE);
        }else {
            holder.ivTick.setVisibility(View.INVISIBLE);
        }
        holder.rlParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(model.getStatus().equals("Completed")){
                    IntentToDetail(position);
                }
            }
        });

    }

    @Override
    public int getItemCount() {
        return CusList.size();
    }
    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvTask,tvType,tvDueDate;
        ImageView ivTick;
        RelativeLayout rlParent;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvTask = itemView.findViewById(R.id.tv_task_customer_activity_adapter);
            tvType = itemView.findViewById(R.id.tv_type_customer_activity_adapter);
            tvDueDate = itemView.findViewById(R.id.tv_due_date_customer_activity_adapter);
            ivTick = itemView.findViewById(R.id.iv_done_loadin_adapter);
            rlParent = itemView.findViewById(R.id.rl_customer_activity_adapter);

        }
    }
    public void upDateList(ArrayList<CustomerActivityArrayList> list) {

        CusList = list;
        notifyDataSetChanged();
    }
    public  void IntentToDetail(int pos){
        final CustomerActivityArrayList model = CusList.get(pos);
        Intent intent = new Intent(cContext, KPIMerchCheckpointDetailActivity.class);
        intent.putExtra("taskId", taskId);
        intent.putExtra("fromPage", frompage);
        intent.putExtra("cad_id", model.getCad_ID());
        intent.putExtra("ref_image", model.getCapture_image());
        cContext.startActivity(intent);

    }

}
