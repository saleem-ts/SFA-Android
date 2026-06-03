package com.product.sfa.KPIs.activecoupons;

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

import com.product.sfa.KPIs.RouteCustomers.RouteCustomersListAdapter;
import com.product.sfa.R;
import com.product.sfa.customer.customerlist.CustomerListListener;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerActiveCouponDetailsActivity;
import com.product.sfa.customer.customeroperation.customerprofile.CustomerProfileActivity;
import com.product.sfa.utils.ColorUtil;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.AreaListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerSequenceTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.TypeListTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ActivecouponcustomersAdapter extends RecyclerView.Adapter<ActivecouponcustomersAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<CustomerDataModel> customer_list;
    LanguageManager languageManager;
    Animation fadeInAnimation;
    private Context cContext;

    public ActivecouponcustomersAdapter(Context cContext, ArrayList<CustomerDataModel> customer_list) {
        this.cContext = cContext;
        this.customer_list = customer_list;
        languageManager = new LanguageManager(cContext);
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);

    }
    @Override
    public ActivecouponcustomersAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activecouponcustomer_list_adapter, parent, false);
        return new ActivecouponcustomersAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(ActivecouponcustomersAdapter.ViewHolderCustomer holder, int position) {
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
            Intent intent = new Intent(cContext, ActiveCouponsDetailActivity.class );
            intent.putExtra("customer_id", model.getCus_ID());
            intent.putExtra("customer_code", model.getCus_Code());
            intent.putExtra("customer_name", model.getCus_Name());
            cContext.startActivity(intent);

        });
    }

    @Override
    public int getItemCount() {
        return customer_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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


//            cv_seqNo = itemView.findViewById(R.id.cv_seqNo);

        }
    }

    public void updateList(ArrayList<CustomerDataModel> list) {
        customer_list = list;
        notifyDataSetChanged();

    }
}
