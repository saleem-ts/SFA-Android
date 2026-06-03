package com.product.sfa.customer.customeroperation.salesjob;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.DocumentUpload.StampedDocumentImgCaptureActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryArrayList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ImageSignCopyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailAssignmentTableAdapterSL;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.AssignmentQtyDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.LineItemDiscDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class SalesJobHomeAdapter extends RecyclerView.Adapter<SalesJobHomeAdapter.ViewHolderItem> implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<SalesHeaderDataModel> invoiceList;
    SalesJobHomeListener listener;
    Animation fadeInAnimation;
    private ArrayList<AssignmentQtyDataModel> Assign_list = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> Assign_list_Disc = new ArrayList<>();
    private ArrayList<LineItemDiscDataModel> LineItem_list = new ArrayList<>();
    private ArrayList<InvoiceSummaryArrayList> summaryList = new ArrayList<>();

    public SalesJobHomeAdapter(Context cContext, ArrayList<SalesHeaderDataModel> invoiceList) {
        this.cContext = cContext;
        this.invoiceList = invoiceList;
        listener = (SalesJobHomeListener) cContext;
        ImageSignCopyTableAdapter.init(cContext);
        CustomerTableAdapter.init(cContext);
        PromotionDetailAssignmentTableAdapterSL.init(cContext);
        InvoiceDetailTableAdapter.init(cContext);
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);

    }

    @Override
    public SalesJobHomeAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.sales_job_home_adapter, parent, false);
        return new SalesJobHomeAdapter.ViewHolderItem(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(SalesJobHomeAdapter.@NonNull ViewHolderItem holder, int position) {

        SalesHeaderDataModel model = invoiceList.get(position);
        try {

            holder.tvInvoice.setText(model.getSaleNumber());
            holder.tvDate.setText(model.getTransactiobDate());
            holder.tvTime.setText(model.getTransactionTime() + "  |  " + model.getPayment_type());
            if (model.getVoidFlag().equals("0")) {
                holder.liDeleteMenu.setVisibility(View.VISIBLE);
                holder.tvVoidFlag.setText(R.string.Active);
                holder.tvVoidFlag.setTextColor(Color.parseColor("#33C81B"));

            } else {
                holder.liDeleteMenu.setVisibility(View.GONE);
                holder.tvVoidFlag.setText(R.string.Void);
                holder.tvVoidFlag.setTextColor(Color.parseColor("#F7350A"));
            }
            if("INV".equals(model.getDelNoteInvoiceType())){
                holder.tvInvoiceTag.setVisibility(View.VISIBLE);
                holder.tvDelnoteTag.setVisibility(View.INVISIBLE);
            }else if("DNS".equals(model.getDelNoteInvoiceType())){
                holder.tvDelnoteTag.setVisibility(View.VISIBLE);
                holder.tvInvoiceTag.setVisibility(View.INVISIBLE);
            }
            if(LoginSharedPref.getRouteType().equals("DL")) {
                if ("INV".equals(model.getDelNoteInvoiceType())) {
                    holder.tvInvoiceTag.setVisibility(View.VISIBLE);
                    holder.tvDelnoteTag.setVisibility(View.GONE);
                } else if ("DNS".equals(model.getDelNoteInvoiceType())) {
                    holder.tvDelnoteTag.setVisibility(View.VISIBLE);
                    holder.tvInvoiceTag.setVisibility(View.INVISIBLE);
                }

            }
            else{
                holder.tvInvoiceTag.setVisibility(View.GONE);
                holder.tvDelnoteTag.setVisibility(View.GONE);
            }

            holder.liDeleteMenu.setOnClickListener(v -> {
                holder.liDeleteMenu.startAnimation(fadeInAnimation);

                PopupMenu menuObject = new PopupMenu(cContext, v);
                CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(model.getCusId());

                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    if (cusData.getRcs_VoidEnableInsightCustomer().equals("Y")) {
                        if (model.getVoidFlag().equals("0")) {
                            //For Benchmark
                            menuObject.inflate(R.menu.invoice);
//                        menuObject.inflate(R.menu.invoicewithoutvoid);
                            MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                            SpannableString spanString = new SpannableString(menuItem.getTitle());
                            spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                            menuItem.setTitle(spanString);

                        }
                    } else {

                        menuObject.inflate(R.menu.invoicewithoutvoid);
                    }
                } else {
                    if (cusData.getRcs_VoidEnableInsightCustomer().equals("Y")) {
                        if (model.getVoidFlag().equals("0")) {
                            //For Benchmark
                            menuObject.inflate(R.menu.invoice2);
//                        menuObject.inflate(R.menu.invoiceprintwithoutvoid);
                            MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                            SpannableString spanString = new SpannableString(menuItem.getTitle());
                            spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                            menuItem.setTitle(spanString);

                        }
                    } else {
                        menuObject.inflate(R.menu.invoiceprintwithoutvoid);
                    }
                }

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.delete:


                                Assign_list.clear();
                                Assign_list = PromotionDetailAssignmentTableAdapterSL.getRestrictedPromotiondetails(String.valueOf(model.getpKey()));


                                Assign_list_Disc.clear();
                                Assign_list_Disc = PromotionDetailAssignmentTableAdapterSL.getRestrictedPromotiondetailsDisc(String.valueOf(model.getpKey()));
                                LineItemDiscTableAdapter.deletePromoRangeData();

                                if(Assign_list.size()>0 || Assign_list_Disc.size()>0 || isRbItem(String.valueOf(model.getpKey()))){
                                    listener.deleteOnlineInvoice(position, model.getSaleNumber());
                                }
                                else
                                {
                                    listener.deleteInvoice(position, model.getSaleNumber());
                                }
                                return true;
                            case R.id.pdf:
                                listener.viewPDFInvoice(position, model.getSaleNumber(),model.getDelNoteInvoiceType());
                                return true;
                            case R.id.document_upload:
                                //Intent intent = new Intent(cContext, VerifyDocumentsActivity.class);
                                //cContext.startActivity(intent);

                                Intent intent = new Intent(cContext, StampedDocumentImgCaptureActivity.class);
                                intent.putExtra("customer_id", model.getCusId());
                                intent.putExtra("transaction_id", model.getTransactionID());
                                intent.putExtra("dln_id", model.getSaleNumber());
                                intent.putExtra("fromPage", "customerOperation");
                                intent.putExtra("intentFlag", "DL");
                                cContext.startActivity(intent);
                                break;
                        }
                        return true;
                    }
                });
                menuObject.show();

            });
            // String imgUpload ="N" ;//= String.valueOf(ImageTableAdapter.getListforUploadedAllwithdlnid(model.getDlnID()));
            String imgUpload = String.valueOf(ImageSignCopyTableAdapter.getListforUploadedAllwithdlnid(model.getSaleNumber()));
            if (imgUpload.equals("N")) {
                holder.tvImgUpload.setText(" | "+cContext.getResources().getString(R.string.Signedcopy_attached));
            } else {
                holder.tvImgUpload.setText("");
            }

//        if(model.getVoidFlag().equals("1")){
//            holder.liDeleteMenu.setVisibility(View.GONE);
//        }
//        else  {
//            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
//                holder.liDeleteMenu.setOnClickListener(v -> {
//
//                    PopupMenu menuObject = new PopupMenu(cContext, v);
//                    if (model.getVoidFlag().equals("0")) {
//                        menuObject.inflate(R.menu.my_options_void_pdf);
//                        menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                            @Override
//                            public boolean onMenuItemClick(MenuItem item) {
//                                switch ((item.getItemId())) {
//                                    case R.id.delete:
//                                        listener.deleteInvoice(position, model.getSaleNumber());
//                                        return true;
//                                    case R.id.pdf:
//                                        listener.viewPDFInvoice(position, model.getSaleNumber());
//                                        return true;
//                                }
//                                return true;
//                            }
//                        });
//                    } else {
//                        menuObject.inflate(R.menu.my_options_void_menu);
//                        menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                            @Override
//                            public boolean onMenuItemClick(MenuItem item) {
//                                switch ((item.getItemId())) {
//                                    case R.id.pdf:
//                                        listener.viewPDFInvoice(position, model.getSaleNumber());
//                                        return true;
//                                }
//                                return true;
//                            }
//                        });
//                    }
//                    menuObject.show();
//                });
//            }
//            else {
//                holder.liDeleteMenu.setOnClickListener(v -> {
//
//                    PopupMenu menuObject = new PopupMenu(cContext, v);
//                    if (model.getVoidFlag().equals("0")) {
//                        menuObject.inflate(R.menu.my_options_menu_print_sales);
//                        menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                            @Override
//                            public boolean onMenuItemClick(MenuItem item) {
//                                switch ((item.getItemId())) {
//                                    case R.id.delete:
//                                        listener.deleteInvoice(position, model.getSaleNumber());
//                                        return true;
//                                    case R.id.pdf:
//                                        listener.viewPDFInvoice(position, model.getSaleNumber());
//                                        return true;
//                                }
//                                return true;
//                            }
//                        });
//                    } else {
//                        menuObject.inflate(R.menu.my_options_print_menu);
//                        menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                            @Override
//                            public boolean onMenuItemClick(MenuItem item) {
//                                switch ((item.getItemId())) {
//                                    case R.id.pdf:
//                                        listener.viewPDFInvoice(position, model.getSaleNumber());
//                                        return true;
//                                }
//                                return true;
//                            }
//                        });
//                    }
//                    menuObject.show();
//                });
//            }
//        }
            holder.rlInvoiceList.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, SalesDetailActivity.class);
                intent.putExtra("pKey", String.valueOf(model.getpKey()));
                intent.putExtra("customer_id", String.valueOf(model.getCusId()));
                intent.putExtra("voidFlag", String.valueOf(model.getVoidFlag()));
                intent.putExtra("vat", String.valueOf(model.getVat()));
                intent.putExtra("subtotal", String.valueOf(model.getSubTotal()));
                intent.putExtra("totalInvAmt", String.valueOf(model.getTotalInvoiceAmt()));
                intent.putExtra("totalSalesAmt", String.valueOf(model.getTotalSalesAmt()));
                intent.putExtra("totalGdRtnAmt", String.valueOf(model.getTotalGoodReturnAmt()));
                intent.putExtra("totalBdRtnAmt", String.valueOf(model.getTotalBadReturnAmt()));
                intent.putExtra("totalSalesVat", String.valueOf(model.getTotalSalesVatAmt()));
                intent.putExtra("totalGdRtnVat", String.valueOf(model.getTotalGoodReturnVatAmt()));
                intent.putExtra("totalBdRtnVat", String.valueOf(model.getTotalBadReturnVatAmt()));
                intent.putExtra("totalFreeSampleAmt", String.valueOf(model.getTotalFreeSampleAmt()));
                intent.putExtra("paymentType", String.valueOf(model.getPayment_type()));
                intent.putExtra("page", "invoiceAh");
                intent.putExtra("amountPaid", String.valueOf(model.getTotalAmoutPaid()));
                intent.putExtra("createdDate", String.valueOf(model.getCreatedDate()));
                intent.putExtra("salesNumber", String.valueOf(model.getSaleNumber()));
                intent.putExtra("transactionDate", String.valueOf(model.getTransactiobDate()));
                intent.putExtra("transactionTime", String.valueOf(model.getTransactionTime()));
                intent.putExtra("cusCode", String.valueOf(model.getCusCode()));
                intent.putExtra("cusName", String.valueOf(model.getCusName()));
                intent.putExtra("orderId", String.valueOf(model.getOrd_ID()));
                intent.putExtra("pos", String.valueOf(position));
                intent.putExtra("transaction_currency", String.valueOf(model.getTransactionCurrency()));
                intent.putExtra("transaction_currencyamt", String.valueOf(model.getTransaction_CurrencyAmt()));

                cContext.startActivity(intent);
            });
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


    public Boolean isRbItem(String id) {

        int count=InvoiceDetailTableAdapter.getInvoiceData(id);

        if (count > 0) {
            return true;
        }
        return false;

    }



    @Override
    public int getItemCount() {
        return invoiceList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvInvoice, tvDate, tvTime,tvVoidFlag,tvImgUpload,tvDelnoteTag,tvInvoiceTag;
        ImageView ivCancel;
        LinearLayout liDeleteMenu;
        RelativeLayout rlInvoiceList;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvInvoice = itemView.findViewById(R.id.tv_invoice_number_sales_job_home_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_sales_job_home_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_sales_job_home_adapter);
            liDeleteMenu = itemView.findViewById(R.id.li_edit_img_sales_adapter);
            rlInvoiceList = itemView.findViewById(R.id.rl_sales_job_home_adapter);
            tvVoidFlag = itemView.findViewById(R.id.tv_void_flag_sales_Adapter);
            tvImgUpload = itemView.findViewById(R.id.tv_payment_type);
            tvDelnoteTag= itemView.findViewById(R.id.tv_delnote);
            tvInvoiceTag = itemView.findViewById(R.id.tv_invoice_tag);

        }

    }
    public void updateList(ArrayList<SalesHeaderDataModel> list) {
        invoiceList = list;
        notifyDataSetChanged();

    }

}