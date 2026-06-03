package com.product.sfa.customer.customeroperation.customercoupon;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.SalesJobHomeListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.ImageSignCopyTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CustomerCouponAdapter extends RecyclerView.Adapter<CustomerCouponAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<CustomerCouponDatamodel> invoiceList;
    SalesJobHomeListener listener;
    Animation fadeInAnimation;


    public CustomerCouponAdapter(Context cContext, ArrayList<CustomerCouponDatamodel> invoiceList) {
        this.cContext = cContext;
        this.invoiceList = invoiceList;
//        listener = (SalesJobHomeListener) cContext;
        ImageSignCopyTableAdapter.init(cContext);
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);

    }
    @Override
    public CustomerCouponAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customer_coupon_adapter, parent, false);
        return new ViewHolderItem(view);


    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull CustomerCouponAdapter.ViewHolderItem holder, int position) {
        CustomerCouponDatamodel model = invoiceList.get(position);
        try {

            holder.tvInvoice.setText(model.getSalesID());
            holder.tvDate.setText(model.getDate());
            holder.tvTime.setText(model.getTime());
            holder.tvVoidFlag.setText(model.getStatus());
            holder.tvImgUpload.setText(model.getCredit());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public int getItemCount() {

        return invoiceList.size();

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvInvoice, tvDate, tvTime,tvVoidFlag,tvImgUpload;
        ImageView ivCancel;
        LinearLayout liDeleteMenu;
        RelativeLayout rlInvoiceList;

        public ViewHolderItem(View itemView) {
            super(itemView);

            tvInvoice = itemView.findViewById(R.id.tv_invoice_number_sales_job_home_adapter);
            tvDate = itemView.findViewById(R.id.tv_date_sales_job_home_adapter);
            tvTime = itemView.findViewById(R.id.tv_time_sales_job_home_adapter);
            liDeleteMenu = itemView.findViewById(R.id.li_edit_img_sales_adapter);
            rlInvoiceList = itemView.findViewById(R.id.rl_sales_job_home_adapter);
            tvVoidFlag = itemView.findViewById(R.id.tv_void_flag_sales_Adapter);
            tvImgUpload = itemView.findViewById(R.id.tv_payment_type);
        }
    }
}
