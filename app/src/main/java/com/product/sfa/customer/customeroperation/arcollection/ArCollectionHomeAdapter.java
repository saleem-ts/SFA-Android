package com.product.sfa.customer.customeroperation.arcollection;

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
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.ArDetailActivity;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.ArDetailNewActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class ArCollectionHomeAdapter extends RecyclerView.Adapter<ArCollectionHomeAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<ArCollectionHomeArrayList> collectionList;
    ArCollectionListener listener;
    String customer_id;





    public ArCollectionHomeAdapter(Context cContext, ArrayList<ArCollectionHomeArrayList> collectionList,String customer_id) {
        this.cContext = cContext;
        this.collectionList = collectionList;
        this.customer_id = customer_id;
        CustomerTableAdapter.init(cContext);
        listener = (ArCollectionListener) cContext;


    }

    @Override
    public ArCollectionHomeAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ar_collection_home_adapter, parent, false);
        return new ArCollectionHomeAdapter.ViewHolderCustomer(view);



    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(ArCollectionHomeAdapter.@NonNull ViewHolderCustomer holder, int position) {

        ArCollectionHomeArrayList model = collectionList.get(position);
        try {

            holder.tvArNumber.setText(model.getArNumber());
            holder.tvArDate.setText(model.getArDate());
            holder.tvArTime.setText(model.getArTime());
            holder.tvTotalAmount.setText(String.format(Locale.US, "%,." + model.getDecimalCount() + "f", Double.parseDouble(model.getTotalAmount())));

            holder.rlParent.setOnClickListener(view -> {
                Intent intent = new Intent(cContext, ArDetailActivity.class);
                intent.putExtra("pKey", String.valueOf(model.getpKey()));
//            intent.putExtra("customer_id",String.valueOf(model.getCusID()));
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("voidFlag", String.valueOf(model.getVoidFlag()));
                intent.putExtra("cus_name", CustomerTableAdapter.getCustomerNameFromID(customer_id));
                intent.putExtra("cus_name_arabic", CustomerTableAdapter.getSingleCustomerNameArabic(customer_id));
                intent.putExtra("cus_code", CustomerTableAdapter.getSingleCustomerCode(customer_id));
                intent.putExtra("transaction_id", model.getTransactionId());
                intent.putExtra("datetime", model.getArDate());
                intent.putExtra("mode", model.getPaymentMode());
                intent.putExtra("bankname", model.getBankName());
                intent.putExtra("chequeno", model.getChequeNo());
                intent.putExtra("chequedate", model.getChequeDate());
                intent.putExtra("collectedamount", model.getTotalCollectedAmount());
                intent.putExtra("comment", model.getComment());
                intent.putExtra("uploadStatus", model.getStatus());
                intent.putExtra("createdDate", model.getCreateddate());
                intent.putExtra("ArCollectionID", model.getArNumber());
                intent.putExtra("SubType", model.getPaymentModeSubType());
                intent.putExtra("pos", String.valueOf(position));
                intent.putExtra("selectedCurrency", model.getSelectedCurrency());
                intent.putExtra("baseAmount", model.getBaseamount());

//            intent.putExtra("page", "arAh");
                cContext.startActivity(intent);
            });
            //  holder.tvTotalAmount.setText(model.getTotalAmount());

//        if (model.getStatus().equals("1")) {
//            holder.liCancel.setVisibility(View.GONE);
//        } else {
//            holder.liCancel.setVisibility(View.VISIBLE);
//        }
//        holder.liCancel.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                listener.deleteArCollection(position,model.getArNo());
//            }
//        });
            if (model.getVoidFlag().equals("0")) {
                holder.liDelete.setVisibility(View.VISIBLE);
                holder.tvVoidFlag.setText(R.string.Active);
                holder.tvVoidFlag.setTextColor(Color.parseColor("#33C81B"));

            } else {
                holder.liDelete.setVisibility(View.GONE);
                holder.tvVoidFlag.setText(R.string.Void);
                holder.tvVoidFlag.setTextColor(Color.parseColor("#F7350A"));
            }

            holder.liDelete.setOnClickListener(v -> {
                PopupMenu menuObject = new PopupMenu(cContext, v);

                CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType((customer_id));


                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    if (cusData.getRcs_VoidEnableInsightCustomer().equals("Y")) {


                        if (model.getVoidFlag().equals("0")) {
                            //for benchmark

                            menuObject.inflate(R.menu.my_options_void_pdf);
//                            menuObject.inflate(R.menu.my_options_void_menu);
                            MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                            SpannableString spanString = new SpannableString(menuItem.getTitle());
                            spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                            menuItem.setTitle(spanString);
                            MenuItem doc = menuObject.getMenu().findItem(R.id.document_upload);
                            doc.setVisible(false);

                        }
                    } else {
                        menuObject.inflate(R.menu.my_options_void_menu);
                        MenuItem doc = menuObject.getMenu().findItem(R.id.document_upload);
                        doc.setVisible(false);
                    }
                } else {
                    if (cusData.getRcs_VoidEnableInsightCustomer().equals("Y")) {

                        if (model.getVoidFlag().equals("0")) {
                            //for benchmark
                            menuObject.inflate(R.menu.my_options_menu_print_sales);
                            MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                            SpannableString spanString = new SpannableString(menuItem.getTitle());
                            spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                            menuItem.setTitle(spanString);
                            MenuItem doc = menuObject.getMenu().findItem(R.id.document_upload);
                            doc.setVisible(false);

                        }
                    } else {
                        menuObject.inflate(R.menu.print_menu);
                        MenuItem doc = menuObject.getMenu().findItem(R.id.document_upload);
                        doc.setVisible(false);
                    }
                }

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.delete:
                                listener.deleteArCollection(position, model.getArNo());
                                return true;
                            case R.id.pdf:
                                listener.viewPdfArCollection(position, model.getArNo());
                                return true;
                        }
                        return true;
                    }
                });
                menuObject.show();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }


//        if (model.getVoidFlag().equals("1")){
//            holder.liDelete.setVisibility(View.GONE);
//
//        }
//        else {
//            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
//                holder.liDelete.setOnClickListener(v -> {
//
//                    if (model.getVoidFlag().equals("0")) {
//                        PopupMenu menuObject = new PopupMenu(cContext, v);
//                        menuObject.inflate(R.menu.my_options_void_pdf);
//                        menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                            @Override
//                            public boolean onMenuItemClick(MenuItem item) {
//                                switch ((item.getItemId())) {
//                                    case R.id.delete:
//                                        listener.deleteArCollection(position, model.getArNo());
//                                        return true;
//                                    case R.id.pdf:
//                                        listener.viewPdfArCollection(position, model.getArNo());
//                                        return true;
//                                }
//                                return true;
//                            }
//                        });
//                        menuObject.show();
//                    } else {
//                        PopupMenu menuObject = new PopupMenu(cContext, v);
//                        menuObject.inflate(R.menu.my_options_void_menu);
//                        menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                            @Override
//                            public boolean onMenuItemClick(MenuItem item) {
//                                switch ((item.getItemId())) {
//                                    case R.id.pdf:
//                                        listener.viewPdfArCollection(position, model.getArNo());
//                                        return true;
//                                }
//                                return true;
//                            }
//                        });
//                        menuObject.show();
//                    }
//                });
//            }
//            else {
//                holder.liDelete.setOnClickListener(v -> {
//
//                    if (model.getVoidFlag().equals("0")) {
//                        PopupMenu menuObject = new PopupMenu(cContext, v);
//                        menuObject.inflate(R.menu.my_options_menu_print_sales);
//                        menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                            @Override
//                            public boolean onMenuItemClick(MenuItem item) {
//                                switch ((item.getItemId())) {
//                                    case R.id.delete:
//                                        listener.deleteArCollection(position, model.getArNo());
//                                        return true;
//                                    case R.id.pdf:
//                                        listener.viewPdfArCollection(position, model.getArNo());
//                                        return true;
//                                }
//                                return true;
//                            }
//                        });
//                        menuObject.show();
//                    } else {
//                        PopupMenu menuObject = new PopupMenu(cContext, v);
//                        menuObject.inflate(R.menu.my_options_void_menu);
//                        menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                            @Override
//                            public boolean onMenuItemClick(MenuItem item) {
//                                switch ((item.getItemId())) {
//                                    case R.id.pdf:
//                                        listener.viewPdfArCollection(position, model.getArNo());
//                                        return true;
//                                }
//                                return true;
//                            }
//                        });
//                        menuObject.show();
//                    }
//                });
//            }
//        }


    }


    @Override
    public int getItemCount() {
        return collectionList.size();
    }
    private void showAlertDialog (String title, String description, String postiveBtn, String negtiveBtn, String tag){

        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) cContext)
                .isCancelable(false)
                .show();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvArNumber, tvArDate, tvArTime,tvTotalAmount,tvVoidFlag;
        RelativeLayout rlArHomeAdapter,rlParent;
        LinearLayout liDelete;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvArNumber = itemView.findViewById(R.id.tv_ar_number_ar_collection_home_adapter);
            tvArDate = itemView.findViewById(R.id.tv_date_ar_collection_home_adapter);
            tvArTime = itemView.findViewById(R.id.tv_time_ar_collection_home_adapter);
            tvTotalAmount = itemView.findViewById(R.id.tv_arr_number_ar_collection_home_adapter);
            rlArHomeAdapter = itemView.findViewById(R.id.rl_ar_collection_home_adapter);
            liDelete = itemView.findViewById(R.id.li_edit_img_ar_collection);
            tvVoidFlag = itemView.findViewById(R.id.tv_void_flag_ar_collection);
            rlParent = itemView.findViewById(R.id.rl_parent);

        }
    }

    public void updateList(ArrayList<ArCollectionHomeArrayList> list) {
        collectionList = list;
        notifyDataSetChanged();
    }
}