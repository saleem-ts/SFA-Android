package com.product.sfa.inventory.inventoryreconfirmation.inventoryreconnew;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import java.util.ArrayList;

public class InvRecnfrmDetailNewAdapter extends RecyclerView.Adapter<InvRecnfrmDetailNewAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    BatchTotal totListener;
    String uomId, ItemID, spec;


    public InvRecnfrmDetailNewAdapter(Context cContext, ArrayList<BatchArrayList> batch_list, String ItemID, String spec) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.ItemID = ItemID;
        this.spec = spec;

    }
    @NonNull
    @Override
    public InvRecnfrmDetailNewAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.inv_reconfrm_detail_new_adapter, parent, false);
        return new InvRecnfrmDetailNewAdapter.ViewHolderCustomer(view);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }
    @Override
    public void onBindViewHolder(@NonNull InvRecnfrmDetailNewAdapter.ViewHolderCustomer holder, int position) {
        try {

            final BatchArrayList model = batch_list.get(position);

            uomId = RouteItemsTableAdapter.getBaseUom(ItemID);


            holder.tvBatchDate.setText(model.getBatchNumber());
            holder.tvBatchCode.setText(model.getBatch_Date());

            if (LoginSharedPref.getIsSystemStkEnable().equals("Y")) {
                holder.tvUomQty.setVisibility(View.VISIBLE);
                holder.etAdjQty.setVisibility(View.VISIBLE);
                holder.tvUomQty.setText(model.getBatchQty());
                holder.etAdjQty.setText((model.getAdjQty()));

            }
            if (spec.equals("S")) {
                holder.etAdjQty.setVisibility(View.INVISIBLE);
                holder.tvUomQty.setVisibility(View.INVISIBLE);
                holder.etLiQty.setVisibility(View.INVISIBLE);
                holder.tvUom.setVisibility(View.INVISIBLE);
            }
            holder.tvUom.setText(ItemsUOMTableAdapter.getSingleUomName(uomId));
            holder.tvUomAdj.setText(ItemsUOMTableAdapter.getSingleUomName(uomId));
            holder.tvUomExs.setText(ItemsUOMTableAdapter.getSingleUomName(uomId));
            holder.etLiQty.setText((model.getPhy_stk()));

//        holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                holder.etLiQty.clearFocus();
//                if (holder.etLiQty.getText().length() > 0) {
////                    if (Integer.parseInt(model.getBatchQty()) > Integer.parseInt(holder.etLiQty.getText().toString())) {
//
//                    int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                    val = val + 1;
//                    holder.etLiQty.setText(String.valueOf(val));
//                    int Value = Integer.parseInt(model.getBatchQty()) - val;
//                    holder.etAdjQty.setText(String.valueOf(Value));
//                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
//                    batch_list.get(position).setPhy_stk(holder.etLiQty.getText().toString());
//                    isEditing = false;
//                    totListener.updateTotal();
//                    upDatePhyStock(ItemID,batch_list.get(position).getBatchNumber(),batch_list.get(position).getPhy_stk(),batch_list.get(position).getAdjQty());
////                   // N
////                    }
//                } else {
//                    holder.etLiQty.setText(String.valueOf(0));
//                }
//
//            }
//        });

//        holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                {
//                    holder.rlLiMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                    holder.etLiQty.clearFocus();
//                    if (!holder.etLiQty.getText().toString().equals("")) {
//                        if (Integer.parseInt(holder.etLiQty.getText().toString()) != 0) {
//                            int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                            val = val - 1;
//                            if (val > 0) {
//                                val = val;
//                            } else {
//                                val = 0;
//                            }
//                            holder.etLiQty.setText(String.valueOf(val));
//                            int Value = Integer.parseInt(model.getBatchQty()) - val;
//                            holder.etAdjQty.setText(String.valueOf(Value));
//
//                            batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
//                            batch_list.get(position).setPhy_stk(holder.etLiQty.getText().toString());
//                            isEditing = false;
//                            totListener.updateTotal();
//                            upDatePhyStock(ItemID,batch_list.get(position).getBatchNumber(),batch_list.get(position).getPhy_stk(),batch_list.get(position).getAdjQty());
//
//                        }
//                    }
//
//
//
//                }
//            }
//        });


//        holder.etLiQty.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                holder.etLiQty.getText().clear();
//
//            }
//        });

//        holder.etLiQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
//            @Override
//            public void onFocusChange(View view, boolean b) {
//                if (b) {
//                    //if(Integer.parseInt(holder.etHUom.getText().toString().trim()) < Integer.parseInt(model.getHQty()))
//                    {
//                        holder.textWatcher.updatePosition(position, "liQty", model.getIndex(), holder.etLiQty, holder.tvUomQty, holder.etAdjQty);
//                        holder.etLiQty.addTextChangedListener(holder.textWatcher);
//                        isEditing = true;
//                    }
//                } else {
//                    holder.etLiQty.removeTextChangedListener(holder.textWatcher);
//                    isEditing = false;
//                }
//            }
//        });
//        holder.etAdjQty.setSelection(holder.etAdjQty.getText().length());
//        holder.etLiQty.setSelection(holder.etLiQty.getText().length());
////
        }catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    @Override
    public int getItemCount() {
        return batch_list.size();
    }
    public boolean isNumberValid(String number) {

        return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");
    }
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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
    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvBatchCode;

        TextView tvBatchDate, etLiQty;
        TextView tvUom,tvUomAdj,tvUomExs;
        TextView tvUomQty;
        ImageView ivMinus, ivPlus;

        EditText etAdjQty;
        // RelativeLayout rlCustomerItems;
        RelativeLayout rlAdjPlus, rlLiPlus, rlAdjMinus, rlLiMinus;

//        public InvReconfirmBatchDetailAdapter.CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@org.checkerframework.checker.nullness.qual.NonNull View itemView) {
            super(itemView);
            //  rlCustomerItems= itemView.findViewById(R.id.rl_customer_profile_adapter);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            ivMinus = itemView.findViewById(R.id.iv_minus_case_sales_adapter1);
            ivPlus = itemView.findViewById(R.id.iv_plus_case_sales_adapter);
            tvUom = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
            tvUomAdj = itemView.findViewById(R.id.tv_cs_bal_adapter);
            tvUomExs = itemView.findViewById(R.id.tv_cs_bal_transfer_out_adapter);
            tvUomQty = itemView.findViewById(R.id.tv_cs_price_value_return_adapter_adapter);
            rlAdjPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter1);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            rlAdjMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter);
            etLiQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            etAdjQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);

//            this.textWatcher = watcher;

        }
    }

    public void updateList(ArrayList<BatchArrayList> list) {
        batch_list = list;
        notifyDataSetChanged();

    }
}
