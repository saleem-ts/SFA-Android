package com.product.sfa.actionhistory.invreconfirmation.batch;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class InvReconfirmBatchAHAdapter extends RecyclerView.Adapter<InvReconfirmBatchAHAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {


    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    BatchTotal totListener;
    String uomId, ItemID;


    public InvReconfirmBatchAHAdapter(Context cContext, ArrayList<BatchArrayList> batch_list, String ItemID) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.ItemID = ItemID;

    }

    @Override
    public InvReconfirmBatchAHAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.inv_reconfirmation_batch_ah_adapter, parent, false);
        return new ViewHolderCustomer(view);
    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(InvReconfirmBatchAHAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try {

            final BatchArrayList model = batch_list.get(position);

            uomId = RouteItemsTableAdapter.getBaseUom(ItemID);


            holder.tvBatchDate.setText(model.getBatchNumber());
            holder.tvBatchCode.setText(model.getBatch_Date());

            if (LoginSharedPref.getIsSystemStkEnable().equals("Y")) {
                holder.tvUomQty.setVisibility(View.VISIBLE);
                holder.etAdjQty.setVisibility(View.VISIBLE);
                holder.tvUomQty.setText(model.getBatchQty());
                holder.etAdjQty.setText((model.getAdjQty()));

            }
            holder.tvUom.setText(ItemsUOMTableAdapter.getSingleUomName(uomId));
            holder.etLiQty.setText((model.getPhy_stk()));
        }
        catch (Exception e){
            showAlertDialog(cContext.getResources().getString(R.string.alert), String.valueOf(e),cContext.getResources().getString(R.string.ok), "", "","");
        }



    }

    @Override
    public int getItemCount() {
        return batch_list.size();
    }

    public boolean isNumberValid(String number) {

        return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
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
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvBatchCode;

        TextView tvBatchDate, etLiQty;
        TextView tvUom;
        TextView tvUomQty;
        ImageView ivMinus, ivPlus;

        EditText etAdjQty;
        // RelativeLayout rlCustomerItems;
        RelativeLayout rlAdjPlus, rlLiPlus, rlAdjMinus, rlLiMinus;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            ivMinus = itemView.findViewById(R.id.iv_minus_case_sales_adapter1);
            ivPlus = itemView.findViewById(R.id.iv_plus_case_sales_adapter);
            tvUom = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
            tvUomQty = itemView.findViewById(R.id.tv_cs_price_value_return_adapter_adapter);
            rlAdjPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter1);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            rlAdjMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter);
            etLiQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            etAdjQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);

        }
    }

    public void updateList(ArrayList<BatchArrayList> list) {
        batch_list = list;
        notifyDataSetChanged();

    }
}


