package com.product.sfa.customer.customerlist;

//import androidx.annotation.NonNull;
//import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.NoTransactionReasonForSequenceoverride;
import com.product.sfa.customer.customeroperation.CustomerOperationActivity;
import com.product.sfa.customer.customeroperation.Dynamic.CustomerOperationDynamicActivity;
import com.product.sfa.customer.customeroperation.customerprofile.CustomerProfileActivity;
import com.product.sfa.customer.newCustomerList.CustomerDetailNewActivity;
import com.product.sfa.lmd.customer.customeroperation.CusOperationsDynamicActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.ColorUtil;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.AreaListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerSequenceTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.TypeListTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class CustomerListAdapter extends RecyclerView.Adapter<CustomerListAdapter.ViewHolderCustomer>
        implements CustomAlertDialog.OnAlertButtonClickListeners {

    private static final String TAG = "RecyclerViewAdapter";
    private Context cContext;
    private ArrayList<CustomerDataModel> customer_list;
    String cus_id, transcation_id, cus_name;
    CustomerListListener listener;
    LanguageManager languageManager;
    Animation fadeInAnimation;

    public CustomerListAdapter(Context cContext, ArrayList<CustomerDataModel> customer_list,
                               String cus_id, String transaction_id) {
        this.cContext = cContext;
        this.customer_list = customer_list;
        this.cus_id = cus_id;
        this.transcation_id = transaction_id;
        this.listener = (CustomerListListener) cContext;
        languageManager = new LanguageManager(cContext);
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);
        AreaListTableAdapter.init(cContext);
        TypeListTableAdapter.init(cContext);
        CustomerTableAdapter.init(cContext);
        CustomerSequenceTableAdapter.init(cContext);
        InvoiceHeaderTableAdapter.init(cContext);
        ARCollectionHeaderTableAdapter.init(cContext);
        NewCollectionHeaderTableAdapter.init(cContext);
    }


    //@NonNull
    @Override
    public CustomerListAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_list_adapter, parent, false);
        return new ViewHolderCustomer(view);

    }

   // @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder( CustomerListAdapter.ViewHolderCustomer holder, int position) {

        final CustomerDataModel model = customer_list.get(position);
        holder.customer_alphabet.setBackgroundTintList(ColorStateList.valueOf(ColorUtil.getColorFromHEXCOLORS(position)));
        //if(CustomerTableAdapter.getCusIsScheduled(model.getCus_ID()).equals("Y")){
        if(model.getIsScheduled().equals("Y")){
            holder.tvScheduled.setText(cContext.getResources().getString(R.string.scheduled));
            holder.rlBackground.setBackground(cContext.getDrawable(R.drawable.schedule));
        }
        else {
            holder.tvScheduled.setText(cContext.getResources().getString(R.string.Unscheduled));
            holder.rlBackground.setBackground(cContext.getDrawable(R.drawable.button_customer_icon));
            holder.tv_seq_no.setVisibility(View.GONE);

        }
        if(model.getCus_area_name().equals("")){
            holder.divider.setVisibility(View.GONE);
        }
        else {
            holder.divider.setVisibility(View.VISIBLE);

        }
        if(model.getCus_type_name().equals("")){
            holder.divider1.setVisibility(View.GONE);
        }
        else {
            holder.divider1.setVisibility(View.VISIBLE);

        }
        if(languageManager.getLang().equals("en")) {
            //holder.tvArea.setText(AreaListTableAdapter.getCusArea(model.getCus_area()));
            //holder.tvType.setText(TypeListTableAdapter.getCusType(model.getCus_type()));
            holder.tvArea.setText(model.getCus_area_name());
            holder.tvType.setText(model.getCus_type_name());
            holder.customer_name.setText(model.getCus_Name());
            if (model.getCus_Name().length() > 0) {
                holder.customer_alphabet.setText(String.valueOf(model.getCus_Name().charAt(0)).toUpperCase());
            }
        }else if (languageManager.getLang().equals("ar")){
            holder.tvArea.setText(AreaListTableAdapter.getCusAreaArabic(model.getCus_area()));
            //holder.tvType.setText(TypeListTableAdapter.getCusTypeArabic(model.getCus_type()));
//            holder.tvArea.setText(model.getCus_area_name());
            holder.tvType.setText(model.getCus_type_name());
            holder.customer_name.setText(model.getCusNameArabic());
            if (model.getCusNameArabic().length() > 0) {
                holder.customer_alphabet.setText(String.valueOf(model.getCusNameArabic().charAt(0)).toUpperCase());
            }
        }
        holder.customer_id.setText(model.getCus_Code());
        //String flag = CustomerVisitStatusTableAdapter.getSingleExitStatus(model.getCus_ID());
        if (model.getCus_end_status().equals("Y")) {
            holder.ivDone.setVisibility(View.VISIBLE);
        }
        else {
            holder.ivDone.setVisibility(View.GONE);
        }
        holder.customer_alphabet.setOnClickListener(v -> {
            Intent intent = new Intent(cContext, CustomerProfileActivity.class);
            intent.putExtra("customer_id", model.getCus_ID());
            cContext.startActivity(intent);
        });
        holder.cv_customer_detail.setOnClickListener(view -> {
            holder.cv_customer_detail.startAnimation(fadeInAnimation);
            if (cus_id.equals("0")) {
                if (LoginSharedPref.getRouteType().equals("DO")){
                    Intent intent = new Intent(cContext, CusOperationsDynamicActivity.class);
                    intent.putExtra("customer_id", model.getCus_ID());
                    intent.putExtra("customer_code", model.getCus_Code());
                    intent.putExtra("customer_name", model.getCus_Name());
                    intent.putExtra("customer_arabic", model.getCusNameArabic());
                    intent.putExtra("transaction_count", model.getTransaction_count());
                    intent.putExtra("transaction_id", transcation_id);
                    cContext.startActivity(intent);
                }else{
                    Intent intent = new Intent(cContext, CustomerOperationDynamicActivity.class);
                    intent.putExtra("customer_id", model.getCus_ID());
                    intent.putExtra("customer_code", model.getCus_Code());
                    intent.putExtra("customer_name", model.getCus_Name());
                    intent.putExtra("customer_arabic", model.getCusNameArabic());
                    intent.putExtra("transaction_count", model.getTransaction_count());
                    intent.putExtra("transaction_id", transcation_id);
                    cContext.startActivity(intent);
                }
            } else {
                if (cus_id.equals(model.getCus_ID())) {

//                    //    if (isCreditOk(position)) {
//                    Intent intent = new Intent(cContext, CustomerOperationDynamicActivity.class);
//                    intent.putExtra("customer_id", model.getCus_ID());
//                    intent.putExtra("customer_code", model.getCus_Code());
//                    intent.putExtra("customer_name", model.getCus_Name());
//                    intent.putExtra("customer_arabic", model.getCusNameArabic());
//                    intent.putExtra("transaction_count", model.getTransaction_count());
//                    intent.putExtra("transaction_id", transcation_id);
//                    cContext.startActivity(intent);
//                    //      }else{
//
//                    //       }
                    if (LoginSharedPref.getRouteType().equals("DO")){
                        Intent intent = new Intent(cContext, CusOperationsDynamicActivity.class);
                        intent.putExtra("customer_id", model.getCus_ID());
                        intent.putExtra("customer_code", model.getCus_Code());
                        intent.putExtra("customer_name", model.getCus_Name());
                        intent.putExtra("customer_arabic", model.getCusNameArabic());
                        intent.putExtra("transaction_count", model.getTransaction_count());
                        intent.putExtra("transaction_id", transcation_id);
                        cContext.startActivity(intent);
                    }else{
                        Intent intent = new Intent(cContext, CustomerDetailNewActivity.class);
                        intent.putExtra("customer_id", model.getCus_ID());
                        intent.putExtra("customer_code", model.getCus_Code());
                        intent.putExtra("customer_name", model.getCus_Name());
                        intent.putExtra("customer_arabic", model.getCusNameArabic());
                        intent.putExtra("transaction_count", model.getTransaction_count());
                        intent.putExtra("transaction_id", transcation_id);
                        cContext.startActivity(intent);
                    }

                } else {
                    new CustomAlertDialog.Builder()
                            .with(cContext)
                            .setTitle(cContext.getResources().getString(R.string.alert))
                            .setDescription(cus_name + " - " + cContext.getResources().getString(R.string.is_in_progress))
                            .setPositiveButtonText(cContext.getResources().getString(R.string.ok))
                            .setTag("")
                            .setListener(this)
                            .isCancelable(false)
                            .show();
                }
            }

        });
        if (cus_id.equals(model.getCus_ID())) {
            if(languageManager.getLang().equals("en")) {
                cus_name = model.getCus_Name();
            }
            else {
                cus_name = model.getCusNameArabic();
            }
            holder.rl_inner.setBackgroundColor(cContext.getResources().getColor(R.color.customer_list));
        } else {
            holder.rl_inner.setBackgroundColor(cContext.getResources().getColor(R.color.white_one));
        }
        if(model.getVisit_seqNo().length() > 0) {
            holder.tv_seq_no.setVisibility(View.VISIBLE);
            if(model.getVisit_seqNo().equals("0")) {
                holder.tv_seq_no.setVisibility(View.GONE);
            }
            else
            {
                holder.tv_seq_no.setText(model.getVisit_seqNo());
            }
        }else{
            holder.tv_seq_no.setVisibility(View.GONE);
        }

//        if (ARCollectionHeaderTableAdapter.getARDataForCusListIcon(model.getCus_ID()))
//            holder.ivAR.setVisibility(View.VISIBLE);
//        if (NewCollectionHeaderTableAdapter.getOrderDataForCusListIcon(model.getCus_ID()))
//            holder.ivOR.setVisibility(View.VISIBLE);
//        if (InvoiceHeaderTableAdapter.getInvoiceDataForCusListIcon("'SL','GR','BR','FC'",model.getCus_ID()))
//            holder.ivInv.setVisibility(View.VISIBLE);
            if(model.getInvdata().equals("0"))
            {
                holder.ivInv.setVisibility(View.INVISIBLE);
            }
        else
            {
                holder.ivInv.setVisibility(View.VISIBLE);
            }
        if(model.getOrddata().equals("0"))
        {
            holder.ivOR.setVisibility(View.INVISIBLE);
        }
        else
        {
            holder.ivOR.setVisibility(View.VISIBLE);
        }

        if(model.getArdata().equals("0"))
        {
            holder.ivAR.setVisibility(View.INVISIBLE);
        }
        else
        {
            holder.ivAR.setVisibility(View.VISIBLE);
        }
        if(model.getLocDistance()==null){
            holder.tvLocDistance.setText(cContext.getResources().getString(R.string.location_not_available));
            holder.tvLocDistance.setTextColor(cContext.getResources().getColor(R.color.grey_new));

        }
        else {
            holder.tvLocDistance.setText(model.getLocDistance());
            if(model.getLocDistance().contains("km")){
                holder.tvLocDistance.setTextColor(cContext.getResources().getColor(R.color.red_4));
            }
            else {
                holder.tvLocDistance.setTextColor(cContext.getResources().getColor(R.color.green_4));


            }
        }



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

        TextView customer_alphabet,tvLocDistance;
        TextView customer_name,divider,divider1;
        TextView customer_id,tv_seq_no,tvScheduled,tvArea,tvType;
        ImageView ivDone;
        CardView cv_seqNo,cv_customer_detail;
        RelativeLayout rl_inner,rlBackground;
        ImageView ivInv,ivAR,ivOR;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            customer_alphabet = itemView.findViewById(R.id.tv_customer_alaphabet);
            customer_id = itemView.findViewById(R.id.tv_customer_id_profile);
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
            divider= itemView.findViewById(R.id.tv_customer_divider_profile);
            divider1= itemView.findViewById(R.id.tv_customer_divider2_profile);
            tvLocDistance= itemView.findViewById(R.id.tv_customer_loc_distance);

//            cv_seqNo = itemView.findViewById(R.id.cv_seqNo);

        }
    }

    public void updateList(ArrayList<CustomerDataModel> list) {
        customer_list = list;
        notifyDataSetChanged();

    }
/*
    public Boolean isCreditOk(int pos) {
        if (customer_list.get(pos).getCus_Type().equals("CR")) {
            if (customer_list.get(pos).getCus_AvailableCreditLimit().length() > 0) {
                if (Double.parseDouble(customer_list.get(pos).getCus_AvailableCreditLimit()) > 0) {
                    if (compareDate(lastCreditDate(customer_list.get(pos).getMinDate(), Integer.parseInt(customer_list.get(pos).getCus_CreditDays())))) {
                        return true;
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return false;
        } else {
            return true;
        }
    }
*/
    public Date lastCreditDate(Date date, int noOfDate) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.set(Calendar.DAY_OF_YEAR, c.get(Calendar.DAY_OF_YEAR) + noOfDate);
        Date newDate = c.getTime();
        return newDate;
    }

    public Boolean compareDate(Date lastCreditDate) {
        Calendar c = Calendar.getInstance();
        Date today = c.getTime();
        if (today.compareTo(lastCreditDate) < 0) {
            return true;
        } else {
            return false;
        }
    }
}
