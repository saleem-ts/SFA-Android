package com.product.sfa.merchandisingothers.customerinventory.inventorylocation;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ProductLocationDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class InventoryLocationAdapter extends RecyclerView.Adapter<InventoryLocationAdapter.ViewHolderCustomer> {
    private String ahPage = "ah";
    private Context cContext;
    private ArrayList<ProductLocationDataModel> datalist;
    String fromPage;
    InventoryLocationListener listener;
    LanguageManager languageManager;

    public InventoryLocationAdapter(Context cContext, ArrayList<ProductLocationDataModel> datalist, String fromPage) {
        this.cContext = cContext;
        this.datalist = datalist;
        this.fromPage = fromPage;
        this.listener = (InventoryLocationListener) cContext;
        languageManager = new LanguageManager(cContext);
    }
    @Override
    public InventoryLocationAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_inventory_location, parent, false);
        return new ViewHolderCustomer(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }


    @Override
    public void onBindViewHolder(InventoryLocationAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final ProductLocationDataModel model = datalist.get(position);
        if(languageManager.getLang().equals("en")){
        holder.tvTitle.setText(model.getCil_Name());}
        else {
        holder.tvTitle.setText(model.getCil_name_arabic());}
        if(fromPage.equals(ahPage)){
            holder.ivImg.setVisibility(View.INVISIBLE);
        }
        else if(fromPage.equals("ahHome") || fromPage.equals("kpi")){
            holder.ivImg.setVisibility(View.INVISIBLE);
        }
        else {
            if(model.getIsDone().equals("Y")){
                holder.ivImg.setImageDrawable(cContext.getResources().getDrawable(R.drawable.done,null));
            }
            else if(model.getCil_Mand().equals("Y")){
                holder.ivImg.setImageDrawable(cContext.getResources().getDrawable(R.drawable.mandatory,null));
            }
            else{
                holder.ivImg.setVisibility(View.INVISIBLE);
            }
        }

        holder.relParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              listener.OnClick(position);
            }
        });
    }


    @Override
    public int getItemCount() {
        return datalist.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        RelativeLayout relParent;
        TextView tvTitle;
        ImageView ivImg;
        LanguageManager languageManager;
        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_inv_loc_title_adpt);
            relParent = itemView.findViewById(R.id.rl_inv_loc_adapter);
            ivImg = itemView.findViewById(R.id.iv_invloc);
        }
    }

    public void updateList(ArrayList<ProductLocationDataModel> list) {
        datalist = list;
        notifyDataSetChanged();

    }


}
