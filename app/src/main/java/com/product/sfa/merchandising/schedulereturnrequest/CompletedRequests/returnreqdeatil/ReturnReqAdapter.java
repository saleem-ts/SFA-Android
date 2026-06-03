package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.returnreqdeatil;

import android.content.Context;
import android.content.Intent;
import android.text.InputFilter;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.MultipleInvoiceActivity;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.MultipleInvoiceBatchActivity;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ReturnRequestHeaderBatchActivity;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.ReturnRequestDetailDataModel;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.completedserial.ReturRequestSingleInvooceSerialActivity;
import com.product.sfa.merchandising.schedulereturnrequest.ReturnRequestImageListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class ReturnReqAdapter extends    RecyclerView.Adapter<ReturnReqAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<ReturnRequestDetailDataModel> List;
    ReturnRequestImageListener ivListener;
    String invId,cusId,invoicetype,RequestID;
    String returnReqBatch,ReturnBatchSetting;

    public ReturnReqAdapter(Context cContext, ArrayList<ReturnRequestDetailDataModel> List,String invId,String cusId,String invoicetype,String RequestID,String ReturnBatchSetting) {
        this.cContext = cContext;
        this.List = List;
        this.invId = invId;
        this.cusId = cusId;
        this.invoicetype = invoicetype;
        this.RequestID = RequestID;
        this.ReturnBatchSetting = ReturnBatchSetting;
        this.ivListener = (ReturnRequestImageListener) cContext;
        CustomerTableAdapter.init(cContext);

    }
    @Override
    public ReturnReqAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.completed_return_requests_detail_adapter1, parent, false);

        return new ReturnReqAdapter.ViewHolderCustomer(view);

    }
    @Override
    public void onBindViewHolder(ReturnReqAdapter.@NonNull ViewHolderCustomer holder, int position) {
        final ReturnRequestDetailDataModel model = List.get(position);
        try {
            returnReqBatch = CustomerTableAdapter.getReturnRequestBatch(cusId);
            holder.tvItemCode.setText(model.getItemCode());
            holder.tvItemName.setText(model.getItemName());
            holder.tv_TransType.setText(model.getTransType());


            if (model.getHQty().equals("0")) {
                holder.tvHigherQty.setText(model.getHQty());
                holder.tvHuom.setText("-");
//            holder.tv_hp.setText("-");
            } else {
                holder.tvHuom.setText(model.getHuom());
                holder.tvHigherQty.setText(model.getHQty());
//            holder.tv_hp.setText(model.getH_uom_price());
            }
            if (model.getLQty().equals("0")) {

                holder.tvLowerQty.setText(model.getLQty());
                holder.tvLuom.setText("-");
//            holder.tv_lp.setText("-");
            } else {
                holder.tvLuom.setText(model.getLuom());
                holder.tvLowerQty.setText(model.getLQty());
//            holder.tv_lp.setText(model.getL_uom_price());
            }
            holder.tvReason.setVisibility(View.GONE);
            holder.tvImage.setVisibility(View.GONE);

            if (!model.getReasonId().equals("0")) {
                holder.tvReason.setVisibility(View.VISIBLE);
            } else {
                holder.tvReason.setVisibility(View.GONE);
            }
            if (!model.getImg().equals("")) {
                holder.tvImage.setVisibility(View.VISIBLE);
            } else {
                holder.tvImage.setVisibility(View.GONE);
            }
            if (invoicetype.equals("M")) {
                holder.tv_invoice.setVisibility(View.VISIBLE);
                holder.tv_invoiceno.setText(model.getInvoice_no());
            } else
                holder.tv_invoice.setVisibility(View.GONE);
//        holder.tvReason.setText(model.getre());
//        holder.tvImage.setText(model.getImage());

//        holder.rl_layout.setOnClickListener(view -> {
//            Intent intent = new Intent(cContext, LoadinDetailActivity.class);
//            intent.putExtra("page",page);
//            cContext.startActivity(intent);
//        });

            if (invId.equals("0")) {
                if (model.getSpec().equals("Y")) {
                    holder.tv_Batch.setVisibility(View.VISIBLE);
                    holder.tv_Batch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
                    holder.tv_Batch.setTextColor(cContext.getResources().getColor(R.color.white));
                    holder.tv_Batch.setText(R.string.batch);
                } else {
                    holder.tv_Batch.setVisibility(View.GONE);
                }
            } else {
                if (model.getSpec().equals("Y") && ReturnBatchSetting.equals("Y")) {
                    holder.tv_Batch.setVisibility(View.VISIBLE);
                    holder.tv_Batch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
                    holder.tv_Batch.setTextColor(cContext.getResources().getColor(R.color.white));
                    holder.tv_Batch.setText(R.string.batch);
                } else if (model.getSpec().equals("S") && ReturnBatchSetting.equals("Y")) {
                    holder.tv_Batch.setVisibility(View.VISIBLE);
                    holder.tv_Batch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
                    holder.tv_Batch.setTextColor(cContext.getResources().getColor(R.color.white));
                    holder.tv_Batch.setText(R.string.serial);
                } else {
                    holder.tv_Batch.setVisibility(View.GONE);
                }
            }

            holder.tvReason.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getReasonId().equals("0") && model.getImg().equals("")) {
                    } else {
                        ivListener.callPopup(position);
                    }


                }
            });
            holder.tvImage.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getReasonId().equals("0") && model.getImg().equals("")) {
                    } else {
                        ivListener.callPopup(position);
                    }


                }
            });
            holder.tv_detail.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getSpec().equals("Y") && ReturnBatchSetting.equals("Y") && !invId.equals("0")) {
                        Intent intent;
                        intent = new Intent(cContext, ReturnRequestHeaderBatchActivity.class);
                        intent.putExtra("ItemId", model.getPrd_id());
                        intent.putExtra("ItemCode", model.getItemCode());
                        intent.putExtra("ItemName", model.getItemName());
                        intent.putExtra("Hqty", model.getHQty());
                        intent.putExtra("Lqty", model.getLQty());
//                    intent.putExtra("sysHQty", hQty);
//                    intent.putExtra("sysLQty", lQty);
                        intent.putExtra("spec", model.getSpec());
                        intent.putExtra("Huom", ItemsUOMTableAdapter.getUomIDFromName(model.getHuom()));
                        intent.putExtra("Luom", ItemsUOMTableAdapter.getUomIDFromName(model.getLuom()));
                        intent.putExtra("hprice", model.getH_uom_price());
                        intent.putExtra("lprice", model.getL_uom_price());
                        intent.putExtra("invId", invId);
                        intent.putExtra("invoicetype", invoicetype);
                        intent.putExtra("RequestID", RequestID);
                        intent.putExtra("TransType", model.getTransType());
                        cContext.startActivity(intent);
                        //                    startActivityForResult(intent, 4);
                    }
//                else if (model.getSpec().equals("S") && returnReqBatch.equals("S") && !invId.equals("0"))
                    else if (model.getSpec().equals("S") && ReturnBatchSetting.equals("Y") && !invId.equals("0")) {
                        Intent intent;
                        intent = new Intent(cContext, ReturRequestSingleInvooceSerialActivity.class);
                        intent.putExtra("ItemId", model.getPrd_id());
                        intent.putExtra("ItemCode", model.getItemCode());
                        intent.putExtra("ItemName", model.getItemName());
                        intent.putExtra("Hqty", model.getHQty());
                        intent.putExtra("Lqty", model.getLQty());
//                    intent.putExtra("sysHQty", hQty);
//                    intent.putExtra("sysLQty", lQty);
                        intent.putExtra("Huom", ItemsUOMTableAdapter.getUomIDFromName(model.getHuom()));
                        intent.putExtra("Luom", ItemsUOMTableAdapter.getUomIDFromName(model.getLuom()));
                        intent.putExtra("hprice", model.getH_uom_price());
                        intent.putExtra("lprice", model.getL_uom_price());
                        intent.putExtra("TransType", model.getTransType());
                        intent.putExtra("invId", invId);
                        intent.putExtra("invoicetype", invoicetype);
                        intent.putExtra("RequestID", RequestID);
                        cContext.startActivity(intent);
                        //                    startActivityForResult(intent, 4);
                    }
                }
            });
            String weighingItem = RouteItemsTableAdapter.getWeighingItem(model.getPrd_id());
            if (weighingItem.equals("Y")) {
                holder.tvHigherQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                holder.tvHigherQty.setFilters(new InputFilter[]{
                        new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
                });
                holder.tvLowerQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            } else {
                holder.tvHigherQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                holder.tvLowerQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }

        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }

    }
    @Override
    public int getItemCount()
    {
        return List.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, String supp) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supp)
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

        TextView tvItemCode,tvItemName,tvHigherQty,tvLowerQty,tvHuom,tvLuom,tvReason,tvImage,tv_hp,tv_lp,tv_Batch,tv_invoice,tv_invoiceno,tv_TransType;
        RelativeLayout rl_layout,tv_detail;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvItemCode = itemView.findViewById(R.id.tv_item_code);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            tvHigherQty = itemView.findViewById(R.id.tv_h_qty);
            tvLowerQty = itemView.findViewById(R.id.tv_l_qty);
            tvHuom = itemView.findViewById(R.id.tv_h_uom);
            tvLuom = itemView.findViewById(R.id.tv_l_uom);
            tv_hp = itemView.findViewById(R.id.tv_hp);
            tv_lp = itemView.findViewById(R.id.tv_lp);
            tvReason = itemView.findViewById(R.id.tv_reason_added);
            tvImage = itemView.findViewById(R.id.tv_img_added);
            rl_layout = itemView.findViewById(R.id.rl_layout);
            tv_Batch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tv_detail = itemView.findViewById(R.id.rl_layout_collection_detail_adapter);
            tv_invoice = itemView.findViewById(R.id.tv_invoice_added);
            tv_invoiceno = itemView.findViewById(R.id.tv_invoice);
            tv_TransType = itemView.findViewById(R.id.tv_trans_type);

        }
    }
    public void updateList(ArrayList<ReturnRequestDetailDataModel> list) {
        List = list;
        notifyDataSetChanged();

    }
}