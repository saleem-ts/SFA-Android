package com.product.sfa.inventory.inventoryreconfirmation;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutListener;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmationBatchActivity;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.inventory.inventoryreconfirmation.serial.InvReconfirmationSerialActivity;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AddNonVanStkAdapter extends RecyclerView.Adapter<AddNonVanStkAdapter.MyViewHolder>{
    private final Context oContext;
    private ArrayList<RouteItemDataModel> pickItemLists;
    NewItem listner;
    TransferOutListener listener;
    Animation fadeInAnimation;
    LanguageManager languageManager;

    String isDecimal = "";
    String stkId,count;
    public AddNonVanStkAdapter(Context oContext, ArrayList<RouteItemDataModel> pickItemLists,String count) {
        this.oContext = oContext;
        this.pickItemLists = pickItemLists;
        this.count = count;
        this.listner = (NewItem) oContext;
        this.listener = (TransferOutListener) oContext;
        fadeInAnimation = AnimationUtils.loadAnimation(oContext, R.anim.dim_and_restore);
        languageManager = new LanguageManager(oContext);


    }

    @Override
    public AddNonVanStkAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_add_non_van_stk_, parent, false);
        return new AddNonVanStkAdapter.MyViewHolder(view,oContext);
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvProduct, tvSerial,tvPrdCode,tvProductDesc;
        RelativeLayout rlItemClick;
        TextView tvIsBatch;

        public MyViewHolder(@NonNull View itemView,Context context) {
            super(itemView);
            tvProduct = itemView.findViewById(R.id.tv_item_name_complete_adapter);
            tvPrdCode = itemView.findViewById(R.id.tv_item_code_complete_adapter);
            tvProductDesc= itemView.findViewById(R.id.tv_item_desc_order_detail_product1);
            rlItemClick= itemView.findViewById(R.id.rl_complete_adapter);
            tvIsBatch = itemView.findViewById(R.id.tv_batch);
            tvSerial = itemView.findViewById(R.id.tv_serial);

        }
    }

    @Override
    public void onBindViewHolder(final AddNonVanStkAdapter.@NonNull MyViewHolder holder, final int position) {
        try {

            final RouteItemDataModel model = pickItemLists.get(position);

            holder.tvPrdCode.setText(model.getPrd_code());
            if (languageManager.getLang().equals("en"))
                holder.tvProduct.setText(model.getItm_name());
            else
                holder.tvProduct.setText(model.getPrd_nameArabic());

            if (model.getSpec().equals("Y")) {

                holder.tvIsBatch.setVisibility(View.VISIBLE);
                holder.tvIsBatch.setText(R.string.batch);
                holder.tvIsBatch.setBackground(oContext.getResources().getDrawable(R.drawable.batch_bg));

            } else if (model.getSpec().equals("S")) {
                holder.tvIsBatch.setVisibility(View.VISIBLE);
                holder.tvIsBatch.setText(R.string.serial);
                holder.tvIsBatch.setBackground(oContext.getResources().getDrawable(R.drawable.batch_serial));
            } else {

                holder.tvIsBatch.setVisibility(View.GONE);

            }

            holder.rlItemClick.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlItemClick.startAnimation(fadeInAnimation);

                    if (model.getSpec().equals("Y")) {
                        Intent intent = new Intent(oContext, InvReconfirmationBatchActivity.class);
                        intent.putExtra("ItemID", model.getPrd_id());
                        intent.putExtra("ItemCode", model.getPrd_code());
                        if (languageManager.getLang().equals("en"))
                            intent.putExtra("ItemName", model.getItm_name());
                        else
                            intent.putExtra("ItemName", model.getPrd_nameArabic());
                        intent.putExtra("spec", model.getSpec());
                        intent.putExtra("index", count);
                        intent.putExtra("NewlyAdded", "");
                        intent.putExtra("pos", String.valueOf(position));
                        intent.putExtra("weighingItem", model.getWeighingItem());
                        ((AddNonVanStkActivity) oContext).startActivityForResult(intent, 1);

                    } else if (model.getSpec().equals("S")) {
                        Intent intent = new Intent(oContext, InvReconfirmationSerialActivity.class);
                        intent.putExtra("ItemID", model.getPrd_id());
                        intent.putExtra("ItemCode", model.getPrd_code());
                        if (languageManager.getLang().equals("en"))
                            intent.putExtra("ItemName", model.getItm_name());
                        else
                            intent.putExtra("ItemName", model.getPrd_nameArabic());
                        intent.putExtra("spec", model.getSpec());
                        intent.putExtra("index", count);
                        intent.putExtra("pos", String.valueOf(position));
                        intent.putExtra("NewlyAdded", "");
                        ((AddNonVanStkActivity) oContext).startActivityForResult(intent, 1);


                    } else {
                        listener.OpenPopup(position, (model.getIndex()));
                    }

                }
            });
        }catch (Exception e)
        {
            e.printStackTrace();
        }

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public int getItemViewType(int position) {
        return super.getItemViewType(position);
    }

    @Override
    public int getItemCount() {
        return pickItemLists.size();
    }

    public void updateList(ArrayList<RouteItemDataModel> list) {
        pickItemLists = list;
        notifyDataSetChanged();

    }
}
