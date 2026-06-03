package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch;

import android.content.Context;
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

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;

import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Locale;

public class ResReturnSelectBatchAdapter extends RecyclerView.Adapter<ResReturnSelectBatchAdapter.ViewHolderCustomer>implements
        CustomAlertDialogOld.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<BatchArrayListInvoice> product_list;

    Boolean isEditing = false;
    SelectReturnBatchListener listener;
    String isPage,page,itemId,ItemName,weighingItem;

    public ResReturnSelectBatchAdapter(Context cContext, ArrayList<BatchArrayListInvoice> product_list,String isPage, String page,String itemId,String ItemName,String weighingItem) {
        this.cContext = cContext;
        this.product_list = product_list;
        this.isPage = isPage;
        this.page = page;
        this.itemId = itemId;
        this.ItemName = ItemName;
        this.weighingItem = weighingItem;
        this.listener =  (SelectReturnBatchListener) cContext;
        TempRestrictedReturnBatchTableAdapter.init(cContext);
        RestrictedReturnBatchDataTableAdapter.init(cContext);
        RouteItemsSelUOMTableAdapter.init(cContext);

    }
    @NotNull
    @Override
    public ResReturnSelectBatchAdapter.ViewHolderCustomer onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.batch_selection_return_adapter, parent, false);

        return new ResReturnSelectBatchAdapter.ViewHolderCustomer(view,new ResReturnSelectBatchAdapter.CustomTextWatcher());

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(@NotNull ResReturnSelectBatchAdapter.ViewHolderCustomer holder, int position) {
        final BatchArrayListInvoice model = product_list.get(position);
        try {
            holder.tvBatchCode.setText(model.getBatch_Code());
            holder.tvBatchDate.setText(model.getBatch_Date());
            holder.tvInvNumber.setText(model.getInvoiceNumber());
            holder.tvInvDate.setText(model.getInvDate());
            holder.tvDelQty.setVisibility(View.GONE);
            holder.tvDelQty.setText(model.getDelQty() + " " + "Pc");
            if (weighingItem.equals("Y"))
                holder.etLiQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getBatchQty())));
            else
                holder.etLiQty.setText(model.getBatchQty());

            holder.etLiQty.setText(model.getBatchQty());

            if (page.equals("returnAdapter")) {
                holder.rlLiMinus.setEnabled(false);
                holder.rlLiMinus.setAlpha(0.5f);
                holder.rlLiPlus.setEnabled(false);
                holder.rlLiPlus.setAlpha(0.5f);
                holder.etLiQty.setEnabled(false);
            } else {
                holder.rlLiMinus.setEnabled(true);
                holder.rlLiMinus.setAlpha(1.0f);
                holder.rlLiPlus.setEnabled(true);
                holder.rlLiPlus.setAlpha(1.0f);
                holder.etLiQty.setEnabled(true);

            }

            holder.rlParent.setOnClickListener(v -> {

                listener.SelectItem(position, model.getBatch_Code(), model.getBatch_Date(), model.getDelQty(), model.getBatchUomId(), model.getBatch_Uom(), itemId, ItemName, "Y", isPage, model.getWeighingItem());
            });


            holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etLiQty.clearFocus();
                    String uomUpc = RouteItemsSelUOMTableAdapter.getMinUomUPC(product_list.get(position).getItemId());

                    if (holder.etLiQty.getText().length() > 0) {
                        int totalPickedQty = calculateTotalPicQty();
//                    if (totalReqQty >= totalPickedQty + Integer.parseInt(uomUpc)) {
                        if (Integer.parseInt(product_list.get(position).getDelQty()) >=
                                Integer.parseInt(product_list.get(position).getBatchQty()) + Integer.parseInt(uomUpc)) {
                            int val = Integer.parseInt(holder.etLiQty.getText().toString());
                            val = val + Integer.parseInt(uomUpc);
                            product_list.get(position).setBatchQty(String.valueOf(val));
//                            totListener.updateTotal();
                            notifyItemChanged(position);
                            RestrictedReturnBatchDataTableAdapter.update_bacth_qty(String.valueOf(val), model.getItemId(), model.getBatch_Code(), "Y");

                        } else {
                            product_list.get(position).setBatchQty(product_list.get(position).getDelQty());
                            RestrictedReturnBatchDataTableAdapter.update_bacth_qty(product_list.get(position).getDelQty(), model.getItemId(), model.getBatch_Code(), "Y");
//                            totListener.updateTotal();
                            notifyItemChanged(position);
                        }
//                    }

                    } else {
                        holder.etLiQty.setText(String.valueOf(0));
                        product_list.get(position).setBatchQty("0");
                    }


                }
            });

            holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        holder.rlLiMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        holder.etLiQty.clearFocus();
                        if (!holder.etLiQty.getText().toString().equals("")) {

                            if (!holder.etLiQty.getText().toString().equals("")) {
                                if (Integer.parseInt(holder.etLiQty.getText().toString()) != 0) {
                                    int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                    val = val - 1;
                                    holder.etLiQty.setText(String.valueOf(val));
                                    isEditing = false;
                                    product_list.get(position).setBatchQty(String.valueOf(val));
                                    notifyItemChanged(position);
//                                totListener.updateTotal();
                                }
                            }
                            RestrictedReturnBatchDataTableAdapter.update_bacth_qty(holder.etLiQty.getText().toString(), model.getItemId(), model.getBatch_Code(), "Y");
                        }
                    }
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
    public int getItemCount() {
        return product_list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvBatchCode,tvDelQty;

        TextView tvBatchDate;
        TextView tvInvNumber;
        TextView tvInvDate;

        EditText etAdjQty,etLiQty;
        // RelativeLayout rlCustomerItems;
        RelativeLayout rlAdjPlus,rlLiPlus,rlAdjMinus,rlLiMinus,rlParent;
        public ResReturnSelectBatchAdapter.CustomTextWatcher textWatcher;


        public ViewHolderCustomer(@NonNull View itemView,ResReturnSelectBatchAdapter.CustomTextWatcher watcher) {
            super(itemView);
            tvBatchCode = itemView.findViewById(R.id.tv_batch_code_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_batch_date_adapter);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            tvDelQty = itemView.findViewById(R.id.tv_elg_qty);
            tvInvNumber = itemView.findViewById(R.id.tv_invoice_number_adapter);
            tvInvDate = itemView.findViewById(R.id.tv_invoice_date_adpater);

            etLiQty = itemView.findViewById(R.id.et_adj_csqty_adapter);
            rlParent = itemView.findViewById(R.id.rl_batch);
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

        public void updatePosition(int position, String tvFlag, int listPosition,EditText etLiQty ) {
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
            try {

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
                        RestrictedReturnBatchDataTableAdapter.update_bacth_qty(String.valueOf(0), product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y");
//                    totListener.updateTotal();
                    } else {
                        try {
                            if (Integer.parseInt(strText) > 0) {

                                int totalPickedQty = calculateTotalPicQty(position);

//                            if (totalReqQty >= totalPickedQty + Integer.parseInt(strText)) {
                                if (Integer.parseInt(product_list.get(position).getDelQty()) >= Integer.parseInt(strText)) {
                                    int pos = etLiQty.getText().length();
                                    etLiQty.setSelection(pos);
                                    product_list.get(position).setBatchQty(strText);
                                    RestrictedReturnBatchDataTableAdapter.update_bacth_qty(String.valueOf(product_list.get(position).getBatchQty()), product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y");
//                                    totListener.updateTotal();
                                } else {
                                    product_list.get(position).setBatchQty(product_list.get(position).getDelQty());
                                    etLiQty.removeTextChangedListener(this);
                                    etLiQty.setText(product_list.get(position).getDelQty());
                                    etLiQty.addTextChangedListener(this);
                                    int pos = etLiQty.getText().length();
                                    etLiQty.setSelection(pos);
                                    RestrictedReturnBatchDataTableAdapter.update_bacth_qty(String.valueOf(product_list.get(position).getBatchQty()), product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y");
//                                    totListener.updateTotal();
                                }
//                            } else {
//                                int balance = totalReqQty - totalPickedQty;
//                                if (Integer.parseInt(product_list.get(position).getDelQty()) >= balance) {
//                                    product_list.get(position).setBatchQty(String.valueOf(balance));
//                                    etLiQty.removeTextChangedListener(this);
//                                    etLiQty.setText(String.valueOf(balance));
//                                    etLiQty.addTextChangedListener(this);
//                                    int pos = etLiQty.getText().length();
//                                    etLiQty.setSelection(pos);
//                                    RestrictedReturnBatchDataTableAdapter.update_bacth_qty(String.valueOf(product_list.get(position).getBatchQty()),product_list.get(position).getItemId(),product_list.get(position).getBatch_Code(), "Y");
//                                    totListener.updateTotal();
//                                } else {
//                                    product_list.get(position).setBatchQty(product_list.get(position).getDelQty());
//                                    etLiQty.removeTextChangedListener(this);
//                                    etLiQty.setText(product_list.get(position).getDelQty());
//                                    etLiQty.addTextChangedListener(this);
//                                    int pos = etLiQty.getText().length();
//                                    etLiQty.setSelection(pos);
//                                    RestrictedReturnBatchDataTableAdapter.update_bacth_qty(String.valueOf(product_list.get(position).getBatchQty()),product_list.get(position).getItemId(),product_list.get(position).getBatch_Code(), "Y");
//                                    totListener.updateTotal();
//                                }
//
//                            }
//
                            } else {
                                etLiQty.removeTextChangedListener(this);
                                etLiQty.setText("0");
                                etLiQty.addTextChangedListener(this);
                                int pos = etLiQty.getText().length();
                                etLiQty.setSelection(pos);
                                RestrictedReturnBatchDataTableAdapter.update_bacth_qty(String.valueOf(0), product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y");
//                            totListener.updateTotal();
                            }

                        } catch (Exception e) {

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
    public int calculateTotalPicQty(int pos) {
        int Total = 0;
        try {
            for (int i = 0; i < product_list.size(); i++) {
                if (i != pos) {
                    Total = Total + Integer.parseInt(product_list.get(i).getBatchQty());
                }
            }

        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
        return Total;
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
