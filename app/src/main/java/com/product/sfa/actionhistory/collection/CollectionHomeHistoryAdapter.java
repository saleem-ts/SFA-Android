package com.product.sfa.actionhistory.collection;

import androidx.recyclerview.widget.RecyclerView;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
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

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.actionhistory.collection.collectiondetails.CollectionDetailsHistoryActivity;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CollectionHomeHistoryAdapter extends RecyclerView.Adapter< CollectionHomeHistoryAdapter.ViewHolderCustomer> {


    private Context cContext;
    private ArrayList<CollectionHeaderDataModel> customer_list;
    CollectionListenerAH listener;
    String  pKeyGR = "0", pKeyBR = "0";
    private boolean okClicked = false;


    public CollectionHomeHistoryAdapter(Context cContext, ArrayList<CollectionHeaderDataModel> customer_list) {
        this.cContext = cContext;
        this.customer_list = customer_list;
        listener = (CollectionListenerAH) cContext;
    }
    @Override
    public CollectionHomeHistoryAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        LoadOutHeaderTableAdapter.init(cContext);
        LoadOutBadHeaderTableAdapter.init(cContext);
        LoadHeaderTableAdapter.init(cContext);
        StockTableAdapter.init(cContext);
        BadStockTableAdapter.init(cContext);
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.collection_home_history_adapter, parent, false);
        return new CollectionHomeHistoryAdapter.ViewHolderCustomer(view);


    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(CollectionHomeHistoryAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final CollectionHeaderDataModel model = customer_list.get(position);

        holder.customer_name.setText(model.getCustomer_name());
        holder.tvCusCode.setText(model.getCustomer_code());
        holder.transaction_id.setText(model.getClr_collection_number());
        holder.customer_date.setText(model.getCollection_date() + " - " +model.getCollection_time());
        if (model.getVoidFlag().equals("0")){
            holder.tvVoidFlag.setText(cContext.getResources().getString(R.string.Active));
            holder.tvVoidFlag.setTextColor(Color.parseColor("#33C81B"));
            holder.liEditImg.setVisibility(View.VISIBLE);

        }
        else{
            holder.tvVoidFlag.setText(cContext.getResources().getString(R.string.Void));
            holder.tvVoidFlag.setTextColor(Color.parseColor("#F7350A"));
            holder.liEditImg.setVisibility(View.GONE);
        }

        if (model.getType().equals("O")) {
            holder.tv_type_1.setText(cContext.getResources().getString(R.string.Order));
        }
        else
        {
            holder.tv_type_1.setText(cContext.getResources().getString(R.string.Quotation));
        }


//        if (model.getVoidFlag().equals("1")){
//            holder.liEditImg.setVisibility(View.GONE);
//        }
//        else {
//            if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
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
//
//                    menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                        @Override
//                        public boolean onMenuItemClick(MenuItem item) {
//                            switch ((item.getItemId())) {
//                                case R.id.pdf:
//                                    listener.viewPdf(position);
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
//
//                    menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                        @Override
//                        public boolean onMenuItemClick(MenuItem item) {
//                            switch ((item.getItemId())) {
//                                case R.id.pdf:
//                                    listener.viewPdf(position);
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

        //////////////////////
        holder.liEditImg.setOnClickListener(v -> {
//            PopupMenu menuObject = new PopupMenu(cContext, v);
            PopupMenu menuObject = new PopupMenu(holder.itemView.getContext(), v);
            CustomerDataModel cusData= CustomerTableAdapter.getSingleCustomerType(model.getCus_id());
            if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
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

                }
            }else {
                    menuObject.inflate(R.menu.my_options_void_menu);
                }
            }else {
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
                        menuObject.inflate(R.menu.my_options_print_menu);
                    }
//                    else if (((Integer.parseInt(pKeyGR) > 0 || StockList.size() <= 0) && (Integer.parseInt(pKeyBR) > 0 || BadStockList.size() <= 0))) {

                    else if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                            menuObject.inflate(R.menu.my_options_print_menu);
                    }
//                        else {
//                            menuObject.inflate(R.menu.my_options_menu_print_sales);
//                            MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
//                            SpannableString spanString = new SpannableString(menuItem.getTitle());
//                            spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
//                            menuItem.setTitle(spanString);
//                        }
//                    }
                    else {
                        menuObject.inflate(R.menu.my_options_menu_print_sales);
                        MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                        SpannableString spanString = new SpannableString(menuItem.getTitle());
                        spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                        menuItem.setTitle(spanString);
                    }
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
                        case R.id.pdf:
                            String isCustomerExits = CustomerVisitStatusTableAdapter.getCustomerExit(model.getCus_id());
                            if (isCustomerExits.equals("N")) {
                                Context context = holder.itemView.getContext();
                                // Show alert message for viewing PDF
                                showPdfAlert(context, position);


                             } else {
                                listener.viewPdf(position);
                                return true;
                             }
                            return false;

                            case R.id.delete:
                            listener.delete(position);
                            return true;
                    }
                    return true;
                }
                private void showPdfAlert(Context context, final int position) {

                    AlertDialog.Builder builder = new AlertDialog.Builder(context);
                    builder.setTitle(cContext.getResources().getString(R.string.View_pdf));
                    builder.setMessage(cContext.getResources().getString(R.string.please_do_customer_pdf));
                    builder.setPositiveButton(cContext.getResources().getString(R.string.ok), new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            // User clicked OK, proceed to view PDF
//                            listener.viewPdf(position);
                            okClicked = true;
                        }
                    });
                    builder.setNegativeButton(cContext.getResources().getString(R.string.cancel), null);
                    builder.setOnDismissListener(dialog -> {
                        // Return false only if OK was clicked
                        if (okClicked) {
                            okClicked = false; // Reset the flag for future dialogs
                            // Do something if needed
                        } else {
                            // Do nothing or handle Cancel click
                        }
                    });
                    builder.show();
                }
            });
            menuObject.show();
        });
        //////////////////////////////
        holder.rl_customer_detail.setOnClickListener(view -> {
            Intent intent = new Intent(cContext, CollectionDetailsHistoryActivity.class);
            intent.putExtra("pKey",String.valueOf(model.getpKey()));
            intent.putExtra("oty_id",String.valueOf(model.getOty_id()));
            intent.putExtra("customer_id",String.valueOf(model.getCus_id()));
            intent.putExtra("clr_id",String.valueOf(model.getClr_id()));
            intent.putExtra("clr_number",String.valueOf(model.getClr_collection_number()));
            intent.putExtra("paytype",String.valueOf(model.getPayment_type()));
            Loggable.d("coments"," " + model.getOrd_coll_remarks());
            intent.putExtra("vat",String.valueOf(model.getVat()));
            intent.putExtra("subTotal",String.valueOf(model.getSubTotal()));
            intent.putExtra("totalAmount",String.valueOf(model.getTotalAmount()));
            intent.putExtra("voidFlag",String.valueOf(model.getVoidFlag()));
            intent.putExtra("uploadStatus",String.valueOf(model.getUpdate_status()));
            intent.putExtra("createdDate",String.valueOf(model.getCreate_date()));
            intent.putExtra("pos", String.valueOf(position));
            intent.putExtra("page", "orderAh");
            cContext.startActivity(intent);
        });

    }

    @Override
    public int getItemCount() {
        return customer_list.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView customer_name,tvCusCode,tvVoidFlag;
        TextView transaction_id;
        TextView customer_date,tv_type_1;
        RelativeLayout rl_customer_detail;
        LinearLayout liEditImg;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            transaction_id = itemView.findViewById(R.id.tv_request_code_collection_home_history_adapter);
            customer_name = itemView.findViewById(R.id.tv_cus_name_collection_home_history_adapter);
            tvCusCode = itemView.findViewById(R.id.tv_cus_code_collection_home_history_adapter);
            customer_date = itemView.findViewById(R.id.tv_customer_date_collection_home_history_adapter);
            rl_customer_detail = itemView.findViewById(R.id.rl_collection_home_history_adapter);
            liEditImg = itemView.findViewById(R.id.li_edit_img_collection_home_history_adapter);
            tvVoidFlag = itemView.findViewById(R.id.tv_void_collection_home_history_adapter);
            tv_type_1 = itemView.findViewById(R.id.tv_type);
        }
    }

    public void updateList(ArrayList<CollectionHeaderDataModel> list) {
        customer_list = list;
        notifyDataSetChanged();

    }
}