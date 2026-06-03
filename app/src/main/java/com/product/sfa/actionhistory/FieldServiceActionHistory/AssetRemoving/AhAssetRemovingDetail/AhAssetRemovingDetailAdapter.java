package com.product.sfa.actionhistory.FieldServiceActionHistory.AssetRemoving.AhAssetRemovingDetail;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AssetAddingRequest.assetAddingRequestDetail.AhAssetAddingRequestDetailAdapter;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AssetAddingRequest.assetAddingRequestDetail.AhAssetAddingRequestDetailDataModel;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.squareup.picasso.Picasso;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class AhAssetRemovingDetailAdapter extends RecyclerView.Adapter<AhAssetRemovingDetailAdapter.MyViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners {
    private ArrayList<AhAssetRemovingDetailDataModel> list;
    private Context context;
    CustomerRequestImageListener listener;
    String img;
    String page;


    public AhAssetRemovingDetailAdapter(ArrayList<AhAssetRemovingDetailDataModel> list, Context context, String img, String page) {
        this.list = list;
        this.context = context;
        this.img = img;
        this.page = page;
        listener = (CustomerRequestImageListener) context;


    }


    @NonNull
    @Override
    public AhAssetRemovingDetailAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_ah_asset_removing_detail, parent, false);
        return new AhAssetRemovingDetailAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull AhAssetRemovingDetailAdapter.MyViewHolder holder, int position) {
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
        AhAssetRemovingDetailDataModel itemList = list.get(position);
        try {

//            if (captureImageMerchandisingArrayList.getImageUrl().equals("")) {
////
//            } else
//                {

            Picasso.get().load(itemList.getArq_img()).into(holder.iv_imageGallery);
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
