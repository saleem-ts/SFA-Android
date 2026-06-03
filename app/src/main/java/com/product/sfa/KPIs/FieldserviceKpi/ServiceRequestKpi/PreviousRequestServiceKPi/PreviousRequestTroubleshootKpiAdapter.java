package com.product.sfa.KPIs.FieldserviceKpi.ServiceRequestKpi.PreviousRequestServiceKPi;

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
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import java.util.ArrayList;

public class PreviousRequestTroubleshootKpiAdapter extends RecyclerView.Adapter<PreviousRequestTroubleshootKpiAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData;

    public PreviousRequestTroubleshootKpiAdapter(Context cContext, ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData){
        this.cContext = cContext;
        this.troubleShootData = troubleShootData;
    }
    @NonNull
    @Override
    public PreviousRequestTroubleshootKpiAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int ViewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.dapter_previous_request_troubleshoot, parent, false);
        return new PreviousRequestTroubleshootKpiAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {

        final CaptureImageAssetTrackingArrayList model = troubleShootData.get(position);

        try {
            holder.tvTroubleShootName.setText(model.getTroubleshootName());

        }catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }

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

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvTroubleShootName,tvRespondedDate;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvTroubleShootName = itemView.findViewById(R.id.tv_troubleshoot_name);
        }
    }
}