
package com.product.sfa.actionhistory.ReturnRequest.RRDetail;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ReturnRequestHeaderBatchActivity;
import com.product.sfa.merchandising.schedulereturnrequest.ReturnRequestImageListener;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ReturnRequestDetailahAdapter extends  RecyclerView.Adapter<ReturnRequestDetailahAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<RRDetailDataModel> List;
    String InvoiceType,RequestID,CusCode,ReturnBatchSetting,InvoiceID;
    ReturnRequestImageListener ivListener;

    public ReturnRequestDetailahAdapter(Context cContext, ArrayList<RRDetailDataModel> List,String InvoiceType,String RequestID,String CusCode,String ReturnBatchSetting,String InvoiceID) {
        this.cContext = cContext;
        this.List = List;
        this.InvoiceType = InvoiceType;
        this.RequestID = RequestID;
        this.CusCode = CusCode;
        this.InvoiceID=InvoiceID;
        this.ReturnBatchSetting = ReturnBatchSetting;
        this.ivListener = (ReturnRequestImageListener) cContext;


    }
    @NonNull
    @Override
    public ReturnRequestDetailahAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_request_detail_ah_adapternew, parent, false);

        return new ReturnRequestDetailahAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {
        final RRDetailDataModel model = List.get(position);
//        String returnRequestBatch = CustomerTableAdapter.getReturnRequestBatchFromCode(CusCode);

        holder.tvItemCode.setText(model.getPrd_code());
        holder.tvItemName.setText(model.getPrd_Name());


        if (model.getHQty().equals("0"))
            holder.tvHuom.setText("-");
        else
            holder.tvHuom.setText(model.getHUOM());
        holder.tvHigherQty.setText(model.getHQty());
        if (model.getLQty().equals("0"))
            holder.tvLuom.setText("-");
        else
            holder.tvLuom.setText(model.getLUOM());
        holder.tvLowerQty.setText(model.getLQty());
        holder.tvReason.setVisibility(View.GONE);
        holder.tvImage.setVisibility(View.GONE);
         if(InvoiceType.equals("M")){
            holder.tv_invoice.setVisibility(View.VISIBLE);
            holder.tv_invoiceno.setText(model.getInvoiceNumber());
        }
        if(InvoiceType.equals("W")){
            holder.tv_batch.setVisibility(View.GONE);
        }
        else {
            if (model.getSpec().equals("Y") && ReturnBatchSetting.equals("Y")) {
                holder.tv_batch.setVisibility(View.VISIBLE);
                holder.tv_batch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
                holder.tv_batch.setTextColor(cContext.getResources().getColor(R.color.white));
                holder.tv_batch.setText(R.string.batch);
            } else if (model.getSpec().equals("S") && ReturnBatchSetting.equals("Y")) {
                holder.tv_batch.setVisibility(View.VISIBLE);
                holder.tv_batch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
                holder.tv_batch.setTextColor(cContext.getResources().getColor(R.color.white));
                holder.tv_batch.setText(R.string.serial);
            } else {
                holder.tv_batch.setVisibility(View.GONE);
            }
        }
        holder.rl_layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if ((model.getSpec().equals("Y")) && ReturnBatchSetting.equals("Y")&& !InvoiceID.equals("0"))
                {
                    Intent intent;
                    intent = new Intent(cContext, AHReturnRequestHeaderBatchActivity.class);
                    intent.putExtra("ItemId", model.getPrd_ID());
                    intent.putExtra("ItemCode", model.getPrd_code());
                    intent.putExtra("ItemName", model.getPrd_Name());
                    intent.putExtra("spec", model.getSpec());
                    intent.putExtra("Hqty", model.getHQty());
                    intent.putExtra("Lqty", model.getLQty());
                    intent.putExtra("Huom", ItemsUOMTableAdapter.getUomIDFromName(model.getHUOM()));
                    intent.putExtra("Luom",ItemsUOMTableAdapter.getUomIDFromName(model.getLUOM()));
                    intent.putExtra("invId", model.getInv_ID());
                    intent.putExtra("InvoiceType", InvoiceType);
                    intent.putExtra("RequestID", RequestID);
                    cContext.startActivity(intent);
                }
                else  if ((model.getSpec().equals("S")) && ReturnBatchSetting.equals("Y")&& !InvoiceID.equals("0"))
                {
                    Intent intent;
                    intent = new Intent(cContext, AHReturnRequestHeaderSerialActivity.class);
                    intent.putExtra("ItemId", model.getPrd_ID());
                    intent.putExtra("ItemCode", model.getPrd_code());
                    intent.putExtra("ItemName", model.getPrd_Name());
                    intent.putExtra("spec", model.getSpec());
                    intent.putExtra("Hqty", model.getHQty());
                    intent.putExtra("Lqty", model.getLQty());
                    intent.putExtra("Huom", model.getHUOM());
                    intent.putExtra("Luom",model.getLUOM());
                    intent.putExtra("invId", model.getInv_ID());
                    intent.putExtra("InvoiceType", InvoiceType);
                    intent.putExtra("RequestID", RequestID);
                    cContext.startActivity(intent);
                }
            }
        });


        if (!model.getReason().equals("0")){
            holder.tvReason.setVisibility(View.VISIBLE);
        }
        else{
            holder.tvReason.setVisibility(View.GONE);}

        if (!model.getPrd_Image().equals("")){
            holder.tvImage.setVisibility(View.VISIBLE);
        }
        else{
            holder.tvImage.setVisibility(View.GONE);}
//        holder.tvReason.setText(model.getReason());
//        holder.tvImage.setText(model.getImage());
        holder.tvReason.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getReason().equals("0")&& model.getImage().equals(""))
                {}
                else{
                    ivListener.callPopup(position);}


            }
        });
        holder.tvImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (model.getReason().equals("0")&& model.getImage().equals(""))
                {}
                else{
                    ivListener.callPopup(position);}


            }
        });

//        holder.rl_layout.setOnClickListener(view -> {
//            Intent intent = new Intent(cContext, LoadinDetailActivity.class);
//            intent.putExtra("page",page);
//            cContext.startActivity(intent);
//        });

//        holder.rl_layout.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (model.getInv_ID().equals("0")&& model.getPrd_Image().equals(""))
//                {}
//                else{
//                    ivListener.callPopup(position);}
//
//
//            }
//        });

    }

    @Override
    public int getItemCount() {
        return List.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvItemCode,tvItemName,tvHigherQty,tvLowerQty,tvHuom,tvLuom,tvReason,tvImage,tv_batch,tv_invoice,tv_invoiceno;
        RelativeLayout rl_layout;
        public ViewHolderCustomer(View view) {
            super(view);
            tvItemCode = itemView.findViewById(R.id.tv_item_code);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            tvHigherQty = itemView.findViewById(R.id.tv_h_qty);
            tvLowerQty = itemView.findViewById(R.id.tv_l_qty);
            tvHuom = itemView.findViewById(R.id.tv_h_uom);
            tvLuom = itemView.findViewById(R.id.tv_l_uom);
            tvReason = itemView.findViewById(R.id.tv_reason_added);
            tvImage = itemView.findViewById(R.id.tv_img_added);
            rl_layout = itemView.findViewById(R.id.rl_layout);
            tv_batch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tv_invoice = itemView.findViewById(R.id.tv_invoice_added);
            tv_invoiceno = itemView.findViewById(R.id.tv_invoice);


        }
    }
    public void updateList(ArrayList<RRDetailDataModel> list) {
        List = list;
        notifyDataSetChanged();

    }
}
