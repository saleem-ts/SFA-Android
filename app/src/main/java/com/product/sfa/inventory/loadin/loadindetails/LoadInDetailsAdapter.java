package com.product.sfa.inventory.loadin.loadindetails;

import androidx.recyclerview.widget.RecyclerView;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.LoadinBatchActivity;
import com.product.sfa.inventory.loadin.serial.LoadinSerialNewActivity;
import com.product.sfa.inventory.loadin.serial.SerialBatchActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class LoadInDetailsAdapter extends RecyclerView.Adapter<LoadInDetailsAdapter.ViewHolderItem> {

    Boolean runOneTime = false;
    LoadInDetailsListener listener;

    private Context cContext;
    private ArrayList<LoadInDetailsArrayList> itemList;
    LanguageManager languageManager;

    public LoadInDetailsAdapter(Context cContext, ArrayList<LoadInDetailsArrayList> itemList) {
        this.cContext = cContext;
        this.itemList = itemList;
        listener = (LoadInDetailsListener) cContext;
        languageManager = new LanguageManager(cContext);
    }

    public LoadInDetailsAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        RouteItemsSelUOMTableAdapter.init(cContext);
        RouteItemsTableAdapter.init(cContext);
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.load_in_details_adapter, parent, false);
        return new LoadInDetailsAdapter.ViewHolderItem(view, new CustomTextWatcher(),cContext);

    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    public void onBindViewHolder(LoadInDetailsAdapter.@NonNull ViewHolderItem holder, int position) {
try {
    final LoadInDetailsArrayList model = itemList.get(position);
    if (languageManager.getLang().equals("en")) {
        holder.tvitemName.setText(model.getPrd_Name());
    } else {
        holder.tvitemName.setText(model.getPrd_NameArabic());
    }
    holder.tvItemCode.setText(model.getPrd_Code());

    if (String.valueOf(RouteItemsTableAdapter.IsItemExistsInDb(model.getLid_prd_ID())).equals("0")) {
        holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#F4F5DB"));
    } else if ((!(model.getLI_H_UOM().equals("0"))) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(model.getLI_H_UOM(), model.getLid_prd_ID())).equals("0") || ((!(model.getLI_L_UOM().equals("0"))) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(model.getLI_L_UOM(), model.getLid_prd_ID())).equals("0"))) {
        holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#F4F5DB"));
    }
//        else if ((Integer.parseInt(model.getLid_AdjHigherQty())) > 0 || (Integer.parseInt(model.getLid_AdjLowerQty())) > 0) {
//            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
//        }
//        else if ((Integer.parseInt(model.getLI_H_Qty())) == 0 && (Integer.parseInt(model.getLI_L_Qty())) == 0) {
//            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
//        }
    else if ((Double.parseDouble(model.getLid_AdjHigherQty())) > 0 || (Double.parseDouble(model.getLid_AdjLowerQty())) > 0) {
        holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
    } else if ((Double.parseDouble(model.getLI_H_Qty())) == 0 && (Double.parseDouble(model.getLI_L_Qty())) == 0) {
        holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
    } else {
        holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ffffff"));
    }

    if ((!(Double.parseDouble(model.getLI_H_Qty()) == 0) && model.getLI_H_UOM().equals("0")) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(model.getLI_H_UOM(), model.getLid_prd_ID())).equals("0") || ((!(Double.parseDouble(model.getLI_L_Qty()) == 0) && model.getLI_L_UOM().equals("0")) && String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(model.getLI_L_UOM(), model.getLid_prd_ID())).equals("0"))) {
        holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#F4F5DB"));
    }
    if ((!(Double.parseDouble(model.getLI_H_Qty()) == 0) && model.getLI_H_UOM().equals("0")) && !(String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(model.getLI_H_UOM(), model.getLid_prd_ID()))).equals("0") || ((!(Double.parseDouble(model.getLI_L_Qty()) == 0) && model.getLI_L_UOM().equals("0")) && !(String.valueOf(RouteItemsSelUOMTableAdapter.IsUomExistsInDb(model.getLI_L_UOM(), model.getLid_prd_ID()))).equals("0"))) {
        holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#F4F5DB"));
    }
//        holder.tvHOpnUom.setText(model.getEndStock_H_UOM_name());//ItemsUOMTableAdapter.getSingleUomName(model.getEndStock_H_UOM()));
//        holder.tvLOpnUom.setText(model.getEndStock_L_UOM_Name());//ItemsUOMTableAdapter.getSingleUomName(model.getEndStock_L_UOM()));
    holder.tvHOpnUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getEndStock_H_UOM()));
    holder.tvLOpnUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getEndStock_L_UOM()));

    holder.tvHOpnQty.setText(model.getLod_EndStock_H_Qty());
    holder.tvLOpnQty.setText(model.getLod_EndStock_L_Qty());
    if (model.getLod_EndStock_L_Qty().equals("0")) {
        holder.tvLOpnUom.setText("-");
    }

    if (model.getLod_EndStock_H_Qty().equals("0")) {
        holder.tvHOpnUom.setText("-");
    }

//        holder.tvHFreshUom.setText(model.getFresh_H_UOM_Name());//ItemsUOMTableAdapter.getSingleUomName(model.getFresh_H_UOM()));
//        holder.tvLFreshUom.setText(model.getFresh_L_UOM_Name());//ItemsUOMTableAdapter.getSingleUomName(model.getFresh_L_UOM()));

    holder.tvHFreshUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFresh_H_UOM()));
    holder.tvLFreshUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFresh_L_UOM()));
    holder.tvHFreshQty.setText(model.getFresh_HigherQty());
    holder.tvLFreshQty.setText(model.getFresh_LowerQty());

    if (model.getFresh_HigherQty().equals("0")) {
        holder.tvHFreshUom.setText("-");
    }

    if (model.getFresh_LowerQty().equals("0")) {
        holder.tvLFreshUom.setText("-");
    }

//        holder.tvHFinalUom.setText(model.getFinal_H_UOM_Name());//ItemsUOMTableAdapter.getSingleUomName(model.getFinal_H_UOM()));
//        holder.tvLFinalUom.setText(model.getFinal_L_UOM_Name());//ItemsUOMTableAdapter.getSingleUomName(model.getFinal_L_UOM()));
    holder.tvHFinalUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFinal_H_UOM()));
    holder.tvLFinalUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getFinal_L_UOM()));
    if (model.getWeighingItem().equals("N")) {
        holder.tvHFinalQty.setText(model.getFinal_H_Qty());
        holder.tvLFinalQty.setText(model.getFinal_L_Qty());
    } else {
        holder.tvHFinalQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getFinal_H_Qty())));
        holder.tvLFinalQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getFinal_L_Qty())));
    }
    if (model.getFinal_L_Qty().equals("0.000")) {
        holder.ll_low.setEnabled(false);
        holder.ll_low.setAlpha(1.0f);
        holder.ll_low.setVisibility(View.GONE);

    }

    if (Double.parseDouble(model.getFinal_H_Qty()) == 0) {
        holder.tvHFinalUom.setText("-");
    }

    if (Double.parseDouble(model.getFinal_L_Qty()) == 0) {
        holder.tvLFinalUom.setText("-");
    }

//        holder.tvHAdjUom.setText(model.getAdj_H_UOM_Name());//ItemsUOMTableAdapter.getSingleUomName(model.getAdj_H_UOM()));
//        holder.tvLAdjUom.setText(model.getAdj_L_UOM_Name());//ItemsUOMTableAdapter.getSingleUomName(model.getAdj_L_UOM()));
    holder.tvHAdjUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdj_H_UOM()));
    holder.tvLAdjUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getAdj_L_UOM()));
    if (model.getWeighingItem().equals("N")) {
        holder.tvHAdjQty.setText(model.getLid_AdjHigherQty());
        holder.tvLAdjQty.setText(model.getLid_AdjLowerQty());
    } else {
        holder.tvHAdjQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getLid_AdjHigherQty())));
        holder.tvLAdjQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getLid_AdjLowerQty())));
    }

    if (Double.parseDouble(model.getLid_AdjHigherQty()) == 0) {
        holder.tvHAdjUom.setText("-");
    }
    if (Double.parseDouble(model.getLid_AdjLowerQty()) == 0) {
        holder.tvLAdjUom.setText("-");
    }


//        holder.tvHLiUom.setText(model.getLI_H_UOM_Name());//ItemsUOMTableAdapter.getSingleUomName(model.getLI_H_UOM()));
//        holder.tvLLiUom.setText(model.getLI_L_UOM_Name());//ItemsUOMTableAdapter.getSingleUomName(model.getLI_L_UOM()));

    holder.tvHLiUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getLI_H_UOM()));

    holder.tvLLiUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getLI_L_UOM()));
    if (model.getWeighingItem().equals("N")) {
        holder.tvHLiQty.setText(model.getLI_H_Qty());
        holder.tvLLiQty.setText(model.getLI_L_Qty());
    } else {
        holder.tvHLiQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getLI_H_Qty())));
        holder.tvLLiQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getLI_L_Qty())));
    }
    if (Double.parseDouble(model.getLI_H_Qty()) == 0) {
        holder.tvHLiUom.setText("-");
    }


    if (Double.parseDouble(model.getLI_L_Qty()) == 0) {
        holder.tvLLiUom.setText("-");
    }

    if ("Y".equals(model.getSpec())) {

        holder.tvBatch.setVisibility(View.VISIBLE);
        holder.tvBatch.setText(cContext.getResources().getString(R.string.batch));
        holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));

    } else if (model.getSpec().equals("S")) {
        holder.tvBatch.setVisibility(View.VISIBLE);
        holder.tvBatch.setText(cContext.getResources().getString(R.string.serial));
        holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
    } else {

        holder.tvBatch.setVisibility(View.GONE);

    }


    if (model.getFinal_L_Qty().equals("0") && model.getFresh_LowerQty().equals("0") && model.getLid_AdjLowerQty().equals("0")) {
        holder.ll_low.setVisibility(View.GONE);
    } else
        holder.ll_low.setVisibility(View.VISIBLE);

    holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
//                if(LoginSharedPref.getIsloadinedit().equals("Y")){
            if (model.getSpec().equals("Y")) {
                Intent intent = new Intent(cContext, LoadinBatchActivity.class);
                intent.putExtra("ItemId", model.getLid_prd_ID());
                intent.putExtra("ItemCode", model.getPrd_Code());
                intent.putExtra("ItemName", model.getPrd_Name());
                intent.putExtra("ItemNameArabic", model.getPrd_NameArabic());
                intent.putExtra("ItemDesc", model.getPrd_Name());
                intent.putExtra("Type", "SL");
                intent.putExtra("Location", "");
                intent.putExtra("Index", String.valueOf(model.getIndex()));
                intent.putExtra("dspId", model.getLih_id());
                intent.putExtra("weighingItem", "");
                intent.putExtra("status", model.getStatus());
                intent.putExtra("lineNumber", "");
                intent.putExtra("reqUom", model.getFinal_H_UOM());
                intent.putExtra("reqLowerUom", model.getFinal_L_UOM());
                intent.putExtra("reqLowerQty", model.getFinal_L_Qty());
                intent.putExtra("reqQty", model.getFinal_H_Qty());
                intent.putExtra("VanToVanFlag", "");
                intent.putExtra("reasonId", "0");
                intent.putExtra("weighingItem", model.getWeighingItem());
                ((LoadInDetailsActivity) cContext).startActivityForResult(intent, 1);
            } else if (model.getSpec().equals("S")) {
                Intent intent = new Intent(cContext, SerialBatchActivity.class);
                intent.putExtra("ItemCode", model.getPrd_Code());
                if (languageManager.getLang().equals("en")) {
                    intent.putExtra("ItemName", model.getPrd_Name());
                } else {
                    intent.putExtra("ItemName", model.getPrd_NameArabic());
                }
                intent.putExtra("ItemDesc", model.getPrd_Name());
                intent.putExtra("location", "");
                intent.putExtra("type", "");
                intent.putExtra("itemId", model.getLid_prd_ID());
                intent.putExtra("sysHigherQty", model.getFinal_H_Qty());
                intent.putExtra("sysLowerQty", model.getFinal_L_Qty());
                intent.putExtra("sysLowerUom", model.getFinal_L_UOM());
                intent.putExtra("sysHigherUom", model.getFinal_H_UOM());
                intent.putExtra("reasonId", "");
                intent.putExtra("status", model.getStatus());
                intent.putExtra("Index", String.valueOf(model.getIndex()));
                intent.putExtra("dspId", model.getLih_id());
                intent.putExtra("VanToVanFlag", "");
                intent.putExtra("lineNumber", "");
                ((LoadInDetailsActivity) cContext).startActivityForResult(intent, 1);
            } else {
                listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
            }
//                }


        }
    });

}
     catch (Exception e) {
                e.printStackTrace();
            }


    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvItemCode, tvitemName,
                tvHOpnUom, tvLOpnUom, tvHOpnQty, tvLOpnQty,
                tvHFreshUom, tvLFreshUom, tvHFreshQty, tvLFreshQty,
                tvHFinalUom, tvLFinalUom, tvHFinalQty, tvLFinalQty,
                tvHAdjUom, tvLAdjUom, tvHAdjQty, tvLAdjQty,
                tvHLiUom, tvLLiUom, tvHLiQty, tvLLiQty,tvBatch ;
        LinearLayout ll_low;

        RelativeLayout rlItemParentLayout;

        public CustomTextWatcher textWatcher;

        public ViewHolderItem(@NonNull View itemView, CustomTextWatcher watcher,Context context) {
            super(itemView);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_loadin_details_adapter);
            tvitemName = itemView.findViewById(R.id.tv_item_name_loadin_details_adapter);
            tvHOpnUom = itemView.findViewById(R.id.tv_cs_load_in_details_adapter);
            tvLOpnUom = itemView.findViewById(R.id.tv_pc_load_in_details_adapter);
            tvHOpnQty = itemView.findViewById(R.id.tv_cs_end_stk_good_stock_adapter);
            tvLOpnQty = itemView.findViewById(R.id.tv_pc_end_stk_price_good_stock_adapter);
            tvHFreshUom = itemView.findViewById(R.id.tv_cs_offload_good_stock_adapter);
            tvLFreshUom = itemView.findViewById(R.id.tv_pc_offload_good_stock_adapter);
            tvHFreshQty = itemView.findViewById(R.id.iv_cs_offload_price_good_stock_adapter);
            tvLFreshQty = itemView.findViewById(R.id.tv_pc_offload_price_good_stock_adapter);
            tvHFinalUom = itemView.findViewById(R.id.tv_cs_adj_good_stock_adapter);
            tvLFinalUom = itemView.findViewById(R.id.tv_pc_adj_good_stock_adapter);
            tvHFinalQty = itemView.findViewById(R.id.tv_cs_adj_price_good_stock_adapter);
            tvLFinalQty = itemView.findViewById(R.id.tv_pc_adj_price_gooda_stock_adapter);
            tvHAdjUom = itemView.findViewById(R.id.tv_cs_bal_good_stock_adapter);
            tvLAdjUom = itemView.findViewById(R.id.tv_pc_bal_good_stock_adapter);
            tvHAdjQty = itemView.findViewById(R.id.tv_cs_bal_price_good_stock_adapter);
            tvLAdjQty = itemView.findViewById(R.id.tv_pc_Li_price_good_stock_adapter);
            tvHLiUom = itemView.findViewById(R.id.tv_cs_Li_good_stock_adapter);
            tvLLiUom = itemView.findViewById(R.id.tv_pc_Li_good_stock_adapter);
            tvHLiQty = itemView.findViewById(R.id.tv_cs_Li_price_good_stock_adapter);
            tvLLiQty = itemView.findViewById(R.id.tv_pc_bal_price_good_stock_adapter);
            rlItemParentLayout = itemView.findViewById(R.id.rl_item_list_loadin_details_adapter);
            tvBatch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            ll_low = itemView.findViewById(R.id.ll_cs_good_stk_adapter_loadout);
            this.textWatcher = watcher;


//            tvitemName.setTextSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]);
//            tvItemCode.setTextSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]);
            tvItemCode.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tvitemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            tvHOpnQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvHFreshQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvHFinalQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvHAdjQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvHLiQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLOpnQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLFreshQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLFinalQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLAdjQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLLiQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));

        }
    }

    public void updateList(ArrayList<LoadInDetailsArrayList> list) {
        itemList = list;
        notifyDataSetChanged();
    }

    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private int listPosition;
        long delay = 1000;
        EditText etQty;
        TextView finalCaseQty, finalPieceQty, tvTotal;
        RelativeLayout rlItemParentLayout;
        private String tvFlag;
        long last_text_edit_time = 0;
        String strText = "";
        Handler handler = new Handler();


        public void updatePosition(int position, String tvFlag, int listPosition, TextView finalCaseQty, TextView finalPieceQty, EditText etQty, RelativeLayout rlItemParentLayout) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.finalCaseQty = finalCaseQty;
            this.finalPieceQty = finalPieceQty;
            this.tvTotal = tvTotal;
            this.etQty = etQty;
            this.rlItemParentLayout = rlItemParentLayout;

        }

        @Override
        public void afterTextChanged(Editable s) {
            try {
                if (runOneTime) {
                    strText = s.toString().trim();
                    if (itemList.get(position).getWeighingItem().equals("N")) {
                        int totUnit = (Integer.parseInt(itemList.get(position).getCsSysQty()) * Integer.parseInt(itemList.get(position).getUpc())) +
                                Integer.parseInt(itemList.get(position).getPcSysQty());
                        if (!strText.equals("")) {

                            if (tvFlag.equals("case")) {
                                itemList.get(position).setCsAdjQty(strText);
                                if (itemList.get(position).getCsAdjQty().equals("")) {
                                    itemList.get(position).setCsAdjQty("0");
                                } else if (Integer.parseInt(itemList.get(position).getPcAdjQty()) > 0) {
                                    int PieceValNew = totUnit - Integer.parseInt(itemList.get(position).getPcAdjQty());

                                    if ((Integer.parseInt(itemList.get(position).getCsAdjQty()) * Integer.parseInt(itemList.get(position).getUpc()))
                                            <= PieceValNew) {

                                    } else {
                                        etQty.setText("");
                                        itemList.get(position).setCsAdjQty("0");
                                        etQty.setSelection(etQty.getText().length());
                                    }
                                } else if ((Integer.parseInt(itemList.get(position).getCsAdjQty())
                                        * Integer.parseInt(itemList.get(position).getUpc())) <= totUnit) {
                                } else if ((Integer.parseInt(itemList.get(position).getCsAdjQty())
                                        * Integer.parseInt(itemList.get(position).getUpc())) > totUnit) {
                                    itemList.get(position).setCsAdjQty("0");
                                    etQty.setText("");
                                    etQty.setSelection(etQty.getText().length());
                                } else {
                                }
                                int csFinalQty = totUnit - (Integer.parseInt(itemList.get(position).getPcAdjQty()) + (Integer.parseInt(itemList.get(position).getCsAdjQty()) * Integer.parseInt(itemList.get(position).getUpc())));
                                int finalCase = csFinalQty / Integer.parseInt(itemList.get(position).getUpc());
                                int finalPiece = csFinalQty % Integer.parseInt(itemList.get(position).getUpc());
                                itemList.get(position).setCsLiQty(String.valueOf(finalCase));
                                itemList.get(position).setPcLiQty(String.valueOf(finalPiece));
                                finalCaseQty.setText(String.valueOf(finalCase));
                                finalPieceQty.setText(String.valueOf(finalPiece));
                            } else {
                                itemList.get(position).setPcAdjQty(strText);

                                if (itemList.get(position).getPcAdjQty().equals("")) {
                                    itemList.get(position).setPcAdjQty("0");
                                } else if (Integer.parseInt(itemList.get(position).getCsAdjQty()) > 0) {
                                    int caseValNew = totUnit - (Integer.parseInt(itemList.get(position).getCsAdjQty()) * Integer.parseInt(itemList.get(position).getUpc()));
                                    if ((Integer.parseInt(itemList.get(position).getPcAdjQty()) <= caseValNew) &&
                                            (Integer.parseInt(itemList.get(position).getPcAdjQty()) < Integer.parseInt(itemList.get(position).getUpc()))) {
                                    } else {
                                        etQty.setText("");
                                        itemList.get(position).setPcAdjQty("0");
                                        etQty.setSelection(etQty.getText().length());
                                    }
                                } else if ((Integer.parseInt(itemList.get(position).getPcAdjQty()) <= totUnit) &&
                                        (Integer.parseInt(itemList.get(position).getPcAdjQty()) < Integer.parseInt(itemList.get(position).getUpc()))) {
                                } else if ((Integer.parseInt(itemList.get(position).getPcAdjQty()) > totUnit) ||
                                        (Integer.parseInt(itemList.get(position).getPcAdjQty()) >= Integer.parseInt(itemList.get(position).getUpc()))) {
                                    itemList.get(position).setPcAdjQty("0");
                                    etQty.setText("");
                                    etQty.setSelection(etQty.getText().length());
                                }

                                int csFinalQty = totUnit - (Integer.parseInt(itemList.get(position).getPcAdjQty()) + (Integer.parseInt(itemList.get(position).getCsAdjQty()) * Integer.parseInt(itemList.get(position).getUpc())));
                                int finalCase = csFinalQty / Integer.parseInt(itemList.get(position).getUpc());
                                int finalPiece = csFinalQty % Integer.parseInt(itemList.get(position).getUpc());
                                itemList.get(position).setCsLiQty(String.valueOf(finalCase));
                                itemList.get(position).setPcLiQty(String.valueOf(finalPiece));
                                finalCaseQty.setText(String.valueOf(finalCase));
                                finalPieceQty.setText(String.valueOf(finalPiece));

                            }
                        } else {
                            if (tvFlag.equals("case")) {
                                itemList.get(position).setCsAdjQty("0");
                                itemList.get(position).setCsLiQty(itemList.get(position).getCsSysQty());
                                finalCaseQty.setText(itemList.get(position).getCsSysQty());
                            } else {
                                itemList.get(position).setPcAdjQty("0");
                                itemList.get(position).setPcLiQty(itemList.get(position).getPcSysQty());
                                finalPieceQty.setText(itemList.get(position).getPcSysQty());
                            }
                            if (itemList.get(position).getPcAdjQty().equals("0") && itemList.get(position).getCsAdjQty().equals("0")) {
                                finalCaseQty.setText(itemList.get(position).getCsSysQty());
                                finalPieceQty.setText(itemList.get(position).getPcSysQty());
                            } else {
                                int csFinalQty = totUnit - (Integer.parseInt(itemList.get(position).getPcAdjQty()) + (Integer.parseInt(itemList.get(position).getCsAdjQty()) * Integer.parseInt(itemList.get(position).getUpc())));
                                int finalCase = csFinalQty / Integer.parseInt(itemList.get(position).getUpc());
                                int finalPiece = csFinalQty % Integer.parseInt(itemList.get(position).getUpc());
                                itemList.get(position).setCsLiQty(String.valueOf(finalCase));
                                itemList.get(position).setPcLiQty(String.valueOf(finalPiece));
                                finalCaseQty.setText(String.valueOf(finalCase));
                                finalPieceQty.setText(String.valueOf(finalPiece));
                            }
                        }
                    } else {
                        double totUnit = (Double.parseDouble(itemList.get(position).getCsSysQty()) * Double.parseDouble(itemList.get(position).getUpc())) +
                                Double.parseDouble(itemList.get(position).getPcSysQty());
                        if (!strText.equals("")) {

                            if (tvFlag.equals("case")) {
                                itemList.get(position).setCsAdjQty(strText);
                                if (itemList.get(position).getCsAdjQty().equals("")) {
                                    itemList.get(position).setCsAdjQty("0");
                                } else if (Integer.parseInt(itemList.get(position).getPcAdjQty()) > 0) {
                                    double PieceValNew = totUnit - Double.parseDouble(itemList.get(position).getPcAdjQty());

                                    if ((Double.parseDouble(itemList.get(position).getCsAdjQty()) * Double.parseDouble(itemList.get(position).getUpc()))
                                            <= PieceValNew) {

                                    } else {
                                        etQty.setText("");
                                        itemList.get(position).setCsAdjQty("0");
                                        etQty.setSelection(etQty.getText().length());
                                    }
                                } else if ((Double.parseDouble(itemList.get(position).getCsAdjQty())
                                        * Double.parseDouble(itemList.get(position).getUpc())) <= totUnit) {
                                } else if ((Double.parseDouble(itemList.get(position).getCsAdjQty())
                                        * Double.parseDouble(itemList.get(position).getUpc())) > totUnit) {
                                    itemList.get(position).setCsAdjQty("0");
                                    etQty.setText("");
                                    etQty.setSelection(etQty.getText().length());
                                } else {
                                }
                                double csFinalQty = totUnit - (Double.parseDouble(itemList.get(position).getPcAdjQty()) + (Integer.parseInt(itemList.get(position).getCsAdjQty()) * Integer.parseInt(itemList.get(position).getUpc())));
                                double finalCase = csFinalQty / Double.parseDouble(itemList.get(position).getUpc());
                                double finalPiece = csFinalQty % Double.parseDouble(itemList.get(position).getUpc());
                                itemList.get(position).setCsLiQty(String.valueOf(finalCase));
                                itemList.get(position).setPcLiQty(String.valueOf(finalPiece));
                                finalCaseQty.setText(String.valueOf(finalCase));
                                finalPieceQty.setText(String.valueOf(finalPiece));
                            } else {
                                itemList.get(position).setPcAdjQty(strText);

                                if (itemList.get(position).getPcAdjQty().equals("")) {
                                    itemList.get(position).setPcAdjQty("0");
                                } else if (Double.parseDouble(itemList.get(position).getCsAdjQty()) > 0) {
                                    double caseValNew = totUnit - (Double.parseDouble(itemList.get(position).getCsAdjQty()) * Double.parseDouble(itemList.get(position).getUpc()));
                                    if ((Double.parseDouble(itemList.get(position).getPcAdjQty()) <= caseValNew) &&
                                            (Double.parseDouble(itemList.get(position).getPcAdjQty()) < Double.parseDouble(itemList.get(position).getUpc()))) {
                                    } else {
                                        etQty.setText("");
                                        itemList.get(position).setPcAdjQty("0");
                                        etQty.setSelection(etQty.getText().length());
                                    }
                                } else if ((Double.parseDouble(itemList.get(position).getPcAdjQty()) <= totUnit) &&
                                        (Double.parseDouble(itemList.get(position).getPcAdjQty()) < Double.parseDouble(itemList.get(position).getUpc()))) {
                                } else if ((Double.parseDouble(itemList.get(position).getPcAdjQty()) > totUnit) ||
                                        (Double.parseDouble(itemList.get(position).getPcAdjQty()) >= Double.parseDouble(itemList.get(position).getUpc()))) {
                                    itemList.get(position).setPcAdjQty("0");
                                    etQty.setText("");
                                    etQty.setSelection(etQty.getText().length());
                                }

                                double csFinalQty = totUnit - (Double.parseDouble(itemList.get(position).getPcAdjQty()) + (Double.parseDouble(itemList.get(position).getCsAdjQty()) * Double.parseDouble(itemList.get(position).getUpc())));
                                double finalCase = csFinalQty / Double.parseDouble(itemList.get(position).getUpc());
                                double finalPiece = csFinalQty % Double.parseDouble(itemList.get(position).getUpc());
                                itemList.get(position).setCsLiQty(String.valueOf(finalCase));
                                itemList.get(position).setPcLiQty(String.valueOf(finalPiece));
                                finalCaseQty.setText(String.valueOf(finalCase));
                                finalPieceQty.setText(String.valueOf(finalPiece));

                            }
                        } else {
                            if (tvFlag.equals("case")) {
                                itemList.get(position).setCsAdjQty("0");
                                itemList.get(position).setCsLiQty(itemList.get(position).getCsSysQty());
                                finalCaseQty.setText(itemList.get(position).getCsSysQty());
                            } else {
                                itemList.get(position).setPcAdjQty("0");
                                itemList.get(position).setPcLiQty(itemList.get(position).getPcSysQty());
                                finalPieceQty.setText(itemList.get(position).getPcSysQty());
                            }
                            if (itemList.get(position).getPcAdjQty().equals("0") && itemList.get(position).getCsAdjQty().equals("0")) {
                                finalCaseQty.setText(itemList.get(position).getCsSysQty());
                                finalPieceQty.setText(itemList.get(position).getPcSysQty());
                            } else {
                                double csFinalQty = totUnit - (Double.parseDouble(itemList.get(position).getPcAdjQty()) + (Double.parseDouble(itemList.get(position).getCsAdjQty()) * Double.parseDouble(itemList.get(position).getUpc())));
                                double finalCase = csFinalQty / Double.parseDouble(itemList.get(position).getUpc());
                                double finalPiece = csFinalQty % Double.parseDouble(itemList.get(position).getUpc());
                                itemList.get(position).setCsLiQty(String.valueOf(finalCase));
                                itemList.get(position).setPcLiQty(String.valueOf(finalPiece));
                                finalCaseQty.setText(String.valueOf(finalCase));
                                finalPieceQty.setText(String.valueOf(finalPiece));
                            }
                        }
                    }

                }
//            Double total = (Double.parseDouble(itemList.get(position).getCsLiQty()) * Double.parseDouble(itemList.get(position).getCasePrice())) +
//                    (Double.parseDouble(itemList.get(position).getPcLiQty()) * Double.parseDouble(itemList.get(position).getPiecePrice()));
//            tvTotal.setText(String.format("%.2f",total));
                if ((Double.parseDouble(itemList.get(position).getPcAdjQty())) > 0 || (Double.parseDouble(itemList.get(position).getCsAdjQty())) > 0) {
                    rlItemParentLayout.setBackgroundColor(Color.parseColor("#ead0d0"));
                } else {
                    rlItemParentLayout.setBackgroundColor(Color.parseColor("#ffffff"));
                }
            }catch (Exception e) {
                    e.printStackTrace();
                }

        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            handler.removeCallbacks(input_finish_checker);
        }

        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 500)) {
                    runOneTime = false;
                }
            }
        };

    }
}