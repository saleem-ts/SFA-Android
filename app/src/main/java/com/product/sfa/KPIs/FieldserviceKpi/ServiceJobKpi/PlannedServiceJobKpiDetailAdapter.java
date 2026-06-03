package com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class PlannedServiceJobKpiDetailAdapter extends RecyclerView.Adapter<PlannedServiceJobKpiDetailAdapter.ViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private ArrayList<CaptureImageAssetTrackingArrayList> list;
    Context mContext;

    public PlannedServiceJobKpiDetailAdapter(ArrayList<CaptureImageAssetTrackingArrayList>list, Context mContext){
        this.list=list;
        this.mContext=mContext;
    }


    @Override
    public PlannedServiceJobKpiDetailAdapter.ViewHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        View view;
        view= LayoutInflater.from(parent.getContext()).inflate(R.layout.service_request_previous_image_adapter,parent,false);
        return  new PlannedServiceJobKpiDetailAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NotNull PlannedServiceJobKpiDetailAdapter.@NonNull ViewHolder holder, int position) {
        CaptureImageAssetTrackingArrayList captureImageMerchandisingArrayList = list.get(position);

        try {

            if (captureImageMerchandisingArrayList.getImageUrl().equals("")) {

            } else {

                Picasso.get().load(captureImageMerchandisingArrayList.getImageUrl()).into(holder.img);
            }
        }catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }


    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    public static class ViewHolder extends RecyclerView.ViewHolder{
        ImageView img;
        public ViewHolder(View itemView){
            super(itemView);
            img=itemView.findViewById(R.id.iv_imageGallery);

        }

    }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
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
}
