package com.product.sfa.inventory.loadRequest.loadrequestdetail.lditemlisting;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.LoadRequestDetailDataModel;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class NewLoadRequestItemListingAdapter extends RecyclerView.Adapter<NewLoadRequestItemListingAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<LoadRequestDetailDataModel> loadList;


    public NewLoadRequestItemListingAdapter(Context cContext, ArrayList<LoadRequestDetailDataModel> loadList) {
        this.cContext = cContext;
        this.loadList = loadList;
        ItemsUOMTableAdapter.init(cContext);
    }

    @Override
    public NewLoadRequestItemListingAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.new_load_request_item_listing_detail_adapter, parent, false);
        return new NewLoadRequestItemListingAdapter.ViewHolderCustomer(view,cContext);


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(NewLoadRequestItemListingAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try{

        final LoadRequestDetailDataModel model = loadList.get(position);

        holder.tvItemName.setText(model.getItemName());
        holder.tvItemCode.setText(model.getItemCode());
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
        if(model.getSelectedHigherUom().equals(model.getSelectedLowerUom())){
            holder.rlLowerSection.setVisibility(View.GONE);
        }
//        if (model.getSelectedHigherUom().equals("0")) {
//            holder.tvCaseUom.setText("-");
//        }
//
//        if (model.getSelectedLowerUom().equals("0")) {
//            holder.tvPieceUom.setText("-");
//        }
        } catch (Exception ex) {
            ex.printStackTrace();
           }
    }

    @Override
    public int getItemCount() {
        return loadList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvItemName, tvItemCode, tvCaseQty, tvPieceQty, tvCaseUom, tvPieceUom;
        RelativeLayout rl_load_request_detail,rlLowerSection;


        public ViewHolderCustomer(@NonNull View itemView,Context context) {
            super(itemView);

            tvItemName = itemView.findViewById(R.id.tv_item_ah_load_request_detail);

            tvCaseQty = itemView.findViewById(R.id.tv_case_qty_ah_load_request_detail);
            tvCaseUom = itemView.findViewById(R.id.tv_cs_ah_load_request_detail);
            tvPieceQty = itemView.findViewById(R.id.tv_pc_qty_ah_load_request_detail);
            tvPieceUom = itemView.findViewById(R.id.tv_pc_ah_load_request_detail);
            tvItemCode = itemView.findViewById(R.id.tv_Item_code_Load_request_adapter);
            rl_load_request_detail = itemView.findViewById(R.id.rl_ah_load_request_detail_adapter);
            rlLowerSection = itemView.findViewById(R.id.ll_Lower_Uom_Load_Request_adapter);

            //font
            tvItemCode.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvItemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            tvPieceQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvCaseQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));

        }

    }

    public void updateList(ArrayList<LoadRequestDetailDataModel> list) {
        loadList = list;
        notifyDataSetChanged();

    }
}
