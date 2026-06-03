package com.product.sfa.merchandisingothers.captureimagemerchandizing;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CaptureImageMerchandizingDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class FlyerListAdapter extends RecyclerView.Adapter<FlyerListAdapter.MyViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<CaptureImageMerchandizingDataModel> collectionHeaderDataModels;
    private Context context;


    public FlyerListAdapter(Context context, java.util.ArrayList<CaptureImageMerchandizingDataModel> collectionHeaderDataModels) {
        this.collectionHeaderDataModels = collectionHeaderDataModels;
        this.context = context;

    }
    @Override
    public FlyerListAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_flyer_list, parent, false);
        return new FlyerListAdapter.MyViewHolder(view);
    }
    @Override
    public void onBindViewHolder(FlyerListAdapter.@NonNull MyViewHolder holder, int position) {
        final CaptureImageMerchandizingDataModel model = collectionHeaderDataModels.get(position);

        try {

            holder.tvType.setText(model.getCaptureType());
            holder.tvDate.setText(model.getDate());

        ArrayList<String> imageUrls = model.getImgUrls();
        int imageCount = imageUrls != null ? imageUrls.size() : 0;

        if (imageCount == 1) {
            holder.tvCount.setText("1 "+ context.getResources().getString(R.string.image));
        } else {
            holder.tvCount.setText(imageCount +" "+context.getResources().getString(R.string.images));
        }

            if(model.getCaptureType().equals("G")){
                holder.tvType.setText(context.getResources().getString(R.string.General));
            }else if(model.getCaptureType().equals("F")){
                holder.tvType.setText(context.getResources().getString(R.string.Flyer));
            }

            holder.rlImageList.setOnClickListener(view -> {
                Intent intent = new Intent(context, CaptureImagesDetailActivity.class);
                intent.putExtra("type",model.getCaptureType());
                intent.putExtra("image",String.valueOf(model.getImgUrl()));
                intent.putExtra("remark",String.valueOf(model.getRemark()));
                intent.putExtra("date",String.valueOf(model.getDate()));

                context.startActivity(intent);
            });
        }catch (Exception e){
            showAlertDialog(context.getResources().getString(R.string.alert), String.valueOf(e), context.getResources().getString(R.string.ok), "", "");

        }

    }

    @Override
    public int getItemCount() {
        return collectionHeaderDataModels.size();
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(context)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvType, tvCount,tvDate;
        RelativeLayout rlImageList;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            tvType = itemView.findViewById(R.id.tv_type);
            tvCount = itemView.findViewById(R.id.tv_image_count);
            tvDate= itemView.findViewById(R.id.tv_date);
            rlImageList= itemView.findViewById(R.id.rl_image_list);




        }
    }
    public void updateList(ArrayList<CaptureImageMerchandizingDataModel> list) {
        collectionHeaderDataModels = list;
        notifyDataSetChanged();

    }
}
