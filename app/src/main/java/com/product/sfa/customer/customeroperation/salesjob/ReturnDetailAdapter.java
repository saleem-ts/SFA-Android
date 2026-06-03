package com.product.sfa.customer.customeroperation.salesjob;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.schedulereturnbatch.ScheduleRetutnBatchActivity;
import com.product.sfa.customer.customeroperation.salesjob.scheduleretutnserial.ApprovalReturnSerialActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempScheduledReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

import static android.view.View.GONE;

public class ReturnDetailAdapter extends RecyclerView.Adapter<ReturnDetailAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<ReturnDataModel> returnList;
    String Status,PageName,customer_id,invoiceId,requestId;
    ReturnListner listener;
    ProgressBar progressBar;
    public ReturnDetailAdapter(Context cContext, ArrayList<ReturnDataModel> returnBatchList,String Status,String PageName,String customer_id,String invoiceId,String requestId){
        this.cContext=cContext;
        this.returnList=returnBatchList;
        this.Status=Status;
        this.PageName=PageName;
        this.customer_id=customer_id;
        this.invoiceId=invoiceId;
        this.requestId=requestId;
        listener = (ReturnListner) cContext;
        progressBar=new ProgressBar(cContext);
        TempScheduledReturnBatchTableAdapter.init(cContext);
        RouteItemsSelUOMTableAdapter.init(cContext);
    }

    @Override
    public ReturnDetailAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_return_detail_adapter, parent, false);
        return new ReturnDetailAdapter.ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReturnDetailAdapter.ViewHolderCustomer holder, int position) {

        final ReturnDataModel model= returnList.get(position);
//        if (Status.equals("Completed")){
//            holder.ll_excessQty.setVisibility(View.VISIBLE);
//        }
//        else {
//            holder.ll_excessQty.setVisibility(View.GONE);
//        }
        try {
            holder.tvItemCode.setText(model.getItemCode());
            holder.tvItemName.setText(model.getItemName());
            holder.tvTranstype.setText(model.getTransType());
            holder.tvReq.setText(model.getReq_h_qty());

            holder.tvHUOM.setText(model.getReq_h_uom_name());
            holder.tvLUOM.setText(model.getReq_l_uom_name());
            holder.tvLUomQty.setText(model.getReq_l_qty());


            holder.tvLUomQtyRet.setText(model.getRet_l_qty());

            if (!model.getRet_h_qty().equals("0")) {
                holder.tvRetHUom.setText(model.getRet_h_uom_name());
            } else {
                holder.tvRetHUom.setText("-");
            }

            if (!(model.getRet_l_qty().equals("0"))) {
                holder.tvRetLUom.setText(model.getRet_l_uom_name());
            } else {
                holder.tvRetLUom.setText("-");
            }
            if (model.getWeighing_item().equals("Y")) {
                holder.llLowerUomData.setVisibility(GONE);
                holder.tvRet.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getRet_h_qty())));

            } else {
                holder.llLowerUomData.setVisibility(View.VISIBLE);
                holder.tvRet.setText(model.getRet_h_qty());

            }


//        holder.tvLUomQtyRet.setText(model.getReq_l_qty());
//        if (position==0){
//            holder.tvBatch.setVisibility(View.VISIBLE);
//            holder.tvSerial.setVisibility(View.GONE);
//            // holder.Type.setBackgroundColor(Color.parseColor("#D9D0AC"));
//
//        }else if (position==1){ holder.tvBatch.setVisibility(View.GONE);
//            holder.tvSerial.setVisibility(View.VISIBLE);
//        }
//        else if (position==2|| position>=2){
//            holder.tvBatch.setVisibility(View.GONE);
//            holder.tvSerial.setVisibility(View.GONE);
//
//        }

            if (Status.equals("approved")) {

                if (model.getApprovalStatus().equals("A")) {
                    holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                    holder.tvApprovalStatus.setText(R.string.approved);
                    holder.tvApprovalReason.setVisibility(View.VISIBLE);
                    holder.tvApprovalReason.setText(model.getReasonName());
                    holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));

                } else if (model.getApprovalStatus().equals("R")) {
                    holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                    holder.tvApprovalStatus.setText(R.string.Rejected);
                    holder.tvApprovalReason.setVisibility(View.VISIBLE);
                    holder.tvApprovalReason.setText(model.getReasonName());
                    holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
//                holder.tvRet.setText(model.getReq_h_qty());
//                holder.tvLUomQtyRet.setText(model.getReq_l_qty());
                    holder.tvLUomQtyRet.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getReq_l_qty())));
                    holder.tvRet.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getReq_h_qty())));

                    model.setRet_h_qty(model.getReq_h_qty());
                    model.setRet_l_qty(model.getReq_l_qty());
                    if (model.getSpec().equals("Y") && (invoiceId.equals("") || invoiceId.equals("0"))) {
                        TempScheduledReturnBatchTableAdapter.deleteItemBatch(model.getItemId());
                    }
                }
            } else {
                holder.tvApprovalStatus.setVisibility(GONE);
                holder.tvApprovalReason.setVisibility(GONE);

            }
            String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.getItemId(), model.getReq_h_uom_id());
            String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.getItemId(), model.getReq_l_uom_id());
            String batchUomReqHUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.getItemId(), model.getReq_h_uom_id());
            String batchUomReqLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.getItemId(), model.getReq_l_uom_id());
            if (model.getWeighing_item().equals("Y")) {
                double totalRtnQty = (Double.parseDouble(model.getRet_h_qty()) * Double.parseDouble(batchUomUpc)) + (Double.parseDouble(model.getRet_l_qty()) * Double.parseDouble(batchUomLUpc));
                double totalReqQty = (Double.parseDouble(model.getReq_h_qty()) * Double.parseDouble(batchUomReqHUpc)) + (Double.parseDouble(model.getReq_l_qty()) * Double.parseDouble(batchUomReqLUpc));


                if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                    holder.tvExcessQty.setText(R.string.Excess_Qty_0);
                    model.setExcessQty("0");
                } else {
                    if (totalRtnQty > totalReqQty) {
                        double excessQty = totalRtnQty - totalReqQty;

//                holder.tvExcessQty.setText("Excess Qty : " + excessQty);
                        holder.tvExcessQty.setText(R.string.Excess_Qty + model.getExcessQty());
//                model.setExcessQty(String.valueOf(excessQty));

                    } else {
                        holder.tvExcessQty.setText(R.string.Excess_Qty_0);
                        model.setExcessQty("0");
                    }
                }
            }//
            else {
                int totalRtnQty = (Integer.parseInt(model.getRet_h_qty()) * Integer.parseInt(batchUomUpc)) + (Integer.parseInt(model.getRet_l_qty()) * Integer.parseInt(batchUomLUpc));
                int totalReqQty = (Integer.parseInt(model.getReq_h_qty()) * Integer.parseInt(batchUomReqHUpc)) + (Integer.parseInt(model.getReq_l_qty()) * Integer.parseInt(batchUomReqLUpc));


                if (!(invoiceId.equals("") || invoiceId.equals("0"))) {
                    holder.tvExcessQty.setText(R.string.Excess_Qty_0);
                    model.setExcessQty("0");
                } else {
                    if (totalRtnQty > totalReqQty) {
                        int excessQty = totalRtnQty - totalReqQty;

//                holder.tvExcessQty.setText("Excess Qty : " + excessQty);
                        holder.tvExcessQty.setText(R.string.Excess_Qty + model.getExcessQty());
//                model.setExcessQty(String.valueOf(excessQty));

                    } else {
                        holder.tvExcessQty.setText(R.string.Excess_Qty_0);
                        model.setExcessQty("0");
                    }
                }
            }
            holder.rl_parent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (Double.parseDouble(model.getReq_h_qty()) > 0 || Double.parseDouble(model.getReq_l_qty()) > 0) {
                        if (!progressBar.isShowing()) {
                            progressBar.setCancelable(false);
                            progressBar.show();
                        }  // Show ProgressBar before activity starts

                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                Intent intent = null;

                                if (model.getSpec().equals("N")) {
                                    if (Status.equals("approved") && model.getApprovalStatus().equals("R")) {
                                        listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
                                    } else {
                                        listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
                                    }
                                } else if (model.getSpec().equals("Y")) {
                                    intent = new Intent(cContext, ScheduleRetutnBatchActivity.class);
                                } else if (model.getSpec().equals("S")) {
                                    intent = new Intent(cContext, ApprovalReturnSerialActivity.class);
                                } else {
                                    if (Status.equals("approved") && model.getApprovalStatus().equals("R")) {
                                        listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
                                    } else {
                                        listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
                                    }
                                }

                                if (intent != null) {
                                    // Put all extras
                                    intent.putExtra("Spec", model.getSpec());
                                    intent.putExtra("ItemId", model.getItemId());
                                    intent.putExtra("ItemCode", model.getItemCode());
                                    intent.putExtra("invNumber", model.getInvoiceNumber());
                                    intent.putExtra("ItemName", model.getItemName());
                                    intent.putExtra("reqHuom", model.getReq_h_uom_id());
                                    intent.putExtra("reqLuomId", model.getReq_l_uom_id());
                                    intent.putExtra("reqHuomName", model.getReq_h_uom_name());
                                    intent.putExtra("reqHQty", model.getReq_h_qty());
                                    intent.putExtra("reqLuomName", model.getReq_l_uom_name());
                                    intent.putExtra("reqLQty", model.getReq_l_qty());
                                    intent.putExtra("weighing_item", model.getWeighing_item());
                                    intent.putExtra("index", String.valueOf(model.getIndex()));
                                    intent.putExtra("customer_id", customer_id);
                                    intent.putExtra("invoiceId", model.getInvoiceNumber());
                                    intent.putExtra("requestNumber", model.getRequestNumber());
                                    intent.putExtra("isPage", Status);
                                    intent.putExtra("PageName", PageName);
                                    intent.putExtra("reasonId", model.getReasonId());
                                    intent.putExtra("requestId", requestId);
                                    intent.putExtra("TransType", model.getTransType());

                                    ((ReturnDetailActivity) cContext).startActivityForResult(intent, 1);
                                }
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                            }
                        }, 500);  // Delay for 500ms to show loading effect
                    }
                }
            });


//        holder.rl_parent.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
////                if (Status.equals("pending") || Status.equals("approved")){
////
//////                    if (model.getApprovalStatus().equals("A")) {
//////                        listener.ApprovalData(Integer.parseInt(model.getIndex()));
//////                    }
////        }
////        else {
////                    listener.OpenPopup(position,Integer.parseInt(model.getIndex()));
////        }
//                if(Double.parseDouble(model.getReq_h_qty()) > 0 || Double.parseDouble(model.getReq_l_qty()) > 0) {
//                    if (model.getSpec().equals("N")) {
//                        if (Status.equals("approved")) {
//                            if (model.getApprovalStatus().equals("R")) {
//                                listener.OpenPopup(position,Integer.parseInt(model.getIndex()));
//                            }
//                        } else {
//                            listener.OpenPopup(position,Integer.parseInt(model.getIndex()));
//                        }
//                    } else if (model.getSpec().equals("Y")) {
//                        if (Status.equals("approved")) {
//                            if (model.getApprovalStatus().equals("R")) {
//                                Intent intent = new Intent(cContext, ScheduleRetutnBatchActivity.class);
//                                intent.putExtra("Spec", model.getSpec());
//                                intent.putExtra("ItemId", model.getItemId());
//                                intent.putExtra("ItemCode", model.getItemCode());
//                                intent.putExtra("invNumber", model.getInvoiceNumber());
//                                intent.putExtra("ItemName", model.getItemName());
//                                intent.putExtra("reqHuom", model.getReq_h_uom_id());
//                                intent.putExtra("reqLuomId", model.getReq_l_uom_id());
//                                intent.putExtra("reqHuomName", model.getReq_h_uom_name());
//                                intent.putExtra("reqHQty", model.getReq_h_qty());
//                                intent.putExtra("reqLuomName", model.getReq_l_uom_name());
//                                intent.putExtra("reqLQty", model.getReq_l_qty());
//                                intent.putExtra("weighing_item", model.getWeighing_item());
//                                intent.putExtra("index", String.valueOf(model.getIndex()));
//                                intent.putExtra("customer_id", customer_id);
//                                intent.putExtra("invoiceId", model.getInvoiceNumber());
//                                intent.putExtra("requestNumber", model.getRequestNumber());
//                                intent.putExtra("isPage", Status);
//                                intent.putExtra("PageName", PageName);
//                                intent.putExtra("lineNumber", model.getLineNumber());
//                                intent.putExtra("reasonId", model.getReasonId());
//                                intent.putExtra("requestId", requestId);
//                                //cContext.startActivity(intent);
//                                ((ReturnDetailActivity) cContext).startActivityForResult(intent, 1);
//                            }
//                        } else {
//                            Intent intent = new Intent(cContext, ScheduleRetutnBatchActivity.class);
//                            intent.putExtra("Spec", model.getSpec());
//                            intent.putExtra("ItemId", model.getItemId());
//                            intent.putExtra("invNumber", model.getInvoiceNumber());
//                            intent.putExtra("ItemCode", model.getItemCode());
//                            intent.putExtra("ItemName", model.getItemName());
//                            intent.putExtra("reqHuom", model.getReq_h_uom_id());
//                            intent.putExtra("reqLuomId", model.getReq_l_uom_id());
//                            intent.putExtra("reqHuomName", model.getReq_h_uom_name());
//                            intent.putExtra("reqHQty", model.getReq_h_qty());
//                            intent.putExtra("reqLuomName", model.getReq_l_uom_name());
//                            intent.putExtra("reqLQty", model.getReq_l_qty());
//                            intent.putExtra("weighing_item", model.getWeighing_item());
//                            intent.putExtra("index", String.valueOf(model.getIndex()));
//                            intent.putExtra("customer_id", customer_id);
//                            intent.putExtra("PageName", PageName);
//                            intent.putExtra("invoiceId", model.getInvoiceNumber());
//                            intent.putExtra("requestNumber", model.getRequestNumber());
//                            intent.putExtra("isPage", Status);
//                            intent.putExtra("reasonId", model.getReasonId());
//                            intent.putExtra("requestId", requestId);
//                            //cContext.startActivity(intent);
//                            ((ReturnDetailActivity) cContext).startActivityForResult(intent, 1);
//                        }
//                    }else if (model.getSpec().equals("S")) {
//                        if (Status.equals("approved")) {
//                            if (model.getApprovalStatus().equals("R")) {
//                                Intent intent = new Intent(cContext, ApprovalReturnSerialActivity.class);
//                                intent.putExtra("Spec", model.getSpec());
//                                intent.putExtra("ItemId", model.getItemId());
//                                intent.putExtra("invNumber", model.getInvoiceNumber());
//                                intent.putExtra("ItemCode", model.getItemCode());
//                                intent.putExtra("ItemName", model.getItemName());
//                                intent.putExtra("reqHuom", model.getReq_h_uom_id());
//                                intent.putExtra("reqLuomId", model.getReq_l_uom_id());
//                                intent.putExtra("reqHuomName", model.getReq_h_uom_name());
//                                intent.putExtra("reqHQty", model.getReq_h_qty());
//                                intent.putExtra("reqLuomName", model.getReq_l_uom_name());
//                                intent.putExtra("reqLQty", model.getReq_l_qty());
//                                intent.putExtra("weighing_item", model.getWeighing_item());
//                                intent.putExtra("index", String.valueOf(model.getIndex()));
//                                intent.putExtra("customer_id", customer_id);
//                                intent.putExtra("invoiceId", model.getInvoiceNumber());
//                                intent.putExtra("requestNumber", model.getRequestNumber());
//                                intent.putExtra("isPage", Status);
//                                intent.putExtra("PageName", PageName);
//                                intent.putExtra("lineNumber", model.getLineNumber());
//                                intent.putExtra("reasonId", model.getReasonId());
//                                intent.putExtra("requestId", requestId);
//                                //cContext.startActivity(intent);
//                                ((ReturnDetailActivity) cContext).startActivityForResult(intent, 1);
//                            }
//                        } else {
//                            Intent intent = new Intent(cContext, ApprovalReturnSerialActivity.class);
//                            intent.putExtra("Spec", model.getSpec());
//                            intent.putExtra("ItemId", model.getItemId());
//                            intent.putExtra("ItemCode", model.getItemCode());
//                            intent.putExtra("ItemName", model.getItemName());
//                            intent.putExtra("invNumber", model.getInvoiceNumber());
//                            intent.putExtra("reqHuom", model.getReq_h_uom_id());
//                            intent.putExtra("reqLuomId", model.getReq_l_uom_id());
//                            intent.putExtra("reqHuomName", model.getReq_h_uom_name());
//                            intent.putExtra("reqHQty", model.getReq_h_qty());
//                            intent.putExtra("reqLuomName", model.getReq_l_uom_name());
//                            intent.putExtra("reqLQty", model.getReq_l_qty());
//                            intent.putExtra("weighing_item", model.getWeighing_item());
//                            intent.putExtra("index", String.valueOf(model.getIndex()));
//                            intent.putExtra("customer_id", customer_id);
//                            intent.putExtra("PageName", PageName);
//                            intent.putExtra("invoiceId", model.getInvoiceNumber());
//                            intent.putExtra("requestNumber", model.getRequestNumber());
//                            intent.putExtra("isPage", Status);
//                            intent.putExtra("reasonId", model.getReasonId());
//                            intent.putExtra("requestId", requestId);
//                            //cContext.startActivity(intent);
//                            ((ReturnDetailActivity) cContext).startActivityForResult(intent, 1);
//                        }
//                    } else {
//                        if (Status.equals("approved")) {
//                            if (model.getApprovalStatus().equals("R")) {
//                                listener.OpenPopup(position,Integer.parseInt(model.getIndex()));
//                            }
//                        } else {
//                            listener.OpenPopup(position,Integer.parseInt(model.getIndex()));
//                        }
//                    }
//                }
//
//            }
//        });

//        if (model.getSpec().equals("Y")) {
//            holder.tvBatch.setVisibility(View.VISIBLE);
//            holder.tvSerial.setVisibility(View.GONE);
//            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
//
//        } else {
//            holder.tvBatch.setVisibility(View.GONE);
//            holder.tvSerial.setVisibility(View.GONE);
//
//        }

            if (model.getSpec().equals("Y")) {
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
                holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
                holder.tvBatch.setText(R.string.batch);
                holder.tvSerial.setVisibility(GONE);
            } else if (model.getSpec().equals("S")) {
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
                holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
                holder.tvBatch.setText(R.string.serial);
                holder.tvSerial.setVisibility(GONE);
            } else {
                holder.tvBatch.setVisibility(GONE);
                holder.tvSerial.setVisibility(GONE);
            }

//        if(model.getSpec().equals("Y")){
//            holder.tvBatch.setVisibility(View.VISIBLE);
//            holder.tvSerial.setVisibility(View.GONE);
//        }else if(model.getSpec().equals("S")){
//            holder.tvBatch.setVisibility(View.GONE);
//            holder.tvSerial.setVisibility(View.VISIBLE);
//        }else {
//            holder.tvBatch.setVisibility(View.GONE);
//            holder.tvSerial.setVisibility(View.GONE);
//        }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }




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
    public int getItemCount() {
        return returnList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        RelativeLayout rl_parent;
        TextView tvItemCode,tvExcessQty,tvBatch, tvItemName,tvSerial, tvRet, tvReq, tvHUOM,tvLUOM, tvLUomQty, tvLUomRet, tvLUomQtyRet,tvApprovalStatus,tvApprovalReason,tvTranstype;
        LinearLayout ll_excessQty;
        TextView tvRetHUom,tvRetLUom;
        RelativeLayout llLowerUomData;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            rl_parent= itemView.findViewById(R.id.rl_return_details);
            tvItemCode = itemView.findViewById(R.id.tv_item_code);
            tvItemName = itemView.findViewById(R.id.tv_item_name_load_in_details_adapter);
            tvBatch = itemView.findViewById(R.id.tv_batch_loadin_details_adapter);
            tvSerial = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvReq = itemView.findViewById(R.id.tv_cs_sys_load_in_details_adapter);
            ll_excessQty = itemView.findViewById(R.id.ll_excessQty);
            tvHUOM = itemView.findViewById(R.id.tv_cs_load_in_details_adapter);
            tvLUomQty = itemView.findViewById(R.id.tv_l_cs_sys_load_in_details_adapter);
            tvLUomRet = itemView.findViewById(R.id.tv_l_li_load_in_details_adapter);
            tvLUomQtyRet = itemView.findViewById(R.id.tv_l_li_qty_load_in_details_adapter);
            tvRet = itemView.findViewById(R.id.tv_higher_li_qty_load_in_details_adapter);
            tvRetHUom = itemView.findViewById(R.id.tv_higher_li_load_in_details_adapter);
            tvRetLUom = itemView.findViewById(R.id.tv_l_li_load_in_details_adapter);

            tvLUOM = itemView.findViewById(R.id.tv_l_cs_load_in_details_adapter);
            tvApprovalStatus = itemView.findViewById(R.id.tv_approval_status);
            tvApprovalReason = itemView.findViewById(R.id.tv_approval_remark);
            tvExcessQty = itemView.findViewById(R.id.tv_line_total_dispatch_detail);
            tvTranstype= itemView.findViewById(R.id.tv_trans_type_load_in_details_adapter);
            llLowerUomData= itemView.findViewById(R.id.ll_L_load_out_good_stk_adapter);


            tvItemCode.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvItemName.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            tvLUomQtyRet.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvRet.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLUomQty.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLUomQty.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvReq.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));


        }
    }

    public void updateList(ArrayList<ReturnDataModel> list) {
        returnList = list;
        notifyDataSetChanged();

    }
}