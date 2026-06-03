package com.product.sfa.settlement.payment;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.settlement.arcollection.ArCollectionSettlementArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;

import net.cachapa.expandablelayout.ExpandableLayout;

import java.util.ArrayList;
import java.util.Locale;

public class PaymentAdapter extends RecyclerView.Adapter<PaymentAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<ArCollectionSettlementArrayList> paymentList;
    public ArCheckBoxClickListener listener;


    public PaymentAdapter(Context cContext, ArrayList<ArCollectionSettlementArrayList> paymentList) {
        this.cContext = cContext;
        this.paymentList = paymentList;
        this.listener = (ArCheckBoxClickListener) cContext;
    }

    public PaymentAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.payment_adapter, parent, false);
        return new PaymentAdapter.ViewHolderItem(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(@NonNull PaymentAdapter.ViewHolderItem holder, int position) {

        final ArCollectionSettlementArrayList model = paymentList.get(position);

        holder.tvCollNo.setText(model.getArCollNo());
        holder.tvCustomerName.setText(model.getArCustomer());
        holder.tvAmount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getArAmount())));
        holder.tvBankName.setText(model.getArBank());
        holder.tvChequeNo.setText(model.getArChequeNo());
        holder.tvChequeDate.setText(model.getArChequeDate());
        holder.tvType.setText(model.getType());
        holder.clLayout.setOnClickListener(view -> {
            //holder.expandableLayout.toggle();
            if(LoginSharedPref.getIs_Bank_Update().equals("Y")) {
                listener.Click(model.getBankID(), model.getArCollNo(), model.getArChequeNo(), model.getArChequeDate(), model.getType(), holder.tvAmount.getText().toString());
            }
            else {
                holder.expandableLayout.toggle();
            }

        });

        holder.checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked){
                    listener.checkBoxClicked(position,"Y");

                }else{
                    listener.checkBoxClicked(position,"N");

                }

            }
        });
        if (model.getIsChecked().equals("Y")) {
            holder.checkBox.setChecked(true);
        } else {
            holder.checkBox.setChecked(false);
        }
    }



    @Override
    public int getItemCount() {
        return paymentList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvBankName, tvCustomerName, tvCollNo, tvAmount, tvChequeNo, tvChequeDate,tvType;
        ExpandableLayout expandableLayout;
        ConstraintLayout clLayout;
        CheckBox checkBox;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvCollNo = itemView.findViewById(R.id.tv_collection_value_payment_adapter);
            tvCustomerName = itemView.findViewById(R.id.tv_cs_name_value_payment_adapter);
            tvAmount = itemView.findViewById(R.id.tv_amt_payment_adapter);
            tvBankName = itemView.findViewById(R.id.tv_bank_payment_adapter);
            tvChequeNo = itemView.findViewById(R.id.tv_cheque_no_payment_adapter);
            tvChequeDate = itemView.findViewById(R.id.tv_cheque_date_payment_adapter);
            expandableLayout = itemView.findViewById(R.id.expandable_layout_payment_adapter);
            clLayout = itemView.findViewById(R.id.cl_layout_payment_adapter);
            tvType = itemView.findViewById(R.id.tv_type_payment_adapter);
            checkBox = itemView.findViewById(R.id.checkbox_ar);

        }


    }

    public void updateList(ArrayList<ArCollectionSettlementArrayList> list) {
        paymentList = list;
        notifyDataSetChanged();

    }
}