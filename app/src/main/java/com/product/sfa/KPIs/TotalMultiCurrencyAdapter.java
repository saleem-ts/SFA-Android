package com.product.sfa.KPIs;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.settlement.payment.ArCheckBoxClickListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class TotalMultiCurrencyAdapter extends RecyclerView.Adapter<TotalMultiCurrencyAdapter.ViewHolderItem>{
    private Context cContext;
    private ArrayList<ARCollectionHeaderDataModel> multiCurrencyList;


    public TotalMultiCurrencyAdapter(Context cContext, ArrayList<ARCollectionHeaderDataModel> multiCurrencyList) {
        this.cContext = cContext;
        this.multiCurrencyList = multiCurrencyList;
    }
    @Override
    public TotalMultiCurrencyAdapter.ViewHolderItem onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.total_multiple_currency_adapter, parent, false);
        return new TotalMultiCurrencyAdapter.ViewHolderItem(view);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }
    @Override
    public void onBindViewHolder(TotalMultiCurrencyAdapter.ViewHolderItem holder, int position) {
        final ARCollectionHeaderDataModel model = multiCurrencyList.get(position);

        holder.tvCurrency.setText(model.getPaymentCurrency());
        holder.tvSettledAmt.setText(model.getTotalPaidAmount());
        holder.tvCollectedAmount.setText(model.getTotalExpectedAmount());

    }

    @Override
    public int getItemCount() {
        return multiCurrencyList.size();
    }
    public void updateList(ArrayList<ARCollectionHeaderDataModel> list) {
        multiCurrencyList = list;
        notifyDataSetChanged();

    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView  tvCollectedAmount, tvSettledAmt, tvCurrency;
        RelativeLayout rlParent;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvCollectedAmount = itemView.findViewById(R.id.tv_total_collected_amt);
            tvCurrency = itemView.findViewById(R.id.tv_currency_settlemnt);
            tvSettledAmt = itemView.findViewById(R.id.tv_total_settled_Amt);
            rlParent = itemView.findViewById(R.id.rl_multiple_currency_adapter);

        }


    }
}
