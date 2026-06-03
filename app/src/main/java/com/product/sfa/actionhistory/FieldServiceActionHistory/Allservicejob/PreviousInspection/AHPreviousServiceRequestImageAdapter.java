package com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.PreviousInspection;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class AHPreviousServiceRequestImageAdapter extends RecyclerView.Adapter<AHPreviousServiceRequestImageAdapter.ViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private ArrayList<CaptureImageAssetTrackingArrayList> list;
    Context mContext;

    public AHPreviousServiceRequestImageAdapter(ArrayList<CaptureImageAssetTrackingArrayList>list, Context mContext){
        this.list=list;
        this.mContext=mContext;
    }


    @NonNull
    @Override
    public AHPreviousServiceRequestImageAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view= LayoutInflater.from(parent.getContext()).inflate(R.layout.a_h_previous_service_request_image_adapter,parent,false);
        return new  AHPreviousServiceRequestImageAdapter.ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull AHPreviousServiceRequestImageAdapter.ViewHolder holder, int position) {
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
    public int getItemCount() { return list.size();}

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
}
