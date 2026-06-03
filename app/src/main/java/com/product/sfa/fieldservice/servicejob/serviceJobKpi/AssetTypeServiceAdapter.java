package com.product.sfa.fieldservice.servicejob.serviceJobKpi;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class AssetTypeServiceAdapter extends RecyclerView.Adapter<AssetTypeServiceAdapter.ViewHolderCustomer>{
    private Context cContext;
    private ArrayList<AssetTypeServiceDataModel> asst_list;
    ServiceJobAssetListener listener;
    Animation fadeInAnimation;
    private int selectedItem = RecyclerView.NO_POSITION;



    Boolean isEditing = false;
    String transaction_id, customer_id;

    public AssetTypeServiceAdapter(Context cContext,ArrayList<AssetTypeServiceDataModel> asst_list) {
        this.cContext = cContext;
        this.asst_list=asst_list;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);

        this.listener = (ServiceJobAssetListener) cContext;



    }

    @Override
    public AssetTypeServiceAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.asset_type_service_adapter, parent, false);

        return new AssetTypeServiceAdapter.ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull AssetTypeServiceAdapter.ViewHolderCustomer holder, int position) {

        final AssetTypeServiceDataModel model = asst_list.get(position);
//        holder.ivimg1.setImageDrawable(cContext.getResources().getDrawable(model.getPlanogram()));
        Picasso.get().load(model.getPlanogram()).into(holder.ivimg1);

        holder.tvCount.setText(model.getCount());
        holder.tvService.setText(model.getAssetTypeName());
        if (position == selectedItem) {
            holder.cvParent.setCardBackgroundColor(Color.parseColor("#CDE8F0")); // Change to selected color
        } else {
            holder.cvParent.setCardBackgroundColor(Color.parseColor("#ffffff")); // Change to normal color
        }
        holder.cvParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                holder.cvParent.startAnimation(fadeInAnimation);
                int previousSelectedItem = selectedItem;
                if (previousSelectedItem == holder.getAdapterPosition()) {
                    // Unselect the item
                    selectedItem = RecyclerView.NO_POSITION;
                } else {
                    // Select the clicked item
                    selectedItem = holder.getAdapterPosition();

                }

                // Notify adapter of item changes
                notifyItemChanged(previousSelectedItem);
                notifyItemChanged(selectedItem);

                // Call listener with appropriate action
                if (selectedItem != RecyclerView.NO_POSITION) {
                    listener.callPopup(model.getAssetTypeID());
                } else {
                    // Handle unselect action if needed
                    listener.unSelect("");


                }
            }
        });
    }
    public interface OnItemUnselectedListener {
        void onItemUnselected(int position);
    }

    @Override
    public int getItemCount() {

        return asst_list.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {
        ImageView ivimg1,ivNext;
        TextView tvCount,tvService;
        CardView cvParent;

        public ViewHolderCustomer(View view) {

            super(view);
            ivimg1 = itemView.findViewById(R.id.iv_card_1);
            ivNext = itemView.findViewById(R.id.iv_next);
            tvCount = itemView.findViewById(R.id.tv_card_1);
            tvService = itemView.findViewById(R.id.tv_sevice_name);
            cvParent = itemView.findViewById(R.id.cv_card_1);

        }
    }
    public void updateList(ArrayList<AssetTypeServiceDataModel> list) {
        asst_list = list;
        notifyDataSetChanged();
    }
}
