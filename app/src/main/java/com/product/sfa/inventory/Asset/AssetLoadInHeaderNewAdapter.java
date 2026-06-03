package com.product.sfa.inventory.Asset;


import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AssetLoadInHeaderNewAdapter extends RecyclerView.Adapter<AssetLoadInHeaderNewAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{

    private static final String TAG = "RecyclerViewAdapter";
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }


    private Context cContext;
    private ArrayList<AssetLoadInArrayList> transactionList;
    Animation fadeInAnimation;
    private FragmentManager fragmentManager;
    private AssetLoadInNewFragment.OnAssetLoadInActionListener actionListener;

    public AssetLoadInHeaderNewAdapter(Context cContext, ArrayList<AssetLoadInArrayList> transactionList, FragmentManager fragmentManager, AssetLoadInNewFragment.OnAssetLoadInActionListener actionListener) {
        this.cContext = cContext;
        this.transactionList = transactionList;
        this.fragmentManager = fragmentManager;
        this.actionListener = actionListener;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);

    }

    @Override
    public AssetLoadInHeaderNewAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.asset_load_in_home_newx_adapter, parent, false);
        return new ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(AssetLoadInHeaderNewAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try{

        final AssetLoadInArrayList model = transactionList.get(position);

        holder.tvAssetSerialNo.setText( model.getAah_SerialNumber() + " | " + model.getAst_Code());
        holder.tvAssetName.setText( model.getAst_Name());
//        holder.tvDate.setText();
        holder.tvTime.setText(model.getCus_Code() +" - "+ model.getCus_Name());
        holder.tvDateVal.setText(model.getCreatedDate());
        holder.tvdispatchid.setText(model.getAdh_DispatchNo());

        if (model.getStatus().equals("D")) {
            holder.tv_complete.setVisibility(View.GONE);
            holder.tv_status_pill.setVisibility(View.VISIBLE);

        } else if (model.getStatus().equals("C")) {
            holder.tv_complete.setVisibility(View.VISIBLE);
            holder.tv_status_pill.setVisibility(View.GONE);

        } else {
            holder.tv_complete.setVisibility(View.GONE);
            holder.tv_status_pill.setVisibility(View.VISIBLE);


        }
//       if(model.getLoadStatusManualUpdateFlag().equals("Y")){
//           //Modified by hrishi on 05April2024
//           holder.rl_customer_detail.setBackgroundColor(Color.parseColor("#fff8e3"));
//           //holder.ivApprovalNeeded.setVisibility(View.GONE);
//           //holder.ivLoadInDone.setVisibility(View.VISIBLE);
//       }
//       else {
//           holder.rl_customer_detail.setBackgroundColor(Color.parseColor("#FFFFFF"));
//       }
        holder.rl_customer_detail.setOnClickListener(view -> {
            if (model.getStatus().equals("C")) {
            } else
                {
                holder.rl_customer_detail.startAnimation(fadeInAnimation);
                AssetLoadInNewFragment newDialogFragment = new AssetLoadInNewFragment();
             Bundle bundle1 = new Bundle();


            bundle1.putString("Ast_Code", model.getAst_Code());
            bundle1.putString("Ast_Name", model.getAst_Name());
            bundle1.putString("Cus_Code", model.getCus_Code());
            bundle1.putString("Cus_Name", model.getCus_Name());
            bundle1.putString("CreatedDate", model.getCreatedDate());
            bundle1.putString("adh_DispatchNo", model.getAdh_DispatchNo());
            bundle1.putString("aah_SerialNumber",  model.getAah_SerialNumber());
            bundle1.putString("pos", model.getPos());
            bundle1.putParcelable("model_data", (Parcelable) model);
            newDialogFragment.setArguments(bundle1);
                    if (actionListener != null) {
                        newDialogFragment.setOnAssetLoadInActionListener(actionListener);
                    }

//            FragmentTransaction transaction = this.getSupportFragmentManager().beginTransaction();
//            newDialogFragment.show(transaction, "New_Dialog_Fragment");
            FragmentTransaction transaction = fragmentManager.beginTransaction();
            newDialogFragment.show(transaction, "New_Dialog_Fragment");

        }

        });
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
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

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvTransactionId,tvAssetName,tvAssetSerialNo;
        TextView tvDate,tvDateVal,tv_status_pill;
        TextView tvTime,tvdispatchid,tv_complete;
        ImageView ivApprovalNeeded, ivLoadInDone;
        RelativeLayout rl_customer_detail;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvTransactionId = itemView.findViewById(R.id.tv_transaction_id_laoadin_adapter);
            tvAssetName = itemView.findViewById(R.id.tv_transaction_id_name_laoadin_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_loadin_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_loadin_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail);
            ivApprovalNeeded = itemView.findViewById(R.id.iv_approve_loadin_adapter);
            ivLoadInDone = itemView.findViewById(R.id.iv_done_loadin_adapter);
            tvDateVal = itemView.findViewById(R.id.tv_date_Asset_loadin_adapter);
            tvdispatchid = itemView.findViewById(R.id.tv_load_id_laoadin_adapter);
            tvAssetSerialNo = itemView.findViewById(R.id.tv_serialnumber_asset_loadin_adapter);
            tv_status_pill = itemView.findViewById(R.id.tv_status_pill);
            tv_complete = itemView.findViewById(R.id.tv_status_pill_complete);

        }

    }

    public void updateList(ArrayList<AssetLoadInArrayList> list) {
        transactionList = list;
        notifyDataSetChanged();

    }

}