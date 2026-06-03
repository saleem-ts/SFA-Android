package com.product.sfa.actionhistory.arcollection.arcollectiondetails;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestDataModel;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImgListener;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.InnerLocationsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OuOfStockItemPricingHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockCaptureImageTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionDetailDataModel;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;

import java.util.ArrayList;

public class ReceiptImageViewAdapter extends RecyclerView.Adapter<ReceiptImageViewAdapter.MyViewHolder>{
    private ArrayList<ARCollectionDetailDataModel> receiptImageList;
    private Context context;
    String fromPage,req_id,rei_img;
    CustomerRequestImgListener listener;


    public ReceiptImageViewAdapter(Context context, ArrayList<ARCollectionDetailDataModel> receiptImageList) {
        this.receiptImageList = receiptImageList;
        this.context = context;
//        this.fromPage = fromPage;
        this.req_id = req_id;
//        listener = (CustomerRequestImgListener) context;

    }

    @NonNull
    @Override
    public ReceiptImageViewAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_close_response_request, parent, false);
        return new ReceiptImageViewAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReceiptImageViewAdapter.MyViewHolder holder, int position) {
        OutOfStockCaptureImageTableAdapter.init(context);
        OuOfStockItemPricingHeaderTableAdapter.init(context);
        InnerLocationsTableAdapter.init(context);

//        ARCollectionDetailDataModel ImageList = receiptImageList.get(position);
//        if (ImageList.getRei_image() != null && !ImageList.getRei_image().isEmpty()) {
//
//            Picasso.get().load(ImageList.getRei_image()).into(holder.iv_imageGallery);
//
//
////            holder.iv_imageGallery.setImageBitmap(captureImageArrayList.getImage());
//
//
//        }
//        else{
//            Target mtarget = new Target() {
//                @Override
//                public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
//                    ImageList.setImage(bitmap);
//                    holder.iv_imageGallery.setImageBitmap(bitmap);
//                    holder.cvParent.setOnClickListener(new View.OnClickListener() {
//                        @Override
//                        public void onClick(View v) {
//                            {
//                                listener.showImage(position,"REQ",ImageList.getRei_image());
//                            }
//                        }
//                    });
//
//
//                }
//
//                @Override
//                public void onBitmapFailed(Exception e, Drawable errorDrawable) {
//
//                }
//
//                @Override
//                public void onPrepareLoad(Drawable placeHolderDrawable) {
//                    holder.iv_imageGallery.setImageDrawable(context.getResources().getDrawable(R.drawable.image,null) );
//
//                }
//            };
//            Picasso.get().load(ImageList.getImgUrl()).into(mtarget);
//
//        }
//
////        Picasso.get().load(model.getBrdImage()).into(holder.iv_imageGallery);
//                    holder.cvParent.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    {
//                        listener.showImage(position, "REQ",ImageList.getRei_image());
//                    }
//                }
//            });

    }



    @Override
    public int getItemCount() {
        return receiptImageList.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView iv_imageGallery;
        CardView cvParent;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            iv_imageGallery = itemView.findViewById(R.id.iv_imageGallery);
            cvParent = itemView.findViewById(R.id.cv_adapter_parent);

        }
    }
}
