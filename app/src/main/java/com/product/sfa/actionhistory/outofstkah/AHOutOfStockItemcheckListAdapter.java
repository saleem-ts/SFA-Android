package com.product.sfa.actionhistory.outofstkah;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.MerchandisingDashBoard.kpioutofstock.KpiOutOfStkItemsListAdapter;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.outofstock.OutOfStockProductDetailArrayList;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class AHOutOfStockItemcheckListAdapter extends RecyclerView.Adapter<AHOutOfStockItemcheckListAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<OutOfStockProductDetailArrayList> item_list;
    String isPage;
    Boolean isEditing = false;
    String fromPage;

    public AHOutOfStockItemcheckListAdapter(Context cContext, ArrayList<OutOfStockProductDetailArrayList> item_list, String fromPage) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.fromPage = fromPage;

    }

    @Override
    public AHOutOfStockItemcheckListAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_ah_out_of_stock_product_detail_adapter, parent, false);
        return new AHOutOfStockItemcheckListAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(AHOutOfStockItemcheckListAdapter.ViewHolderCustomer holder, int position) {
        OutOfStockProductDetailArrayList model = item_list.get(position);
        holder.tvItemName.setText(model.getProduct_Name());
        holder.tvItemCode.setText(model.getP_code());
        if(model.getStockType().equals("In")){
            holder.rdAhOutStock.setText(cContext.getResources().getString(R.string.In_Stock));
        }else {
            holder.rdAhOutStock.setText(cContext.getResources().getString(R.string.Out_of_Stock));
        }
//        holder.tvplace.setText(model.getPlace())
    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvItemName;
        TextView tvItemCode, rdAhOutStock;
        TextView tvplace;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvItemName = itemView.findViewById(R.id.tv_PName);
            tvItemCode = itemView.findViewById(R.id.tv_PCode);
            tvplace = itemView.findViewById(R.id.tv_place);
            rdAhOutStock = itemView.findViewById(R.id.out_of_stock_AH_out);


        }


    }

    public void updateList(ArrayList<OutOfStockProductDetailArrayList> list) {
        item_list = list;
        notifyDataSetChanged();

    }
}
