package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnbatch.OpenReturnBatchAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnbatch.OpenReturnBatchListerner;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempResReturnAddBatchTableAdapter;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Locale;

public class AddBatchReturnAdapter extends RecyclerView.Adapter<AddBatchReturnAdapter.ViewHolderCustomer>implements
        CustomAlertDialogOld.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<BatchArrayListInvoice> product_list;

    Boolean isEditing = false;
    OpenReturnBatchListerner totListener;
    String invoiceId, isPage, reqHQty, reqLQty,page,PageName,weighingItem;
    int totalReqQty;

    public AddBatchReturnAdapter(Context cContext, ArrayList<BatchArrayListInvoice> product_list,String weighingItem) {
        this.cContext = cContext;
        this.product_list = product_list;
        this.invoiceId = invoiceId;
        this.isPage = isPage;
        this.reqHQty = reqHQty;
        this.reqLQty = reqLQty;
        this.totalReqQty = totalReqQty;
        this.page = page;
        this.PageName = PageName;
        this.weighingItem = weighingItem;
        this.totListener = (OpenReturnBatchListerner) cContext;
        TempResReturnAddBatchTableAdapter.init(cContext);
        ReturnBatchDataTableAdapter.init(cContext);

    }
    @NotNull
    @Override
    public AddBatchReturnAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.added_batch_return_adapter, parent, false);

        return new AddBatchReturnAdapter.ViewHolderCustomer(view, new AddBatchReturnAdapter.CustomTextWatcher());

    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(@NotNull AddBatchReturnAdapter.ViewHolderCustomer holder, int position) {
        try{
        final BatchArrayListInvoice model = product_list.get(position);
        holder.tvBatchCode.setText(model.getBatch_Code());
        holder.tvBatchDate.setText(model.getBatch_Date());
        holder.tvInvoiceNo.setText(model.getInvoiceNumber());
        //holder.tvItemName.setText(model.getProduct_name_arabic());
//        if(!(invoiceId.equals("") || invoiceId.equals("0"))){
//            holder.tvBatchDate.setText(model.getBatch_Date());
//            holder.tvBatchDate.setVisibility(View.VISIBLE);
//        }
//        else {
//            holder.tvBatchDate.setText(model.getBatch_Date());
//            holder.tvBatchDate.setVisibility(View.GONE);
//        }

//        if(weighingItem.equals("Y")){
//            holder.etLiQty.setText(String.format("%.3f",Double.parseDouble(model.getBatchQty())));
//        }
//        else {
        if(weighingItem.equals("N"))
            holder.etLiQty.setText(model.getBatchQty());
        else
            holder.etLiQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getBatchQty())));

//        }

//        if (page.equals("returnAdapter")) {
            holder.rlLiMinus.setEnabled(false);
            holder.rlLiMinus.setAlpha(0.5f);
            holder.rlLiMinus.setVisibility(View.INVISIBLE);
            holder.rlLiPlus.setEnabled(false);
            holder.rlLiPlus.setAlpha(0.5f);
            holder.rlLiPlus.setVisibility(View.INVISIBLE);
            holder.etLiQty.setEnabled(false);
            holder.rlNoStockStatus.setVisibility(View.VISIBLE);
//        } else {
//            holder.rlLiMinus.setEnabled(true);
//            holder.rlLiMinus.setAlpha(1.0f);
//            holder.rlLiPlus.setEnabled(true);
//            holder.rlLiPlus.setAlpha(1.0f);
//            holder.etLiQty.setEnabled(true);
//            holder.rlNoStockStatus.setVisibility(View.VISIBLE);

//        }

        holder.rlNoStockStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new AlertDialog.Builder(view.getContext())
                        .setTitle(R.string.Alert)
                        .setMessage(R.string.Are_you_sure_you_want_to_delete_this_batch)
                        .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                TempResReturnAddBatchTableAdapter.deleteRecord(model.getBatch_Code(),model.getItemId(),"Y");
                                product_list.remove(position);
                                notifyItemRemoved(position);
                                notifyItemRangeChanged(position, product_list.size());
                                totListener.delete(position);
                            }
                        })
                        .setNegativeButton(android.R.string.no, null) // Do nothing on "No" button click
//                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .show();
            }
        });
        holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                holder.etLiQty.clearFocus();

//                int totalPickedQty = calculateTotalPicQty();

                int val = 1; // Default minimum quantity

                if (holder.etLiQty.getText().length() > 0) {
                    val = Integer.parseInt(holder.etLiQty.getText().toString());
                    val++;
                }

//                if (totalReqQty > totalPickedQty && val < totalReqQty) {
//                    val++; // Increase by 1, but ensure it doesn't exceed totalReqQty
//                }

                product_list.get(position).setBatchQty(String.valueOf(val));
                holder.etLiQty.setText(String.valueOf(val));
                totListener.updateTotal();
                notifyItemChanged(position);
                TempResReturnAddBatchTableAdapter.update_bacth_qty(String.valueOf(val), model.getItemId(), model.getBatch_Code(), "Y");
                isEditing = false;
            }
        });



        holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                holder.rlLiMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                holder.etLiQty.clearFocus();

                if (!holder.etLiQty.getText().toString().trim().isEmpty()) {
                    int val = Integer.parseInt(holder.etLiQty.getText().toString().trim());

                    if (val > 1) { // Ensure the value never goes below 1
                        val = val - 1;
                        holder.etLiQty.setText(String.valueOf(val));
                        product_list.get(position).setBatchQty(String.valueOf(val));
                        notifyItemChanged(position);
                        totListener.updateTotal();
                    }
                }

                TempResReturnAddBatchTableAdapter.update_bacth_qty(holder.etLiQty.getText().toString(), model.getItemId(), model.getBatch_Code(), "Y");
            }
        });

        holder.etLiQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (b) {
                    //if(Integer.parseInt(holder.etHUom.getText().toString().trim()) < Integer.parseInt(model.getHQty()))
                    {
                        holder.textWatcher.updatePosition(position, "case", model.getIndex(), holder.etLiQty);
                        holder.etLiQty.addTextChangedListener(holder.textWatcher);
                        isEditing = true;
                    }
                } else {
                    holder.etLiQty.removeTextChangedListener(holder.textWatcher);
                    isEditing = false;
                }
            }
        });
        holder.etLiQty.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.toString().equals("0")) {
                    holder.etLiQty.setText("1"); // Remove zero immediately
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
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

    public boolean isNumberValid(String number) {

        return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");
    }

    @Override
    public int getItemCount() {
        return product_list.size();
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

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvBatchCode, tvDelQty;

        TextView tvBatchDate;
        TextView tvInvoiceNo;
        TextView tvUomQty;

        EditText etAdjQty, etLiQty;
        // RelativeLayout rlCustomerItems;
        RelativeLayout rlAdjPlus, rlLiPlus, rlAdjMinus, rlLiMinus,rlNoStockStatus;
        public AddBatchReturnAdapter.CustomTextWatcher textWatcher;


        public ViewHolderCustomer(@NonNull View itemView, AddBatchReturnAdapter.CustomTextWatcher watcher) {
            super(itemView);
            //  rlCustomerItems= itemView.findViewById(R.id.rl_customer_profile_adapter);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            rlNoStockStatus = itemView.findViewById(R.id.rl_no_stock_status);
            tvInvoiceNo = itemView.findViewById(R.id.tv_invoice_code);

            etLiQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            this.textWatcher = watcher;

        }
    }

    public void updateList(ArrayList<BatchArrayListInvoice> list) {
        product_list = list;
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
        private TextView tvAdjQty;
        private EditText etLiQty;
        int etVal;

        public void updatePosition(int position, String tvFlag, int listPosition, EditText etLiQty) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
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
         try{
            if (isEditing) {
                strText = editable.toString().trim();

                // Remove leading zeros
                if (strText.startsWith("0") && strText.length() > 1) {
                    strText = strText.replaceFirst("^0+(?!$)", "");
                    etLiQty.setText(strText);
                    etLiQty.setSelection(strText.length());  // Move cursor to the end
                }
                product_list.get(position).setBatchQty(strText);
                if (strText.equals("")) {
                    product_list.get(position).setBatchQty("0");
                    TempResReturnAddBatchTableAdapter.update_bacth_qty("0",product_list.get(position).getItemId(),product_list.get(position).getBatch_Code(), "Y");
                    totListener.updateTotal();
                } else {
                    try {
//                            int pickingAdjQty = calculateTotalPicQty();

//                            int batchOrderQty = totalReqQty;

//                            if (pickingAdjQty != 0) {
//                                if (batchOrderQty < pickingAdjQty) {
//                                    product_list.get(position).setBatchQty(String.valueOf(totalReqQty));
//                                    etLiQty.setText(String.valueOf(totalReqQty));
//                                    totListener.updateTotal();
//                                } else {
//                                    totListener.updateTotal();
//                                }
//                            } else {
//                                etLiQty.setText(product_list.get(position).getBatchQty());
//                                totListener.updateTotal();
//                            }
                        if (Integer.parseInt(strText) >= 0) {
                            product_list.get(position).setBatchQty("0");
//                            int totalPickedQty = calculateTotalPicQty();
//                            if (totalReqQty >= totalPickedQty +Integer.parseInt(strText)) {
                                product_list.get(position).setBatchQty(strText);
                                int pos = etLiQty.getText().length();
                                etLiQty.setSelection(pos);
                            TempResReturnAddBatchTableAdapter.update_bacth_qty(String.valueOf(product_list.get(position).getBatchQty()),product_list.get(position).getItemId(),product_list.get(position).getBatch_Code(), "Y");
                                totListener.updateTotal();

//                            }else{
//                                int balance = totalReqQty - totalPickedQty;
//                                product_list.get(position).setBatchQty(String.valueOf(balance));
//                                etLiQty.setText(String.valueOf(balance));
//                                int pos = etLiQty.getText().length();
//                                etLiQty.setSelection(pos);
//                                TempOpenReturnBatchTableAdapter.update_bacth_qty(String.valueOf(product_list.get(position).getBatchQty()),product_list.get(position).getItemId(),product_list.get(position).getBatch_Code(), "Y");
//                                totListener.updateTotal();


//                            }
                        } else {
                            etLiQty.setText("0");
                            int pos = etLiQty.getText().length();
                            etLiQty.setSelection(pos);
                            TempResReturnAddBatchTableAdapter.update_bacth_qty("0",product_list.get(position).getItemId(),product_list.get(position).getBatch_Code(), "Y");
                            totListener.updateTotal();
                        }

                    } catch (NumberFormatException e) {
                        // Handle number format exception if parsing fails
                        Log.e("AfterTextChanged", "NumberFormatException: " + e.getMessage());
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

    public double calculatePicQty() {
        double Total = 0;
        try {
            for (int i = 0; i < product_list.size(); i++) {

                Total = Total + Double.parseDouble(product_list.get(i).getBatchQty());
            }

        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
        return Total;
    }

    public int calculateTotalPicQty() {
        int Total = 0;
        try {
            for (int i = 0; i < product_list.size(); i++) {

                Total = Total + Integer.parseInt(product_list.get(i).getBatchQty());
            }

        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
        return Total;
    }
}
