package com.product.sfa.KPIs.FieldserviceKpi.AssetRemovalKpi.AssetRemoveDetailKpi;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class CaptureImageAssetRemoveDetailKpiAdapter extends   RecyclerView.Adapter<CaptureImageAssetRemoveDetailKpiAdapter.MyViewHolder>implements CustomAlertDialog.OnAlertButtonClickListeners{
    private ArrayList<CaptureImageAssetTrackingArrayList> list;
    private Context mContext;
    CustomerRequestImageListener listener;
    String img;



    public CaptureImageAssetRemoveDetailKpiAdapter(ArrayList<CaptureImageAssetTrackingArrayList> list, Context context, String img) {
        this.list = list;
        this.mContext = context;
        this.img = img;
        listener = (CustomerRequestImageListener) context;


    }



    @NonNull
    @Override
    public CaptureImageAssetRemoveDetailKpiAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_capture_image_asset_remove_detail_kpi, parent, false);
        return new CaptureImageAssetRemoveDetailKpiAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        //        CaptureImageMerchandisingArrayList  captureImageArrayList = list.get(position);
//        Picasso.get().load(captureImageMerchandisingArrayList.getImage().into(holder.iv_imageGallery);
//        holder.iv_imageGallery.setImageBitmap(captureImageArrayList.getImage());
//
//        holder.cvParent.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (position == list.size() - 1) {
//                    listener.captureImage();
//                } else {
//                    listener.showImage(position);
//                }
//            }
//        });
//        if (position == list.size() - 1) {
//            holder.ivDelete.setVisibility(View.GONE);
//        }else{
//            holder.ivDelete.setVisibility(View.VISIBLE);
//        }
//
//        holder.ivDelete.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                listener.deleteImage(position);
//            }
//        });
        CaptureImageAssetTrackingArrayList CaptureImageAssetTrackingArrayList = list.get(position);
        try {

//            if (captureImageMerchandisingArrayList.getImageUrl().equals("")) {
////
//            } else
//                {

            Picasso.get().load(CaptureImageAssetTrackingArrayList.getImageUrl()).into(holder.img);
//            }
        }catch (Exception e){
            showAlertDialog(mContext.getResources().getString(R.string.Alert), String.valueOf(e), mContext.getResources().getString(R.string.ok), "", "","");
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

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView img;
        CardView cvParent;
        ImageView ivDelete;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.iv_imageGallery);
            cvParent = itemView.findViewById(R.id.cv_adapter_parent);
            ivDelete = itemView.findViewById(R.id.iv_delete);

        }
    }
}
