package com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle.ltEmptyBottleNew;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadtransfer.LoadTransferListener;
import com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle.EmptyBottleReturnDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class EmptyBottleHeaderNewAdapter extends RecyclerView.Adapter<EmptyBottleHeaderNewAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<EmptyBottleReturnDataModel> itemList;
    String isPage;
    LoadTransferListener listener;

    public EmptyBottleHeaderNewAdapter(Context cContext, ArrayList<EmptyBottleReturnDataModel> itemList, String isPage) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.isPage = isPage;
//        listener = (LoadTransferListener) cContext;
    }

    @Override
    public EmptyBottleHeaderNewAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemsUOMTableAdapter.init(cContext);

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_transfer_emptybottle_header_new_adapter, parent, false);
        return new EmptyBottleHeaderNewAdapter.ViewHolderItem(view, cContext);


    }


    @Override
    public long getItemId(int position) {

        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(EmptyBottleHeaderNewAdapter.@NonNull ViewHolderItem holder, int position) {
//        try{itemList = {ArrayList@35254}  size = 2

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

//        } else if (isPage.equals("header")) {
//            holder.tvTotalQty.setVisibility(View.GONE);
//            holder.llVanStk.setVisibility(View.GONE);
//            holder.tvApprovalStatus.setVisibility(View.GONE);
//            holder.tv_txt.setVisibility(View.GONE);
//
//        }else if (isPage.equals("Approvel")) {
//            holder.tvTotalQty.setVisibility(View.GONE);
//            if (model.getApproval_status().equals("A")) {
//                holder.tv_txt.setVisibility(View.VISIBLE);
//                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
//                holder.tvApprovalStatus.setText("Item Transfer Approved");
//                holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
//
//            }
//            else if(model.getApproval_status().equals("R")) {
//                holder.tv_txt.setVisibility(View.VISIBLE);
//                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
//                holder.tvApprovalStatus.setText("Item Transfer Rejected");
//                holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
//            }
//            else {
//                holder.tvApprovalStatus.setVisibility(View.GONE);
//                holder.tv_txt.setVisibility(View.GONE);
//            }
//
//        }
//
//        if(model.getCurntStkQtyH().equals("0")){
//            holder.tvCurrStkUomH.setText("-");
//        }
//        if(model.getCurntStkQtyL().equals("0")){
//            holder.tvCurrStkUomL.setText("-");
//        }
//
//        if(model.getOffloadHQty().equals("0")){
//            holder.tvOffloadUomH.setText("-");
//        }
//        if(model.getOffloadLQty().equals("0")){
//            holder.tvOffloadUomL.setText("-");
//        }
//
//        if(model.getBalVanHQty().equals("0")){
//            holder.tvBalVanUomH.setText("-");
//        }
//        if(model.getBalVanLQty().equals("0")){
//            holder.tvBalVanUomL.setText("-");
//        }
        if (isPage.equals("addNew")) {


            holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(cContext, EmptyBottleReturnLTNewActivity.class);
                    intent.putExtra("itemId", model.getItemCode());
                    intent.putExtra("itemname", model.getItemname());
                    intent.putExtra("index", model.getIndex());
                    ((Activity) cContext).startActivityForResult(intent, 1);
                }

            });
        }
//
//            if (Integer.parseInt(model.getOffloadHQty()) > 0 || Integer.parseInt(model.getOffloadLQty()) > 0) {
//                holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
//            } else {
//                holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#f4f4f4"));
//            }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//        }

        }




    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvItemName, tvItemcode, tvUom, tvUomQty,tvAdjQty;
        ImageView ivMinus, ivPlus;
        TextView tvRetQty;
        RelativeLayout rlAdjPlus, rlLiPlus, rlAdjMinus, rlLiMinus,rlItemParentLayout;



        public ViewHolderItem(@NonNull View itemView, Context context) {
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
            tvRetQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            rlItemParentLayout = itemView.findViewById(R.id.cl_layout_sales_adapter);
        }
    }
    public void updateList(ArrayList<EmptyBottleReturnDataModel> list) {
        itemList = list;
        notifyDataSetChanged();
    }

}