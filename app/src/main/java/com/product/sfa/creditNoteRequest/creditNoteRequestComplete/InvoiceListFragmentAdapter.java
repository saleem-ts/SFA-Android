package com.product.sfa.creditNoteRequest.creditNoteRequestComplete;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import java.util.ArrayList;

public class InvoiceListFragmentAdapter extends RecyclerView.Adapter<InvoiceListFragmentAdapter.ViewHolderItem>{
    private Context cContext;
    private ArrayList<InvoiceListDatamodel> item_list;
    private DialogFragment dialogFragment;
    private String isPage;
    InvoiceListListener listener;

    public InvoiceListFragmentAdapter(Context cContext, ArrayList<InvoiceListDatamodel> item_list, DialogFragment dialogFragment,
                             String isPage){
        this.cContext = cContext;
        this.item_list = item_list;
        this.dialogFragment = dialogFragment;
        this.isPage = isPage;
        this.listener = (InvoiceListListener) cContext;



    }
    public InvoiceListFragmentAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.invoice_list_fragment_adapter, parent, false);
        return new InvoiceListFragmentAdapter.ViewHolderItem(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(@NonNull InvoiceListFragmentAdapter.ViewHolderItem holder, int position) {

        final InvoiceListDatamodel model = item_list.get(position);
//        holder.tvitemName.setText(RouteItemsTableAdapter.getSingleItemName(model.getDld_itm_ID()));
        holder.tvInvNo.setText(model.getInvNo());

        holder.rlSelectItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                listener.InvoiceSelected(
                        model.getInvId(),
                        model.getInvNo()
                );
                dialogFragment.dismiss();

            }
        });

    }


    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder{
        TextView tvInvNo;
        RelativeLayout rlSelectItem;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);
            tvInvNo = itemView.findViewById(R.id.tv_invoice_no);
            rlSelectItem = itemView.findViewById(R.id.rl_select_item_adapter);

        }


    }

    public void updateList(ArrayList<InvoiceListDatamodel> list){
        item_list = list;
        notifyDataSetChanged();

    }
}
