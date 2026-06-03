package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.invoicelisting;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.common.internal.FallbackServiceBroker;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailsListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.restrictedbatch.RestrictedReturnBatchActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.restrictedserial.RestrictedReturnSerialActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.ItemDetailActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesActivity;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ItemListDataModel;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.ReturnRequestDetailActivity;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.ReturnRequestDetailAdapter;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.ReturnRequestDetailDataModel;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.batch.ReturnRequestBatchActivity;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.serial.ReturnRequestSerialActivity;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestWOInvoiceDetail.ScheduleReturnRequestWOInvoiceAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.ProductUomTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class RestrictedReturnInvceItemListingAdapter extends RecyclerView.Adapter<RestrictedReturnInvceItemListingAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<InvoiceListingDataModel> batch_list;
     String cusid,invid,invNumber,returntype,pagename;
    ProgressBar progressBar;
    Boolean isEditing = false;
    CollectionDetailsListener listener;
    public RestrictedReturnInvceItemListingAdapter(Context cContext, ArrayList<InvoiceListingDataModel> batch_list,String cusID,String invid,String invNumber,String pagename,String returntype) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.cusid = cusID;
        this.invid = invid;
        this.invNumber = invNumber;
        this.pagename = pagename;
        this.returntype = returntype;
        this.listener = (CollectionDetailsListener) cContext;
        progressBar=new ProgressBar(cContext);
        ReturnItemsTableAdapter.init(cContext);
        RouteItemsSelUOMTableAdapter.init(cContext);

    }

    @Override
    public RestrictedReturnInvceItemListingAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.restricted_return_invoice_item_adapter, parent, false);
        return new RestrictedReturnInvceItemListingAdapter.ViewHolderCustomer(view, new CustomTextWatcher());
    }

    @Override
    public void onBindViewHolder(ViewHolderCustomer holder, int position) {
        final InvoiceListingDataModel model = batch_list.get(position);
        try {
            holder.tvItemCode.setText(model.getPrd_code());
            holder.tvItemName.setText(model.getPrd_Name());
            holder.tvTransType.setText(model.getInd_TransType());
            holder.tvTransType.setVisibility(View.GONE);
            holder.tvHigherQty.setText(model.getHQty());
            holder.tvLowerQty.setText(model.getLQty());
            holder.etHQty.setText(model.getDel_hqty());
            holder.etLQty.setText(model.getDel_lqty());
            if (model.getHQty().equals("0")) {
                holder.tvHUom.setText("-");
            } else {
                holder.tvHUom.setText(model.getHUOM());
            }
            if (model.getLQty().equals("0")) {
                holder.tvLUom.setText("-");
            } else {
                holder.tvLUom.setText(model.getLUOM());
            }


//        byte[] Array = (model.getim());
//        if (Array != null && Array.length > 0) {
//            holder.tv_seperator_reason_image.setVisibility(View.VISIBLE);
//            holder.tv_val_perc_txt.setVisibility(View.VISIBLE);
//
//        }
//        else{
//            holder.tv_seperator_reason_image.setVisibility(View.GONE);
//            holder.tv_val_perc_txt.setVisibility(View.GONE);}
//
//
//        if (!model.getReasonCode().equals("0")){
//            holder.tv_reason_added.setVisibility(View.VISIBLE);
//        }
//        else{
//            holder.tv_reason_added.setVisibility(View.GONE);}
            if (model.getPrd_IsBatchItem().equals("Y")) {

                holder.tv_Batch.setVisibility(View.VISIBLE);
                holder.tv_Batch.setText(R.string.batch);
                holder.tv_Batch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));

            } else if (model.getPrd_IsBatchItem().equals("S")) {
                holder.tv_Batch.setVisibility(View.VISIBLE);
                holder.tv_Batch.setText(R.string.serial);
                holder.tv_Batch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
            } else {

                holder.tv_Batch.setVisibility(View.GONE);

            }
            if (batch_list.get(position).getPrd_WeighingItem().equals("Y")) {

                int decimalCount = 0;
                    String dCount = StartEndDayProcessSharedPref.getweighing_decimalcount();
                    if (dCount != null && !dCount.isEmpty()) {
                        decimalCount = Integer.parseInt(dCount);
                    }
                holder.etLQty.setInputType(InputType.TYPE_CLASS_NUMBER | decimalCount);
                holder.etHQty.setInputType(InputType.TYPE_CLASS_NUMBER | decimalCount);
            } else {
                holder.etLQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                holder.etHQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }
            if (model.getPrd_IsBatchItem().equals("Y") || model.getPrd_IsBatchItem().equals("S")) {
                holder.etHQty.setFocusable(false);
                holder.etHQty.setClickable(true);
                holder.etLQty.setFocusable(false);
                holder.etLQty.setClickable(true);
            } else {
                holder.etHQty.setFocusable(true);
                holder.etHQty.setFocusableInTouchMode(true);
                holder.etLQty.setFocusable(true);
                holder.etLQty.setFocusableInTouchMode(true);
            }
            if (model.getHQty().equals("0")) {
                holder.ll_higher.setEnabled(false);
                holder.ll_higher.setAlpha(0.5f);

            } else {
                holder.ivHplus.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (!progressBar.isShowing()) {
                            progressBar.show();
                        }
                        if (model.getPrd_IsBatchItem().equals("Y")) {
                            Intent intent;
                            intent = new Intent(cContext, RestrictedReturnInvoiceDetailBatchActivity.class);
                            intent.putExtra("ItemId", model.getPrd_ID());
                            intent.putExtra("ItemCode", model.getPrd_code());
                            intent.putExtra("ItemName", model.getPrd_Name());
                            intent.putExtra("item_image", model.getPrd_Image());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getPrd_IsBatchItem());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", model.getPrd_WeighingItem());
                            intent.putExtra("sysHuomName", model.getHUOM());
                            intent.putExtra("sysHuomId", model.getHUOM_ID());
                            intent.putExtra("sysHQty", holder.etHQty.getText().toString());
                            intent.putExtra("sysLuom", model.getLUOM());
                            intent.putExtra("sysLuomId", model.getLUOM_ID());
                            intent.putExtra("sysLQty", holder.etLQty.getText().toString());
                            if (model.getPrd_WeighingItem().equals("Y")) {
                                double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                double totalReqQty = (Double.parseDouble(model.getHQty())) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Double.parseDouble(model.getLQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            else {
                                int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                int totalReqQty = (Integer.parseInt(model.getHQty())) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Integer.parseInt(model.getLQty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            intent.putExtra("isPage", returntype);
                            intent.putExtra("vanStockHuom", model.getHUOM());
                            intent.putExtra("vanStockLuom", model.getLUOM());
                            intent.putExtra("vanStockHqty", model.getHQty());
                            intent.putExtra("vanStockLqty", model.getLQty());
                            intent.putExtra("totalCount", "");
                            intent.putExtra("totEnteredPc", "");
                            intent.putExtra("customerId", cusid);
                            intent.putExtra("payType", "");
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("mustsell", "");
                            intent.putExtra("promo", "");
                            intent.putExtra("linetotal", "0");
                            intent.putExtra("invoicenumber", invNumber);
                            intent.putExtra("higherprice", model.getHigherPrice());
                            intent.putExtra("lowerprice", model.getLowerPrice());
                            intent.putExtra("page", pagename);
                            intent.putExtra("Trans_type", model.getInd_TransType());
                            intent.putExtra("weighingitem", model.getPrd_WeighingItem());

                            //intent.putExtra("status",model.getStatus());
                            ((RestrictedReturnInvoiceItemListingActivity) cContext).startActivityForResult(intent, 1);

                            progressBar.dismiss();
                        } else if (model.getPrd_IsBatchItem().equals("S")) {
                            Intent intent;
                            intent = new Intent(cContext, RRInvoiceDetailSerialActivity.class);
                            intent.putExtra("ItemId", model.getPrd_ID());
                            intent.putExtra("ItemCode", model.getPrd_code());
                            intent.putExtra("ItemName", model.getPrd_Name());
                            intent.putExtra("item_image", model.getPrd_Image());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getPrd_IsBatchItem());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", model.getPrd_WeighingItem());
                            intent.putExtra("sysHuomName", model.getHUOM());
                            intent.putExtra("sysHuomId", model.getHUOM_ID());
                            intent.putExtra("sysHQty", holder.etHQty.getText().toString());
                            intent.putExtra("sysLuom", model.getLUOM());
                            intent.putExtra("sysLuomId", model.getLUOM_ID());
                            intent.putExtra("sysLQty", holder.etLQty.getText().toString());
                            if (model.getPrd_WeighingItem().equals("Y")) {
                                double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                double totalReqQty = (Double.parseDouble(model.getHQty())) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Double.parseDouble(model.getLQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            else {
                                int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                int totalReqQty = (Integer.parseInt(model.getHQty())) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Integer.parseInt(model.getLQty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            intent.putExtra("isPage", returntype);
                            intent.putExtra("vanStockHuom", model.getHUOM());
                            intent.putExtra("vanStockLuom", model.getLUOM());
                            intent.putExtra("vanStockHqty", model.getHQty());
                            intent.putExtra("vanStockLqty", model.getLQty());
                            intent.putExtra("totalCount", "");
                            intent.putExtra("totEnteredPc", "");
                            intent.putExtra("customerId", cusid);
                            intent.putExtra("payType", "");
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("mustsell", "");
                            intent.putExtra("promo", "");
                            intent.putExtra("linetotal", "0");
                            intent.putExtra("invoicenumber", invNumber);
                            intent.putExtra("higherprice", model.getHigherPrice());
                            intent.putExtra("lowerprice", model.getLowerPrice());
                            intent.putExtra("page", pagename);
                            intent.putExtra("Trans_type", model.getInd_TransType());

                            //intent.putExtra("status",model.getStatus());
                            ((RestrictedReturnInvoiceItemListingActivity) cContext).startActivityForResult(intent, 1);

                            progressBar.dismiss();
                        } else {
                            holder.ivHplus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                            holder.etHQty.clearFocus();
                            if (model.getPrd_WeighingItem().equals("N")) {
                                int currentQty = holder.etHQty.getText().length() > 0 ? Integer.parseInt(holder.etHQty.getText().toString()) : 0;
                                int maxQty = Integer.parseInt(model.getHQty());

                                if (currentQty < maxQty) {
                                    holder.etHQty.setText(String.valueOf(currentQty + 1));
                                    model.setDel_hqty(String.valueOf(currentQty + 1));
                                    listener.PlusPressed(position);
                                } else {
                                    holder.etHQty.setText(model.getHQty());
                                    model.setDel_hqty(model.getHQty());
                                }
                                progressBar.dismiss();

                            } else {
                                double currentQty = holder.etHQty.getText().length() > 0 ? safeParseDouble(holder.etHQty.getText().toString()) : 0;
                                double maxQty = safeParseDouble(model.getHQty());

                                if (currentQty < maxQty) {
                                    holder.etHQty.setText(String.valueOf(currentQty + 1));
                                    model.setDel_hqty(String.valueOf(currentQty + 1));
                                    listener.PlusPressed(position);
                                } else {
                                    holder.etHQty.setText(model.getHQty());
                                    model.setDel_hqty(model.getHQty());
                                }
                                progressBar.dismiss();
                            }
                        }
                    } // Reduced delay for a smoother effect
                });
            }
            if (model.getLQty().equals("0") || model.getLQty().equals("0.000")) {
                holder.ll_lower.setEnabled(false);
                holder.ll_lower.setAlpha(0.5f);
                holder.etLQty.setEnabled(false);

            } else {
                holder.ivLPlus.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                        if (!progressBar.isShowing()) {
                            progressBar.show();
                        }
                        if (model.getPrd_IsBatchItem().equals("Y")) {
                            Intent intent;
                            intent = new Intent(cContext, RestrictedReturnInvoiceDetailBatchActivity.class);
                            intent.putExtra("ItemId", model.getPrd_ID());
                            intent.putExtra("ItemCode", model.getPrd_code());
                            intent.putExtra("ItemName", model.getPrd_Name());
                            intent.putExtra("item_image", model.getPrd_Image());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getPrd_IsBatchItem());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", model.getPrd_WeighingItem());
                            intent.putExtra("sysHuomName", model.getHUOM());
                            intent.putExtra("sysHuomId", model.getHUOM_ID());
                            intent.putExtra("sysHQty", holder.etHQty.getText().toString());
                            intent.putExtra("sysLuom", model.getLUOM());
                            intent.putExtra("sysLuomId", model.getLUOM_ID());
                            intent.putExtra("sysLQty", holder.etLQty.getText().toString());
                            if (model.getPrd_WeighingItem().equals("Y")) {
                                double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                double totalReqQty = (Double.parseDouble(model.getHQty())) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Double.parseDouble(model.getLQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            else {
                                int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                int totalReqQty = (Integer.parseInt(model.getHQty())) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Integer.parseInt(model.getLQty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            intent.putExtra("isPage", returntype);
                            intent.putExtra("vanStockHuom", model.getHUOM());
                            intent.putExtra("vanStockLuom", model.getLUOM());
                            intent.putExtra("vanStockHqty", model.getHQty());
                            intent.putExtra("vanStockLqty", model.getLQty());
                            intent.putExtra("totalCount", "");
                            intent.putExtra("totEnteredPc", "");
                            intent.putExtra("customerId", cusid);
                            intent.putExtra("payType", "");
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("mustsell", "");
                            intent.putExtra("promo", "");
                            intent.putExtra("linetotal", "0");
                            intent.putExtra("invoicenumber", invNumber);
                            intent.putExtra("higherprice", model.getHigherPrice());
                            intent.putExtra("lowerprice", model.getLowerPrice());
                            intent.putExtra("page", pagename);
                            intent.putExtra("Trans_type", model.getInd_TransType());

                            //intent.putExtra("status",model.getStatus());
                            ((RestrictedReturnInvoiceItemListingActivity) cContext).startActivityForResult(intent, 1);

                            progressBar.dismiss();
                        } else if (model.getPrd_IsBatchItem().equals("S")) {
                            Intent intent;
                            intent = new Intent(cContext, RRInvoiceDetailSerialActivity.class);
                            intent.putExtra("ItemId", model.getPrd_ID());
                            intent.putExtra("ItemCode", model.getPrd_code());
                            intent.putExtra("ItemName", model.getPrd_Name());
                            intent.putExtra("item_image", model.getPrd_Image());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getPrd_IsBatchItem());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", model.getPrd_WeighingItem());
                            intent.putExtra("sysHuomName", model.getHUOM());
                            intent.putExtra("sysHuomId", model.getHUOM_ID());
                            intent.putExtra("sysHQty", holder.etHQty.getText().toString());
                            intent.putExtra("sysLuom", model.getLUOM());
                            intent.putExtra("sysLuomId", model.getLUOM_ID());
                            intent.putExtra("sysLQty", holder.etLQty.getText().toString());
                            if (model.getPrd_WeighingItem().equals("Y")) {
                                double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                double totalReqQty = (Double.parseDouble(model.getHQty())) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Double.parseDouble(model.getLQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            else {
                                int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                int totalReqQty = (Integer.parseInt(model.getHQty())) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Integer.parseInt(model.getLQty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            intent.putExtra("isPage", returntype);
                            intent.putExtra("vanStockHuom", model.getHUOM());
                            intent.putExtra("vanStockLuom", model.getLUOM());
                            intent.putExtra("vanStockHqty", model.getHQty());
                            intent.putExtra("vanStockLqty", model.getLQty());
                            intent.putExtra("totalCount", "");
                            intent.putExtra("totEnteredPc", "");
                            intent.putExtra("customerId", cusid);
                            intent.putExtra("payType", "");
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("mustsell", "");
                            intent.putExtra("promo", "");
                            intent.putExtra("linetotal", "0");
                            intent.putExtra("invoicenumber", invNumber);
                            intent.putExtra("higherprice", model.getHigherPrice());
                            intent.putExtra("lowerprice", model.getLowerPrice());
                            intent.putExtra("page", pagename);
                            intent.putExtra("Trans_type", model.getInd_TransType());

                            //intent.putExtra("status",model.getStatus());
                            ((RestrictedReturnInvoiceItemListingActivity) cContext).startActivityForResult(intent, 1);

                            progressBar.dismiss();
                        } else {
                            holder.ivLPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                            holder.etLQty.clearFocus();
                            if (model.getPrd_WeighingItem().equals("Y")) {
                                double currentQty = holder.etLQty.getText().length() > 0 ? safeParseDouble(holder.etLQty.getText().toString()) : 0;
                                double maxQty = safeParseDouble(model.getLQty());

                                if (currentQty < maxQty) {
                                    holder.etLQty.setText(String.valueOf(currentQty + 1));
                                    model.setDel_lqty(String.valueOf(currentQty + 1));
                                    listener.PlusPressed(position);
                                } else {
                                    holder.etLQty.setText(model.getLQty());
                                    model.setDel_lqty(model.getLQty());
                                }
                            } else {
                                int currentQty = holder.etLQty.getText().length() > 0 ? Integer.parseInt(holder.etLQty.getText().toString()) : 0;
                                int maxQty = Integer.parseInt(model.getLQty());

                                if (currentQty < maxQty) {
                                    holder.etLQty.setText(String.valueOf(currentQty + 1));
                                    model.setDel_lqty(String.valueOf(currentQty + 1));
                                    listener.PlusPressed(position);
                                } else {
                                    holder.etLQty.setText(model.getLQty());
                                    model.setDel_lqty(model.getLQty());
                                }
                            }
                        }
                        progressBar.dismiss();
                    } //


                });
            }
            if (model.getHQty().equals("0")) {
                holder.ll_higher.setEnabled(false);
                holder.ll_higher.setAlpha(0.5f);

            } else {
                holder.ivHMinus.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                        if (!progressBar.isShowing()) {
                            progressBar.show();
                        }
                        if (model.getPrd_IsBatchItem().equals("Y")) {
                            Intent intent;
                            intent = new Intent(cContext, RestrictedReturnInvoiceDetailBatchActivity.class);
                            intent.putExtra("ItemId", model.getPrd_ID());
                            intent.putExtra("ItemCode", model.getPrd_code());
                            intent.putExtra("ItemName", model.getPrd_Name());
                            intent.putExtra("item_image", model.getPrd_Image());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getPrd_IsBatchItem());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", model.getPrd_WeighingItem());
                            intent.putExtra("sysHuomName", model.getHUOM());
                            intent.putExtra("sysHuomId", model.getHUOM_ID());
                            intent.putExtra("sysHQty", holder.etHQty.getText().toString());
                            intent.putExtra("sysLuom", model.getLUOM());
                            intent.putExtra("sysLuomId", model.getLUOM_ID());
                            intent.putExtra("sysLQty", holder.etLQty.getText().toString());
                            if (model.getPrd_WeighingItem().equals("Y")) {
                                double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                double totalReqQty = (Double.parseDouble(model.getHQty())) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Double.parseDouble(model.getLQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            else {
                            int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                            int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                            int totalReqQty = (Integer.parseInt(model.getHQty())) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                    Integer.parseInt(model.getLQty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            intent.putExtra("isPage", returntype);
                            intent.putExtra("vanStockHuom", model.getHUOM());
                            intent.putExtra("vanStockLuom", model.getLUOM());
                            intent.putExtra("vanStockHqty", model.getHQty());
                            intent.putExtra("vanStockLqty", model.getLQty());
                            intent.putExtra("totalCount", "");
                            intent.putExtra("totEnteredPc", "");
                            intent.putExtra("customerId", cusid);
                            intent.putExtra("payType", "");
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("mustsell", "");
                            intent.putExtra("promo", "");
                            intent.putExtra("linetotal", "0");
                            intent.putExtra("invoicenumber", invNumber);
                            intent.putExtra("higherprice", model.getHigherPrice());
                            intent.putExtra("lowerprice", model.getLowerPrice());
                            intent.putExtra("page", pagename);
                            intent.putExtra("Trans_type", model.getInd_TransType());

                            //intent.putExtra("status",model.getStatus());
                            ((RestrictedReturnInvoiceItemListingActivity) cContext).startActivityForResult(intent, 1);

                            progressBar.dismiss();
                        } else if (model.getPrd_IsBatchItem().equals("S")) {
                            Intent intent;
                            intent = new Intent(cContext, RRInvoiceDetailSerialActivity.class);
                            intent.putExtra("ItemId", model.getPrd_ID());
                            intent.putExtra("ItemCode", model.getPrd_code());
                            intent.putExtra("ItemName", model.getPrd_Name());
                            intent.putExtra("item_image", model.getPrd_Image());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getPrd_IsBatchItem());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", model.getPrd_WeighingItem());
                            intent.putExtra("sysHuomName", model.getHUOM());
                            intent.putExtra("sysHuomId", model.getHUOM_ID());
                            intent.putExtra("sysHQty", holder.etHQty.getText().toString());
                            intent.putExtra("sysLuom", model.getLUOM());
                            intent.putExtra("sysLuomId", model.getLUOM_ID());
                            intent.putExtra("sysLQty", holder.etLQty.getText().toString());
                            if (model.getPrd_WeighingItem().equals("Y")) {
                                double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                double totalReqQty = (Double.parseDouble(model.getHQty())) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Double.parseDouble(model.getLQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            else {
                                int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                int totalReqQty = (Integer.parseInt(model.getHQty())) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Integer.parseInt(model.getLQty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            intent.putExtra("isPage", returntype);
                            intent.putExtra("vanStockHuom", model.getHUOM());
                            intent.putExtra("vanStockLuom", model.getLUOM());
                            intent.putExtra("vanStockHqty", model.getHQty());
                            intent.putExtra("vanStockLqty", model.getLQty());
                            intent.putExtra("totalCount", "");
                            intent.putExtra("totEnteredPc", "");
                            intent.putExtra("customerId", cusid);
                            intent.putExtra("payType", "");
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("mustsell", "");
                            intent.putExtra("promo", "");
                            intent.putExtra("linetotal", "0");
                            intent.putExtra("invoicenumber", invNumber);
                            intent.putExtra("higherprice", model.getHigherPrice());
                            intent.putExtra("lowerprice", model.getLowerPrice());
                            intent.putExtra("page", pagename);
                            intent.putExtra("Trans_type", model.getInd_TransType());

                            //intent.putExtra("status",model.getStatus());
                            ((RestrictedReturnInvoiceItemListingActivity) cContext).startActivityForResult(intent, 1);

                            progressBar.dismiss();
                        } else {
                            holder.ivHMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                            holder.etHQty.clearFocus();
                            if (model.getPrd_WeighingItem().equals("Y")) {
                                double currentQty = holder.etHQty.getText().length() > 0 ? safeParseDouble(holder.etHQty.getText().toString()) : 0;
                                double maxQty = safeParseDouble(model.getHQty());

                                if (currentQty > 0) {
                                    holder.etHQty.setText(String.valueOf(currentQty - 1));
                                    model.setDel_hqty(String.valueOf(currentQty - 1));
                                    listener.PlusPressed(position);
                                } else {
                                    holder.etHQty.setText("0");
                                    model.setDel_hqty("0");
                                }
                            } else {
                                int currentQty = holder.etHQty.getText().length() > 0 ? Integer.parseInt(holder.etHQty.getText().toString()) : 0;
                                int maxQty = Integer.parseInt(model.getHQty());

                                if (currentQty > 0) {
                                    holder.etHQty.setText(String.valueOf(currentQty - 1));
                                    model.setDel_hqty(String.valueOf(currentQty - 1));
                                    listener.PlusPressed(position);
                                } else {
                                    holder.etHQty.setText("0");
                                    model.setDel_hqty("0");
                                }
                            }
                        }
                        progressBar.dismiss();
                    } //


                });
            }
            if (model.getLQty().equals("0") || model.getLQty().equals("0.000")) {
                holder.ll_lower.setEnabled(false);
                holder.ll_lower.setAlpha(0.5f);
                holder.etLQty.setEnabled(false);


            } else {
                holder.ivLminus.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                        if (!progressBar.isShowing()) {
                            progressBar.show();
                        }
                        if (model.getPrd_IsBatchItem().equals("Y")) {
                            Intent intent;
                            intent = new Intent(cContext, RestrictedReturnInvoiceDetailBatchActivity.class);
                            intent.putExtra("ItemId", model.getPrd_ID());
                            intent.putExtra("ItemCode", model.getPrd_code());
                            intent.putExtra("ItemName", model.getPrd_Name());
                            intent.putExtra("item_image", model.getPrd_Image());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getPrd_IsBatchItem());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", model.getPrd_WeighingItem());
                            intent.putExtra("sysHuomName", model.getHUOM());
                            intent.putExtra("sysHuomId", model.getHUOM_ID());
                            intent.putExtra("sysHQty", holder.etHQty.getText().toString());
                            intent.putExtra("sysLuom", model.getLUOM());
                            intent.putExtra("sysLuomId", model.getLUOM_ID());
                            intent.putExtra("sysLQty", holder.etLQty.getText().toString());
                            if (model.getPrd_WeighingItem().equals("Y")) {
                                double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                double totalReqQty = (Double.parseDouble(model.getHQty())) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Double.parseDouble(model.getLQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            else {
                                int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                int totalReqQty = (Integer.parseInt(model.getHQty())) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Integer.parseInt(model.getLQty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            intent.putExtra("isPage", returntype);
                            intent.putExtra("vanStockHuom", model.getHUOM());
                            intent.putExtra("vanStockLuom", model.getLUOM());
                            intent.putExtra("vanStockHqty", model.getHQty());
                            intent.putExtra("vanStockLqty", model.getLQty());
                            intent.putExtra("totalCount", "");
                            intent.putExtra("totEnteredPc", "");
                            intent.putExtra("customerId", cusid);
                            intent.putExtra("payType", "");
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("mustsell", "");
                            intent.putExtra("promo", "");
                            intent.putExtra("linetotal", "0");
                            intent.putExtra("invoicenumber", invNumber);
                            intent.putExtra("higherprice", model.getHigherPrice());
                            intent.putExtra("lowerprice", model.getLowerPrice());
                            intent.putExtra("page", pagename);
                            intent.putExtra("Trans_type", model.getInd_TransType());

                            //intent.putExtra("status",model.getStatus());
                            ((RestrictedReturnInvoiceItemListingActivity) cContext).startActivityForResult(intent, 1);

                            progressBar.dismiss();
                        } else if (model.getPrd_IsBatchItem().equals("S")) {
                            Intent intent;
                            intent = new Intent(cContext, RRInvoiceDetailSerialActivity.class);
                            intent.putExtra("ItemId", model.getPrd_ID());
                            intent.putExtra("ItemCode", model.getPrd_code());
                            intent.putExtra("ItemName", model.getPrd_Name());
                            intent.putExtra("item_image", model.getPrd_Image());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getPrd_IsBatchItem());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", model.getPrd_WeighingItem());
                            intent.putExtra("sysHuomName", model.getHUOM());
                            intent.putExtra("sysHuomId", model.getHUOM_ID());
                            intent.putExtra("sysHQty", holder.etHQty.getText().toString());
                            intent.putExtra("sysLuom", model.getLUOM());
                            intent.putExtra("sysLuomId", model.getLUOM_ID());
                            intent.putExtra("sysLQty", holder.etLQty.getText().toString());
                            if (model.getPrd_WeighingItem().equals("Y")) {
                                double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                double totalReqQty = (Double.parseDouble(model.getHQty())) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Double.parseDouble(model.getLQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            else {
                                int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                int totalReqQty = (Integer.parseInt(model.getHQty())) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Integer.parseInt(model.getLQty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            intent.putExtra("isPage", returntype);
                            intent.putExtra("vanStockHuom", model.getHUOM());
                            intent.putExtra("vanStockLuom", model.getLUOM());
                            intent.putExtra("vanStockHqty", model.getHQty());
                            intent.putExtra("vanStockLqty", model.getLQty());
                            intent.putExtra("totalCount", "");
                            intent.putExtra("totEnteredPc", "");
                            intent.putExtra("customerId", cusid);
                            intent.putExtra("payType", "");
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("mustsell", "");
                            intent.putExtra("promo", "");
                            intent.putExtra("linetotal", "0");
                            intent.putExtra("invoicenumber", invNumber);
                            intent.putExtra("higherprice", model.getHigherPrice());
                            intent.putExtra("lowerprice", model.getLowerPrice());
                            intent.putExtra("page", pagename);
                            intent.putExtra("Trans_type", model.getInd_TransType());

                            //intent.putExtra("status",model.getStatus());
                            ((RestrictedReturnInvoiceItemListingActivity) cContext).startActivityForResult(intent, 1);

                            progressBar.dismiss();
                        } else {
                            holder.ivLminus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                            holder.etLQty.clearFocus();
                            if (model.getPrd_WeighingItem().equals("Y")) {
                                double currentQty = holder.etLQty.getText().length() > 0 ? safeParseDouble(holder.etLQty.getText().toString()) : 0;
                                double maxQty = safeParseDouble(model.getHQty());

                                if (currentQty > 0) {
                                    holder.etLQty.setText(String.valueOf(currentQty - 1));
                                    model.setDel_lqty(String.valueOf(currentQty - 1));
                                    listener.PlusPressed(position);
                                } else {
                                    holder.etLQty.setText("0");
                                    model.setDel_lqty("0");
                                }

                            } else {
                                int currentQty = holder.etLQty.getText().length() > 0 ? Integer.parseInt(holder.etLQty.getText().toString()) : 0;
                                int maxQty = Integer.parseInt(model.getHQty());

                                if (currentQty > 0) {
                                    holder.etLQty.setText(String.valueOf(currentQty - 1));
                                    model.setDel_lqty(String.valueOf(currentQty - 1));
                                    listener.PlusPressed(position);
                                } else {
                                    holder.etLQty.setText("0");
                                    model.setDel_lqty("0");
                                }
                            }
                        }
                        progressBar.dismiss();
                    } //


                });
            }
            if (model.getLQty().equals("0") || model.getLQty().equals("0.000")) {
                holder.ll_lower.setEnabled(false);
                holder.ll_lower.setAlpha(0.5f);
                holder.etLQty.setEnabled(false);


            } else {
                holder.etLQty.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (model.getPrd_IsBatchItem().equals("Y")) {
                            Intent intent;
                            intent = new Intent(cContext, RestrictedReturnInvoiceDetailBatchActivity.class);
                            intent.putExtra("ItemId", model.getPrd_ID());
                            intent.putExtra("ItemCode", model.getPrd_code());
                            intent.putExtra("ItemName", model.getPrd_Name());
                            intent.putExtra("item_image", model.getPrd_Image());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getPrd_IsBatchItem());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", model.getPrd_WeighingItem());
                            intent.putExtra("sysHuomName", model.getHUOM());
                            intent.putExtra("sysHuomId", model.getHUOM_ID());
                            intent.putExtra("sysHQty", holder.etHQty.getText().toString());
                            intent.putExtra("sysLuom", model.getLUOM());
                            intent.putExtra("sysLuomId", model.getLUOM_ID());
                            intent.putExtra("sysLQty", holder.etLQty.getText().toString());
                            if (model.getPrd_WeighingItem().equals("Y")) {
                                double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                double totalReqQty = (Double.parseDouble(model.getHQty())) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Double.parseDouble(model.getLQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            else {
                                int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                int totalReqQty = (Integer.parseInt(model.getHQty())) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Integer.parseInt(model.getLQty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            intent.putExtra("isPage", returntype);
                            intent.putExtra("vanStockHuom", model.getHUOM());
                            intent.putExtra("vanStockLuom", model.getLUOM());
                            intent.putExtra("vanStockHqty", model.getHQty());
                            intent.putExtra("vanStockLqty", model.getLQty());
                            intent.putExtra("totalCount", "");
                            intent.putExtra("totEnteredPc", "");
                            intent.putExtra("customerId", cusid);
                            intent.putExtra("payType", "");
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("mustsell", "");
                            intent.putExtra("promo", "");
                            intent.putExtra("linetotal", "0");
                            intent.putExtra("invoicenumber", invNumber);
                            intent.putExtra("higherprice", model.getHigherPrice());
                            intent.putExtra("lowerprice", model.getLowerPrice());
                            intent.putExtra("page", pagename);
                            intent.putExtra("Trans_type", model.getInd_TransType());

                            //intent.putExtra("status",model.getStatus());
                            ((RestrictedReturnInvoiceItemListingActivity) cContext).startActivityForResult(intent, 1);

                            progressBar.dismiss();
                        } else if (model.getPrd_IsBatchItem().equals("S")) {
                            Intent intent;
                            intent = new Intent(cContext, RRInvoiceDetailSerialActivity.class);
                            intent.putExtra("ItemId", model.getPrd_ID());
                            intent.putExtra("ItemCode", model.getPrd_code());
                            intent.putExtra("ItemName", model.getPrd_Name());
                            intent.putExtra("item_image", model.getPrd_Image());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getPrd_IsBatchItem());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", model.getPrd_WeighingItem());
                            intent.putExtra("sysHuomName", model.getHUOM());
                            intent.putExtra("sysHuomId", model.getHUOM_ID());
                            intent.putExtra("sysHQty", holder.etHQty.getText().toString());
                            intent.putExtra("sysLuom", model.getLUOM());
                            intent.putExtra("sysLuomId", model.getLUOM_ID());
                            intent.putExtra("sysLQty", holder.etLQty.getText().toString());
                            if (model.getPrd_WeighingItem().equals("Y")) {
                                double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                double totalReqQty = (Double.parseDouble(model.getHQty())) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Double.parseDouble(model.getLQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            else {
                                int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                int totalReqQty = (Integer.parseInt(model.getHQty())) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Integer.parseInt(model.getLQty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            intent.putExtra("isPage", returntype);
                            intent.putExtra("vanStockHuom", model.getHUOM());
                            intent.putExtra("vanStockLuom", model.getLUOM());
                            intent.putExtra("vanStockHqty", model.getHQty());
                            intent.putExtra("vanStockLqty", model.getLQty());
                            intent.putExtra("totalCount", "");
                            intent.putExtra("totEnteredPc", "");
                            intent.putExtra("customerId", cusid);
                            intent.putExtra("payType", "");
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("mustsell", "");
                            intent.putExtra("promo", "");
                            intent.putExtra("linetotal", "0");
                            intent.putExtra("invoicenumber", invNumber);
                            intent.putExtra("higherprice", model.getHigherPrice());
                            intent.putExtra("lowerprice", model.getLowerPrice());
                            intent.putExtra("page", pagename);
                            intent.putExtra("Trans_type", model.getInd_TransType());

                            //intent.putExtra("status",model.getStatus());
                            ((RestrictedReturnInvoiceItemListingActivity) cContext).startActivityForResult(intent, 1);

                            progressBar.dismiss();
                        } else {
                            holder.etLQty.getText().clear();

                        }

                    }
                });
            }
            if (model.getHQty().equals("0")) {
                holder.ll_higher.setEnabled(false);
                holder.ll_higher.setAlpha(0.5f);

            } else {
                holder.etHQty.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (model.getPrd_IsBatchItem().equals("Y")) {
                            Intent intent;
                            intent = new Intent(cContext, RestrictedReturnInvoiceDetailBatchActivity.class);
                            intent.putExtra("ItemId", model.getPrd_ID());
                            intent.putExtra("ItemCode", model.getPrd_code());
                            intent.putExtra("ItemName", model.getPrd_Name());
                            intent.putExtra("item_image", model.getPrd_Image());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getPrd_IsBatchItem());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", model.getPrd_WeighingItem());
                            intent.putExtra("sysHuomName", model.getHUOM());
                            intent.putExtra("sysHuomId", model.getHUOM_ID());
                            intent.putExtra("sysHQty", holder.etHQty.getText().toString());
                            intent.putExtra("sysLuom", model.getLUOM());
                            intent.putExtra("sysLuomId", model.getLUOM_ID());
                            intent.putExtra("sysLQty", holder.etLQty.getText().toString());
                            if (model.getPrd_WeighingItem().equals("Y")) {
                                double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                double totalReqQty = (Double.parseDouble(model.getHQty())) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Double.parseDouble(model.getLQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            else {
                                int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                int totalReqQty = (Integer.parseInt(model.getHQty())) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Integer.parseInt(model.getLQty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            intent.putExtra("isPage", returntype);
                            intent.putExtra("vanStockHuom", model.getHUOM());
                            intent.putExtra("vanStockLuom", model.getLUOM());
                            intent.putExtra("vanStockHqty", model.getHQty());
                            intent.putExtra("vanStockLqty", model.getLQty());
                            intent.putExtra("totalCount", "");
                            intent.putExtra("totEnteredPc", "");
                            intent.putExtra("customerId", cusid);
                            intent.putExtra("payType", "");
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("mustsell", "");
                            intent.putExtra("promo", "");
                            intent.putExtra("linetotal", "0");
                            intent.putExtra("invoicenumber", invNumber);
                            intent.putExtra("higherprice", model.getHigherPrice());
                            intent.putExtra("lowerprice", model.getLowerPrice());
                            intent.putExtra("page", pagename);
                            intent.putExtra("Trans_type", model.getInd_TransType());

                            //intent.putExtra("status",model.getStatus());
                            ((RestrictedReturnInvoiceItemListingActivity) cContext).startActivityForResult(intent, 1);

                            progressBar.dismiss();
                        } else if (model.getPrd_IsBatchItem().equals("S")) {
                            Intent intent;
                            intent = new Intent(cContext, RRInvoiceDetailSerialActivity.class);
                            intent.putExtra("ItemId", model.getPrd_ID());
                            intent.putExtra("ItemCode", model.getPrd_code());
                            intent.putExtra("ItemName", model.getPrd_Name());
                            intent.putExtra("item_image", model.getPrd_Image());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Type", model.getPrd_IsBatchItem());
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("dspId", "");
                            intent.putExtra("weighingItem", model.getPrd_WeighingItem());
                            intent.putExtra("sysHuomName", model.getHUOM());
                            intent.putExtra("sysHuomId", model.getHUOM_ID());
                            intent.putExtra("sysHQty", holder.etHQty.getText().toString());
                            intent.putExtra("sysLuom", model.getLUOM());
                            intent.putExtra("sysLuomId", model.getLUOM_ID());
                            intent.putExtra("sysLQty", holder.etLQty.getText().toString());
                            if (model.getPrd_WeighingItem().equals("Y")) {
                                double Huomupc = Double.parseDouble(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                double Luomupc = Double.parseDouble(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                double totalReqQty = (Double.parseDouble(model.getHQty())) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Double.parseDouble(model.getLQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            else {
                                int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(invNumber, model.getPrd_ID()));
                                int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(invNumber, model.getPrd_ID()));
                                int totalReqQty = (Integer.parseInt(model.getHQty())) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getHUOM_ID())) +
                                        Integer.parseInt(model.getLQty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(model.prd_ID, model.getLUOM_ID()));

                                intent.putExtra("lowerUpc", String.valueOf(Luomupc));
                                intent.putExtra("higherUpc", String.valueOf(Huomupc));
                                intent.putExtra("totalPiece", String.valueOf(totalReqQty));
                            }
                            intent.putExtra("isPage", returntype);
                            intent.putExtra("vanStockHuom", model.getHUOM());
                            intent.putExtra("vanStockLuom", model.getLUOM());
                            intent.putExtra("vanStockHqty", model.getHQty());
                            intent.putExtra("vanStockLqty", model.getLQty());
                            intent.putExtra("totalCount", "");
                            intent.putExtra("totEnteredPc", "");
                            intent.putExtra("customerId", cusid);
                            intent.putExtra("payType", "");
                            intent.putExtra("ApprovalStatus", "");
                            intent.putExtra("lineNumber", "");
                            intent.putExtra("reasonId", "0");
                            intent.putExtra("mustsell", "");
                            intent.putExtra("promo", "");
                            intent.putExtra("linetotal", "0");
                            intent.putExtra("invoicenumber", invNumber);
                            intent.putExtra("higherprice", model.getHigherPrice());
                            intent.putExtra("lowerprice", model.getLowerPrice());
                            intent.putExtra("page", pagename);
                            intent.putExtra("Trans_type", model.getInd_TransType());

                            //intent.putExtra("status",model.getStatus());
                            ((RestrictedReturnInvoiceItemListingActivity) cContext).startActivityForResult(intent, 1);

                            progressBar.dismiss();
                        } else {
                            holder.etHQty.getText().clear();

                        }

                    }
                });
            }
//        holder.etHQty.setOnTouchListener(new View.OnTouchListener() {
//            @Override
//            public boolean onTouch(View v, MotionEvent event) {
//                holder.etHQty.requestFocus();
//                return false;
//            }
//        });
//        holder.etLQty.setOnTouchListener(new View.OnTouchListener() {
//            @Override
//            public boolean onTouch(View v, MotionEvent event) {
//                holder.etLQty.requestFocus();
//                return false;
//            }
//        });

            holder.etHQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
                        holder.textWatcher.updatePosition(position, "case", holder.etHQty);
                        holder.etHQty.addTextChangedListener(holder.textWatcher);
                        isEditing = true;
                    } else {
                        holder.etHQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }
                }
            });
            holder.etLQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
                        holder.textWatcher.updatePosition(position, "piece", holder.etLQty);
                        holder.etLQty.addTextChangedListener(holder.textWatcher);
                        isEditing = true;
                    } else {
                        holder.etHQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }
                }
            });
            holder.etLQty.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    holder.etLQty.requestFocus();
                    return false;
                }
            });
            holder.etHQty.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    holder.etHQty.requestFocus();
                    return false;
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }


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
    public int getItemCount() {

        return batch_list.size();    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvItemCode,tvItemName,tv_Batch,tvHigherQty,tvLowerQty, tvHUom, tvLUom,tv_reason_added,tv_seperator_reason_image,tv_val_perc_txt, tvTransType;
        RelativeLayout rl_layout,rl_item;
        EditText etHQty, etLQty;
        LinearLayout llHPlus,llLPlus, llHMinus, llLMinus,ll_lower,ll_higher;
        ImageView ivHMinus, ivHplus, ivLminus, ivLPlus;
        public CustomTextWatcher textWatcher;

        public ViewHolderCustomer(View view, CustomTextWatcher watcher) {
            super(view);
            tv_Batch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            tvHigherQty = itemView.findViewById(R.id.tv_HQty_elg_qty);
            tvLowerQty = itemView.findViewById(R.id.tv_luom_elg_qty);
            tvHUom = itemView.findViewById(R.id.tv_Hqty_elg_qty);
            tvLUom = itemView.findViewById(R.id.tv_Huom_elg_qty);
            rl_layout = itemView.findViewById(R.id.rl_layout);
            rl_item = itemView.findViewById(R.id.rl_item);
            etHQty = itemView.findViewById(R.id.et_higher_qty);
            etLQty = itemView.findViewById(R.id.et_lower_qty);
            llHPlus = itemView.findViewById(R.id.li_plus_case_sales_adapter);
            llLPlus = itemView.findViewById(R.id.li_pc_plus_collection_detail_adapter);
            llHMinus = itemView.findViewById(R.id.li_minus_case_collection_detail_adapter);
            llLMinus = itemView.findViewById(R.id.li_pc_minus_collection_detail_adapter);
            ivHMinus = itemView.findViewById(R.id.iv_minus_case_collection_detail_adapter);
            ivLminus = itemView.findViewById(R.id.iv_pc_minus_collection_detail_adapter);
            ivHplus = itemView.findViewById(R.id.iv_plus_case_collection_detail_adapter);
            ivLPlus = itemView.findViewById(R.id.iv_pc_plus_collection_detail_adapter);
            tvTransType = itemView.findViewById(R.id.tv_trans_type_invoice_summary_adapter);
            tv_reason_added = itemView.findViewById(R.id.tv_reason_added);
            ll_lower = itemView.findViewById(R.id.ll_pc);
            ll_higher = itemView.findViewById(R.id.ll_cs);

            tv_reason_added = itemView.findViewById(R.id.tv_reason_added);
            tv_val_perc_txt = itemView.findViewById(R.id.tv_val_perc_txt);
            tv_seperator_reason_image = itemView.findViewById(R.id.tv_seperator_reason_image);
            this.textWatcher = watcher;



        }
    }
    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private int listPosition;
        long delay = 1000;
        private String tvFlag;
        long last_text_edit_time = 0;
        String strText = "";
        Handler handler = new Handler();
        private TextView tvTotal;
        private EditText etPieceQty;
        boolean isUserTyping = false;



        public void updatePosition(int position, String tvFlag,  EditText etPieceQty) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.tvTotal = tvTotal;
            this.etPieceQty = etPieceQty;

        }
        private boolean isEditing = true;


        @Override
        public void afterTextChanged(Editable s) {
            try {
                if (isEditing) {
                    strText = s.toString().trim();
                    if (batch_list.get(position).getPrd_WeighingItem().equals("N")) {
                        if (tvFlag.equals("case")) {
                            batch_list.get(position).setDel_hqty(strText);
                            if (batch_list.get(position).getDel_hqty().equals("")) {
                                batch_list.get(position).setDel_hqty("0");
                                listener.PlusPressed(position);
                            } else {
                                if (Integer.parseInt(batch_list.get(position).getHQty()) > Integer.parseInt(strText)) {
                                    batch_list.get(position).setDel_hqty(strText);
                                    listener.PlusPressed(position);
                                } else {
                                    batch_list.get(position).setDel_hqty(batch_list.get(position).getHQty());
                                    listener.PlusPressed(position);
                                }
                                listener.PlusPressed(position);
                            }

                        } else {
                            batch_list.get(position).setDel_lqty(strText);
                            if (batch_list.get(position).getDel_lqty().equals("")) {
                                batch_list.get(position).setDel_lqty("0");
                                listener.PlusPressed(position);
                            } else {
                                if (Integer.parseInt(batch_list.get(position).getLQty()) > Integer.parseInt(strText)) {
                                    batch_list.get(position).setDel_lqty(strText);
                                    listener.PlusPressed(position);
                                } else {
                                    batch_list.get(position).setDel_lqty(batch_list.get(position).getLQty());

                                    listener.PlusPressed(position);
                                }
                                listener.PlusPressed(position);
                            }

                        }
                    } else {
                        if (tvFlag.equals("piece")) {
                            double inputQty = safeParseDouble(strText);
                            batch_list.get(position).setDel_lqty(String.valueOf(inputQty));
                            if (batch_list.get(position).getDel_lqty().equals("")) {
                                batch_list.get(position).setDel_lqty("0");
                                listener.PlusPressed(position);
                                isEditing = false;

                            } else {
                                if (safeParseDouble(batch_list.get(position).getLQty()) > safeParseDouble(strText)) {
                                    batch_list.get(position).setDel_lqty(String.valueOf(inputQty));
                                    listener.PlusPressed(position);
                                    isEditing = false;

                                } else {
                                    batch_list.get(position).setDel_lqty(batch_list.get(position).getLQty());
                                    etPieceQty.setText(batch_list.get(position).getLQty());
                                    listener.PlusPressed(position);
                                    isEditing = false;

                                }
                                listener.PlusPressed(position);
                            }

                        } else {
                            batch_list.get(position).setDel_lqty(strText);
                            if (batch_list.get(position).getDel_lqty().equals("")) {
                                batch_list.get(position).setDel_lqty("0");
                                listener.PlusPressed(position);
                                isEditing = false;

                            } else {
                                if (safeParseDouble(batch_list.get(position).getLQty()) > safeParseDouble(strText)) {
                                    batch_list.get(position).setDel_lqty(strText);
                                    listener.PlusPressed(position);
                                    isEditing = false;
                                } else {
                                    batch_list.get(position).setDel_lqty(batch_list.get(position).getLQty());
                                    listener.PlusPressed(position);
                                    isEditing = false;

                                }
//                                listener.PlusPressed(position);
                            }

                        }
                    }
//                isEditing = false;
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
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            Log.d("piece", etPieceQty.toString());
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
//            handler.removeCallbacks(input_finish_checker);
//            handler.removeCallbacks(null);
            Log.d("piece", etPieceQty.toString());
        }

        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                    isEditing = false;
                }
            }
        };

    }
    private double safeParseDouble(String value) {
        if (value == null) return 0.0;
        value = value.trim();

        if (value.isEmpty() || value.equals(".") || value.equals("-")) {
            return 0.0;
        }

        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }


}
