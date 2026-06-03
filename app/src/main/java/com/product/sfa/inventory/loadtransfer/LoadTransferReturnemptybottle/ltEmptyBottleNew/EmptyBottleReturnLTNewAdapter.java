package com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle.ltEmptyBottleNew;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle.EmptyBottleReturnDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class EmptyBottleReturnLTNewAdapter extends RecyclerView.Adapter<EmptyBottleReturnLTNewAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<EmptyBottleReturnDataModel> itemList;
    String isPage;

    public EmptyBottleReturnLTNewAdapter(Context cContext, ArrayList<EmptyBottleReturnDataModel> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.isPage = isPage;
    }

    @NonNull
    @Override
    public EmptyBottleReturnLTNewAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemsUOMTableAdapter.init(cContext);

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.lt_emptybottle_return_header_new_adapter, parent, false);
        return new EmptyBottleReturnLTNewAdapter.ViewHolderItem(view, cContext);


    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderItem holder, int position) {
//        try {
            final EmptyBottleReturnDataModel model = itemList.get(position);
            holder.tvSysQty.setText(model.getSys_qty());
            holder.tvBalQty.setText(model.getReturn_qty_du());
            holder.tvItemcode.setText(model.getItemID());
            holder.tvItemName.setText(model.getItemname());
            holder.tvTranQty.setText(model.getBal_Qty());
//        if (isPage.equals("Header"))
//        {
//            holder.rlLiMinus.setVisibility(View.INVISIBLE);
//            holder.rlLiPlus.setVisibility(View.INVISIBLE);
//        }

            holder.tvTranQty.addTextChangedListener(
                    new CustomTextWatcher(holder.tvTranQty, holder.tvSysQty, holder.tvBalQty, model)); // Pass the model here


            holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.tvTranQty.clearFocus();

                    // Retrieve current value from tvAdjQty, default to 0 if empty
                    String adjQtyText = holder.tvTranQty.getText().toString().trim();
                    int currentAdjQty = adjQtyText.isEmpty() ? 0 : Integer.parseInt(adjQtyText);

                    // Convert the model's return quantity to integer
                    int returnQty = Integer.parseInt(holder.tvSysQty.getText().toString().trim());

                    // Check if the current quantity can be incremented
                    if (currentAdjQty < returnQty) {
                        currentAdjQty++; // Increment the current quantity
                        holder.tvTranQty.setText(String.valueOf(currentAdjQty)); // Update tvAdjQty with the new value

                        // Update the remaining quantity
                        int remainingQty = returnQty - currentAdjQty;
                        holder.tvBalQty.setText(String.valueOf(remainingQty));
                        model.setReturn_qty(String.valueOf(currentAdjQty));
                        model.setBal_Qty(String.valueOf(remainingQty));

                        // Optional: Update the model if needed
                        // batch_list.get(position).setAdjQty(String.valueOf(currentAdjQty));
                        // batch_list.get(position).setLiQty(String.valueOf(remainingQty));
                    }
                }
            });


//
            holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.tvTranQty.clearFocus();

                    // Retrieve current value from tvAdjQty, default to 0 if empty
                    String adjQtyText = holder.tvTranQty.getText().toString().trim();
                    int currentAdjQty = adjQtyText.isEmpty() ? 0 : Integer.parseInt(adjQtyText);

                    // Check if the current quantity can be decremented
                    if (currentAdjQty > 0) {
                        currentAdjQty--; // Decrement the current quantity
                        holder.tvTranQty.setText(String.valueOf(currentAdjQty)); // Update tvAdjQty with the new value

                        // Update the remaining quantity
                        int returnQty = Integer.parseInt(holder.tvSysQty.getText().toString().trim());
                        int remainingQty = returnQty - currentAdjQty;
                        holder.tvBalQty.setText(String.valueOf(remainingQty));
                        model.setReturn_qty(String.valueOf(currentAdjQty));
                        model.setBal_Qty(String.valueOf(remainingQty));

                        // Optional: Update the model if needed
                        // batch_list.get(position).setAdjQty(String.valueOf(currentAdjQty));
                        // batch_list.get(position).setLiQty(String.valueOf(remainingQty));
                    }
                }
            });

//        } catch (Exception ex) {
//            ex.printStackTrace();
//        }


    }

    @Override
    public int getItemCount() {

        return itemList.size();
    }
    @Override
    public long getItemId(int position) {

        return super.getItemId(position);
    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvItemName, tvItemcode, tvUom, tvSysQty, etLiQty;
        ImageView ivMinus, ivPlus;
        TextView tvBalQty;
        EditText tvTranQty;
        RelativeLayout rlAdjPlus, rlLiPlus, rlAdjMinus, rlLiMinus;

        public ViewHolderItem(View itemView, Context cContext) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvItemcode = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            ivMinus = itemView.findViewById(R.id.iv_minus_case_sales_adapter1);
            ivPlus = itemView.findViewById(R.id.iv_plus_case_sales_adapter);
            tvUom = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
            tvSysQty = itemView.findViewById(R.id.tv_cs_price_value_return_adapter_adapter);
            rlAdjPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter1);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            rlAdjMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter);
            tvTranQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);
            tvBalQty = itemView.findViewById(R.id.tv_adj_csqty_sales_adapter1);
        }
    }

    public static class CustomTextWatcher implements TextWatcher {
        private EditText tvAdjQty;
        private TextView tvUomQty;
        private TextView tvRetQty;
        private EmptyBottleReturnDataModel model; // Add this line


        public CustomTextWatcher(EditText tvAdjQty, TextView tvUomQty, TextView tvRetQty, EmptyBottleReturnDataModel model) {
            this.tvAdjQty = tvAdjQty;
            this.tvUomQty = tvUomQty;
            this.tvRetQty = tvRetQty;
            this.model = model;
        }

        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
        }

        @Override
        public void afterTextChanged(Editable editable) {
            String strText = editable.toString().trim();
            try {

                // Convert maxQty and inputValue to integers safely
                int maxQty;
                try {
                    maxQty = Integer.parseInt(tvUomQty.getText().toString());
                } catch (NumberFormatException e) {
                    maxQty = 0;
                }

                int inputValue;
                try {
                    inputValue = strText.isEmpty() ? 0 : Integer.parseInt(strText);
                } catch (NumberFormatException e) {
                    inputValue = 0;
                }

                // Cap the inputValue to maxQty
                if (inputValue > maxQty) {
                    inputValue = maxQty;
                    tvAdjQty.setText(String.valueOf(inputValue));
                    tvAdjQty.setSelection(tvAdjQty.getText().length()); // Move cursor to end
                }

                // Update tvRetQty
                int remainingQty = maxQty - inputValue;
                tvRetQty.setText(String.valueOf(remainingQty));
                model.setReturn_qty(String.valueOf(inputValue));
                model.setBal_Qty(String.valueOf(remainingQty));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

    }
    public void updateList(ArrayList<EmptyBottleReturnDataModel> list) {
        itemList = list;
        notifyDataSetChanged();
    }
}
