
package com.product.sfa.fieldservice.servicejob.itemparts;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class ServiceJobItemPartAdapter extends RecyclerView.Adapter<ServiceJobItemPartAdapter.ViewHolderCustomer> implements  CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<SalesDetailDataModel> itemList;
    Boolean isEditing = false,isDiscEditing = false;
    SalesListener listener;
    String isPage = "";

    public ServiceJobItemPartAdapter(Context cContext, ArrayList<SalesDetailDataModel> itemList,String isPage){
        this.cContext=cContext;
        this.itemList =itemList;
        this.isPage =isPage;
        this.listener = (SalesListener) cContext;
    }

    @Override
    public ServiceJobItemPartAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_service_job_item_part, parent, false);
        return new ServiceJobItemPartAdapter.ViewHolderCustomer(view, new CustomTextWatcher(), cContext);

    }
    @Override
    public void onBindViewHolder(@NonNull ServiceJobItemPartAdapter.ViewHolderCustomer holder, int position) {
        final SalesDetailDataModel model= itemList.get(position);

        holder.tv_item_name.setText(model.getItm_code());
        holder.tv_item_id.setText(model.getItm_name());
        holder.tvItemUom.setText(model.getHuomname());
        holder.tvVatPercent.setText(model.getVatPercent()+"%");
        holder.tvApprovalRemark.setText(model.getApprovalRemark());
        if(model.getApprovalStatus().equals("A")){
            holder.tvApprovalStatus.setText("Approved");
            holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));
        }
        else if(model.getApprovalStatus().equals("R")){
            holder.tvApprovalStatus.setText("Rejected");
            holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
        }
        else if(model.getApprovalStatus().equals("0")){
            holder.tvApprovalStatus.setText("");
            holder.tvApprovalRemark.setText("");
        }
        if(model.getCaseQty().equals("0")){
            holder.etQty.setText("");
        }
        else {
            holder.etQty.setText(model.getCaseQty());
        }
        if(model.getIsChargable().equals("N")){
            holder.ivChargable.setImageResource(R.drawable.unchecked);
        }
        else {
            holder.ivChargable.setImageResource(R.drawable.checked);
        }
        if(model.getDiscAmt().equals("0.00")){
            holder.etDiscPrice.setText("");
        }
        else {
            holder.etDiscPrice.setText(model.getDiscAmt());
        }
        holder.tvPrice.setText(model.getCasePrice());
     //   if(isPage.equals("Approval")){
        if(model.getApprovalStatus().equals("A") || model.getApprovalStatus().equals("0")){
            if(isPage.equals("normal")){
                holder.rlPlus.setEnabled(true);
                holder.rlMinus.setEnabled(true);
                holder.etQty.setEnabled(true);
                holder.etDiscPrice.setEnabled(true);
                holder.rlPlus.setAlpha(1.0f);
                holder.rlMinus.setAlpha(1.0f);
                //holder.ivChargable.setAlpha(1.0f);
                holder.ivChargable.setEnabled(true);
            }
            else {
                holder.rlPlus.setEnabled(false);
                holder.rlMinus.setEnabled(false);
                holder.etQty.setEnabled(false);
                holder.etDiscPrice.setEnabled(false);
                holder.rlPlus.setAlpha(0.5f);
                holder.rlMinus.setAlpha(0.5f);
                // holder.ivChargable.setAlpha(0.5f);
                holder.ivChargable.setEnabled(false);
            }
        }
        else {
            holder.rlPlus.setEnabled(true);
            holder.rlMinus.setEnabled(true);
            holder.etQty.setEnabled(true);
            holder.etDiscPrice.setEnabled(true);
            holder.rlPlus.setAlpha(1.0f);
            holder.rlMinus.setAlpha(1.0f);
            //holder.ivChargable.setAlpha(1.0f);
            holder.ivChargable.setEnabled(true);
        }
        holder.rlPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {
                    holder.ivPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etQty.clearFocus();
                    if (holder.etQty.getText().length() > 0){
                        int val = Integer.parseInt(holder.etQty.getText().toString());
                        if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(model.getHigherUpc())) <= Integer.parseInt(model.getTotalpcs()))) {
                            val = val + 1;
                            holder.etQty.setText(String.valueOf(val));
                            model.setCaseQty(String.valueOf(val));
                            isEditing = false;
                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                        }

                    }else{
                        holder.etQty.setText(String.valueOf(1));

                        int newVal = Integer.parseInt(holder.etQty.getText().toString());
                        if (((Integer.parseInt(String.valueOf(newVal + 1)) * Integer.parseInt(model.getHigherUpc())) <= Integer.parseInt(model.getTotalpcs()))) {
                            model.setCaseQty("1");
                        } else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                            holder.etQty.setText("");
                            model.setCaseQty("0");
                        }

                    }
                    if(model.getIsChargable().equals("Y")) {
                        Double total = Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice());
                        Double disctotal = Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getDiscPrice());
                        model.setLineTotal(String.valueOf(total));
                        model.setDiscTotal(String.valueOf(disctotal));
                        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        holder.tvDiscLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disctotal));
                    }
                    else {
                        model.setLineTotal(String.valueOf(0.00));
                        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                        holder.tvDiscLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",0.00));
                    }
                    listener.PlusPressed(position);

                }
            }
        });

        holder.rlMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {
                    holder.ivMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etQty.clearFocus();
                    if (holder.etQty.getText().length() > 0) {
                        int val = Integer.parseInt(holder.etQty.getText().toString());
                        if (val > 0) {
                            val = val - 1;
                            holder.etQty.setText(String.valueOf(val));
                            model.setCaseQty(String.valueOf(val));
                            isEditing = false;
                        }

                    }
                    else {
                        holder.etQty.setText("");
                        model.setCaseQty("0");
                    }
                    if(model.getIsChargable().equals("Y")) {
                        Double total = Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice());
                        Double disctotal = Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getDiscPrice());
                        model.setLineTotal(String.valueOf(total));
                        model.setDiscTotal(String.valueOf(disctotal));
                        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        holder.tvDiscLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disctotal));
                    }
                    else {
                        model.setLineTotal(String.valueOf(0.00));
                        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                        holder.tvDiscLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",0.00));
                    }



                    listener.PlusPressed(position);
                }
            }
        });
//        holder.ivChargable.setOnClickListener(v -> {
//            if(model.getIsChargable().equals("N")) {
//                holder.ivChargable.setImageResource(R.drawable.checked);
//                model.setIsChargable("Y");
//                holder.rlPriceDetails.setAlpha(1.0f);
//                Double total = Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice());
//                Double disctotal = Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getDiscPrice());
//                model.setLineTotal(String.valueOf(total));
//                holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
//                holder.tvDiscLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disctotal));
//                listener.PlusPressed(position);
//            }
//            else{
//                holder.ivChargable.setImageResource(R.drawable.unchecked);
//                model.setIsChargable("N");
//                holder.rlPriceDetails.setAlpha(0.5f);
//                model.setLineTotal(String.valueOf(0.00));
//                holder.etDiscPrice.setText("");
//                model.setDiscAmt("0.00");
//                holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
//                holder.tvDiscLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
//                listener.PlusPressed(position);
//            }
//            //notifyItemChanged(position);
//        });
        if(model.getIsChargable().equals("Y")){
            holder.rlPriceSection.setVisibility(View.VISIBLE);
            holder.rlNoChargable.setVisibility(View.GONE);
            holder.rlPriceDetails.setAlpha(1.0f);
            Double total = Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice());
            Double disctotal = Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getDiscPrice());
            model.setLineTotal(String.valueOf(total));
            model.setDiscTotal(String.valueOf(disctotal));
            holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
            holder.tvDiscLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disctotal));
            listener.PlusPressed(position);
        }
        else {
            holder.rlPriceDetails.setAlpha(1.0f);
            holder.rlPriceSection.setVisibility(View.GONE);
            holder.rlNoChargable.setVisibility(View.VISIBLE);
            holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.00));
            holder.tvDiscLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
            listener.PlusPressed(position);
        }

        //holder.tvDiscLineTotal.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", disctotal));
        if (!holder.etQty.isFocused()) {

            holder.etQty.removeTextChangedListener(holder.textWatcher);
        }
        holder.etQty.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                holder.etQty.getText().clear();
            }
        });
        if (!holder.etDiscPrice.isFocused()) {

            holder.etDiscPrice.removeTextChangedListener(holder.textWatcher);
        }
        holder.etDiscPrice.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                holder.etDiscPrice.getText().clear();
                isEditing = true;

            }
        });

        holder.etQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (b) {

//                    holder.etCaseQty.getText().clear();
                    holder.textWatcher.updatePosition(position, "case", model.getIndex(), holder.tvLineTotal,holder.tvDiscLineTotal,holder.etQty);
                    holder.etQty.addTextChangedListener(holder.textWatcher);
                    isEditing = true;
                } else {

                    holder.etQty.removeTextChangedListener(holder.textWatcher);
                    isEditing = false;
                }

            }
        });
        holder.etDiscPrice.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (b) {

//                    holder.etCaseQty.getText().clear();
                    holder.textWatcher.updatePosition(position, "disc", model.getIndex(), holder.tvLineTotal,holder.tvDiscLineTotal, holder.etDiscPrice);
                    holder.etDiscPrice.addTextChangedListener(holder.textWatcher);
                    isEditing = true;
                } else {

                    holder.etDiscPrice.removeTextChangedListener(holder.textWatcher);
                    isEditing = false;
                }

            }
        });
        int orderedQty = 0;
        try {
            orderedQty = (Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty()));
        } catch (Exception ex) {
        }
        model.setOdd_TotalQty(String.valueOf(orderedQty));

    }


    @Override
    public int getItemCount() {
        return itemList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tv_item_name, tv_item_id,tvPrice,tvDiscPrice,tvLineTotal,tvDiscLineTotal,
                tvItemUom,tvVatPercent,tvVatAmt,tvApprovalStatus,tvApprovalRemark;
        RelativeLayout rlPlus,rlMinus,rlPriceDetails,rlPriceSection,rlNoChargable;
        ImageView ivPlus,ivMinus,ivChargable;
        EditText etQty,etDiscPrice;
        public CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView,CustomTextWatcher watcher, Context context) {
            super(itemView);
            tv_item_name = itemView.findViewById(R.id.tv_item_code_invoice_summary_adapter);
            tv_item_id = itemView.findViewById(R.id.tv_item_name_invoice_summary_adapter);
            tvPrice = itemView.findViewById(R.id.tv_price_amt_details_adapter);
            etDiscPrice = itemView.findViewById(R.id.tv_disc_amt_details_adapter);
            tvLineTotal = itemView.findViewById(R.id.tv_line_amt_details_adapter);
            tvDiscLineTotal = itemView.findViewById(R.id.tv_line_total_amt_details_adapter);
            rlPlus = itemView.findViewById(R.id.rl_adj_plus_qlty_detail_fragment);
            rlMinus = itemView.findViewById(R.id.rl_adj_minus_qlty_detail_fragment);
            ivPlus = itemView.findViewById(R.id.iv_plus_qlty_load_in_fragment);
            ivMinus = itemView.findViewById(R.id.iv_minus_qlty_load_in_fragment);
            etQty = itemView.findViewById(R.id.et_minus_qlty_load_in_fragment);
            tvItemUom= itemView.findViewById(R.id.tv_pc_details_adapter);
            ivChargable= itemView.findViewById(R.id.iv_chargable);
            tvVatPercent= itemView.findViewById(R.id.tv_vat_percent_value_details_adapter);
            rlPriceDetails= itemView.findViewById(R.id.rl_uom_load_in_details_adapter);
            rlPriceSection= itemView.findViewById(R.id.ll_higher_load_out_good_stk_adapter);
            rlNoChargable= itemView.findViewById(R.id.rl_no_chargable__adapter);
           tvApprovalStatus = itemView.findViewById(R.id.tv_approval_status_adapter);
           tvApprovalRemark = itemView.findViewById(R.id.tv_approval_remark_adapter);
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

    public void updateList(ArrayList<SalesDetailDataModel> list) {
        itemList = list;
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
        private TextView tvTotal,tvTotalEnteredQtypcs,tvDiscTotal;
        private EditText etPieceQty,etCaseQty;


        public void updatePosition(int position,String tvFlag, int listPosition,TextView tvTotal,TextView tvDiscTotal,EditText etCaseQty) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.tvTotal = tvTotal;
            this.tvTotal = tvTotal;
            this.tvDiscTotal = tvDiscTotal;
            this.etCaseQty = etCaseQty;


        }

        @Override
        public void afterTextChanged(Editable s) {
            if(isEditing) {
                strText = s.toString().trim();
                if (!strText.equals("")) {
                    if (tvFlag.equals("case")) {
                        itemList.get(position).setCaseQty(strText);
                        if (itemList.get(position).getCaseQty().equals("")) {
                            itemList.get(position).setCaseQty("0");
                            listener.PlusPressed(position);
                        } else if (((Integer.parseInt(String.valueOf(itemList.get(position).getCaseQty())) * Integer.parseInt(itemList.get(position).getHigherUpc())) <= Integer.parseInt(itemList.get(position).getTotalpcs()))) {
                            listener.PlusPressed(position);
                        } else if (((Integer.parseInt(String.valueOf(itemList.get(position).getCaseQty())) * Integer.parseInt(itemList.get(position).getHigherUpc())) > Integer.parseInt(itemList.get(position).getTotalpcs()))) {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                            itemList.get(position).setCaseQty("0");
                            etCaseQty.setText("");
                            etCaseQty.setSelection(etCaseQty.getText().length());
                            listener.PlusPressed(position);
                        } else {
                            listener.PlusPressed(position);
                        }
                    } else {
                        if (Double.parseDouble(String.valueOf(itemList.get(position).getCasePrice())) >=Double.parseDouble(strText)) {
                            Double discPrice = Double.parseDouble(itemList.get(position).getCasePrice()) - Double.parseDouble(strText);
                            itemList.get(position).setDiscPrice(String.valueOf(discPrice));
                            itemList.get(position).setDiscAmt(strText);
                            Double total = (Double.parseDouble(itemList.get(position).getCaseQty()) * discPrice);
                            itemList.get(position).setDiscTotal(String.valueOf(total));
                            tvDiscTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                            listener.PlusPressed(position);
                        }
                        else{
                           // Double price = Double.parseDouble(itemList.get(position).getCasePrice()) - Double.parseDouble(strText);
                            itemList.get(position).setDiscPrice(itemList.get(position).getCasePrice());
                            itemList.get(position).setDiscAmt("0.00");
                            Double total = (Double.parseDouble(itemList.get(position).getCaseQty()) * Double.parseDouble(itemList.get(position).getCasePrice()));
                            itemList.get(position).setDiscTotal(String.valueOf(total));
                            tvDiscTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                            listener.PlusPressed(position);
                            notifyItemChanged(position);

                        }
                    }

                }
                else {
                    if (tvFlag.equals("disc")) {
                        itemList.get(position).setDiscPrice(itemList.get(position).getCasePrice());
                        itemList.get(position).setDiscAmt("0.00");
                        Double total = (Double.parseDouble(itemList.get(position).getCaseQty()) * Double.parseDouble(itemList.get(position).getCasePrice()));
                        itemList.get(position).setDiscTotal(String.valueOf(total));
                        tvDiscTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        listener.PlusPressed(position);
                    }
                    else {
                        itemList.get(position).setLineTotal(String.valueOf(0.00));
                        itemList.get(position).setCaseQty("0");
                        tvDiscTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                    }
                }
            }
//
            if(itemList.get(position).getIsChargable().equals("Y")) {
                Double total = (Double.parseDouble(itemList.get(position).getCaseQty()) * Double.parseDouble(itemList.get(position).getDiscPrice()));
                itemList.get(position).setLineTotal(String.valueOf(total));
                tvDiscTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
            }
            else {
                itemList.get(position).setLineTotal(String.valueOf(0.00));
                tvDiscTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
            }
            int orderedQty=0;
            try {
                orderedQty = (Integer.parseInt(itemList.get(position).getHigherUpc()) * Integer.parseInt(itemList.get(position).getCaseQty()));
            }
            catch (Exception ex)
            {

            }
            itemList.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
        }
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            //Log.d("piece",etPieceQty.toString());
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
//            handler.removeCallbacks(input_finish_checker);
//            handler.removeCallbacks(null)Log.d("piece",etPieceQty.toString());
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
