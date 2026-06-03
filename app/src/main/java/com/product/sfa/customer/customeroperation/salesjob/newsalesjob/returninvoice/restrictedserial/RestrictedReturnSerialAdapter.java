package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.restrictedserial;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch.ResReturnSerialListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.TempBuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class RestrictedReturnSerialAdapter extends RecyclerView.Adapter<RestrictedReturnSerialAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<BatchArrayListInvoice> serialBatchList;
    ResReturnSerialListener listener;
    String invoiceId;
    String isPage,page,PageName;
    LanguageManager languageManager;


    public RestrictedReturnSerialAdapter(Context cContext, ArrayList<BatchArrayListInvoice> serialBatchList,String invoiceId,String isPage,String page,String PageName){
        this.cContext=cContext;
        this.serialBatchList=serialBatchList;
        this.invoiceId=invoiceId;
        this.isPage=isPage;
        this.page=page;
        this.PageName=PageName;
        this.listener = (ResReturnSerialListener) cContext;
        languageManager=new LanguageManager(cContext);
        TempOpenReturnBatchTableAdapter.init(cContext);
        TempBuyBackReturnBatchTableAdapter.init(cContext);
        TempRestrictedReturnBatchTableAdapter.init(cContext);
        TempRestrictedReturnTableAdapter.init(cContext);
        TempSerialReturnTableAdapter.init(cContext);
        ReasonTableAdapter.init(cContext);
    }


    @Override
    public RestrictedReturnSerialAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_restriced_return_serial, parent, false);
        return new RestrictedReturnSerialAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RestrictedReturnSerialAdapter.ViewHolderCustomer holder, int position) {
        try {
        final BatchArrayListInvoice model = serialBatchList.get(position);
        holder.tvBatchCode.setText(model.getBatch_Code());
        holder.ivChecked.setVisibility(View.VISIBLE);
        holder.rlNoStockStatus.setVisibility(View.INVISIBLE);
        holder.tvprntrnid.setText(model.getPrn_trn_id());
            if(page.equals("returnAdapter")){
            holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
            holder.ivChecked.setEnabled(false);
            if (model.getApprovalStatus().equals("A")) {
                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                holder.rlNoStockStatus.setVisibility(View.INVISIBLE);
                holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.approved));
                holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
                holder.tvApprovalReason.setVisibility(View.VISIBLE);
                if(languageManager.getLang().equals("en"))
                    holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleReasonName(model.getReasonId()));
                else
                    holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleArabicReasonName(model.getReasonId()));


            }
            else if(model.getApprovalStatus().equals("R")) {
                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                holder.rlNoStockStatus.setVisibility(View.VISIBLE);
                holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.rejected));
                holder.tvApprovalReason.setVisibility(View.VISIBLE);
                if(languageManager.getLang().equals("en"))
                    holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleReasonName(model.getReasonId()));
                else
                    holder.tvApprovalReason.setText(ReasonTableAdapter.getSingleArabicReasonName(model.getReasonId()));

                holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
//                TempRestrictedReturnBatchTableAdapter.deleteBatch(model.getItemId(),model.getInvoiceNumber(),PageName,model.getSpec());
            }
            else {
                holder.tvApprovalStatus.setVisibility(View.GONE);
                holder.tvApprovalReason.setVisibility(View.GONE);
                holder.rlNoStockStatus.setVisibility(View.INVISIBLE);
            }
        }else {
            holder.ivChecked.setEnabled(true);
            if (model.getChecked().equals("Y")) {
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));
            } else {
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
            }
        }
            holder.rlNoStockStatus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    new AlertDialog.Builder(view.getContext())
                            .setTitle(R.string.Alert)
                            .setMessage(R.string.Are_you_sure_you_want_to_delete_this_serial)
                            .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int which) {
                                    int batchQty = TempRestrictedReturnTableAdapter.getTotQtyNew(model.getItemId(),model.getInvoiceNumber(),PageName);
                                    int totalQty = batchQty - Integer.parseInt(model.getBatchQty());
                                    TempRestrictedReturnTableAdapter.updateBatchQtyNew(model.getItemId(),String.valueOf(totalQty),model.getInvoiceNumber(),PageName);
                                    if (Integer.parseInt(model.getPrn_trn_id()) > 0) {
                                        if (PageName.equals("GR")) {
                                            TempRestrictedReturnTableAdapter.deleteByItemIdBuyNew(model.getInvoiceNumber(), PageName, model.getPrn_trn_id());
                                            TempRestrictedReturnBatchTableAdapter.deleteByItemIdPrmId(model.getPrn_trn_id(), PageName, model.getInvoiceNumber());
                                            TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrn_trn_id(), PageName, model.getInvoiceNumber(), "BBFGR");
                                        }
                                        else if(PageName.equals("BR")) {
                                            TempRestrictedReturnTableAdapter.deleteByItemIdBuyNew(model.getInvoiceNumber(), PageName,model.getPrn_trn_id());
                                            TempRestrictedReturnBatchTableAdapter.deleteByItemIdPrmId(model.getPrn_trn_id(), PageName, model.getInvoiceNumber());
                                            TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrn_trn_id(), PageName, model.getInvoiceNumber(), "BBFBR");
                                        }

                                    }else {
                                        TempRestrictedReturnBatchTableAdapter.deleteSerialRecord(model.getBatch_Code(), model.getItemId(), model.getInvoiceNumber(), PageName, "S");
                                    }

                                    boolean allNoBatchData;
                                    allNoBatchData = TempRestrictedReturnBatchTableAdapter.isNoData(model.getItemId(), model.getInvoiceNumber(), "S", PageName);
                                    if (allNoBatchData) {
                                        TempRestrictedReturnTableAdapter.deleteByItemId(model.getItemId(), model.getInvoiceNumber(),"S", PageName, PageName);
                                    }
//                                    boolean allNoData;
//                                    allNoData = TempRestrictedReturnBatchTableAdapter.isNoDataBuy(model.getItemId(), model.getInvoiceNumber(), "S", PageName, "N", model.getPrn_trn_id());
//                                    if (allNoData && (Integer.parseInt(model.getPrn_trn_id()) > 0)) {
//                                        if (PageName.equals("GR")) {
//                                            TempRestrictedReturnTableAdapter.deleteByItemIdBuyNew(model.getInvoiceNumber(), PageName, model.getPrn_trn_id());
//                                            TempRestrictedReturnBatchTableAdapter.deleteByItemIdPrmId(model.getPrn_trn_id(), PageName, model.getInvoiceNumber());
//                                            TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrn_trn_id(), PageName, model.getInvoiceNumber(), "BBFGR");
//                                        }
//                                        else if(PageName.equals("BR")) {
//                                            TempRestrictedReturnTableAdapter.deleteByItemIdBuyNew(model.getInvoiceNumber(), PageName,model.getPrn_trn_id());
//                                            TempRestrictedReturnBatchTableAdapter.deleteByItemIdPrmId(model.getPrn_trn_id(), PageName, model.getInvoiceNumber());
//                                            TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(model.getPrn_trn_id(), PageName, model.getInvoiceNumber(), "BBFBR");
//                                        }
//
//                                    }
                                    try {
                                        int k = serialBatchList.size();
                                        int a[];
                                        String s1 = "";
                                        for (int i = k - 1; i >= 0; i--) {
                                            try {
                                                if (serialBatchList.get(i).getPrn_trn_id().equals(holder.tvprntrnid.getText().toString())
                                                        && !serialBatchList.get(i).getPrmId().equals("0")) {
                                                    if (s1.equals("")) {
                                                        s1 = String.valueOf(i);
                                                    } else {
                                                        s1 = s1 + "," + String.valueOf(i);
                                                    }
                                                    //sales_details.remove(i);
                                                }
                                            }
                                            catch (Exception ex) {

                                            }

                                        }

                                        if (s1.equals("")) {
                                            serialBatchList.remove(position);
                                            notifyItemRemoved(position);
                                            notifyItemRangeChanged(position, serialBatchList.size());
                                            listener.delete(position,holder.tvprntrnid.getText().toString(),1);

                                        }
                                        else
                                        {
                                            String[] namesList = s1.split(",");
                                            for (String name : namesList) {
                                                serialBatchList.remove(Integer.parseInt(name));
                                                notifyItemRemoved(Integer.parseInt(name));
                                                notifyItemRangeChanged(Integer.parseInt(name), serialBatchList.size());
                                                listener.delete(Integer.parseInt(name), holder.tvprntrnid.getText().toString(), 2);
                                            }
                                        }
                                    }

                                    catch (Exception ex) {

                                    }

                                }
                            })
                            .setNegativeButton(android.R.string.no, null) // Do nothing on "No" button click
//                        .setIcon(android.R.drawable.ic_dialog_alert)
                            .show();
                }
            });

            holder.rl_parent.setOnClickListener(view -> {
            if (model.getChecked().equals("N")) {
                model.setChecked("Y");
                model.setBatchQty("1");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.checked));

                serialBatchList.get(position).setBatchQty("1");
//                upDatePhyStock(serialBatchList.get(position).getItemId(),serialBatchList.get(position).getBatch_Code(),serialBatchList.get(position).getChecked(),serialBatchList.get(position).getPhy_stk());
                listener.SelectionChanged(position, 1);
            } else {
                model.setChecked("N");
                model.setBatchQty("0");
                holder.ivChecked.setImageDrawable(cContext.getResources().getDrawable(R.drawable.unchecked));
                serialBatchList.get(position).setBatchQty("0");
//                upDatePhyStock(serialBatchList.get(position).getItemId(),serialBatchList.get(position).getBatch_Code(),serialBatchList.get(position).getChecked(),serialBatchList.get(position).getPhy_stk());
                listener.SelectionChanged(position, -1);
            }
            notifyItemChanged(position);
        });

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
        return serialBatchList.size();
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        RelativeLayout rl_parent,rlNoStockStatus;
        TextView tvBatchCode, tvBatchDate,tvApprovalStatus,tvApprovalReason,tvprntrnid;
        ImageView ivChecked;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            try {
                rl_parent = itemView.findViewById(R.id.rl_parent);
                tvBatchCode = itemView.findViewById(R.id.tv_batch_code_load_in_batch);
                ivChecked = itemView.findViewById(R.id.iv_checked_loadin_batch);
                rlNoStockStatus = itemView.findViewById(R.id.rl_no_stock_status);
                tvApprovalStatus = itemView.findViewById(R.id.tv_approval_status);
                tvApprovalReason = itemView.findViewById(R.id.tv_approval_remark);
                tvprntrnid = itemView.findViewById(R.id.tv_prn_trn_id);
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
            }
        }
    }
    public void upDatePhyStock(String ItemID,String BatchNo,String Checked,String PhyStk){
        try {
            TempSerialReturnTableAdapter.update_checked_qty(ItemID, BatchNo, Checked, PhyStk);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
    }
}
