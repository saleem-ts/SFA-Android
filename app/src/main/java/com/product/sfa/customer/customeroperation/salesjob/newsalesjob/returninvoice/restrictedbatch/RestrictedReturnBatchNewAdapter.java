package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.restrictedbatch;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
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

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchTotalInvoice;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.TempBuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class RestrictedReturnBatchNewAdapter extends RecyclerView.Adapter<RestrictedReturnBatchNewAdapter.ViewHolderCustomer> implements
        CustomAlertDialogOld.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<BatchArrayListInvoice> product_list;

    Boolean isEditing = false;
    BatchTotalInvoice totListener;
    String invoiceId,isPage,reqHQty,reqLQty,page,PageName,weighingItem;
    int totalReqQty;
    double totalReqQtyDb;
    LanguageManager languageManager;


    public RestrictedReturnBatchNewAdapter(Context cContext, ArrayList<BatchArrayListInvoice> product_list, String invoiceId, String isPage, String reqHQty, String reqLQty, int totalReqQty, String page,String PageName,String weighingItem,double totalReqQtyDb) {
        this.cContext = cContext;
        this.product_list = product_list;
        this.invoiceId = invoiceId;
        this.isPage = isPage;
        this.reqHQty = reqHQty;
        this.reqLQty = reqLQty;
        this.page = page;
        this.PageName = PageName;
        this.weighingItem = weighingItem;
        this.totalReqQty = totalReqQty;
        this.totalReqQtyDb = totalReqQtyDb;
        languageManager=new LanguageManager(cContext);
        this.totListener =  (BatchTotalInvoice) cContext;
        TempRestrictedReturnBatchTableAdapter.init(cContext);
        RestrictedReturnBatchDataTableAdapter.init(cContext);
        RouteItemsSelUOMTableAdapter.init(cContext);
        ReasonTableAdapter.init(cContext);
        TempBuyBackReturnBatchTableAdapter.init(cContext);
        TempRestrictedReturnTableAdapter.init(cContext);

    }
    @NotNull
    @Override
    public RestrictedReturnBatchNewAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_approval_batch_adapter, parent, false);

        return new RestrictedReturnBatchNewAdapter.ViewHolderCustomer(view,new RestrictedReturnBatchNewAdapter.CustomTextWatcher());

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(@NotNull RestrictedReturnBatchNewAdapter.ViewHolderCustomer holder, int position) {

        try{
        final BatchArrayListInvoice model = product_list.get(position);
        holder.tvBatchCode.setText(model.getBatch_Code());
        holder.tvBatchDate.setText(model.getBatch_Date());
        holder.tvDelQty.setVisibility(View.VISIBLE);
        holder.tvDelQty.setText(model.getDelQty());
        holder.etLiQty.setText(model.getBatchQty());
        holder.tvprntrnid.setText(model.getPrn_trn_id());


        holder.rlLiMinus.setEnabled(true);
        holder.rlLiMinus.setAlpha(1.0f);
        holder.rlLiPlus.setEnabled(true);
        holder.rlLiPlus.setAlpha(1.0f);
        holder.etLiQty.setEnabled(true);

//            if (page.equals("returnAdapter")) {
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
//            } else {
//                holder.rlNoStockStatus.setVisibility(View.INVISIBLE);
//
//            }

        holder.rlNoStockStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new AlertDialog.Builder(view.getContext())
                        .setTitle(R.string.Alert)
                        .setMessage(R.string.Are_you_sure_you_want_to_delete_this_batch)
                        .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                int batchQty = TempRestrictedReturnTableAdapter.getTotQtyNew(model.getItemId(),model.getInvoiceNumber(),PageName);
                                int totalQty = batchQty - Integer.parseInt(model.getBatchQty());
                                TempRestrictedReturnTableAdapter.updateBatchQtyNew(model.getItemId(),String.valueOf(totalQty),model.getInvoiceNumber(),PageName);
                                if (Integer.parseInt(model.getPrn_trn_id()) > 0){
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
                                    TempRestrictedReturnBatchTableAdapter.deleteSerialRecord(model.getBatch_Code(), model.getItemId(), model.getInvoiceNumber(), PageName, "Y");
                                }

                                boolean allNoBatchData;
                                allNoBatchData = TempRestrictedReturnBatchTableAdapter.isNoData(model.getItemId(), model.getInvoiceNumber(), "Y", PageName);
                                if (allNoBatchData) {
                                    TempRestrictedReturnTableAdapter.deleteByItemId(model.getItemId(), model.getInvoiceNumber(),"Y", PageName, PageName);
                                }
                                boolean allNoData;
                                allNoData = TempRestrictedReturnBatchTableAdapter.isNoDataBuy(model.getItemId(), model.getInvoiceNumber(), "Y", PageName, "N", model.getPrn_trn_id());
                                if (allNoData && (Integer.parseInt(model.getPrn_trn_id()) > 0)) {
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
                                        }
                                        catch (Exception ex) {

                                        }

                                    }

                                    if (s1.equals("")) {
                                        product_list.remove(position);
                                        notifyItemRemoved(position);
                                        notifyItemRangeChanged(position, product_list.size());
                                        totListener.delete(position,holder.tvprntrnid.getText().toString(),1);

                                    }
                                    else
                                    {
                                        String[] namesList = s1.split(",");
                                        for (String name : namesList) {
                                            product_list.remove(Integer.parseInt(name));
                                            notifyItemRemoved(Integer.parseInt(name));
                                            notifyItemRangeChanged(Integer.parseInt(name), product_list.size());
                                            totListener.delete(Integer.parseInt(name), holder.tvprntrnid.getText().toString(), 2);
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

//        holder.rlNoStockStatus.setOnClickListener(v -> {
//            int adapterPosition = holder.getAdapterPosition();
//            if (adapterPosition == RecyclerView.NO_POSITION) return;
//
//            String prnTrnId = model.getPrn_trn_id();
//            String itemId = model.getItemId();
//            String invoiceNo = model.getInvoiceNumber();
//            String batchCode = model.getBatch_Code();
//            String batchQtyStr = model.getBatchQty();
//
//            // DB updates
//            int batchQty = TempRestrictedReturnTableAdapter.getTotQty(itemId, invoiceNo, PageName);
//            int totalQty = batchQty - Integer.parseInt(batchQtyStr);
//            TempRestrictedReturnTableAdapter.updateBatchQty(itemId, String.valueOf(totalQty), invoiceNo, PageName);
//            TempRestrictedReturnBatchTableAdapter.deleteSerialRecord(batchCode, itemId, invoiceNo, PageName, "Y");
//
//            boolean allNoBatchData = TempRestrictedReturnBatchTableAdapter.isNoData(itemId, invoiceNo, "Y", PageName);
//            if (allNoBatchData) {
//                TempRestrictedReturnTableAdapter.deleteByItemId(itemId, invoiceNo, "Y", PageName, PageName);
//            }
//
//            boolean allNoData = TempRestrictedReturnBatchTableAdapter.isNoDataBuy(itemId, invoiceNo, "Y", PageName, "N", prnTrnId);
//            if (allNoData && Integer.parseInt(prnTrnId) > 0) {
//                if (PageName.equals("GR")) {
//                    TempRestrictedReturnTableAdapter.deleteByItemIdBuy(invoiceNo, PageName, prnTrnId);
//                    TempRestrictedReturnBatchTableAdapter.deleteByItemIdPrmId(prnTrnId, PageName, invoiceNo);
//                    TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(prnTrnId, PageName, invoiceNo, "BBFGR");
//                } else if (PageName.equals("BR")) {
//                    TempRestrictedReturnTableAdapter.deleteByItemIdBuy(invoiceNo, PageName, prnTrnId);
//                    TempRestrictedReturnBatchTableAdapter.deleteByItemIdPrmId(prnTrnId, PageName, invoiceNo);
//                    TempBuyBackReturnBatchTableAdapter.deleteByItemIdPm(prnTrnId, PageName, invoiceNo, "BBFBR");
//                }
//            }
//
//            try {
//                String s1 = "";
//                for (int i = product_list.size() - 1; i >= 0; i--) {
//                    try {
//                        if (product_list.get(i).getPrn_trn_id().equals(prnTrnId)
//                                && !product_list.get(i).getPrmId().equals("0")) {
//                            s1 = s1.isEmpty() ? String.valueOf(i) : s1 + "," + i;
//                        }
//                    } catch (Exception ex) {
//                        ex.printStackTrace();
//                    }
//                }
//
//                Set<Integer> indexSet = new HashSet<>();
//                for (String name : s1.split(",")) {
//                    try {
//                        if (!name.trim().isEmpty()) {
//                            indexSet.add(Integer.parseInt(name.trim()));
//                        }
//                    } catch (NumberFormatException e) {
//                        e.printStackTrace();
//                    }
//                }
//
//                if (!indexSet.isEmpty()) {
//                    List<Integer> indexList = new ArrayList<>(indexSet);
//                    removeMultiple(indexList, prnTrnId);
//                } else {
//                    product_list.remove(adapterPosition);
//                    notifyItemRemoved(adapterPosition);
//                    totListener.delete(adapterPosition, prnTrnId, 1);
//                }
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        });




        holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                holder.etLiQty.clearFocus();

                if (holder.etLiQty.getText().length() > 0) {
                    if(weighingItem.equals("N")) {
                        String uomUpc = RouteItemsSelUOMTableAdapter.getMinUomUPC(product_list.get(position).getItemId());
                        int val = Integer.parseInt(holder.etLiQty.getText().toString());
                        int totalPickedQty = calculateTotalPicQty();

                        // 🔹 Common limit check based on totalReqQty
                        if (totalReqQty >= totalPickedQty + Integer.parseInt(uomUpc)) {

                            // ✅ Case 1: AddNewBatchFlag = "N" → check DelQty limit
                            if (product_list.get(position).getAddNewBatchFlag().equals("N")) {
                                if (Integer.parseInt(product_list.get(position).getDelQty()) >=
                                        Integer.parseInt(product_list.get(position).getBatchQty()) + Integer.parseInt(uomUpc)) {

                                    val += Integer.parseInt(uomUpc);
                                } else {
                                    val = Integer.parseInt(product_list.get(position).getDelQty());
                                }
                            }
                            // ✅ Case 2: AddNewBatchFlag = "Y" → ignore DelQty, just increment normally
                            else {
                                val += Integer.parseInt(uomUpc);
                            }

                            product_list.get(position).setBatchQty(String.valueOf(val));
                            RestrictedReturnBatchDataTableAdapter.update_bacth_qty(
                                    String.valueOf(val),
                                    model.getItemId(),
                                    model.getBatch_Code(),
                                    "Y"
                            );
                            totListener.updateTotal();
                            notifyItemChanged(position);
                        }
                    }else {
                        String uomUpcStr = RouteItemsSelUOMTableAdapter
                                .getMinUomUPC(model.getItemId());

                        double uomUpc = Double.parseDouble(uomUpcStr);
                        double val = holder.etLiQty.getText().toString().isEmpty()
                                ? 0
                                : Double.parseDouble(holder.etLiQty.getText().toString());

                        double totalPickedQty = calculatePicQty();
                        String addNewBatchFlag = model.getAddNewBatchFlag();

                        // 🔹 totalReqQty validation
                        if (totalReqQtyDb >= totalPickedQty + uomUpc) {

                            if (addNewBatchFlag.equals("N")) {
                                double delQty = Double.parseDouble(model.getDelQty());

                                if (delQty >= val + uomUpc) {
                                    val += uomUpc;
                                } else {
                                    val = delQty; // clamp
                                }
                            } else {
                                val += uomUpc;
                            }

                            val = Math.max(0, val);

                            model.setBatchQty(String.valueOf(val));
                            RestrictedReturnBatchDataTableAdapter.update_bacth_qty(
                                    String.valueOf(val),
                                    model.getItemId(),
                                    model.getBatch_Code(),
                                    "Y"
                            );

                            notifyItemChanged(position);
                            totListener.updateTotalDb();
                        }
                    }
                } else {
                    holder.etLiQty.setText("0");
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
                    if(!holder.etLiQty.getText().toString().equals("")) {



                        if (!holder.etLiQty.getText().toString().equals("")) {
                            if(weighingItem.equals("N")) {
                                if (Integer.parseInt(holder.etLiQty.getText().toString()) != 0) {
                                    int val = Integer.parseInt(holder.etLiQty.getText().toString());
                                    val = val - 1;
                                    holder.etLiQty.setText(String.valueOf(val));
                                    isEditing = false;
                                    product_list.get(position).setBatchQty(String.valueOf(val));
                                    notifyItemChanged(position);
                                    totListener.updateTotal();
                                }
                            }else {
                                double val = Double.parseDouble(holder.etLiQty.getText().toString());
                                double uomUpc = Double.parseDouble(
                                        RouteItemsSelUOMTableAdapter.getMinUomUPC(model.getItemId())
                                );

                                val -= uomUpc;
                                if (val < 0) val = 0;

                                model.setBatchQty(String.valueOf(val));
                                holder.etLiQty.setText(String.valueOf(val));
                                holder.etLiQty.setSelection(holder.etLiQty.getText().length());


                                notifyItemChanged(position);
                                totListener.updateTotalDb();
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
                if (b){
                    //if(Integer.parseInt(holder.etHUom.getText().toString().trim()) < Integer.parseInt(model.getHQty()))
                    {
                        holder.textWatcher.updatePosition(position,"case",model.getIndex(),holder.etLiQty);
                        holder.etLiQty.addTextChangedListener(holder.textWatcher);
                        isEditing = true;}
                }else {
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
    //    public void removeMultiple(List<Integer> indices, String prnId) {
//        Collections.sort(indices, Collections.reverseOrder()); // Avoid shifting
//        for (int index : indices) {
//            if (index >= 0 && index < product_list.size()) {
//                product_list.remove(index);
//                notifyItemRemoved(index);
//                totListener.delete(index, prnId, 2);
//            }
//        }
//    }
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

        TextView tvBatchCode,tvDelQty;

        TextView tvBatchDate;
        TextView tvUom;
        TextView tvApprovalStatus,tvApprovalReason,tvprntrnid;

        EditText etLiQty;
        RelativeLayout rlAdjPlus,rlLiPlus,rlAdjMinus,rlLiMinus,rlNoStockStatus;
        public RestrictedReturnBatchNewAdapter.CustomTextWatcher textWatcher;


        public ViewHolderCustomer(@NonNull View itemView,RestrictedReturnBatchNewAdapter.CustomTextWatcher watcher) {
            super(itemView);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            tvDelQty = itemView.findViewById(R.id.tv_del_qty_batch_adpater);
            tvApprovalStatus = itemView.findViewById(R.id.tv_approval_status);
            tvApprovalReason = itemView.findViewById(R.id.tv_approval_remark);
            rlNoStockStatus = itemView.findViewById(R.id.rl_no_stock_status);
            tvprntrnid = itemView.findViewById(R.id.tv_prn_trn_id);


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

                    if(weighingItem.equals("N")) {
                        // Remove leading zeros
                        if (strText.startsWith("0") && strText.length() > 1) {
                            strText = strText.replaceFirst("^0+(?!$)", "");
                            etLiQty.setText(strText);
                            etLiQty.setSelection(strText.length());
                        }

                        if (strText.equals("")) {
                            product_list.get(position).setBatchQty("0");
                            RestrictedReturnBatchDataTableAdapter.update_bacth_qty(
                                    "0",
                                    product_list.get(position).getItemId(),
                                    product_list.get(position).getBatch_Code(),
                                    "Y"
                            );
                            totListener.updateTotal();
                            return;
                        }

                        int enteredQty = Integer.parseInt(strText);
                        int totalPickedQty = calculateTotalPicQty(position);
                        String addNewBatchFlag = product_list.get(position).getAddNewBatchFlag();

                        // ✅ CASE 1: AddNewBatchFlag = "N" (existing strict logic)
                        if (addNewBatchFlag.equals("N")) {

                            if (enteredQty > 0) {
                                if (totalReqQty >= totalPickedQty + enteredQty) {
                                    if (Integer.parseInt(product_list.get(position).getDelQty()) >= enteredQty) {
                                        // Within allowed range
                                        updateQty(enteredQty);
                                    } else {

                                        // Exceeds DelQty limit → reset to DelQty
                                        resetToAllowedValue(product_list.get(position).getDelQty());
                                    }
                                } else {
                                    // Exceeds total allowed qty
                                    int balance = totalReqQty - totalPickedQty;
                                    if (Integer.parseInt(product_list.get(position).getDelQty()) >= balance) {
                                        resetToAllowedValue(String.valueOf(balance));
                                    } else {
                                        resetToAllowedValue(product_list.get(position).getDelQty());
                                    }
                                }
                            } else {
                                resetToAllowedValue("0");
                            }
                        }

                        // ✅ CASE 2: AddNewBatchFlag = "Y" (ignore DelQty)
                        else {
                            if (enteredQty < 0) {
                                enteredQty = 0;
                            }

                            // Optional: enforce only totalReqQty limit
                            if (enteredQty > (totalReqQty - totalPickedQty)) {
                                enteredQty = totalReqQty - totalPickedQty;
                            }

                            updateQty(enteredQty);
                        }
                    }else {
                        double enteredQty = Double.parseDouble(strText);
                        double totalPickedQty = calculatePicQty();
                        String addNewBatchFlag = product_list.get(position).getAddNewBatchFlag();
                        double delQty = Double.parseDouble(product_list.get(position).getDelQty());

                        if (addNewBatchFlag.equals("N")) {

                            if (enteredQty > 0) {

                                if (totalReqQtyDb >= totalPickedQty + enteredQty) {

                                    if (delQty >= enteredQty) {
                                        updateQtyDouble(enteredQty);
                                    } else {
                                        resetToAllowedValue(String.valueOf(delQty));
                                    }

                                } else {
                                    double balance = totalReqQtyDb - totalPickedQty;
                                    resetToAllowedValue(String.valueOf(Math.min(balance, delQty)));
                                }

                            } else {
                                resetToAllowedValue("0");
                            }

                        } else {

                            if (enteredQty < 0) enteredQty = 0;

                            double maxAllowed = totalReqQtyDb - totalPickedQty;
                            if (enteredQty > maxAllowed) {
                                enteredQty = maxAllowed;
                            }

                            updateQtyDouble(enteredQty);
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

        private void updateQty(int newQty) {
            try {
                product_list.get(position).setBatchQty(String.valueOf(newQty));
                etLiQty.removeTextChangedListener(this);
                etLiQty.setText(String.valueOf(newQty));
                etLiQty.addTextChangedListener(this);
                etLiQty.setSelection(String.valueOf(newQty).length());
                RestrictedReturnBatchDataTableAdapter.update_bacth_qty(
                        String.valueOf(newQty),
                        product_list.get(position).getItemId(),
                        product_list.get(position).getBatch_Code(),
                        "Y"
                );
                totListener.updateTotal();
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
            }
        }
        private void updateQtyDouble(double newQty) {
            try {
                product_list.get(position).setBatchQty(String.valueOf(newQty));
                etLiQty.removeTextChangedListener(this);
                etLiQty.setText(String.valueOf(newQty));
                etLiQty.addTextChangedListener(this);
                etLiQty.setSelection(etLiQty.getText().length());

                RestrictedReturnBatchDataTableAdapter.update_bacth_qty(
                        String.valueOf(newQty),
                        product_list.get(position).getItemId(),
                        product_list.get(position).getBatch_Code(),
                        "Y"
                );

                totListener.updateTotalDb();
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
            }
        }
        private void resetToAllowedValue(String allowedValue) {
            try {
                product_list.get(position).setBatchQty(allowedValue);
                etLiQty.removeTextChangedListener(this);
                etLiQty.setText(allowedValue);
                etLiQty.addTextChangedListener(this);
                etLiQty.setSelection(allowedValue.length());
                RestrictedReturnBatchDataTableAdapter.update_bacth_qty(
                        allowedValue,
                        product_list.get(position).getItemId(),
                        product_list.get(position).getBatch_Code(),
                        "Y"
                );
                totListener.updateTotal();
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
            }
        }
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
