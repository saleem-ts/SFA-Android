package com.product.sfa.actionhistory.ahloadrequest.ahloadrequestdetail;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.LoadRequestDetailDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import java.util.ArrayList;

public class AhLoadRequestDetailAdapter extends RecyclerView.Adapter<AhLoadRequestDetailAdapter.ViewHolderCustomer> {

    private Context cContext;
    private ArrayList<LoadRequestDetailDataModel> loadList;



    public AhLoadRequestDetailAdapter(Context cContext, ArrayList<LoadRequestDetailDataModel> loadList) {
        this.cContext = cContext;
        this.loadList = loadList;
        ItemsUOMTableAdapter.init(cContext);
    }


    @NonNull
    @Override
    public AhLoadRequestDetailAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.ah_load_request_detail_adapter, parent, false);
        return new AhLoadRequestDetailAdapter.ViewHolderCustomer(view);


    }



    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull AhLoadRequestDetailAdapter.ViewHolderCustomer holder, int position) {

        final LoadRequestDetailDataModel model = loadList.get(position);

        holder.tvItemName.setText(model.getItemName());
        holder.tvItemCode.setText(model.getItemCode());
        holder.tvCaseQty.setText(model.getCaseQty());
        holder.tvPieceQty.setText(model.getPieceQty());
        holder.tvCaseUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getSelectedHigherUom()));
        holder.tvPieceUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getSelectedLowerUom()));
        if(model.getSelectedHigherUom().equals("0")){
            holder.tvCaseUom.setText("-");
        }

        if(model.getSelectedLowerUom().equals("0")){
            holder.tvPieceUom.setText("-");
        }
    }

    @Override
    public int getItemCount() {
        return loadList.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvItemName,tvItemCode,tvCaseQty,tvPieceQty,tvCaseUom,tvPieceUom;
        RelativeLayout rl_load_request_detail;




        public ViewHolderCustomer(@NonNull View itemView) {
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

    public void updateList(ArrayList<LoadRequestDetailDataModel> list) {
        loadList = list;
        notifyDataSetChanged();

    }
}