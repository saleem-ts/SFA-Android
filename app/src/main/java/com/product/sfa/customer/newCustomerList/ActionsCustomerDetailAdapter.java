package com.product.sfa.customer.newCustomerList;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.Dynamic.DynamicArrayList;
import com.product.sfa.customer.customeroperation.Dynamic.DynamicListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import java.util.ArrayList;
import java.util.List;

public class ActionsCustomerDetailAdapter extends RecyclerView.Adapter<ActionsCustomerDetailAdapter.ViewHolderItem>
        implements CustomAlertDialog.OnAlertButtonClickListeners{
    private List<DynamicArrayList> dynamicArrayLists;
    private Context cContext;
    DynamicListener listener;
    LanguageManager languageManager;
    Animation fadeInAnimation;


    public ActionsCustomerDetailAdapter(Context cContext, List<DynamicArrayList> dynamicArrayLists) {
        this.dynamicArrayLists = dynamicArrayLists;
        this.cContext = cContext;
        listener = (DynamicListener) cContext;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
        languageManager = new LanguageManager(cContext);

    }
    @Override
    public ActionsCustomerDetailAdapter.ViewHolderItem onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_actions_customers, parent, false);
        return new ActionsCustomerDetailAdapter.ViewHolderItem(view);
    }

    @Override
    public void onBindViewHolder(ViewHolderItem holder, int position) {
        DynamicArrayList list = dynamicArrayLists.get(position);
        try {
            holder.tvName.setText(list.getFnName());
            holder.iv_img.setImageDrawable(cContext.getResources().getDrawable(list.getImg()));

            if (!list.isEnable()) {
                holder.rlParent.setEnabled(false);
                holder.rlParent.setAlpha(0.5f);
            } else {
                holder.rlParent.setEnabled(true);
                holder.rlParent.setAlpha(1f);
            }

//        if (list.isDone()) {
//            holder.ivDoneImg.setVisibility(View.VISIBLE);
//        } else {
//            holder.ivDoneImg.setVisibility(View.GONE);
//        }

            holder.rlParent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    holder.rlParent.startAnimation(fadeInAnimation);
                    if (list.getId().equals("-1")) {
                        listener.OnClick("-1");
                    } else {
                        listener.OnClick(list.getId());
                    }
//                listener.OnClick(list.getId());
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
//
//        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
//        if (layoutParams instanceof GridLayoutManager.LayoutParams) {
//            GridLayoutManager.LayoutParams params = (GridLayoutManager.LayoutParams) layoutParams;
//
//            int totalWidth = holder.itemView.getWidth();
//            int spanCount = 4; // Assuming you have 4 columns
//            int width = totalWidth / spanCount - 30;
//            int height = 10;// Calculate the desired height based on your requirements
//
//            params.width = width;
//            params.height = height;
////            params.height = ViewGroup.LayoutParams.WRAP_CONTENT;
//            holder.itemView.setLayoutParams(params);
//        }

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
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

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        ImageView iv_img;
        RelativeLayout rlParent;
        ImageView ivDoneImg;
        TextView tvName;
        public ViewHolderItem(View view) {

            super(view);
            iv_img = itemView.findViewById(R.id.ivActionIcon);
            rlParent = itemView.findViewById(R.id.rlparent);
            tvName = itemView.findViewById(R.id.tvActionName);
//            ivDoneImg = itemView.findViewById(R.id.iv_ar_collection_checked);
        }
    }
    public void updateList(ArrayList<DynamicArrayList> list) {
        dynamicArrayLists = list;
        notifyDataSetChanged();

    }
}
