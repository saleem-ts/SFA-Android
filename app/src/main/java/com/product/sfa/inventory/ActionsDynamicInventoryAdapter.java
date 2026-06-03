package com.product.sfa.inventory;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.Dynamic.DynamicArrayList;
import com.product.sfa.customer.customeroperation.Dynamic.DynamicListener;
import com.product.sfa.customer.newCustomerList.ActionsCustomerDetailAdapter;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;

import java.util.ArrayList;
import java.util.List;

public class ActionsDynamicInventoryAdapter extends RecyclerView.Adapter<ActionsDynamicInventoryAdapter.ViewHolderItem>
        implements CustomAlertDialog.OnAlertButtonClickListeners{
    private List<DynamicArrayList> dynamicArrayLists;
    private Context cContext;
    DynamicInventoryListener listener;
    LanguageManager languageManager;
    Animation fadeInAnimation;
    public static boolean isItemClicked = false;
    private long lastClickTime = 0;



    public ActionsDynamicInventoryAdapter(Context cContext, List<DynamicArrayList> dynamicArrayLists) {
        this.dynamicArrayLists = dynamicArrayLists;
        this.cContext = cContext;
        listener = (DynamicInventoryListener) cContext;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
        languageManager = new LanguageManager(cContext);

    }
    @NonNull
    @Override
    public ActionsDynamicInventoryAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_actions_inventory, parent, false);
        return new ActionsDynamicInventoryAdapter.ViewHolderItem(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ActionsDynamicInventoryAdapter.ViewHolderItem holder, int position) {
        DynamicArrayList list = dynamicArrayLists.get(position);
        try {
            holder.tvName.setText(list.getFnName());
            holder.tvDescription.setText(list.getDesc());
            holder.iv_img.setImageDrawable(cContext.getResources().getDrawable(list.getImg()));

            if (!list.isEnable()) {
                holder.rlParent.setEnabled(false);
                holder.rlParent.setAlpha(0.5f);
            } else {
                holder.rlParent.setEnabled(true);
                holder.rlParent.setAlpha(1f);
            }

            holder.rlParent.setOnClickListener(v -> {

                long currentTime = System.currentTimeMillis();

                // 🚫 Block clicks within 800ms
                if (currentTime - lastClickTime < 1500) {
                    return;
                }

                lastClickTime = currentTime;

                holder.rlParent.startAnimation(fadeInAnimation);

                listener.OnClick(list.getId());
            });

//            holder.rlParent.setOnClickListener(v -> {
//
//                // 🚫 Block if already clicked OR disabled
//                if (isItemClicked || !holder.rlParent.isEnabled()) return;
//
//                isItemClicked = true; // 🔒 global lock
//
//                holder.rlParent.setEnabled(false); // 🔒 view-level lock
//
//                holder.rlParent.startAnimation(fadeInAnimation);
//
//                listener.OnClick(list.getId());
//            });
//            holder.rlParent.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//
//                    holder.rlParent.startAnimation(fadeInAnimation);
//                    listener.OnClick(list.getId());
//                }
//            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
        }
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
    public class ViewHolderItem extends RecyclerView.ViewHolder {
        ImageView iv_img;
        RelativeLayout rlParent;
        TextView tvName,tvDescription;
        public ViewHolderItem(View view) {

            super(view);
            iv_img = itemView.findViewById(R.id.iv_actions);
            rlParent = itemView.findViewById(R.id.rlparent);
            tvName = itemView.findViewById(R.id.tv_action_name);
            tvDescription = itemView.findViewById(R.id.tv_action_description);
        }
    }
    public void updateList(ArrayList<DynamicArrayList> list) {
        dynamicArrayLists = list;
        notifyDataSetChanged();

    }
}
