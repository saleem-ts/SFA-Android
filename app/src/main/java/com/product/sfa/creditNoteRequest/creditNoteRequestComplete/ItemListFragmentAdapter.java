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

public class ItemListFragmentAdapter extends RecyclerView.Adapter<ItemListFragmentAdapter.ViewHolderItem>{
    private Context cContext;
    private ArrayList<ItemListDatamodel> item_list;
    private DialogFragment dialogFragment;
    private String isPage;
    InvoiceListListener listener;

    public ItemListFragmentAdapter(Context cContext, ArrayList<ItemListDatamodel> item_list, DialogFragment dialogFragment,
                                   String isPage){
        this.cContext = cContext;
        this.item_list = item_list;
        this.dialogFragment = dialogFragment;
        this.isPage = isPage;
        this.listener = (InvoiceListListener) cContext;



    }
    public ItemListFragmentAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_list_fragment_adapter, parent, false);
        return new ItemListFragmentAdapter.ViewHolderItem(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(@NonNull ItemListFragmentAdapter.ViewHolderItem holder, int position) {

        final ItemListDatamodel model = item_list.get(position);
//        holder.tvitemName.setText(RouteItemsTableAdapter.getSingleItemName(model.getDld_itm_ID()));
        holder.tvProductName.setText(model.getPrdCode()+" - "+model.getPrdName());

        holder.rlSelectItem.setOnClickListener(view -> {

            listener.onItemSelected(
                    model.getPrdId(),
                    model.getPrdCode(),
                    model.getPrdName(),model.getWeighingitem()
            );

            dialogFragment.dismiss();

        });

    }


    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder{
        TextView tvProductName;
        RelativeLayout rlSelectItem;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);
            tvProductName = itemView.findViewById(R.id.tv_product_name);
            rlSelectItem = itemView.findViewById(R.id.rl_select_item_adapter);

        }


    }

    public void updateList(ArrayList<ItemListDatamodel> list){
        item_list = list;
        notifyDataSetChanged();

    }
}
