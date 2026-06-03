package com.product.sfa.inventory.inventoryreconfirmation.inventoryreconnew;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutListener;
import com.product.sfa.inventory.inventoryreconfirmation.NewItem;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmationBatchActivity;
import com.product.sfa.inventory.inventoryreconfirmation.serial.InvReconfirmationSerialActivity;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;

import java.util.ArrayList;

public class AddNonVanStkNewAdapter extends RecyclerView.Adapter<AddNonVanStkNewAdapter.MyViewHolder>{
    private final Context oContext;
    private ArrayList<RouteItemDataModel> pickItemLists;
    NewItem listner;
    TransferOutListener listener;
    Animation fadeInAnimation;
    LanguageManager languageManager;

    String isDecimal = "";
    String stkId,count;
    public AddNonVanStkNewAdapter(Context oContext, ArrayList<RouteItemDataModel> pickItemLists,String count) {
        this.oContext = oContext;
        this.pickItemLists = pickItemLists;
        this.count = count;
        this.listner = (NewItem) oContext;
        this.listener = (TransferOutListener) oContext;
        fadeInAnimation = AnimationUtils.loadAnimation(oContext, R.anim.dim_and_restore);
        languageManager = new LanguageManager(oContext);

    }

    @NonNull
    @Override
    public AddNonVanStkNewAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_add_non_van_stk_new, parent, false);
        return new AddNonVanStkNewAdapter.MyViewHolder(view,oContext);
    }

    @Override
    public void onBindViewHolder(@NonNull AddNonVanStkNewAdapter.MyViewHolder holder, int position) {
        try {

            final RouteItemDataModel model = pickItemLists.get(position);

            holder.tvPrdCode.setText(model.getPrd_code());
            if (languageManager.getLang().equals("en"))
                holder.tvProduct.setText(model.getItm_name());
            else
                holder.tvProduct.setText(model.getPrd_nameArabic());

            if (model.getSpec().equals("Y")) {

                holder.tvIsBatch.setVisibility(View.VISIBLE);
                holder.tvSerial.setVisibility(View.GONE);
            } else if (model.getSpec().equals("S")) {
                holder.tvSerial.setVisibility(View.VISIBLE);
                holder.tvIsBatch.setVisibility(View.GONE);

            } else {
                holder.tvIsBatch.setVisibility(View.GONE);
                holder.tvSerial.setVisibility(View.GONE);

            }

            holder.rlItemClick.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    holder.rlItemClick.startAnimation(fadeInAnimation);

                    if (model.getSpec().equals("Y")) {
                        Intent intent = new Intent(oContext, InvReconfirmationBatchNewActivity.class);
                        intent.putExtra("ItemID", model.getPrd_id());
                        intent.putExtra("ItemCode", model.getPrd_code());
                        if (languageManager.getLang().equals("en"))
                            intent.putExtra("ItemName", model.getItm_name());
                        else
                            intent.putExtra("ItemName", model.getPrd_nameArabic());
                        intent.putExtra("spec", model.getSpec());
                        intent.putExtra("index", count);
                        intent.putExtra("NewlyAdded", "");
                        intent.putExtra("NonVanStk", "yes");
                        intent.putExtra("pos", String.valueOf(position));
                        intent.putExtra("weighingItem", model.getWeighingItem());
                        ((AddNonVanStkNewActivity) oContext).startActivityForResult(intent, 1);

                    } else if (model.getSpec().equals("S")) {
                        Intent intent = new Intent(oContext, InvReconfirmationSerialNewActivity.class);
                        intent.putExtra("ItemID", model.getPrd_id());
                        intent.putExtra("ItemCode", model.getPrd_code());
                        if (languageManager.getLang().equals("en"))
                            intent.putExtra("ItemName", model.getItm_name());
                        else
                            intent.putExtra("ItemName", model.getPrd_nameArabic());
                        intent.putExtra("spec", model.getSpec());
                        intent.putExtra("index", count);
                        intent.putExtra("pos", String.valueOf(position));
                        intent.putExtra("NonVanStk", "yes");
                        intent.putExtra("NewlyAdded", "");
                        ((AddNonVanStkNewActivity) oContext).startActivityForResult(intent, 1);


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
    public static class MyViewHolder extends RecyclerView.ViewHolder {

        TextView tvProduct, tvSerial,tvPrdCode;
        RelativeLayout rlItemClick;
        TextView tvIsBatch;

        public MyViewHolder(@org.checkerframework.checker.nullness.qual.NonNull View itemView, Context context) {
            super(itemView);
            tvProduct = itemView.findViewById(R.id.tv_item_name_complete_adapter);
            tvPrdCode = itemView.findViewById(R.id.tv_item_code_complete_adapter);
            rlItemClick= itemView.findViewById(R.id.rl_complete_adapter);
            tvIsBatch = itemView.findViewById(R.id.tv_batch);
            tvSerial = itemView.findViewById(R.id.tv_serial);

        }
    }
    public void updateList(ArrayList<RouteItemDataModel> list) {
        pickItemLists = list;
        notifyDataSetChanged();

    }
}
