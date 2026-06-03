package com.product.sfa.merchandisingothers.feedback.ProductFeedback;

import android.content.Context;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.feedback.FeedbackDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;


public class ProductFeedbackItemListingAdapter extends RecyclerView.Adapter<ProductFeedbackItemListingAdapter.ViewHolder>{

    private String copPage = "customerOperation";
    private String ahPage = "AH";
    private Context cContext;
    private ArrayList<FeedbackDataModel> dataModel;
    String fromPage,cusId;
    ProductFeedbackClickListener listener;

    public ProductFeedbackItemListingAdapter(Context cContext, ArrayList<FeedbackDataModel> dataModel,String cusId) {
        this.cContext = cContext;
        this.dataModel = dataModel;
        this.fromPage = fromPage;
        this.cusId = cusId;
        this.listener=(ProductFeedbackClickListener) cContext;
    }

    @NonNull
    @Override
    public ProductFeedbackItemListingAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_feedback_itemlisting, parent, false);
        return new ProductFeedbackItemListingAdapter.ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(ProductFeedbackItemListingAdapter.ViewHolder holder, int position) {

        final FeedbackDataModel model = dataModel.get(position);
        holder.tvItemcode.setText(model.getPrd_Code());
        holder.tvItemname.setText(model.getPrd_Name());
        holder.tvItemcat.setText(model.getCat_Name());
        holder.tvitembrand.setText(model.getBrd_Name());
        holder.tvitemsubcat.setText(model.getSct_Name());
        String type=model.getProductType();
        Log.d(type, "type: ");

        if(type.equals("Profile Item"))
        {
            holder.tvItemtype.setText(cContext.getResources().getString(R.string.profile));
            holder.tvItemtype.setBackground(cContext.getResources().getDrawable(R.drawable.profile_bg));

        }
        else
        {
            holder.tvItemtype.setText(cContext.getResources().getString(R.string.ceo));
            holder.tvItemtype.setBackground(cContext.getResources().getDrawable(R.drawable.ceo_bg));
        }
        holder.rlHeader.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.onclick(position);
//                holder.rlItemParentLayout.startAnimation(fadeInAnimation);
//                if (model.getSpec().equals("Y")) {

//                    Intent intent = new Intent(cContext, ProductFeedbackActivity.class);
//                    intent.putExtra("customer_id", cusId);
//                    intent.putExtra("prdcode", model.getPrd_Code());
//                    intent.putExtra("prdid", model.getPrd_ID());
//                    intent.putExtra("prd_name", model.getPrd_Name());
//                    intent.putExtra("prd_cat", model.getCat_Name());
//                    intent.putExtra("prd_subcat", model.getSct_Name());
//                    intent.putExtra("prd_brand", model.getBrd_Name());
//                    intent.putExtra("currLUom", model.getCurrStkLUom());
//                    intent.putExtra("phyHQty", model.getPhyHQty());
//                    intent.putExtra("phyLQty", model.getPhyLQty());
//                    intent.putExtra("phyHUom", model.getPhyHUom());
//                    intent.putExtra("phyLUom", model.getPhyLUom());
//                    intent.putExtra("descHQty", model.getDescHQty());
//                    intent.putExtra("descLQty", model.getDescLQty());
//                    intent.putExtra("descHUom", model.getDescHUom());
//                    intent.putExtra("descLUom", model.getDescLUom());
//                    intent.putExtra("spec", model.getSpec());
//                    intent.putExtra("index", model.getIndex());
//                    intent.putExtra("pos", String.valueOf(position));
//                    intent.putExtra("headerId", id);

//                    cContext.startActivity(intent);

            }
        });


    }

    @Override
    public int getItemCount() {

        return dataModel.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemcode, tvItemname, tvItemtype,tvItemcat,tvitemsubcat,tvitembrand;
        RelativeLayout rlHeader;
        public ViewHolder(View view) {

            super(view);
            tvItemcode = itemView.findViewById(R.id.tv_item_code);
            tvItemname = itemView.findViewById(R.id.tv_item_name);
            tvItemtype = itemView.findViewById(R.id.tv_item_type);
            tvItemcat = itemView.findViewById(R.id.tv_item_category);
            tvitemsubcat = itemView.findViewById(R.id.tv_item_sub_category);
            tvitembrand = itemView.findViewById(R.id.tv_brand);
            rlHeader = itemView.findViewById(R.id.rl_collection_details);
        }
    }
    public void updateList(ArrayList<FeedbackDataModel> list) {
        this.dataModel = list;
        notifyDataSetChanged();
    }
}
