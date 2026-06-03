package com.product.sfa.actionhistory.loadtransfer.REturnEmptyBottle;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadtransfer.LoadTransferListener;
import com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle.EmptyBottleHeaderAdapter;
import com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle.EmptyBottleReturnDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class LoadTransferAHEmptyBottleAdapter extends RecyclerView.Adapter<LoadTransferAHEmptyBottleAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<EmptyBottleReturnDataModel> itemList;
    String isPage;
    LoadTransferListener listener;

    public LoadTransferAHEmptyBottleAdapter(Context cContext, ArrayList<EmptyBottleReturnDataModel> itemList, String isPage) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.isPage = isPage;
//        listener = (LoadTransferListener) cContext;
    }

    @Override
    public LoadTransferAHEmptyBottleAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemsUOMTableAdapter.init(cContext);

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_transfer_emptybottle_header_adapter, parent, false);
        return new LoadTransferAHEmptyBottleAdapter.ViewHolderItem(view, cContext);


    }

    @Override
    public void onBindViewHolder(ViewHolderItem holder, int position) {
        EmptyBottleReturnDataModel model = itemList.get(position);

        holder.tvUomQty.setText(model.getReturn_qty_du());
        holder.tvRetQty.setText(model.getBal_Qty());
        holder.tvItemcode.setText(model.getItemID());
        holder.tvItemName.setText(model.getItemname());
        holder.tvAdjQty.setText(model.getReturn_qty());

        if (isPage.equals("header")) {

            holder.tvAdjQty.setText(model.getReturn_qty());
            holder.tvRetQty.setText(model.getBal_Qty());
            holder.tvUomQty.setText(model.getSys_qty());
        }
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvItemName, tvItemcode, tvUom, tvUomQty,tvAdjQty;
        ImageView ivMinus, ivPlus;
        TextView tvRetQty;
        RelativeLayout rlAdjPlus, rlLiPlus, rlAdjMinus, rlLiMinus,rlItemParentLayout;

        public ViewHolderItem(View itemView, Context cContext) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvItemcode = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            ivMinus = itemView.findViewById(R.id.iv_minus_case_sales_adapter1);
            ivPlus = itemView.findViewById(R.id.iv_plus_case_sales_adapter);
            tvUom = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
            tvUomQty = itemView.findViewById(R.id.tv_cs_price_value_return_adapter_adapter);
            rlAdjPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter1);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            rlAdjMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter);
            tvAdjQty = itemView.findViewById(R.id.tv_adj_csqty_sales_adapter1);
            tvRetQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);
            rlItemParentLayout = itemView.findViewById(R.id.cl_layout_sales_adapter);
        }
    }
}
