package com.product.sfa.customer.customeroperation.customerprofile;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.chauthai.swipereveallayout.SwipeRevealLayout;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.inventory.selectitem.OutOfStockDBModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerItemListAdapter extends RecyclerView.Adapter<CustomerItemListAdapter.ViewHolderCustomer> {

    private static final String TAG = "RecyclerViewAdapter";
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }

    private Context cContext;
    private ArrayList<CustomerItemArrayList> product_list1;
    private ArrayList<OutOfStockDBModel> product_list ;
    LanguageManager languageManager;
    CusItemListUomListener listener;




    public CustomerItemListAdapter(Context cContext, ArrayList<OutOfStockDBModel> product_list){
        this.cContext = cContext;
        this.product_list = product_list;
        languageManager = new LanguageManager(cContext);
        this.listener = (CusItemListUomListener) cContext;


    }
    @Override
    public CustomerItemListAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;

        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.select_items_adapter, parent, false);
        return new ViewHolderCustomer(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(CustomerItemListAdapter.@NonNull ViewHolderCustomer holder, int position) {
        try {
            final OutOfStockDBModel model = product_list.get(position);
            holder.tv_itemCode.setText(model.getPrd_code());
            if (languageManager.getLang().equals("en")) {
                holder.tv_itemName.setText(model.getPrd_Name());
                holder.tv_itemBrand.setText(model.getBrd_Name());
                holder.tv_category.setText(model.getCat_Name());
                holder.tv_subCategory.setText(model.getSct_Name());
            } else {
                holder.tv_itemName.setText(model.getPrd_Name_arabic());
                holder.tv_itemBrand.setText(model.getBrd_Name_arabic());
                holder.tv_category.setText(model.getCat_Name_arabic());
                holder.tv_subCategory.setText(model.getSub_Name_arabic());
            }
            if (model.getIs_must_sell().equals("Y")) {
                holder.tv_must_sell.setVisibility(View.VISIBLE);
            } else {
                holder.tv_must_sell.setVisibility(View.GONE);
            }
            if ("0".equals(model.getIsPromo())) {
                holder.tv_promo.setVisibility(View.GONE);
            } else {
                holder.tv_promo.setVisibility(View.VISIBLE);
            }
            if ("1".equals(model.getIsFreqBoughtitem())) {
                holder.tvFreqBoughtItemsStatus.setVisibility(View.VISIBLE);
            } else {
                holder.tvFreqBoughtItemsStatus.setVisibility(View.GONE);
            }

//       if(model.getEnablesaleshold().equals("Y"))
//       {
//           holder.tvItemSalesHold.setText(" Sales Hold");
//       }
//       else
//       {
//           holder.tvItemSalesHold.setText("");
//       }
            if (model.getEnableOrderhold().equals("Y") && model.getEnablesaleshold().equals("Y") && model.getEnableReturnshold().equals("Y")) {
                holder.tvItemSalesHold.setText(cContext.getResources().getString(R.string.ord_hold) + "," + cContext.getResources().getString(R.string.Sales_Hold) + "," + cContext.getResources().getString(R.string.ret_hold));
            } else if (model.getEnableOrderhold().equals("Y") && model.getEnablesaleshold().equals("Y") && model.getEnableReturnshold().equals("N")) {
                holder.tvItemSalesHold.setText(cContext.getResources().getString(R.string.ord_hold) + "," + cContext.getResources().getString(R.string.Sales_Hold));
            } else if (model.getEnableOrderhold().equals("Y") && model.getEnablesaleshold().equals("N") && model.getEnableReturnshold().equals("Y")) {
                holder.tvItemSalesHold.setText(cContext.getResources().getString(R.string.ord_hold) + "," + cContext.getResources().getString(R.string.ret_hold));
            } else if (model.getEnableOrderhold().equals("N") && model.getEnablesaleshold().equals("Y") && model.getEnableReturnshold().equals("Y")) {
                holder.tvItemSalesHold.setText(cContext.getResources().getString(R.string.Sales_Hold) + "," + cContext.getResources().getString(R.string.ret_hold));
            } else if (model.getEnableOrderhold().equals("Y") && model.getEnablesaleshold().equals("N") && model.getEnableReturnshold().equals("N")) {
                holder.tvItemSalesHold.setText(cContext.getResources().getString(R.string.ord_hold));
            } else if (model.getEnableOrderhold().equals("N") && model.getEnablesaleshold().equals("Y") && model.getEnableReturnshold().equals("N")) {
                holder.tvItemSalesHold.setText(cContext.getResources().getString(R.string.Sales_Hold));
            } else if (model.getEnableOrderhold().equals("N") && model.getEnablesaleshold().equals("N") && model.getEnableReturnshold().equals("Y")) {
                holder.tvItemSalesHold.setText(cContext.getResources().getString(R.string.ret_hold));
            } else if (model.getEnableOrderhold().equals("N") && model.getEnablesaleshold().equals("N") && model.getEnableReturnshold().equals("N")) {
                holder.tvItemSalesHold.setText("");
            }

            holder.rl_item_parent_view.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.OpenPopup(position, model.getIndex());
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public int getItemViewType(int position) {
        return getViewType();
    }

    @Override
    public int getItemCount() {
        return product_list.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder{


        TextView tv_itemName,tv_must_sell, tv_itemCode, tv_itemBrand, tv_subCategory, tv_category, tv_unitOfMeasure,
                tv_sellPrice, tv_retailPrice,tvItemSalesHold,tv_promo,tvFreqBoughtItemsStatus;
        ImageView ivGreenTick;
        LinearLayout ll_uom_sellPrice;
        RelativeLayout rl_item_parent_view, rl_remove,rl_item_uom;
        public SwipeRevealLayout swipeLayout;


        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tv_must_sell=itemView.findViewById(R.id.tv_must_sell_status);
            tv_promo=itemView.findViewById(R.id.tv_promo_status);
            ll_uom_sellPrice = itemView.findViewById(R.id.ll_uom_sell_price);
            tv_itemName = itemView.findViewById(R.id.tv_item_name);
            tv_category = itemView.findViewById(R.id.tv_item_category);
            tv_subCategory = itemView.findViewById(R.id.tv_item_subcategory);
            tv_itemCode = itemView.findViewById(R.id.tv_item_code);
            tv_itemBrand = itemView.findViewById(R.id.tv_item_brand);
            tv_unitOfMeasure = itemView.findViewById(R.id.tv_item_uom);
            tv_sellPrice = itemView.findViewById(R.id.tv_item_sell_price);
            tv_retailPrice = itemView.findViewById(R.id.tv_retail_price);
            rl_item_parent_view = itemView.findViewById(R.id.rl_item_parent_view);
            ivGreenTick = itemView.findViewById(R.id.iv_item_added_tick);
            swipeLayout = itemView.findViewById(R.id.sw_swipe_layout);
            rl_remove = itemView.findViewById(R.id.rel_delete);
            rl_item_uom = itemView.findViewById(R.id.rl_item_uom);
            tvItemSalesHold = itemView.findViewById(R.id.tv_Item_sales_hold);
            tvFreqBoughtItemsStatus = itemView.findViewById(R.id.tv_freq_bought_items_status);

        }
    }

    public void updateList(ArrayList<OutOfStockDBModel > list){
        product_list = list;
        listener.filtered(list.size());
        notifyDataSetChanged();

    }
}