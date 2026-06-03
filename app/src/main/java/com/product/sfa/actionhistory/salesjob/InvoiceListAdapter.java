package com.product.sfa.actionhistory.salesjob;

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
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.salesjob.salesjobdetail.InvoiceDetailsActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class InvoiceListAdapter extends RecyclerView.Adapter<InvoiceListAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<SalesHeaderDataModel> invoiceList;
    AHSalesJobListener listener;
    String  pKeyGR = "0", pKeyBR = "0";


    public InvoiceListAdapter(Context cContext, ArrayList<SalesHeaderDataModel> invoiceList) {
        this.cContext = cContext;
        this.invoiceList = invoiceList;
        listener = (AHSalesJobListener) cContext;

    }
    @Override
    public InvoiceListAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        LoadOutHeaderTableAdapter.init(cContext);
        LoadOutBadHeaderTableAdapter.init(cContext);
        LoadHeaderTableAdapter.init(cContext);
        StockTableAdapter.init(cContext);
        BadStockTableAdapter.init(cContext);
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.invoice_list_adapter, parent, false);
        return new InvoiceListAdapter.ViewHolderItem(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(InvoiceListAdapter.@NonNull ViewHolderItem holder, int position) {

        SalesHeaderDataModel model = invoiceList.get(position);

        holder.tvInvoice.setText(model.getSaleNumber());
        holder.tvDate.setText(model.getTransactiobDate());
        holder.tvTime.setText(model.getTransactionTime());
        holder.tvCusCode.setText(model.getCusCode());
        holder.tvCusName.setText(model.getCusName());
        if (model.getVoidFlag().equals("0")){
            holder.tvVoidFlag.setText(cContext.getResources().getString(R.string.Active));
            holder.tvVoidFlag.setTextColor(Color.parseColor("#33C81B"));
            holder.liEditImg.setVisibility(View.VISIBLE);
        }
        else{
            holder.tvVoidFlag.setText(cContext.getResources().getString(R.string.Void));
            holder.tvVoidFlag.setTextColor(Color.parseColor("#F7350A"));
            holder.liEditImg.setVisibility(View.INVISIBLE);
        }
        if("INV".equals(model.getDelNoteInvoiceType())){
            holder.tvInvoiceTag.setVisibility(View.VISIBLE);
            holder.tvDelnoteTag.setVisibility(View.INVISIBLE);
        }else if("DNS".equals(model.getDelNoteInvoiceType())){
            holder.tvDelnoteTag.setVisibility(View.VISIBLE);
            holder.tvInvoiceTag.setVisibility(View.INVISIBLE);
        }

        holder.liEditImg.setOnClickListener(v -> {
            PopupMenu menuObject = new PopupMenu(cContext, v);
            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(model.getCusId());

            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                if (cusData.getRcs_VoidEnable().equals("Y"))
                {
                    if (model.getVoidFlag().equals("0")) {
                    /////////////////////////////////////////////////////
                    pKeyGR = LoadOutHeaderTableAdapter.getStatus();
                    pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();
                    ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
                    BadStockList = BadStockTableAdapter.getAllItems();
                    ArrayList<StockDataModel> StockList = new ArrayList<>();
                    //StockList = StockTableAdapter.getAllItems();
                    StockList = StockTableAdapter.getAllItemstock();
                    ArrayList<LoadHeaderDataModel> LoadList = new ArrayList<>();
                    LoadList = LoadHeaderTableAdapter.getAllLoadHeaderData();
                    //if (Integer.parseInt(pKeyGR) > 0 && Integer.parseInt(pKeyBR) > 0) {
                    if (Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0) {
                        menuObject.inflate(R.menu.my_options_void_menu);
                    } else if (((Integer.parseInt(pKeyGR) > 0 || StockList.size() <= 0) && (Integer.parseInt(pKeyBR) > 0 || BadStockList.size() <= 0))) {

                        if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                            menuObject.inflate(R.menu.my_options_void_menu);
                        } else {
                            menuObject.inflate(R.menu.my_options_void_pdf);
                            MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                            SpannableString spanString = new SpannableString(menuItem.getTitle());
                            spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                            menuItem.setTitle(spanString);

                        }
                    } else {
                        menuObject.inflate(R.menu.my_options_void_pdf);
                        MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                        SpannableString spanString = new SpannableString(menuItem.getTitle());
                        spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                        menuItem.setTitle(spanString);
                    }
                    ///////////////////////////////////////////////////////
//                    if(StartEndDayProcessSharedPref.getAppProcessComplete()){
//                        menuObject.inflate(R.menu.my_options_void_menu);
//                    }
//                    else {
//                        menuObject.inflate(R.menu.my_options_void_pdf);
//                    }
                }
            }
                else{
                    menuObject.inflate(R.menu.my_options_void_menu);
                }
            }else{
                if (cusData.getRcs_VoidEnable().equals("Y")) {
                    if (model.getVoidFlag().equals("0")) {


                        /////////////////////////////////////////////////////
                        pKeyGR = LoadOutHeaderTableAdapter.getStatus();
                        pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();
                        ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
                        BadStockList = BadStockTableAdapter.getAllItems();
                        ArrayList<StockDataModel> StockList = new ArrayList<>();
                        //StockList = StockTableAdapter.getAllItems();
                        StockList = StockTableAdapter.getAllItemstock();
                        ArrayList<LoadHeaderDataModel> LoadList = new ArrayList<>();
                        LoadList = LoadHeaderTableAdapter.getAllLoadHeaderData();
                        //if (Integer.parseInt(pKeyGR) > 0 && Integer.parseInt(pKeyBR) > 0) {
                        if (Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0) {
                            menuObject.inflate(R.menu.my_options_print_menu);
                        }
//                        else if (((Integer.parseInt(pKeyGR) > 0 || StockList.size() <= 0) && (Integer.parseInt(pKeyBR) > 0 || BadStockList.size() <= 0))) {

                        else if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                menuObject.inflate(R.menu.my_options_print_menu);
                        }
//                            else {
//                                //for benchmark
//                                //menuObject.inflate(R.menu.my_options_menu_print_sales);
//                                menuObject.inflate(R.menu.my_options_menu_print_upload);
//                            }
//                        }
                        else {
                            //for benchmark
                            menuObject.inflate(R.menu.my_options_menu_print_sales);
//                        menuObject.inflate(R.menu.my_options_menu_print_upload);
                            MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                            SpannableString spanString = new SpannableString(menuItem.getTitle());
                            spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                            menuItem.setTitle(spanString);
                        }
                        ///////////////////////////////////////////////////////
//                    if(StartEndDayProcessSharedPref.getAppProcessComplete()){
//                        menuObject.inflate(R.menu.my_options_print_menu);
//                    }
//                    else {
//                        menuObject.inflate(R.menu.my_options_menu_print_sales);
//                    }
                    }
                }else{
                    menuObject.inflate(R.menu.my_options_print_menu);
                }
            }

            // Hide the document_upload menu item
            MenuItem documentUploadItem = menuObject.getMenu().findItem(R.id.document_upload);
            documentUploadItem.setVisible(false);  // Hide the menu item

            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem item) {
                    switch ((item.getItemId())) {
                        case R.id.delete:
                            listener.delete(position);
                            return true;
                        case R.id.pdf:
                            listener.viewPDFInvoice(position, model.getSaleNumber(),model.getDelNoteInvoiceType());
                            return true;
                    }
                    return true;
                }
            });
            menuObject.show();

        });

//        if (model.getVoidFlag().equals("1")) {
//            holder.liEditImg.setVisibility(View.GONE);
//        }
//        else {
//
//            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
//                holder.liEditImg.setOnClickListener(v -> {
//
////
//                    PopupMenu menuObject = new PopupMenu(cContext, v);
//                    if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
//                        menuObject.inflate(R.menu.my_options_void_menu);
//                    } else {
//
//                        if (model.getVoidFlag().equals("0")) {
//                            menuObject.inflate(R.menu.my_options_void_pdf);
//                        } else {
//                            menuObject.inflate(R.menu.my_options_void_menu);
//                        }
//                    }
//                    //menuObject.inflate(R.menu.pdf_menu);
//                    menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                        @Override
//                        public boolean onMenuItemClick(MenuItem item) {
//                            switch ((item.getItemId())) {
//                                case R.id.pdf:
//                                    listener.viewPDFInvoice(position, model.getSaleNumber());
//                                    return true;
//                                case R.id.delete:
//                                    listener.delete(position);
//                                    return true;
//                            }
//                            return true;
//                        }
//                    });
//                    menuObject.show();
//                });
//            }
//           else {
//                holder.liEditImg.setOnClickListener(v -> {
//
////
//                    PopupMenu menuObject = new PopupMenu(cContext, v);
//                    if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
//                        menuObject.inflate(R.menu.my_options_print_menu);
//                    } else {
//
//                        if (model.getVoidFlag().equals("0")) {
//                            menuObject.inflate(R.menu.my_options_menu_print);
//                        } else {
//                            menuObject.inflate(R.menu.my_options_print_menu);
//                        }
//                    }
//                    //menuObject.inflate(R.menu.pdf_menu);
//                    menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                        @Override
//                        public boolean onMenuItemClick(MenuItem item) {
//                            switch ((item.getItemId())) {
//                                case R.id.pdf:
//                                    listener.viewPDFInvoice(position, model.getSaleNumber());
//                                    return true;
//                                case R.id.delete:
//                                    listener.delete(position);
//                                    return true;
//                            }
//                            return true;
//                        }
//                    });
//                    menuObject.show();
//                });
//            }
//        }

        holder.rlInvoiceList.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, InvoiceDetailsActivity.class);
            intent.putExtra("pKey",String.valueOf(model.getpKey()));
            intent.putExtra("customer_id",String.valueOf(model.getCusId()));
            intent.putExtra("voidFlag",String.valueOf(model.getVoidFlag()));
            intent.putExtra("vat",String.valueOf(model.getVat()));
            intent.putExtra("subtotal",String.valueOf(model.getSubTotal()));
            intent.putExtra("totalInvAmt",String.valueOf(model.getTotalInvoiceAmt()));
            intent.putExtra("totalSalesAmt",String.valueOf(model.getTotalSalesAmt()));
            intent.putExtra("totalGdRtnAmt",String.valueOf(model.getTotalGoodReturnAmt()));
            intent.putExtra("totalBdRtnAmt",String.valueOf(model.getTotalBadReturnAmt()));
            intent.putExtra("totalSalesVat",String.valueOf(model.getTotalSalesVatAmt()));
            intent.putExtra("totalGdRtnVat",String.valueOf(model.getTotalGoodReturnVatAmt()));
            intent.putExtra("totalBdRtnVat",String.valueOf(model.getTotalBadReturnVatAmt()));
            intent.putExtra("totalFreeSampleAmt",String.valueOf(model.getTotalFreeSampleAmt()));
            intent.putExtra("paymentType",String.valueOf(model.getPayment_type()));
            intent.putExtra("page","invoiceAh");
            intent.putExtra("amountPaid",String.valueOf(model.getTotalAmoutPaid()));
            intent.putExtra("createdDate",String.valueOf(model.getCreatedDate()));
            intent.putExtra("salesNumber",String.valueOf(model.getSaleNumber()));
            intent.putExtra("transactionDate",String.valueOf(model.getTransactiobDate()));
            intent.putExtra("transactionTime",String.valueOf(model.getTransactionTime()));
            intent.putExtra("cusCode",String.valueOf(model.getCusCode()));
            intent.putExtra("cusName",String.valueOf(model.getCusName()));
            intent.putExtra("orderId",String.valueOf(model.getOrd_ID()));
            intent.putExtra("pos", String.valueOf(position));
            intent.putExtra("LPONumber",String.valueOf(model.getLPO_NUMBER()));
            intent.putExtra("transCurrency",String.valueOf(model.getTransactionCurrency()));
            intent.putExtra("transAmt",String.valueOf(model.getTransactionAmt()));
            intent.putExtra("delNoteInvType",String.valueOf(model.getDelNoteInvoiceType()));

            cContext.startActivity(intent);
        });


    }


    @Override
    public int getItemCount() {
        return invoiceList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvInvoice, tvDate, tvTime,tvCusName,tvCusCode,tvVoidFlag,tvDelnoteTag,tvInvoiceTag;
        RelativeLayout rlInvoiceList;
        LinearLayout liEditImg;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvInvoice = itemView.findViewById(R.id.tv_invoice_number_invoice_list_adapter);
            tvCusName = itemView.findViewById(R.id.tv_customer_name_invoice_list_adapter);
            tvCusCode = itemView.findViewById(R.id.tv_cus_code_invoice_list_adapter);
            tvVoidFlag = itemView.findViewById(R.id.tv_void_invoice_list_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_invoice_list_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_invoice_list_adapter);
            rlInvoiceList = itemView.findViewById(R.id.rl_invoice_list_adapter);
            liEditImg = itemView.findViewById(R.id.li_edit_img_invoice_list_adapter);
            tvDelnoteTag= itemView.findViewById(R.id.tv_delnote);
            tvInvoiceTag = itemView.findViewById(R.id.tv_invoice_tag);

        }
    }
    public void updateList(ArrayList<SalesHeaderDataModel> list) {
        invoiceList = list;
        notifyDataSetChanged();

    }
}