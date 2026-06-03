package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandising.ItemPricing.PriceChangeDataModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PriceChangeReturnAdapter  extends RecyclerView.Adapter<PriceChangeReturnAdapter.ViewHolderItem> implements
        CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<PriceChangeDataModel> item_list;
    String caseQty,pieceQty,higherUom,lowerUom;


    public PriceChangeReturnAdapter(Context cContext, ArrayList<PriceChangeDataModel> item_list, String caseQty, String pieceQty, String higherUom, String lowerUom) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.caseQty = caseQty;
        this.pieceQty = pieceQty;
        this.higherUom = higherUom;
        this.lowerUom = lowerUom;


    }

    @Override
    public PriceChangeReturnAdapter.ViewHolderItem onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_return_price_change, parent, false);
        return new PriceChangeReturnAdapter.ViewHolderItem(view);
    }
    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(PriceChangeReturnAdapter.ViewHolderItem holder, int position) {
        PriceChangeDataModel model = item_list.get(position);
        try {
            holder.tvUomName.setText(model.getUomName() + "(" + model.getUomUpc() + ")");
            holder.tvStdPrice.setText(model.getStdPrice());
            holder.tvSpclPrice.setText(model.getReturnPrice());
            holder.tvPriceRange.setText(model.getPriceRange());
//        if(model.getUpdatePrice().equals("0.00")){
//            holder.etUpdatePrice.setText("");
//        }
//        else {
            holder.etUpdatePrice.setText(model.getUpdatePrice());
            //}
            holder.etUpdatePrice.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    if (holder.etUpdatePrice.getText().length() > 0) {
                        model.setUpdatePrice(String.valueOf(editable));
                    } else {
                        model.setUpdatePrice("");
                        //model.setUpdatePrice(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble("0")));
                    }

                }

            });
            if ((Double.parseDouble(caseQty) > 0 && higherUom.equals(model.getUomId()))) {
                holder.tvUomName.setVisibility(View.VISIBLE);
                holder.tvStdPrice.setVisibility(View.VISIBLE);
                holder.tvSpclPrice.setVisibility(View.VISIBLE);
                holder.tvPriceRange.setVisibility(View.VISIBLE);
                holder.cvEditPrice.setVisibility(View.VISIBLE);
            } else if ((Double.parseDouble(pieceQty) > 0 && lowerUom.equals(model.getUomId()))) {
                holder.tvUomName.setVisibility(View.VISIBLE);
                holder.tvStdPrice.setVisibility(View.VISIBLE);
                holder.tvSpclPrice.setVisibility(View.VISIBLE);
                holder.tvPriceRange.setVisibility(View.VISIBLE);
                holder.cvEditPrice.setVisibility(View.VISIBLE);
            } else {
                if (Double.parseDouble(model.getReturnPrice()) == Double.parseDouble(model.getUpdatePrice())) {
                    holder.tvUomName.setVisibility(View.GONE);
                    holder.tvStdPrice.setVisibility(View.GONE);
                    holder.tvSpclPrice.setVisibility(View.GONE);
                    holder.tvPriceRange.setVisibility(View.GONE);
                    holder.cvEditPrice.setVisibility(View.GONE);
                } else {
                    holder.tvUomName.setVisibility(View.VISIBLE);
                    holder.tvStdPrice.setVisibility(View.VISIBLE);
                    holder.tvSpclPrice.setVisibility(View.VISIBLE);
                    holder.tvPriceRange.setVisibility(View.VISIBLE);
                    holder.cvEditPrice.setVisibility(View.VISIBLE);
                }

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
    public int getItemCount() {
        return item_list.size();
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvUomName, tvStdPrice, tvSpclPrice, tvPriceRange;
        EditText etUpdatePrice;
        CardView cvEditPrice;


        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);

            tvUomName = itemView.findViewById(R.id.tv_cs);
            tvStdPrice = itemView.findViewById(R.id.tv_cs_std_price);
            tvSpclPrice = itemView.findViewById(R.id.tv_cs_spcl_price);
            tvPriceRange = itemView.findViewById(R.id.tv_cs_price_range);
            etUpdatePrice = itemView.findViewById(R.id.et_cs_update_price);
            cvEditPrice = itemView.findViewById(R.id.cv_edit_price);

        }
    }
}
