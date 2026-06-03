package com.product.sfa.merchandisingothers.customerrequest;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
import com.product.sfa.R;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.InnerLocationsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OuOfStockItemPricingHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockCaptureImageTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ResponseRequestAdapter extends RecyclerView.Adapter<ResponseRequestAdapter.MyViewHolder>{
    private ArrayList<CustomerRequestDataModel> outOfStockHomeArrayLists;
    private Context context;
    String fromPage;
    CustomerRequestImgListener listener;


    public ResponseRequestAdapter(Context context, ArrayList<CustomerRequestDataModel> outOfStockHomeArrayLists) {
        this.outOfStockHomeArrayLists = outOfStockHomeArrayLists;
        this.context = context;
        this.fromPage = fromPage;
        listener = (CustomerRequestImgListener) context;

    }

    @Override
    public ResponseRequestAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_response_request, parent, false);
        return new ResponseRequestAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ResponseRequestAdapter.@NonNull MyViewHolder holder, int position) {
        OutOfStockCaptureImageTableAdapter.init(context);
        OuOfStockItemPricingHeaderTableAdapter.init(context);
        InnerLocationsTableAdapter.init(context);

        CustomerRequestDataModel captureImageArrayList = outOfStockHomeArrayLists.get(position);
        holder.cvParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                {
                    listener.showImage(position,"RES");
                }
            }
        });

        if(captureImageArrayList.getImage() != null){
            holder.iv_imageGallery.setImageBitmap(captureImageArrayList.getImage());
        }
        else{
            Target mtarget = new Target() {
                @Override
                public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                    captureImageArrayList.setImage(bitmap);
                    holder.iv_imageGallery.setImageBitmap(bitmap);
                    holder.cvParent.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            {
                                listener.showImage(position,"RES");
                            }
                        }
                    });

                }

                @Override
                public void onBitmapFailed(Exception e, Drawable errorDrawable) {

                }

                @Override
                public void onPrepareLoad(Drawable placeHolderDrawable) {
                    holder.iv_imageGallery.setImageDrawable(context.getResources().getDrawable(R.drawable.image,null) );

                }
            };
            Picasso.get().load(captureImageArrayList.getImgUrl()).into(mtarget);

        }

//        Picasso.get().load(model.getBrdImage()).into(holder.iv_imageGallery);

    }



    @Override
    public int getItemCount() {
        return outOfStockHomeArrayLists.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView iv_imageGallery;
        CardView cvParent;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            iv_imageGallery = itemView.findViewById(R.id.iv_imageGallery);
            cvParent = itemView.findViewById(R.id.cv_request_response_adapter_parent);

        }
    }
}
