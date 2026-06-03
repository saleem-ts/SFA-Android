package com.product.sfa.KPIs.orderstatus;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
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
import com.product.sfa.customer.customerlist.CustomerListListener;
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
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class RouteCustomersListnewAdapter extends RecyclerView.Adapter<RouteCustomersListnewAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {

    private static final String TAG = "RecyclerViewAdapter";
    private Context cContext;
    private ArrayList<CustomerDataModel> customer_list;
    String cus_id, transcation_id, cus_name;
    CustomerListListener listener;
    LanguageManager languageManager;
    Animation fadeInAnimation;

    public RouteCustomersListnewAdapter(Context cContext, ArrayList<CustomerDataModel> customer_list,
                                        String cus_id, String transaction_id) {
        this.cContext = cContext;
        this.customer_list = customer_list;
        this.cus_id = cus_id;
        this.transcation_id = transaction_id;
        this.listener = (CustomerListListener) cContext;
        languageManager = new LanguageManager(cContext);
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
        AreaListTableAdapter.init(cContext);
        TypeListTableAdapter.init(cContext);
        CustomerTableAdapter.init(cContext);
        CustomerSequenceTableAdapter.init(cContext);
        InvoiceHeaderTableAdapter.init(cContext);
        ARCollectionHeaderTableAdapter.init(cContext);
        NewCollectionHeaderTableAdapter.init(cContext);
    }

    @NotNull
    @Override
    public RouteCustomersListnewAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.routecustomer_list_adapter, parent, false);
        return new RouteCustomersListnewAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NotNull RouteCustomersListnewAdapter.@NonNull ViewHolderCustomer holder, int position) {


        final CustomerDataModel model = customer_list.get(position);
        holder.customer_alphabet.setBackgroundTintList(ColorStateList.valueOf(ColorUtil.getColorFromHEXCOLORS(position)));
        //if(CustomerTableAdapter.getCusIsScheduled(model.getCus_ID()).equals("Y")){
        if(model.getIsScheduled().equals("Y")){
            holder.tvScheduled.setText(cContext.getResources().getString(R.string.scheduled));
        }
        else {
            holder.tvScheduled.setText(cContext.getResources().getString(R.string.Unscheduled));
        }
        if(languageManager.getLang().equals("en")) {
//            holder.tvArea.setText(AreaListTableAdapter.getCusArea(model.getCus_area()));
            //holder.tvType.setText(TypeListTableAdapter.getCusType(model.getCus_type()));
            holder.tvArea.setText(model.getCus_area_name());
            holder.tvType.setText(model.getCus_type_name());
            holder.customer_name.setText(model.getCus_Name());
            holder.customer_code.setText(model.getCus_Code());
            if (model.getCus_Name().length() > 0) {
                holder.customer_alphabet.setText(String.valueOf(model.getCus_Name().charAt(0)).toUpperCase());
            }
        }
        else{
            holder.customer_name.setText(model.getCusNameArabic());
            holder.tvArea.setText(AreaListTableAdapter.getCusAreaArabic(model.getCus_area()));
            holder.tvType.setText(model.getCus_type_name());
            holder.customer_code.setText(model.getCus_Code());
            if (model.getCusNameArabic().length() > 0) {
                holder.customer_alphabet.setText(String.valueOf(model.getCusNameArabic().charAt(0)).toUpperCase());
            }

        }
        holder.cv_customer_detail.setOnClickListener(view -> {
            holder.cv_customer_detail.startAnimation(fadeInAnimation);
            Intent intent = new Intent();
            intent.putExtra("customer_Code", model.getCus_Code());
            intent.putExtra("customer_Name", model.getCus_Name());

            // set the result and close the activity
            ((Activity) view.getContext()).setResult(Activity.RESULT_OK, intent);
            ((Activity) view.getContext()).finish();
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
            rl_inner = itemView.findViewById(R.id.rel_innerparent);
            ivDone = itemView.findViewById(R.id.iv_done_customer_list_adapter);
            tv_seq_no = itemView.findViewById(R.id.tv_seq_no);
            tvScheduled = itemView.findViewById(R.id.tv_customer_scheduled_profile);
            tvType = itemView.findViewById(R.id.tv_customer_type_profile);
            tvArea= itemView.findViewById(R.id.tv_customer_area_profile);
            rlBackground= itemView.findViewById(R.id.rl_customer_icon_profile);
            ivInv= itemView.findViewById(R.id.iv_INV);
            ivAR= itemView.findViewById(R.id.iv_AR);
            ivOR= itemView.findViewById(R.id.iv_OR);

//            cv_seqNo = itemView.findViewById(R.id.cv_seqNo);

        }
    }

    public void updateList(ArrayList<CustomerDataModel> list) {
        customer_list = list;
        notifyDataSetChanged();

    }
}
