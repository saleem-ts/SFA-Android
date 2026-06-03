package com.product.sfa.lmd.customer.customeroperation.delivery;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;


import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;


import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryHeaderTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.ApprovalStatusTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.DeliveryDetailActivity;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.PartialDeliveryApprovalDetailTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.PartialDeliveryApprovalHeaderTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.SalesTransactionDeliveryDetailTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.SalesTransactionDeliveryHeaderTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import java.util.ArrayList;

public class ApprovalHeaderAdapter extends  RecyclerView.Adapter<ApprovalHeaderAdapter.ViewHolderItem> {
    private static final String TAG = "RecyclerViewAdapter";
    private Context cContext;
    private ArrayList<ApprovalDataModel> item_list;
    private ArrayList<SalesHeaderDataModel> salesheaderpartial;
    private ArrayList<SalesDetailDataModel> deliveryDetailList;
    private Fragment dialogFragment;
    CustomerDataModel cusData;
    ApprovalRejectedListener  listener;
    public ApprovalHeaderAdapter(Context cContext, ArrayList<ApprovalDataModel> item_list, Fragment dialogFragment){
        this.cContext = cContext;
        this.item_list = item_list;
        this.dialogFragment = dialogFragment;
        listener = (ApprovalRejectedListener) cContext;

    }
    public ApprovalHeaderAdapter.ViewHolderItem onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        try{
        DeliveryHeaderTableAdapter.init(cContext);
        ApprovalStatusTableAdapter.init(cContext);
        SalesTransactionDeliveryDetailTableAdapter.init(cContext);
        SalesTransactionDeliveryHeaderTableAdapter.init(cContext);
        AssignmentQtyTableAdapter.init(cContext);
        LineItemDiscTableAdapter.init(cContext);
        QualificationQtyTableAdapter.init(cContext);
        CustomerTableAdapter.init(cContext);
        } catch (Exception ex) {
            ex.printStackTrace();
           }
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_approval_header, parent, false);
        return new ApprovalHeaderAdapter.ViewHolderItem(view);

    }

    private  void getapprovaldataTC(String trasnId,String cusId,String dspId)
    {
        //salesheaderpartial.clear();
        //salesheaderpartial=PartialDeliveryApprovalHeaderTableAdapter.getAllSalesHeaderDatawithtranidcusid(trasnId,cusId);
        salesheaderpartial= PartialDeliveryApprovalHeaderTableAdapter.getAllSalesHeaderDatawithtranidcusidNew(trasnId,cusId,dspId);

        SalesHeaderDataModel headermodel = new SalesHeaderDataModel();
        headermodel.setTransactionID(salesheaderpartial.get(0).getTransactionID());
        headermodel.setCusId(salesheaderpartial.get(0).getCusId());
        headermodel.setDspId(salesheaderpartial.get(0).getDspId());
        headermodel.setSubTotal(salesheaderpartial.get(0).getSubTotal());
        headermodel.setVat(salesheaderpartial.get(0).getVat());
        headermodel.setTotalInvoiceAmt(salesheaderpartial.get(0).getTotalInvoiceAmt());
        headermodel.setIsPartiallyDelivered(salesheaderpartial.get(0).getIsPartiallyDelivered());
        headermodel.setDeliveryStatus(salesheaderpartial.get(0).getDeliveryStatus());
        headermodel.setMode(salesheaderpartial.get(0).getMode());
        headermodel.setGeoCode(salesheaderpartial.get(0).getGeoCode());
        headermodel.setGeoName(salesheaderpartial.get(0).getGeoCode());
        headermodel.setDeliveyType(salesheaderpartial.get(0).getDeliveyType());
        headermodel.setDsp_DeliveryType(salesheaderpartial.get(0).getDeliveyType());
        headermodel.setDelverynumber(salesheaderpartial.get(0).getDsp_DeliveryType());
        headermodel.setDlnId(salesheaderpartial.get(0).getDlnId());
        headermodel.setDeliveryNumberLoadIn(salesheaderpartial.get(0).getDeliveryNumberLoadIn());
        headermodel.setType(salesheaderpartial.get(0).getType());

        long pkey = SalesTransactionDeliveryHeaderTableAdapter.insertNewSalesHeader(headermodel);
        String invseq = RouteTableAdapter.GetNextInvSequence();
       // String delseq = RouteTableAdapter.GetNextDelSequence();
      //  String delNumber = "DEL_" + LoginSharedPref.getRouteCode() + "_" + delseq;
        String invoiceNumber = "INV_" + LoginSharedPref.getRouteCode() + "_" + invseq;
        SalesTransactionDeliveryHeaderTableAdapter.updateDeliveryOrderID(pkey,invoiceNumber);




        ArrayList<SalesDetailDataModel> Dmodel = new ArrayList<>();
        SalesTransactionDeliveryDetailTableAdapter.deletetrxndetail();
        deliveryDetailList = PartialDeliveryApprovalDetailTableAdapter.getAllSalesDetailsNew(String.valueOf(trasnId),dspId);
        for (int i = 0; i < deliveryDetailList.size(); i++) {
            SalesDetailDataModel list = new SalesDetailDataModel();
            list.setCld_clr_id(String.valueOf(pkey));
            list.setCld_itm_id(deliveryDetailList.get(i).getCld_itm_id());
            list.setTransactionType("SL");
            list.setLo_qty(deliveryDetailList.get(i).getLo_qty());
            list.setLo_pc_qty(deliveryDetailList.get(i).getLo_pc_qty());
            list.setLiHuom(deliveryDetailList.get(i).getLiHuom());
            list.setLiLUom(deliveryDetailList.get(i).getLiLUom());
            list.setAdj_qty(deliveryDetailList.get(i).getAdj_qty());
            list.setAdj_pc_qty(deliveryDetailList.get(i).getAdj_pc_qty());
            list.setAdjHUom(deliveryDetailList.get(i).getAdjHUom());
            list.setAdjLUom(deliveryDetailList.get(i).getAdjLUom());
            list.setCaseQty(deliveryDetailList.get(i).getCaseQty());
            list.setPieceQty(deliveryDetailList.get(i).getPieceQty());
            list.setH_uom_id(deliveryDetailList.get(i).getHUom());
            list.setL_uom_id(deliveryDetailList.get(i).getLUom());
            list.setReasonId(deliveryDetailList.get(i).getReasonId());
            list.setPriceUpdateFlag(deliveryDetailList.get(i).getPriceUpdateFlag());

            list.setOdd_TotalQty(String.valueOf(deliveryDetailList.get(i).getOdd_TotalQty()));
            list.setCasePrice(deliveryDetailList.get(i).getCasePrice());
            list.setPiecePrice(deliveryDetailList.get(i).getPiecePrice());
            list.setCollected(deliveryDetailList.get(i).getCollected());
            list.setUpc(deliveryDetailList.get(i).getUpc());
            list.setLineTotal(String.valueOf(deliveryDetailList.get(i).getLineTotal()));
            list.setVatAmt(deliveryDetailList.get(i).getVatAmt());
            list.setVatPercent(deliveryDetailList.get(i).getVatPercent());
            list.setDsp_id(deliveryDetailList.get(i).getDsp_id());
            list.setWeighing_item(deliveryDetailList.get(i).getWeighing_item());
            list.setSpec(deliveryDetailList.get(i).getSpec());
            list.setItemPrice(deliveryDetailList.get(i).getItemPrice());
            list.setDisc_percentage(deliveryDetailList.get(i).getDisc_percentage());
            list.setDisc_amt(deliveryDetailList.get(i).getDisc_amt());
            list.setLoseInTransit(deliveryDetailList.get(i).getLoseInTransit());
            list.setReasonCode(deliveryDetailList.get(i).getReasonCode());
            list.setLineNumber(deliveryDetailList.get(i).getLineNumber());
            Dmodel.add(list);
        }
        SalesTransactionDeliveryDetailTableAdapter.insertAllSalesDetails(Dmodel);

    }
    public void onBindViewHolder(ApprovalHeaderAdapter.ViewHolderItem holder, int position) {
try{
        final ApprovalDataModel model = item_list.get(position);
        holder.tvDelNumber.setText(model.getDelNumberLoadIn());
        holder.tvOrder.setText(model.getDelNumber());
        holder.tvDate.setText(model.getDelDate());
        holder.tvLpoNumber.setText("LPO : " +model.getLpoNumber());
        holder.tvStatus.setText(model.getDelStatus());
        holder.tvTime.setText(model.getDelTime());
        holder.tvType.setText(model.getDelType());
        holder.tvDept.setText(model.getDeptName());
        holder.tvApprovalType.setText(model.getApprovalType());

        if(model.getDelStatus().equals("Pending")){
            holder.tvStatus.setTextColor(Color.parseColor("#4D4D4D"));
            //holder.rlApprovalAdapter.setBackgroundColor(Color.parseColor("#F6F9D9"));
            holder.rlApprovalAdapter.setBackground(cContext.getResources().getDrawable(R.drawable.button_approval_sel));
        }
        else {
            if(model.getDelStatus().equals("Rejected")){
                holder.tvStatus.setTextColor(Color.parseColor("#db5c08"));
                //holder.rlApprovalAdapter.setBackgroundColor(Color.parseColor("#FFFFFF"));
                holder.rlApprovalAdapter.setBackground(cContext.getResources().getDrawable(R.drawable.button_customer_sel));
            }
            else {
                holder.tvStatus.setTextColor(Color.parseColor("#7CA4E1"));
                //holder.rlApprovalAdapter.setBackgroundColor(Color.parseColor("#FFFFFF"));
                holder.rlApprovalAdapter.setBackground(cContext.getResources().getDrawable(R.drawable.button_customer_sel));
            }
        }

        holder.rlApprovalAdapter.setOnClickListener(v -> {
            if(model.getDelStatus().contains("Action")) {
//                if(model.getDelType().equals("TC"))
//                {
//                    LoginSharedPref.setDeliveryTab("1");
//                    ApprovalStatusTableAdapter.deleteApprovalTable();
//                    deleteSalesTable(model.getTransactionId(), model.getCusId());
//
//                    getapprovaldataTC(model.getTransactionId(), model.getCusId(),model.getDspId());
//                    cusData = CustomerTableAdapter.getSingleCustomerType(model.getCusId());
//                    Intent intent = new Intent(cContext, InvoiceSummaryDeliveryActivity.class);
//                    intent.putExtra("customer_id", model.getCusId());
//                    intent.putExtra("transaction_id", model.getTransactionId());
//                    intent.putExtra("isPage", "TCApproval");
//                    intent.putExtra("header_id", "");
//                    intent.putExtra("dsp_id", model.getDspId());
//                    intent.putExtra("deliveryNumber", model.getDelNumber());
//                    intent.putExtra("deliveryNumberLoadIn", model.getDelNumberLoadIn());
//                    intent.putExtra("dlnId", model.getDlnId());
//                    intent.putExtra("routeType", "SL");
//                    intent.putExtra("qtychange", "");
//                    intent.putExtra("deliveryType", "");
//                    intent.putExtra("deliveryTypeName", "");
//                    intent.putExtra("payment_type", cusData.getRcs_CusType());
//                    intent.putExtra("departmentId", model.getDeptId());
//                    intent.putExtra("type", model.getType());
//                    intent.putExtra("isPickUpOrder",  model.getIsPickupOrders());
//                    cContext.startActivity(intent);
//                }
//                else {
                    LoginSharedPref.setDeliveryTab("1");
                    ApprovalStatusTableAdapter.deleteApprovalTable();
                    deleteSalesTable(model.getTransactionId(), model.getCusId());
                    cusData = CustomerTableAdapter.getSingleCustomerType(model.getCusId());
//
                    Intent intent = new Intent(cContext, DeliveryDetailActivity.class);
                    intent.putExtra("customer_id",model.getCusId());
                    intent.putExtra("transaction_id", model.getTransactionId());
                    intent.putExtra("isPage", "Approval");
                    //intent.putExtra("oty_id", model.getOty_id());
                    intent.putExtra("dsp_id", model.getDspId());
                    intent.putExtra("deliveryNumber",  model.getDelNumber());
                    intent.putExtra("deliveryNumberLoadIn", "");
                    intent.putExtra("dlnId", model.getDlnId());
                    intent.putExtra("comments", "");
                    intent.putExtra("deliveryType", "");
                    intent.putExtra("deliveryTypeName", "");
                    intent.putExtra("payment_type", model.getPayment_type());
                    intent.putExtra("dsp_ord_id", model.getDspOrdId());
                    intent.putExtra("type","");
                    intent.putExtra("invoice_status",model.getInvoice_status());
                    intent.putExtra("sal_id",model.getSalId());
                    cContext.startActivity(intent);
//                }

            }
            else if(model.getDelStatus().contains("Pending")) {
//                if(model.getDelType().equals("TC"))
//                {
//                    LoginSharedPref.setDeliveryTab("1");
//                    ApprovalStatusTableAdapter.deleteApprovalTable();
//                    deleteSalesTable(model.getTransactionId(), model.getCusId());
//                    //getapprovaldataTC(model.getTransactionId(), model.getCusId());
//                    //Intent intent = new Intent(cContext, InvoiceSummaryActivity.class);
//                    Intent intent = new Intent(cContext, DeliveryDetailActivity.class);
//                    intent.putExtra("customer_id", model.getCusId());
//                    cusData = CustomerTableAdapter.getSingleCustomerType(model.getCusId());
//                    intent.putExtra("transaction_id", model.getTransactionId());
//                    intent.putExtra("header_id", "");
//                    intent.putExtra("isPage", "Pending");
//                    intent.putExtra("dsp_id", model.getDspId());
//                    intent.putExtra("deliveryNumber", model.getDelNumber());
//                    intent.putExtra("deliveryNumberLoadIn", model.getDelNumberLoadIn());
//                    intent.putExtra("dlnId", model.getDlnId());
//                    intent.putExtra("routeType", "SL");
//                    intent.putExtra("qtychange", "");
//                    intent.putExtra("deliveryType", "");
//                    intent.putExtra("deliveryTypeName", "");
//                    intent.putExtra("payment_type",  cusData.getRcs_CusType());
//                    intent.putExtra("type", model.getType());
//
//                    intent.putExtra("departmentId", model.getDeptId());
//                    intent.putExtra("isPickUpOrder",  model.getIsPickupOrders());
//                    cContext.startActivity(intent);
//
//                }
//                else {
                    LoginSharedPref.setDeliveryTab("1");
                    ApprovalStatusTableAdapter.deleteApprovalTable();
                    deleteSalesTable(model.getTransactionId(), model.getCusId());
                    cusData = CustomerTableAdapter.getSingleCustomerType(model.getCusId());
                    Intent intent = new Intent(cContext, DeliveryDetailActivity.class);
                    intent.putExtra("customer_id",model.getCusId());
                    intent.putExtra("transaction_id", model.getTransactionId());
                    intent.putExtra("isPage", "Pending");
                    //intent.putExtra("oty_id", model.getOty_id());
                    intent.putExtra("dsp_id", model.getDspId());
                    intent.putExtra("deliveryNumber",  model.getDelNumber());
                    intent.putExtra("deliveryNumberLoadIn", "");
                    intent.putExtra("dlnId", model.getDlnId());
                    intent.putExtra("comments", "");
                    intent.putExtra("deliveryType", "");
                    intent.putExtra("deliveryTypeName", "");
                    intent.putExtra("payment_type", model.getPayment_type());
                    intent.putExtra("dsp_ord_id", model.getDspOrdId());
                    intent.putExtra("type","");
                    intent.putExtra("invoice_status",model.getInvoice_status());
                    intent.putExtra("sal_id",model.getSalId());
                    cContext.startActivity(intent);
//                }
            }
            else  if(model.getDelStatus().contains("Rejected")) {
                if(model.getDelType().equals("TC"))
                {
                    LoginSharedPref.setDeliveryTab("1");
                    cusData = CustomerTableAdapter.getSingleCustomerType(model.getCusId());

                    listener.RejectApproval(position, model.getDlnId(),model.getTransactionId(), model.getCusId(),model.getDspId(),
                            cusData.getRcs_CusType(), model.getDeptId(), model.getIsPickupOrders(),model.getDelNumber(),model.getDelNumberLoadIn(),model.getType());
                }
            }

        });
} catch (Exception ex) {
    ex.printStackTrace();
 }


    }




    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder{
        TextView tvDelNumber,tvDate,tvLpoNumber,tvTime,tvType,tvStatus,tvApprovalType,tvDept,tvOrder;
        RelativeLayout rlApprovalAdapter;
        public ViewHolderItem(View itemView) {
            super(itemView);

            tvDelNumber = itemView.findViewById(R.id.tv_delivery_id_approval_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_approval_adapter);
            tvLpoNumber = itemView.findViewById(R.id.tv_lpo_approval_adapter);
            tvType = itemView.findViewById(R.id.tv_type_approval_adapter);
            tvStatus = itemView.findViewById(R.id.tv_status_approval_adapter);
            tvDept = itemView.findViewById(R.id.tv_department_approval_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_approval_adapter);
            tvApprovalType = itemView.findViewById(R.id.tv_approval_status_approval_adapter);
            //rlApprovalAdapter = itemView.findViewById(R.id.rl_approval_adapter);
            rlApprovalAdapter = itemView.findViewById(R.id.rl_customer_detail);
            tvOrder = itemView.findViewById(R.id.tv_Order_id_delivery_batch_adapter);

        }


    }

    public void updateList(ArrayList<ApprovalDataModel> list){
        item_list = list;
        notifyDataSetChanged();

    }
    private void deleteSalesTable(String trasnId,String cusId) {
        SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
        SalesTransactionDeliveryHeaderTableAdapter.deletetrxnhdr();
        SalesTransactionDeliveryDetailTableAdapter.deletetrxndetail();
        AssignmentQtyTableAdapter.deletetempAssignmentData();
        LineItemDiscTableAdapter.deletePromoRangeData();
        QualificationQtyTableAdapter.deletetempAssignmentData();
        SalesHeaderEntry(trasnId,cusId);
    }
    private void SalesHeaderEntry(String transId,String cusId) {
        long pKey = 0;
        SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
        chmodel.setTransactionID(transId);
        chmodel.setCusId(cusId);
        chmodel.setUsrId(LoginSharedPref.getUsrId());
        pKey = SalesTransactionDeliveryHeaderTableAdapter.insertNewSalesHeader(chmodel);
//        PartialDeliveryApprovalHeaderTableAdapter.insertNewSalesHeader(chmodel);
    }
}


