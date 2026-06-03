package com.product.sfa.lmd.Inventory.loadin.lmdHeaderNew;


import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.LoadInHomeArrayList;
import com.product.sfa.inventory.loadin.loadindetails.LoadInHomeIntentParcelable;
import com.product.sfa.lmd.Inventory.loadin.LoadInHeaderListener;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.LoadinDetailLmdActivity;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.detailNew.LoadinDetailLmdNewActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PreInvoicedFragmentAdapter extends RecyclerView.Adapter<PreInvoicedFragmentAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {

    private static final String TAG = "RecyclerViewAdapter";
    private static int VIEW_TYPE;
    LoadInHeaderListener listener;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }


    private Context cContext;
    private ArrayList<LoadInHomeArrayList> transactionList;
    Animation fadeInAnimation;
    LanguageManager languageManager;




    public PreInvoicedFragmentAdapter(Context cContext, ArrayList<LoadInHomeArrayList> transactionList) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);
        listener = (LoadInHeaderListener) cContext;
        languageManager = new LanguageManager(cContext);

    }

    @Override
    public PreInvoicedFragmentAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_pre_invoiced_fragment, parent, false);
        return new ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(PreInvoicedFragmentAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try{

        final LoadInHomeArrayList model = transactionList.get(position);

        holder.tvOrderId.setText( model.getOrdId());
        holder.tvCusName.setText(model.getCusCode()+"-"+model.getCusName());
        holder.tvInvoiceId.setText(model.getInvoiceNo());
        holder.tvDate.setText(cContext.getString(R.string.created_on)+model.getDate());
        holder.tvTime.setText(model.getTime());



//        if (model.getStatus().equals("D")) {
//            holder.ivApprovalNeeded.setVisibility(View.VISIBLE);
//            holder.ivLoadInDone.setVisibility(View.GONE);
//
//        } else if (model.getStatus().equals("LD")) {
//            holder.ivApprovalNeeded.setVisibility(View.GONE);
//            holder.ivLoadInDone.setVisibility(View.VISIBLE);
//        } else {
//            holder.ivApprovalNeeded.setVisibility(View.GONE);
//            holder.ivLoadInDone.setVisibility(View.GONE);
//        }
        if(model.getLoadStatusManualUpdateFlag().equals("N")){
            //Modified by hrishi on 05April2024
          //  holder.rl_customer_detail.setBackgroundColor(Color.parseColor("#fff8e3"));
            //holder.ivApprovalNeeded.setVisibility(View.GONE);
            holder.ivDownload.setVisibility(View.VISIBLE);
            holder.rlIcon.setEnabled(true);
        }
        else {
            //holder.rl_customer_detail.setBackgroundColor(Color.parseColor("#FFFFFF"));
            holder.ivDownload.setVisibility(View.GONE);
            holder.rlIcon.setEnabled(false);
        }
        holder.rl_customer_detail.setOnClickListener(view -> {
            holder.rl_customer_detail.startAnimation(fadeInAnimation);
            //Intent intent = new Intent(cContext, LoadInDetailsActivity.class);
            //cContext.startActivity(intent);
            LoadInHomeIntentParcelable parcelable = new LoadInHomeIntentParcelable();
            parcelable.setTransactionId(model.getOrdId());
            parcelable.setDate(model.getDate());
            parcelable.setTime(model.getTime());
            parcelable.setStatus(model.getStatus());
            parcelable.setLih_ID(model.getDspId());
            parcelable.setEmpID(model.getEmp_ID());
            parcelable.setDspOrdId(model.getDsp_ord_id());
            parcelable.setSalId(model.getSal_id());
            parcelable.setInvoiceId(model.getInvoiceId());
            parcelable.setLoadStatusManualUpdateFlag(model.getLoadStatusManualUpdateFlag());

            Intent intent = new Intent(cContext, LoadinDetailLmdNewActivity.class);
            intent.putExtra("data", parcelable);
            cContext.startActivity(intent);
        });
        holder.rlIcon.setOnClickListener(view -> {
            listener.downLoadOrders(model.getDspId(),Integer.parseInt(model.getIndex()));
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public int getItemCount() {
        return transactionList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }


    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvOrderId;
        TextView tvDate;
        TextView tvTime,tvCusName,tvInvoiceId;
        ImageView ivApprovalNeeded, ivLoadInDone,ivDownload;
        RelativeLayout rl_customer_detail,rlIcon;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvOrderId = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_loadin_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
            ivApprovalNeeded = itemView.findViewById(R.id.iv_approve_loadin_adapter);
            ivLoadInDone = itemView.findViewById(R.id.iv_done_loadin_adapter);
            tvCusName = itemView.findViewById(R.id.tv_cus_name_loadin_adapter);
            tvInvoiceId = itemView.findViewById(R.id.tv_invoice_id_loadin);
            ivDownload = itemView.findViewById(R.id.iv_download_loadin_adapter);
            rlIcon = itemView.findViewById(R.id.rlIcon);

        }

    }

    public void updateList(ArrayList<LoadInHomeArrayList> list) {
        transactionList = list;
        notifyDataSetChanged();

    }
}