package com.product.sfa.actionhistory.ahCouponRedeem;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CouponRedeemItemAhAdapter extends RecyclerView.Adapter<CouponRedeemItemAhAdapter.ViewHolderCustomer> implements  CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<CouponRedeemDataModel> coupon_collection_list;
    Spinner spHigherUom;
    Animation fadeInAnimation;
    Boolean isEditing = false;
    String invoiceid;
    public CouponRedeemItemAhAdapter(Context cContext, ArrayList<CouponRedeemDataModel> coupon_collection_list,String invoiceid) {
        this.cContext = cContext;
        this.invoiceid = invoiceid;
        this.coupon_collection_list = coupon_collection_list;
    }

    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_sales_ah_adapter, parent, false);
        return new ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(ViewHolderCustomer holder, int position) {
        final CouponRedeemDataModel model = coupon_collection_list.get(position);
        holder.etQty.setText(model.getQty());
        holder.tvCouponName.setText(model.getItemCode());
        holder.tvCouponDesc.setText(model.getItemName());
        holder.rl_parent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(cContext, AHCouponRedeemLeafActivity.class);
                intent.putExtra("invoiceid",invoiceid);

                cContext.startActivity(intent);

            }
        });

    }

    @Override
    public int getItemCount()
    {
        return coupon_collection_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }


    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvCouponName,tvCouponDesc;
        TextView etQty;
        RelativeLayout rl_parent;
        public ViewHolderCustomer(View view) {

            super(view);
            tvCouponName = itemView.findViewById(R.id.tv_coupon_name);
            tvCouponDesc = itemView.findViewById(R.id.tv_coupon_desc);
            etQty = itemView.findViewById(R.id.tv_adj_csqty_sales_adapter);
            rl_parent = itemView.findViewById(R.id.rl_parent);
        }
    }
}
