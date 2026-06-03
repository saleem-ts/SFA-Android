package com.product.sfa.fieldservice.servicejob.previousinspection;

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
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class PreviousRequestTroubleshootAdapter extends RecyclerView.Adapter<PreviousRequestTroubleshootAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData;

    public PreviousRequestTroubleshootAdapter(Context cContext, ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData){
        this.cContext = cContext;
        this.troubleShootData = troubleShootData;
    }
    @Override
    public PreviousRequestTroubleshootAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int ViewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.troubleshoot_adapter, parent, false);
        return new PreviousRequestTroubleshootAdapter.ViewHolderCustomer(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(PreviousRequestTroubleshootAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final CaptureImageAssetTrackingArrayList model = troubleShootData.get(position);

        try {
            holder.tvTroubleShootName.setText(model.getTroubleshootName());

        }catch (Exception e){
            showAlertDialog(cContext.getResources().getString(R.string.alert), String.valueOf(e), cContext.getResources().getString(R.string.ok), "", "","");
        }

    }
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
