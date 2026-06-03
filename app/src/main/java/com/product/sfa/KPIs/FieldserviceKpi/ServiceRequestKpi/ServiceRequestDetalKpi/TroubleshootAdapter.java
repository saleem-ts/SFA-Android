package com.product.sfa.KPIs.FieldserviceKpi.ServiceRequestKpi.ServiceRequestDetalKpi;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;

import java.util.ArrayList;
;
public class TroubleshootAdapter  extends RecyclerView.Adapter<TroubleshootAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData;

    public TroubleshootAdapter(Context cContext, ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData){
        this.cContext = cContext;
        this.troubleShootData = troubleShootData;
    }

    @NonNull
    @Override
    public TroubleshootAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int ViewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_troubleshoot, parent, false);
        return new TroubleshootAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        final CaptureImageAssetTrackingArrayList model = troubleShootData.get(position);

        holder.tvTroubleShootName.setText(model.getTroubleshootName());

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)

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
