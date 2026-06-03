package com.product.sfa.KPIs;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.settlement.payment.ArCheckBoxClickListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;

import java.util.ArrayList;

public class TotalChequeAdapter extends RecyclerView.Adapter<TotalChequeAdapter.ViewHolderItem> {

    public ArCheckBoxClickListener listener;
    private Context cContext;
    private ArrayList<ARCollectionHeaderDataModel> paymentList;


    public TotalChequeAdapter(Context cContext, ArrayList<ARCollectionHeaderDataModel> paymentList) {
        this.cContext = cContext;
        this.paymentList = paymentList;
    }

    public TotalChequeAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.total_cheque_adapter, parent, false);
        return new TotalChequeAdapter.ViewHolderItem(view);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(@NonNull TotalChequeAdapter.ViewHolderItem holder, int position) {

        final ARCollectionHeaderDataModel model = paymentList.get(position);

        holder.tvAmount.setText(model.getTotalCollectedAmount());
        holder.tvBankName.setText(model.getBankName());
        holder.tvChequeNumber.setText(model.getChequeNo());

        if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
           holder.tvChequeDate.setText(model.getChequeDate());
        } else {
            DateTimeModel model2 = new DateTimeModel();
            model2.setValue(model.getChequeDate());
            model2.setFromFormat(DateTimeModel.YYYYMMDD);
            model2.setToFormat(DateTimeModel.DDMMMYYYY);
            holder.tvChequeDate.setText(DateTimeUtils.parseTwoDateFormats(model2));
        }

    }


    @Override
    public int getItemCount() {
        return paymentList.size();
    }

    public void updateList(ArrayList<ARCollectionHeaderDataModel> list) {
        paymentList = list;
        notifyDataSetChanged();

    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvBankName, tvChequeNumber, tvChequeDate, tvAmount;
        RelativeLayout rlParent;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvChequeNumber = itemView.findViewById(R.id.tv_cheque_number);
            tvAmount = itemView.findViewById(R.id.tv_cheque_amnt);
            tvBankName = itemView.findViewById(R.id.tv_bank_name);
            tvChequeDate = itemView.findViewById(R.id.tv_cheque_date);
            rlParent = itemView.findViewById(R.id.rl_total_cheque_adapter);

        }


    }
}