package com.product.sfa.actionhistory.arcollection;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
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

import com.product.sfa.actionhistory.arcollection.arcollectiondetails.ArCollectionDetailsHistoryActivity;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import java.util.ArrayList;
import java.util.Locale;

public class ArCollectionHomeHistoryAdapter extends RecyclerView.Adapter<ArCollectionHomeHistoryAdapter.ViewHolderCustomer> {


    private Context cContext;
    private ArrayList<ARCollectionHeaderDataModel> customer_list;
    AHArCollectionListener listener;
    String  pKeyGR = "0", pKeyBR = "0";




    public ArCollectionHomeHistoryAdapter(Context cContext, ArrayList<ARCollectionHeaderDataModel> customer_list) {
        this.cContext = cContext;
        this.customer_list = customer_list;
        listener = (AHArCollectionListener) cContext;
    }


    @NonNull
    @Override
    public ArCollectionHomeHistoryAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        LoadOutHeaderTableAdapter.init(cContext);
        LoadOutBadHeaderTableAdapter.init(cContext);
        LoadHeaderTableAdapter.init(cContext);
        StockTableAdapter.init(cContext);
        BadStockTableAdapter.init(cContext);
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ar_collection_home_history_adapter, parent, false);
        return new ArCollectionHomeHistoryAdapter.ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull ArCollectionHomeHistoryAdapter.ViewHolderCustomer holder, int position) {

        ARCollectionHeaderDataModel model = customer_list.get(position);
        holder.customer_name.setText(model.getCustomerName());
        holder.tvCusCode.setText(model.getCustomerCode());
        holder.transaction_id.setText(model.getArCollectionID());
        holder.tvPaymentModeSub.setText(model.getPaymentModeSubType());
        holder.tvPaymentMode.setText(model.getPaymentMode());
//        holder.tvCollectedAmt.setText(StartEndDayProcessSharedPref.getCurrency()+" " +String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getBaseAmt())));
        holder.tvCollectedAmt.setText(StartEndDayProcessSharedPref.getCurrency()+" " +String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getBaseAmt().replace(",",""))));
        if (model.getVoidFlag().equals("0")){
            holder.tvVoidFlag.setText(cContext.getResources().getString(R.string.Active));
            holder.tvVoidFlag.setTextColor(Color.parseColor("#33C81B"));

        }
        else{
            holder.tvVoidFlag.setText(cContext.getResources().getString(R.string.Void));
            holder.tvVoidFlag.setTextColor(Color.parseColor("#F7350A"));
            holder.liEditImg.setVisibility(View.INVISIBLE);
        }
        if(model.getPaymentMode().equals("C")) {
            holder.tvPaymentMode.setText(cContext.getResources().getString(R.string.Cash));
            holder.tvPaymentModeSub.setVisibility(View.VISIBLE);
            holder.tvDivider.setVisibility(View.VISIBLE);
        }
        else {
            holder.tvPaymentMode.setText(cContext.getResources().getString(R.string.Cheque));
            holder.tvPaymentModeSub.setVisibility(View.INVISIBLE);
            holder.tvDivider.setVisibility(View.INVISIBLE);
        }


        holder.liEditImg.setOnClickListener(v -> {
            PopupMenu menuObject = new PopupMenu(cContext, v);
            CustomerDataModel cusData= CustomerTableAdapter.getSingleCustomerType(model.getCusID());

            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                if (cusData.getRcs_VoidEnable().equals("Y")) {
                    if (model.getVoidFlag().equals("0")) {
                        pKeyGR = LoadOutHeaderTableAdapter.getStatus();
                        pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();
                        ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
                        BadStockList = BadStockTableAdapter.getAllItems();
                        ArrayList<StockDataModel> StockList = new ArrayList<>();
                        StockList = StockTableAdapter.getAllItemstock();
                        ArrayList<LoadHeaderDataModel> LoadList = new ArrayList<>();
                        LoadList = LoadHeaderTableAdapter.getAllLoadHeaderData();
                        if (Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0) {
                            menuObject.inflate(R.menu.my_options_void_menu);
                        } else if (((Integer.parseInt(pKeyGR) > 0 || StockList.size() <= 0) && (Integer.parseInt(pKeyBR) > 0 || BadStockList.size() <= 0))) {

                            if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                {
                                    menuObject.inflate(R.menu.my_options_void_menu);
                                    MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                                    SpannableString spanString = new SpannableString(menuItem.getTitle());
                                    spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                                    menuItem.setTitle(spanString);
                                    MenuItem doc = menuObject.getMenu().findItem(R.id.document_upload);
                                    doc.setVisible(false);

                                }

                            } else {
                                menuObject.inflate(R.menu.my_options_void_pdf);
                                MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                                SpannableString spanString = new SpannableString(menuItem.getTitle());
                                spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                                menuItem.setTitle(spanString);
                                MenuItem doc = menuObject.getMenu().findItem(R.id.document_upload);
                                doc.setVisible(false);

                            }
                        } else {
                            menuObject.inflate(R.menu.my_options_void_pdf);
                            MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                            SpannableString spanString = new SpannableString(menuItem.getTitle());
                            spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                            menuItem.setTitle(spanString);
                            MenuItem doc = menuObject.getMenu().findItem(R.id.document_upload);
                           doc.setVisible(false);
                        }
//                    if(StartEndDayProcessSharedPref.getAppProcessComplete()) {
//                        menuObject.inflate(R.menu.my_options_void_menu);
//                    }else {
//                        menuObject.inflate(R.menu.my_options_void_pdf);
                    }
                }else {
                        menuObject.inflate(R.menu.my_options_void_menu);
                    MenuItem doc = menuObject.getMenu().findItem(R.id.document_upload);
                    doc.setVisible(false);
                    }


            }else{
                if (cusData.getRcs_VoidEnable().equals("Y")) {

                    if (model.getVoidFlag().equals("0")) {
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
                            menuObject.inflate(R.menu.print_menu);
                        }
//                        else if (((Integer.parseInt(pKeyGR) > 0 || StockList.size() <= 0) && (Integer.parseInt(pKeyBR) > 0 || BadStockList.size() <= 0))) {

                        else if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                menuObject.inflate(R.menu.print_menu);
                        }
//                            else {
//                                menuObject.inflate(R.menu.my_options_menu_print_sales);
//                                MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
//                                SpannableString spanString = new SpannableString(menuItem.getTitle());
//                                spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
//                                menuItem.setTitle(spanString);
//                                MenuItem doc = menuObject.getMenu().findItem(R.id.document_upload);
//                                doc.setVisible(false);
//                            }
//                        }
                        else {
                            menuObject.inflate(R.menu.my_options_menu_print_sales);
                            MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                            SpannableString spanString = new SpannableString(menuItem.getTitle());
                            spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                            menuItem.setTitle(spanString);
                            MenuItem doc = menuObject.getMenu().findItem(R.id.document_upload);
                            doc.setVisible(false);
                        }
//                    if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
//                        menuObject.inflate(R.menu.print_menu);
//                    } else{
//                        menuObject.inflate(R.menu.my_options_menu_print_sales);
//                    }
                    }
                }else{
                    menuObject.inflate(R.menu.print_menu);
                    MenuItem doc = menuObject.getMenu().findItem(R.id.document_upload);
                    doc.setVisible(false);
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
                            listener.viewPdfArCollection(position, model.getArCollectionID());
                            return true;
                    }
                    return true;
                }
            });
            menuObject.show();
        });

//        if (model.getVoidFlag().equals("1")){
//            holder.liEditImg.setVisibility(View.GONE);
//        }
//        else{
//            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
//                holder.liEditImg.setOnClickListener(v -> {
//
//                    PopupMenu menuObject = new PopupMenu(cContext, v);
//                    if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
//                        menuObject.inflate(R.menu.my_options_void_menu);
//                    } else {
//
//                        if (model.getVoidFlag().equals("0")) {
//                            menuObject.inflate(R.menu.my_options_void_pdf);
//                        } else {
//                            holder.liEditImg.setVisibility(View.GONE);
//                        }
//                    }
//                    menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                        @Override
//                        public boolean onMenuItemClick(MenuItem item) {
//                            switch ((item.getItemId())) {
//                                case R.id.pdf:
//                                    listener.viewPdfArCollection(position, model.getArCollectionID());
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
//            else{
//                holder.liEditImg.setOnClickListener(v -> {
//
//                    PopupMenu menuObject = new PopupMenu(cContext, v);
//                    if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
//                        menuObject.inflate(R.menu.my_options_void_menu);
//                    } else {
//
//                        if (model.getVoidFlag().equals("0")) {
//                            menuObject.inflate(R.menu.my_options_menu_print_sales);
//                        } else {
//                            holder.liEditImg.setVisibility(View.GONE);
//                        }
//                    }
//                    menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                        @Override
//                        public boolean onMenuItemClick(MenuItem item) {
//                            switch ((item.getItemId())) {
//                                case R.id.pdf:
//                                    listener.viewPdfArCollection(position, model.getArCollectionID());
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



        holder.rl_customer_detail.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, ArCollectionDetailsHistoryActivity.class);
            intent.putExtra("pKey",String.valueOf(model.getpKey()));
            intent.putExtra("customer_id",String.valueOf(model.getCusID()));
            intent.putExtra("voidFlag",String.valueOf(model.getVoidFlag()));
            intent.putExtra("cus_name", model.getCustomerName());
            intent.putExtra("cus_name_arabic", model.getCustomerNameArabic());
            intent.putExtra("cus_code", model.getCustomerCode());
            intent.putExtra("transaction_id", model.getTransactionID());
            intent.putExtra("datetime", model.getCreatedDate());
            intent.putExtra("mode", model.getPaymentMode());
            intent.putExtra("bankname", model.getBankName());
            intent.putExtra("chequeno", model.getChequeNo());
            intent.putExtra("chequedate", model.getChequeDate());
            intent.putExtra("collectedamount", model.getTotalCollectedAmount());
            intent.putExtra("comment", model.getComment());
            intent.putExtra("uploadStatus", model.getStatus());
            intent.putExtra("createdDate", model.getCreatedDate());
            intent.putExtra("ArCollectionID", model.getArCollectionID());
            intent.putExtra("SubType", model.getPaymentModeSubType());
            intent.putExtra("pos", String.valueOf(position));
            Loggable.d("coments"," " + model.getComment());
            intent.putExtra("page", "arAh");
            intent.putExtra("baseAmount", model.getBaseAmt());
            intent.putExtra("selectedCurrency", model.getSelectedCurrency());
            cContext.startActivity(intent);
        });
        holder.customer_time.setVisibility(View.VISIBLE);
        DateTimeModel model2 = new DateTimeModel();
        model2.setValue(model.getCreatedDate());
        model2.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
        model2.setToFormat(DateTimeModel.DDMMMYYYY);
        holder.customer_date.setText(DateTimeUtils.parseTwoDateFormats(model2));
        String dateTime = DateTimeUtils.parseTwoDateFormats(model2);
        DateTimeModel model3 = new DateTimeModel();
        model3.setValue(model.getCreatedDate());
        model3.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
        model3.setToFormat(DateTimeModel.HH_MM);
        holder.customer_time.setText(" - " + DateTimeUtils.parseTwoDateFormats(model3));

    }

    @Override
    public int getItemCount() {
        return customer_list.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView customer_name,tvVoidFlag,tvCusCode,tvCollectedAmt;
        TextView transaction_id;
        TextView customer_date;
        TextView customer_time;
        RelativeLayout rl_customer_detail;
        LinearLayout liEditImg;
        TextView tvPaymentMode,tvPaymentModeSub,tvDivider;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            transaction_id = itemView.findViewById(R.id.tv_customer_id_loadin_history_adapter);
            customer_name = itemView.findViewById(R.id.tv_customer_name_loadin_history_adapter);
            tvCusCode = itemView.findViewById(R.id.tv_cus_code_collection_home_history_adapter);
            customer_date = itemView.findViewById(R.id.tv_customer_date_loadin_history_adapter);
            customer_time = itemView.findViewById(R.id.tv_customer_time_loadin_history_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_customer_detail_loadin_history_adapter);
            tvVoidFlag = itemView.findViewById(R.id.tv_void_loadin_history_adapter);
            liEditImg = itemView.findViewById(R.id.li_edit_img_loadin_history_adapter);
            tvPaymentMode = itemView.findViewById(R.id.tv_payment_mode_loadin_history_adapter);
            tvPaymentModeSub = itemView.findViewById(R.id.tv_payment_mode_sub_type_loadin_history_adapter);
            tvDivider = itemView.findViewById(R.id.tv_payment_mode_seprator_loadin_history_adapter);
            tvCollectedAmt = itemView.findViewById(R.id.tv_arr_number_ar_collection_home_adapter);

        }

    }

    public void updateList(ArrayList<ARCollectionHeaderDataModel> list) {
        customer_list = list;
        notifyDataSetChanged();

    }

}