package com.product.sfa.customer.customeroperation.collection.collectiondetail;

import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Handler;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.ImagePopUp;
import com.product.sfa.customer.customeroperation.collection.PromotionListAssignment;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;

import com.product.sfa.utils.sqlite.adapter.PriceChangeTempOrderTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class CollectionDetailAdapter extends RecyclerView.Adapter<CollectionDetailAdapter.ViewHolderItem>  implements  CustomAlertDialogOld.OnAlertButtonClickListeners{


    private Context cContext;
    private ArrayList<CollectionReqDetailsDataModel> item_list;
    String isPage,isApproved,payment_type,customerId;
    CollectionDetailsListener listener;
    Boolean isEditing = false;
    LanguageManager languageManager;
    boolean higher = false, lower = false;
    ImagePopUp ivListener;
    PromotionListAssignment promoassignmentListener;
    Animation fadeInAnimation;

    public CollectionDetailAdapter(Context cContext, ArrayList<CollectionReqDetailsDataModel> item_list, String isPage,String isApproved,String payment_type, String customerId) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.isPage = isPage;
        this.isApproved = isApproved;
        this.listener = (CollectionDetailsListener) cContext;
        this.ivListener = (ImagePopUp) cContext;
        // this.promoassignmentListener = (PromotionListAssignment) cContext;
        languageManager = new LanguageManager(cContext);
        PriceChangeTempOrderTableAdapter.init(cContext);
        fadeInAnimation=AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);
        this.payment_type = payment_type;
        this.customerId = customerId;

    }

    public CollectionDetailAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_collection_detail_adapter1, parent, false);
        return new CollectionDetailAdapter.ViewHolderItem(view, new CustomTextWatcher(), cContext);
    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }


    public void onBindViewHolder(@NonNull CollectionDetailAdapter.ViewHolderItem holder, int position) {
        try {
            CollectionReqDetailsDataModel model = item_list.get(position);
                holder.itemName.setText(model.getItm_name());
                holder.tv_warehouseStock.setText(cContext.getResources().getString(R.string.Warehouse_Stock) + model.getStockQty() + " " + model.getBaseUom() );


            holder.itemCode.setText(model.getPrdCode());
            updatePriceChangeStatus(holder,model);

            holder.etCaseQty.setText("");
            holder.etPieceQty.setText("");
            holder.etCaseQty.setText("");
            holder.etPieceQty.setText("");
//        if(Integer.parseInt(model.getCaseQty()) > 0 || Integer.parseInt(model.getPieceQty()) > 0 ){
//            holder.etCaseQty.setText(model.getCaseQty());
//            holder.etPieceQty.setText(model.getPieceQty());
//            if(model.getCaseQty().equals("0")){
//                holder.etCaseQty.setText("");
//            }
//            if(model.getPieceQty().equals("0")){
//                holder.etPieceQty.setText("");
//            }
//        }

            String weighingItem = model.getWeighingItem(); // "Y" or "N"

// ---- CASE & PIECE QTY ----
            String caseQtyStr = model.getCaseQty();
            String pieceQtyStr = model.getPieceQty();
            if ("Y".equalsIgnoreCase(weighingItem)) {
                double caseQty = 0.0;
                double pieceQty = 0.0;

                try {
                    caseQty = Double.parseDouble(caseQtyStr);
                } catch (NumberFormatException e) {
                    caseQty = 0.0;
                }

                try {
                    pieceQty = Double.parseDouble(pieceQtyStr);
                } catch (NumberFormatException e) {
                    pieceQty = 0.0;
                }

                if (caseQty > 0) {
                    holder.etCaseQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", caseQty));
//                    holder.etCaseQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", caseQty));
                } else {
                    holder.etCaseQty.setText("");
                }

                if (pieceQty > 0) {
                    holder.etPieceQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", pieceQty));
//                    holder.etPieceQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", pieceQty));
                } else {
                    holder.etPieceQty.setText("");
                }

            } else {
                // 🔹 Non-weighing item → integers only
                int caseQty = 0;
                int pieceQty = 0;

                try {
                    caseQty = Integer.parseInt(caseQtyStr);
                } catch (NumberFormatException e) {
                    caseQty = 0;
                }

                try {
                    pieceQty = Integer.parseInt(pieceQtyStr);
                } catch (NumberFormatException e) {
                    pieceQty = 0;
                }

                if (caseQty > 0) {
                    holder.etCaseQty.setText(String.valueOf(caseQty));
                } else {
                    holder.etCaseQty.setText("");
                }

                if (pieceQty > 0) {
                    holder.etPieceQty.setText(String.valueOf(pieceQty));
                } else {
                    holder.etPieceQty.setText("");
                }
            }





//            if (Integer.parseInt(model.getCaseQty()) > 0 || Integer.parseInt(model.getPieceQty()) > 0) {
//                holder.etCaseQty.setText(model.getCaseQty());
//                holder.etPieceQty.setText(model.getPieceQty());
//                if (model.getCaseQty().equals("0")) {
//                    holder.etCaseQty.setText("");
//                }
//                if (model.getPieceQty().equals("0")) {
//                    holder.etPieceQty.setText("");
//                }
//            }

            if(model.getRcs_EnableFrequentlyBoughtItems().equals("1")){
                holder.tvFreqBoughtItemsStatus.setVisibility(View.VISIBLE);
            }else {
                holder.tvFreqBoughtItemsStatus.setVisibility(View.GONE);
            }
            holder.tv_oos_status.setVisibility(View.GONE);
            String oos="1";
            try
            {
                oos= model.getOos_item();
            }
            catch (Exception ex)
            {
                oos="1";
            }
            if(oos==null){
                oos="1";
            }
            if(oos.equals("0")){
                holder.tv_oos_status.setVisibility(View.VISIBLE);
            }else {
                holder.tv_oos_status.setVisibility(View.GONE);
            }

            holder.tvHigherUom.setText(model.gethUomName());
            holder.tvLowerUom.setText(model.getlUomName());
//            updateHigherUomSpinner(holder,model);
            // holder.etCaseQty.setText(model.getCaseQty());

            holder.tvdrafthqty.setText(model.getCaseQty());

            holder.tvvatperc.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(model.getVatPercent())) + "%");

            // updateLowerUomSpinner(holder,model);

            if (isPage.equals("newCollection")) {
                updateVisibility(holder, model);
            }

            holder.csPlusIv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        handleCsPlusIVClick(holder, position, model);
                    }
                }
            });
            holder.pcPlusIv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        handlePcPlusIVClick(holder, position, model);
                    }
                }
            });
            holder.csMinusIv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    handleCsMinusIvClick(holder, position, model);
                }
            });
            holder.pcMinusIV.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    handlePcMinusIvClick(holder, position, model);
                }
            });
            holder.etCaseQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.etCaseQty.getText().clear();
                }
            });
            holder.etPieceQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.etPieceQty.getText().clear();
                }
            });
            holder.etCaseQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
                        holder.textWatcher.updatePosition(position, "case", model.getIndex(), holder.tvLineTotal, holder.etCaseQty);
                        holder.etCaseQty.addTextChangedListener(holder.textWatcher);
                        isEditing = true;
                    } else {
                        holder.etCaseQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }

                }
            });
            holder.etPieceQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    if (b) {
//                        holder.etPieceQty.getText().clear();
                        holder.textWatcher.updatePosition(position, "piece", model.getIndex(), holder.tvLineTotal, holder.etPieceQty);
                        holder.etPieceQty.addTextChangedListener(holder.textWatcher);

                        isEditing = true;
                    } else {
                        holder.etPieceQty.removeTextChangedListener(holder.textWatcher);
                        isEditing = false;
                    }
                }
            });

            //if(model.gethUomName().equals(model.getlUomName())) {
            if(model.getlUomName() == null
                    || model.getlUomName().isEmpty()
                    || model.getlUomName().equals("0")) {
                disableView(holder.llLowerUomView);
                holder.etPieceQty.setEnabled(false);
                holder.etPieceQty.setClickable(false);
                holder.etPieceQty.setFocusable(false);
                holder.etPieceQty.setFocusableInTouchMode(false);
                holder.etPieceQty.setAlpha(0.5f);
            }
            else
            {
                enableView(holder.llLowerUomView);
                holder.etPieceQty.setEnabled(true);
                holder.etPieceQty.setClickable(true);
                holder.etPieceQty.setFocusable(true);
                holder.etPieceQty.setFocusableInTouchMode(true);
                holder.etPieceQty.setAlpha(1.0f);
            }


//            holder.casePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCasePrice())));
//            holder.piecePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPiecePrice())));
        String casePriceStr = model.getCasePrice();
        String piecePriceStr = model.getPiecePrice();

        double casePrice = 0.0;
        double piecePrice = 0.0;

        if (casePriceStr != null && !casePriceStr.trim().isEmpty()) {
            casePrice = Double.parseDouble(casePriceStr);
        }

        if (piecePriceStr != null && !piecePriceStr.trim().isEmpty()) {
            piecePrice = Double.parseDouble(piecePriceStr);
        }

        holder.casePrice.setText(
                String.format(
                        Locale.US,
                        "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                        casePrice
                )
        );

        holder.piecePrice.setText(
                String.format(
                        Locale.US,
                        "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                        piecePrice
                )
        );

        // calculation
//            totalCalculation(holder,model,position);

            if(weighingItem.equals("Y"))
                totalCalculationDb(holder,model,position);
            else
                totalCalculation(holder,model,position);

            holder.rlItemDetail.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.rlItemDetail.startAnimation(fadeInAnimation);
                    if(isApproved.equals("approved")){
                        if (languageManager.getLang().equals("en")) {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.editing_not_possible),
                                    cContext.getResources().getString(R.string.ok), "", "", "");
                        }
                        else {
                            showAlertDialog(cContext.getResources().getString(R.string.alert), cContext.getResources().getString(R.string.editing_not_possible),
                                    "", cContext.getResources().getString(R.string.ok), "", "");
                        }
                    }
                    else {
                        //if(LoginSharedPref.getRotEnableMultipleUom().equals("Y")) {
                            Intent intent = new Intent(cContext, ItemDetailActivity.class);
                            intent.putExtra("ItemId", model.getCld_itm_id());
                            intent.putExtra("ItemCode", model.getPrdCode());
                            intent.putExtra("ItemName", model.getItm_name());
                            intent.putExtra("itemimage", model.getItmImage());
                            intent.putExtra("ItemDesc", "");
                            intent.putExtra("Index", String.valueOf(model.getIndex()));
                            intent.putExtra("sysHuomName", model.gethUomName());
                            intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                            intent.putExtra("sysHQty", model.getCaseQty());
                            intent.putExtra("sysLuom", model.getlUomName());
                            intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                            intent.putExtra("sysLQty", model.getPieceQty());
                            // intent.putExtra("totalPiece", model.getTotalpcs());
                            intent.putExtra("lowerUpc", model.getLowerUpc());
                            intent.putExtra("higherUpc", model.getHigherUpc());
                            intent.putExtra("isPage", isPage);
//                    intent.putExtra("vanStockHuom", model.getHuomname());
//                    intent.putExtra("vanStockLuom", model.getLuomname());
//                    intent.putExtra("vanStockHqty", model.getCaseVanStock());
//                    intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                    intent.putExtra("totalCount", holder.totPc.getText().toString());
//                    intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                            intent.putExtra("customerId", customerId);
                            intent.putExtra("payType", payment_type);
                            intent.putExtra("linetotal", model.getLineTotal());
                            intent.putExtra("WeighingItem", model.getWeighingItem());
                        intent.putExtra("mustsell", model.getIs_mus_sell_item());
                        intent.putExtra("promo", model.getIs_promotion());
                        intent.putExtra("stock", model.getStockQty());
                        intent.putExtra("baseuom", model.getBaseUom());

                            //intent.putExtra("status",model.getStatus());
                            ((CollectionDetailActivity) cContext).startActivityForResult(intent, 2);
                        //}
//                        else{
//
//                        ivListener.callPopup(position);
//                        }
                }}
            });
            holder.rlItemDetailpromotion.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // promoassignmentListener.callPopupPromotion(position);
                }
            });
            if(isApproved.equals("approved")){
                disableApprovedViews(holder,model);
            }
            else {
                enableApprovedViews(holder,model);
            }
            holder.etCaseQty.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    holder.etCaseQty.requestFocus();
                    return false;
                }
            });
            holder.etPieceQty.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    holder.etPieceQty.requestFocus();
                    return false;
                }
            });

            holder.tvHigherUom.setOnClickListener(v -> {
                Log.d("hai",LoginSharedPref.getRotEnableMultipleUom());
//                if(LoginSharedPref.getRotEnableMultipleUom().equals("Y")) {
                    Intent intent = new Intent(cContext, ItemDetailActivity.class);
                    intent.putExtra("ItemId", model.getCld_itm_id());
                    intent.putExtra("ItemCode", model.getPrdCode());
                    intent.putExtra("ItemName", model.getItm_name());
                    intent.putExtra("itemimage", model.getItmImage());
                    intent.putExtra("ItemDesc", "");
                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                    intent.putExtra("sysHuomName", model.gethUomName());
                    intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                    intent.putExtra("sysHQty", model.getCaseQty());
                    intent.putExtra("sysLuom", model.getlUomName());
                    intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                    intent.putExtra("sysLQty", model.getPieceQty());
                    // intent.putExtra("totalPiece", model.getTotalpcs());
                    intent.putExtra("lowerUpc", model.getLowerUpc());
                    intent.putExtra("higherUpc", model.getHigherUpc());
                    intent.putExtra("isPage", isPage);
//                    intent.putExtra("vanStockHuom", model.getHuomname());
//                    intent.putExtra("vanStockLuom", model.getLuomname());
//                    intent.putExtra("vanStockHqty", model.getCaseVanStock());
//                    intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                    intent.putExtra("totalCount", holder.totPc.getText().toString());
//                    intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                    intent.putExtra("customerId", customerId);
                    intent.putExtra("payType", payment_type);
                    intent.putExtra("linetotal", model.getLineTotal());
                    intent.putExtra("WeighingItem", model.getWeighingItem());
                intent.putExtra("mustsell", model.getIs_mus_sell_item());
                intent.putExtra("promo", model.getIs_promotion());
                intent.putExtra("stock", model.getStockQty());
                intent.putExtra("baseuom", model.getBaseUom());

                    //intent.putExtra("status",model.getStatus());
                    ((CollectionDetailActivity) cContext).startActivityForResult(intent, 2);
//                }
            });
            holder.tvLowerUom.setOnClickListener(v -> {
//                if(LoginSharedPref.getRotEnableMultipleUom().equals("Y")) {
                    Intent intent = new Intent(cContext, ItemDetailActivity.class);
                    intent.putExtra("ItemId", model.getCld_itm_id());
                    intent.putExtra("ItemCode", model.getPrdCode());
                    intent.putExtra("ItemName", model.getItm_name());
                    intent.putExtra("itemimage", model.getItmImage());
                    intent.putExtra("ItemDesc", "");
                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                    intent.putExtra("sysHuomName", model.gethUomName());
                    intent.putExtra("sysHuomId", model.getSelectedHigherUom());
                    intent.putExtra("sysHQty", model.getCaseQty());
                    intent.putExtra("sysLuom", model.getlUomName());
                    intent.putExtra("sysLuomId", model.getSelectedLowerUom());
                    intent.putExtra("sysLQty", model.getPieceQty());
                    intent.putExtra("linetotal", model.getLineTotal());
                    Log.d("sysLQty", model.getPieceQty());

                    // intent.putExtra("totalPiece", model.getTotalpcs());
                    intent.putExtra("lowerUpc", model.getLowerUpc());
                    intent.putExtra("higherUpc", model.getHigherUpc());
                    intent.putExtra("isPage", isPage);
//                    intent.putExtra("vanStockHuom", model.getHuomname());
//                    intent.putExtra("vanStockLuom", model.getLuomname());
//                    intent.putExtra("vanStockHqty", model.getCaseVanStock());
//                    intent.putExtra("vanStockLqty", model.getPieceVanStock());
//                    intent.putExtra("totalCount", holder.totPc.getText().toString());
//                    intent.putExtra("totEnteredPc", holder.totEnteredPc.getText().toString());
                    intent.putExtra("customerId", customerId);
                    intent.putExtra("payType", payment_type);
                    intent.putExtra("WeighingItem", model.getWeighingItem());
                intent.putExtra("mustsell", model.getIs_mus_sell_item());
                intent.putExtra("promo", model.getIs_promotion());
                intent.putExtra("stock", model.getStockQty());
                intent.putExtra("baseuom", model.getBaseUom());

                //intent.putExtra("status",model.getStatus());
                    ((CollectionDetailActivity) cContext).startActivityForResult(intent, 2);
//                }
            });

        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(cContext.getResources().getString(R.string.alert), "fullMessage", cContext.getResources().getString(R.string.ok), "", "","");
        }
    }
    @Override
    public int getItemCount() {
        return item_list.size();
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvPromoStatus,itemName, tv_warehouseStock,casePrice, piecePrice, tvUpc, tvLineTotal, tvvatperc,tvVat,tvdrafthqty,tvdraftlqty,tvHigherUom,tvLowerUom;
        EditText etCaseQty, etPieceQty;
        ImageView csPlusIv, csMinusIv, pcPlusIv, pcMinusIV;
        ImageView plusIv, minusIv;
        Spinner spHigherUom, spLowerUom;
        TextView itemCode,tvMustSellStatus,tvApprovalStatus,tvFreqBoughtItemsStatus,tv_oos_status;
        LinearLayout llLowerUomView;
        RelativeLayout rlItemDetail,rlItemDetailpromotion;

        SpinnerAdapterUOM spHigherUomAdapter;
        SpinnerAdapterUOM spLowerUomAdapter;
        private ArrayList<SpinnerDataModelUOM> spHigherUomList = new ArrayList<>();
        private ArrayList<SpinnerDataModelUOM> spLowerUomList = new ArrayList<>();
        public CustomTextWatcher textWatcher;
        public ViewHolderItem(@NonNull View itemView, CustomTextWatcher watcher, Context context) {
            super(itemView);
            itemName = itemView.findViewById(R.id.tv_item_name_collection_detail_adapter);
            itemName = itemView.findViewById(R.id.tv_item_name_collection_detail_adapter);
            tv_warehouseStock = itemView.findViewById(R.id.tv_warehouseStock);
            llLowerUomView = itemView.findViewById(R.id.ll_pc);
            casePrice = itemView.findViewById(R.id.tv_cs_price_collection_detail_adapter);
            tvApprovalStatus = itemView.findViewById(R.id.tv_approval_status);
            piecePrice = itemView.findViewById(R.id.tv_pc_price_collection_detail_adapter);
            etCaseQty = itemView.findViewById(R.id.et_adj_csqty_collection_detail_adapter);
            etPieceQty = itemView.findViewById(R.id.et_pc_adj_qty_collection_detail_adapter);
            csPlusIv = itemView.findViewById(R.id.iv_plus_case_collection_detail_adapter);
            csMinusIv = itemView.findViewById(R.id.iv_minus_case_collection_detail_adapter);
            pcPlusIv = itemView.findViewById(R.id.iv_pc_plus_collection_detail_adapter);
            pcMinusIV = itemView.findViewById(R.id.iv_pc_minus_collection_detail_adapter);
            tvUpc = itemView.findViewById(R.id.tv_upc_count_collection_detail_adapter);
            tvVat = itemView.findViewById(R.id.tv_vat_val_collection_detail_adapter);
            tvLineTotal = itemView.findViewById(R.id.tv_aed_val_collection_detail_adapter);
            itemCode = itemView.findViewById(R.id.tv_item_code_collection_detail_adapter);
            rlItemDetail = itemView.findViewById(R.id.rl_item);
            rlItemDetailpromotion = itemView.findViewById(R.id.rl_cs_pc);
            spHigherUom = itemView.findViewById(R.id.sp_cs_collection_detail_adapter);
            spLowerUom = itemView.findViewById(R.id.sp_pc_collection_detail_adapter);
            tvdrafthqty = itemView.findViewById(R.id.tv_draft_h_qty);
            tvdraftlqty = itemView.findViewById(R.id.tv_draft_l_qty);
            tvMustSellStatus = itemView.findViewById(R.id.tv_must_sell_status);
            tvPromoStatus = itemView.findViewById(R.id.tv_promo_status);
            tvvatperc = itemView.findViewById(R.id.tv_val_perc);
            tvHigherUom = itemView.findViewById(R.id.tv_higher_uom_collection_adapter);
            tvLowerUom = itemView.findViewById(R.id.tv_lower_uom_collection_adapter);
            tvFreqBoughtItemsStatus = itemView.findViewById(R.id.tv_freq_bought_items_status);
            tv_oos_status = itemView.findViewById(R.id.tv_oos_status);

            spHigherUom.setFocusableInTouchMode(true);
            spLowerUom.setFocusableInTouchMode(true);
            this.textWatcher = watcher;

            //font
            itemCode.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            itemName.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));
            casePrice.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            piecePrice.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            etCaseQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            etPieceQty.setTextSize(context.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvLineTotal.setTextSize(context.getResources().getDimensionPixelSize(Variables.getItemFooterFont()[FontSharedPref.getItemFooterFont()]));


            spHigherUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int spPosition, long id) {
                    if (higher) {
                        higher = false;
                        item_list.get(getAbsoluteAdapterPosition()).setSelectedHigherUom(spHigherUomList.get(spPosition).getUomID());
                        item_list.get(getAbsoluteAdapterPosition()).setCaseQty("0");
                        item_list.get(getAbsoluteAdapterPosition()).setSelectedLowerUom("0");
                        item_list.get(getAbsoluteAdapterPosition()).setPieceQty("0");
                        spHigherUom.clearFocus();
                        notifyItemChanged(getAbsoluteAdapterPosition());
                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            spLowerUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int spPosition, long id) {
                    if (lower) {
                        lower = false;
                        item_list.get(getAbsoluteAdapterPosition()).setSelectedLowerUom(spLowerUomList.get(spPosition).getUomID());
                        item_list.get(getAbsoluteAdapterPosition()).setPieceQty("0");
                        spLowerUom.clearFocus();
                        notifyItemChanged(getAbsoluteAdapterPosition());

                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            spHigherUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View v, boolean hasFocus) {
                    if (hasFocus) {
                        higher = true;
                        spHigherUom.performClick();
                    } else {
                        higher = false;
                    }
                }
            });
            spLowerUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View v, boolean hasFocus) {
                    if (hasFocus) {
                        lower = true;
                        spLowerUom.performClick();
                    } else {
                        lower = false;
                    }
                }
            });
        }
    }
    public void updateList(ArrayList<CollectionReqDetailsDataModel> list) {
        item_list = list;
        notifyDataSetChanged();

    }

    public ArrayList<SpinnerDataModelUOM> getLowerUomList(ArrayList<SpinnerDataModelUOM> uomList, String higherUomUpc) {
        ArrayList<SpinnerDataModelUOM> spList = new ArrayList<>();
        for (int i = 0; i < uomList.size(); i++) {
            if (Integer.parseInt(uomList.get(i).getUpc()) < Integer.parseInt(higherUomUpc)) {
                spList.add(uomList.get(i));
            }
        }
        return spList;
    }
//    public class CustomTextWatcher implements TextWatcher {
//
//        private int position;
//        private int listPosition;
//
//        private String tvFlag;
//        long last_text_edit_time = 0;
//        long delay = 1000;
//        String strText = "";
//        Handler handler = new Handler();
//        private TextView tvTotal;
//        private EditText etPieceQty;
//
//
//        public void updatePosition(int position, String tvFlag, int listPosition, TextView tvTotal, EditText etPieceQty) {
//            this.position = position;
//            this.listPosition = listPosition;
//            this.tvFlag = tvFlag;
//            this.tvTotal = tvTotal;
//            this.etPieceQty = etPieceQty;
//
//        }
//
//        @Override
//        public void afterTextChanged(Editable s) {
//            if (isEditing) {
//                strText = s.toString().trim();
//                if (tvFlag.equals("case")) {
//                    item_list.get(position).setCaseQty(strText);
//                    if (item_list.get(position).getCaseQty().equals("")) {
//                        item_list.get(position).setCaseQty("0");
//                        listener.PlusPressed(position);
//                    } else {
//                        Double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
//                                (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
//                        item_list.get(position).setLineTotal(String.valueOf(total));
//                        tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
//                        int orderedQty=0;
//                        try {
//                            orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
//                                    + (Integer.parseInt(item_list.get(position).getLowerUpc()) + Integer.parseInt(item_list.get(position).getPieceQty())));
//                        }
//                        catch (Exception ex)
//                        {
//
//                        }
//                        item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
//
//                        listener.PlusPressed(position);
//                    }
//
//                } else {
//                    item_list.get(position).setPieceQty(strText);
//                    if (item_list.get(position).getPieceQty().equals("")) {
//                        item_list.get(position).setPieceQty("0");
//                        listener.PlusPressed(position);
//                    }
//                    else {
//                        Double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
//                                (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
//                        item_list.get(position).setLineTotal(String.valueOf(total));
//                        tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
//                        int orderedQty=0;
//                        try {
//                            orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
//                                    + (Integer.parseInt(item_list.get(position).getLowerUpc()) + Integer.parseInt(item_list.get(position).getPieceQty())));
//                        }
//                        catch (Exception ex)
//                        {
//
//                        }
//                        item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
//
//                        listener.PlusPressed(position);
//                    }
//
//                }
//            }
////
////            Double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
////                    (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
////            item_list.get(position).setLineTotal(String.valueOf(total));
////            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
////            int orderedQty=0;
////            try {
////                orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
////                        + (Integer.parseInt(item_list.get(position).getLowerUpc()) + Integer.parseInt(item_list.get(position).getPieceQty())));
////            }
////            catch (Exception ex)
////            {
////
////            }
////            item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
//
//
//
//        }
//
//        @Override
//        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
//        }
//
//        @Override
//        public void onTextChanged(CharSequence s, int start, int before, int count) {
//        }
//
//        private Runnable input_finish_checker = new Runnable() {
//            public void run() {
//                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
//                    isEditing = false;
//                }
//            }
//        };
//
//    }

    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private int listPosition;
        private String tvFlag;
        long last_text_edit_time = 0;
        long delay = 1000;
        String strText = "";
        Handler handler = new Handler();
        private TextView tvTotal;
        private EditText activeEditText;


        public void updatePosition(int position, String tvFlag, int listPosition, TextView tvTotal, EditText editText) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.tvTotal = tvTotal;
            this.activeEditText = editText;
        }

        @Override
        public void afterTextChanged(Editable s) {
            try {
                if (isEditing) {
                    strText = s.toString().trim();
                    String weighingItem = item_list.get(position).getWeighingItem(); // "Y" or "N"
                    if (strText.equals(".")) {
                        return;
                    }

                    int maxDigits = 100; // Default large value
                    try {
                        String maxDigitStr = StartEndDayProcessSharedPref.getOrderRequestQtyMaxDigit();
                        if (maxDigitStr != null && !maxDigitStr.isEmpty()) {
                            maxDigits = Integer.parseInt(maxDigitStr);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    boolean limitApplied = false;
                    int currentDigits = strText.replace(".", "").length();
                    if (currentDigits > maxDigits) {
                        StringBuilder sb = new StringBuilder();
                        int digits = 0;
                        for (int i = 0; i < strText.length(); i++) {
                            char c = strText.charAt(i);
                            if (c == '.') {
                                sb.append(c);
                            } else if (Character.isDigit(c)) {
                                if (digits < maxDigits) {
                                    sb.append(c);
                                    digits++;
                                }
                            }
                        }
                        strText = sb.toString();
                        limitApplied = true;
                    }

                    if (limitApplied) {
                        activeEditText.removeTextChangedListener(this);
                        activeEditText.setText(strText);
                        activeEditText.setSelection(strText.length());
                        activeEditText.addTextChangedListener(this);
                    }
                    if (
                            strText.startsWith(".") ||
                                    strText.matches("^0\\.0+$")
                    ) {
                        double v = safeDouble(strText);
                        if (v == 0) {
                            strText = "0";

                            activeEditText.removeTextChangedListener(this);
                            activeEditText.setText(strText);
                            activeEditText.setSelection(strText.length());
                            activeEditText.addTextChangedListener(this);
                            return;
                        }
                    }


                    int decimalLimit = Integer.parseInt(
                            StartEndDayProcessSharedPref.getweighing_decimalcount()
                    );
                    // 🔹 Restrict input based on weighing type
                    if ("Y".equalsIgnoreCase(weighingItem)) {
                        int index = strText.indexOf(".");
                        if(index != -1) {
                            int decimals = strText.length() - index - 1;

                            if (decimals > decimalLimit) {
                                strText = strText.substring(0, index + decimalLimit + 1);

                                activeEditText.removeTextChangedListener(this);
                                activeEditText.setText(strText);
                                activeEditText.setSelection(strText.length());
                                activeEditText.addTextChangedListener(this);
                            }
                        }
                    } else {
                        // ✅ Non-weighing → force integers only
                        if (strText.contains(".")) {
                            strText = strText.substring(0, strText.indexOf(".")); // cut decimals
                            activeEditText.removeTextChangedListener(this);
                            activeEditText.setText(strText);
                            activeEditText.setSelection(strText.length());
                            activeEditText.addTextChangedListener(this);
                        }
                    }

                    if (tvFlag.equals("case")) {
                        item_list.get(position).setCaseQty(strText);

                        if (item_list.get(position).getCaseQty().equals("")) {
                            item_list.get(position).setCaseQty("0");
                            listener.PlusPressed(position);
                        } else {
//                            double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
//                                    (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
                            double total =
                                    (safeDouble(item_list.get(position).getCaseQty()) *
                                            safeDouble(item_list.get(position).getCasePrice()))
                                            + (safeDouble(item_list.get(position).getPieceQty()) *
                                            safeDouble(item_list.get(position).getPiecePrice()));
                            item_list.get(position).setLineTotal(String.valueOf(total));
                            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " +
                                    String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));

                            try {
                                if ("Y".equalsIgnoreCase(weighingItem)) {
                                    double orderedQty = (safeDouble(item_list.get(position).getHigherUpc()) *
                                            safeDouble(item_list.get(position).getCaseQty())) +
                                            (safeDouble(item_list.get(position).getLowerUpc()) *
                                                    safeDouble(item_list.get(position).getPieceQty()));

                                    item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
                                } else {
                                    int orderedQty = (Integer.parseInt(item_list.get(position).getHigherUpc()) *
                                            Integer.parseInt(item_list.get(position).getCaseQty())) +
                                            (Integer.parseInt(item_list.get(position).getLowerUpc()) *
                                                    Integer.parseInt(item_list.get(position).getPieceQty()));

                                    item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
                                }
                            } catch (Exception ex) {
                                ex.printStackTrace();
                            }

                            listener.PlusPressed(position);
                        }
                    } else {
                        item_list.get(position).setPieceQty(strText);

                        if (item_list.get(position).getPieceQty().equals("")) {
                            item_list.get(position).setPieceQty("0");
                            listener.PlusPressed(position);
                        } else {
                            double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
                                    (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));

                            item_list.get(position).setLineTotal(String.valueOf(total));
                            tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " +
                                    String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));

                            try {
                                if ("Y".equalsIgnoreCase(weighingItem)) {
                                    double orderedQty = (Double.parseDouble(item_list.get(position).getHigherUpc()) *
                                            Double.parseDouble(item_list.get(position).getCaseQty())) +
                                            (Double.parseDouble(item_list.get(position).getLowerUpc()) *
                                                    Double.parseDouble(item_list.get(position).getPieceQty()));

                                    item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
                                } else {
                                    int orderedQty = (Integer.parseInt(item_list.get(position).getHigherUpc()) *
                                            Integer.parseInt(item_list.get(position).getCaseQty())) +
                                            (Integer.parseInt(item_list.get(position).getLowerUpc()) *
                                                    Integer.parseInt(item_list.get(position).getPieceQty()));

                                    item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
                                }
                            } catch (Exception ex) {
                                ex.printStackTrace();
                            }

                            listener.PlusPressed(position);
                        }
                    }
                }
            }
            catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(cContext.getResources().getString(R.string.alert), "1", cContext.getResources().getString(R.string.ok), "", "","");
        }
        }


        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                    isEditing = false;
                }
            }
        };
    }

    private void handleCsPlusIVClick(CollectionDetailAdapter.ViewHolderItem holder, int position, CollectionReqDetailsDataModel model) {

       try {
           holder.csPlusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
           holder.etCaseQty.clearFocus();

           boolean isWeighing = "Y".equalsIgnoreCase(model.getWeighingItem());

           // 🔹 Set input type dynamically
           if (isWeighing) {
               holder.etCaseQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
           } else {
               holder.etCaseQty.setInputType(InputType.TYPE_CLASS_NUMBER);
           }

           // ✅ Handle Plus Click
           if (holder.etCaseQty.getText().length() > 0) {
               if (isWeighing) {
                   // --- Weighing (double) ---
                   String txt = holder.etCaseQty.getText().toString().trim();

                   double val;
                   if (txt.isEmpty() || txt.equals(".")) {
                       val = 0.0;
                   } else {
                       try {
                           val = Double.parseDouble(txt);
                       } catch (Exception e) {
                           val = 0.0;   // final safety
                       }
                   }
//                double val = Double.parseDouble(holder.etCaseQty.getText().toString().trim());
                   val = val + 1.0; // step increment
                   
                   int maxDigits = 100;
                   try {
                       String maxDigitStr = StartEndDayProcessSharedPref.getOrderRequestQtyMaxDigit();
                       if (maxDigitStr != null && !maxDigitStr.isEmpty()) maxDigits = Integer.parseInt(maxDigitStr);
                   } catch (Exception e) {}
                   int decimalLimit = Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount());
                   
                   String formattedVal = String.format(Locale.US, "%." + decimalLimit + "f", val);
                   if (formattedVal.replace(".", "").length() > maxDigits) {
                       val = val - 1.0; // Revert
                   }
                   
                   holder.etCaseQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", val));
//                holder.etCaseQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));
                   item_list.get(position).setCaseQty(String.valueOf(val));
               } else {
                   // --- Normal (int) ---
                   int val = Integer.parseInt(holder.etCaseQty.getText().toString().trim());
                   int maxDigits = 100;
                   try {
                       String maxDigitStr = StartEndDayProcessSharedPref.getOrderRequestQtyMaxDigit();
                       if (maxDigitStr != null && !maxDigitStr.isEmpty()) maxDigits = Integer.parseInt(maxDigitStr);
                   } catch (Exception e) {}

                   if (String.valueOf(val + 1).length() <= maxDigits) {
                       val = val + 1;
                   }
                   holder.etCaseQty.setText(String.valueOf(val));
                   item_list.get(position).setCaseQty(String.valueOf(val));
               }
           } else {
               // ✅ If empty, set default
               if (isWeighing) {
                   holder.etCaseQty.setText("1.0");
                   item_list.get(position).setCaseQty("1.0");
               } else {
                   holder.etCaseQty.setText("1");
                   item_list.get(position).setCaseQty("1");
               }
           }

           isEditing = false;

           // --- 🔹 Total Calculation ---
           double total = 0.0;

           if (isWeighing) {
               // Weighing → double calc
               double caseQty = Double.parseDouble(model.getCaseQty());
               double casePrice = Double.parseDouble(model.getCasePrice());
               double pieceQty = Double.parseDouble(model.getPieceQty());
               String piecePriceStr = model.getPiecePrice();
               double piecePrice = 0.0;

               if (piecePriceStr != null && !piecePriceStr.trim().isEmpty()) {
                   try {
                       piecePrice = Double.parseDouble(piecePriceStr.trim());
                   } catch (NumberFormatException e) {
                       piecePrice = 0.0; // fallback if it's not a valid number
                   }
               }

               total = (caseQty * casePrice) + (pieceQty * piecePrice);

               double orderedQty = ((Integer.parseInt(model.getHigherUpc()) * caseQty) +
                       (Integer.parseInt(model.getLowerUpc()) * pieceQty));
               model.setOdd_TotalQty(String.valueOf(orderedQty));

           } else {
               // Normal → int calc
               int caseQty = Integer.parseInt(model.getCaseQty());
//            double casePrice = Double.parseDouble(model.getCasePrice());
               int pieceQty = Integer.parseInt(model.getPieceQty());
//            double piecePrice = Double.parseDouble(model.getPiecePrice());
               String casePriceStr = model.getCasePrice();
               String piecePriceStr = model.getPiecePrice();
               double piecePrice = 0.0;
               double casePrice = 0.0;

               if (piecePriceStr != null && !piecePriceStr.trim().isEmpty()) {
                   try {
                       piecePrice = Double.parseDouble(piecePriceStr.trim());
                   } catch (NumberFormatException e) {
                       piecePrice = 0.0; // fallback if it's not a valid number
                   }
               }
               if (casePriceStr != null && !casePriceStr.trim().isEmpty()) {
                   try {
                       casePrice = Double.parseDouble(casePriceStr.trim());
                   } catch (NumberFormatException e) {
                       casePrice = 0.0; // fallback if it's not a valid number
                   }
               }

               total = (caseQty * casePrice) + (pieceQty * piecePrice);

               int orderedQty = ((Integer.parseInt(model.getHigherUpc()) * caseQty) +
                       (Integer.parseInt(model.getLowerUpc()) * pieceQty));
               model.setOdd_TotalQty(String.valueOf(orderedQty));
           }

           model.setLineTotal(String.valueOf(total));
           holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " +
                   String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));

           notifyItemChanged(position);
           listener.PlusPressed(position);
       }
       catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(cContext.getResources().getString(R.string.alert), "fullMessage2", cContext.getResources().getString(R.string.ok), "", "","");
        }
    }


    private void handleCsMinusIvClick(CollectionDetailAdapter.ViewHolderItem holder, int position, CollectionReqDetailsDataModel model) {

        try {
            holder.etCaseQty.clearFocus();

            boolean isWeighing = "Y".equalsIgnoreCase(model.getWeighingItem()); // check flag

            if (holder.etCaseQty.getText().length() > 0) {
                holder.csMinusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));

                if (isWeighing) {
                    // ✅ Weighing item → decimal
                    String txt = holder.etCaseQty.getText().toString().trim();

                    double val;
                    if (txt.isEmpty() || txt.equals(".")) {
                        val = 0.0;
                    } else {
                        try {
                            val = Double.parseDouble(txt);
                        } catch (Exception e) {
                            val = 0.0;   // final safety
                        }
                    }
//                double val = Double.parseDouble(holder.etCaseQty.getText().toString().trim());
                    if (val > 0) {
                        val = val - 1.0;   // or use -0.5 if fractions allowed
                    }
                    if (val <= 0) {
                        holder.etCaseQty.setText("");
                        val = 0.0;
                    } else {
                        int maxDigits = 100;
                        try {
                            String maxDigitStr = StartEndDayProcessSharedPref.getOrderRequestQtyMaxDigit();
                            if (maxDigitStr != null && !maxDigitStr.isEmpty()) maxDigits = Integer.parseInt(maxDigitStr);
                        } catch (Exception e) {}
                        int decimalLimit = Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount());
                        
                        String formattedVal = String.format(Locale.US, "%." + decimalLimit + "f", val);
                        if (formattedVal.replace(".", "").length() > maxDigits) val = val + 1.0; // revert
                        
                        holder.etCaseQty.setText(String.format(Locale.US, "%." + decimalLimit + "f", val));
//                    holder.etCaseQty.setText(String.format(Locale.US, "%,." +
//                            StartEndDayProcessSharedPref.getDecimalcount() + "f", val));
                    }
                    item_list.get(position).setCaseQty(String.valueOf(val));

                } else {
                    // ✅ Normal item → integer
                    int val = Integer.parseInt(holder.etCaseQty.getText().toString().trim());
                    if (val > 0) {
                        val = val - 1;
                    }
                    if (val <= 0) {
                        holder.etCaseQty.setText("");
                        val = 0;
                    } else {
                        int maxDigits = 100;
                        try {
                            String maxDigitStr = StartEndDayProcessSharedPref.getOrderRequestQtyMaxDigit();
                            if (maxDigitStr != null && !maxDigitStr.isEmpty()) maxDigits = Integer.parseInt(maxDigitStr);
                        } catch (Exception e) {}

                        if (String.valueOf(val).length() > maxDigits) val = val + 1; // revert

                        holder.etCaseQty.setText(String.valueOf(val));
                    }
                    item_list.get(position).setCaseQty(String.valueOf(val));
                }

                isEditing = false;

                // --- Calculation ---
                double total =
                        (safeDouble(model.getCaseQty()) * safeDouble(model.getCasePrice())) +
                                (safeDouble(model.getPieceQty()) * safeDouble(model.getPiecePrice()));

//            double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                    (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                model.setLineTotal(String.valueOf(total));
                holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " +
                        String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));

                int orderedQty = 0;
                try {
                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * (int) Double.parseDouble(model.getCaseQty())) +
                            (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                } catch (Exception ex) {
                }
                model.setOdd_TotalQty(String.valueOf(orderedQty));

                notifyItemChanged(position);
                listener.PlusPressed(position);

            } else {
                // ✅ If empty, treat as zero
                if (isWeighing) {
                    holder.etCaseQty.setText("");
                    item_list.get(position).setCaseQty("0.0");
                } else {
                    holder.etCaseQty.setText("");
                    item_list.get(position).setCaseQty("0");
                }

                isEditing = false;

                // --- Calculation ---
//            double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                    (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                double total =
                        (safeDouble(model.getCaseQty()) * safeDouble(model.getCasePrice())) +
                                (safeDouble(model.getPieceQty()) * safeDouble(model.getPiecePrice()));

                model.setLineTotal(String.valueOf(total));
                holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " +
                        String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));

                int orderedQty = 0;
                try {
                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * (int) Double.parseDouble(model.getCaseQty())) +
                            (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                } catch (Exception ex) {
                }
                model.setOdd_TotalQty(String.valueOf(orderedQty));

                notifyItemChanged(position);
                listener.PlusPressed(position);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(cContext.getResources().getString(R.string.alert), "fullMessage3", cContext.getResources().getString(R.string.ok), "", "","");
        }
    }

    //    private void handleCsPlusIVClick(CollectionDetailAdapter.ViewHolderItem holder, int position, CollectionReqDetailsDataModel model) {
//        holder.csPlusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//        holder.etCaseQty.clearFocus();
//        if (isPage.equals("collection")) {
//            if (holder.etCaseQty.getText().length() > 0) {
//                int val = Integer.parseInt(holder.etCaseQty.getText().toString());
//                val = val + 1;
//                holder.etCaseQty.setText(String.valueOf(val));
//                isEditing = false;
//                item_list.get(position).setCaseQty(String.valueOf(val));
//                // calculation
//
//                Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
//                model.setLineTotal(String.valueOf(total));
//                holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
//                int orderedQty = 0;
//                try {
//                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
//                } catch (Exception ex) {
//                }
//                model.setOdd_TotalQty(String.valueOf(orderedQty));
//                notifyItemChanged(position);
////                                listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
//                listener.PlusPressed(position);
//
//            } else {
//                if (Integer.parseInt(model.getReqQty()) == 0) {
//                    holder.etCaseQty.setText(String.valueOf(0));
//                } else {
//                    holder.etCaseQty.setText(String.valueOf(1));
//                }
//                isEditing = false;
//                item_list.get(position).setCaseQty(holder.etCaseQty.getText().toString());
//                // calculation
//
//                Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
//                model.setLineTotal(String.valueOf(total));
//                holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
//                int orderedQty = 0;
//                try {
//                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
//                } catch (Exception ex) {
//                }
//                model.setOdd_TotalQty(String.valueOf(orderedQty));
//                notifyItemChanged(position);
//                //    listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
//                listener.PlusPressed(position);
//            }
//        } else {
//            if (holder.etCaseQty.getText().length() > 0) {
//                int val = Integer.parseInt(holder.etCaseQty.getText().toString());
//                val = val + 1;
//                holder.etCaseQty.setText(String.valueOf(val));
//            } else {
//
//                holder.etCaseQty.setText(String.valueOf(1));
//            }
//            isEditing = false;
//            String s = holder.etCaseQty.getText().toString();
//            item_list.get(position).setCaseQty(holder.etCaseQty.getText().toString());
//            // calculation
//
//            Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                    (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
//            model.setLineTotal(String.valueOf(total));
//            holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
//            int orderedQty = 0;
//            try {
//                orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
//            } catch (Exception ex) {
//            }
//            model.setOdd_TotalQty(String.valueOf(orderedQty));
//            notifyItemChanged(position);
//            //  listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
//            listener.PlusPressed(position);
//        }
//    }
//


    private void handlePcPlusIVClick(CollectionDetailAdapter.ViewHolderItem holder, int position, CollectionReqDetailsDataModel model) {
        try {
            holder.pcPlusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
            holder.etPieceQty.clearFocus();
            if (isPage.equals("collection")) {
                if (holder.etPieceQty.getText().length() > 0) {

                    int val = Integer.parseInt(holder.etPieceQty.getText().toString());

                    if (val < (Integer.parseInt(model.getUpc()) - 1) && val < (Integer.parseInt(model.getUpc()) - 1)) {
                        int maxDigits = 100;
                        try {
                            String maxDigitStr = StartEndDayProcessSharedPref.getOrderRequestQtyMaxDigit();
                            if (maxDigitStr != null && !maxDigitStr.isEmpty()) maxDigits = Integer.parseInt(maxDigitStr);
                        } catch (Exception e) {}

                        if (String.valueOf(val + 1).length() <= maxDigits) {
                            val = val + 1;
                        }
                        holder.etPieceQty.setText(String.valueOf(val));
                        isEditing = false;
                        item_list.get(position).setPieceQty(String.valueOf(val));
// calculation
                        double total =
                                (safeDouble(model.getCaseQty()) * safeDouble(model.getCasePrice())) +
                                        (safeDouble(model.getPieceQty()) * safeDouble(model.getPiecePrice()));
//
//
//                    Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                            (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                        model.setLineTotal(String.valueOf(total));
                        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        int orderedQty = 0;
                        try {
                            orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                        } catch (Exception ex) {
                        }
                        model.setOdd_TotalQty(String.valueOf(orderedQty));
                        notifyItemChanged(position);
                        //     listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                        listener.PlusPressed(position);
                    }

                } else {
                    if (Integer.parseInt(model.getReqQty()) == 0) {
                        holder.etPieceQty.setText(String.valueOf(0));
                    } else {
                        holder.etPieceQty.setText(String.valueOf(1));
                    }
                    isEditing = false;
                    item_list.get(position).setPieceQty(holder.etPieceQty.getText().toString());
                    // calculation
                    double total =
                            (safeDouble(model.getCaseQty()) * safeDouble(model.getCasePrice())) +
                                    (safeDouble(model.getPieceQty()) * safeDouble(model.getPiecePrice()));

//                Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                    model.setLineTotal(String.valueOf(total));
                    holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                    int orderedQty = 0;
                    try {
                        orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                    } catch (Exception ex) {
                    }
                    model.setOdd_TotalQty(String.valueOf(orderedQty));
                    notifyItemChanged(position);
                    //    listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                    listener.PlusPressed(position);
                }
            } else {
                String txt = holder.etPieceQty.getText().toString();

                if (holder.etPieceQty.getText().length() > 0) {
                    int val = Integer.parseInt(holder.etPieceQty.getText().toString());

                    int maxDigits = 100;
                    try {
                        String maxDigitStr = StartEndDayProcessSharedPref.getOrderRequestQtyMaxDigit();
                        if (maxDigitStr != null && !maxDigitStr.isEmpty()) maxDigits = Integer.parseInt(maxDigitStr);
                    } catch (Exception e) {}

                    if (String.valueOf(val + 1).length() <= maxDigits) {
                        val = val + 1;
                    }
                    holder.etPieceQty.setText(String.valueOf(val));
                    //  }
                } else {

                    holder.etPieceQty.setText(String.valueOf(1));
                }
                isEditing = false;
                item_list.get(position).setPieceQty(holder.etPieceQty.getText().toString());
                // calculation
                double total =
                        (safeDouble(model.getCaseQty()) * safeDouble(model.getCasePrice())) +
                                (safeDouble(model.getPieceQty()) * safeDouble(model.getPiecePrice()));
//
//            Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                    (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                model.setLineTotal(String.valueOf(total));
                holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                int orderedQty = 0;
                try {
                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                } catch (Exception ex) {
                }
                model.setOdd_TotalQty(String.valueOf(orderedQty));
                notifyItemChanged(position);
                //  listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                listener.PlusPressed(position);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(cContext.getResources().getString(R.string.alert), "fullMessage5", cContext.getResources().getString(R.string.ok), "", "","");
        }
    }


    //    private void handleCsMinusIvClick(CollectionDetailAdapter.ViewHolderItem holder, int position, CollectionReqDetailsDataModel model) {
//        holder.etCaseQty.clearFocus();
//        if (holder.etCaseQty.getText().length() > 0) {
//
//            int val = Integer.parseInt(holder.etCaseQty.getText().toString());
//            if (val > 0) {
//                holder.csMinusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                val = val - 1;
//                if (val == 0) {
//                    holder.etCaseQty.setText("");
//                } else {
//                    holder.etCaseQty.setText(String.valueOf(val));
//                }
//                isEditing = false;
//                item_list.get(position).setCaseQty(String.valueOf(val));
//                // calculation
//
//                Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
//                model.setLineTotal(String.valueOf(total));
//                holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
//                int orderedQty = 0;
//                try {
//                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
//                } catch (Exception ex) {
//                }
//                model.setOdd_TotalQty(String.valueOf(orderedQty));
//                notifyItemChanged(position);
////                        listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
//                listener.PlusPressed(position);
//            }
//        } else {
//            holder.etCaseQty.setText("");
//            isEditing = false;
//            item_list.get(position).setCaseQty("0");
//            // calculation
//
//            Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                    (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
//            model.setLineTotal(String.valueOf(total));
//            holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
//            int orderedQty = 0;
//            try {
//                orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
//            } catch (Exception ex) {
//            }
//            model.setOdd_TotalQty(String.valueOf(orderedQty));
//            notifyItemChanged(position);
//            //  listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
//            listener.PlusPressed(position);
//        }
//    }
    private void handlePcMinusIvClick(CollectionDetailAdapter.ViewHolderItem holder, int position, CollectionReqDetailsDataModel model) {
        try {
            holder.etPieceQty.clearFocus();
            if (holder.etPieceQty.getText().length() > 0) {
                int val = Integer.parseInt(holder.etPieceQty.getText().toString());
                if (val > 0) {
                    holder.pcMinusIV.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    val = val - 1;
                    int maxDigits = 100;
                    try {
                        String maxDigitStr = StartEndDayProcessSharedPref.getOrderRequestQtyMaxDigit();
                        if (maxDigitStr != null && !maxDigitStr.isEmpty()) maxDigits = Integer.parseInt(maxDigitStr);
                    } catch (Exception e) {}

                    if (String.valueOf(val).length() > maxDigits) val = val + 1; // revert

                    if (val == 0) {
                        holder.etPieceQty.setText("");
                    } else {
                        holder.etPieceQty.setText(String.valueOf(val));
                    }
                    isEditing = false;
                    item_list.get(position).setPieceQty(String.valueOf(val));
                    // calculation
                    double total =
                            (safeDouble(model.getCaseQty()) * safeDouble(model.getCasePrice())) +
                                    (safeDouble(model.getPieceQty()) * safeDouble(model.getPiecePrice()));

//                Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                    model.setLineTotal(String.valueOf(total));
                    holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                    int orderedQty = 0;
                    try {
                        orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                    } catch (Exception ex) {
                    }
                    model.setOdd_TotalQty(String.valueOf(orderedQty));
                    notifyItemChanged(position);
                    // listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                    listener.PlusPressed(position);
                }
            } else {
                holder.etPieceQty.setText("");
                isEditing = false;
                item_list.get(position).setPieceQty("0");
                // calculation
                double total =
                        (safeDouble(model.getCaseQty()) * safeDouble(model.getCasePrice())) +
                                (safeDouble(model.getPieceQty()) * safeDouble(model.getPiecePrice()));

//            Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                    (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                model.setLineTotal(String.valueOf(total));
                holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                int orderedQty = 0;
                try {
                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                } catch (Exception ex) {
                }
                model.setOdd_TotalQty(String.valueOf(orderedQty));
                notifyItemChanged(position);
                //  listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                listener.PlusPressed(position);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(cContext.getResources().getString(R.string.alert), "fullMessage6", cContext.getResources().getString(R.string.ok), "", "","");
        }
    }
    private void updateVisibility(CollectionDetailAdapter.ViewHolderItem holder, CollectionReqDetailsDataModel model) {
        holder.csPlusIv.setVisibility(View.INVISIBLE);
        holder.csMinusIv.setVisibility(View.INVISIBLE);
        holder.pcPlusIv.setVisibility(View.INVISIBLE);
        holder.pcMinusIV.setVisibility(View.INVISIBLE);
        //holder.tvCaseQty.setVisibility(View.VISIBLE);
        // holder.tvCaseQty.setText(model.getCaseQty());
        holder.etCaseQty.setVisibility(View.INVISIBLE);
        // holder.tvPieceQty.setVisibility(View.VISIBLE);
        //holder.tvPieceQty.setText(model.getPieceQty());
        holder.etPieceQty.setVisibility(View.INVISIBLE);
    }
    private void updateLowerUomSpinner(CollectionDetailAdapter.ViewHolderItem holder, CollectionReqDetailsDataModel model) {
        holder.spLowerUomList.clear();
        holder.spLowerUomList.addAll(getLowerUomList(model.getUomList(), model.getHigherUpc()));
        if (holder.spLowerUomList.size() == 0) {
            model.setPiecePrice("0.00");
//            holder.piecePrice.setText(model.getPiecePrice());
            holder.piecePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPiecePrice())));
            model.setPieceQty("0");
            holder.etPieceQty.setText(model.getPieceQty());
            model.setLowerUpc("0");
            model.setSelectedLowerUom("0");
            holder.spLowerUomAdapter = new SpinnerAdapterUOM(cContext, holder.spLowerUomList);
            holder.spLowerUom.setAdapter(holder.spLowerUomAdapter);
            disableView(holder.llLowerUomView);
        } else {
            enableView(holder.llLowerUomView);
            int posLower = -1;
            for (int i = 0; i < holder.spLowerUomList.size(); i++) {
                if (holder.spLowerUomList.get(i).getUomID().equals(model.getSelectedLowerUom())) {
                    posLower = i;
                }
            }
            holder.spLowerUomAdapter = new SpinnerAdapterUOM(cContext, holder.spLowerUomList);
            holder.spLowerUom.setAdapter(holder.spLowerUomAdapter);
            if (posLower != -1) {
                holder.spLowerUom.setSelection(posLower);
                model.setPiecePrice(holder.spLowerUomList.get(posLower).getPrice());
//                holder.piecePrice.setText(holder.spLowerUomList.get(posLower).getPrice());
                holder.piecePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(holder.spLowerUomList.get(posLower).getPrice())));

                model.setLowerUpc(holder.spLowerUomList.get(posLower).getUpc());
                model.setSelectedLowerUom(holder.spLowerUomList.get(posLower).getUomID());
            } else {
                model.setPiecePrice(holder.spLowerUomList.get(0).getPrice());
//                holder.piecePrice.setText(holder.spLowerUomList.get(0).getPrice());
                holder.piecePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(holder.spLowerUomList.get(0).getPrice())));
                model.setLowerUpc(holder.spLowerUomList.get(0).getUpc());
                model.setSelectedLowerUom(holder.spLowerUomList.get(0).getUomID());
            }
            holder.etPieceQty.setText(model.getPieceQty());

            holder.tvdraftlqty.setText(model.getPieceQty());
        }
    }
    private void updateHigherUomSpinner(CollectionDetailAdapter.ViewHolderItem holder, CollectionReqDetailsDataModel model) {
        holder.spHigherUomList.clear();
        holder.spHigherUomList.addAll(model.getUomList());
        int posHigher = -1;
        for (int i = 0; i < holder.spHigherUomList.size(); i++) {
            if (holder.spHigherUomList.get(i).getUomID().equals(model.getSelectedHigherUom())) {
                posHigher = i;
            }
        }
        holder.spHigherUomAdapter = new SpinnerAdapterUOM(cContext, holder.spHigherUomList);
        holder.spHigherUom.setAdapter(holder.spHigherUomAdapter);
        if (posHigher != -1) {
            holder.spHigherUom.setSelection(posHigher);
            model.setCasePrice(holder.spHigherUomList.get(posHigher).getPrice());
//            holder.casePrice.setText(model.getCasePrice());
            holder.casePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(holder.spHigherUomList.get(posHigher).getPrice())));

            model.setHigherUpc(holder.spHigherUomList.get(posHigher).getUpc());
            model.setSelectedHigherUom(holder.spHigherUomList.get(posHigher).getUomID());
        } else {
            model.setCasePrice(holder.spHigherUomList.get(0).getPrice());
//  A          holder.casePrice.setText(model.getCasePrice());
            holder.casePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(holder.spHigherUomList.get(0).getPrice())));

            model.setHigherUpc(holder.spHigherUomList.get(0).getUpc());
            model.setSelectedHigherUom(holder.spHigherUomList.get(0).getUomID());
        }
    }
    private void disableApprovedViews(CollectionDetailAdapter.ViewHolderItem holder, CollectionReqDetailsDataModel model) {
        holder.spHigherUom.setEnabled(false);
        holder.spLowerUom.setEnabled(false);
        holder.etCaseQty.setEnabled(false);
        holder.etPieceQty.setEnabled(false);
        holder.pcMinusIV.setEnabled(false);
        holder.pcMinusIV.setAlpha(0.5f);
        holder.pcPlusIv.setEnabled(false);
        holder.pcPlusIv.setAlpha(0.5f);
        holder.csMinusIv.setEnabled(false);
        holder.csMinusIv.setAlpha(0.5f);
        holder.csPlusIv.setEnabled(false);
        holder.csPlusIv.setAlpha(0.5f);
    }
    private void enableApprovedViews(CollectionDetailAdapter.ViewHolderItem holder, CollectionReqDetailsDataModel model) {
        holder.spHigherUom.setEnabled(true);
        holder.spLowerUom.setEnabled(true);
        holder.etCaseQty.setEnabled(true);
        holder.etPieceQty.setEnabled(true);
        holder.pcMinusIV.setEnabled(true);
        holder.pcMinusIV.setAlpha(1.0f);
        holder.pcPlusIv.setEnabled(true);
        holder.pcPlusIv.setAlpha(1.0f);
        holder.csMinusIv.setEnabled(true);
        holder.csMinusIv.setAlpha(1.0f);
        holder.csPlusIv.setEnabled(true);
        holder.csPlusIv.setAlpha(1.0f);
    }
    private void updatePriceChangeStatus(CollectionDetailAdapter.ViewHolderItem holder, CollectionReqDetailsDataModel model) {
        Log.d("ItemCodeLog:",model.getPrdCode());
        if(PriceChangeTempOrderTableAdapter.IsUomExist(model.getCld_itm_id(),model.getSelectedHigherUom())>0){
            holder.casePrice.setTextColor(cContext.getResources().getColor(R.color.red_three));
        }
        else {
            holder.casePrice.setTextColor(cContext.getResources().getColor(R.color.grey_three));
        }
        if(PriceChangeTempOrderTableAdapter.IsUomExist(model.getCld_itm_id(),model.getSelectedLowerUom())>0){
            holder.piecePrice.setTextColor(cContext.getResources().getColor(R.color.red_three));
        }
        else {
            holder.piecePrice.setTextColor(cContext.getResources().getColor(R.color.grey_three));
        }
        if(model.getPriceChangeStatus() == null || !model.getPriceChangeStatus().equals("")) {
            if (model.getPriceChangeStatus().equals("A")) {
                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.price_change_approved));
                holder.tvApprovalStatus.setTextColor(Color.parseColor("#58A753"));

            }
            else if(model.getPriceChangeStatus().equals("R")) {
                holder.tvApprovalStatus.setVisibility(View.VISIBLE);
                holder.tvApprovalStatus.setText(cContext.getResources().getString(R.string.price_change_rejected));
                holder.tvApprovalStatus.setTextColor(Color.parseColor("#C55757"));
            }
            else {
                holder.tvApprovalStatus.setVisibility(View.GONE);
            }
        }
        else {
            holder.tvApprovalStatus.setVisibility(View.GONE);
        }
        if (model.getIs_mus_sell_item().equals("Y")) {
            holder.tvMustSellStatus.setVisibility(View.VISIBLE);
        } else {
            holder.tvMustSellStatus.setVisibility(View.GONE);
        }
        if (model.getIs_promotion().equals("0") || model.getWeighingItem().equals("Y")) {
            holder.tvPromoStatus.setVisibility(View.GONE);
        } else {
            holder.tvPromoStatus.setVisibility(View.VISIBLE);
        }

    }
    private void totalCalculation(CollectionDetailAdapter.ViewHolderItem holder, CollectionReqDetailsDataModel model,int position) {
//        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
        double total =
                (safeDouble(model.getCaseQty()) * safeDouble(model.getCasePrice())) +
                        (safeDouble(model.getPieceQty()) * safeDouble(model.getPiecePrice()));

        model.setLineTotal(String.valueOf(total));
        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
        int orderedQty = 0;
        try {
            orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(cContext.getResources().getString(R.string.alert), "fullMessage8", cContext.getResources().getString(R.string.ok), "", "","");
        }
        model.setOdd_TotalQty(String.valueOf(orderedQty));
        listener.PlusPressed(position);
    }
    private void totalCalculationDb(CollectionDetailAdapter.ViewHolderItem holder, CollectionReqDetailsDataModel model,int position) {
//        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
        double total =
                (safeDouble(model.getCaseQty()) * safeDouble(model.getCasePrice())) +
                        (safeDouble(model.getPieceQty()) * safeDouble(model.getPiecePrice()));

        model.setLineTotal(String.valueOf(total));
        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
        double orderedQty = 0.0;
        try {
            orderedQty = ((safeDouble(model.getHigherUpc()) * safeDouble(model.getCaseQty())) + (safeDouble(model.getLowerUpc()) * safeDouble(model.getPieceQty())));
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
//            showAlertDialog(cContext.getResources().getString(R.string.alert), "fullMessage8", cContext.getResources().getString(R.string.ok), "", "","");
        }
        model.setOdd_TotalQty(String.valueOf(orderedQty));
        listener.PlusPressed(position);
    }
//    private void totalCalculationDb(CollectionDetailAdapter.ViewHolderItem holder, CollectionReqDetailsDataModel model,int position) {
////        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
////                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
//        double total =
//                (safeDouble(model.getCaseQty()) * safeDouble(model.getCasePrice())) +
//                        (safeDouble(model.getPieceQty()) * safeDouble(model.getPiecePrice()));
//
//        model.setLineTotal(String.valueOf(total));
//        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", total));
//        double orderedQty = 0;
//        try {
//            orderedQty = ((Double.parseDouble(model.getHigherUpc()) * Double.parseDouble(model.getCaseQty())) + (Double.parseDouble(model.getLowerUpc()) * Double.parseDouble(model.getPieceQty())));
//        } catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: 7" + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "","");
////            showAlertDialog(cContext.getResources().getString(R.string.alert), "fullMessage10", cContext.getResources().getString(R.string.ok), "", "","");
//        }
//        model.setOdd_TotalQty(String.valueOf(orderedQty));
//        listener.PlusPressed(position);
//    }


    private void disableView(ViewGroup layout) {
        layout.setAlpha(0.7f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(false);
            child.setClickable(false);
            if (child instanceof ViewGroup)
                disableView((ViewGroup) child);
        }
    }

    private void enableView(ViewGroup layout) {
        layout.setAlpha(1f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(true);
            child.setClickable(true);
            if (child instanceof ViewGroup)
                enableView((ViewGroup) child);
        }
    }
    private double safeDouble(String s) {
        if (s == null) return 0.0;        // fixes NullPointerException
        s = s.trim();
        if (s.isEmpty() || s.equals(".")) return 0.0;  // fixes NumberFormatException
        try {
            return Double.parseDouble(s);
        } catch (Exception e) {
            return 0.0;
        }
    }
}