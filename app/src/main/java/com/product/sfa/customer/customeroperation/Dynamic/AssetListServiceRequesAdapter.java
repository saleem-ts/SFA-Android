package com.product.sfa.customer.customeroperation.Dynamic;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.fieldservice.assettracking.assettrackingheader.AssetTrackingHeaderModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AssetListServiceRequesAdapter extends   RecyclerView.Adapter<AssetListServiceRequesAdapter.ViewHolderCustomer> {

private Context cContext;
private ArrayList<AssetTrackingHeaderModel> itemList;
        String customerId;
        String transaction_id;
        String customer_code;
        String customer_name;
    AssetListServiceListener listener;
public AssetListServiceRequesAdapter(Context cContext, ArrayList<AssetTrackingHeaderModel> itemList, String customerId, String transaction_id, String customer_code, String customer_name ) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.customerId = customerId;
        this.transaction_id = transaction_id;
        this.customer_code = customer_code;
        this.customer_name = customer_name;
    listener = (AssetListServiceListener) cContext;

}

@Override
public AssetListServiceRequesAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_asset_list_service_reques, parent, false);
        return new AssetListServiceRequesAdapter.ViewHolderCustomer(view);
        }
@Override
public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
    try {


        final AssetTrackingHeaderModel model = itemList.get(position);

        holder.AssetHeaderDetail.setText(model.getSerAssetCode());
        holder.AssetHeaderDesc.setText(model.getSerAssetID());
        holder.AssetRefer.setText(model.getSerAssetName());


        holder.rl_parent.setOnClickListener(view -> {
//        Intent intent = new Intent(cContext, ServiceRequestActivity.class);
//        intent.putExtra("customer_id", customerId);
//        intent.putExtra("transaction_id", transaction_id);
//        intent.putExtra("asset_code", model.getSerAssetCode());
//        intent.putExtra("asset_id", model.getAst_ID());
//        intent.putExtra("planogram", model.getImg());
//        intent.putExtra("customer_name", customer_name);
//        intent.putExtra("customer_code", customer_code);
//        cContext.startActivity(intent);
            listener.pagefinish(customerId, transaction_id, model.getSerAssetCode(), model.getAst_ID(), model.getImg(), customer_name, customer_code, model.getSerAssetID(), model.getId());
        });
    }
    catch (Exception ex) {
        StackTraceElement element = ex.getStackTrace()[0];
        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
        String fullMessage = String.valueOf(ex) + "\n" + location;
        showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
    }
        }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }

@Override
public int getItemCount() {
        return itemList.size();
        }

public class ViewHolderCustomer extends RecyclerView.ViewHolder {

    TextView AssetRefer,AssetHeaderDetail,AssetHeaderDesc;
    RelativeLayout rl_parent;

    public ViewHolderCustomer(@NonNull View itemView) {
        super(itemView);
        AssetHeaderDetail = itemView.findViewById(R.id.tv_asset_header_title);
        AssetHeaderDesc = itemView.findViewById(R.id.tv_asset_header_desc);
        AssetRefer = itemView.findViewById(R.id.tv_asset_reference);
        rl_parent = itemView.findViewById(R.id.rl_parent);



    }
}
    public void updateList(ArrayList<AssetTrackingHeaderModel> list){
        itemList = list;
        notifyDataSetChanged();

    }

}