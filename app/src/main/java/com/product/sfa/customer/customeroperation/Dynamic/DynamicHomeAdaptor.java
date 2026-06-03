package com.product.sfa.customer.customeroperation.Dynamic;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

//import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.List;

public class DynamicHomeAdaptor extends RecyclerView.Adapter<DynamicHomeAdaptor.MyViewHolder> {

    private List<DynamicArrayList> dynamicArrayLists;
    private Context context;
    private String fromPage;
    DynamicListener listener;
    Animation fadeInAnimation;
    int viewHeight, viewWidth;

    public DynamicHomeAdaptor(Context context, List<DynamicArrayList> dynamicArrayLists) {
        this.dynamicArrayLists = dynamicArrayLists;
        this.context = context;
        listener = (DynamicListener) context;
        fadeInAnimation = AnimationUtils.loadAnimation(context, R.anim.dim_and_restore);
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adaptor_dynamic_home, parent, false);
//        viewHeight = ((parent.getMeasuredHeight() / 3) - 20);
//        viewWidth = (parent.getMeasuredWidth() / 3);
        //  viewHeight =  viewWidth;

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        try {
            DynamicArrayList list = dynamicArrayLists.get(position);
            holder.tvName.setText(list.getFnName());
            holder.iv_img.setImageDrawable(context.getResources().getDrawable(list.getImg()));

            if (!list.isEnable) {
                holder.cvParent.setEnabled(false);
                holder.cvParent.setAlpha(0.5f);
            } else {
                holder.cvParent.setEnabled(true);
                holder.cvParent.setAlpha(1f);
            }

            if (list.isDone) {
                holder.ivDoneImg.setVisibility(View.VISIBLE);
            } else {
                holder.ivDoneImg.setVisibility(View.GONE);
            }
            holder.cvParent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    holder.cvParent.startAnimation(fadeInAnimation);
                    listener.OnClick(list.getId());
                }
            });

            ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
            if (layoutParams instanceof GridLayoutManager.LayoutParams) {
                GridLayoutManager.LayoutParams params = (GridLayoutManager.LayoutParams) layoutParams;

                // Calculate the desired height and width here
                int totalWidth = holder.itemView.getWidth();
                int spanCount = 4; // Assuming you have 4 columns
                int width = totalWidth / spanCount - 30;
                int height = 10;// Calculate the desired height based on your requirements

                params.width = width;
                params.height = height;
                holder.itemView.setLayoutParams(params);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(context.getResources().getString(R.string.alert), fullMessage, context.getResources().getString(R.string.ok), "", "");
        }

//        CaptureImageMerchandisingArrayList captureImageMerchandisingArrayList = captureImageMerchandisingArrayListList.get(position);
//        holder.iv_imageGallery.setImageBitmap(captureImageMerchandisingArrayList.getImage());
//        if (fromPage.equals("customerOperation")) {
//            holder.cvParent.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    if (position == captureImageMerchandisingArrayListList.size() - 1) {
//                        listener.captureImage();
//                    } else {
//                        listener.showImage(position);
//                    }
//                }
//            });
//            if (position == captureImageMerchandisingArrayListList.size() - 1) {
//                holder.ivDelete.setVisibility(View.GONE);
//            }else{
//                holder.ivDelete.setVisibility(View.VISIBLE);
//            }
//        } else {
//            holder.ivDelete.setVisibility(View.GONE);
//            holder.cvParent.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    listener.showImage(position);
//                }
//            });
//        }
//        holder.ivDelete.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//        listener.deleteImage(position);
//            }
//        });

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(context)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }

    @Override
    public int getItemCount() {
        return dynamicArrayLists.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView iv_img;
        CardView cvParent;
        ImageView ivDoneImg;
        TextView tvName;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            iv_img = itemView.findViewById(R.id.iv_ar_collection);
            cvParent = itemView.findViewById(R.id.cv_adapter_parent);
            tvName = itemView.findViewById(R.id.tv_ar_collection);
            ivDoneImg = itemView.findViewById(R.id.iv_ar_collection_checked);


        }
    }

    public void updateList(ArrayList<DynamicArrayList> list) {
        dynamicArrayLists = list;
        notifyDataSetChanged();

    }
}
