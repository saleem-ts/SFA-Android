package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnbatch;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;


import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch.ApprovalReturnBatchAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Locale;

public class OpenReturnBatchAdapter extends RecyclerView.Adapter<OpenReturnBatchAdapter.ViewHolderCustomer> implements
        CustomAlertDialogOld.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<BatchArrayListInvoice> product_list;

    Boolean isEditing = false;
    OpenReturnBatchListerner totListener;
    String invoiceId, isPage, reqHQty, reqLQty,page,PageName,weighing_item,reqHUom;
    int totalReqQty;
    double totalReqQtyD;

    public OpenReturnBatchAdapter(Context cContext, ArrayList<BatchArrayListInvoice> product_list, String isPage, String reqHQty,
                                  String reqLQty,int totalReqQty,String page,String PageName,String weighing_item,double totalReqQtyD,String reqHUom) {
        this.cContext = cContext;
        this.product_list = product_list;
        this.invoiceId = invoiceId;
        this.isPage = isPage;
        this.reqHQty = reqHQty;
        this.reqLQty = reqLQty;
        this.totalReqQty = totalReqQty;
        this.page = page;
        this.PageName = PageName;
        this.weighing_item = weighing_item;
        this.reqHUom = reqHUom;
        this.totalReqQtyD = totalReqQtyD;
        this.totListener = (OpenReturnBatchListerner) cContext;
        ReturnBatchDataTableAdapter.init(cContext);
        TempOpenReturnBatchTableAdapter.init(cContext);
        RouteItemsSelUOMTableAdapter.init(cContext);

    }

    @Override
    public OpenReturnBatchAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_open_batch_adapter, parent, false);

        return new OpenReturnBatchAdapter.ViewHolderCustomer(view, new OpenReturnBatchAdapter.CustomTextWatcher());

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(OpenReturnBatchAdapter.@NonNull ViewHolderCustomer holder, int position) {
       try{
        final BatchArrayListInvoice model = product_list.get(position);
        holder.tvBatchCode.setText(model.getBatch_Code());
        holder.tvBatchDate.setText(model.getBatch_Date());
        //holder.tvItemName.setText(model.getProduct_name_arabic());
//        if(!(invoiceId.equals("") || invoiceId.equals("0"))){
//            holder.tvBatchDate.setText(model.getBatch_Date());
//            holder.tvBatchDate.setVisibility(View.VISIBLE);
//        }
//        else {
//            holder.tvBatchDate.setText(model.getBatch_Date());
//            holder.tvBatchDate.setVisibility(View.GONE);
//        }

        if(weighing_item.equals("Y")){
            holder.etLiQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getBatchQty())));
           }
        else {
        holder.etLiQty.setText(model.getBatchQty());
           }

            holder.tvDelQty.setVisibility(View.GONE);
        if (page.equals("returnAdapter")) {
            holder.rlLiMinus.setEnabled(false);
            holder.rlLiMinus.setAlpha(0.5f);
            holder.rlLiPlus.setEnabled(false);
            holder.rlLiPlus.setAlpha(0.5f);
            holder.etLiQty.setEnabled(false);
            holder.rlNoStockStatus.setVisibility(View.INVISIBLE);
        } else {
            holder.rlLiMinus.setEnabled(true);
            holder.rlLiMinus.setAlpha(1.0f);
            holder.rlLiPlus.setEnabled(true);
            holder.rlLiPlus.setAlpha(1.0f);
            holder.etLiQty.setEnabled(true);
            holder.rlNoStockStatus.setVisibility(View.VISIBLE);

        }

        holder.rlNoStockStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new AlertDialog.Builder(view.getContext())
                        .setTitle(R.string.Alert)
                        .setMessage(R.string.Are_you_sure_you_want_to_delete_this_batch)
                        .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                TempOpenReturnBatchTableAdapter.deleteSerialRecord(model.getBatch_Code(),model.getItemId(),PageName,"Y");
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
//         holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                holder.etLiQty.clearFocus();
//
//                int totalPickedQty = calculateTotalPicQty();
//
//                int val = 1; // Default minimum quantity
//
//                if (holder.etLiQty.getText().length() > 0) {
//                    val = Integer.parseInt(holder.etLiQty.getText().toString());
//                }
//
//                if (totalReqQty > totalPickedQty && val < totalReqQty) {
//                    val++; // Increase by 1, but ensure it doesn't exceed totalReqQty
//                }
//
//                product_list.get(position).setBatchQty(String.valueOf(val));
//                holder.etLiQty.setText(String.valueOf(val));
//                totListener.updateTotal();
//                notifyItemChanged(position);
//                TempOpenReturnBatchTableAdapter.update_bacth_qty(String.valueOf(val), model.getItemId(), model.getBatch_Code(), "Y");
//                isEditing = false;
//            }
//        });
//        holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                holder.etLiQty.clearFocus();
//
//                if (weighing_item.equals("Y")) {
//                    double totalPickedQty = calculateTotalPicQtyD();
//
//                    if (holder.etLiQty.getText().length() > 0) {
//                        if (totalReqQtyD > totalPickedQty) {
//                            double val = Double.parseDouble(holder.etLiQty.getText().toString());
//                            val = val + 1;
//                            holder.etLiQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",val)));
//                            product_list.get(position).setBatchQty(holder.etLiQty.getText().toString());
//                            totListener.updateTotalDecimal();
//                            notifyItemChanged(position);
//                            TempOpenReturnBatchTableAdapter.update_bacth_qty(String.valueOf(val), model.getItemId(), model.getBatch_Code(), "Y");
//                            isEditing = false;
//                        }
//
//                    } else {
//                        holder.etLiQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
//                        product_list.get(position).setBatchQty(holder.etLiQty.getText().toString());
//                    }
//                }else {
//
//                    int totalPickedQty = calculateTotalPicQty();
//
//                    int val = 1; // Default minimum quantity
//
//                    if (holder.etLiQty.getText().length() > 0) {
//                        val = Integer.parseInt(holder.etLiQty.getText().toString());
//                    }
//
//                    if (totalReqQty > totalPickedQty && val < totalReqQty) {
//                        val++; // Increase by 1, but ensure it doesn't exceed totalReqQty
//                    }
//
//                    product_list.get(position).setBatchQty(String.valueOf(val));
//                    holder.etLiQty.setText(String.valueOf(val));
//                    totListener.updateTotal();
//                    notifyItemChanged(position);
//                    TempOpenReturnBatchTableAdapter.update_bacth_qty(String.valueOf(val), model.getItemId(), model.getBatch_Code(), "Y");
//                    isEditing = false;
//
//                }
//
//
//            }
//        });

           holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
               @Override
               public void onClick(View view) {
                   holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                   holder.etLiQty.clearFocus();
                   String input = holder.etLiQty.getText().toString();
                   if (isValidDecimalInput(input)) {
                       if (weighing_item.equals("Y")) {
                           double uomUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.getItemId(), reqHUom));
                           double totalPickedQtyD = calculateTotalPicQtyD();
                           if (totalReqQtyD > totalPickedQtyD) {
                               if (totalReqQtyD >= totalPickedQtyD + uomUpc) {
                                   String currentValStr = input.equals(".") ? "0" : input;
                                   Double val = Double.parseDouble(currentValStr);
                                   val = val + uomUpc;
                                   product_list.get(position).setBatchQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",val)));
                                   totListener.updateTotalDecimal();
                                   notifyItemChanged(position);
                                   TempOpenReturnBatchTableAdapter.update_bacth_qty(String.valueOf(val), model.getItemId(), model.getBatch_Code(), "Y");
                               } else {
                                   Double balance = totalReqQtyD - totalPickedQtyD;
                                   String currentValStr = input.equals(".") ? "0" : input;
                                   Double val = Double.parseDouble(currentValStr);
                                   val = val + balance;
                                   product_list.get(position).setBatchQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",val)));
                                   totListener.updateTotalDecimal();
                                   notifyItemChanged(position);
                                   TempOpenReturnBatchTableAdapter.update_bacth_qty(String.valueOf(val), model.getItemId(), model.getBatch_Code(), "Y");
                               }
                           }
                       } else {
                           int totalPickedQty = calculateTotalPicQty();
                           if (totalReqQty > totalPickedQty) {
                               String currentValStr = input.equals(".") || input.isEmpty() ? "0" : input;
                               int val = Integer.parseInt(currentValStr);
                               val = val + 1;
                               product_list.get(position).setBatchQty(String.valueOf(val));
                               totListener.updateTotal();
                               notifyItemChanged(position);
                               TempOpenReturnBatchTableAdapter.update_bacth_qty(String.valueOf(val), model.getItemId(), model.getBatch_Code(), "Y");
//                                isEditing = false;
                           }
                       }
                   } else {
                       if (weighing_item.equals("Y")) {
                           double uomUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.getItemId(), reqHUom));
                           double totalPickedQtyD = calculateTotalPicQtyD();
                           if (totalReqQtyD > totalPickedQtyD) {
                               if (totalReqQtyD >= totalPickedQtyD + uomUpc) {
                                   totListener.updateTotalDecimal();
                                   product_list.get(position).setBatchQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",uomUpc)));
                                   notifyItemChanged(position);
                                   TempOpenReturnBatchTableAdapter.update_bacth_qty(String.valueOf(uomUpc), model.getItemId(), model.getBatch_Code(), "Y");
                               } else {
                                   double balance = totalReqQtyD - totalPickedQtyD;
                                   double val = 0.0;
                                   val = val + balance;
                                   product_list.get(position).setBatchQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",val)));
                                   totListener.updateTotalDecimal();
                                   notifyItemChanged(position);
                                   TempOpenReturnBatchTableAdapter.update_bacth_qty(String.valueOf(val), model.getItemId(), model.getBatch_Code(), "Y");
                               }
                           } else {
                               totListener.updateTotalDecimal();
                               product_list.get(position).setBatchQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                               notifyItemChanged(position);
//                            TempOpenReturnBatchTableAdapter.update_bacth_qty(String.valueOf("0"), model.getItemId(), model.getBatch_Code(), "Y");
                           }
                       } else {
//                        int totalPickedQty = calculateTotalPicQty();
//                        int uomUpc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.getItemId(), reqHUom));
//                        if (totalReqQty > totalPickedQty) {
//                            product_list.get(position).setBatchQty(String.valueOf(uomUpc));
//                            totListener.updateTotal();
//                            notifyItemChanged(position);
//                            TempOpenReturnBatchTableAdapter.update_bacth_qty(String.valueOf(uomUpc), model.getItemId(), model.getBatch_Code(), "Y");
//                        } else {
                           product_list.get(position).setBatchQty("0");
                           totListener.updateTotal();
                           notifyItemChanged(position);
//                            TempOpenReturnBatchTableAdapter.update_bacth_qty(String.valueOf("0"), model.getItemId(), model.getBatch_Code(), "Y");
//                        }
                       }
                   }
               }
           });






//         holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                holder.rlLiMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                holder.etLiQty.clearFocus();
//
//                if (!holder.etLiQty.getText().toString().trim().isEmpty()) {
//                    int val = Integer.parseInt(holder.etLiQty.getText().toString().trim());
//
//                    if (val > 1) { // Ensure the value never goes below 1
//                        val = val - 1;
//                        holder.etLiQty.setText(String.valueOf(val));
//                        product_list.get(position).setBatchQty(String.valueOf(val));
//                        notifyItemChanged(position);
//                        totListener.updateTotal();
//                    }
//                }
//
//                TempOpenReturnBatchTableAdapter.update_bacth_qty(holder.etLiQty.getText().toString(), model.getItemId(), model.getBatch_Code(), "Y");
//            }
//        });
//        holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                {
//                    holder.rlLiMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                    holder.etLiQty.clearFocus();
//                    if(weighing_item.equals("Y")) {
//                        if(!holder.etLiQty.getText().toString().equals("")) {
//                            double val = Double.parseDouble(holder.etLiQty.getText().toString());
//                            if (val > 0.0) {
//                                    val = val - 1;
//                                    holder.etLiQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",val)));
//                                    product_list.get(position).setBatchQty(holder.etLiQty.getText().toString());
////                                    holder.etLiQty.setText(String.format("%.3f", val));
////                                    model.setBatchQty(String.format("%.3f", val));
//
//                                    isEditing = false;
//                                notifyItemChanged(position);
//                                totListener.updateTotalDecimal();
//                            }
//                        }
//
//
//                    }
//                    else {
//
//                    if (!holder.etLiQty.getText().toString().equals("")) {
//
//                        if (!holder.etLiQty.getText().toString().equals("")) {
//                            if (Integer.parseInt(holder.etLiQty.getText().toString()) != 0) {
//                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                                val = val - 1;
//                                holder.etLiQty.setText(String.valueOf(val));
//                                isEditing = false;
//                                product_list.get(position).setBatchQty(String.valueOf(val));
//                                notifyItemChanged(position);
//                                totListener.updateTotal();
//                            }
//                        }
//                        TempOpenReturnBatchTableAdapter.update_bacth_qty(holder.etLiQty.getText().toString(), model.getItemId(), model.getBatch_Code(), "Y");
//
//                    }
//                 }
//
//                }
//            }
//        });
           holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
               @Override
               public void onClick(View view) {
                   {
                       holder.etLiQty.clearFocus();
                       isEditing = false;
                       String input = holder.etLiQty.getText().toString();
                       if (isValidDecimalInput(input)) {
                           if (weighing_item.equals("Y")) {
                               double uomUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.getItemId(), reqHUom));
                               String currentValStr = input.equals(".") ? "0" : input;
                               double val = Double.parseDouble(currentValStr);
                               if (val > 0.0) {
                                   if (val >= uomUpc) {
                                       val = val - uomUpc;
                                       if(String.valueOf(val).contains("-")){
                                           val = 0.0;
                                       }
                                       product_list.get(position).setBatchQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",val)));
                                       notifyItemChanged(position);
                                       totListener.updateTotalDecimal();
                                       TempOpenReturnBatchTableAdapter.update_bacth_qty(String.valueOf(val), model.getItemId(), model.getBatch_Code(), "Y");
                                   } else {
                                       product_list.get(position).setBatchQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                                       notifyItemChanged(position);
                                       totListener.updateTotalDecimal();
                                   }
                               }
                           } else {
                               if (!input.equals("")) {
                                   if (!input.equals("")) {
                                       String currentValStr = input.equals(".") || input.isEmpty() ? "0" : input;
                                       if (Integer.parseInt(currentValStr) != 0) {
                                           int val = Integer.parseInt(currentValStr);
                                           val = val - 1;
                                           holder.etLiQty.setText(String.valueOf(val));
                                           isEditing = false;
                                           product_list.get(position).setBatchQty(String.valueOf(val));
                                           notifyItemChanged(position);
                                           totListener.updateTotal();
                                       }
                                   }
                                   TempOpenReturnBatchTableAdapter.update_bacth_qty(holder.etLiQty.getText().toString(), model.getItemId(), model.getBatch_Code(), "Y");
                               }
                           }
                       }else{
                           if (weighing_item.equals("Y")) {
                               product_list.get(position).setBatchQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                               notifyItemChanged(position);
                               totListener.updateTotalDecimal();
                           }else{
                               product_list.get(position).setBatchQty("0");
                               notifyItemChanged(position);
                               totListener.updateTotal();
                           }
                       }
                   }
               }
           });
        holder.etLiQty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(holder.etLiQty.getText().toString().equals("0") || holder.etLiQty.getText().toString().contains("0.0")){
                    holder.etLiQty.getText().clear();
                }else {

                }

            }
        });

        holder.etLiQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (b) {
                    //if(Integer.parseInt(holder.etHUom.getText().toString().trim()) < Integer.parseInt(model.getHQty()))
                    {
                        if(holder.etLiQty.getText().toString().equals("0") || holder.etLiQty.getText().toString().contains("0.0")){
                            holder.etLiQty.getText().clear();
                        }else {

                        }
                        isEditing = true;
                        holder.textWatcher.updatePosition(position, "case", model.getIndex(), holder.etLiQty);
                        holder.etLiQty.addTextChangedListener(holder.textWatcher);
                    }
                } else {
                    holder.etLiQty.removeTextChangedListener(holder.textWatcher);
                    isEditing = false;
                }
            }
        });
//        holder.etLiQty.setSelection(holder.etLiQty.getText().length());

//        holder.etLiQty.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//            }
//
//            @Override
//            public void onTextChanged(CharSequence s, int start, int before, int count) {
//                if (s.toString().equals("0")) {
//                    holder.etLiQty.setText("1"); // Remove zero immediately
//                }
//            }
//
//            @Override
//            public void afterTextChanged(Editable s) {
//            }
//        });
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
        TextView tvUom;
        TextView tvUomQty;

        EditText etAdjQty, etLiQty;
        // RelativeLayout rlCustomerItems;
        RelativeLayout rlAdjPlus, rlLiPlus, rlAdjMinus, rlLiMinus,rlNoStockStatus;
        public OpenReturnBatchAdapter.CustomTextWatcher textWatcher;


        public ViewHolderCustomer(@NonNull View itemView, OpenReturnBatchAdapter.CustomTextWatcher watcher) {
            super(itemView);

            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            tvDelQty = itemView.findViewById(R.id.tv_del_qty_batch_adpater);
            rlNoStockStatus = itemView.findViewById(R.id.rl_no_stock_status);

            etLiQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            this.textWatcher = watcher;

        }
    }

    public void updateList(ArrayList<BatchArrayListInvoice> list) {
        product_list = list;
        notifyDataSetChanged();

    }

    private boolean hasMoreThanAllowedDecimals(String value, int allowedDecimals) {
        if (value.contains(".")) {
            int decimalPlaces = value.length() - value.indexOf('.') - 1;
            return decimalPlaces > allowedDecimals;
        }
        return false;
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
            String text = charSequence.toString();
            if (text.contains(".") && text.substring(text.indexOf(".") + 1).length() > 3) {
                etLiQty.setText(text.substring(0, text.length() - 1));
                etLiQty.setSelection(etLiQty.getText().length());
            }
        }

        @Override
        public void afterTextChanged(Editable editable) {
            try{

            if (isEditing) {
                strText = editable.toString().trim();
                int decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getDecimalcount());

                // ✅ Fix: Limit decimal places
                if (hasMoreThanAllowedDecimals(strText, decimalCount)) {
                    BigDecimal bd = new BigDecimal(strText);
                    bd = bd.setScale(decimalCount, RoundingMode.DOWN);  // Truncate extra decimals
                    String fixed = bd.toPlainString();

                    etLiQty.setText(fixed);
                    etLiQty.setSelection(fixed.length());
                    return; // Stop further processing until correction
                }

                product_list.get(position).setBatchQty(strText);

                if (strText.equals("")) {
                    if (weighing_item.equals("Y")) {
                        product_list.get(position).setBatchQty(String.format(Locale.US, "%." + decimalCount + "f", 0.0));
                        totListener.updateTotalDecimal();
                    } else {
                        product_list.get(position).setBatchQty("0");
                        totListener.updateTotal();
                    }
                } else {
                    try {
//                        if (!strText.isEmpty() && !strText.equals(".") &&
//                                Integer.parseInt(strText.split("\\.")[0]) >= 0) {

                        if (isValidDecimalInput(strText)) {
                            if(weighing_item.equals("Y")) {
                                try {
                                    double inputQty = Double.parseDouble(strText);
                                    if (inputQty >= 0) {
                                        double totalPickedQtyD = calculateTotalPicQtyD() - Double.parseDouble(product_list.get(position).getBatchQty());

                                        if (totalReqQtyD >= totalPickedQtyD + inputQty) {
                                            String formattedQty = new BigDecimal(strText).setScale(decimalCount, RoundingMode.HALF_UP).toPlainString();
                                            product_list.get(position).setBatchQty(formattedQty);
                                            etLiQty.setSelection(etLiQty.getText().length());
                                            totListener.updateTotalDecimal();
                                            TempOpenReturnBatchTableAdapter.update_bacth_qty(
                                                    formattedQty,
                                                    product_list.get(position).getItemId(),
                                                    product_list.get(position).getBatch_Code(),
                                                    "Y"
                                            );
                                        } else {
                                            double balance = totalReqQtyD - totalPickedQtyD;
                                            String balanceStr = new BigDecimal(balance).setScale(decimalCount, RoundingMode.HALF_UP).toPlainString();
                                            product_list.get(position).setBatchQty(balanceStr);
                                            etLiQty.setText(balanceStr);
                                            etLiQty.setSelection(balanceStr.length());
                                            totListener.updateTotalDecimal();
                                            TempOpenReturnBatchTableAdapter.update_bacth_qty(
                                                    balanceStr,
                                                    product_list.get(position).getItemId(),
                                                    product_list.get(position).getBatch_Code(),
                                                    "Y"
                                            );
                                        }
                                        } else {
                                            product_list.get(position).setBatchQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
                                            int pos = etLiQty.getText().length();
                                            etLiQty.setSelection(pos);
                                            totListener.updateTotalDecimal();
                                        }
                                    } catch (Exception e) {

                                    }
                                }else {
                                    if (!isNumberValid(strText)) {
                                        etLiQty.setText("0");
                                        int pos = etLiQty.getText().length();
                                        etLiQty.setSelection(pos);
                                        product_list.get(position).setBatchQty("0");
                                        totListener.updateTotal();
                                    }else {
                                        product_list.get(position).setBatchQty("0");
                                        int totalPickedQty = calculateTotalPicQty();
                                        if (totalReqQty >= totalPickedQty + Integer.parseInt(strText)) {
                                            product_list.get(position).setBatchQty(strText);
                                            int pos = etLiQty.getText().length();
                                            etLiQty.setSelection(pos);
                                            TempOpenReturnBatchTableAdapter.update_bacth_qty(String.valueOf(product_list.get(position).getBatchQty()), product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y");
                                            totListener.updateTotal();

                                        } else {
                                            int balance = totalReqQty - totalPickedQty;
                                            product_list.get(position).setBatchQty(String.valueOf(balance));
                                            etLiQty.setText(String.valueOf(balance));
                                            int pos = etLiQty.getText().length();
                                            etLiQty.setSelection(pos);
                                            TempOpenReturnBatchTableAdapter.update_bacth_qty(String.valueOf(product_list.get(position).getBatchQty()), product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y");
                                            totListener.updateTotal();
                                        }
                                    }
                                }
                            } else {
                                etLiQty.setText("0");
                                int pos = etLiQty.getText().length();
                                etLiQty.setSelection(pos);
                                TempOpenReturnBatchTableAdapter.update_bacth_qty("0",product_list.get(position).getItemId(),product_list.get(position).getBatch_Code(), "Y");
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
    public double calculateTotalPicQtyD() {
        double Total = 0;
        try {
            for (int i = 0; i < product_list.size(); i++) {
                String qtyStr = product_list.get(i).getBatchQty();
                String safeQty = (qtyStr == null || qtyStr.trim().isEmpty() || qtyStr.equals(".")) ? "0" : qtyStr;
                Total = Total + Double.parseDouble(safeQty);
            }
        }  catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
        return Total;
    }
    public double calculateTotalPicQtyDB(int excludePosition) {
        double Total = 0.0;
        try {
            for (int i = 0; i < product_list.size(); i++) {
                if (i == excludePosition) continue; // ❌ Skip current
                String qtyStr = product_list.get(i).getBatchQty();
                if (!TextUtils.isEmpty(qtyStr)) {
                    Total += Double.parseDouble(qtyStr);
                }
            }
        }  catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
        return Total;
    }
    private boolean isValidDecimalInput(String text) {
        if (text == null) return false;

        text = text.trim();
        if (text.isEmpty() || text.equals(".")) return true;

        try {
            Double.parseDouble(text);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }


}