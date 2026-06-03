package com.product.sfa.customer.newCustomerList;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;

import com.product.sfa.customer.customeroperation.KPI.KPICusOpActivity;
import com.product.sfa.customer.customeroperation.KPI.KPICusOpActivityNew;
import com.product.sfa.customer.customeroperation.customerprofile.CustomerProfileActivity;
import com.product.sfa.customer.customeroperation.customerprofile.NewCustomerProfileActivity;
import com.product.sfa.login.LoginSharedPref;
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
import java.util.Calendar;
import java.util.Date;

public class NewCustomerListAdapter extends RecyclerView.Adapter<NewCustomerListAdapter.ViewHolderCustomer>
        implements CustomAlertDialog.OnAlertButtonClickListeners {

    private static final String TAG = "RecyclerViewAdapter";
    private Context cContext;
    private ArrayList<CustomerDataModel> customer_list;
    String cus_id, transcation_id, cus_name;
    CustomerListListener listener;
    LanguageManager languageManager;
    Animation fadeInAnimation;
    String address;

    public NewCustomerListAdapter(Context cContext, ArrayList<CustomerDataModel> customer_list,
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
    @Override
    public NewCustomerListAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_new_customer_list, parent, false);
        return new ViewHolderCustomer(view);

    }
    @Override
    public void onBindViewHolder( NewCustomerListAdapter.ViewHolderCustomer holder, int position) {

        final CustomerDataModel model = customer_list.get(position);
//        holder.customer_alphabet.setBackgroundTintList(ColorStateList.valueOf(ColorUtil.getColorFromHEXCOLORS(position)));
//        holder.llExpandableLayout.setVisibility(View.GONE);
//        holder.llDividerExpandableLayout.setVisibility(View.GONE);
        if(model.getIsScheduled().equals("Y")){
            holder.customer_id.setTextColor(cContext.getResources().getColor(R.color.blue1));
            holder.tv_seq_no.setTextColor(cContext.getResources().getColor(R.color.blue1));

//            holder.tvScheduled.setText(cContext.getResources().getString(R.string.scheduled));
            holder.rlBackground.setBackground(cContext.getDrawable(R.drawable.bg_home_icon_blue_border));
            holder.ivStore.setImageResource(R.drawable.schedulednew);
        }
        else {
            holder.customer_id.setTextColor(cContext.getResources().getColor(R.color.Orange2));
            holder.tv_seq_no.setTextColor(cContext.getResources().getColor(R.color.Orange2));

//            holder.tvScheduled.setText(cContext.getResources().getString(R.string.Unscheduled));
            holder.rlBackground.setBackground(cContext.getDrawable(R.drawable.bg_home_icon_orange_border));
            holder.ivStore.setImageResource(R.drawable.unschedulednew);
            holder.tv_seq_no.setVisibility(View.GONE);

        }
//        if(model.getCus_area_name().equals("")){
//            holder.divider.setVisibility(View.GONE);
//        }
//        else {
//            holder.divider.setVisibility(View.VISIBLE);
//
//        }
//        if(model.getCus_type_name().equals("")){
//            holder.divider1.setVisibility(View.GONE);
//        }
//        else {
//            holder.divider1.setVisibility(View.VISIBLE);
//
//        }
        if(languageManager.getLang().equals("en")) {

//            holder.tvArea.setText(model.getCus_area_name());
//            holder.tvType.setText(model.getCus_type_name());
            holder.customer_name.setText(model.getCus_Name());
            if (model.getCus_Name().length() > 0) {
//                holder.customer_alphabet.setText(String.valueOf(model.getCus_Name().charAt(0)).toUpperCase());
            }
        }else if (languageManager.getLang().equals("ar")){
//            holder.tvArea.setText(AreaListTableAdapter.getCusAreaArabic(model.getCus_area()));
//            holder.tvType.setText(model.getCus_type_name());
            holder.customer_name.setText(model.getCusNameArabic());
            if (model.getCusNameArabic().length() > 0) {
//                holder.customer_alphabet.setText(String.valueOf(model.getCusNameArabic().charAt(0)).toUpperCase());
            }
        }
        holder.customer_id.setText(model.getCus_Code());
        if (model.getCus_end_status().equals("Y")) {
            holder.tvVisited.setVisibility(View.VISIBLE);
        }
        else {
            holder.tvVisited.setVisibility(View.GONE);
        }
//        holder.customer_alphabet.setOnClickListener(v -> {
//            Intent intent = new Intent(cContext, CustomerProfileActivity.class);
//            intent.putExtra("customer_id", model.getCus_ID());
//            cContext.startActivity(intent);
//        });
        holder.rlMoreButton.setOnClickListener(v -> {
            if (holder.llExpandableLayout.getVisibility() == View.VISIBLE) {
                holder.llExpandableLayout.setVisibility(View.GONE);
                holder.llDividerExpandableLayout.setVisibility(View.GONE);
                holder.rlParent.setBackground(cContext.getDrawable(R.drawable.bg_card_border));
                holder.rl_inner.setBackgroundColor(cContext.getResources().getColor(R.color.white_one));

                if(model.getIsScheduled().equals("Y")) {
                    holder.rlBackground.setBackground(cContext.getDrawable(R.drawable.bg_home_icon_blue_border));
                    holder.iv_more_button.setBackground(cContext.getDrawable(R.drawable.bg_more_roundedcuslist));

                }else{
                    holder.rlBackground.setBackground(cContext.getDrawable(R.drawable.bg_home_icon_orange_border));
                    holder.iv_more_button.setBackground(cContext.getDrawable(R.drawable.bg_more_roundedcuslist));

                }

            } else {
                holder.llExpandableLayout.setVisibility(View.VISIBLE);
                holder.llDividerExpandableLayout.setVisibility(View.VISIBLE);
                holder.rlBackground.setBackground(cContext.getDrawable(R.drawable.bg_home_icon_white_border));
                if(model.getIsScheduled().equals("Y")) {
                    holder.rlParent.setBackground(cContext.getDrawable(R.drawable.bg_home_icon_blue_border));
                    holder.rl_inner.setBackgroundColor(cContext.getResources().getColor(R.color.light_blue_bg));

                }else{
                    holder.rlParent.setBackground(cContext.getDrawable(R.drawable.bg_home_icon_orange_border));
                    holder.rl_inner.setBackgroundColor(cContext.getResources().getColor(R.color.light_yellow_bg));

                }
                holder.iv_more_button.setBackground(cContext.getDrawable(R.drawable.bg_more_rounded));

            }
        });
        holder.llProfile.setOnClickListener(v -> {
            Intent intent = new Intent(cContext, NewCustomerProfileActivity.class);
            intent.putExtra("customer_id", model.getCus_ID());
            intent.putExtra("transaction_id", transcation_id);
            cContext.startActivity(intent);
        });
        holder.llInsight.setOnClickListener(v -> {
//            Intent intent = new Intent(cContext, KPICusOpActivity.class);
            Intent intent = new Intent(cContext, KPICusOpActivityNew.class);
            intent.putExtra("customer_id", model.getCus_ID());
            intent.putExtra("transaction_id", transcation_id);
            cContext.startActivity(intent);
        });
        holder.llNavigation.setOnClickListener(v -> {
            if (!model.getCus_GeoCode().equals("")) {
                if(languageManager.getLang().equals("en"))
                    address=model.getCus_Address();
                else
                    address=model.getCusAddressArabic();

                String uri = "http://maps.google.com/maps?q=loc:" + model.getCus_GeoCode() + " (" + address + ")";
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
                cContext.startActivity(intent);

            }
        });

        holder.rl_inner.setOnClickListener(view -> {
            holder.rl_inner.startAnimation(fadeInAnimation);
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
                }
                else{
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
                    if (cus_id != null && !cus_id.equals("0")) {
                        cus_name = CustomerTableAdapter.getSingleCustomerName(cus_id);
                    }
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

//        if(model.getInvdata().equals("0"))
//        {
//            holder.ivInv.setVisibility(View.INVISIBLE);
//        }
//        else
//        {
//            holder.ivInv.setVisibility(View.VISIBLE);
//        }
//        if(model.getOrddata().equals("0"))
//        {
//            holder.ivOR.setVisibility(View.INVISIBLE);
//        }
//        else
//        {
//            holder.ivOR.setVisibility(View.VISIBLE);
//        }
//
//        if(model.getArdata().equals("0"))
//        {
//            holder.ivAR.setVisibility(View.INVISIBLE);
//        }
//        else
//        {
//            holder.ivAR.setVisibility(View.VISIBLE);
//        }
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
        TextView customer_id,tv_seq_no,tvScheduled,tvArea,tvType,tvVisited;
        CardView cv_seqNo,cv_customer_detail;
        RelativeLayout rl_inner,rlBackground,rlMoreButton,rlParent;
        ImageView ivInv,ivAR,ivOR,ivStore,iv_more_button;
        LinearLayout llExpandableLayout,llDividerExpandableLayout,llProfile,llInsight,llNavigation;
        String address;
        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

//            customer_alphabet = itemView.findViewById(R.id.tv_customer_alaphabet);
            customer_id = itemView.findViewById(R.id.tv_customercode_list_adapter);
            customer_name = itemView.findViewById(R.id.tv_customername_list_adapter);
//            cv_customer_detail = itemView.findViewById(R.id.cv_customer_detail_customer_list);
            rl_inner = itemView.findViewById(R.id.rl_header);
            tvVisited = itemView.findViewById(R.id.tv_customer_visited_tag);
            tv_seq_no = itemView.findViewById(R.id.tv_badge);
//            tvScheduled = itemView.findViewById(R.id.tv_customer_scheduled_profile);
//            tvType = itemView.findViewById(R.id.tv_customer_type_profile);
//            tvArea= itemView.findViewById(R.id.tv_customer_area_profile);
            rlBackground= itemView.findViewById(R.id.rl_picking_adapter);
            rlParent= itemView.findViewById(R.id.rl_customer_inventory_adapter);
//            ivInv= itemView.findViewById(R.id.iv_INV);
//            ivAR= itemView.findViewById(R.id.iv_AR);
//            ivOR= itemView.findViewById(R.id.iv_OR);
//            divider= itemView.findViewById(R.id.tv_customer_divider_profile);
//            divider1= itemView.findViewById(R.id.tv_customer_divider2_profile);
            tvLocDistance= itemView.findViewById(R.id.tv_custome_distance_adapter);
            llExpandableLayout= itemView.findViewById(R.id.ll_detail_expandable);
            llDividerExpandableLayout= itemView.findViewById(R.id.lin_divider1);
            rlMoreButton= itemView.findViewById(R.id.rl_more_button);
            llProfile= itemView.findViewById(R.id.ll_customer_profile);
            llInsight= itemView.findViewById(R.id.ll_customer_insights);
            llNavigation= itemView.findViewById(R.id.ll_customer_navigate);
            ivStore= itemView.findViewById(R.id.iv_home);
            iv_more_button= itemView.findViewById(R.id.iv_more_button);

        }
    }

    public void updateList(ArrayList<CustomerDataModel> list) {
        customer_list = list;
        notifyDataSetChanged();

    }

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
