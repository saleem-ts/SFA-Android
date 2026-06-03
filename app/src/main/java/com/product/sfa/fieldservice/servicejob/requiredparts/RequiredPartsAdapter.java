package com.product.sfa.fieldservice.servicejob.requiredparts;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.os.Handler;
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

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class RequiredPartsAdapter extends RecyclerView.Adapter<RequiredPartsAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<SalesDetailDataModel> itemList;
    Boolean isEditing = false;


    public RequiredPartsAdapter(Context cContext, ArrayList<SalesDetailDataModel> itemList){
        this.cContext=cContext;
        this.itemList =itemList;
    }
    @Override
    public RequiredPartsAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_required_parts, parent, false);
        return new RequiredPartsAdapter.ViewHolderCustomer(view,new CustomTextWatcher(), cContext);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        final SalesDetailDataModel model= itemList.get(position);

        holder.tv_item_name.setText(model.getItm_code());
        holder.tv_item_id.setText(model.getItm_name());
        holder.tvUomName.setText(model.getHuomname());
        if(model.getCaseQty().equals("0")){
            holder.etQty.setText("");
        }
        else {
            holder.etQty.setText(model.getCaseQty());
        }



        holder.rlPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {
//                    holder.ivPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                    holder.etQty.clearFocus();
//                    if (holder.etQty.getText().length() > 0){
//
//                        int val = Integer.parseInt(holder.etQty.getText().toString());
//                        val = val + 1;
//                        holder.etQty.setText(String.valueOf(val));
//                        isEditing = false;
//                    }else{
//                        holder.etQty.setText(String.valueOf(0));
//
//                    }
                    holder.ivPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etQty.clearFocus();
                    if (holder.etQty.getText().length() > 0){
                        int val = Integer.parseInt(holder.etQty.getText().toString());
                            val = val + 1;
                            holder.etQty.setText(String.valueOf(val));
                            model.setCaseQty(String.valueOf(val));
                            isEditing = false;


                    }else{
                        holder.etQty.setText(String.valueOf(1));
                        model.setCaseQty("1");


                    }
                }
            }
        });

        holder.rlMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {
//                    holder.ivMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                    holder.etQty.clearFocus();
//                    if (  Integer.parseInt(holder.etQty.getText().toString()) != 0) {
//                        int val = Integer.parseInt(holder.etQty.getText().toString());
//                        val = val - 1;
//                        holder.etQty.setText(String.valueOf(val));
//                        isEditing = false;
//                    }
                    holder.ivMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etQty.clearFocus();
                    if (holder.etQty.getText().length() > 0) {
                        int val = Integer.parseInt(holder.etQty.getText().toString());
                        if (val > 0) {
                            val = val - 1;
                            holder.etQty.setText(String.valueOf(val));
                            model.setCaseQty(String.valueOf(val));
                            isEditing = false;
                        }

                    }
                    else {
                        holder.etQty.setText("");
                        model.setCaseQty("0");
                    }

                }
            }
        });
        if (!holder.etQty.isFocused()) {

            holder.etQty.removeTextChangedListener(holder.textWatcher);
        }
        holder.etQty.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                holder.etQty.getText().clear();
            }
        });
        holder.etQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (b) {

//                    holder.etCaseQty.getText().clear();
                    holder.textWatcher.updatePosition(position, "case", model.getIndex(),holder.etQty);
                    holder.etQty.addTextChangedListener(holder.textWatcher);
                    isEditing = true;
                } else {

                    holder.etQty.removeTextChangedListener(holder.textWatcher);
                    isEditing = false;
                }

            }
        });

    }


    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tv_item_name, tv_item_id,tvUomName;
        RelativeLayout rlPlus,rlMinus;
        ImageView ivPlus,ivMinus;
        EditText etQty;
        public CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView, CustomTextWatcher watcher, Context context) {
            super(itemView);
            tv_item_name = itemView.findViewById(R.id.tv_item_code_invoice_summary_adapter);
            tv_item_id = itemView.findViewById(R.id.tv_item_name_invoice_summary_adapter);
            rlPlus = itemView.findViewById(R.id.rl_adj_plus_qlty_detail_fragment);
            rlMinus = itemView.findViewById(R.id.rl_adj_minus_qlty_detail_fragment);
            ivPlus = itemView.findViewById(R.id.iv_plus_qlty_load_in_fragment);
            ivMinus = itemView.findViewById(R.id.iv_minus_qlty_load_in_fragment);
            etQty = itemView.findViewById(R.id.et_minus_qlty_load_in_fragment);
            tvUomName = itemView.findViewById(R.id.tv_pc_details_adapter);
            this.textWatcher = watcher;


        }
    }

    public void updateList(ArrayList<SalesDetailDataModel> list) {
        itemList = list;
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
        private EditText etCaseQty;


        public void updatePosition(int position,String tvFlag, int listPosition,EditText etCaseQty) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.etCaseQty = etCaseQty;


        }

        @Override
        public void afterTextChanged(Editable s) {
            if(isEditing) {
                strText = s.toString().trim();

                    if (tvFlag.equals("case")) {
                        itemList.get(position).setCaseQty(strText);
                        if (itemList.get(position).getCaseQty().equals("")) {
                            itemList.get(position).setCaseQty("0");
                        }
                    }

            }

        }
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            //Log.d("piece",etPieceQty.toString());
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
//            handler.removeCallbacks(input_finish_checker);
//            handler.removeCallbacks(null)Log.d("piece",etPieceQty.toString());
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