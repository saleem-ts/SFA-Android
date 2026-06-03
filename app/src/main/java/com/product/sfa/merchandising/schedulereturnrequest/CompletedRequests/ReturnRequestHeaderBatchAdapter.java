package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests;


import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ReturnRequestHeaderBatchAdapter extends RecyclerView.Adapter<ReturnRequestHeaderBatchAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {


    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    Boolean isEditing = false;
    BatchTotal totListener;
    String weighingItem;
    String isPage,qtyAddedStatus,spec;
    double totalQty;

    public ReturnRequestHeaderBatchAdapter(Context cContext, ArrayList<BatchArrayList> batch_list, String weighingItem, String isPage, String qtyAddedStatus, double totalQty,String spec) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.weighingItem = weighingItem;
        this.isPage = isPage;
        this.qtyAddedStatus = qtyAddedStatus;
        this.totalQty = totalQty;
        this.spec = spec;
        this.totListener =  (BatchTotal) cContext;

    }


    @Override
    public ReturnRequestHeaderBatchAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_request_header_batch_adapter, parent, false);

        return new ReturnRequestHeaderBatchAdapter.ViewHolderCustomer(view, new CustomTextWatcher());

    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(ReturnRequestHeaderBatchAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try {

            final BatchArrayList model = batch_list.get(position);
            holder.tvBatchDate.setText(model.getBatch_Code());
            holder.tvBatchCode.setText(model.getBatch_Date());
            if(spec.equals("Y"))
            holder.tvUom.setText(model.getBatch_Uom());
            else
            holder.tvUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getBatch_Uom()));
//            holder.tvUomQty.setText(model.getSysQty());
//            holder.etAdjQty.setText(model.getAdjQty());
            holder.etLiQty.setText(model.getBatchQty());
            holder.etLiQty.setEnabled(false);
//            if (isPage.equals("Pending") || qtyAddedStatus.equals("N")) {
//                holder.rlAdjMinus.setEnabled(false);
//                holder.rlAdjMinus.setAlpha(0.5f);
//                holder.rlAdjPlus.setEnabled(false);
//                holder.rlAdjPlus.setAlpha(0.5f);
//                holder.rlLiMinus.setEnabled(false);
//                holder.rlLiMinus.setAlpha(0.5f);
//                holder.rlLiPlus.setEnabled(false);
//                holder.rlLiPlus.setAlpha(0.5f);
////            holder.etAdjQty.setEnabled(false);
//                holder.etLiQty.setEnabled(false);
//            } else {
                holder.rlAdjMinus.setEnabled(true);
                holder.rlAdjMinus.setAlpha(1.0f);
                holder.rlAdjPlus.setEnabled(true);
                holder.rlAdjPlus.setAlpha(1.0f);
                holder.rlLiMinus.setEnabled(true);
                holder.rlLiMinus.setAlpha(1.0f);
                holder.rlLiPlus.setEnabled(true);
                holder.rlLiPlus.setAlpha(1.0f);
//            holder.etAdjQty.setEnabled(true);
                holder.etLiQty.setEnabled(true);
//            }

//            if (weighingItem.equals("Y")) {
//                if (model.getAdjQty().equals("0.000")) {
//                    holder.etAdjQty.setText("");
//                } else {
//                    holder.etAdjQty.setText(model.getAdjQty());
//                }
//                if (model.getLiQty().equals("0.000")) {
//                    holder.etLiQty.setText("");
//                } else {
//                    holder.etLiQty.setText(model.getLiQty());
//                }
//            } else {
//                if (model.getAdjQty().equals("0")) {
//                    holder.etAdjQty.setText("0");
//                } else {
//                    holder.etAdjQty.setText(model.getAdjQty());
//                }
//                if (model.getLiQty().equals("0")) {
//                    holder.etLiQty.setText("0");
//                } else {
//                    holder.etLiQty.setText(model.getLiQty());
//                }
//            }

//            holder.etAdjQty.setSelection(holder.etAdjQty.getText().length());
//            holder.etLiQty.setSelection(holder.etLiQty.getText().length());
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

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvBatchCode;

        TextView tvBatchDate;
        TextView tvUom;
        TextView tvUomQty,etLiQty;

        EditText etAdjQty;
        // RelativeLayout rlCustomerItems;
        RelativeLayout rlAdjPlus,rlLiPlus,rlAdjMinus,rlLiMinus;

        public ReturnRequestHeaderBatchAdapter.CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView, ReturnRequestHeaderBatchAdapter.CustomTextWatcher watcher) {
            super(itemView);
            //  rlCustomerItems= itemView.findViewById(R.id.rl_customer_profile_adapter);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            tvUom = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
            //tvPcPrice = itemView.findViewById(R.id.tv_pc_val);
            tvUomQty = itemView.findViewById(R.id.tv_cs_price_value_return_adapter_adapter);
            rlAdjPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter1);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            rlAdjMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter);
            etLiQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            etAdjQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);
            // tvPcQty = itemView.findViewById(R.id.et2);

            this.textWatcher = watcher;
        }
    }

    public void updateList(ArrayList<BatchArrayList> list) {
        batch_list = list;
        notifyDataSetChanged();

    }
    public double calculateTotalPicQty() {
        double Total = 0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {

                Total = Total + Integer.parseInt(batch_list.get(i).getLiQty());
            }

        } catch (Exception e) {
        }
        return Total;
    }
    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private int listPosition;
        long delay = 1000;
        private String tvFlag;
        long last_text_edit_time = 0;
        String strText = "";
        Handler handler = new Handler();
        private TextView tvAdjQty;
        private EditText etPieceQty,etLiQty;
        int etVal;

        public void updatePosition(int position, String tvFlag, int listPosition, EditText etPieceQty, TextView tvAdjQty,EditText etLiQty ) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.tvAdjQty = tvAdjQty;
            this.etPieceQty = etPieceQty;
            this.etLiQty = etLiQty;

        }

        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

        }

        @Override
        public void afterTextChanged(Editable editable) {
            try {

                if (isEditing) {

                    strText = editable.toString().trim();

                    if (strText.equals("")) {
                        batch_list.get(position).setLiQty("0");
                    }else {

                        if (!isNumberValid(strText)) {
                            etLiQty.setText("0");
                            batch_list.get(position).setLiQty("0");
                            notifyItemChanged(position);
                            totListener.updateTotal();
                        } else {
                            batch_list.get(position).setLiQty("0");
                            double totalPickedQty = calculateTotalPicQty();
                            if (Integer.parseInt(strText) != 0) {

                                if (totalQty >= totalPickedQty + Integer.parseInt(strText)) {
                                    if (Integer.parseInt(strText) <= Integer.parseInt(batch_list.get(position).getSysQty())) {
                                        if (Integer.parseInt(strText) <= totalQty) {
                                            batch_list.get(position).setLiQty(strText);
                                            notifyItemChanged(position);
                                            totListener.updateTotal();
                                        } else {
                                            batch_list.get(position).setLiQty("0");
                                            etLiQty.setText("0");
                                            notifyItemChanged(position);
                                            totListener.updateTotal();
                                        }
                                    } else {
                                        batch_list.get(position).setLiQty("0");
                                        etLiQty.setText("0");
                                        notifyItemChanged(position);
                                        totListener.updateTotal();
                                    }
                                } else {
                                    batch_list.get(position).setLiQty("0");
                                    etLiQty.setText("0");
                                    notifyItemChanged(position);
                                    totListener.updateTotal();
                                }

//                            if (Integer.parseInt(batch_list.get(position).getSysQty()) < Integer.parseInt(strText)){
//                                    if(totalQty < Integer.parseInt(strText)) {
//
//                                }
//
//                                batch_list.get(position).setLiQty("0");
//
//                                etLiQty.setText("0");
//                                notifyItemChanged(position);
//                                totListener.updateTotal();
//                            }
////                                        else if (Integer.parseInt(batch_list.get(position).getSysQty()) == Integer.parseInt(batch_list.get(position).getLiQty())) {
////                                            batch_list.get(position).setAdjQty("0");
////                                            etLiQty.setText("0");
////                                            notifyItemChanged(position);
////                                            totListener.updateTotal();
////                                        }
//                            else if ((Integer.parseInt(batch_list.get(position).getSysQty()) >= Integer.parseInt(strText))) {
//                                if((totalQty >= Integer.parseInt(strText))) {
////                                            int adjVal = Integer.parseInt(batch_list.get(position).getSysQty()) - Integer.parseInt(batch_list.get(position).getLiQty());
////                                            batch_list.get(position).setAdjQty(String.valueOf(adjVal));
////                                            etLiQty.setText(batch_list.get(position).getAdjQty());
////                                            notifyItemChanged(position);
////                                            totListener.updateTotal();
//
//                                    // etLiQty.setText("0");
//                                    batch_list.get(position).setLiQty(strText);
//                                    notifyItemChanged(position);
//                                    totListener.updateTotal();
//                                }
//                                else{
//                                    batch_list.get(position).setLiQty("0");
//                                    etLiQty.setText("0");
//                                    notifyItemChanged(position);
//                                    totListener.updateTotal();
//                                }
//                            }
                            } else {
                                batch_list.get(position).setLiQty("0");

                                etLiQty.setText("0");
                                notifyItemChanged(position);
                                totListener.updateTotal();
                            }
                        }
                    }

                }
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
            }

        }


        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                    isEditing = false;
                }
            }
        };

    }
}
