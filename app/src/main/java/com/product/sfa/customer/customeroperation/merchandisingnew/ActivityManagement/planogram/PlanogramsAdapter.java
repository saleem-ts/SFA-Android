package com.product.sfa.customer.customeroperation.merchandisingnew.ActivityManagement.planogram;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

//import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PlanogramsAdapter extends RecyclerView.Adapter<PlanogramsAdapter.MyViewHolder> {

    private ArrayList<PlanogramsDataModel> arrayList;
    private Context context;
    String transaction_id,customer_id;


    public PlanogramsAdapter(Context context, ArrayList<PlanogramsDataModel> arrayList,String transaction_id,String customer_id) {
        this.arrayList = arrayList;
        this.context = context;
        this.transaction_id = transaction_id;
        this.customer_id = customer_id;

    }

//    @NonNull
    @Override
    public PlanogramsAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.planograms_adapter, parent, false);
        return new PlanogramsAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(PlanogramsAdapter.@NonNull MyViewHolder holder, int position) {
        try {
            final PlanogramsDataModel model = arrayList.get(position);
            holder.tvPlgCode.setText(model.getPlg_Code());
            holder.tvPlgName.setText(model.getPlg_Name());
            if (model.getStatus().equals("Y")) {
                holder.ivTick.setVisibility(View.VISIBLE);
            }
//            holder.rlParent.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    Intent intent =  new Intent(context, PlanogramCompletedDetailActivity.class);
//                    intent.putExtra("PlgCode",model.getPlg_Code());
//                    intent.putExtra("PlgName",model.getPlg_Name());
//                    intent.putExtra("CusId",model.getCus_Id());
//                    intent.putExtra("PlgId",model.getPlg_ID());
//                    intent.putExtra("PlgImg",model.getPlg_Img());
//                    intent.putExtra("transaction_id",transaction_id);
//                    intent.putExtra("status",model.getStatus());
//
//                    context.startActivity(intent);
//                }
//            });
//        }
//        else {
            holder.rlParent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, PlanogramDetailActivity.class);
                    intent.putExtra("PlgCode", model.getPlg_Code());
                    intent.putExtra("PlgName", model.getPlg_Name());
                    intent.putExtra("PlgId", model.getPlg_ID());
                    intent.putExtra("PlgImg", model.getPlg_Img());
                    intent.putExtra("PltImg", model.getPlt_Img());
                    intent.putExtra("Status", model.getStatus());
                    intent.putExtra("Remarks", model.getPlt_Remarks());
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("customer_id", customer_id);

                    context.startActivity(intent);
                }
            });
//        }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(context.getResources().getString(R.string.alert), fullMessage, context.getResources().getString(R.string.ok), "", "","");
        }


    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(context)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }



    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvPlgCode,tvPlgName;
        RelativeLayout rlParent;
        ImageView ivTick;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvPlgCode= itemView.findViewById(R.id.tv_plg_code);
            tvPlgName= itemView.findViewById(R.id.tv_plg_name);
            rlParent= itemView.findViewById(R.id.rl_Parent);
            ivTick= itemView.findViewById(R.id.iv_sh_tick);

        }
    }

    public void updateList(ArrayList<PlanogramsDataModel> list) {
        arrayList = list;
        notifyDataSetChanged();

    }
}
