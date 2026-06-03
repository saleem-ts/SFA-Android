package com.product.sfa.customer.customeroperation.customercoupon;

import android.content.Context;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CustomerCouponSalesAdapter extends RecyclerView.Adapter<CustomerCouponSalesAdapter.ViewHolderCustomer> implements  CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<CustomerCouponDatamodel> coupon_collection_list;
    Spinner spHigherUom;
    Animation fadeInAnimation;
    Boolean isEditing = false;
    com.product.sfa.customer.customeroperation.customercoupon.CouponListener listener;
    public CustomerCouponSalesAdapter(Context cContext, ArrayList<CustomerCouponDatamodel> coupon_collection_list) {
        this.cContext = cContext;
        this.listener = (CouponListener) cContext;
        this.coupon_collection_list = coupon_collection_list;
    }

    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.coupon_sales_adapter, parent, false);
        return new ViewHolderCustomer(view,new CustomTextWatcher());
    }


    private void handleCsPlusIvClick(ViewHolderCustomer holder , int position, CustomerCouponDatamodel model) {
        try {
            holder.PlusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
            holder.etQty.clearFocus();

            if (holder.etQty.getText().length() > 0) {
                int val = Integer.parseInt(holder.etQty.getText().toString());
                if (((Integer.parseInt(String.valueOf(val + 1)) <= Integer.parseInt(holder.tvVanStock.getText().toString())))) {
                    //int val = Integer.parseInt(holder.etQty.getText().toString());
                    val = val + 1;
                    holder.etQty.setText(String.valueOf(val));
                    coupon_collection_list.get(position).setEnteredqty(String.valueOf(val));
                    model.setEnteredqty(String.valueOf(val));
                    notifyItemChanged(position);
                    listener.PlusPressed(position);
                    isEditing = false;
                } else {
                    showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                            cContext.getResources().getString(R.string.ok), "", "", "");
                    holder.etQty.setText("");
                    isEditing = false;
                    coupon_collection_list.get(position).setEnteredqty("0");
                    model.setEnteredqty(String.valueOf("0"));
                    notifyItemChanged(position);
                    listener.PlusPressed(position);
                }
            } else {
                holder.etQty.setText("");
                isEditing = false;
                coupon_collection_list.get(position).setEnteredqty("0");
                model.setEnteredqty(String.valueOf("0"));
                notifyItemChanged(position);
                listener.PlusPressed(position);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }

    }
    private void handleCsMinusIvClick(ViewHolderCustomer holder, int position, CustomerCouponDatamodel model) {
        //holder.MinusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
        try {
            holder.etQty.clearFocus();
//                    int qty = InventoryProductDetailTable.GetTotalPrdDetailQty(model.getPrdID(),model.getLocId(),model.getUomID(),transaction_id);
            if (holder.etQty.getText().length() > 0) {
                if (Integer.parseInt(holder.etQty.getText().toString().trim()) != 0) {

                    int val = Integer.parseInt(holder.etQty.getText().toString());
                    val = val - 1;
                    if (val == 0) {
                        holder.etQty.setText("");
                    } else {
                        holder.etQty.setText(String.valueOf(val));
                    }
                    holder.etQty.setText(String.valueOf(val));
                    isEditing = false;
                    coupon_collection_list.get(position).setEnteredqty(String.valueOf(val));
                    model.setEnteredqty(String.valueOf(val));
                    notifyItemChanged(position);
                    listener.PlusPressed(position);


                    //}

                }
            } else {
                holder.etQty.setText("");
                isEditing = false;
                coupon_collection_list.get(position).setEnteredqty("0");
                model.setEnteredqty(String.valueOf("0"));
                notifyItemChanged(position);
                listener.PlusPressed(position);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }


    }


    @Override
    public void onBindViewHolder( @NotNull CustomerCouponSalesAdapter.ViewHolderCustomer holder, int position) {
        final CustomerCouponDatamodel model = coupon_collection_list.get(position);
        try {
            holder.etQty.setText("");
            holder.tvCouponName.setText(model.getPrdCode());
            holder.tvCouponDesc.setText(model.getPrd_Name());
            // holder.tvCouponDesc.setText(model.getDesc());
            holder.tvVanStock.setText(model.getVanStock());
            //holder.tvCouponCount.setText(model.getQty());

            holder.etQty.setText(model.getEnteredqty());
            holder.PlusIv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        handleCsPlusIvClick(holder, position, model);


                    }

                }
            });

            holder.MinusIv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        handleCsMinusIvClick(holder, position, model);
                    }

                }
            });

            if (!holder.etQty.isFocused()) {
                holder.etQty.removeTextChangedListener(holder.textWatcher);
            }

            holder.etQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
                        holder.textWatcher.updatePosition(position, "quantity", Integer.parseInt(model.getIndex()), holder.etQty, holder.tvCouponCount);
                        holder.etQty.addTextChangedListener(holder.textWatcher);
                        isEditing = true;
                    } else {

                        holder.etQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }

                }
            });
            holder.etQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.etQty.getText().clear();
                }
            });
            holder.etQty.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    holder.etQty.requestFocus();
                    return false;
                }
            });

            holder.etQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
                        holder.textWatcher.updatePosition(position, "quantity", Integer.parseInt(model.getIndex()), holder.etQty, holder.tvCouponCount);
                        holder.etQty.addTextChangedListener(holder.textWatcher);
                        isEditing = true;
                    } else {
                        holder.etQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }

                }
            });

            holder.tvCouponCount.setText(cContext.getResources().getString(R.string.Coupon_) + model.getEnteredqty());
            if (model.getEnteredqty().equals("0"))
                holder.tv_priceVal.setText(model.getPrice());
            else {
                double price = Double.parseDouble(model.getEnteredqty()) * Double.parseDouble(model.getPrice());
                holder.tv_priceVal.setText(String.valueOf(price));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public int getItemCount() {
        return coupon_collection_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvCouponName,tvCouponDesc,tv_priceVal;
        TextView tvVanStock,tvCouponCount;
        //LinearLayout PlusIv,MinusIv;
        EditText etQty;
        ImageView PlusIv, MinusIv;
        public CustomTextWatcher textWatcher;
        public ViewHolderCustomer(@NonNull View itemView, CustomTextWatcher watcher) {
            super(itemView);

            tvCouponName = itemView.findViewById(R.id.tv_coupon_name);
            tvCouponDesc = itemView.findViewById(R.id.tv_coupon_desc);
            tvVanStock = itemView.findViewById(R.id.tv_van_stk);
            tvCouponCount = itemView.findViewById(R.id.tv_total_amount);
            tv_priceVal = itemView.findViewById(R.id.tv_priceVal);

            etQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);
            PlusIv = itemView.findViewById(R.id.iv_plus_case_sales_adapter);
            MinusIv = itemView.findViewById(R.id.iv_minus_case_sales_adapter);
            this.textWatcher = watcher;
        }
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
        private TextView tvCouponCount;

        public void updatePosition(int position,String tvFlag, int listPosition,EditText editText,TextView tvCouponCount) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.editText = editText;
            this.tvCouponCount=tvCouponCount;

        }

        @Override
        public void afterTextChanged(Editable s) {
            try {
                if (isEditing) {
                    strText = s.toString().trim();
                    if (tvFlag.equals("quantity")) {

                        coupon_collection_list.get(position).setEnteredqty(strText);
                        if (coupon_collection_list.get(position).getEnteredqty().equals("")) {
                            coupon_collection_list.get(position).setEnteredqty("0");
                            tvCouponCount.setText(cContext.getResources().getString(R.string.Coupon_) + "0");
                            listener.PlusPressed(position);
                        } else if (Integer.parseInt(coupon_collection_list.get(position).getEnteredqty()) > 0) {
                            if ((Integer.parseInt(String.valueOf(coupon_collection_list.get(position).getEnteredqty()))
                                    <= Integer.parseInt(coupon_collection_list.get(position).getVanStock()))) {
                                tvCouponCount.setText(cContext.getResources().getString(R.string.Coupon_) + coupon_collection_list.get(position).getEnteredqty());
                                coupon_collection_list.get(position).setEnteredqty(strText);
//                                notifyItemChanged(position);
                                // model.setEnteredqty(String.valueOf(val));
                                listener.PlusPressed(position);
                            } else {
                                showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.Entered_qty_is_greater_van),
                                        cContext.getResources().getString(R.string.ok), "", "", "");
                                //   Toast.makeText(cContext, "Entered qty is greater than Van Stock!..", Toast.LENGTH_SHORT).show();
                                editText.setText("");
                                coupon_collection_list.get(position).setEnteredqty("0");
                                tvCouponCount.setText(cContext.getResources().getString(R.string.Coupon_) + "0");
                                listener.PlusPressed(position);

                            }
                        }
                    }
                }
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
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
