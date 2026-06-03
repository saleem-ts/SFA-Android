package com.product.sfa.customer.newCustomerList;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ScheduledSeviceJobCustomerDetail extends RecyclerView.Adapter<ScheduledSeviceJobCustomerDetail.ViewHolderCustomer>
        implements CustomAlertDialog.OnAlertButtonClickListeners {

    private static final String TAG = "RecyclerViewAdapter";
    private Context cContext;
    private ArrayList<ScheduleServicejobArrayList> prev_list;
    String cus_id, transcation_id, cus_name;
    LanguageManager languageManager;
    Animation fadeInAnimation;
    String address;

    public ScheduledSeviceJobCustomerDetail(Context cContext, ArrayList<ScheduleServicejobArrayList> prev_list) {
        this.cContext = cContext;
        this.prev_list = prev_list;
        this.cus_id = cus_id;
//        this.transcation_id = transaction_id;
        languageManager = new LanguageManager(cContext);
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);

    }
    @Override
    public ScheduledSeviceJobCustomerDetail.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_scheduled_service_jobs_cus_detail, parent, false);
        return new ScheduledSeviceJobCustomerDetail.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(ViewHolderCustomer holder, int position) {
        ScheduleServicejobArrayList list = prev_list.get(position);
        holder.tvcomplaint.setText(cContext.getResources().getString(R.string.Complaint)+" "+list.getReq_id());
        if(languageManager.getLang().equals("en")) {
            holder.tvComplaintTitle.setText(list.getComplaintTitle());
            String assetText = list.getAssetCode() + " • "
                    + list.getAssetName() + " • "
                    + cContext.getResources().getString(R.string.Serial_) + list.getAssetSerialNo();
            holder.tvAsset.setText(assetText);

            holder.tvInstructions.setText(list.getBackendInstruction());
            holder.tvComplaintType.setText(list.getComplaint());

        }else{
            holder.tvComplaintTitle.setText(list.getComplaintTitleAr());
            String assetText = list.getAssetCode() + " • "
                    + list.getAssetNameAR() + " • "
                    + cContext.getResources().getString(R.string.Serial_) + list.getAssetSerialNo();
            holder.tvAsset.setText(assetText);

            holder.tvInstructions.setText(list.getBackendInstructionAr());
            holder.tvComplaintType.setText(list.getComplaintTypeAr());
        }


        holder.tvRequiredParts.setText(list.getTotalRequiredParts()+" SKU'S");

    }

    @Override
    public int getItemCount() {

        return prev_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvComplaintTitle,tvComplaintType,tvAsset,tvInstructions,tvRequiredParts,tvcomplaint;

        public ViewHolderCustomer(View view) {
            super(view);
            tvComplaintTitle = itemView.findViewById(R.id.tvTitle);
            tvComplaintType = itemView.findViewById(R.id.tvComplaintType);
            tvAsset = itemView.findViewById(R.id.tvAsset);
            tvInstructions = itemView.findViewById(R.id.tvComments);
            tvRequiredParts = itemView.findViewById(R.id.tvSku);
            tvcomplaint = itemView.findViewById(R.id.tvComplaintId);
        }
    }
    public void updateList(ArrayList<ScheduleServicejobArrayList> updatedList){
        this.prev_list = updatedList;
        notifyDataSetChanged();
    }
}
