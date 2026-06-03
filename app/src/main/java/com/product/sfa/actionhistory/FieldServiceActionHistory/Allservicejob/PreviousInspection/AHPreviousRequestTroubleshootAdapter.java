package com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.PreviousInspection;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import java.util.ArrayList;

public class AHPreviousRequestTroubleshootAdapter extends RecyclerView.Adapter<AHPreviousRequestTroubleshootAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData;

    public AHPreviousRequestTroubleshootAdapter(Context cContext, ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData){
        this.cContext = cContext;
        this.troubleShootData = troubleShootData;
    }

    @NonNull
    @Override
    public AHPreviousRequestTroubleshootAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int ViewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.a_h_troubleshoot_adapter, parent, false);
        return new AHPreviousRequestTroubleshootAdapter.ViewHolderCustomer(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull AHPreviousRequestTroubleshootAdapter.ViewHolderCustomer holder, int position) {

        final CaptureImageAssetTrackingArrayList model = troubleShootData.get(position);

        try {
            holder.tvTroubleShootName.setText(model.getTroubleshootName());

        }catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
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
