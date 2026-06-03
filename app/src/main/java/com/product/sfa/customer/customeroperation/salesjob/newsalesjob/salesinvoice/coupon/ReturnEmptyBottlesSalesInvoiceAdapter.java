package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.coupon;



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
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.customer.customeroperation.customercoupon.ReturnEmptyBottlesListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Locale;

public class ReturnEmptyBottlesSalesInvoiceAdapter extends RecyclerView.Adapter<ReturnEmptyBottlesSalesInvoiceAdapter.ViewHolder> implements CustomAlertDialogOld.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<CustomerCouponDatamodel> coupon_collection_list;
    Animation fadeInAnimation;
    ReturnEmptyBottlesListener listener;
    Boolean isEditing = false;
    String count;
    String CouponCount;
    private int totalQty = 0;

    public ReturnEmptyBottlesSalesInvoiceAdapter(Context cContext, ArrayList<CustomerCouponDatamodel> coupon_collection_list,String count,String CouponCount) {
        this.cContext = cContext;
        this.coupon_collection_list = coupon_collection_list;
        this.listener = (ReturnEmptyBottlesListener) cContext;
        this.count = count;
        this.CouponCount = CouponCount;
        fadeInAnimation= AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
    }

    @NotNull
    @Override
    public ReturnEmptyBottlesSalesInvoiceAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_bottles_sales_invoice_adapter, parent, false);
        return new ReturnEmptyBottlesSalesInvoiceAdapter.ViewHolder(view,new CustomTextWatcher());
    }

    @Override
    public void onBindViewHolder(@NotNull ReturnEmptyBottlesSalesInvoiceAdapter.ViewHolder holder, int position) {
        final CustomerCouponDatamodel model = coupon_collection_list.get(position);
        try {

            holder.tvCouponName.setText(model.getPrdCode());
            holder.tvCouponDesc.setText(model.getPrd_Name());
            holder.etRetQty.setText(model.getQty());
            holder.tvVanStock.setText(model.getRbCount());
            holder.tvAvailable.setText(model.getRbCount());
            holder.tv_Invoice.setText(model.getInv_InvoiceID());
            if (!model.getDepositValue().equals(""))
                holder.tvDepositValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(model.getDepositValue()))));
            holder.tvLineTotal.setText((String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(coupon_collection_list.get(position).getLineTotal())))));


            holder.ivplus.setOnClickListener(view -> {
                try {
                    holder.etRetQty.clearFocus();
                    int currentVal = holder.etRetQty.getText().length() > 0
                            ? Integer.parseInt(holder.etRetQty.getText().toString())
                            : 0;
                    int rbCount = Integer.parseInt(model.getRbCount());
                    int couponLimit = Integer.parseInt(CouponCount);

                    // Calculate the total quantity used across all cells
                    int totalUsedQty = 0;
                    for (CustomerCouponDatamodel item : coupon_collection_list) {
                        totalUsedQty += Integer.parseInt(item.getQty());
                    }

                    // Calculate the remaining quantity available for this cell
                    int remainingQty = couponLimit - (totalUsedQty - currentVal);
                    int maxAllowedForThisCell = Math.min(rbCount, remainingQty);

                    // Check if incrementing the value is within the allowed limits
                    //   if (currentVal + 1 <= maxAllowedForThisCell) {
                    if (currentVal + 1 <= Integer.parseInt(model.getRbCount())) {
                        currentVal++;
                        holder.etRetQty.setText(String.valueOf(currentVal));
                        coupon_collection_list.get(position).setQty(String.valueOf(currentVal));
                        coupon_collection_list.get(position).setLineTotal(String.valueOf(currentVal * Double.parseDouble(model.getDepositValue())));

                        notifyItemChanged(position);
                        listener.PlusMinus(position, model.getPrd_ID(), String.valueOf(currentVal));
                        isEditing = false;
                    } else {
                        showAlertDialog(cContext.getResources().getString(R.string.Limit_Reached), cContext.getResources().getString(R.string.You_cannot_exceed_the_maximum_allowed_value), cContext.getResources().getString(R.string.ok), "", "");
                    }
                } catch (Exception e) {
                    showAlertDialog(cContext.getResources().getString(R.string.alert), String.valueOf(e), cContext.getResources().getString(R.string.ok), "", "");
                }
            });

            holder.ivminus.setOnClickListener(view -> {
                try {
                    holder.etRetQty.clearFocus();
                    if (!holder.etRetQty.getText().toString().equals("")) {
                        int currentVal = Integer.parseInt(holder.etRetQty.getText().toString());
                        if (currentVal > 0) {
                            currentVal--;
                            holder.etRetQty.setText(String.valueOf(currentVal));
                            coupon_collection_list.get(position).setQty(String.valueOf(currentVal));
                            coupon_collection_list.get(position).setLineTotal(String.valueOf(currentVal * Double.parseDouble(model.getDepositValue())));

                            notifyItemChanged(position);
                            listener.PlusMinus(position, model.getPrd_ID(), String.valueOf(currentVal));
                        }
                    }
                } catch (Exception e) {
                    showAlertDialog(cContext.getResources().getString(R.string.alert), String.valueOf(e), cContext.getResources().getString(R.string.ok), "", "");
                }
            });

            holder.etRetQty.setOnFocusChangeListener((view, hasFocus) -> {
                if (hasFocus) {
                    if (holder.etRetQty.getText().toString().equals("0")) {
                        holder.etRetQty.getText().clear();
                    }
                    holder.textWatcher.updatePosition(position, "quantity", position, holder.etRetQty, holder.tvLineTotal);
                    holder.etRetQty.addTextChangedListener(holder.textWatcher);
                    isEditing = true;
                } else {
                    holder.etRetQty.removeTextChangedListener(holder.textWatcher);
                    isEditing = false;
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

    public int getSumOfRbCount() {
        int sum = 0;
        try {
            for (CustomerCouponDatamodel model : coupon_collection_list) {
                try {
                    int rbCount = Integer.parseInt(model.getRbCount());
                    sum += rbCount;
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
        return sum;
    }

    public int getSmallerCount() {
        int sumOfRbCount = getSumOfRbCount();
        int currentCount;
        try {
            currentCount = Integer.parseInt(count);
        } catch (NumberFormatException e) {
            currentCount = 0;  // Default or fallback value in case of an error
        }
        return Math.min(currentCount, sumOfRbCount);
    }

    @Override
    public int getItemCount() {
        return coupon_collection_list.size();
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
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

        TextView tvCouponName,tvCouponDesc,tvDepositValue,tvLineTotal,tvAvailable,tv_Invoice;
        TextView tvVanStock;
        ImageView ivplus,ivminus;
        EditText etRetQty;
        public ReturnEmptyBottlesSalesInvoiceAdapter.CustomTextWatcher textWatcher;



        public ViewHolder(@NonNull View itemView, ReturnEmptyBottlesSalesInvoiceAdapter.CustomTextWatcher watcher) {
            super(itemView);

            tv_Invoice = itemView.findViewById(R.id.tv_van_stk);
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
        private TextView tvLineTotal;


        public void updatePosition(int position,String tvFlag, int listPosition,EditText editText,TextView tvLineTotal) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.editText = editText;
            this.tvLineTotal = tvLineTotal;

        }

        @Override
        public void afterTextChanged(Editable s) {
            if (isEditing) {
                try {
                    strText = s.toString().trim();
//                    if (tvFlag.equals("quantity")) {
                    if (strText.equals("")) {
                        coupon_collection_list.get(position).setQty("0");
                        coupon_collection_list.get(position).setLineTotal(String.valueOf(0*Double.parseDouble(coupon_collection_list.get(position).getDepositValue())));

                        listener.PlusMinus(position, coupon_collection_list.get(position).getPrd_ID(), "0");
                    }else {
//                        int newVal = strText.isEmpty() ? 0 : Integer.parseInt(strText);
//                        int rbCount = Integer.parseInt(coupon_collection_list.get(position).getRbCount());
//                        int couponLimit = Integer.parseInt(CouponCount);
//
//                        // Calculate the total quantity already distributed excluding the current cell
//                        int distributedQty = 0;
//                        for (int i = 0; i < coupon_collection_list.size(); i++) {
//                            if (i != position) {
//                                distributedQty += Integer.parseInt(coupon_collection_list.get(i).getQty());
//                            }
//                        }
//
//                        // Determine the remaining quantity that can be added to the current cell
//                        int remainingCouponCount = couponLimit - distributedQty;
//
//                        // Determine the maximum allowed value for this cell
//                        int maxAllowedForThisCell = Math.min(rbCount, remainingCouponCount);
//
//                        // Check if the entered value is within the allowed limits
//                        if (newVal <= maxAllowedForThisCell) {
//                            coupon_collection_list.get(position).setQty(strText);
//                            listener.PlusMinus(position, coupon_collection_list.get(position).getPrd_ID(), strText);
//                        } else {
//                            showAlertDialog("Limit Exceeded", "You cannot exceed the maximum allowed value.", "OK", "", "");
//                            // Reset to the previous value
//                            editText.setText(coupon_collection_list.get(position).getQty());
//                        }
                        int newVal = strText.isEmpty() ? 0 : Integer.parseInt(strText);
                        int rbCount = Integer.parseInt(coupon_collection_list.get(position).getRbCount());
                        int couponLimit = Integer.parseInt(CouponCount);

                        // Calculate total quantity across all cells except the current one
                        int totalQtyWithoutCurrent = 0;
                        for (int i = 0; i < coupon_collection_list.size(); i++) {
                            if (i != position) {
                                totalQtyWithoutCurrent += Integer.parseInt(coupon_collection_list.get(i).getQty());
                            }
                        }

                        // Calculate the remaining quantity that can be added to the current cell
                        int remainingQty = couponLimit - totalQtyWithoutCurrent;

                        // Determine the maximum allowed value for this cell
                        int maxAllowedForThisCell = Math.min(rbCount, remainingQty);

                        if (newVal <= maxAllowedForThisCell) {
                            coupon_collection_list.get(position).setQty(strText);
                            listener.PlusMinus(position, coupon_collection_list.get(position).getPrd_ID(), strText);
                            tvLineTotal.setText(String.valueOf(newVal*Double.parseDouble(coupon_collection_list.get(position).getDepositValue())));
                            tvLineTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",(newVal*Double.parseDouble(coupon_collection_list.get(position).getDepositValue()))));

                            if (strText.equals("")) {
                                coupon_collection_list.get(position).setQty("0");
                                coupon_collection_list.get(position).setLineTotal(String.valueOf(0*Double.parseDouble(coupon_collection_list.get(position).getDepositValue())));
                                tvLineTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",(0*Double.parseDouble(coupon_collection_list.get(position).getDepositValue()))));

                                listener.PlusMinus(position, coupon_collection_list.get(position).getPrd_ID(), "0");
                            }
                        } else {
                            // Automatically set the maximum allowed value in EditText
                            editText.setText(String.valueOf(maxAllowedForThisCell));
                            editText.setSelection(String.valueOf(maxAllowedForThisCell).length());
                            coupon_collection_list.get(position).setQty(String.valueOf(maxAllowedForThisCell));
                            coupon_collection_list.get(position).setLineTotal(String.valueOf(maxAllowedForThisCell*Double.parseDouble(coupon_collection_list.get(position).getDepositValue())));
                            tvLineTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (maxAllowedForThisCell*Double.parseDouble(coupon_collection_list.get(position).getDepositValue()))));

                            listener.PlusMinus(position, coupon_collection_list.get(position).getPrd_ID(), String.valueOf(maxAllowedForThisCell));
                        }
//                    }
                    }
//                    }
                }
                catch (Exception ex) {
                    StackTraceElement element = ex.getStackTrace()[0];
                    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                    String fullMessage = String.valueOf(ex) + "\n" + location;
                    showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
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
