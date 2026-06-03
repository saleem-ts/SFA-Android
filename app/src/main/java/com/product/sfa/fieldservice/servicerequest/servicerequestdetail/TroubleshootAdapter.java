package com.product.sfa.fieldservice.servicerequest.servicerequestdetail;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class TroubleshootAdapter extends RecyclerView.Adapter<TroubleshootAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData;

    public TroubleshootAdapter(Context cContext, ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData){
        this.cContext = cContext;
        this.troubleShootData = troubleShootData;
    }
    @Override
    public TroubleshootAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int ViewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.troubleshoot_adapter, parent, false);
        return new TroubleshootAdapter.ViewHolderCustomer(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(TroubleshootAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final CaptureImageAssetTrackingArrayList model = troubleShootData.get(position);

        holder.tvTroubleShootName.setText(model.getTroubleshootName());

    }
    @Override
    public int getItemCount() {
        return troubleShootData.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvTroubleShootName,tvRespondedDate;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvTroubleShootName = itemView.findViewById(R.id.tv_troubleshoot_name);
        }
    }
}
