package com.product.sfa.merchandisingothers.SpecialPrice;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandising.ItemPricing.PriceChangeDataModel;

import java.util.ArrayList;

public class SpecialPriceChangeAdapter extends RecyclerView.Adapter<SpecialPriceChangeAdapter.ViewHolderItem> {
    private Context cContext;
    private ArrayList<PriceChangeDataModel> item_list;
    String allocate;
    SpecialPriceListner listner;

    private boolean isEditing = false;
    public SpecialPriceChangeAdapter(Context cContext, ArrayList<PriceChangeDataModel> item_list,String allocate) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.allocate = allocate;
        this.listner = (SpecialPriceListner) cContext;


    }

    @NonNull
    @Override
    public SpecialPriceChangeAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_price_change_req, parent, false);
        return new ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(@NonNull SpecialPriceChangeAdapter.ViewHolderItem holder, int position) {

        PriceChangeDataModel model = item_list.get(position);
        holder.tvUomName.setText(model.getUomName()+"("+model.getUomUpc()+")");
        holder.tvStdPrice.setText(model.getStdPrice());
        holder.tvSpclPrice.setText(model.getSpclPrice());

    if (model.getUpdatePrice().equals("0.00")) {
        holder.etUpdatePrice.setText("");
    } else {
        holder.etUpdatePrice.setText(model.getUpdatePrice());
        holder.etUpdatePrice.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (holder.etUpdatePrice.getText().length() > 0) {
                    model.setUpdatePrice(String.valueOf(editable));
                } else {
                    model.setUpdatePrice("");
                    //model.setUpdatePrice(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble("0")));
                }

            }

        });
// Add the new TextWatcher
      //  holder.etUpdatePrice.addTextChangedListener(holder.textWatcher);

        // Clear "0" when user focuses on the EditText
        holder.etUpdatePrice.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus && holder.etUpdatePrice.getText().toString().equals("0")) {
                holder.etUpdatePrice.setText("");
            } else if (!hasFocus && holder.etUpdatePrice.getText().toString().isEmpty()) {
                holder.etUpdatePrice.setText("0"); // Restore "0" if empty after losing focus
            }
        });
        holder.etUpdatePrice.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE || actionId == EditorInfo.IME_ACTION_NEXT) {
                String val = holder.etUpdatePrice.getText().toString().trim();
                if (!val.isEmpty()) {
                    model.setUpdatePrice(String.valueOf(val));
                    if (allocate.equals("Y")) {
                    listner.priceChange(val, holder.getAdapterPosition(), position);
                    }
                }
                return true; // Consume the event
            }
            return false;
        });

}
//        else{
//        holder.etUpdatePrice.setText(model.getUpdatePrice());
//
//
//        holder.etUpdatePrice.setOnFocusChangeListener((v, hasFocus) -> {
//            if (hasFocus) {
//                holder.etUpdatePrice.postDelayed(() -> {
//                    if (holder.etUpdatePrice.hasFocus()) {
//                        holder.etUpdatePrice.setSelection(holder.etUpdatePrice.getText().length()); // Set selection only if still focused
//                    }
//                }, 100);
//            }
//        });
//        holder.etUpdatePrice.setImeOptions(EditorInfo.IME_FLAG_NO_FULLSCREEN);
//        holder.etUpdatePrice.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
//
//            @Override
//            public void onTextChanged(CharSequence s, int start, int before, int count) {
//
//            }
//
//            @Override
//            public void afterTextChanged(Editable editable) {
//                if (isEditing) return;  // Prevent recursion
//
//                isEditing = true;  // Lock to prevent infinite loop
//                holder.etUpdatePrice.removeTextChangedListener(this);
//
//                if (editable.length() > 0) {
//                    model.setUpdatePrice(String.valueOf(editable));
//                  //  listner.priceChange(editable.toString().trim(), holder.getAdapterPosition(),position);
//                } else {
//                    //listner.priceChange("", holder.getAdapterPosition(),position);
//                }
//
//                holder.etUpdatePrice.addTextChangedListener(this);
//                isEditing = false;  // **Reset flag to allow future updates**
//            }
//        });
////
//
//        holder.etUpdatePrice.setOnEditorActionListener((v, actionId, event) -> {
//            if (actionId == EditorInfo.IME_ACTION_DONE || actionId == EditorInfo.IME_ACTION_NEXT) {
//                String val = holder.etUpdatePrice.getText().toString().trim();
//                if (!val.isEmpty()) {
//                    model.setUpdatePrice(String.valueOf(val));
//                    listner.priceChange(val, holder.getAdapterPosition(), position);
//                }
//                return true; // Consume the event
//            }
//            return false;
//        });
//    }
    }


    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvUomName, tvStdPrice, tvSpclPrice, tvPriceRange;
        EditText etUpdatePrice;
        CardView cvEditPrice;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvUomName = itemView.findViewById(R.id.tv_cs);
            tvStdPrice = itemView.findViewById(R.id.tv_cs_std_price);
            tvSpclPrice = itemView.findViewById(R.id.tv_cs_spcl_price);
         //   tvPriceRange = itemView.findViewById(R.id.tv_cs_price_range);
            etUpdatePrice = itemView.findViewById(R.id.et_cs_update_price);
            cvEditPrice = itemView.findViewById(R.id.cv_edit_price);

        }
    }

    public void updateAllocateValue(String newAllocate) {
        this.allocate = newAllocate;  // Update the allocate value inside adapter
        notifyDataSetChanged();       // Refresh UI
    }


}