package com.product.sfa.customer.customeroperation.advancepayment;

import android.content.Context;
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

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class AdvancePaymentHomeAdapter extends RecyclerView.Adapter<AdvancePaymentHomeAdapter.ViewHolderCustomer> implements  CustomAlertDialog.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<AdvancePaymentHomeArrayList> paymentList;
    private String cusid;
    AdvancePaymentListener listener;



    public AdvancePaymentHomeAdapter(Context cContext, ArrayList<AdvancePaymentHomeArrayList> paymentList,String cusid) {
        this.cContext = cContext;
        this.paymentList = paymentList;
        this.cusid=cusid;
        listener = (AdvancePaymentListener) cContext;
        CustomerTableAdapter.init(cContext);

    }
    @Override
    public AdvancePaymentHomeAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ar_collection_home_adapter, parent, false);
        return new AdvancePaymentHomeAdapter.ViewHolderCustomer(view);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(AdvancePaymentHomeAdapter.@NonNull ViewHolderCustomer holder, int position) {

        AdvancePaymentHomeArrayList model = paymentList.get(position);
        try {

            holder.tvAPNumber.setText(model.getApNumber());
            holder.tvAPDate.setText(model.getApDate());
            holder.tvAPTime.setText(model.getApTime());
            // holder.tvTotalAmount.setText(model.getTotalAmount());
            holder.tvTotalAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getTotalAmount())));


            if (model.getVoidFlag().equals("0")) {
                holder.tvVoidFlag.setText(R.string.Active);
                holder.tvVoidFlag.setTextColor(Color.parseColor("#33C81B"));
                holder.liDelete.setVisibility(View.VISIBLE);
            } else {
                holder.tvVoidFlag.setText(R.string.Void);
                holder.tvVoidFlag.setTextColor(Color.parseColor("#F7350A"));
                holder.liDelete.setVisibility(View.INVISIBLE);
            }


            holder.liDelete.setOnClickListener(v -> {
                CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(cusid);
                PopupMenu menuObject = new PopupMenu(cContext, v);
                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    if (cusData.getRcs_VoidEnableInsightCustomer().equals("Y")) {
                        if (model.getVoidFlag().equals("0")) {
                            menuObject.inflate(R.menu.my_options_void_pdf);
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
                                listener.deleteAdvPayment(position, model.getApNo());
                                return true;
                            case R.id.pdf:
                                listener.viewPdfAdvPayment(position, model.getApNo());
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
//        }
//        else {
//            holder.liDelete.setOnClickListener(v -> {
//                PopupMenu menuObject = new PopupMenu(cContext, v);
//                menuObject.inflate(R.menu.my_options_menu);
//                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                    @Override
//                    public boolean onMenuItemClick(MenuItem item) {
//                        switch ((item.getItemId())) {
//                            case R.id.delete:
//                                listener.deleteAdvPayment(position, model.getApNo());
//                                return true;
//                            case R.id.pdf:
//                                listener.viewPdfAdvPayment(position,model.getApNo());
//                                return true;
//                        }
//                        return true;
//                    }
//                });
//                menuObject.show();
//            });
//        }

    }


    @Override
    public int getItemCount() {
        return paymentList.size();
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

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvAPNumber, tvAPDate, tvAPTime,tvTotalAmount,tvVoidFlag;
        RelativeLayout rlAPHomeAdapter;
        LinearLayout liDelete;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);

            tvAPNumber = itemView.findViewById(R.id.tv_ar_number_ar_collection_home_adapter);
            tvAPDate = itemView.findViewById(R.id.tv_date_ar_collection_home_adapter);
            tvAPTime = itemView.findViewById(R.id.tv_time_ar_collection_home_adapter);
            tvTotalAmount = itemView.findViewById(R.id.tv_arrr_number_ar_collection_home_adapter);
            rlAPHomeAdapter = itemView.findViewById(R.id.rl_ar_collection_home_adapter);
            liDelete = itemView.findViewById(R.id.li_edit_img_ar_collection);
            tvVoidFlag = itemView.findViewById(R.id.tv_void_flag_ar_collection);

        }
    }

    public void updateList(ArrayList<AdvancePaymentHomeArrayList> list) {
        paymentList = list;
        notifyDataSetChanged();
    }
}