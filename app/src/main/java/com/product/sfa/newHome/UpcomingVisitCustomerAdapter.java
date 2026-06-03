package com.product.sfa.newHome;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.newCustomerList.CustomerDetailDeliveryNewActivity;
import com.product.sfa.customer.newCustomerList.CustomerDetailNewActivity;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class UpcomingVisitCustomerAdapter extends RecyclerView.Adapter<UpcomingVisitCustomerAdapter.ViewHolderItem>
        implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<CustomerDataModel> customerlist;
    String cus_id, transcation_id,cus_name;
    LanguageManager languageManager;


    public UpcomingVisitCustomerAdapter(Context cContext, ArrayList<CustomerDataModel> customerList,String cus_id, String transaction_id) {
        this.cContext = cContext;
        this.cus_id = cus_id;
        this.transcation_id = transaction_id;
        this.customerlist = customerList;
        this.customerlist = customerList;
        languageManager = new LanguageManager(cContext);
        CustomerTableAdapter.init(cContext);

    }
    @Override
    public UpcomingVisitCustomerAdapter.ViewHolderItem onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_upcomingcustomerlist_adapter, parent, false);
        return new UpcomingVisitCustomerAdapter.ViewHolderItem(view);
    }

    @Override
    public void onBindViewHolder(UpcomingVisitCustomerAdapter.ViewHolderItem holder, int position) {
     try{
        final CustomerDataModel model = customerlist.get(position);

        if(languageManager.getLang().equals("en")) {
            holder.tvCusName.setText(model.getCus_Name());
        }else if (languageManager.getLang().equals("ar")){
            holder.tvCusName.setText(model.getCusNameArabic());
        }
        holder.tvCusCode.setText(model.getCus_Code());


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

        holder.rlParent.setOnClickListener(view -> {
            if (cus_id.equals("0")) {
                if (LoginSharedPref.getRouteType().equals("DO")){
                    Intent intent = new Intent(cContext, CustomerDetailDeliveryNewActivity.class);
                    intent.putExtra("customer_id", model.getCus_ID());
                    intent.putExtra("customer_code", model.getCus_Code());
                    intent.putExtra("customer_name", model.getCus_Name());
                    intent.putExtra("customer_arabic", model.getCusNameArabic());
                    intent.putExtra("transaction_count", model.getTransaction_count());
                    intent.putExtra("transaction_id", transcation_id);
                    intent.putExtra("IsScheduled", model.getIsScheduled());
                    intent.putExtra("Cus_type", model.getRcs_CusType());
                    intent.putExtra("Visit_seqNo", model.getVisit_seqNo());
                    intent.putExtra("LocDistance", model.getLocDistance());
                    intent.putExtra("Cus_GeoCode", model.getCus_GeoCode());
                    intent.putExtra("Cus_Address", model.getCus_Address());
                    intent.putExtra("CusAddressArabic", model.getCusAddressArabic());
                    intent.putExtra("CusDelNoteInvType", model.getRcs_DelNoteInvoiceType());
                    cContext.startActivity(intent);
                }else{
                    Intent intent = new Intent(cContext, CustomerDetailNewActivity.class);
                    intent.putExtra("customer_id", model.getCus_ID());
                    intent.putExtra("customer_code", model.getCus_Code());
                    intent.putExtra("customer_name", model.getCus_Name());
                    intent.putExtra("customer_arabic", model.getCusNameArabic());
                    intent.putExtra("transaction_count", model.getTransaction_count());
                    intent.putExtra("transaction_id", transcation_id);
                    intent.putExtra("IsScheduled", model.getIsScheduled());
                    intent.putExtra("Cus_type", model.getRcs_CusType());
                    intent.putExtra("Visit_seqNo", model.getVisit_seqNo());
                    intent.putExtra("LocDistance", model.getLocDistance());
                    intent.putExtra("Cus_GeoCode", model.getCus_GeoCode());
                    intent.putExtra("Cus_Address", model.getCus_Address());
                    intent.putExtra("CusAddressArabic", model.getCusAddressArabic());
                    intent.putExtra("CusDelNoteInvType", model.getRcs_DelNoteInvoiceType());
                    cContext.startActivity(intent);
                }
            } else {
                if (cus_id.equals(model.getCus_ID())) {
                    if (LoginSharedPref.getRouteType().equals("DO")){
                        Intent intent = new Intent(cContext, CustomerDetailDeliveryNewActivity.class);
                        intent.putExtra("customer_id", model.getCus_ID());
                        intent.putExtra("customer_code", model.getCus_Code());
                        intent.putExtra("customer_name", model.getCus_Name());
                        intent.putExtra("customer_arabic", model.getCusNameArabic());
                        intent.putExtra("transaction_count", model.getTransaction_count());
                        intent.putExtra("transaction_id", transcation_id);
                        intent.putExtra("IsScheduled", model.getIsScheduled());
                        intent.putExtra("Cus_type", model.getRcs_CusType());
                        intent.putExtra("Visit_seqNo", model.getVisit_seqNo());
                        intent.putExtra("LocDistance", model.getLocDistance());
                        intent.putExtra("Cus_GeoCode", model.getCus_GeoCode());
                        intent.putExtra("Cus_Address", model.getCus_Address());
                        intent.putExtra("CusAddressArabic", model.getCusAddressArabic());
                        intent.putExtra("CusDelNoteInvType", model.getRcs_DelNoteInvoiceType());
                        cContext.startActivity(intent);
                    }else{
                        Intent intent = new Intent(cContext, CustomerDetailNewActivity.class);
                        intent.putExtra("customer_id", model.getCus_ID());
                        intent.putExtra("customer_code", model.getCus_Code());
                        intent.putExtra("customer_name", model.getCus_Name());
                        intent.putExtra("customer_arabic", model.getCusNameArabic());
                        intent.putExtra("transaction_count", model.getTransaction_count());
                        intent.putExtra("transaction_id", transcation_id);
                        intent.putExtra("IsScheduled", model.getIsScheduled());
                        intent.putExtra("Cus_type", model.getRcs_CusType());
                        intent.putExtra("Visit_seqNo", model.getVisit_seqNo());
                        intent.putExtra("LocDistance", model.getLocDistance());
                        intent.putExtra("Cus_GeoCode", model.getCus_GeoCode());
                        intent.putExtra("Cus_Address", model.getCus_Address());
                        intent.putExtra("CusAddressArabic", model.getCusAddressArabic());
                        intent.putExtra("CusDelNoteInvType", model.getRcs_DelNoteInvoiceType());
                        cContext.startActivity(intent);
                    }

                } else {
                    new CustomAlertDialog.Builder()
                            .with(cContext)
                            .setTitle(cContext.getResources().getString(R.string.alert))
                          //  .setDescription(model.getCus_Name() + " - " + cContext.getResources().getString(R.string.is_in_progress))
                            .setDescription(CustomerTableAdapter.getCustomerName(cus_id) + " - " + cContext.getResources().getString(R.string.is_in_progress))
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
//            holder.rl_inner.setBackgroundColor(cContext.getResources().getColor(R.color.customer_list));
        } else {
//            holder.rl_inner.setBackgroundColor(cContext.getResources().getColor(R.color.white_one));
        }
   } catch (Exception ex) {
           ex.printStackTrace();

       }

    }

    @Override
    public int getItemCount() {
        return customerlist.size();
    }
    public void updateList(ArrayList<CustomerDataModel> list) {
        customerlist = list;
        notifyDataSetChanged();

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvCusCode,tvCusName,tv_seq_no,tvLocDistance;
        RelativeLayout rlParent,tvStartVisit;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvCusCode = itemView.findViewById(R.id.tv_customercode_list_adapter);
            tvCusName = itemView.findViewById(R.id.tv_customername_list_adapter);
            tvLocDistance= itemView.findViewById(R.id.tv_custome_distance_adapter);
            tvStartVisit = itemView.findViewById(R.id.rl_more_button);
            rlParent = itemView.findViewById(R.id.rl_customer_inventory_adapter);
            tv_seq_no = itemView.findViewById(R.id.tv_badge);
            tvStartVisit.setVisibility(View.INVISIBLE);
            tvCusName.setVisibility(View.VISIBLE);

        }


    }

}
