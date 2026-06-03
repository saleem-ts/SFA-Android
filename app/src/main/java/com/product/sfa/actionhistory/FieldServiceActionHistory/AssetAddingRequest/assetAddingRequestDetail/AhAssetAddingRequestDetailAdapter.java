package com.product.sfa.actionhistory.FieldServiceActionHistory.AssetAddingRequest.assetAddingRequestDetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.fieldservice.assettracking.assettrackingdetail.AssetTrackingNewAssetImageAdapter;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.squareup.picasso.Picasso;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class AhAssetAddingRequestDetailAdapter extends RecyclerView.Adapter<AhAssetAddingRequestDetailAdapter.MyViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private ArrayList<AhAssetAddingRequestDetailDataModel> list;
    private Context context;
    CustomerRequestImageListener listener;
    String img;
    String page;


    public AhAssetAddingRequestDetailAdapter(ArrayList<AhAssetAddingRequestDetailDataModel> list, Context context, String img, String page){
        this.list=list;
        this.context=context;
        this.img=img;
        this.page=page;
        listener=(CustomerRequestImageListener)context;


    }


    @NonNull
    @Override
    public AhAssetAddingRequestDetailAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent,int viewType){
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_ah_asset_adding_detail,parent,false);
        return new AhAssetAddingRequestDetailAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull AhAssetAddingRequestDetailAdapter.MyViewHolder holder, int position) {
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
        AhAssetAddingRequestDetailDataModel itemList = list.get(position);
        try {

//            if (captureImageMerchandisingArrayList.getImageUrl().equals("")) {
////
//            } else
//                {

            Picasso.get().load(itemList.getAah_img()).into(holder.iv_imageGallery);
//            }
        }catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(context)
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

    public class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView iv_imageGallery;
        CardView cvParent;
        ImageView ivDelete;
        public MyViewHolder(View view) {
            super(view);
            iv_imageGallery = itemView.findViewById(R.id.iv_imageGallery);
            cvParent = itemView.findViewById(R.id.cv_adapter_parent);
            ivDelete = itemView.findViewById(R.id.iv_delete);


        }
    }
}
