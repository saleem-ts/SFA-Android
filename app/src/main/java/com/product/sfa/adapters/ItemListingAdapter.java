package com.product.sfa.adapters;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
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
import com.product.sfa.merchandising.home.ItemAvailability.AddItemAvailabilityFragment;
import com.product.sfa.listeners.RecyclerViewClickListener;
import com.product.sfa.merchandising.home.ItemAvailability.AddItemDialog;
import com.product.sfa.merchandising.home.ItemAvailability.AddItemListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapterTemp;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemPricingTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemPricingModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class ItemListingAdapter extends RecyclerView.Adapter implements CustomAlertDialog.OnAlertButtonClickListeners {

    String ahPage = "ah";
    Boolean isEditing = false;
    private Context mContext;
    private ArrayList<ProductPriceModel> itemList;
    private ArrayList<ProductPriceModel> mFilterList;
    private ItemListingAdapter.ValueFilter valueFilter;
    private final int viewType;
    RelativeLayout rlparent;
    RecyclerViewClickListener listener;
    AddItemListener listenerAdditem;
    public final ViewBinderHelper viewBinderHelper = new ViewBinderHelper();
    String fromPage;
    LanguageManager languageManager;
    Animation fadeInAnimation;


    public ItemListingAdapter(Context mContext, ArrayList<ProductPriceModel> itemList, int viewType, String fromPage) {
        this.mContext = mContext;
        this.itemList = itemList;
        this.mFilterList = (ArrayList<ProductPriceModel>) itemList;
        this.viewType = viewType;
        viewBinderHelper.setOpenOnlyOne(true);
        this.fromPage = fromPage;
        fadeInAnimation = AnimationUtils.loadAnimation(mContext, R.anim.dim_and_restore);
        ItemAvilabiltyTableAdapterTemp.init(mContext);
        ItemPricingTableAdapter.init(mContext);


        languageManager = new LanguageManager(mContext);
    }

    public int getViewType(int pos) {
        return viewType;
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View itemView;
        ItemPricingTableAdapter.init(mContext);
        switch (this.viewType) {
            case Variables
                    .ITEM_PRICE_LIST_VIEW_TYPE:
                listener = (RecyclerViewClickListener) mContext;
                itemView = LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.adapter_item_pricing, parent, false);
                return new ItemPricingListViewHolder(itemView);
            case Variables
                    .ITEM_PRICE_ADD_ITEM_LIST_VIEW_TYPE:
                itemView = LayoutInflater.from(parent.getContext())
                        .inflate(R.layout.adapter_add_item_item_pricing, parent, false);
                return new ItemPricingAddItemListViewHolder(itemView);
            case Variables
                    .ITEM_AVAILABLITY_LIST_VIEW_TYPE:
                listenerAdditem = (AddItemListener) mContext;
                itemView = LayoutInflater.from(parent.getContext())
                        //.inflate(R.layout.adapter_item_availability_list, parent, false);
                        .inflate(R.layout.adapter_item_availability_list1, parent, false);
                return new ItemAvailablityListViewHolder(itemView,new CustomTextWatcher());
            default:
                return null;
        }


    }

    @Override
    public void onBindViewHolder(RecyclerView.@NonNull ViewHolder holder, int position) {
        final ProductPriceModel data = itemList.get(holder.getAdapterPosition());
        if (data != null) {
                switch (viewType) {
                    case Variables
                            .ITEM_PRICE_LIST_VIEW_TYPE: {
                        ItemPricingListViewHolder itemPricingListViewHolder = ((ItemPricingListViewHolder) holder);


                        itemPricingListViewHolder.tv_sellPrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(data.getSellPrice())));
                        itemPricingListViewHolder.tv_itemNameList.setText(data.getProductName());

                        itemPricingListViewHolder.tv_retailPrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(data.getRetailPrice())));

                        itemPricingListViewHolder.tv_itemCodeList.setText(data.getCode());
                        itemPricingListViewHolder.tv_unitOfMeasure.setText(data.getUnitOfMeasure());
                        itemPricingListViewHolder.tv_itemBrand.setText(data.getBrand());


                        viewBinderHelper.bind(((ItemPricingListViewHolder) holder).swipeLayout, data.getPrdID());
                        viewBinderHelper.closeLayout(data.getPrdID());
                        itemPricingListViewHolder.rl_remove.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                if (listener != null) {
//                                alertRemove(position);
                                    listener.onItemRemoveClicked(position, "item");
                                    //   listener.onItemAcceptClicked(position);
                                }
                            }
                        });
                        viewBinderHelper.setOpenOnlyOne(true);
                        if (fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("kpi")) {
                            itemPricingListViewHolder.swipeLayout.setLockDrag(true);
                        }

                    }
                    break;
                    case Variables
                            .ITEM_PRICE_ADD_ITEM_LIST_VIEW_TYPE: {
                        ItemPricingAddItemListViewHolder itemPricingListViewHolder =
                                ((ItemPricingAddItemListViewHolder) holder);

                        itemPricingListViewHolder.tv_itemNameAdd.setText(data.getProductName());
                        itemPricingListViewHolder.tv_itemCodeAdd.setText(data.getCode());
                        itemPricingListViewHolder.tv_itemBrand.setText(data.getBrand());
                        if (checkItemPriceAlreadyAdded(data.getPrdID())) {
                            itemPricingListViewHolder.ivGreenTick.setVisibility(View.VISIBLE);
                        } else {
                            itemPricingListViewHolder.ivGreenTick.setVisibility(View.GONE);
                        }
                        // Add Listener if required

                        itemPricingListViewHolder.rl_item_uom.setOnClickListener(v -> {

                            Bundle bundle = new Bundle();
                            AddItemDialog dialog = new AddItemDialog();
                            bundle.putString("itemName", data.getProductName());
//                        bundle.putString("itemName", data.getProductNameArabic());
//                        bundle.putString("itemName", data.getProductName());
//                        bundle.putString("itemName", data.getProductNameArabic());
                            bundle.putString("itemID", data.getPrdID());
                            bundle.putString("itemSubCategory", data.getSubCatId());
                            bundle.putString("itemCategory", data.getCatID());
                            bundle.putString("itemSellPrice", data.getSellPrice());
                            bundle.putString("itemCode", data.getCode());
                            bundle.putString("cusID", data.getCustomerID());
                            bundle.putString("transID", data.getTransactionID());
                            bundle.putString("brandID", data.getBrandID());
                            bundle.putString("brandName", data.getBrand());
                            dialog.setArguments(bundle);
                            dialog.show(((AppCompatActivity) mContext).getSupportFragmentManager(),
                                    "AddItemDetail");
                        });
                        // itemPricingListViewHolder.rl_item_parent_view.setOnClickListener(v -> itemPricingListViewHolder.rl_item_parent_view.performClick());
                    }
                    break;
                    case Variables
                            .ITEM_AVAILABLITY_LIST_VIEW_TYPE: {
                        ItemAvailablityListViewHolder itemAvailablityListViewHolder = ((ItemAvailablityListViewHolder) holder);
//                    updateItemView(itemAvailablityListViewHolder, data);

//                    itemAvailablityListViewHolder.et_stock_count.setOnEditorActionListener(new TextView.OnEditorActionListener() {
//                        @Override
//                        public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
//                            if (actionId == EditorInfo.IME_ACTION_DONE) {
//                                String stockCountText = itemAvailablityListViewHolder.et_stock_count.getText().toString();
//                                ItemAvilabiltyTableAdapterTemp.insertStock(data.getPrdID(),data.getIsAvailable(),stockCountText,data.getTransactionID(),data.getCustomerID());
//                                v.clearFocus();  // Explicitly clear focus
//                                InputMethodManager imm = (InputMethodManager) v.getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
//                                imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
//                                return true;
//                            }
//                            return false;
//                        }
//
//
//                    });
                        itemAvailablityListViewHolder.et_stock_count.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                            @Override
                            public void onFocusChange(View view, boolean hasFocus) {
                                if (hasFocus) {
                                    if (itemAvailablityListViewHolder.et_stock_count.getText().toString().equals("0")) {
                                        itemAvailablityListViewHolder.et_stock_count.getText().clear();
                                    }
                                    itemAvailablityListViewHolder.textWatcher.updatePosition(position, "quantity", itemAvailablityListViewHolder.et_stock_count, data);
                                    itemAvailablityListViewHolder.et_stock_count.addTextChangedListener(itemAvailablityListViewHolder.textWatcher);

                                    isEditing = true;
                                } else {
                                    itemAvailablityListViewHolder.et_stock_count.removeTextChangedListener(itemAvailablityListViewHolder.textWatcher);
                                    isEditing = false;

                                    // Clear the focus explicitly after removing the TextWatcher
                                    itemAvailablityListViewHolder.et_stock_count.clearFocus();
                                }
                            }
                        });
                        /// Bind values here

                        itemAvailablityListViewHolder.tv_itemName.setText(data.getProductName());
                        itemAvailablityListViewHolder.et_stock_count.setText(data.getStock());


                        //
                        itemAvailablityListViewHolder.tv_itemBrand.setText(data.getBrand());
                        itemAvailablityListViewHolder.tv_itemCode.setText(data.getCode());
                        itemAvailablityListViewHolder.tv_subCategory.setText(data.getSubCategory());
                        itemAvailablityListViewHolder.tv_category.setText(data.getCategory());
                        itemAvailablityListViewHolder.iv_no.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));
                        itemAvailablityListViewHolder.iv_yes.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));

                        if (data.getIsAvailable().equals("Y")) {
                            itemAvailablityListViewHolder.iv_yes.setImageDrawable(mContext.getResources().getDrawable(R.drawable.selected_radio, null));
                            itemAvailablityListViewHolder.iv_no.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));
                            itemAvailablityListViewHolder.rl_stock.setVisibility(View.VISIBLE);
                            itemAvailablityListViewHolder.et_stock_count.setText(data.getStock());
                            ItemAvilabiltyTableAdapterTemp.UpdateDataAllYes(data.getPrdID(), "Y", data.getTransactionID(), data.getCustomerID(), data.getStock());


                        } else if (data.getIsAvailable().equals("N")) {
                            itemAvailablityListViewHolder.iv_yes.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));
                            itemAvailablityListViewHolder.iv_no.setImageDrawable(mContext.getResources().getDrawable(R.drawable.selected_radio, null));
                            itemAvailablityListViewHolder.rl_stock.setVisibility(View.GONE);
                        } else {
                            itemAvailablityListViewHolder.iv_no.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));
                            itemAvailablityListViewHolder.iv_yes.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));
                            itemAvailablityListViewHolder.rl_stock.setVisibility(View.GONE);

                        }

                        if (!(fromPage.equals(ahPage) || fromPage.equals("kpi") || fromPage.equals("ahHome"))) {
                            itemAvailablityListViewHolder.et_stock_count.setEnabled(true);
                            itemAvailablityListViewHolder.ll_yes.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    itemAvailablityListViewHolder.iv_yes.setImageDrawable(mContext.getResources().getDrawable(R.drawable.selected_radio, null));
                                    itemAvailablityListViewHolder.iv_no.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));
                                    data.setIsAvailable("Y");
                                    data.setStock(itemAvailablityListViewHolder.et_stock_count.getText().toString());
                                    ItemAvilabiltyTableAdapterTemp.UpdateDataAllYes(data.getPrdID(), "Y", data.getTransactionID(), data.getCustomerID(), data.getStock());

                                    notifyItemChanged(position);
                                    listenerAdditem.SelectionChanged(position);
                                }
                            });
                            itemAvailablityListViewHolder.ll_no.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    itemAvailablityListViewHolder.iv_yes.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));
                                    itemAvailablityListViewHolder.iv_no.setImageDrawable(mContext.getResources().getDrawable(R.drawable.selected_radio, null));
                                    data.setIsAvailable("N");
                                    data.setStock("0");
                                    ItemAvilabiltyTableAdapterTemp.UpdateDataAllYes(data.getPrdID(), "N", data.getTransactionID(), data.getCustomerID(), data.getStock());
                                    notifyItemChanged(position);
                                    listenerAdditem.SelectionChanged(position);
                                }
                            });
                        }

//                    if (!data.getReasonId().equals("") || !data.getDesc().equals("") ||
//                            data.getReasonId().length() != 0 || data.getDesc().length() != 0) {


                        if (data.getNotify().equals("Y")) {
                            itemAvailablityListViewHolder.ivNotify.setVisibility(View.VISIBLE);
                            //   itemAvailablityListViewHolder.ll_item_available.setBackgroundColor(mContext.getResources().getColor(R.color.green_2));
                        } else {
                            itemAvailablityListViewHolder.ivNotify.setVisibility(View.INVISIBLE);
                        }

                        itemAvailablityListViewHolder.ll_item_available.setOnClickListener(v -> {

                            String avail;
                            String desc;
                            String reason = ItemAvilabiltyTableAdapter.IsIdExitsReason(data.getPrdID(), data.getTransactionID());
                            if (reason != null && !reason.isEmpty()){
                                avail = ItemAvilabiltyTableAdapter.IsIdExitsAvail(data.getPrdID(), data.getTransactionID());
                                desc = ItemAvilabiltyTableAdapter.IsIdExitsDesc(data.getPrdID(), data.getTransactionID());
                                reason = ItemAvilabiltyTableAdapter.IsIdExitsReason(data.getPrdID(), data.getTransactionID());
                            }else{
                                avail = ItemAvilabiltyTableAdapterTemp.IsIdExitsAvail(data.getPrdID(), data.getTransactionID());
                                desc = ItemAvilabiltyTableAdapterTemp.IsIdExitsDesc(data.getPrdID(), data.getTransactionID());
                                reason = ItemAvilabiltyTableAdapterTemp.IsIdExitsReason(data.getPrdID(), data.getTransactionID());
                            }

                            AddItemAvailabilityFragment frag = new AddItemAvailabilityFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("itemName", data.getProductName());
                            bundle.putString("itemID", data.getPrdID());
                            bundle.putString("itemSubCategory", data.getSubCategory());
                            bundle.putString("itemCategory", data.getCategory());
                            bundle.putString("itemCode", data.getCode());
                            bundle.putString("cusID", data.getCustomerID());
                            bundle.putString("transID", data.getTransactionID());
                            bundle.putString("brandID", data.getBrandID());
                            bundle.putString("brandName", data.getBrand());
                            bundle.putString("isAvailable", avail);
                            bundle.putString("reasonId", reason);
                            bundle.putString("desc", desc);
                            bundle.putInt("pos", position);
                            bundle.putInt("index", data.getIndex());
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
//    private void updateItemView(ItemAvailablityListViewHolder itemAvailablityListViewHolder, ProductPriceModel data) {
//        if (data.getIsAvailable().equals("Y")) {
//            itemAvailablityListViewHolder.iv_yes.setImageDrawable(mContext.getResources().getDrawable(R.drawable.selected_radio, null));
//            itemAvailablityListViewHolder.iv_no.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));
//            itemAvailablityListViewHolder.rl_stock.setVisibility(View.VISIBLE);
//            itemAvailablityListViewHolder.et_stock_count.setText(data.getStock());
//            ItemAvilabiltyTableAdapterTemp.UpdateDataAllYes(data.getPrdID(),"Y",data.getTransactionID(),data.getCustomerID(),data.getStock());
//
//
//        } else if (data.getIsAvailable().equals("N")) {
//            itemAvailablityListViewHolder.iv_yes.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));
//            itemAvailablityListViewHolder.iv_no.setImageDrawable(mContext.getResources().getDrawable(R.drawable.selected_radio, null));
//            itemAvailablityListViewHolder.rl_stock.setVisibility(View.GONE);
//        }else
//        {
//            itemAvailablityListViewHolder.iv_no.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));
//            itemAvailablityListViewHolder.iv_yes.setImageDrawable(mContext.getResources().getDrawable(R.drawable.unselected_radio, null));
//            itemAvailablityListViewHolder.rl_stock.setVisibility(View.GONE);
//
//        }
//    }
    @Override
    public int getItemCount() {
        return itemList.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (tag.equals("remove")) {
            listener.onItemRemoveClicked(Integer.parseInt(String.valueOf(supplementaryValues)), "Item");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public void alertRemove(int pos) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setDescription(mContext.getString(R.string.Do_you_want_to_delete_price_list_of_this_item))
                .setPositiveButtonText(mContext.getString(R.string.yes))
                .setNegativeButtonText(mContext.getString(R.string.no))
                .setTag("remove")
                .setListener(this)
                .isCancelable(false)
                .setSupplementValues(pos)
                .show();
    }


    public static class ItemPricingListViewHolder extends RecyclerView.ViewHolder {
        // cast views here
        TextView tv_itemNameList, tv_itemCodeList, tv_itemBrand, tv_subCategory, tv_category, tv_unitOfMeasure,
                tv_sellPrice, tv_retailPrice;
        ImageView ivGreenTick;
        LinearLayout ll_uom_sellPrice;
        RelativeLayout rl_item_parent_view, rl_remove;
        public SwipeRevealLayout swipeLayout;

        public ItemPricingListViewHolder(View itemView) {
            super(itemView);
          ll_uom_sellPrice = itemView.findViewById(R.id.ll_uom_sell_price_item_list_adapter);
            tv_itemNameList = itemView.findViewById(R.id.tv_item_name_item_pricing_adapter);
//            tv_category = itemView.findViewById(R.id.tv_item_category);
//            tv_subCategory = itemView.findViewById(R.id.tv_item_subcategory);
            tv_itemCodeList = itemView.findViewById(R.id.tv_item_code_item_pricing_adapter);
            tv_itemBrand = itemView.findViewById(R.id.tv_brand_item_pricing_adapter);
            tv_unitOfMeasure = itemView.findViewById(R.id.tv_item_uom);
         tv_sellPrice = itemView.findViewById(R.id.tv_item_sell_price_item_pricing_adapter);
         tv_retailPrice = itemView.findViewById(R.id.tv_item_total_item_pricing_adapter);
            rl_item_parent_view = itemView.findViewById(R.id.rl_item_pricing_adapter);
           ivGreenTick = itemView.findViewById(R.id.iv_item_added_tick);
            swipeLayout = itemView.findViewById(R.id.sw_swipe_layout);
            rl_remove = itemView.findViewById(R.id.rel_delete);
//            rl_item_parent_view = itemView.findViewById(R.id.rl_item_parent_view);
        }
    }

    public static class ItemPricingAddItemListViewHolder extends RecyclerView.ViewHolder {
        // cast views here
        TextView tv_itemNameAdd, tv_itemCodeAdd, tv_itemBrand, tv_subCategory, tv_category, tv_unitOfMeasure,
                tv_sellPrice, tv_retailPrice;
        LinearLayout ll_uom_sellPrice;
        ImageView ivGreenTick;
        RelativeLayout rl_item_parent_view, rl_remove, rl_item_uom;
        public SwipeRevealLayout swipeLayout;


        public ItemPricingAddItemListViewHolder(View itemView) {
            super(itemView);
            ll_uom_sellPrice = itemView.findViewById(R.id.ll_uom_sell_price_item_list_adapter);
            tv_itemNameAdd = itemView.findViewById(R.id.tv_item_name_Item_pricing_adapter);
            tv_category = itemView.findViewById(R.id.tv_item_category);
            tv_subCategory = itemView.findViewById(R.id.tv_item_subcategory);
            tv_itemCodeAdd = itemView.findViewById(R.id.tv_item_code_Item_pricing_adapter);
            tv_itemBrand = itemView.findViewById(R.id.tv_brand_Name_pricing_adapter);
//            tv_unitOfMeasure = itemView.findViewById(R.id.tv_item_uom);
            tv_sellPrice = itemView.findViewById(R.id.tv_item_sell_price_item_pricing_adapter);
//            tv_retailPrice = itemView.findViewById(R.id.tv_retail_price);
            rl_item_parent_view = itemView.findViewById(R.id.rl_item_parent_view);
           ivGreenTick = itemView.findViewById(R.id.iv_green_tcick_item_pricing_adapter);
//            swipeLayout = itemView.findViewById(R.id.sw_swipe_layout);
            rl_remove = itemView.findViewById(R.id.rel_delete);
            rl_item_parent_view = itemView.findViewById(R.id.rl_item_parent_view);
            rl_item_uom = itemView.findViewById(R.id.rl_item_uom);

        }
    }

    public static class ItemAvailablityListViewHolder extends RecyclerView.ViewHolder {
        // cast views here
        TextView tv_itemName, tv_itemCode, tv_itemBrand, tv_subCategory, tv_category,tvBrand,tvBrandPricingDetail;
        RadioButton rb_item_available_yes, rb_item_available_no;
        RadioGroup rg_available_button_group;
        LinearLayout ll_item_available, ll_availablity_button_layout, ll_yes, ll_no;
        RelativeLayout rl_item_parent_view, rl_remove, rl_item_uom, rl_stock;
        ImageView iv_yes, iv_no;
        ImageView ivNotify;
        EditText et_stock_count;
        public CustomTextWatcher textWatcher;

        public ItemAvailablityListViewHolder(View itemView,CustomTextWatcher watcher) {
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
            this.textWatcher = watcher;
            ll_yes = itemView.findViewById(R.id.ll_item_available_yes);
            ll_no = itemView.findViewById(R.id.ll_item_available_no);
            iv_yes = itemView.findViewById(R.id.iv_radio_yes);
            iv_no = itemView.findViewById(R.id.iv_radio_no);
            ivNotify = itemView.findViewById(R.id.iv_noty);


        }
    }


    private class ValueFilter extends Filter {
        //Invoked in a worker thread to filter the data according to the constraint.
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            FilterResults results = new FilterResults();
            if (constraint != null && constraint.length() > 0) {
                ArrayList<ProductPriceModel> filterList = new ArrayList<>();
                for (int i = 0; i < mFilterList.size(); i++) {
                    switch (viewType) {

                        case (Variables.ITEM_PRICE_LIST_VIEW_TYPE):

                        case (Variables.ITEM_PRICE_ADD_ITEM_LIST_VIEW_TYPE):

                            if ((mFilterList.get(i).getCode()).toUpperCase().contains(constraint.toString().toUpperCase())
                                    || (mFilterList.get(i).getProductName()).toUpperCase().contains(constraint.toString().toUpperCase())
                                    || (mFilterList.get(i).getBrand()).contains(constraint.toString())
                                    || (mFilterList.get(i).getCategory()).contains(constraint.toString())
                                    || (mFilterList.get(i).getSubCategory()).contains(constraint.toString())
                                    || (mFilterList.get(i).getRetailPrice()).contains(constraint.toString())
                                    || (mFilterList.get(i).getSellPrice()).contains(constraint.toString())
                                    || (mFilterList.get(i).getUnitOfMeasure()).contains(constraint.toString())

                            ) {
                                ProductPriceModel itemData = new ProductPriceModel(
                                        mFilterList.get(i).getProductName(),
                                        mFilterList.get(i).getProductNameArabic(),
                                        mFilterList.get(i).getUnitOfMeasure(),
                                        mFilterList.get(i).getSellPrice(),
                                        mFilterList.get(i).getRetailPrice(),
                                        mFilterList.get(i).getCategory(),
                                        mFilterList.get(i).getSubCategory(),
                                        mFilterList.get(i).getBrand(),
                                        mFilterList.get(i).getPrdID(),
                                        mFilterList.get(i).getCode(),
                                        mFilterList.get(i).getSubCatId(),
                                        mFilterList.get(i).getBrandID(),
                                        mFilterList.get(i).getCatID(),
                                        mFilterList.get(i).getUomID()

                                );
                                itemData.setPrdID(mFilterList.get(i).getPrdID());
                                itemData.setProductName(mFilterList.get(i).getProductName());
                                itemData.setCategory(mFilterList.get(i).getCategory());
                                itemData.setSubCategory(mFilterList.get(i).getSubCategory());
                                itemData.setUnitOfMeasure(mFilterList.get(i).getUnitOfMeasure());
                                itemData.setRetailPrice(mFilterList.get(i).getRetailPrice());
                                itemData.setSellPrice(mFilterList.get(i).getSellPrice());
                                itemData.setCode(mFilterList.get(i).getCode());
                                itemData.setBrand(mFilterList.get(i).getBrand());
                                itemData.setBrandID(mFilterList.get(i).getBrandID());
                                itemData.setSubCatId(mFilterList.get(i).getSubCatId());
                                itemData.setCatID(mFilterList.get(i).getCatID());
                                itemData.setUomID(mFilterList.get(i).getUomID());

                                filterList.add(itemData);
                            }

                            break;

                    }
                }
                results.count = filterList.size();
                results.values = filterList;
            } else {
                results.count = mFilterList.size();
                results.values = mFilterList;
            }
            return results;
        }

        //Invoked in the UI thread to publish the filtering results in the user interface.
        @SuppressWarnings("unchecked")
        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            itemList = (ArrayList<ProductPriceModel>) results.values;
            notifyDataSetChanged();
        }
    }

    public void updateList(ArrayList<ProductPriceModel> list) {
        itemList = list;
        notifyDataSetChanged();
    }

    public void removeItem(int position) {
        itemList.remove(position);
        notifyItemRemoved(position);
    }

    public boolean checkItemPriceAlreadyAdded(String itemID) {
        boolean flag = false;
        if (itemList.size() > 0) {
            ArrayList<ItemPricingModel> data = ItemPricingTableAdapter.getAllCustomerProducts
                    (itemList.get(0).getCustomerID(), itemList.get(0).getTransactionID());
            for (int i = 0; i < data.size(); i++) {
                if (data.get(i).getPrd_ID().equals(itemID)) {
                    flag = true;
                    break;
                }
            }
        } else {
            return false;
        }
        return flag;
    }
    public class CustomTextWatcher implements TextWatcher {
        private int position;
        private String tvFlag;
        private EditText editText;
        private ProductPriceModel data;

        public void updatePosition(int position, String tvFlag, EditText editText, ProductPriceModel data) {
            this.position = position;
            this.tvFlag = tvFlag;
            this.editText = editText;
            this.data = data;
        }

        @Override
        public void afterTextChanged(Editable s) {
            try {
                String strText = s.toString().trim();
                if (tvFlag.equals("quantity")) {
                    itemList.get(position).setStock(strText);
                    if (itemList.get(position).getStock().equals("")) {
                        itemList.get(position).setStock("");
                        itemList.get(position).setStock("");
                    } else {
                        itemList.get(position).setStock(strText);
                        // Insert value into table here
                        ItemAvilabiltyTableAdapterTemp.insertStock(data.getPrdID(), data.getIsAvailable(), strText, data.getTransactionID(), data.getCustomerID());
                    }
                }
            } catch (Exception e) {
            }
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }
    }


}
