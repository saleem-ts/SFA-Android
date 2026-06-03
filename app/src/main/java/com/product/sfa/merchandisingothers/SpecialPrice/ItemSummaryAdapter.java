package com.product.sfa.merchandisingothers.SpecialPrice;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ItemSummaryAdapter extends RecyclerView.Adapter<ItemSummaryAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<SpecialPriceDataModel> loadList;


    public ItemSummaryAdapter(Context cContext, ArrayList<SpecialPriceDataModel> loadList) {
        this.cContext = cContext;
        this.loadList = loadList;
        ItemsUOMTableAdapter.init(cContext);
    }


    @NonNull
    @Override
    public ItemSummaryAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.summary_adapter_list, parent, false);
        return new ViewHolderCustomer(view);


    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {
        final SpecialPriceDataModel model = loadList.get(position);

        holder.tvItemName.setText(model.getItm_name());
        holder.tvItemCode.setText(model.getPrd_code());
        holder.tvCaseQty.setText(model.getHprice());
        holder.tvPieceQty.setText(model.getLprice());
        if (model.getHuom() == null || model.getHuom().trim().isEmpty() || model.getHuom().equals("0")) {
            holder.tvCaseUom.setText("-");
        }
        else
        holder.tvCaseUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getHuom()));
        if (model.getLuom() == null || model.getLuom().trim().isEmpty() || model.getLuom().equals("0")) {
            holder.tvPieceUom.setText("-");
            holder.tvPieceUom.setVisibility(View.GONE);
            holder.tvPieceQty.setVisibility(View.GONE);
        }
        else
        holder.tvPieceUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getLuom()));
//        if (model.getHuom().equals("0")) {
//
//        }
//
//        if (model.getLuom().equals("0")) {
//            holder.tvPieceUom.setText("-");
//        }
//        if (model.getLprice().equals("0")) {
//            holder.tvPieceUom.setVisibility(View.GONE);
//            holder.tvPieceQty.setVisibility(View.GONE);
//        }

    }

    @Override
    public int getItemCount() {

        return loadList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvItemName, tvItemCode, tvCaseQty, tvPieceQty, tvCaseUom, tvPieceUom;
        RelativeLayout rl_load_request_detail;

        public ViewHolderCustomer(View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tv_item_ah_load_request_detail);

            tvCaseQty = itemView.findViewById(R.id.tv_case_qty_ah_load_request_detail);
            tvCaseUom = itemView.findViewById(R.id.tv_cs_ah_load_request_detail);
            tvPieceQty = itemView.findViewById(R.id.tv_pc_qty_ah_load_request_detail);
            tvPieceUom = itemView.findViewById(R.id.tv_pc_ah_load_request_detail);
            tvItemCode = itemView.findViewById(R.id.tv_Item_code_Load_request_adapter);
            rl_load_request_detail = itemView.findViewById(R.id.rl_ah_load_request_detail_adapter);

        }
    }

    public void updateList(ArrayList<SpecialPriceDataModel> list) {
        loadList = list;
        notifyDataSetChanged();

    }
}
