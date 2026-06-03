package com.product.sfa.KPIs.expiryalert;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.ColorUtil;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ItemExpiryAlertCustomerListAdapter extends RecyclerView.Adapter<ItemExpiryAlertCustomerListAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private ArrayList<CustomerDataModel> customer_list;
    LanguageManager languageManager;
    Animation fadeInAnimation;
    private Context cContext;

    public ItemExpiryAlertCustomerListAdapter(Context cContext, ArrayList<CustomerDataModel> customer_list) {
        this.cContext = cContext;
        this.customer_list = customer_list;
        languageManager = new LanguageManager(cContext);
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);

    }
    @Override
    public ItemExpiryAlertCustomerListAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.itemexpirycustomer_list_adapter, parent, false);
        return new ItemExpiryAlertCustomerListAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(ItemExpiryAlertCustomerListAdapter.ViewHolderCustomer holder, int position) {
        final CustomerDataModel model = customer_list.get(position);
        holder.customer_alphabet.setBackgroundTintList(ColorStateList.valueOf(ColorUtil.getColorFromHEXCOLORS(position)));
        holder.customer_code.setText(model.getCus_Code());
        Log.d("AdapterData", "Customer: " + model.getCus_Code() + " - " + model.getCus_Name());

        if(languageManager.getLang().equals("en")) {
            holder.customer_name.setText(model.getCus_Name());
            if (model.getCus_Name().length() > 0) {
                holder.customer_alphabet.setText(String.valueOf(model.getCus_Name().charAt(0)).toUpperCase());
            }
        }
        else{
            holder.customer_name.setText(model.getCusNameArabic());
            if (model.getCusNameArabic().length() > 0) {
                holder.customer_alphabet.setText(String.valueOf(model.getCusNameArabic().charAt(0)).toUpperCase());
            }

        }
        holder.cv_customer_detail.setOnClickListener(view -> {
            holder.cv_customer_detail.startAnimation(fadeInAnimation);
            Intent intent = new Intent(cContext, KPIItemExpiryAlertListActivity.class);
            intent.putExtra("customer_id", model.getCus_ID());
            cContext.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return customer_list.size();
    }
    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView customer_alphabet;
        TextView customer_name;
        TextView customer_code,tv_seq_no,tvScheduled,tvArea,tvType;
        ImageView ivDone;
        CardView cv_seqNo,cv_customer_detail;
        RelativeLayout rl_inner,rlBackground;
        ImageView ivInv,ivAR,ivOR;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            customer_alphabet = itemView.findViewById(R.id.tv_customer_alaphabet);
            customer_code = itemView.findViewById(R.id.tv_customer_id_profile);
            customer_name = itemView.findViewById(R.id.tv_customer_name_profile);
            cv_customer_detail = itemView.findViewById(R.id.cv_customer_detail_customer_list);
            tv_seq_no = itemView.findViewById(R.id.tv_seq_no);
            rlBackground= itemView.findViewById(R.id.rl_customer_icon_profile);


        }
    }

    public void updateList(ArrayList<CustomerDataModel> list) {
        customer_list = list;
        notifyDataSetChanged();

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}
