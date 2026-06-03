package com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class ArCollectionListManualAdapterNew extends RecyclerView.Adapter<ArCollectionListManualAdapterNew.ViewHolderItem> {

    private Context cContext;
    private ArrayList<ArCollectionArrayList> invoiceList;
    String totalCollectedAmt;
    ManualListner listener;
    Boolean isEditing = false;

    public ArCollectionListManualAdapterNew(Context cContext, ArrayList<ArCollectionArrayList> invoiceList, String totalCollectedAmt) {
        this.cContext = cContext;
        this.invoiceList = invoiceList;
        this.totalCollectedAmt = totalCollectedAmt;
        this.listener = (ManualListner) cContext;
    }

    @Override
    public ArCollectionListManualAdapterNew.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ar_collection_list_adapter_manual_new, parent, false);
        //     return new ArCollectionListManualAdapterNew.ViewHolderItem(view);
        return new ArCollectionListManualAdapterNew.ViewHolderItem(view, new CustomTextWatcher(), cContext);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(ArCollectionListManualAdapterNew.@NonNull ViewHolderItem holder, int position) {
        try {
            ArCollectionArrayList model = invoiceList.get(position);

            holder.tvInvoiceNumber.setText(model.getInvoiceNumber());
            holder.tvInvoiceDate.setText(model.getInvoiceDate());
            holder.tvinvoiceAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getInvoiceAmount())));
            holder.tvBalanceAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getBalanceAmount())));
            holder.etAllocatedAmt.clearFocus();
            holder.etAllocatedAmt.setHint("0.0");
            holder.etAllocatedAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getAllocatedAmount())));
            if (Double.parseDouble(model.getAllocatedAmount()) != 0.0) {
                holder.rlInvoiceList.setBackgroundResource(R.drawable.bg_ar_invoice_card_allocated);
            } else {
                holder.rlInvoiceList.setBackgroundResource(R.drawable.bg_ar_invoice_card);
            }
            holder.tvDueOverDueStatus.setText(model.getDueOverDueStatus());
           if (model.getDueOverDueStatus().equals(cContext.getResources().getString(R.string.Overdue))) {
                holder.tvDueOverDueStatus.setTextColor(Color.parseColor("#B30707"));
                holder.tvDueOverDueStatus.setBackground(ContextCompat.getDrawable(cContext, R.drawable.bg_overdue_pill));
                holder.viewStatusIndicator.setBackground(ContextCompat.getDrawable(cContext, R.drawable.bg_overdue_pill));

            } else {
                holder.tvDueOverDueStatus.setTextColor(Color.parseColor("#BE7521"));
                holder.tvDueOverDueStatus.setBackground(ContextCompat.getDrawable(cContext, R.drawable.bg_due_pill));
                holder.viewStatusIndicator.setBackground(ContextCompat.getDrawable(cContext, R.drawable.bg_due_pill));

            }

//        holder.etAllocatedAmt.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL |  InputType.TYPE_NUMBER_FLAG_SIGNED);
//        holder.etAllocatedAmt.setFilters(new InputFilter[] {
//                new InputFilter() {
//                    @Override
//                    public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
//                        String input = dest.subSequence(0, dstart) + source.toString() + dest.subSequence(dend, dest.length());
//                        if (!isValidDecimal(input)) {
//                            return "";
//                        }
//                        return null;
//                    }
//                }
//        });

            holder.rlItem.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.Allocate(model.getIndex());

                }
            });

            holder.etAllocatedAmt.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.etAllocatedAmt.getText().clear();
                    //   holder.etAllocatedAmt.setSelection(holder.etAllocatedAmt.getText().length());

                }
            });
            holder.etAllocatedAmt.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
//
                        if (holder.etAllocatedAmt.getText().toString().equals("0")) {
                            // holder.etAllocatedAmt.getText().clear();

                        } else {
                            holder.etAllocatedAmt.setSelection(holder.etAllocatedAmt.getText().length());
                        }
                        holder.textWatcher.updatePosition(position, totalCollectedAmt, model.getIndex(), model.getBalanceAmount(), holder.etAllocatedAmt, holder.rlInvoiceList);
                        holder.etAllocatedAmt.addTextChangedListener(holder.textWatcher);
                        isEditing = true;
                    } else {
                        holder.etAllocatedAmt.removeTextChangedListener(holder.textWatcher);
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


    private boolean isValidDecimal(String input) {
        // Regular expression to match a valid decimal number
        String decimalPattern = "^(\\d*\\.?\\d*)$";
        String decimalPattern1 = "^-?(\\d*\\.?\\d+)?$";
        String decimalPattern3 ="" ;

        if (input.matches(decimalPattern)){
            //  String decimalPattern = "^[-+]?\\d*\\.?\\d+$";
            decimalPattern3=(decimalPattern);
        }
        else if(input.matches(decimalPattern1)){
            decimalPattern3=(decimalPattern1);
        }
        return input.matches(decimalPattern3);
    }

    @Override
    public int getItemCount() {
        return invoiceList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvInvoiceNumber, tvInvoiceDate, tvinvoiceAmt, tvBalanceAmt, tvAllocatedAmt, tvDueOverDueStatus;
        LinearLayout rlInvoiceList;
        RelativeLayout rlItem;
        EditText etAllocatedAmt;

        CustomTextWatcher textWatcher;
        View viewStatusIndicator;

        public ViewHolderItem(@NonNull View itemView, CustomTextWatcher watcher, Context context) {
            super(itemView);

            tvInvoiceNumber = itemView.findViewById(R.id.tv_invno_ar_collection_list_adapter);
            tvInvoiceDate = itemView.findViewById(R.id.tv_date_ar_collection_list_adapter);
            tvinvoiceAmt = itemView.findViewById(R.id.tv_inv_amount_ar_collection_list_adapter);
            tvBalanceAmt = itemView.findViewById(R.id.tv_balamount_ar_collection_list_adapter);
            etAllocatedAmt = itemView.findViewById(R.id.et_alctamount_ar_collection_list_adapter);
            rlInvoiceList = itemView.findViewById(R.id.rl_ar_collection_list_adapter);
            tvDueOverDueStatus = itemView.findViewById(R.id.tv_due_overdue_status_ar_collection_list_adapter);
            rlItem = itemView.findViewById(R.id.rlItem);
            viewStatusIndicator = itemView.findViewById(R.id.v_status_indicator);
            this.textWatcher = watcher;
        }
    }

    public void updateList(ArrayList<ArCollectionArrayList> list) {
        invoiceList = list;
        notifyDataSetChanged();

    }

    public class CustomTextWatcher implements TextWatcher {

        private int position,cursorPosition;
        private int listPosition;
        long delay = 1000;
        private String tvFlag;
        long last_text_edit_time = 0;
        String strText = "";
        Handler handler = new Handler();
        private String tvTotal;
        private EditText etPieceQty;
        private LinearLayout rlInvoiceList;


        public void updatePosition(int position, String tvFlag, int listPosition, String tvTotal, EditText etPieceQty, LinearLayout rlInvoiceList) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.tvTotal = tvTotal;
            this.etPieceQty = etPieceQty;
            this.rlInvoiceList = rlInvoiceList;

        }

        @Override
        public void afterTextChanged(Editable s) {

            try{
                if (isEditing) {
                    strText = s.toString().trim();
                    //  String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",  s.toString().trim());
                    if (s.equals(".") ||s.equals("-")){

                    }else {

                        if (strText.equals("")) {
                            invoiceList.get(position).setAllocatedAmount("0");
                            invoiceList.get(position).setAllocated("N");
                            if (Double.parseDouble(invoiceList.get(position).getAllocatedAmount())!=0.0){
                                rlInvoiceList.setBackgroundResource(R.drawable.bg_ar_invoice_card_allocated);
                            }else{
                                rlInvoiceList.setBackgroundResource(R.drawable.bg_ar_invoice_card);
                            }
                            listener.PlusPressed();
                            //    etPieceQty.setText("0");
                        } else {
                            if (strText.equals(".")){
                                strText="0";
                            }
                            if (Double.parseDouble(strText) >= 0.00) {
                                // invoiceList.get(position).setAllocatedAmount((strText));
                                if (Double.parseDouble(tvFlag) >= Double.parseDouble(strText)) {

                                    if (Double.parseDouble(invoiceList.get(position).getBalanceAmount()) >= Double.parseDouble(strText)) {
                                        //      etPieceQty.setText(s.toString());
                                        invoiceList.get(position).setAllocatedAmount((strText));
                                        if(Double.parseDouble(strText)==0)
                                            invoiceList.get(position).setAllocated("N");
                                        else
                                            invoiceList.get(position).setAllocated("Y");
                                        if (Double.parseDouble(invoiceList.get(position).getAllocatedAmount())!=0.0){
                                            rlInvoiceList.setBackgroundResource(R.drawable.bg_ar_invoice_card_allocated);
                                        }else{
                                            rlInvoiceList.setBackgroundResource(R.drawable.bg_ar_invoice_card);
                                        }
                                        //     etPieceQty.setText(strText);
//                                int pos = etPieceQty.getText().length();
//                                etPieceQty.setSelection(pos);
                                        listener.PlusPressed();


                                    } else {
                                        invoiceList.get(position).setAllocatedAmount(invoiceList.get(position).getBalanceAmount());
                                        invoiceList.get(position).setAllocated("Y");
                                        etPieceQty.setText(invoiceList.get(position).getBalanceAmount());
                                        notifyItemChanged(position);
                                        listener.PlusPressed();
                                        if (Double.parseDouble(invoiceList.get(position).getAllocatedAmount())!=0.0){
                                            rlInvoiceList.setBackgroundResource(R.drawable.bg_ar_invoice_card_allocated);
                                        }else{
                                            rlInvoiceList.setBackgroundResource(R.drawable.bg_ar_invoice_card);
                                        }
                                    }
                                } else {
                                    invoiceList.get(position).setAllocatedAmount("0");
                                    invoiceList.get(position).setAllocated("N");
                                    etPieceQty.setText("0.0");

                                    if (Double.parseDouble(invoiceList.get(position).getAllocatedAmount())!=0.0){
                                        rlInvoiceList.setBackgroundResource(R.drawable.bg_ar_invoice_card_allocated);
                                    }else{
                                        rlInvoiceList.setBackgroundResource(R.drawable.bg_ar_invoice_card);
                                    }

                                    notifyItemChanged(position);
                                    //etPieceQty.setText("0");
//                            int pos = etPieceQty.getText().length();
//                            etPieceQty.setSelection(pos);

                                    listener.PlusPressed();
                                    //  etPieceQty.setText(s.toString());
                                }
                            } else {
                                if (Double.parseDouble(invoiceList.get(position).getBalanceAmount())<0){
                                    if (Double.parseDouble(invoiceList.get(position).getBalanceAmount())<=Double.parseDouble(strText)) {
                                        invoiceList.get(position).setAllocatedAmount(strText);
                                        invoiceList.get(position).setAllocated("N");
                                    }
                                    else{
                                        invoiceList.get(position).setAllocatedAmount(invoiceList.get(position).getBalanceAmount());
                                        etPieceQty.setText(invoiceList.get(position).getBalanceAmount());
                                    }
                                }
                                else{
                                    invoiceList.get(position).setAllocatedAmount("0");
                                    invoiceList.get(position).setAllocated("N");}
                                if (Double.parseDouble(invoiceList.get(position).getAllocatedAmount())!=0.0){
                                    rlInvoiceList.setBackgroundResource(R.drawable.bg_ar_invoice_card_allocated);
                                }else{
                                    rlInvoiceList.setBackgroundResource(R.drawable.bg_ar_invoice_card);
                                }
                                listener.PlusPressed();
                                //etPieceQty.setText("0");
                            }
                        }
                    }
                    //  Log.d("MyAdapter", "Allocated Amount: " + invoiceList.get(position).getAllocatedAmount());

                    // Update the EditText with the allocated amount from invoiceList

//
//                // Restore the cursor position
//                etPieceQty.setSelection(Math.min(cursorPosition, s.length()));
                    //     etPieceQty.setText( invoiceList.get(position).getAllocatedAmount());
                }}
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
            }
        }


        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            //cursorPosition = start; // Save the cursor position before the text is changed


            //Log.d("piece", etPieceQty.toString());
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
//            handler.removeCallbacks(input_finish_checker);
//            handler.removeCallbacks(null);
            // Log.d("piece", etPieceQty.toString());
        }

        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                    isEditing = false;
                }
            }
        };

    }


    private void showAlertDialog (String title, String description, String postiveBtn, String negtiveBtn, String tag){

        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) cContext)
                .isCancelable(false)
                .show();
    }
}
