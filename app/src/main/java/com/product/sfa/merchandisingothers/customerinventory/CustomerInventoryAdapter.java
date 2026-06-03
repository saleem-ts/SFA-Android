package com.product.sfa.merchandisingothers.customerinventory;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.os.Handler;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.text.TextWatcher;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.utils.sqlite.adapter.mechandising.InventoryProductDetailTable;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerInventoryAdapter extends RecyclerView.Adapter<CustomerInventoryAdapter.MyViewHolder> {

    private ArrayList<InventoryProductArrayList> itemListArrayLists;
    private Context context;
    String fromFlag;
    private String ahPage = "ah";
    Boolean isEditing = false;
    InventoryProductListListener listener;
    String transaction_id;



    public CustomerInventoryAdapter(Context context, ArrayList<InventoryProductArrayList> itemListArrayLists, String fromPage,String transaction_id) {
        this.itemListArrayLists = itemListArrayLists;
        this.context = context;
        this.fromFlag = fromPage;
        this.listener = (InventoryProductListListener) context;
        this.transaction_id = transaction_id;
        InventoryProductDetailTable.init(context);

    }
    @Override
    public CustomerInventoryAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_inventory_adapter_merch, parent, false);
        return new CustomerInventoryAdapter.MyViewHolder(view,new CustomTextWatcher());
    }

    @Override
    public void onBindViewHolder(CustomerInventoryAdapter.@NonNull MyViewHolder holder, int position) {
        final InventoryProductArrayList model = itemListArrayLists.get(position); // MODEL
        holder.tvItemCode.setText(model.getPrdCode());
        holder.tvItemName.setText(model.getBrdName());
        holder.tvItemDesc.setText(model.getPrdName());
        holder.tvUomH.setText(model.getUomName());

        if(fromFlag.equals(ahPage) || fromFlag.equals("ahHome") || fromFlag.equals("kpi")){
            holder.ivPlusH.setVisibility(View.INVISIBLE);
            holder.ivMinusH.setVisibility(View.INVISIBLE);
            holder.etUomH.setFocusable(false);
            holder.etUomH.setEnabled(false);
        }

        if (model.getCaseQty().equals("")) {
            holder.etUomH.setText("");
        }
        if(model.getCaseQty().equals("0")){
            holder.etUomH.setText("");
        }
        else {
            holder.etUomH.setText(model.getCaseQty());
        }

        if(model.getIsDone().equals("Y")){
            holder.ivBData.setVisibility(View.VISIBLE);
        }
        else{
            holder.ivBData.setVisibility(View.INVISIBLE);
        }

        holder.ivPlusH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {
                    holder.ivPlusH.startAnimation(AnimationUtils.loadAnimation(context, R.anim.anim_item));
                    holder.etUomH.clearFocus();

                    if (holder.etUomH.getText().length() > 0) {
                        int val = Integer.parseInt(holder.etUomH.getText().toString());
                        val = val + 1;
                        holder.etUomH.setText(String.valueOf(val));
                        itemListArrayLists.get(position).setCaseQty(String.valueOf(val));
                        notifyItemChanged(position);
                        listener.PlusPressed(position,model.getIndex(),String.valueOf(val));
                        isEditing = false;
                    } else {
                        holder.etUomH.setText(String.valueOf(1));
                        isEditing = false;
                        itemListArrayLists.get(position).setCaseQty("1");
                        notifyItemChanged(position);
                        listener.PlusPressed(position,model.getIndex(),String.valueOf(1));
                    }

                }

            }
        });

        holder.ivMinusH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {
                    holder.ivMinusH.startAnimation(AnimationUtils.loadAnimation(context, R.anim.anim_item));
                    holder.etUomH.clearFocus();
                    int qty = InventoryProductDetailTable.GetTotalPrdDetailQty(model.getPrdID(),model.getLocId(),model.getUomID(),transaction_id);
                    if (holder.etUomH.getText().length() > 0) {
                        if(Integer.parseInt(holder.etUomH.getText().toString().trim()) != 0){
                            if(Integer.parseInt(holder.etUomH.getText().toString()) == qty){
                                notifyItemChanged(position);
                                Toast.makeText(context, context.getResources().getString(R.string.Please_adjust_the_quantity_in_the_details), Toast.LENGTH_SHORT).show();

                            }else {
                                int val = Integer.parseInt(holder.etUomH.getText().toString());
                                val = val - 1;
                                holder.etUomH.setText(String.valueOf(val));
                                isEditing = false;
                                itemListArrayLists.get(position).setCaseQty(String.valueOf(val));
                                notifyItemChanged(position);
                                listener.MinusPressed(position,model.getIndex(),String.valueOf(val));
                            }

                        }
                    } else {
                        holder.etUomH.setText("");
                        isEditing = false;
                        itemListArrayLists.get(position).setCaseQty("0");
                        notifyItemChanged(position);
                        listener.MinusPressed(position,model.getIndex(),String.valueOf(0));
                    }


                }

            }
        });

        if(!holder.etUomH.isFocused()){
            holder.etUomH.removeTextChangedListener(holder.textWatcher);
        }
        holder.etUomH.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(fromFlag.equals(ahPage) ){
                    holder.etUomH.getText().clear();
                }

            }
        });

        holder.etUomH.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (b){
                    holder.textWatcher.updatePosition(position,"quantity",model.getIndex(),holder.etUomH);
                    holder.etUomH.addTextChangedListener(holder.textWatcher);
                    isEditing = true;
                }else {
                    holder.etUomH.removeTextChangedListener(holder.textWatcher);
                    isEditing = false;
                }

            }
        });

             holder.relLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.callPopup(model,position,model.getIndex());
            }
        });

    }



    @Override
    public int getItemCount() {
        return itemListArrayLists.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvItemName , tvItemCode, tvItemDesc, tvUomH;
        ImageView ivPlusH,ivMinusH,ivBData;
        EditText etUomH;
        RelativeLayout parent,relLayout;
        public CustomTextWatcher textWatcher;


        public MyViewHolder(@NonNull View itemView,CustomTextWatcher watcher) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tv_Item_Customer_Inv_Adapter);
            tvItemCode = itemView.findViewById(R.id.tv_Item_code_Customer_Inv_Adapter);
            tvItemDesc = itemView.findViewById(R.id.tv_item_name_Customer_Inv_Adapter);
            tvUomH = itemView.findViewById(R.id.tv_Higher_Customer_Inv_Adapter);
            ivPlusH = itemView.findViewById(R.id.iv_plus_Higher_Customer_Inv_Adapter);
            ivMinusH = itemView.findViewById(R.id.iv_minus_Higher_Customer_Inv_Adapter);
            etUomH = itemView.findViewById(R.id.et_Higher_Customer_Inv_Adapter);
            parent = itemView.findViewById(R.id.rl_Customer_Inv_Adapter);
            relLayout = itemView.findViewById(R.id.rl_item_Customer_Inv_Adapter);
            ivBData = itemView.findViewById(R.id.iv_data_present);
            this.textWatcher = watcher;



        }
    }

    public void updateList(ArrayList<InventoryProductArrayList> list) {
        itemListArrayLists = list;
        notifyDataSetChanged();
    }


    public class CustomTextWatcher implements TextWatcher {

    private int position;
    private int listPosition;
    long delay = 1000;
    private String tvFlag;
    long last_text_edit_time = 0;
    String strText = "";
    Handler handler = new Handler();

    private EditText editText;


    public void updatePosition(int position,String tvFlag, int listPosition,EditText editText) {
        this.position = position;
        this.listPosition = listPosition;
        this.tvFlag = tvFlag;
        this.editText = editText;

    }

    @Override
    public void afterTextChanged(Editable s) {
        if(isEditing) {
            strText = s.toString().trim();
            if (tvFlag.equals("quantity")) {
                itemListArrayLists.get(position).setCaseQty(strText);
                if (itemListArrayLists.get(position).getCaseQty().equals("")) {
                    itemListArrayLists.get(position).setCaseQty("0");
                } else {
                    int qty = InventoryProductDetailTable.GetTotalPrdDetailQty(itemListArrayLists.get(position).getPrdID(),itemListArrayLists.get(position).getLocId(),itemListArrayLists.get(position).getUomID(),transaction_id);

                    if(Integer.parseInt(itemListArrayLists.get(position).getCaseQty().toString()) < qty) {
                        itemListArrayLists.get(position).setCaseQty(String.valueOf(qty));
                        editText.setText(String.valueOf(qty));
                        Toast.makeText(context, context.getResources().getString(R.string.Please_adjust_the_quantity_in_the_details), Toast.LENGTH_SHORT).show();
                    }

                }
            }
        }

    }
    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {

    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {

    }

    private  Runnable input_finish_checker = new Runnable() {
        public void run() {
            if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                isEditing = false;
            }
        }
    };

}
}

