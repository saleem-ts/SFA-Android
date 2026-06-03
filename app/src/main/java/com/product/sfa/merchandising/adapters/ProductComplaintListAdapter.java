package com.product.sfa.merchandising.adapters;


import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandising.customercomplaints.ProductComplaintListener;
import com.product.sfa.merchandising.customercomplaints.ProductSpecficComplaintActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerProdComplaintsDBModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.Serializable;
import java.util.ArrayList;


public class ProductComplaintListAdapter extends RecyclerView.Adapter<com.product.sfa.merchandising.adapters.ProductComplaintListAdapter.ViewHolderProduct> implements Serializable, CustomAlertDialog.OnAlertButtonClickListeners {


    private static final String TAG = "ProductComplaintListAdapter";
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }

    private Context cContext;
    private ArrayList<CustomerProdComplaintsDBModel> product_list = new ArrayList<>();
    ProductComplaintListener listener;
    String fromPage;

    public ProductComplaintListAdapter(Context cContext, ArrayList<CustomerProdComplaintsDBModel> product_list, String fromPage){
        this.cContext = cContext;
        this.product_list = product_list;
        this.listener = (ProductComplaintListener) cContext;
        this.fromPage = fromPage;
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }


    public static class ViewHolderProduct extends RecyclerView.ViewHolder{

        //TextView product_complaints, tv_product_ComplaintType;
        TextView tvRow1,tvRow2,tvRow3,tvBrand;
        RelativeLayout relDelete,relParent;
        public ViewHolderProduct(@NonNull View itemView) {
            super(itemView);

            tvRow1 = itemView.findViewById(R.id.tv_row1);
            tvRow2 = itemView.findViewById(R.id.tv_row2);
            tvRow3 = itemView.findViewById(R.id.tv_row3);
            tvBrand = itemView.findViewById(R.id.tv_row11);
            relDelete = itemView.findViewById(R.id.rel_delete_product_spec);
            relParent = itemView.findViewById(R.id.rel_pcomplaint_parent);

            relDelete.setVisibility(View.VISIBLE);
//            product_complaints = itemView.findViewById(R.id.tv_complaint_list_name);
//            tv_product_ComplaintType = itemView.findViewById(R.id.tv_complaint_list_type);
        }
    }

    @Override
    public com.product.sfa.merchandising.adapters.ProductComplaintListAdapter.ViewHolderProduct onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pcomplaints_list_cell, parent, false);
        return new com.product.sfa.merchandising.adapters.ProductComplaintListAdapter.ViewHolderProduct(view);
    }

    @Override
    public void onBindViewHolder(com.product.sfa.merchandising.adapters.ProductComplaintListAdapter.ViewHolderProduct holder, int position) {

        final CustomerProdComplaintsDBModel model = product_list.get(position);
//        holder.product_complaints.setText(model.getpComp_PrdName());
//        holder.tv_product_ComplaintType.setText(model.getpComp_Comp_Name());
        try {

            holder.tvRow1.setText(model.getSct_code());
            holder.tvBrand.setText(model.getBrd_Name());
            holder.tvRow2.setText(model.getpComp_PrdName());
            holder.tvRow3.setText(model.getCat_Name() + "  |  " + model.getSct_Name());
            holder.relDelete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.delete(position);
                }
            });
            holder.relParent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(cContext, ProductSpecficComplaintActivity.class);
                    intent.putExtra("prdID", model.getpComp_PrdID());
                    intent.putExtra("prdName", model.getpComp_PrdName());
                    intent.putExtra("sctCode", model.getSct_code());
                    intent.putExtra("brdName", model.getBrd_Name());
                    intent.putExtra("catName", model.getCat_Name());
                    intent.putExtra("sctName", model.getSct_Name());

                    intent.putExtra("pos", position);
                    intent.putExtra("isEdit", true);
                    intent.putExtra("date", model.getpComp_PrdDate());
                    intent.putExtra("code", model.getpComp_Batch_Code());
                    intent.putExtra("compltId", model.getpComp_Comp_ID());
                    intent.putExtra("remark", model.getpComp_Desc());
                    intent.putExtra("pkey", String.valueOf(model.getID()));
                    intent.putExtra("fromPage", fromPage);
//                ArrayList<CaptureImageMerchandisingArrayList> list = (ArrayList<CaptureImageMerchandisingArrayList>) model.getImgArrayList();
//                Bundle args = new Bundle();
//                args.putSerializable("image",(Serializable) model.getImgArrayList());
//                intent.putExtra("image",args);
                    //      intent.putExtra("image",(ArrayList<Bitmap>) model.getImageBitmap());
                    cContext.startActivity(intent);
                }
            });

            if (fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("kpi")) {
                holder.relDelete.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

    }


    @Override
    public int getItemViewType(int position) {
        return getViewType();
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public int getItemCount() {
        return product_list.size();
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
}
