package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.restrictedbatch;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Build;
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
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchTotalInvoice;
import com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch.ApprovalReturnBatchAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.TempBuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class RestrictedReturnBatchAdapter extends RecyclerView.Adapter<RestrictedReturnBatchAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners{


    private Context cContext;
    private ArrayList<BatchArrayListInvoice> product_list;

    Boolean isEditing = false;
    BatchTotalInvoice totListener;
    String invoiceId,isPage,reqHQty,reqLQty,page,weighingItem,PageName;
    int totalReqQty;
    LanguageManager languageManager;


    public RestrictedReturnBatchAdapter(Context cContext, ArrayList<BatchArrayListInvoice> product_list,String invoiceId,String isPage,String reqHQty,String reqLQty,int totalReqQty,String page,String weighingItem,String PageName) {
        this.cContext = cContext;
        this.product_list = product_list;
        this.invoiceId = invoiceId;
        this.isPage = isPage;
        this.reqHQty = reqHQty;
        this.reqLQty = reqLQty;
        this.page = page;
        this.weighingItem = weighingItem;
        this.PageName = PageName;
        this.totalReqQty = totalReqQty;
        this.totListener =  (BatchTotalInvoice) cContext;
        languageManager=new LanguageManager(cContext);
        TempRestrictedReturnBatchTableAdapter.init(cContext);
        RestrictedReturnBatchDataTableAdapter.init(cContext);
        RouteItemsSelUOMTableAdapter.init(cContext);
        ReasonTableAdapter.init(cContext);
        TempBuyBackReturnBatchTableAdapter.init(cContext);
        TempRestrictedReturnTableAdapter.init(cContext);

    }

    @Override
    public RestrictedReturnBatchAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_approval_batch_adapter, parent, false);

        return new RestrictedReturnBatchAdapter.ViewHolderCustomer(view,new RestrictedReturnBatchAdapter.CustomTextWatcher());

    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(RestrictedReturnBatchAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final BatchArrayListInvoice model = product_list.get(position);
//        try {
            holder.tvBatchCode.setText(model.getBatch_Code());
            holder.tvBatchDate.setText(model.getBatch_Date());
            holder.tvDelQty.setVisibility(View.VISIBLE);
            holder.tvDelQty.setText(model.getDelQty());
            holder.tvprntrnid.setText(model.getPrn_trn_id());

            if (weighingItem.equals("N"))
                holder.etLiQty.setText(model.getBatchQty());
            else
                holder.etLiQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getBatchQty())));

            if (page.equals("returnAdapter")) {
                holder.rlLiMinus.setEnabled(false);
                holder.rlLiMinus.setVisibility(View.INVISIBLE);
                holder.rlLiMinus.setAlpha(0.5f);
                holder.rlLiPlus.setEnabled(false);
                holder.rlLiPlus.setVisibility(View.INVISIBLE);
                holder.rlLiPlus.setAlpha(0.5f);
                holder.etLiQty.setEnabled(false);

                if (model.getApprovalStatus().equals("A")) {
                    holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                    holder.rlNoStockStatus.setVisibility(View.INVISIBLE);
                    holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.approved));
                    holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                    holder.tvApprovalReason.setVisibility(View.VISIBLE);
                    if (languageManager.getLang().equals("en"))
                        holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleReasonName(model.getReasonId()));
                    else
                        holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleArabicReasonName(model.getReasonId()));


                } else if (model.getApprovalStatus().equals("R")) {
                    holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                    holder.rlNoStockStatus.setVisibility(View.VISIBLE);
                    holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.rejected));
                    holder.tvApprovalReason.setVisibility(View.VISIBLE);
                    if (languageManager.getLang().equals("en"))
                        holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleReasonName(model.getReasonId()));
                    else
                        holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleArabicReasonName(model.getReasonId()));

                    holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
//                TempRestrictedReturnBatchTableAdapter.deleteBatch(model.getItemId(),model.getInvoiceNumber(),PageName,model.getSpec());
                } else {
                    holder.tvApprovalStatus.setVisibility(View.GONE);
                    holder.tvApprovalReason.setVisibility(View.GONE);
                    holder.rlNoStockStatus.setVisibility(View.INVISIBLE);
                }
            } else {
                holder.rlLiMinus.setEnabled(true);
                holder.rlLiMinus.setAlpha(1.0f);
                holder.rlLiPlus.setEnabled(true);
                holder.rlLiPlus.setAlpha(1.0f);
                holder.etLiQty.setEnabled(true);
                holder.rlNoStockStatus.setVisibility(View.INVISIBLE);

            }

            holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etLiQty.clearFocus();
                    String uomUpc = RouteItemsSelUOMTableAdapter.getMinUomUPC(product_list.get(position).getItemId());

                    if (holder.etLiQty.getText().length() > 0) {
                        int totalPickedQty = calculateTotalPicQty();
                        if (totalReqQty >= totalPickedQty + Integer.parseInt(uomUpc)) {
                            if (Integer.parseInt(product_list.get(position).getDelQty()) >=
                                    Integer.parseInt(product_list.get(position).getBatchQty()) + Integer.parseInt(uomUpc)) {
                                int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                val = val + Integer.parseInt(uomUpc);
                                product_list.get(position).setBatchQty(String.valueOf(val));
                                totListener.updateTotal();
                                notifyItemChanged(position);
                                RestrictedReturnBatchDataTableAdapter.update_bacth_qty(String.valueOf(val), model.getItemId(), model.getBatch_Code(), "Y");

                            } else {
                                product_list.get(position).setBatchQty(product_list.get(position).getDelQty());
                                RestrictedReturnBatchDataTableAdapter.update_bacth_qty(product_list.get(position).getDelQty(), model.getItemId(), model.getBatch_Code(), "Y");
                                totListener.updateTotal();
                                notifyItemChanged(position);
                            }
                        }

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
                                    totListener.updateTotal();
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
            holder.rlNoStockStatus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    new AlertDialog.Builder(view.getContext())
                            .setTitle(R.string.Alert)
                            .setMessage(R.string.Are_you_sure_you_want_to_delete_this_batch)
                            .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int which) {
                                    int batchQty = TempRestrictedReturnTableAdapter.getTotQtyNew(model.getItemId(), model.getInvoiceNumber(), PageName);
                                    int totalQty = batchQty - Integer.parseInt(model.getBatchQty());
                                    TempRestrictedReturnTableAdapter.updateBatchQtyNew(model.getItemId(), String.valueOf(totalQty), model.getInvoiceNumber(), PageName);
                                    if (Integer.parseInt(model.getPrn_trn_id()) > 0) {
                                        if (PageName.equals("GR")) {
                                            TempRestrictedReturnTableAdapter.deleteByItemIdBuyNew(model.getInvoiceNumber(), PageName, model.getPrn_trn_id());
                                            TempRestrictedReturnBatchTableAdapter.deleteByItemIdPrmId(model.getPrn_trn_id(), PageName, model.getInvoiceNumber());
                                            TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrn_trn_id(), PageName, model.getInvoiceNumber(), "BBFGR");
                                        } else if (PageName.equals("BR")) {
                                            TempRestrictedReturnTableAdapter.deleteByItemIdBuyNew(model.getInvoiceNumber(), PageName, model.getPrn_trn_id());
                                            TempRestrictedReturnBatchTableAdapter.deleteByItemIdPrmId(model.getPrn_trn_id(), PageName, model.getInvoiceNumber());
                                            TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrn_trn_id(), PageName, model.getInvoiceNumber(), "BBFBR");
                                        }

                                    } else {
                                        TempRestrictedReturnBatchTableAdapter.deleteSerialRecord(model.getBatch_Code(), model.getItemId(), model.getInvoiceNumber(), PageName, "Y");
                                    }

                                    boolean allNoBatchData;
                                    allNoBatchData = TempRestrictedReturnBatchTableAdapter.isNoData(model.getItemId(), model.getInvoiceNumber(), "Y", PageName);
                                    if (allNoBatchData) {
                                        TempRestrictedReturnTableAdapter.deleteByItemId(model.getItemId(), model.getInvoiceNumber(), "Y", PageName, PageName);
                                    }
                                    boolean allNoData;
                                    allNoData = TempRestrictedReturnBatchTableAdapter.isNoDataBuy(model.getItemId(), model.getInvoiceNumber(), "Y", PageName, "N", model.getPrn_trn_id());
                                    if (allNoData && (Integer.parseInt(model.getPrn_trn_id()) > 0)) {
                                        if (PageName.equals("GR")) {
                                            TempRestrictedReturnTableAdapter.deleteByItemIdBuyNew(model.getInvoiceNumber(), PageName, model.getPrn_trn_id());
                                            TempRestrictedReturnBatchTableAdapter.deleteByItemIdPrmId(model.getPrn_trn_id(), PageName, model.getInvoiceNumber());
                                            TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrn_trn_id(), PageName, model.getInvoiceNumber(), "BBFGR");
                                        } else if (PageName.equals("BR")) {
                                            TempRestrictedReturnTableAdapter.deleteByItemIdBuyNew(model.getInvoiceNumber(), PageName, model.getPrn_trn_id());
                                            TempRestrictedReturnBatchTableAdapter.deleteByItemIdPrmId(model.getPrn_trn_id(), PageName, model.getInvoiceNumber());
                                            TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrn_trn_id(), PageName, model.getInvoiceNumber(), "BBFBR");
                                        }

                                    }
                                    try {
                                        int k = product_list.size();
                                        int a[];
                                        String s1 = "";
                                        for (int i = k - 1; i >= 0; i--) {
                                            try {
                                                if (product_list.get(i).getPrn_trn_id().equals(holder.tvprntrnid.getText().toString())
                                                        && !product_list.get(i).getPrmId().equals("0")) {
                                                    if (s1.equals("")) {
                                                        s1 = String.valueOf(i);
                                                    } else {
                                                        s1 = s1 + "," + String.valueOf(i);
                                                    }
                                                    //sales_details.remove(i);
                                                }
                                            } catch (Exception ex) {

                                            }

                                        }

                                        if (s1.equals("")) {
                                            product_list.remove(position);
                                            notifyItemRemoved(position);
                                            notifyItemRangeChanged(position, product_list.size());
                                            totListener.delete(position, holder.tvprntrnid.getText().toString(), 1);

                                        } else {
                                            String[] namesList = s1.split(",");
                                            for (String name : namesList) {
                                                product_list.remove(Integer.parseInt(name));
                                                notifyItemRemoved(Integer.parseInt(name));
                                                notifyItemRangeChanged(Integer.parseInt(name), product_list.size());
                                                totListener.delete(Integer.parseInt(name), holder.tvprntrnid.getText().toString(), 2);
                                            }
                                        }
                                    } catch (Exception ex) {

                                    }

                                }
                            })
                            .setNegativeButton(android.R.string.no, null) // Do nothing on "No" button click
//                        .setIcon(android.R.drawable.ic_dialog_alert)
                            .show();
                }
            });
//        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
//        }

    }
    public boolean isNumberValid(String number) {

        return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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
        TextView tvUom;
        TextView tvUomQty;
        TextView tvApprovalStatus,tvApprovalReason,tvprntrnid;
        EditText etAdjQty,etLiQty;
        // RelativeLayout rlCustomerItems;
        RelativeLayout rlAdjPlus,rlLiPlus,rlAdjMinus,rlLiMinus,rlNoStockStatus;
        public RestrictedReturnBatchAdapter.CustomTextWatcher textWatcher;


        public ViewHolderCustomer(@NonNull View itemView,RestrictedReturnBatchAdapter.CustomTextWatcher watcher) {
            super(itemView);
            //  rlCustomerItems= itemView.findViewById(R.id.rl_customer_profile_adapter);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            tvDelQty = itemView.findViewById(R.id.tv_del_qty_batch_adpater);
            rlNoStockStatus = itemView.findViewById(R.id.rl_no_stock_status);
            etLiQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            tvApprovalStatus = itemView.findViewById(R.id.tv_approval_status);
            tvApprovalReason = itemView.findViewById(R.id.tv_approval_remark);
            rlNoStockStatus = itemView.findViewById(R.id.rl_no_stock_status);
            tvprntrnid = itemView.findViewById(R.id.tv_prn_trn_id);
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
                        totListener.updateTotal();
                    } else {
                        try {
                            if (Integer.parseInt(strText) > 0) {

                                int totalPickedQty = calculateTotalPicQty(position);

                                if (totalReqQty >= totalPickedQty + Integer.parseInt(strText)) {
                                    if (Integer.parseInt(product_list.get(position).getDelQty()) >= Integer.parseInt(strText)) {
                                        int pos = etLiQty.getText().length();
                                        etLiQty.setSelection(pos);
                                        product_list.get(position).setBatchQty(strText);
                                        RestrictedReturnBatchDataTableAdapter.update_bacth_qty(String.valueOf(product_list.get(position).getBatchQty()), product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y");
                                        totListener.updateTotal();
                                    } else {
                                        product_list.get(position).setBatchQty(product_list.get(position).getDelQty());
                                        etLiQty.removeTextChangedListener(this);
                                        etLiQty.setText(product_list.get(position).getDelQty());
                                        etLiQty.addTextChangedListener(this);
                                        int pos = etLiQty.getText().length();
                                        etLiQty.setSelection(pos);
                                        RestrictedReturnBatchDataTableAdapter.update_bacth_qty(String.valueOf(product_list.get(position).getBatchQty()), product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y");
                                        totListener.updateTotal();
                                    }
                                } else {
                                    int balance = totalReqQty - totalPickedQty;
                                    if (Integer.parseInt(product_list.get(position).getDelQty()) >= balance) {
                                        product_list.get(position).setBatchQty(String.valueOf(balance));
                                        etLiQty.removeTextChangedListener(this);
                                        etLiQty.setText(String.valueOf(balance));
                                        etLiQty.addTextChangedListener(this);
                                        int pos = etLiQty.getText().length();
                                        etLiQty.setSelection(pos);
                                        RestrictedReturnBatchDataTableAdapter.update_bacth_qty(String.valueOf(product_list.get(position).getBatchQty()), product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y");
                                        totListener.updateTotal();
                                    } else {
                                        product_list.get(position).setBatchQty(product_list.get(position).getDelQty());
                                        etLiQty.removeTextChangedListener(this);
                                        etLiQty.setText(product_list.get(position).getDelQty());
                                        etLiQty.addTextChangedListener(this);
                                        int pos = etLiQty.getText().length();
                                        etLiQty.setSelection(pos);
                                        RestrictedReturnBatchDataTableAdapter.update_bacth_qty(String.valueOf(product_list.get(position).getBatchQty()), product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y");
                                        totListener.updateTotal();
                                    }

                                }
//
                            } else {
                                etLiQty.removeTextChangedListener(this);
                                etLiQty.setText("0");
                                etLiQty.addTextChangedListener(this);
                                int pos = etLiQty.getText().length();
                                etLiQty.setSelection(pos);
                                RestrictedReturnBatchDataTableAdapter.update_bacth_qty(String.valueOf(0), product_list.get(position).getItemId(), product_list.get(position).getBatch_Code(), "Y");
                                totListener.updateTotal();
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
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
            }        }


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

        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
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
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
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
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "", "");
        }
        return Total;
    }
}
