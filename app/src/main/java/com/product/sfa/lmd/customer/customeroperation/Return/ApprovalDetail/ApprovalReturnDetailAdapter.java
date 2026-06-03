package com.product.sfa.lmd.customer.customeroperation.Return.ApprovalDetail;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.ReturnDataModel;
import com.product.sfa.lmd.customer.customeroperation.Return.ReturnListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchLMDDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ApprovalReturnDetailAdapter extends RecyclerView.Adapter<ApprovalReturnDetailAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<ReturnDataModel> returnList;
    ReturnListener listener;
    String isType,cusId,isPage;
    public ApprovalReturnDetailAdapter(Context cContext, ArrayList<ReturnDataModel> returnBatchList, String isType, String cusId, String isPage){
        this.cContext=cContext;
        this.returnList=returnBatchList;
        this.isType=isType;
        this.cusId=cusId;
        this.isPage=isPage;
        listener = (ReturnListener) cContext;
    }

    @NonNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_return_detail, parent, false);
        return new ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        try {
            final ReturnDataModel model = returnList.get(position);
            holder.tvItemCode.setText(model.getItemName());
            holder.tv_item_code.setText(model.getItemCode());
            holder.tvItemName.setText(model.getItemDesc());
            holder.tvTransType.setText(model.getTransType());
            holder.tvReqHigherQty.setText(model.getReq_h_qty());
//            holder.tvReqHUom.setText(model.getReq_h_uom_name());
            holder.tvReqLowerQty.setText(model.getReq_l_qty());
//            holder.tvReqLUom.setText(model.getReq_l_uom_name());
            holder.tvRetHigherQty.setText(model.getRet_h_qty());
//            holder.tvRetHUom.setText(model.getRet_h_uom_name());
            holder.tvRetLowerQty.setText(model.getRet_l_qty());
//            holder.tvRetLUom.setText(model.getRet_l_uom_name());
            //holder.tvAdjHigherQty.setText(model.getAdj_h_qty());
            //holder.tvAdjHUom.setText(model.getAdj_h_uom_name());
//            holder.tvAdjLowerQty.setText(model.getAdj_l_qty());
//            holder.tvAdjLUom.setText(model.getAdj_l_uom_name());

        if(!model.getReq_h_qty().equals("0")){
            holder.tvReqHUom.setText(model.getReq_h_uom_name());
        }else {
            holder.tvReqHUom.setText("-");
        }

        if(!(model.getReq_l_qty().equals("0"))){
            holder.tvReqLUom.setText(model.getReq_l_uom_name());
        }else {
            holder.tvReqLUom.setText("-");
        }

        if (model.getRet_h_qty() != null && !model.getRet_h_qty().equals("0")){
            holder.tvRetHUom.setText(model.getRet_h_uom_name());
        }else {
            holder.tvRetHUom.setText("-");
        }

        if (model.getRet_l_qty() != null && !model.getRet_l_qty().equals("0")){
            holder.tvRetLUom.setText(model.getRet_l_uom_name());
        }else {
            holder.tvRetLUom.setText("-");
        }


        String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.getItemId(), model.getReq_h_uom_id());
        String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.getItemId(), model.getReq_l_uom_id());
        String batchUomReqHUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.getItemId(), model.getReq_h_uom_id());
        String batchUomReqLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.getItemId(), model.getReq_l_uom_id());
        String retHQty = model.getRet_h_qty();
        String retLQty = model.getRet_l_qty();

        retHQty = (retHQty != null && !retHQty.isEmpty()) ? retHQty : "0";
        retLQty = (retLQty != null && !retLQty.isEmpty()) ? retLQty : "0";
       double totalRtnQtyDb = (Double.parseDouble(retHQty) * Double.parseDouble(batchUomUpc)) + (Double.parseDouble(retLQty) * Double.parseDouble(batchUomLUpc));
        double totalReqQtyDb = (Double.parseDouble(retHQty) * Double.parseDouble(batchUomReqHUpc)) + (Double.parseDouble(retLQty) * Double.parseDouble(batchUomReqLUpc));

        if (!(model.getInvoiceNumber().equals("") || model.getInvoiceNumber().equals("0"))) {
            holder.tvExcessQty.setText(R.string.Excess_Qty_0);
            model.setExcessQty("0");
        }else {
            if (model.getWeighing_item().equals("Y")) {
                if (totalRtnQtyDb > totalReqQtyDb) {
                    double excessQty = totalRtnQtyDb - totalReqQtyDb;

//                holder.tvExcessQty.setText("Excess Qty : " + excessQty);
                    holder.tvExcessQty.setText(R.string.Excess_Qty + model.getExcessQty());
//                model.setExcessQty(String.valueOf(excessQty));

                } else {
                    holder.tvExcessQty.setText(R.string.Excess_Qty_0);
                    model.setExcessQty("0");
                }
            } else {
                int totalRtnQty = (Integer.parseInt(retHQty) * Integer.parseInt(batchUomUpc)) + (Integer.parseInt(retLQty) * Integer.parseInt(batchUomLUpc));
                int totalReqQty = (Integer.parseInt(retHQty) * Integer.parseInt(batchUomReqHUpc)) + (Integer.parseInt(retLQty) * Integer.parseInt(batchUomReqLUpc));

                if (totalRtnQty > totalReqQty) {
                    int excessQty = totalRtnQty - totalReqQty;
                    holder.tvExcessQty.setText(R.string.Excess_Qty + model.getExcessQty());
                } else {
                    holder.tvExcessQty.setText(R.string.Excess_Qty_0);
                    model.setExcessQty("0");
                }
            }
        }
            holder.rl_parent.setOnClickListener(v -> {
                if(Double.parseDouble(model.getReq_h_qty()) > 0 || Double.parseDouble(model.getReq_l_qty()) > 0) {
                    if (model.getSpec().equals("N")) {
                        if (isPage.equals("approved") || isPage.equals("pending")) {
                            if (model.getApprovalStatus().equals("R")) {
                                listener.OpenPopup(position);
                            }
                        } else {
                            listener.OpenPopup(position);
                        }
                    } else if (model.getSpec().equals("Y")) {
                        if (isPage.equals("approved") || isPage.equals("pending")) {
                            if (model.getApprovalStatus().equals("R")) {
                                Intent intent = new Intent(cContext, ApprovalReturnLmdBatchActivity.class);
                                intent.putExtra("Spec", model.getSpec());
                                intent.putExtra("ItemId", model.getItemId());
                                intent.putExtra("ItemCode", model.getItemCode());
                                intent.putExtra("ItemName", model.getItemName());
                                intent.putExtra("reqHuom", model.getReq_h_uom_id());
                                intent.putExtra("reqLuomId", model.getReq_l_uom_id());
                                intent.putExtra("reqHuomName", model.getReq_h_uom_name());
                                intent.putExtra("reqHQty", model.getReq_h_qty());
                                intent.putExtra("reqLuom", model.getReq_l_uom_name());
                                intent.putExtra("reqLQty", model.getReq_l_qty());
                                intent.putExtra("weighing_item", model.getWeighing_item());
                                intent.putExtra("index", String.valueOf(model.getIndex()));
                                intent.putExtra("cusId", cusId);
                                intent.putExtra("invoiceId", model.getInvoiceNumber());
                                intent.putExtra("requestNumber", model.getRequestNumber());
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("lineNumber", model.getLineNumber());
                                intent.putExtra("reasonId", model.getReasonId());
                                intent.putExtra("trans_type", model.getTransType());
                                //cContext.startActivity(intent);
                                ((ApprovalReturnDetailActivity) cContext).startActivityForResult(intent, 1);
                            }else {

                            }
                        } else {
                            Intent intent = new Intent(cContext, ApprovalReturnLmdBatchActivity.class);
                            intent.putExtra("Spec", model.getSpec());
                            intent.putExtra("ItemId", model.getItemId());
                            intent.putExtra("ItemCode", model.getItemCode());
                            intent.putExtra("ItemName", model.getItemName());
                            intent.putExtra("reqHuom", model.getReq_h_uom_id());
                            intent.putExtra("reqLuomId", model.getReq_l_uom_id());
                            intent.putExtra("reqHuomName", model.getReq_h_uom_name());
                            intent.putExtra("reqHQty", model.getReq_h_qty());
                            intent.putExtra("reqLuom", model.getReq_l_uom_name());
                            intent.putExtra("reqLQty", model.getReq_l_qty());
                            intent.putExtra("weighing_item", model.getWeighing_item());
                            intent.putExtra("index", String.valueOf(model.getIndex()));
                            intent.putExtra("cusId", cusId);
                            intent.putExtra("invoiceId", model.getInvoiceNumber());
                            intent.putExtra("requestNumber", model.getRequestNumber());
                            intent.putExtra("isPage", isPage);
                            intent.putExtra("reasonId", model.getReasonId());
                            intent.putExtra("trans_type", model.getTransType());
                            //cContext.startActivity(intent);
                            ((ApprovalReturnDetailActivity) cContext).startActivityForResult(intent, 1);
                        }
                    } else if (model.getSpec().equals("S")) {
                        if (isPage.equals("approved") || isPage.equals("pending")) {
                            if (model.getApprovalStatus().equals("R")) {
                                Intent intent = new Intent(cContext, ApprovalReturnLmdSerialActivity.class);
                                intent.putExtra("Status", model.getSpec());
                                intent.putExtra("ItemId", model.getItemId());
                                intent.putExtra("ItemCode", model.getItemCode());
                                intent.putExtra("ItemName", model.getItemName());
                                intent.putExtra("reqHuom", model.getReq_h_uom_id());
                                intent.putExtra("reqLuomId", model.getReq_l_uom_id());
                                intent.putExtra("reqHuomName", model.getReq_h_uom_name());
                                intent.putExtra("reqHQty", model.getReq_h_qty());
                                intent.putExtra("reqLuom", model.getReq_l_uom_name());
                                intent.putExtra("reqLQty", model.getReq_l_qty());
                                intent.putExtra("index", String.valueOf(model.getIndex()));
                                intent.putExtra("cusId", cusId);
                                intent.putExtra("invoiceId", model.getInvoiceNumber());
                                intent.putExtra("requestNumber", model.getRequestNumber());
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("reasonId", model.getReasonId());
                                intent.putExtra("trans_type", model.getTransType());
                                //cContext.startActivity(intent);
                                ((ApprovalReturnDetailActivity) cContext).startActivityForResult(intent, 1);
                            }else {

                            }
                        } else {
                            Intent intent = new Intent(cContext, ApprovalReturnLmdSerialActivity.class);
                            intent.putExtra("Status", model.getSpec());
                            intent.putExtra("ItemId", model.getItemId());
                            intent.putExtra("ItemCode", model.getItemCode());
                            intent.putExtra("ItemName", model.getItemName());
                            intent.putExtra("reqHuom", model.getReq_h_uom_id());
                            intent.putExtra("reqLuomId", model.getReq_l_uom_id());
                            intent.putExtra("reqHuomName", model.getReq_h_uom_name());
                            intent.putExtra("reqHQty", model.getReq_h_qty());
                            intent.putExtra("reqLuom", model.getReq_l_uom_name());
                            intent.putExtra("reqLQty", model.getReq_l_qty());
                            intent.putExtra("index", String.valueOf(model.getIndex()));
                            intent.putExtra("cusId", cusId);
                            intent.putExtra("invoiceId", model.getInvoiceNumber());
                            intent.putExtra("requestNumber", model.getRequestNumber());
                            intent.putExtra("returnNumber", model.getReturnNumber());
                            intent.putExtra("isPage", isPage);
                            intent.putExtra("reasonId", model.getReasonId());
                            intent.putExtra("trans_type", model.getTransType());
                            //cContext.startActivity(intent);
                            ((ApprovalReturnDetailActivity) cContext).startActivityForResult(intent, 1);
                        }
                    }
                }
            });
            if (model.getSpec().equals("Y")) {
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvSerial.setVisibility(View.GONE);

            } else if (model.getSpec().equals("S")) {
                holder.tvBatch.setVisibility(View.GONE);
                holder.tvSerial.setVisibility(View.VISIBLE);
            } else if (model.getSpec().equals("N")) {
                holder.tvBatch.setVisibility(View.GONE);
                holder.tvSerial.setVisibility(View.GONE);

            }
            if (isPage.equals("approved")) {

                if (model.getApprovalStatus().equals("A")) {
                    holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                    holder.tvApprovalStatus.setText(R.string.approved);
                    holder.tvRemark.setVisibility(View.VISIBLE);
                    holder.tvRemark.setText(model.getApprovalRemark());
                    holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));

                } else if (model.getApprovalStatus().equals("R")) {
                    holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                    holder.tvApprovalStatus.setText(R.string.Rejected);
                    holder.tvRemark.setVisibility(View.VISIBLE);
                    holder.tvRemark.setText(model.getApprovalRemark());
                    holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
                    holder.tvRetHigherQty.setText("0");
                    holder.tvRetLowerQty.setText("0");
                    model.setRet_h_qty("0");
                    model.setRet_l_qty("0");
//                    if(model.getSpec().equals("Y") && (model.getInvoiceNumber().equals("") || model.getInvoiceNumber().equals("0"))){
//                        ReturnBatchLMDDataTableAdapter.deleteItemBatch(model.getItemId(),"Y");
//                    }else if(model.getSpec().equals("S") && (model.getInvoiceNumber().equals("") || model.getInvoiceNumber().equals("0"))){
//                        ReturnBatchLMDDataTableAdapter.deleteItemBatch(model.getItemId(),"S");
//                    }
                }else if(model.getApprovalStatus().equals("")){
                    holder.tvApprovalStatus.setVisibility(View.GONE);
                    holder.tvRemark.setVisibility(View.GONE);
                }
            } else {
                holder.tvApprovalStatus.setVisibility(View.GONE);
                holder.tvRemark.setVisibility(View.GONE);
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }

    }

    @Override
    public int getItemCount() {
        return returnList.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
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


    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        RelativeLayout rl_parent;
        LinearLayout llLowerUom;
        TextView tvItemCode, tvItemName, tvBatch, tvSerial,tvReqHigherQty,tvReqLowerQty,tvReqHUom,tvReqLUom,tvAdjHigherQty,tvAdjLowerQty,tvAdjHUom,tvAdjLUom,
                tvRetHigherQty,tvRetLowerQty,tvRetHUom,tvRetLUom,tvExcessQty,tvApprovalStatus,tvRemark,tv_item_code,tvTransType;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            try {
                rl_parent = itemView.findViewById(R.id.rl_return_details);
                tv_item_code = itemView.findViewById(R.id.tv_item_code);
                tvItemCode = itemView.findViewById(R.id.tv_item_code_loadin_details_adapter);
                tvItemName = itemView.findViewById(R.id.tv_item_name_load_in_details_adapter);
                tvBatch = itemView.findViewById(R.id.tv_batch_loadin_details_adapter);
                tvSerial = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
                tvReqHUom = itemView.findViewById(R.id.tv_cs_load_in_details_adapter);
                tvReqHigherQty = itemView.findViewById(R.id.tv_cs_sys_load_in_details_adapter);
                tvReqLUom = itemView.findViewById(R.id.tv_pc_load_in_details_adapter);
                tvReqLowerQty = itemView.findViewById(R.id.tv_pc_qty_load_in_details_adapter);
                tvAdjHUom = itemView.findViewById(R.id.tv_higher_adj_load_in_details_adapter);
                tvAdjHigherQty = itemView.findViewById(R.id.tv_higher_adj_qty_load_in_details_adapter);
//                tvAdjLUom = itemView.findViewById(R.id.tv_lower_adj_load_in_details_adapter);
//                tvAdjLowerQty = itemView.findViewById(R.id.tv_lower_adj_qty_load_in_details_adapter);
                tvRetHUom = itemView.findViewById(R.id.tv_higher_li_load_in_details_adapter);
                tvRetHigherQty = itemView.findViewById(R.id.tv_higher_li_qty_load_in_details_adapter);
                tvRetLUom = itemView.findViewById(R.id.tv_lower_Li_load_in_details_adapter);
                tvRetLowerQty = itemView.findViewById(R.id.tv_lower_Li_qty_load_in_details_adapter);
                llLowerUom = itemView.findViewById(R.id.ll_lower_load_out_good_stk_adapter);
                tvExcessQty = itemView.findViewById(R.id.tv_line_total_dispatch_detail);
                tvApprovalStatus = itemView.findViewById(R.id.tv_approval_status);
                tvRemark = itemView.findViewById(R.id.tv_approval_remark);
                tvTransType = itemView.findViewById(R.id.tv_trans_type_invoice_summary_adapter);
            }
            catch (Exception e){
                showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
            }
        }
    }
    public void updateList(ArrayList<ReturnDataModel> list) {
        returnList = list;
        notifyDataSetChanged();

    }
}