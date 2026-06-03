package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;


import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class DeliveryDetailAdapter extends RecyclerView.Adapter<DeliveryDetailAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<DeliveryDetailNewDataModel> item_list;
    DeliveryDetailsListener listener;
    DeliveryItemsDetailsAdapter listenernew;
    Boolean isTextEdit = false;
    Boolean runOneTime = false;
    String isPage,reasonId;

    public DeliveryDetailAdapter(Context cContext, ArrayList<DeliveryDetailNewDataModel> item_list, String isPage,String reasonId) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.isPage = isPage;
        this.reasonId = reasonId;
        //listener = (DeliveryDetailsListener) cContext;
        listenernew= (DeliveryItemsDetailsAdapter) cContext;
        ItemsUOMTableAdapter.init(cContext);
        PartialDeliveryApprovalHeaderTableAdapter.init(cContext);
        ApprovalStatusTableAdapter.init(cContext);

    }

    public DeliveryDetailAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_delivery_detail_adapter, parent, false);
        return new DeliveryDetailAdapter.ViewHolderItem(view, new CustomTextWatcher(),cContext);
    }


    public void onBindViewHolder(DeliveryDetailAdapter.@NonNull ViewHolderItem holder, int position) {

        final DeliveryDetailNewDataModel model = item_list.get(position);
        holder.tvItmCode.setText(model.getItemCode());
        holder.tvItemName.setText(model.getItm_name());
        holder.tvType.setText(model.getTrans_type());

//
        boolean isLiHQtyZero = isZero(model.getLiHQty());
        boolean isLiLQtyZero = isZero(model.getLiLQty());

        if (!isLiHQtyZero) {
            holder.tvLiHUom.setText(model.getLiHUomName());

            holder.tvAdjHUom.setText(model.getAdjHUomName());

            holder.tvFinalHUom.setText(model.getFinHUomName());

            if(model.getWeighing_item().equals("Y")){
                //holder.tvLiHQty.setText(model.getLiHQty());
                holder.tvLiHQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getLiHQty())));

               // holder.tvAdjHQty.setText(model.getAdjHQty());
                holder.tvAdjHQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getAdjHQty())));

               // holder.tvFinalHQty.setText(model.getFinHQty());
                holder.tvFinalHQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getFinHQty())));

            }
            else {
                holder.tvLiHQty.setText(model.getLiHQty());
                holder.tvAdjHQty.setText(model.getAdjHQty());
                holder.tvFinalHQty.setText(model.getFinHQty());
            }

            holder.tvLiHQty.setVisibility(View.VISIBLE);
            holder.tvLiHUom.setVisibility(View.VISIBLE);
            holder.tvAdjHQty.setVisibility(View.VISIBLE);
            holder.tvAdjHUom.setVisibility(View.VISIBLE);
            holder.tvFinalHQty.setVisibility(View.VISIBLE);
            holder.tvFinalHUom.setVisibility(View.VISIBLE);
        } else {
            holder.tvLiHQty.setText(model.getLiLQty());
            holder.tvLiHUom.setText(model.getLiLUomName());
            holder.tvAdjHUom.setText(model.getAdjLUomName());
            holder.tvAdjHQty.setText(model.getAdjLQty());
            holder.tvFinalHUom.setText(model.getFinLUomName());
            holder.tvFinalHQty.setText(model.getFinLQty());

            holder.tvLiHQty.setVisibility(View.VISIBLE);
            holder.tvLiHUom.setVisibility(View.VISIBLE);
            holder.tvAdjHQty.setVisibility(View.VISIBLE);
            holder.tvAdjHUom.setVisibility(View.VISIBLE);
            holder.tvFinalHQty.setVisibility(View.VISIBLE);
            holder.tvFinalHUom.setVisibility(View.VISIBLE);
        }

        if (!isLiLQtyZero) {
            if(!isLiHQtyZero) {
                holder.tvLiLQty.setText(model.getLiLQty());
                holder.tvLiLUom.setText(model.getLiLUomName());
                holder.tvAdjLUom.setText(model.getAdjLUomName());
                holder.tvAdjLQty.setText(model.getAdjLQty());
                holder.tvFinalLUom.setText(model.getFinLUomName());
                holder.tvFinalLQty.setText(model.getFinLQty());

                holder.tvLiLQty.setVisibility(View.VISIBLE);
                holder.tvLiLUom.setVisibility(View.VISIBLE);
                holder.tvAdjLQty.setVisibility(View.VISIBLE);
                holder.tvAdjLUom.setVisibility(View.VISIBLE);
                holder.tvFinalLQty.setVisibility(View.VISIBLE);
                holder.tvFinalLUom.setVisibility(View.VISIBLE);
                holder.tvLowerPrice.setVisibility(View.VISIBLE);
            }
        } else {
            holder.tvLiLQty.setVisibility(View.GONE);
            holder.tvLiLUom.setVisibility(View.GONE);
            holder.tvAdjLQty.setVisibility(View.GONE);
            holder.tvAdjLUom.setVisibility(View.GONE);
            holder.tvFinalLQty.setVisibility(View.GONE);
            holder.tvFinalLUom.setVisibility(View.GONE);
            holder.tvLowerPrice.setVisibility(View.GONE);
        }

        if(model.getSpec().equals("Y")){
            holder.tvSpec.setText(R.string.batch);
            holder.tvSpec.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
            holder.tvSpec.setVisibility(View.VISIBLE);
        }
        else if(model.getSpec().equals("S")) {
            holder.tvSpec.setText(R.string.Serial);
            holder.tvSpec.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
            holder.tvSpec.setVisibility(View.VISIBLE);
        }
        else {
            holder.tvSpec.setText("None");
            holder.tvSpec.setVisibility(View.GONE);
        }
        if(model.getPriceUpdateFlag().equals("1") && !model.getTrans_type().equals("FG")){
            holder.tvPriceUpdate.setVisibility(View.VISIBLE);
        }
        else {
            holder.tvPriceUpdate.setVisibility(View.GONE);
        }
        holder.rlParent.setOnClickListener(v -> {
            listenernew.OpenBatchDetail(position,model.getIndex());
        });
        boolean hasHighQty = !isLiHQtyZero;
        boolean hasLowQty  = !isLiLQtyZero;

        if (!hasHighQty && hasLowQty) {
            holder.tv_price.setVisibility(View.GONE);
            holder.tvLowerPrice.setVisibility(View.VISIBLE);

            if (model.getPriceUpdateLFlag().equals("1")) {
                holder.tvLowerPrice.setTextColor(Color.parseColor("#A12727"));
                holder.tvLowerPrice.setText(
                        cContext.getResources().getString(R.string.L_price) +
                                " : AED " +
                                String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",
                                        Double.parseDouble(model.getFinLUomPrice()))
                );
            } else {
                holder.tvLowerPrice.setTextColor(Color.parseColor("#FF000000"));
                holder.tvLowerPrice.setText(
                        cContext.getResources().getString(R.string.L_price) +
                                " : AED " +
                                String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",
                                        Double.parseDouble(model.getPieceprice()))
                );
            }
        }
        else if (hasHighQty && !hasLowQty) {

            holder.tvLowerPrice.setVisibility(View.GONE);
            holder.tv_price.setVisibility(View.VISIBLE);

            if (model.getPriceUpdateHFlag().equals("1")) {
                holder.tv_price.setTextColor(Color.parseColor("#A12727"));
                holder.tv_price.setText(
                        cContext.getResources().getString(R.string.H_price) +
                                " : AED " +
                                String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",
                                        Double.parseDouble(model.getFinHUomPrice()))
                );
            } else {
                holder.tv_price.setTextColor(Color.parseColor("#FF000000"));
                holder.tv_price.setText(
                        cContext.getResources().getString(R.string.H_price) +
                                " : AED " +
                                String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",
                                        Double.parseDouble(model.getCaseprice()))
                );
            }
        }
        else if (hasHighQty && hasLowQty) {

            holder.tv_price.setVisibility(View.VISIBLE);
            holder.tvLowerPrice.setVisibility(View.VISIBLE);

            // High price
            if (model.getPriceUpdateHFlag().equals("1")) {
                holder.tv_price.setTextColor(Color.parseColor("#A12727"));
                holder.tv_price.setText(
                        cContext.getResources().getString(R.string.H_price) +
                                " : AED " +
                                String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",
                                        Double.parseDouble(model.getFinHUomPrice()))
                );
            } else {
                holder.tv_price.setTextColor(Color.parseColor("#FF000000"));
                holder.tv_price.setText(
                        cContext.getResources().getString(R.string.H_price) +
                                " : AED " +
                                String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",
                                        Double.parseDouble(model.getCaseprice()))
                );
            }

            if (model.getPriceUpdateLFlag().equals("1")) {
                holder.tvLowerPrice.setTextColor(Color.parseColor("#A12727"));
                holder.tvLowerPrice.setText(
                        cContext.getResources().getString(R.string.L_price) +
                                " : AED " +
                                String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",
                                        Double.parseDouble(model.getFinLUomPrice()))
                );
            } else {
                holder.tvLowerPrice.setTextColor(Color.parseColor("#FF000000"));
                holder.tvLowerPrice.setText(
                        cContext.getResources().getString(R.string.L_price) +
                                " : AED " +
                                String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",
                                        Double.parseDouble(model.getPieceprice()))
                );
            }
        }
        else {
            holder.tv_price.setVisibility(View.GONE);
            holder.tvLowerPrice.setVisibility(View.GONE);
        }

//        if(model.getPriceUpdateHFlag().equals("1")){
//            holder.tv_price.setTextColor(Color.parseColor("#A12727"));
//            holder.tv_price.setText(cContext.getResources().getString(R.string.H_price) + ":"+" AED " +" " +String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getFinHUomPrice())));
//
//        }
//        else {
//            holder.tv_price.setText(cContext.getResources().getString(R.string.H_price )+ ": "+"  : AED " +" " +String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getCaseprice())));
//            holder.tv_price.setTextColor(Color.parseColor("#FF000000"));
//
//        }
//        if(model.getPriceUpdateLFlag().equals("1")){
//            holder.tvLowerPrice.setTextColor(Color.parseColor("#A12727"));
//            holder.tvLowerPrice.setText(cContext.getResources().getString(R.string.L_price) + " : AED " +" " +String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getFinLUomPrice())));
//
//        }
//        else {
//            holder.tvLowerPrice.setTextColor(Color.parseColor("#FF000000"));
//            holder.tvLowerPrice.setText(cContext.getResources().getString(R.string.L_price) + " : AED " +" " +String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getPieceprice())));
//
//        }
        holder.tvDeliveryHold.setVisibility(View.GONE);



        holder.Huom_id_name.setText(model.getFinHUomName());
        //holder.Huom_id_price.setText(cContext.getResources().getString(R.string.Pricee) + " " +model.getFinHUomPrice());
        holder.Huom_id_price.setText(cContext.getResources().getString(R.string.Pricee) + " " +String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getFinHUomPrice())));
        holder.Luom_id_name.setText(model.getFinLUomName());
        holder.Luom_id_price.setText(cContext.getResources().getString(R.string.Pricee) + " " +model.getFinLUomPrice());
        holder.Luom_id_price.setText(cContext.getResources().getString(R.string.Pricee) + " " +String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getFinLUomPrice())));

        double lineTotal;
            if ((Double.parseDouble(model.getAdjHQty())) > 0 || (Double.parseDouble(model.getAdjLQty())) > 0) {
                holder.rlParent.setBackgroundColor(Color.parseColor("#ead0d0"));
            } else {
                holder.rlParent.setBackgroundColor(Color.parseColor("#ffffff"));
            }
            lineTotal = (Double.parseDouble(model.getFinHQty()) *
                    Double.parseDouble(model.getFinHUomPrice()) + Double.parseDouble(model.getFinLQty()) *
                    Double.parseDouble(model.getFinLUomPrice()));
        item_list.get(position).setLineTotal(String.valueOf(lineTotal));
        holder.tvTotalAmount.setText("AED " + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", lineTotal) + " ");
        double discmat1=lineTotal*Double.parseDouble(model.getDisc_percentage())/100.0;
      //  double discmat1=lineTotal*Double.parseDouble(model.getDisc_percentage());
        item_list.get(position).setDisc_amt(StartEndDayProcessSharedPref.getCurrency()+ " "+ String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",discmat1));
        holder.tv_discount.setText(StartEndDayProcessSharedPref.getCurrency()+ " "+ String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",discmat1));


        if(isPage.equals("Approval")) {
            if (model.getApprovalStatus().equals("A")) {
                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                holder.tvRemark.setVisibility(View.VISIBLE);
                holder.tvRemark.setText(model.getApprovalRemark());
                holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.Approved) + " : ");
                holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));

            }
            else if(model.getApprovalStatus().equals("R")) {
                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                holder.tvRemark.setVisibility(View.VISIBLE);
                holder.tvRemark.setText(model.getApprovalRemark());
                holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.Rejected )+ " : ");
                holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
            }
            else {
                holder.tvApprovalStatus.setVisibility(View.GONE);
                holder.tvRemark.setVisibility(View.GONE);
            }
        }
        else {
            holder.tvApprovalStatus.setVisibility(View.GONE);
            holder.tvRemark.setVisibility(View.GONE);
        }
        if (model.getIs_promo().equals("N")) {
            holder.tvPromoStatus.setVisibility(View.GONE);
        } else {
            holder.tvPromoStatus.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public int getItemCount() {
        return item_list.size();
    }


    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvItemName,tvItmCode,tvTotalAmount,tvDelHold,tvItemDesc,tv_price,tvType,tvPromoStatus;;
        TextView tvLiHUom,tvLiHQty,tvLiLUom,tvLiLQty,tvAdjHUom,tvAdjHQty,tvAdjLUom,tvAdjLQty,tvFinalHUom,tvFinalHQty,tvFinalLUom,tvFinalLQty;
        TextView Huom_id_name,Huom_id_price,Luom_id_name,Luom_id_price,tvDeliveryHold,tvSpec,tvApprovalStatus,tvRemark,tvPriceUpdate;
        RelativeLayout rlParent,rlParent1,relChangePrice,rl_footer_section;
        TextView tv_discount,tv_final_amount,tvLowerPrice;

        public CustomTextWatcher textWatcher;

        public ViewHolderItem(@NonNull View itemView, CustomTextWatcher watcher,Context context) {
            super(itemView);

            tvItemName = itemView.findViewById(R.id.tv_item_name_delivery_detail_adapter);
            relChangePrice = itemView.findViewById(R.id.rl_delivery_detail_adapter);
//            tvItemDesc = itemView.findViewById(R.id.tv_item_desc_delivery_detail_adapter);
            tvItmCode = itemView.findViewById(R.id.tv_item_code_delivery_detail_adapter);
            rlParent = itemView.findViewById(R.id.rl_parent_delivery_detail_adapter);
            rlParent1 = itemView.findViewById(R.id.rl_item_list_delivery_detail_adapter);
            tvTotalAmount = itemView.findViewById(R.id.tv_line_total_dispatch_detail);
            tvType = itemView.findViewById(R.id.tv_trans_type_invoice_summary_adapter);
            tvLiHUom = itemView.findViewById(R.id.tv_li_higher_uom_delivery_detail_adapter);
            tvLiHQty = itemView.findViewById(R.id.tv_li_higher_qty_delivery_detail_adapter);
            tvLiLUom = itemView.findViewById(R.id.tv_li_lower_uom_delivery_detail_adapter);
            tvLiLQty = itemView.findViewById(R.id.tv_li_lower_qty_delivery_detail_adapter);
            tvAdjHUom = itemView.findViewById(R.id.tv_adj_higher_uom_delivery_detail_adapter);
            tvAdjHQty = itemView.findViewById(R.id.tv_adj_higher_qty_delivery_detail_adapter);
            tvAdjLUom = itemView.findViewById(R.id.tv_adj_lower_uom_delivery_detail_adapter);
            tvAdjLQty = itemView.findViewById(R.id.tv_adj_lower_qty_delivery_detail_adapter);
            tvFinalHUom = itemView.findViewById(R.id.tv_final_higher_uom_delivery_detail_adapter);
            tvFinalHQty = itemView.findViewById(R.id.tv_final_higher_qty_delivery_detail_adapter);
            tvFinalLUom = itemView.findViewById(R.id.tv_final_lower_uom_delivery_detail_adapter);
            tvFinalLQty = itemView.findViewById(R.id.tv_final_lower_qty_delivery_detail_adapter);
            tvDeliveryHold = itemView.findViewById(R.id.tv_delivery_hold);
            tvSpec = itemView.findViewById(R.id.tv_batch_serial_dispatch_detail_adapter);
            tvApprovalStatus = itemView.findViewById(R.id.tv_approval_status);
            tvRemark = itemView.findViewById(R.id.tv_approval_remark);
            tvPriceUpdate = itemView.findViewById(R.id.tv_price_update);
            rl_footer_section = itemView.findViewById(R.id.rl_footer_section);

            Huom_id_name = itemView.findViewById(R.id.Huom_id_name);
            Huom_id_price = itemView.findViewById(R.id.Huom_id_price);
            Luom_id_name = itemView.findViewById(R.id.Luom_id_name);
            Luom_id_price = itemView.findViewById(R.id.Luom_id_price);

            tv_price = itemView.findViewById(R.id.tv_price_dispatch_detail);
            tv_discount = itemView.findViewById(R.id.tv_discount_percent_invoice_summary_adapter);
            tv_final_amount = itemView.findViewById(R.id.tv_final_amount_summary_adapter);
            tvLowerPrice = itemView.findViewById(R.id.tv_lower_price_dispatch_detail);
            tvPromoStatus = itemView.findViewById(R.id.tv_promo_status);

            this.textWatcher = watcher;

            tvItmCode.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvItemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
//            tvItemDesc.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            tvLiHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvAdjHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvFinalHQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLiLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvAdjLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvFinalLQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));

        }


    }

    public void updateList(ArrayList<DeliveryDetailNewDataModel> list) {
        item_list = list;
        notifyDataSetChanged();

    }


    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private int listPosition;
        long delay = 1200;
        long last_text_edit_time = 0;
        String strText = "";
        EditText etadjQty;
        private String tvFlag;
        private TextView finalQtyCase,finalQtyPiece, tvTotal;
        Handler handler = new Handler();


        public void updatePosition(int position, String tvFlag, int listPosition, TextView finalQtyCase,TextView finalQtyPiece, TextView tvTotal,EditText etadjQty) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.finalQtyCase = finalQtyCase;
            this.finalQtyPiece = finalQtyPiece;
            this.tvTotal = tvTotal;
            this.etadjQty = etadjQty;

        }

        @Override
        public void afterTextChanged(Editable s) {
        }



        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            handler.removeCallbacks(input_finish_checker);
        }

        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 500)) {
//

                    runOneTime = false;
                }
            }
        };

    }
    public interface DeliveryItemsDetailsAdapter {
        void OpenPopup(int pos ,int index);
        void OpenBatchDetail(int pos,int index);
    }
    private boolean isZero(String qtyStr) {
        try {
            return Double.parseDouble(qtyStr.trim()) == 0.0;
        } catch (NumberFormatException e) {
            return true;
        }
    }

}