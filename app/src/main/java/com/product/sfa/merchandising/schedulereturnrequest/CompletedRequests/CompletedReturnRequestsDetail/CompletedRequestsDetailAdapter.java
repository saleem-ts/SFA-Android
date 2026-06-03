package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.CompletedReturnRequestsDetail;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.merchandising.schedulereturnrequest.ReturnRequestImageListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CompletedRequestsDetailAdapter extends RecyclerView.Adapter<CompletedRequestsDetailAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<CompletedRequestsDetailDataModel> List;
    ReturnRequestImageListener ivListener;

    public CompletedRequestsDetailAdapter(Context cContext, ArrayList<CompletedRequestsDetailDataModel> List) {
        this.cContext = cContext;
        this.List = List;
        this.ivListener = (ReturnRequestImageListener) cContext;
        ItemsUOMTableAdapter.init(cContext);
    }
    @Override
    public CompletedRequestsDetailAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.completed_return_requests_detail_adapter, parent, false);

        return new CompletedRequestsDetailAdapter.ViewHolderCustomer(view);

    }
    @Override
    public void onBindViewHolder(CompletedRequestsDetailAdapter.@NonNull ViewHolderCustomer holder, int position) {
        final CompletedRequestsDetailDataModel model = List.get(position);
        try {
            holder.tvItemCode.setText(model.getPrd_code());
            holder.tvItemName.setText(model.getPrd_Name());
            holder.tvHigherQty.setText(model.getHQty());
            holder.tvLowerQty.setText(model.getLQty());

            if (model.getStatus().equals("A")) {
                holder.tvGoodRet.setVisibility(View.VISIBLE);
                holder.tvBadRet.setVisibility(View.INVISIBLE);

            } else if (model.getStatus().equals("R")) {
                holder.tvBadRet.setVisibility(View.VISIBLE);
                holder.tvGoodRet.setVisibility(View.INVISIBLE);

            }

            holder.tvLuom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getLUOM()));
            if (model.getHQty().equals("0")) {
                holder.tvHuom.setText("-");
            } else {
                holder.tvHuom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getHUOM()));
            }
            if (model.getLQty().equals("0")) {
                holder.tvLuom.setText("-");
            } else {
                holder.tvLuom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getLUOM()));
            }
            if (model.getReason().equals("0"))
                holder.tvReason.setText("");
            else
                holder.tvReason.setText(cContext.getResources().getString(R.string.reason_added));
            if (model.getImage().equals(""))
                holder.tvImage.setText("");
            else
                holder.tvImage.setText(cContext.getResources().getString(R.string.image_added));

            holder.rl_layout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (model.getReason().equals("0") && model.getImage().equals("")) {
                    } else {
                        ivListener.callPopup(position);
                    }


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
    public int getItemCount()
    {
        return List.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, String supp) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supp)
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

        TextView tvItemCode,tvItemName,tvHigherQty,tvLowerQty,tvHuom,tvLuom,tvReason,tvImage,tvGoodRet,tvBadRet;
        RelativeLayout rl_layout;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvGoodRet = itemView.findViewById(R.id.tv_return_type_return_adapter_GR);
            tvBadRet = itemView.findViewById(R.id.tv_return_type_return_adapter_BR);
            tvItemCode = itemView.findViewById(R.id.tv_item_code);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            tvHigherQty = itemView.findViewById(R.id.tv_h_qty);
            tvLowerQty = itemView.findViewById(R.id.tv_l_qty);
            tvHuom = itemView.findViewById(R.id.tv_h_uom);
            tvLuom = itemView.findViewById(R.id.tv_l_uom);
            tvReason = itemView.findViewById(R.id.tv_reason_added);
            tvImage = itemView.findViewById(R.id.tv_img_added);
            rl_layout = itemView.findViewById(R.id.rl_layout);
        }
    }
    public void updateList(ArrayList<CompletedRequestsDetailDataModel> list) {
        List = list;
        notifyDataSetChanged();

    }
}