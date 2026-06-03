package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesitemlist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;

import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class SalesItemListAdapter extends RecyclerView.Adapter<SalesItemListAdapter.ViewHolderCustomer> implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private Context cContext;
    private ArrayList<SalesDetailDataModel> loadList;


    public SalesItemListAdapter(Context cContext, ArrayList<SalesDetailDataModel> loadList) {
        this.cContext = cContext;
        this.loadList = loadList;
        ItemsUOMTableAdapter.init(cContext);
    }

    @Override
    public SalesItemListAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.sales_request_detail_adapter_list, parent, false);
        return new SalesItemListAdapter.ViewHolderCustomer(view);


    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {
        final SalesDetailDataModel model = loadList.get(position);
        try {

            holder.tvItemName.setText(model.getItm_name());
            holder.tvItemCode.setText(model.getItm_code());
            holder.tvCaseQty.setText(model.getCaseQty());
            holder.tvPieceQty.setText(model.getPieceQty());
            holder.tvCaseUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getSelectedHigherUom()));
            holder.tvPieceUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getSelectedLowerUom()));
            if (model.getSelectedHigherUom().equals("0")) {
                holder.tvCaseUom.setText("-");
            }

            if (model.getSelectedLowerUom().equals("0")) {
                holder.tvPieceUom.setText("-");
            }
            if (model.getSpec().equals("Y")) {

                holder.tvbatch.setVisibility(View.VISIBLE);
                holder.tvbatch.setText(R.string.batch);
                holder.tvbatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));

            } else if (model.getSpec().equals("S")) {
                holder.tvbatch.setVisibility(View.VISIBLE);
                holder.tvbatch.setText(R.string.serial);
                holder.tvbatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
            } else {

                holder.tvbatch.setVisibility(View.GONE);

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public int getItemCount() {

        return loadList.size();
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvItemName, tvItemCode, tvCaseQty, tvPieceQty, tvCaseUom, tvPieceUom,tvbatch;
        RelativeLayout rl_load_request_detail;

        public ViewHolderCustomer(View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tv_item_ah_load_request_detail);

            tvCaseQty = itemView.findViewById(R.id.tv_case_qty_ah_load_request_detail);
            tvbatch = itemView.findViewById(R.id.tv_batch_serial_sales_details_adapter);
            tvCaseUom = itemView.findViewById(R.id.tv_cs_ah_load_request_detail);
            tvPieceQty = itemView.findViewById(R.id.tv_pc_qty_ah_load_request_detail);
            tvPieceUom = itemView.findViewById(R.id.tv_pc_ah_load_request_detail);
            tvItemCode = itemView.findViewById(R.id.tv_Item_code_Load_request_adapter);
            rl_load_request_detail = itemView.findViewById(R.id.rl_ah_load_request_detail_adapter);

        }
    }

    public void updateList(ArrayList<SalesDetailDataModel> list) {
        loadList = list;
        notifyDataSetChanged();

    }
}
