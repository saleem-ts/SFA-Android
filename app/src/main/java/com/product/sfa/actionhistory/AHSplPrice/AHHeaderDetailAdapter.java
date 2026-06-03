package com.product.sfa.actionhistory.AHSplPrice;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.SpecialPrice.SpecialPriceDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class AHHeaderDetailAdapter extends RecyclerView.Adapter<AHHeaderDetailAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<SpecialPriceDataModel> loadList;


    public AHHeaderDetailAdapter(Context cContext, ArrayList<SpecialPriceDataModel> loadList) {
        this.cContext = cContext;
        this.loadList = loadList;
        ItemsUOMTableAdapter.init(cContext);
    }



    @Override
    public AHHeaderDetailAdapter.ViewHolderCustomer onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.detail_adapter_ah_list, parent, false);
        return new ViewHolderCustomer(view);


    }

    @Override
    public void onBindViewHolder( @NotNull ViewHolderCustomer holder, int position) {
        final SpecialPriceDataModel model = loadList.get(position);

        holder.tvItemName.setText(model.getItm_name());
        holder.tvItemCode.setText(model.getPrd_code());
        holder.tvCaseQty.setText(model.getHprice());
        holder.tvCaseUom.setText((model.getHuom()));
        holder.tvApprPrice.setText((model.getChangedPrice()));
        if (model.getStatus().equals(cContext.getResources().getString(R.string.approved)) || model.getStatus().equals(cContext.getResources().getString(R.string.rejected))){
            holder.tvApprovalStatus.setText((model.getStatus()));
            holder.ll_status_adapter.setVisibility(View.VISIBLE);
            if (model.getStatus().equals(cContext.getResources().getString(R.string.approved))){

                holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
            }
            else{

                holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
            }
        }
        else{
            holder.tvApprPrice.setVisibility(View.INVISIBLE);
            holder.tvApprovalStatus.setText((model.getStatus()));
            holder.tvApprovalStatus.setTextColor(Color.parseColor("#ff9a59"));;
        }

    }

    @Override
    public int getItemCount() {

        return loadList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvItemName, tvItemCode, tvCaseQty,tvApprPrice, tvCaseUom, tvApprovalStatus;
        RelativeLayout rl_load_request_detail;
        LinearLayout ll_status_adapter;

        public ViewHolderCustomer(View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tv_item_ah_load_request_detail);

            tvCaseQty = itemView.findViewById(R.id.tv_case_qty_ah_load_request_detail);
            tvCaseUom = itemView.findViewById(R.id.tv_cs_ah_load_request_detail);
            tvApprPrice = itemView.findViewById(R.id.tv_Appr_qty_ah_load_request_detail);
            tvItemCode = itemView.findViewById(R.id.tv_Item_code_Load_request_adapter);
            rl_load_request_detail = itemView.findViewById(R.id.rl_ah_load_request_detail_adapter);
            ll_status_adapter = itemView.findViewById(R.id.ll_status_adapter);
            tvApprovalStatus = itemView.findViewById(R.id.tv_status_stk_adapter);
        }
    }

    public void updateList(ArrayList<SpecialPriceDataModel> list) {
        loadList = list;
        notifyDataSetChanged();

    }
}
