package com.product.sfa.customer.customeroperation.customercoupon;

import android.content.Context;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ReturnEmptyBottlesAdapter extends RecyclerView.Adapter<ReturnEmptyBottlesAdapter.ViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<CustomerCouponDatamodel> coupon_collection_list;
    Animation fadeInAnimation;
    ReturnEmptyBottlesListener listener;
    Boolean isEditing = false;

    public ReturnEmptyBottlesAdapter(Context cContext, ArrayList<CustomerCouponDatamodel> coupon_collection_list) {
        this.cContext = cContext;
        this.coupon_collection_list = coupon_collection_list;
        this.listener = (ReturnEmptyBottlesListener) cContext;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }

    @NotNull
    @Override
    public ReturnEmptyBottlesAdapter.ViewHolder onCreateViewHolder( @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_bottles_adapter, parent, false);
        return new ViewHolder(view,new CustomTextWatcher());
    }

    @Override
    public void onBindViewHolder( @NotNull ReturnEmptyBottlesAdapter.ViewHolder holder, int position) {
        final CustomerCouponDatamodel model = coupon_collection_list.get(position);
        try {
            holder.tvCouponName.setText(model.getPrdCode());
            holder.tvCouponDesc.setText(model.getPrd_Name());
            holder.etRetQty.setText(model.getQty());
            holder.tvAvailable.setText(model.getRbCount());
            holder.tvDepositValue.setText(model.getDepositValue());
            holder.tvVanStock.setText(model.getInv_InvoiceID());
            final int maxQuantity = Integer.parseInt(model.getRbCount()); // Maximum allowed quantity
            holder.ivplus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    //   try {
                    holder.etRetQty.clearFocus();
                    String text = holder.etRetQty.getText().toString().trim();
                    int currentVal = text.isEmpty() ? 0 : Integer.parseInt(text);

                    if (currentVal < maxQuantity) {
                        int newVal = currentVal + 1;
                        holder.etRetQty.setText(String.valueOf(newVal));

                        coupon_collection_list.get(position).setQty(String.valueOf(newVal));
                        double LineTotal = newVal * Double.parseDouble(model.getDepositValue());
                        holder.tvLineTotal.setText(String.valueOf(LineTotal));
                        coupon_collection_list.get(position).setLineTotal(String.valueOf(LineTotal));
                        notifyItemChanged(position);
                        listener.PlusMinus(position, model.getPrd_ID(), String.valueOf(newVal));
                    } else {
                        showAlertDialog(
                                cContext.getResources().getString(R.string.alert),
                                cContext.getResources().getString(R.string.Cannot_exceed_maximum_quantity_of) + maxQuantity,
                                cContext.getResources().getString(R.string.ok),
                                "",
                                ""
                        );
                    }
//                } catch (Exception e) {
//                    showAlertDialog(cContext.getResources().getString(R.string.alert), String.valueOf(e),
//                            cContext.getResources().getString(R.string.ok), "", "");
//                }
                }
            });

            holder.ivminus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    try {
                        holder.etRetQty.clearFocus();
                        String text = holder.etRetQty.getText().toString().trim();
                        int currentVal = text.isEmpty() ? 0 : Integer.parseInt(text);

                        if (currentVal > 0) {
                            int newVal = currentVal - 1;
                            holder.etRetQty.setText(String.valueOf(newVal));
                            coupon_collection_list.get(position).setQty(String.valueOf(newVal));

                            double LineTotal = newVal * Double.parseDouble(model.getDepositValue());
                            holder.tvLineTotal.setText(String.valueOf(LineTotal));
                            coupon_collection_list.get(position).setLineTotal(String.valueOf(LineTotal));
                            notifyItemChanged(position);
                            listener.PlusMinus(position, model.getPrd_ID(), String.valueOf(newVal));
                        }
                    } catch (Exception e) {
                        showAlertDialog(cContext.getResources().getString(R.string.alert), String.valueOf(e),
                                cContext.getResources().getString(R.string.ok), "", "");
                    }
                }
            });

            holder.etRetQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (holder.etRetQty.getText().toString().equals("0")) {
                        holder.etRetQty.getText().clear();
                    }
                }
            });

            holder.etRetQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean hasFocus) {
                    if (hasFocus) {
                        if (holder.etRetQty.getText().toString().equals("0")) {
                            holder.etRetQty.getText().clear();
                        }
                        holder.textWatcher.updatePosition(position, "quantity", position, holder.etRetQty);
                        holder.etRetQty.addTextChangedListener(holder.textWatcher);
                        isEditing = true;
                    } else {
                        holder.etRetQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public int getItemCount() {
        return coupon_collection_list.size();
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvCouponName,tvCouponDesc,tvDepositValue,tvLineTotal,tvAvailable;
        TextView tvVanStock;
        ImageView ivplus,ivminus;
        EditText etRetQty;
        public CustomTextWatcher textWatcher;



        public ViewHolder(View itemView,CustomTextWatcher watcher) {
            super(itemView);

            tvCouponName = itemView.findViewById(R.id.tv_coupon_name);
            tvCouponDesc = itemView.findViewById(R.id.tv_coupon_desc);
            tvVanStock = itemView.findViewById(R.id.tv_van_stk);
            ivplus = itemView.findViewById(R.id.iv_plus_Higher_Load_Request_adapter);
            ivminus= itemView.findViewById(R.id.iv_minus_Higher_Load_Request_adapter);
            etRetQty= itemView.findViewById(R.id.et_selected);
            tvDepositValue= itemView.findViewById(R.id.tv_deposit_value);
            tvLineTotal= itemView.findViewById(R.id.tv_line_total_value);
            tvAvailable= itemView.findViewById(R.id.tv_available);
            this.textWatcher = watcher;


        }

    }

    public void updateList(ArrayList<CustomerCouponDatamodel> list) {
        coupon_collection_list = list;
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
            if (!isEditing) return;

            String strText = s.toString().trim();

            // Prevent any action if the EditText is currently being updated programmatically
            editText.removeTextChangedListener(this);

            try {
                if (tvFlag.equals("quantity")) {
                    int maxQuantity = 0;
                    int newQty = 0;

                    try {
                        maxQuantity = Integer.parseInt(coupon_collection_list.get(position).getRbCount());
                    } catch (NumberFormatException e) {
                        maxQuantity = 0; // default to 0 if rbCount is invalid
                    }

                    if (strText.isEmpty()) {
                        strText = "0"; // treat empty as 0
                    }

                    try {
                        newQty = Integer.parseInt(strText);
                    } catch (NumberFormatException e) {
                        newQty = 0; // treat invalid input as 0
                        strText = "0";
                    }

                    if (newQty > maxQuantity) {
                        strText = String.valueOf(maxQuantity);
                        newQty = maxQuantity;
                        editText.setText(strText);
                        editText.setSelection(strText.length()); // Move cursor to end
                    }

                    coupon_collection_list.get(position).setQty(strText);
                    listener.PlusMinus(position, coupon_collection_list.get(position).getPrd_ID(), strText);
                }
            }  catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
            }

            editText.addTextChangedListener(this);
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