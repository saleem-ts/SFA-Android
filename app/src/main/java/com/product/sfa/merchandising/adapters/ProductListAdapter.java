package com.product.sfa.merchandising.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandising.customercomplaints.ProductSpecficComplaintActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ProductListAdapter extends RecyclerView.Adapter<com.product.sfa.merchandising.adapters.ProductListAdapter.ViewHolderProduct> implements CustomAlertDialog.OnAlertButtonClickListeners{


    private static final String TAG = "ProductComplaintListAdapter";
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }

    private Context cContext;
    private ArrayList<CustomerItemDataModel> product_list = new ArrayList<>();
    String fromPage;
    LanguageManager languageManager;
    public ProductListAdapter(Context cContext, ArrayList<CustomerItemDataModel> product_list, String fromPage){
        this.cContext = cContext;
        this.product_list = product_list;
        this.fromPage = fromPage;
        languageManager = new LanguageManager(cContext);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }


    public static class ViewHolderProduct extends RecyclerView.ViewHolder{

        TextView tvRow1,tvRow2,tvRow3,tvBrand;
        RelativeLayout parent;

        public ViewHolderProduct(@NonNull View itemView) {
            super(itemView);

            tvRow1 = itemView.findViewById(R.id.tv_row1);
            tvRow2 = itemView.findViewById(R.id.tv_row2);
            tvRow3 = itemView.findViewById(R.id.tv_row3);
            tvBrand = itemView.findViewById(R.id.tv_row11);
            parent = itemView.findViewById(R.id.rel_pcomplaint_parent);
        }
    }

    @Override
    public com.product.sfa.merchandising.adapters.ProductListAdapter.ViewHolderProduct onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pcomplaints_list_cell, parent, false);
        return new com.product.sfa.merchandising.adapters.ProductListAdapter.ViewHolderProduct(view);
    }

    @Override
    public void onBindViewHolder(com.product.sfa.merchandising.adapters.ProductListAdapter.ViewHolderProduct holder, int position) {

        final CustomerItemDataModel model = product_list.get(position);
        try {
            if (languageManager.getLang().equals("en")) {
                holder.tvRow1.setText(model.getPrd_code());
                holder.tvBrand.setText(model.getBrdName());
                holder.tvRow2.setText(model.getItm_name());
                holder.tvRow3.setText(model.getCatName() + "  |  " + model.getSubCatName());
            } else {
                holder.tvRow1.setText(model.getPrd_code());
                holder.tvBrand.setText(model.getBrdNameArabic());
                holder.tvRow2.setText(model.getItm_name_arabic());
                holder.tvRow3.setText(model.getBrdNameArabic() + "  |  " + model.getSubCatNameArabic());
            }

            holder.parent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(cContext, ProductSpecficComplaintActivity.class);
                    intent.putExtra("prdID", model.getPrd_id());
                    intent.putExtra("sctCode", model.getPrd_code());
                    if (languageManager.getLang().equals("en")) {
                        intent.putExtra("prdName", model.getItm_name());
                        intent.putExtra("brdName", model.getBrdName());
                        intent.putExtra("catName", model.getCatName());
                        intent.putExtra("sctName", model.getSubCatName());
                    } else {
                        intent.putExtra("prdName", model.getItm_name_arabic());
                        intent.putExtra("brdName", model.getBrdNameArabic());
                        intent.putExtra("catName", model.getBrdNameArabic());
                        intent.putExtra("sctName", model.getSubCatNameArabic());
                    }

                    intent.putExtra("pos", -1);
                    intent.putExtra("isEdit", false);
                    intent.putExtra("date", "");
                    intent.putExtra("code", "");
                    intent.putExtra("compltId", "");
                    intent.putExtra("remark", "");
                    intent.putExtra("fromPage", fromPage);
                    cContext.startActivity(intent);
                    ((Activity) cContext).finish();

                }
            });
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

    public void updateList(ArrayList<CustomerItemDataModel> list) {
        product_list = list;
        notifyDataSetChanged();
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
