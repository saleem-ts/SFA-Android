package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class ItemListFragmentMulAdapter extends RecyclerView.Adapter<ItemListFragmentMulAdapter.ViewHolderItem> implements  CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<ItemListDataModel> item_list;
    private DialogFragment dialogFragment;
    private String isPage,cusId;
    LanguageManager languageManager;
//    private InvoiceListMulListener listener;
    public ItemListFragmentMulAdapter(Context cContext, ArrayList<ItemListDataModel> item_list, DialogFragment dialogFragment,
                                      String isPage ,String cusId){
        this.cContext = cContext;
        this.item_list = item_list;
        this.cusId = cusId;
        this.dialogFragment = dialogFragment;
        this.isPage = isPage;
        languageManager = new LanguageManager(cContext);
    }
    @NotNull
    @Override
    public ItemListFragmentMulAdapter.ViewHolderItem onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_list_fragment_adapter, parent, false);
        return new ItemListFragmentMulAdapter.ViewHolderItem(view);
    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }
    public void onBindViewHolder(@NotNull ItemListFragmentMulAdapter.@NonNull ViewHolderItem holder, int position) {
        final ItemListDataModel model = item_list.get(position);
//        if(languageManager.getLang().equals("en"))
        try {
            String returnRequestBatch = CustomerTableAdapter.getReturnRequestBatch(cusId);

            holder.tvProductName.setText(model.getPrdCode() + " - " + model.getPrdName());
//        else
//            holder.tvProductName.setText(model.getPrdName()+" - "+model.getPrdCode());

            if (model.getSpec().equals("Y") && returnRequestBatch.equals("Y")) {

                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvBatch.setText(R.string.batch);
                holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));

            } else if (model.getSpec().equals("S") && returnRequestBatch.equals("Y")) {
                holder.tvBatch.setVisibility(View.VISIBLE);
                holder.tvBatch.setText(R.string.serial);
                holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
            } else {

                holder.tvBatch.setVisibility(View.GONE);

            }

            holder.rlSelectItem.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent("SelectedItem");
                    intent.putExtra("prd_id", model.getPrdId());
                    intent.putExtra("prd_code", model.getPrdCode());
                    intent.putExtra("prd_name", model.getPrdName());
                    intent.putExtra("huom", model.getRrd_HUOM());
                    intent.putExtra("hQty", model.getRrd_HQty());
                    intent.putExtra("luom", model.getRrd_LUOM());
                    intent.putExtra("lQty", model.getRrd_LQty());
                    intent.putExtra("spec", model.getSpec());
                    cContext.sendBroadcast(intent);
                    dialogFragment.dismiss();

                }
            });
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
        return item_list.size();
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder{
        TextView tvProductName,tvBatch;
        RelativeLayout rlSelectItem;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);
            tvProductName = itemView.findViewById(R.id.tv_product_name);
            rlSelectItem = itemView.findViewById(R.id.rl_select_item_adapter);
            tvBatch = itemView.findViewById(R.id.tv_batch);

        }


    }

    public void updateList(ArrayList<ItemListDataModel> list){
        item_list = list;
        notifyDataSetChanged();

    }
}
