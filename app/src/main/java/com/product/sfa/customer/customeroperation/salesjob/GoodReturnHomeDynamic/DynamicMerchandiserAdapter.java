package com.product.sfa.customer.customeroperation.salesjob.GoodReturnHomeDynamic;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.List;

public class DynamicMerchandiserAdapter extends RecyclerView.Adapter<DynamicMerchandiserAdapter.MyViewHolder> implements  CustomAlertDialogOld.OnAlertButtonClickListeners{

    private List<DynamicArrayList> dynamicArrayLists;
    private Context context;
    private String fromPage;
    DynamicListener listener;
    Animation fadeInAnimation;

    public DynamicMerchandiserAdapter(Context context, List<DynamicArrayList> dynamicArrayLists) {
        this.dynamicArrayLists = dynamicArrayLists;
        this.context = context;
        listener = (DynamicListener) context;
        fadeInAnimation = AnimationUtils.loadAnimation(context, R.anim.dim_and_restore);

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adaptor_dynamic_merchandiser_home, parent, false);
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
            holder.tvDesc.setText(list.getDesc());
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
            if (list.isMand) {
                holder.ivMandImg.setVisibility(View.VISIBLE);
            } else {
                holder.ivMandImg.setVisibility(View.GONE);
            }
            holder.cvParent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.cvParent.startAnimation(fadeInAnimation);

                    listener.OnClick(list.getId());
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(context.getResources().getString(R.string.alert), fullMessage, context.getResources().getString(R.string.ok), "", "","");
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

    @Override
    public int getItemCount() {
        return dynamicArrayLists.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView iv_img;
        RelativeLayout cvParent;
        ImageView ivDoneImg,ivMandImg;
        TextView tvName,tvDesc;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            iv_img = itemView.findViewById(R.id.iv_ar_collection);
            cvParent = itemView.findViewById(R.id.cv_adapter_parent);
            tvName = itemView.findViewById(R.id.tv_ar_collection);
            ivDoneImg = itemView.findViewById(R.id.iv_ar_collection_checked);
            ivMandImg = itemView.findViewById(R.id.iv_ar_mand);
            tvDesc = itemView.findViewById(R.id.tvDesc);
        }
    }

    public void updateList(ArrayList<DynamicArrayList> list) {
        dynamicArrayLists = list;
        notifyDataSetChanged();

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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
}

