package com.product.sfa.lmd.customer.customeroperation.delivery.promotion;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.lmd.customer.customeroperation.delivery.promotion.promotiondetails.PromotionDetailsActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.promotion.PromotionListDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PromotinListAdapter extends RecyclerView.Adapter<PromotinListAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<PromotionListDataModel> promotionList;
    LanguageManager languageManager;
    Animation fadeInAnimation;

    public PromotinListAdapter(Context cContext, ArrayList<PromotionListDataModel> promotionList) {
        this.cContext = cContext;
        this.promotionList = promotionList;
        languageManager = new LanguageManager(cContext);
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);
    }
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.promotin_list_adapter, parent, false);
        return new ViewHolderCustomer(view);
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {

        final PromotionListDataModel model = promotionList.get(position);
        try {

            if (languageManager.getLang().equals("en")) {
                holder.tvPromotionDesc.setText(model.getPrmDescription());
            } else {
                holder.tvPromotionDesc.setText(model.getPrm_arabic_name());
            }
            holder.tvPromtionId.setText(model.getPrmNumber());
            //holder.customer_promotion.setText(String.valueOf(model.getType().charAt(0)).toUpperCase());
            if (model.getPrm_prt_id().toString().trim().equals("1")) {
                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                holder.customer_promotion.setBackgroundResource(R.drawable.fg);
            }
            if (model.getPrm_prt_id().toString().trim().equals("2")) {
                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                holder.customer_promotion.setBackgroundResource(R.drawable.pl);
            }
            if (model.getPrm_prt_id().toString().trim().equals("3")) {
                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                holder.customer_promotion.setBackgroundResource(R.drawable.al);
            }
            if (model.getPrm_prt_id().toString().trim().equals("4")) {
                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                holder.customer_promotion.setBackgroundResource(R.drawable.pl1);
            }
            if (model.getPrm_prt_id().toString().trim().equals("5")) {
                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                holder.customer_promotion.setBackgroundResource(R.drawable.al1);
            }

            if (model.getPrm_prt_id().toString().trim().equals("6")) {
                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                holder.customer_promotion.setBackgroundResource(R.drawable.plq);
            }
            if (model.getPrm_prt_id().toString().trim().equals("7")) {
                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                holder.customer_promotion.setBackgroundResource(R.drawable.alq);
            }
            holder.tvPromotionDate.setText(model.getPrmStartDate() + " " + cContext.getResources().getString(R.string.To) + " " + model.getPrmEndDate());

            holder.rlDetails.setOnClickListener(view -> {
                holder.rlDetails.startAnimation(fadeInAnimation);
                Intent intent = new Intent(cContext, PromotionDetailsActivity.class);
                intent.putExtra("prm_id", model.getPrmId());
                intent.putExtra("prm_number", model.getPrmNumber());
                intent.putExtra("prm_start_date", model.getPrmStartDate());
                intent.putExtra("prm_end_date", model.getPrmEndDate());
                intent.putExtra("prm_desc", model.getPrmDescription());
                intent.putExtra("prm_arabic_name", model.getPrm_arabic_name());
                intent.putExtra("prm_prt_id", model.getPrm_prt_id());
                cContext.startActivity(intent);
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public int getItemCount() {
        return promotionList.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvPromtionId,tvPromotionDesc,tvPromotionDate;
        CardView PromotionList;
        RelativeLayout rlDetails;
        Button customer_promotion;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            customer_promotion = itemView.findViewById(R.id.btn_customer_icon_profile);
            tvPromtionId = itemView.findViewById(R.id.tv_prm_id_promotion_list_adapter);
            tvPromotionDesc = itemView.findViewById(R.id.tv_prm_description_promotion_list_adapter);
            tvPromotionDate = itemView.findViewById(R.id.tv_prm_date_promotion_list_adapter);
            PromotionList = itemView.findViewById(R.id.cv_promotion_list_adapter);
            rlDetails = itemView.findViewById(R.id.rl_details_promotion_list);

        }

    }

}