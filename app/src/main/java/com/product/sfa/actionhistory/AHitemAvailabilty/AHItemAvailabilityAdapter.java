package com.product.sfa.actionhistory.AHitemAvailabilty;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.Filter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.chauthai.swipereveallayout.SwipeRevealLayout;
import com.chauthai.swipereveallayout.ViewBinderHelper;
import com.product.sfa.Models.ProductPriceModel;
import com.product.sfa.R;
import com.product.sfa.listeners.RecyclerViewClickListener;
import com.product.sfa.merchandising.home.ItemAvailability.AddItemAvailabilityFragment;
import com.product.sfa.merchandising.home.ItemAvailability.AddItemDialog;
import com.product.sfa.merchandising.home.ItemAvailability.AddItemListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapterTemp;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemPricingTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemPricingModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class AHItemAvailabilityAdapter extends RecyclerView.Adapter implements CustomAlertDialog.OnAlertButtonClickListeners{
    String ahPage = "ah";
    Boolean isEditing = false;
    private Context mContext;
    private ArrayList<CustomerItemDataModel> itemList;
    private final int viewType;

    AddItemListener listenerAdditem;
    public final ViewBinderHelper viewBinderHelper = new ViewBinderHelper();
    String fromPage,transactionId;
    LanguageManager languageManager;
    Animation fadeInAnimation;


    public AHItemAvailabilityAdapter(Context mContext, ArrayList<CustomerItemDataModel> itemList, int viewType, String fromPage,String transactionId) {
        this.mContext = mContext;
        this.itemList = itemList;
        this.viewType = viewType;
        viewBinderHelper.setOpenOnlyOne(true);
        this.fromPage = fromPage;
        this.transactionId = transactionId;
        fadeInAnimation = AnimationUtils.loadAnimation(mContext, R.anim.dim_and_restore);
        languageManager = new LanguageManager(mContext);
    }

    public int getViewType(int pos) {
        return viewType;
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View itemView;
        switch (this.viewType) {

            //
            case Variables
                    .ITEM_AVAILABLITY_LIST_VIEW_TYPE:
                listenerAdditem = (AddItemListener) mContext;
                itemView = LayoutInflater.from(parent.getContext())
                        //.inflate(R.layout.adapter_item_availability_list, parent, false);
                        .inflate(R.layout.adapter_item_availability_list1, parent, false);
                return new AHItemAvailabilityAdapter.ItemAvailablityListViewHolder(itemView);
            default:
                return null;
        }


    }

    @Override
    public void onBindViewHolder(RecyclerView.@NonNull ViewHolder holder, int position) {
        final CustomerItemDataModel data = itemList.get(holder.getAdapterPosition());
        if (data != null) {
            switch (viewType) {

                case Variables
                        .ITEM_AVAILABLITY_LIST_VIEW_TYPE: {
                    AHItemAvailabilityAdapter.ItemAvailablityListViewHolder itemAvailablityListViewHolder = ((AHItemAvailabilityAdapter.ItemAvailablityListViewHolder) holder);
                    /// Bind values here

                    itemAvailablityListViewHolder.tv_itemName.setText(data.getPrd_name());
                    itemAvailablityListViewHolder.et_stock_count.setEnabled(false);
                    itemAvailablityListViewHolder.et_stock_count.setFocusable(false);
                    itemAvailablityListViewHolder.et_stock_count.setClickable(false);
                    itemAvailablityListViewHolder.et_stock_count.setText(data.getAvailableStock());

                    itemAvailablityListViewHolder.tv_itemBrand.setText(data.getBrdName());
                    itemAvailablityListViewHolder.tv_itemCode.setText(data.getPrd_code());
                    itemAvailablityListViewHolder.tv_subCategory.setText(data.getSubCatName());
                    itemAvailablityListViewHolder.tv_category.setText(data.getCatName());
                    itemAvailablityListViewHolder.iv_no.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));
                    itemAvailablityListViewHolder.iv_yes.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));

                    if (data.getIs_available().equals("Y")) {
                        itemAvailablityListViewHolder.iv_yes.setImageDrawable(mContext.getResources().getDrawable(R.drawable.selected_radio, null));
                        itemAvailablityListViewHolder.iv_no.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));
                        itemAvailablityListViewHolder.rl_stock.setVisibility(View.VISIBLE);
                        itemAvailablityListViewHolder.et_stock_count.setText(data.getAvailableStock());
//                        ItemAvilabiltyTableAdapterTemp.UpdateDataAllYes(data.getPrdID(), "Y", data.getTransactionID(), data.getCustomerID(), data.getStock());


                    } else if (data.getIs_available().equals("N")) {
                        itemAvailablityListViewHolder.iv_yes.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));
                        itemAvailablityListViewHolder.iv_no.setImageDrawable(mContext.getResources().getDrawable(R.drawable.selected_radio, null));
                        itemAvailablityListViewHolder.rl_stock.setVisibility(View.GONE);
                    } else {
                        itemAvailablityListViewHolder.iv_no.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));
                        itemAvailablityListViewHolder.iv_yes.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));
                        itemAvailablityListViewHolder.rl_stock.setVisibility(View.GONE);

                    }

//

                    if (!(data.getReason().equals("")||data.getRemark().equals(""))) {
                        itemAvailablityListViewHolder.ivNotify.setVisibility(View.VISIBLE);
                    } else {
                        itemAvailablityListViewHolder.ivNotify.setVisibility(View.INVISIBLE);
                    }

                    itemAvailablityListViewHolder.ll_item_available.setOnClickListener(v -> {

                        String avail;
                        String desc;
                        String reason = data.getReason();
                        if (reason != null && !reason.isEmpty()){
                            avail = data.getIs_available();
                            desc = data.getRemark();
                            reason = data.getReason();
                        }else{
                            avail = data.getIs_available();
                            desc = data.getRemark();
                            reason = data.getReason();
                        }

                        AddItemAvailabilityFragment frag = new AddItemAvailabilityFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("itemName", data.getPrd_name());
                        bundle.putString("itemID", data.getPrd_id());
                        bundle.putString("itemSubCategory", data.getSubCatName());
                        bundle.putString("itemCategory", data.getCatName());
                        bundle.putString("itemCode", data.getPrd_code());
//                        bundle.putString("cusID", data.getCus());
                        bundle.putString("transID", transactionId);
                        bundle.putString("brandID", data.getBrdId());
                        bundle.putString("brandName", data.getBrdName());
                        bundle.putString("isAvailable", avail);
                        bundle.putString("reasonId", reason);
                        bundle.putString("desc", desc);
                        bundle.putInt("pos", position);
//                        bundle.putInt("index", data.getIndex());
                        bundle.putString("fromPage", fromPage);
                        frag.setArguments(bundle);
                        frag.show(((AppCompatActivity) mContext).getSupportFragmentManager(),
                                "ItemAvailablityFrag");
                    });

                }
                break;
            }

        }
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }


    public static class ItemPricingListViewHolder extends RecyclerView.ViewHolder {
        // cast views here
        TextView tv_itemNameList, tv_itemCodeList, tv_itemBrand, tv_unitOfMeasure,
                tv_sellPrice, tv_retailPrice;
        ImageView ivGreenTick;
        LinearLayout ll_uom_sellPrice;
        RelativeLayout rl_item_parent_view, rl_remove;
        public SwipeRevealLayout swipeLayout;

        public ItemPricingListViewHolder(View itemView) {
            super(itemView);
            ll_uom_sellPrice = itemView.findViewById(R.id.ll_uom_sell_price_item_list_adapter);
            tv_itemNameList = itemView.findViewById(R.id.tv_item_name_item_pricing_adapter);

            tv_itemCodeList = itemView.findViewById(R.id.tv_item_code_item_pricing_adapter);
            tv_itemBrand = itemView.findViewById(R.id.tv_brand_item_pricing_adapter);
            tv_unitOfMeasure = itemView.findViewById(R.id.tv_item_uom);
            tv_sellPrice = itemView.findViewById(R.id.tv_item_sell_price_item_pricing_adapter);
            tv_retailPrice = itemView.findViewById(R.id.tv_item_total_item_pricing_adapter);
            rl_item_parent_view = itemView.findViewById(R.id.rl_item_pricing_adapter);
            ivGreenTick = itemView.findViewById(R.id.iv_item_added_tick);
            swipeLayout = itemView.findViewById(R.id.sw_swipe_layout);
            rl_remove = itemView.findViewById(R.id.rel_delete);
        }
    }


    public static class ItemAvailablityListViewHolder extends RecyclerView.ViewHolder {
        // cast views here
        TextView tv_itemName, tv_itemCode, tv_itemBrand, tv_subCategory, tv_category;
        LinearLayout ll_item_available, ll_availablity_button_layout, ll_yes, ll_no;
        RelativeLayout rl_item_parent_view, rl_remove, rl_item_uom, rl_stock;
        ImageView iv_yes, iv_no;
        ImageView ivNotify;
        EditText et_stock_count;

        public ItemAvailablityListViewHolder(View itemView) {
            super(itemView);

            tv_itemName = itemView.findViewById(R.id.tv_item_name);
            et_stock_count = itemView.findViewById(R.id.et_stock_count);
            rl_stock = itemView.findViewById(R.id.rl_stock);
            tv_category = itemView.findViewById(R.id.tv_item_category);
            tv_subCategory = itemView.findViewById(R.id.tv_item_subcategory);
            tv_itemCode = itemView.findViewById(R.id.tv_item_code);
            tv_itemBrand = itemView.findViewById(R.id.tv_item_brand);
            rl_item_parent_view = itemView.findViewById(R.id.rl_item_parent_view);
            rl_remove = itemView.findViewById(R.id.rel_delete);
            rl_item_uom = itemView.findViewById(R.id.rl_item_uom);
            ll_item_available = itemView.findViewById(R.id.ll_item_available);
            ll_availablity_button_layout = itemView.findViewById(R.id.ll_availablity_button_layout);
            ll_yes = itemView.findViewById(R.id.ll_item_available_yes);
            ll_no = itemView.findViewById(R.id.ll_item_available_no);
            iv_yes = itemView.findViewById(R.id.iv_radio_yes);
            iv_no = itemView.findViewById(R.id.iv_radio_no);
            ivNotify = itemView.findViewById(R.id.iv_noty);


        }
    }

    public void updateList(ArrayList<CustomerItemDataModel> list) {
        itemList = list;
        notifyDataSetChanged();
    }


}
