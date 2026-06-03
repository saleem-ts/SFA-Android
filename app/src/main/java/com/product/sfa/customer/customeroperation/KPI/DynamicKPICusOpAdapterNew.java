package com.product.sfa.customer.customeroperation.KPI;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DynamicKPICusOpAdapterNew extends RecyclerView.Adapter<DynamicKPICusOpAdapterNew.MyViewHolder> {

    private List<DynamicArrayListCusInsight> dynamicArrayLists;
    private Context context;
    CustInsightDynamicListener listener;
    Animation fadeInAnimation;
    public DynamicKPICusOpAdapterNew(Context context, List<DynamicArrayListCusInsight> dynamicArrayLists) {
        this.dynamicArrayLists = dynamicArrayLists;
        this.context = context;
        listener = (CustInsightDynamicListener) context;
        fadeInAnimation= AnimationUtils.loadAnimation(context,R.anim.dim_and_restore);
    }


    @Override
    public DynamicKPICusOpAdapterNew.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_dynamic_kpi_home_adapter_new, parent, false);


        return new DynamicKPICusOpAdapterNew.MyViewHolder(view);
    }


    @Override
    public void onBindViewHolder(DynamicKPICusOpAdapterNew.@NonNull MyViewHolder holder, int position) {
        DynamicArrayListCusInsight list = dynamicArrayLists.get(position);
       // try
        {
            holder.tvName.setText(list.getFnName());
            holder.tvCount.setText(list.getCount());
            String amount =" ";
            if (list.getAmount() != null) {
                amount= String.valueOf(list.getAmount());
            } else {
            amount ="0";
            }
            holder.tvAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(amount)));
            holder.iv_img.setImageDrawable(context.getResources().getDrawable(list.getImg()));
            holder.icon_bg.setBackground(context.getResources().getDrawable(list.getBg()));

            if (!list.isEnable()) {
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
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
////            showAlertDialog(context.getResources().getString(R.string.alert), fullMessage, context.getResources().getString(R.string.ok), "", "","");
//        }
    }

    @Override
    public int getItemCount() {
        return dynamicArrayLists.size();
    }
//    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
//        new CustomAlertDialog.Builder()
//                .with(context)
//                .setTitle(title)
//                .setDescription(description)
//                .setPositiveButtonText(positiveBtn)
//                .setNegativeButtonText(negativeBtn)
//                .setSupplementValues(supplementaryValues)
//                .setTag(tag)
//                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
//                .isCancelable(false)
//                .show();
//    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView iv_img;
        RelativeLayout cvParent;
        TextView tvName;
        TextView tvCount,tvAmount;
        LinearLayout icon_bg;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            iv_img = itemView.findViewById(R.id.iv_sales_invoices1);
            cvParent = itemView.findViewById(R.id.cv_sales_invoices_last_visit);
            tvName = itemView.findViewById(R.id.tv_sales_invoices1);
            tvCount = itemView.findViewById(R.id.tv_sales_count_LV_KPI_cusOp);
            tvAmount = itemView.findViewById(R.id.txt_amount);
            icon_bg = itemView.findViewById(R.id.icon_bg);
        }

    }
    public void updateList(ArrayList<DynamicArrayListCusInsight> list) {
        dynamicArrayLists = list;
        notifyDataSetChanged();
    }
}
