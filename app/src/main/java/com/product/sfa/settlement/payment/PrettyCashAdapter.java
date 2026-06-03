package com.product.sfa.settlement.payment;

import android.content.Context;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;


import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class PrettyCashAdapter extends  RecyclerView.Adapter<PrettyCashAdapter.ViewHolderCustomer> {
    private Context cContext;
    private ArrayList<PettyCashDataModel> invList;
    PrettyCashListener listener;

    public PrettyCashAdapter(Context cContext, ArrayList<PettyCashDataModel> invList) {
        this.cContext = cContext;
        this.invList = invList;
        listener = (PrettyCashListener) cContext;


    }


    @NonNull
    @Override
    public PrettyCashAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.pretty_cash_adapter, parent, false);

        return new PrettyCashAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull PrettyCashAdapter.ViewHolderCustomer holder, int position) {
        final PettyCashDataModel model = invList.get(position);
        holder.tvItemName.setText((model.getDesc()));
        holder.tvPcval.setText(model.getAmount());
//        Bitmap bitmap = BitmapFactory.decodeByteArray(model.getItem_img(), 0, model.getItem_img().length);
//        holder.ivAttachImage.setImageBitmap(bitmap);
        holder.ivAttachImage.setImageBitmap(model.getItemImg());
       // Picasso.get().load(String.valueOf(model.getItem_img())).into(holder.ivAttachImage);


        holder.rlClose.setOnClickListener(v -> {
//
            listener.cancel(position);
//
        });


    }

    @Override
    public int getItemCount() {
        return invList.size();    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {
        TextView tvItemNumber, tvItemName, tvinvoice, tvCsval,tvPcval,tvAmount,tvCs,tvPc,tvReason,tvImage;
        CardView cvImage;
        RelativeLayout rlDetail,rlClose;
        ImageView ivAttachImage;
        public ViewHolderCustomer(@NonNull @NotNull View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            tvPcval = itemView.findViewById(R.id.tv_pc_value);
            ivAttachImage = itemView.findViewById(R.id.iv_imageGallery);
            cvImage = itemView.findViewById(R.id.cv_image);
//            tvAmount = itemView.findViewById(R.id.tv_amount);
//            tvCs = itemView.findViewById(R.id.tv_cs);
//            tvPc = itemView.findViewById(R.id.tv_pc);
//            cvParent = itemView.findViewById(R.id.cv_credit_note_request);
//            rlDetail = itemView.findViewById(R.id.rl_detail);
//            tvReason = itemView.findViewById(R.id.tv_reason);
//            tvImage = itemView.findViewById(R.id.tv_image);
            rlClose = itemView.findViewById(R.id.rl_close);

        }
    }
    public void updateList(ArrayList<PettyCashDataModel> list) {
        invList = list;
        notifyDataSetChanged();

    }

}

