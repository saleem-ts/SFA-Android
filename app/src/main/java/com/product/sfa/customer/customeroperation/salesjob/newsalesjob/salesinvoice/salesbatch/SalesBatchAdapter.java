package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch;



import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.math.BigDecimal;
import java.math.RoundingMode;


import androidx.recyclerview.widget.RecyclerView;


import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class SalesBatchAdapter extends RecyclerView.Adapter<SalesBatchAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners {


    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    Boolean isEditing = false;
//    BatchTotal totListener;
    BatchBalance batchListener;
    String weighingItem,itemId;
    String isPage,qtyAddedStatus,sysHuomId;
    String totalQty;

    public SalesBatchAdapter(Context cContext, ArrayList<BatchArrayList> batch_list, String weighingItem, String isPage,String qtyAddedStatus,String totalQty,String itemId,String sysHuomId) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.weighingItem = weighingItem;
        this.isPage = isPage;
        this.itemId = itemId;
        this.sysHuomId = sysHuomId;
        this.qtyAddedStatus = qtyAddedStatus;
        this.totalQty = totalQty;
//        this.totListener =  (BatchTotal) cContext;
        this.batchListener =  (BatchBalance) cContext;
        TemporarySalesBatchTableAdapter.init(cContext);
        StockBatchTableAdapter.init(cContext);

    }

    @Override
    public SalesBatchAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.sales_batch_adapter, parent, false);

        return new SalesBatchAdapter.ViewHolderCustomer(view, new CustomTextWatcher());

    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(SalesBatchAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try {

            final BatchArrayList model = batch_list.get(position);

            // If SysQty is zero, make the itemView GONE (not recommended for RecyclerView performance)
            if (model.getSysQty().equals("0")) {
                holder.itemView.setVisibility(View.GONE);
                holder.itemView.setLayoutParams(new RecyclerView.LayoutParams(0, 0)); // Hide item
                return;
            } else {
                holder.itemView.setVisibility(View.VISIBLE);
                holder.itemView.setLayoutParams(new RecyclerView.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
                ));
            }
//        if(weighingItem.equals("Y")){
//            holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
//            holder.etLiQty.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
//            holder.etLiQty.setFilters(new InputFilter[]{ new DecimalDigitsInputFilter(12, 3) });
//        }
//        else {
//            holder.etLiQty.setInputType(InputType.TYPE_CLASS_NUMBER);
//            holder.etLiQty.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
//            holder.etLiQty.setFilters(new InputFilter[]{ new InputFilter.LengthFilter(9) });
////
//        }

        holder.tvBatchDate.setText(model.getBatch_Code());
            holder.tvBatchCode.setText(model.getBatch_Date());
            holder.tvUom.setText(model.getBatch_Uom());
            if (weighingItem.equals("Y")){
                holder.etLiQty.setInputType(
                        InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL
                );
                holder.etLiQty.setFilters(new InputFilter[]{
                        new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
                });
            holder.tvUomQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getSysQty())));
            holder.etLiQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getLiQty())));
            }
            else{ holder.etLiQty.setInputType(
                    InputType.TYPE_CLASS_NUMBER
            );
                holder.etLiQty.setFilters(new InputFilter[]{
                        new DecimalDigitsInputFilter(false,0)
                });

            holder.tvUomQty.setText(model.getSysQty());
            holder.etLiQty.setText(model.getLiQty());
            }
            holder.etAdjQty.setText(model.getAdjQty());
       //     if (isPage.equals("Pending") || qtyAddedStatus.equals("N")) {
//            if (isPage.equals("Pending") ) {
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
//            }
//            else {
//                holder.rlAdjMinus.setEnabled(true);
//                holder.rlAdjMinus.setAlpha(1.0f);
//                holder.rlAdjPlus.setEnabled(true);
//                holder.rlAdjPlus.setAlpha(1.0f);
//                holder.rlLiMinus.setEnabled(true);
//                holder.rlLiMinus.setAlpha(1.0f);
//                holder.rlLiPlus.setEnabled(true);
//                holder.rlLiPlus.setAlpha(1.0f);
////            holder.etAdjQty.setEnabled(true);
//                holder.etLiQty.setEnabled(true);
//            }

            int batchcount = StockBatchTableAdapter.getBatchCount(itemId,"Y");
            if(LoginSharedPref.getRotBatchautoallocation().equals("N") || (LoginSharedPref.getRotBatchautoallocation().equals("S") && batchcount > 1)){
                if (isPage.equals("Pending") ) {
                    holder.rlAdjMinus.setEnabled(false);
                    holder.rlAdjMinus.setAlpha(0.5f);
                    holder.rlAdjPlus.setEnabled(false);
                    holder.rlAdjPlus.setAlpha(0.5f);
                    holder.rlLiMinus.setEnabled(false);
                    holder.rlLiMinus.setAlpha(0.5f);
                    holder.rlLiPlus.setEnabled(false);
                    holder.rlLiPlus.setAlpha(0.5f);
//            holder.etAdjQty.setEnabled(false);
                    holder.etLiQty.setEnabled(false);
                }
                else {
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
                }
            }else {
                if(LoginSharedPref.getRotBatchautoallocationedit().equals("N")){
                    holder.rlLiMinus.setEnabled(false);
                    holder.rlLiMinus.setAlpha(0.5f);
                    holder.rlLiPlus.setEnabled(false);
                    holder.rlLiPlus.setAlpha(0.5f);
                    holder.etLiQty.setEnabled(false);
                    holder.etLiQty.setAlpha(0.5f);

                }else {
                    if (isPage.equals("Pending") ) {
                        holder.rlAdjMinus.setEnabled(false);
                        holder.rlAdjMinus.setAlpha(0.5f);
                        holder.rlAdjPlus.setEnabled(false);
                        holder.rlAdjPlus.setAlpha(0.5f);
                        holder.rlLiMinus.setEnabled(false);
                        holder.rlLiMinus.setAlpha(0.5f);
                        holder.rlLiPlus.setEnabled(false);
                        holder.rlLiPlus.setAlpha(0.5f);
//            holder.etAdjQty.setEnabled(false);
                        holder.etLiQty.setEnabled(false);
                    }
                    else {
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
                    }
                }
            }

            if (weighingItem.equals("Y")) {
                if (model.getAdjQty().equals("0.000")) {
                    holder.etAdjQty.setText("");
                } else {
                    holder.etAdjQty.setText(model.getAdjQty());
                }
                if (model.getLiQty().equals("0.000")) {
                    holder.etLiQty.setText("");
                } else {
                    holder.etLiQty.setText(model.getLiQty());
                }

                if(qtyAddedStatus.equals("N"))
                    holder.etLiQty.setText("0");
                else
                    holder.etLiQty.setText(model.getLiQty());
            }
            else {
                if (model.getAdjQty().equals("0")) {
                    holder.etAdjQty.setText("0");
                } else {
                    holder.etAdjQty.setText(model.getAdjQty());
                }
                if (model.getLiQty().equals("0")) {
                    holder.etLiQty.setText("0");
                } else {
                    holder.etLiQty.setText(model.getLiQty());
                }

                if(qtyAddedStatus.equals("N"))
                    holder.etLiQty.setText("0");
                else
                    holder.etLiQty.setText(model.getLiQty());
            }

            holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etLiQty.clearFocus();
                    if (weighingItem.equals("Y")) {
//                        double totalPickedQty = calculateTotalPicQtyDb();
//                        if (holder.etLiQty.getText().length() > 0) {
//                            if (Double.parseDouble(totalQty) > totalPickedQty) {
//                                if ((Double.parseDouble(model.getSysQty()) > Double.parseDouble(holder.etLiQty.getText().toString())) && (Double.parseDouble(totalQty) > Double.parseDouble(holder.etLiQty.getText().toString()))) {
//                                    double val = Double.parseDouble(holder.etLiQty.getText().toString());
//                                    val = val + 1;
//                                 //   holder.etLiQty.setText(String.valueOf(val));
//                                    holder.etLiQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",val)));
//
//                                    double Value = Double.parseDouble(model.getSysQty()) - val;
//                                   // holder.etAdjQty.setText(String.valueOf(Value));
//                                    holder.etAdjQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Value)));
//
//                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
//                                    batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
//                                    isEditing = false;
//                                    totListener.updateTotalDecimal();
//                                    upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatchUomId(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
//
//                                }
//                            }
//
//                        } else {
//                           // holder.etLiQty.setText(String.valueOf(0));
//                            holder.etLiQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
//
//                        }

                        double totalPickedQty = calculateTotalPicQtyDb();
                        double totalD = Double.parseDouble(totalQty);
                        double sysD = Double.parseDouble(model.getSysQty());

                        double currentVal = holder.etLiQty.getText().length() > 0 ?
                                Double.parseDouble(holder.etLiQty.getText().toString()) : 0.0;

                        // Remaining allowed considering BOTH constraints
                        double remTotal = totalD - totalPickedQty;     // total qty remaining
                        double remSys = sysD - currentVal;            // sys qty remaining

                        if (remTotal <= 0 || remSys <= 0) {
                            return; // cannot add anything
                        }

                        // Try to add 1.0 but limit to min of remaining
                        double addQty = Math.min(1.0, Math.min(remTotal, remSys));

                        double newVal = currentVal + addQty;

                        holder.etLiQty.setText(String.format(Locale.US,
                                "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", newVal));

                        double adj = sysD - newVal;

                        holder.etAdjQty.setText(String.format(Locale.US,
                                "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", adj));

                        batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                        batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                        isEditing = false;
                        //totListener.updateTotalDecimal();
                        batchListener.updateBalanceDb();

                        upDateTable(itemId, "Y",
                                batch_list.get(position).getBatch_Date(),
                                batch_list.get(position).getBatch_Code(),
                                batch_list.get(position).getBatchUomId(),
                                batch_list.get(position).getLiQty(),
                                batch_list.get(position).getSysQty(),
                                batch_list.get(position).getAdjQty(),
                                batch_list.get(position).getDspSerialId());
                    }
                    else {
                    int totalPickedQty = calculateTotalPicQty();
                    if (holder.etLiQty.getText().length() > 0) {
                        if (Integer.parseInt(totalQty) > totalPickedQty) {
                            if ((Integer.parseInt(model.getSysQty()) > Integer.parseInt(holder.etLiQty.getText().toString())) && (Integer.parseInt(totalQty) > Integer.parseInt(holder.etLiQty.getText().toString()))) {
                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                val = val + 1;
                                holder.etLiQty.setText(String.valueOf(val));
                                int Value = Integer.parseInt(model.getSysQty()) - val;
                                holder.etAdjQty.setText(String.valueOf(Value));
                                batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                isEditing = false;
                                //totListener.updateTotal();
                                batchListener.updateBalance();

                                upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatchUomId(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());

                            }
                        }

                    } else {
                        holder.etLiQty.setText(String.valueOf(0));
                    }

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
                            if (weighingItem.equals("Y")) {
                                if (Double.parseDouble(holder.etLiQty.getText().toString()) != 0) {
                                    double val = Double.parseDouble(holder.etLiQty.getText().toString());
                                    val = val - 1;
                                    if (val > 0) {
                                        val = val;
                                    } else {
                                        val = 0;
                                    }
                                    holder.etLiQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",val)));

                                    double Value = Double.parseDouble(model.getSysQty()) - val;
                                    holder.etAdjQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",Value)));

                                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                    batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                    isEditing = false;
                                    //totListener.updateTotalDecimal();
                                    batchListener.updateBalanceDb();
                                    upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatchUomId(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());

                                }
                            }
                            else {
                            if (Integer.parseInt(holder.etLiQty.getText().toString()) != 0) {
                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                val = val - 1;
                                if (val > 0) {
                                    val = val;
                                } else {
                                    val = 0;
                                }
                                holder.etLiQty.setText(String.valueOf(val));
                                int Value = Integer.parseInt(model.getSysQty()) - val;
                                holder.etAdjQty.setText(String.valueOf(Value));

                                batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
                                batch_list.get(position).setLiQty(holder.etLiQty.getText().toString());
                                isEditing = false;
                                //totListener.updateTotal();
                                batchListener.updateBalance();
                                upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatchUomId(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());

                            }
                        }
                        }



                    }
                }
            });


            holder.etAdjQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.etAdjQty.getText().clear();

                }
            });

            holder.etAdjQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
                        //if(Integer.parseInt(holder.etHUom.getText().toString().trim()) < Integer.parseInt(model.getHQty()))
                        {
                            holder.textWatcher.updatePosition(position, "case", model.getIndex(), holder.etAdjQty, holder.tvUomQty, holder.etLiQty);
                            holder.etAdjQty.addTextChangedListener(holder.textWatcher);
                            isEditing = true;
                        }
                    } else {
                        holder.etAdjQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }

                }
            });

            holder.etLiQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.etLiQty.getText().clear();

                }
            });

            holder.etLiQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
                        //if(Integer.parseInt(holder.etHUom.getText().toString().trim()) < Integer.parseInt(model.getHQty()))
                        {
                            holder.textWatcher.updatePosition(position, "liQty", model.getIndex(), holder.etLiQty, holder.tvUomQty, holder.etAdjQty);
                            holder.etLiQty.addTextChangedListener(holder.textWatcher);
                            isEditing = true;
                        }
                    } else {
                        holder.etLiQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }
                }
            });
            holder.etAdjQty.setSelection(holder.etAdjQty.getText().length());
            holder.etLiQty.setSelection(holder.etLiQty.getText().length());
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

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvBatchCode;

        TextView tvBatchDate;
        TextView tvUom;
        TextView tvUomQty;

        EditText etAdjQty,etLiQty;
        // RelativeLayout rlCustomerItems;
        RelativeLayout rlAdjPlus,rlLiPlus,rlAdjMinus,rlLiMinus;

        public SalesBatchAdapter.CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView, SalesBatchAdapter.CustomTextWatcher watcher) {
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
    public void upDateTable(String ItemId,String Spec,String BatchDate,String BatchNo,String BatchUom,String LiQty,String SysQty,String AdjQty,String DspSerialId){
        try {
            TemporarySalesBatchTableAdapter.update_Total_qty(ItemId, LiQty, BatchNo, DspSerialId);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

        //N
    }
    public int calculateTotalPicQty() {
        int Total = 0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {

                Total = Total + Integer.parseInt(batch_list.get(i).getLiQty());
            }

        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
        return Total;
    }
    public double calculateTotalPicQtyDb() {
        double Total = 0;
        try {
            for (int i = 0; i < batch_list.size(); i++) {

                Total = Total + Double.parseDouble(batch_list.get(i).getLiQty());
            }

        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
        return Total;
    }
//    public class CustomTextWatcher implements TextWatcher {
//
//        private int position;
//        private int listPosition;
//        long delay = 1000;
//        private String tvFlag;
//        long last_text_edit_time = 0;
//        String strText = "";
//        Handler handler = new Handler();
//        private TextView tvAdjQty;
//        private EditText etPieceQty,etLiQty;
//        int etVal;
//
//        public void updatePosition(int position, String tvFlag, int listPosition, EditText etPieceQty, TextView tvAdjQty,EditText etLiQty ) {
//            this.position = position;
//            this.listPosition = listPosition;
//            this.tvFlag = tvFlag;
//            this.tvAdjQty = tvAdjQty;
//            this.etPieceQty = etPieceQty;
//            this.etLiQty = etLiQty;
//
//        }
//
//        @Override
//        public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
//
//        }
//
//        @Override
//        public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
//
//        }
//
//        @Override
//        public void afterTextChanged(Editable editable) {
//            try {
//
//                if (isEditing) {
//
//                    strText = editable.toString().trim();
//                    if (strText.trim().equals(".")){}
//                    else{
//                    // Remove leading zeros
//                    if (strText.startsWith("0") && strText.length() > 1) {
//                        strText = strText.replaceFirst("^0+(?!$)", "");
//                        etLiQty.setText(strText);
//                        etLiQty.setSelection(strText.length());  // Move cursor to the end
//                    }
//
//
//                    if (strText.equals("")) {
//                        if(weighingItem.equals("Y")){
//                            batch_list.get(position).setLiQty("0");
//                            //batch_list.get(position).setLiQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
//
//                            etLiQty.setText("0");
//                           // etLiQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
//
//
//                          //  etLiQty.setSelection(etLiQty.getText().length()); // Move cursor to the end
//                            notifyItemChanged(position);
//                            totListener.updateTotalDecimal();
//                        }
//                        else {
//                            batch_list.get(position).setLiQty("0");
//                            etLiQty.setText("0");
//                            etLiQty.setSelection(etLiQty.getText().length()); // Move cursor to the end
//                            notifyItemChanged(position);
//                            totListener.updateTotal();
//                        }
//                        upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(),
//                                batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(),
//                                batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(),
//                                batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
//
//
//
//                    }else {
//
////                        if (!isNumberValid(strText)) {
////                            if(weighingItem.equals("Y")){
////                                 batch_list.get(position).setLiQty("0");
////                                //batch_list.get(position).setLiQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
////                                  etLiQty.setText("0");
////                                //etLiQty.setText((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",0.0)));
////                                etLiQty.setSelection(etLiQty.getText().length()); // Move cursor to the end
////                                notifyItemChanged(position);
////                                totListener.updateTotalDecimal();
////                            }
////                            else {
////                                etLiQty.setText("0");
////                                batch_list.get(position).setLiQty("0");
////                                notifyItemChanged(position);
////                                totListener.updateTotal();
////                                upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
////                            }
////                        } else {
//                            batch_list.get(position).setLiQty("0");
//                            if(weighingItem.equals("Y")){
//                                double totalPickedQty = calculateTotalPicQtyDb();
//                                if (Double.parseDouble(strText) != 0) {
//
//                                    if (Double.parseDouble(totalQty) >= totalPickedQty + Double.parseDouble(strText)) {
//                                        if (Double.parseDouble(strText) <= Double.parseDouble(batch_list.get(position).getSysQty())) {
//                                            if (Double.parseDouble(strText) <= Double.parseDouble(totalQty)) {
//                                                batch_list.get(position).setLiQty(strText);
//                                               // batch_list.get(position).setLiQty((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(strText))));
//
//                                                notifyItemChanged(position);
//                                                totListener.updateTotalDecimal();
//                                                upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
//
//                                            } else {
//                                                batch_list.get(position).setLiQty("0");
//                                                etLiQty.setText("0");
//                                                notifyItemChanged(position);
//                                                totListener.updateTotalDecimal();
//                                                upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
//
//                                            }
//                                        } else {
//                                            batch_list.get(position).setLiQty("0");
//                                            etLiQty.setText("0");
//                                            notifyItemChanged(position);
//                                            totListener.updateTotalDecimal();
//                                            upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
//
//                                        }
//                                    } else {
//                                        batch_list.get(position).setLiQty("0");
//                                        etLiQty.setText("0");
//                                        notifyItemChanged(position);
//                                        totListener.updateTotalDecimal();
//                                        upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
//
//                                    }
//
////
//                                } else {
//                                    batch_list.get(position).setLiQty("0");
//                                    etLiQty.setText("0");
//                                    notifyItemChanged(position);
//                                    totListener.updateTotalDecimal();
//                                    upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
//
//                                }
//                            }
//                            else {
//                                int totalPickedQty = calculateTotalPicQty();
//                                if (Integer.parseInt(strText) != 0) {
//
//                                    if (Integer.parseInt(totalQty) >= totalPickedQty + Integer.parseInt(strText)) {
//                                        if (Integer.parseInt(strText) <= Integer.parseInt(batch_list.get(position).getSysQty())) {
//                                            if (Integer.parseInt(strText) <= Integer.parseInt(totalQty)) {
//                                                batch_list.get(position).setLiQty(strText);
//                                                notifyItemChanged(position);
//                                                totListener.updateTotal();
//                                                upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
//
//                                            } else {
//                                                batch_list.get(position).setLiQty("0");
//                                                etLiQty.setText("0");
//                                                notifyItemChanged(position);
//                                                totListener.updateTotal();
//                                                upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
//
//                                            }
//                                        } else {
//                                            batch_list.get(position).setLiQty("0");
//                                            etLiQty.setText("0");
//                                            notifyItemChanged(position);
//                                            totListener.updateTotal();
//                                            upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
//
//                                        }
//                                    } else {
//                                        batch_list.get(position).setLiQty("0");
//                                        etLiQty.setText("0");
//                                        notifyItemChanged(position);
//                                        totListener.updateTotal();
//                                        upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
//
//                                    }
//
////
//                                } else {
//                                    batch_list.get(position).setLiQty("0");
//
//                                    etLiQty.setText("0");
//                                    notifyItemChanged(position);
//                                    totListener.updateTotal();
//                                    upDateTable(itemId, "Y", batch_list.get(position).getBatch_Date(), batch_list.get(position).getBatch_Code(), batch_list.get(position).getBatch_Uom(), batch_list.get(position).getLiQty(), batch_list.get(position).getSysQty(), batch_list.get(position).getAdjQty(), batch_list.get(position).getDspSerialId());
//
//                                }
//                            }
////                        }
//                    }
//
//                }
//                }
//            }
//            catch (Exception e){
//                showAlertDialog(cContext.getResources().getString(R.string.alert), String.valueOf(e), cContext.getResources().getString(R.string.ok), "", "");
//            }


//        }
public class CustomTextWatcher implements TextWatcher {

    private int position;
    private int listPosition;
    private String tvFlag;
    private String strText = "";
    private TextView tvAdjQty;
    private EditText etPieceQty, etLiQty;

    public void updatePosition(int position, String tvFlag, int listPosition,
                               EditText etPieceQty, TextView tvAdjQty, EditText etLiQty) {
        this.position = position;
        this.listPosition = listPosition;
        this.tvFlag = tvFlag;
        this.tvAdjQty = tvAdjQty;
        this.etPieceQty = etPieceQty;
        this.etLiQty = etLiQty;
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {}

    @Override
    public void afterTextChanged(Editable editable) {
        try {
            if (!isEditing) return;
            isEditing = false;
            strText = editable.toString().trim();
            // EMPTY OR "." CASE
            if (strText.equals("") || strText.equals(".")) {
                etLiQty.setText("0");
                batch_list.get(position).setLiQty("0");
                etLiQty.setSelection(etLiQty.getText().length());
                updateTotalsAndDB();
                isEditing = true;
                return;
            }
            // ----------------------- WEIGHING N -----------------------
            if (weighingItem.equals("N")) {
                if (strText.contains(".")) strText = "0"; // block decimals
                // Remove leading zeros
                if (strText.startsWith("0") && strText.length() > 1)
                    strText = strText.replaceFirst("^0+(?!$)", "");
                int input = Integer.parseInt(strText);
                int sysQty = Integer.parseInt(batch_list.get(position).getSysQty());

                // Handle totalQty safely if it happens to be a decimal string
                // Assuming it's an integer for Weighing N based on context
                int totalReqQtyInt = 0;
                try {
                    totalReqQtyInt = Integer.parseInt(totalQty);
                } catch(NumberFormatException e) {
                    totalReqQtyInt = (int) Double.parseDouble(totalQty);
                }
                int totalPicked = calculateTotalPicQty();
                int current = Integer.parseInt(batch_list.get(position).getLiQty().isEmpty() ? "0" : batch_list.get(position).getLiQty());
                int remainingTotal = totalReqQtyInt - (totalPicked - current);
                int maxAllowed = Math.min(sysQty, remainingTotal);
                if (input > maxAllowed) input = maxAllowed;
                batch_list.get(position).setLiQty(String.valueOf(input));
                etLiQty.setText(String.valueOf(input));
                etLiQty.setSelection(etLiQty.getText().length());
                updateTotalsAndDB();
                isEditing = true;
                return;
            }
            // ----------------------- WEIGHING Y -----------------------
            // 1. Handle Typing Logic (intermediate states)
            if (strText.endsWith(".")) {
                if (!strText.startsWith("0.")) strText = strText.replaceFirst("^0+(?!$)", "");
                batch_list.get(position).setLiQty(strText);
                etLiQty.setText(strText);
                etLiQty.setSelection(strText.length());
                isEditing = true;
                return;
            }
            if (strText.contains(".")) {
                String[] parts = strText.split("\\.");
                parts[0] = parts[0].replaceFirst("^0+(?!$)", "");
                if (parts[0].isEmpty()) parts[0] = "0";
                strText = parts[0] + "." + parts[1];
            } else {
                strText = strText.replaceFirst("^0+(?!$)", "");
                if (strText.isEmpty()) strText = "0";
            }
            // 2. Perform Calculations with BigDecimal
            BigDecimal input = new BigDecimal(strText);
            BigDecimal sysQty = new BigDecimal(batch_list.get(position).getSysQty());

            // Handle totalQty string safely
            BigDecimal totalReqQty;
            try {
                totalReqQty = new BigDecimal(totalQty);
            } catch (Exception e) {
                totalReqQty = BigDecimal.valueOf(Double.parseDouble(totalQty));
            }
            // Get previous value for this specific batch
            String prevValStr = batch_list.get(position).getLiQty();
            BigDecimal previousValue = (prevValStr == null || prevValStr.isEmpty()) ? BigDecimal.ZERO : new BigDecimal(prevValStr);

            // Get Total Picked so far (which includes the *old* value of this batch)
            // We use the helper, but immediately convert to BigDecimal and ROUND it
            // to eliminate any tiny errors accumulated in the helper's double loop.
            double totalPickedDb = calculateTotalPicQtyDb();
            BigDecimal totalPicked = BigDecimal.valueOf(totalPickedDb).setScale(3, RoundingMode.HALF_UP);
            // Calculate Remaining: TotalReq - (TotalPicked - PreviousValue)
            // (TotalPicked - PreviousValue) represents the sum of *other* batches.
            BigDecimal othersTotal = totalPicked.subtract(previousValue);
            BigDecimal remainingTotal = totalReqQty.subtract(othersTotal);
            // CRITICAL STEP: Round the remaining total to 3 decimal places.
            // This forces 5.6499999... back to 5.650
            remainingTotal = remainingTotal.setScale(3, RoundingMode.HALF_UP);
            // Max allowed = min(sysQty, remainingTotal)
            BigDecimal maxAllowed = sysQty.min(remainingTotal);

            // Ensure we don't allow negative max (if overpicked elsewhere)
            if (maxAllowed.compareTo(BigDecimal.ZERO) < 0) maxAllowed = BigDecimal.ZERO;

            // Also normalize maxAllowed scale for clean comparison
            maxAllowed = maxAllowed.setScale(3, RoundingMode.HALF_UP);
            // Check if input exceeds maxAllowed
            BigDecimal finalInput = input;
            String finalVal = strText;
            if (input.compareTo(maxAllowed) > 0) {
                finalInput = maxAllowed;
                // Convert back to string (strip trailing zeros if preferred, or keep as is)
                finalVal = finalInput.stripTrailingZeros().toPlainString();
            }
            // Save and Display
            batch_list.get(position).setLiQty(finalVal);
            etLiQty.setText(finalVal);
            etLiQty.setSelection(finalVal.length());
            // Update AdjQty: sysQty - finalInput
            BigDecimal adj = sysQty.subtract(finalInput);
            // Optional: Round adj to 3 decimals ensure display is clean
            adj = adj.setScale(3, RoundingMode.HALF_UP);

            tvAdjQty.setText(adj.stripTrailingZeros().toPlainString());
            batch_list.get(position).setAdjQty(adj.stripTrailingZeros().toPlainString());
            updateTotalsAndDB();
            isEditing = true;
        } catch (Exception ex) {
            isEditing = true;
            try {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
            } catch (Exception innerEx) {
                // Fallback if context or resources fail
                ex.printStackTrace();
            }
        }
    }
    private void updateTotalsAndDB() {
        // ... (Keep your existing implementation) ...
        try {
            notifyItemChanged(position);
            if (weighingItem.equals("Y")) {
                // totListener.updateTotalDecimal();
                batchListener.updateBalanceDb();
            } else {
                // totListener.updateTotal();
                batchListener.updateBalance();
            }
            upDateTable(
                    itemId,
                    "Y",
                    batch_list.get(position).getBatch_Date(),
                    batch_list.get(position).getBatch_Code(),
                    batch_list.get(position).getBatchUomId(),
                    batch_list.get(position).getLiQty(),
                    batch_list.get(position).getSysQty(),
                    batch_list.get(position).getAdjQty(),
                    batch_list.get(position).getDspSerialId()
            );
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }



//    private Runnable input_finish_checker = new Runnable() {
//            public void run() {
//                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
//                    isEditing = false;
//                }
//            }
//        };

    }
}
