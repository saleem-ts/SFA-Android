package com.product.sfa.customer.customeroperation.collection.orderitemlist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class OrderItemListAdapter extends RecyclerView.Adapter<OrderItemListAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<CollectionReqDetailsDataModel> loadList;


    public OrderItemListAdapter(Context cContext, ArrayList<CollectionReqDetailsDataModel> loadList) {
        this.cContext = cContext;
        this.loadList = loadList;
        ItemsUOMTableAdapter.init(cContext);
    }
    @Override
    public OrderItemListAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.order_request_detail_adapter_list, parent, false);
        return new OrderItemListAdapter.ViewHolderCustomer(view);


    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull ViewHolderCustomer holder, int position) {
        final CollectionReqDetailsDataModel model = loadList.get(position);
        try {

            holder.tvItemName.setText(model.getItm_name());
            holder.tvItemCode.setText(model.getPrdCode());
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialogOld.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }

    @Override
    public int getItemCount() {

        return loadList.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvItemName, tvItemCode, tvCaseQty, tvPieceQty, tvCaseUom, tvPieceUom;
        RelativeLayout rl_load_request_detail;

        public ViewHolderCustomer(View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tv_item_ah_load_request_detail);

            tvCaseQty = itemView.findViewById(R.id.tv_case_qty_ah_load_request_detail);
            tvCaseUom = itemView.findViewById(R.id.tv_cs_ah_load_request_detail);
            tvPieceQty = itemView.findViewById(R.id.tv_pc_qty_ah_load_request_detail);
            tvPieceUom = itemView.findViewById(R.id.tv_pc_ah_load_request_detail);
            tvItemCode = itemView.findViewById(R.id.tv_Item_code_Load_request_adapter);
            rl_load_request_detail = itemView.findViewById(R.id.rl_ah_load_request_detail_adapter);

        }
    }

    public void updateList(ArrayList<CollectionReqDetailsDataModel> list) {
        loadList = list;
        notifyDataSetChanged();

    }
}
