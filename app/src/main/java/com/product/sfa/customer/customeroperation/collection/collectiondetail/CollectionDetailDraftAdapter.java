package com.product.sfa.customer.customeroperation.collection.collectiondetail;

import android.content.Context;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.ImagePopUp;
import com.product.sfa.customer.customeroperation.collection.PromotionListAssignment;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempOrderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.RouteItemsSelUOMDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class CollectionDetailDraftAdapter extends RecyclerView.Adapter<CollectionDetailDraftAdapter.ViewHolderItem> {

    private Context cContext;
    private ArrayList<CollectionReqDetailsDataModel> item_list;
    String isPage;
    CollectionDetailDraftListner listener;
    Boolean isEditing = false;
    LanguageManager languageManager;
    boolean higher = false, lower = false;
    ImagePopUp ivListener;
    PromotionListAssignment promoassignmentListener;

    public CollectionDetailDraftAdapter(Context cContext, ArrayList<CollectionReqDetailsDataModel> item_list, String isPage) {
        this.cContext = cContext;
        this.item_list = item_list;
        this.isPage = isPage;
        this.listener = (CollectionDetailDraftListner) cContext;
        this.ivListener = (ImagePopUp) cContext;
        // this.promoassignmentListener = (PromotionListAssignment) cContext;
        languageManager = new LanguageManager(cContext);
        PriceChangeTempOrderTableAdapter.init(cContext);
        ItemsUOMTableAdapter.init(cContext);


    }

    public CollectionDetailDraftAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        ItemsUOMTableAdapter.init(cContext);
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.collection_detail_draft_adapter, parent, false);
        return new CollectionDetailDraftAdapter.ViewHolderItem(view, new CollectionDetailDraftAdapter.CustomTextWatcher(), cContext);
    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }


    public void onBindViewHolder(@NonNull CollectionDetailDraftAdapter.ViewHolderItem holder, int position) {
        try {

            CollectionReqDetailsDataModel model = item_list.get(position);
            if (languageManager.getLang().equals("en")) {
                holder.itemName.setText(model.getItm_name());
            } else if (languageManager.getLang().equals("ar")) {
                holder.itemName.setText(model.getPrd_nameArabic());
            }

            holder.itemCode.setText(model.getPrdCode());

            holder.etCaseQty.setText("");
            holder.etPieceQty.setText("");
            holder.tvType.setText(model.getOdd_TransType());
            if (Double.parseDouble(model.getCaseQty()) > 0 || Double.parseDouble(model.getPieceQty()) > 0) {
                holder.etCaseQty.setText(model.getCaseQty());
                holder.etCaseQty.setText(model.getPieceQty());
                if (model.getCaseQty().equals("0")) {
                    holder.etCaseQty.setText("");
                }
                if (model.getPieceQty().equals("0")) {
                    holder.etPieceQty.setText("");
                }
            }

            holder.spHigherUomList.clear();
            holder.spHigherUomList.addAll(model.getUomList());

            Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                    (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
            model.setLineTotal(String.valueOf(total));
            holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
            holder.tvDisct.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));

            holder.tvFinal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));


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
                holder.casePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCasePrice())));

                model.setHigherUpc(holder.spHigherUomList.get(posHigher).getUpc());
                model.setSelectedHigherUom(holder.spHigherUomList.get(posHigher).getUomID());
            } else {
                //     model.setCasePrice(holder.spHigherUomList.get(0).getPrice());
//  A          holder.casePrice.setText(model.getCasePrice());
                holder.caseUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getSelectedHigherUom()));
                holder.casePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCasePrice())));
                //  holder.piecePrice.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(model.getPiecePrice())));

                //   model.setHigherUpc(holder.spHigherUomList.get(0).getUpc());
//            model.setSelectedHigherUom(holder.spHigherUomList.get(0).getUomID());
            }
            holder.etCaseQty.setText(model.getCaseQty());


            holder.spLowerUomList.clear();
            holder.spLowerUomList.addAll(getLowerUomList(model.getUomList(), model.getHigherUpc()));

            //enableView(holder.llLowerUomView);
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
                //         model.setPiecePrice(holder.spLowerUomList.get(0).getPrice());
//                holder.piecePrice.setText(holder.spLowerUomList.get(0).getPrice());
                holder.pieceUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getSelectedLowerUom()));
                holder.piecePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPiecePrice())));
                //       model.setLowerUpc(holder.spLowerUomList.get(0).getUpc());
                //     model.setSelectedLowerUom(holder.spLowerUomList.get(0).getUomID());
            }
            holder.etPieceQty.setText(model.getPieceQty());


            if (isPage.equals("newCollection")) {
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


            // calculation

//        Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
//        model.setLineTotal(String.valueOf(total));
//        holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total));
            int orderedQty = 0;
            try {
                orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
            } catch (Exception ex) {
            }
            model.setOdd_TotalQty(String.valueOf(orderedQty));
            listener.PlusPressed(position);

//        holder.rlItemDetail.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                //ivListener.callPopup(position);
//                ivListener.callPopup(position);
//
//            }
//        });
            holder.rlItemDetailpromotion.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    // promoassignmentListener.callPopupPromotion(position);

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
    public int getItemCount() {
        return item_list.size();
    }
    private void showAlertDialog (String title, String description, String postiveBtn, String negtiveBtn, String tag){

        new CustomAlertDialogOld.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialogOld.OnAlertButtonClickListeners) cContext)
                .isCancelable(false)
                .show();
    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView itemName, casePrice, piecePrice, caseUom, pieceUom, tvUpc, tvLineTotal, tvVat,tvType,tvDisct,tvFinal;
        //TextView tvCaseQty,tvPieceQty;
        TextView etRecQty, etCaseQty, etPieceQty;
        ImageView csPlusIv, csMinusIv, pcPlusIv, pcMinusIV;
        ImageView plusIv, minusIv;
        Spinner spHigherUom, spLowerUom;
        TextView itemCode;
        LinearLayout llLowerUomView;
        RelativeLayout rlItemDetail,rlItemDetailpromotion;


        SpinnerAdapterUOM spHigherUomAdapter;
        SpinnerAdapterUOM spLowerUomAdapter;

        TextView tvAedValue;
        private ArrayList<SpinnerDataModelUOM> spHigherUomList = new ArrayList<>();
        private ArrayList<SpinnerDataModelUOM> spLowerUomList = new ArrayList<>();

        public CollectionDetailDraftAdapter.CustomTextWatcher textWatcher;

        boolean lowerUomFlag4FirstTime1 = true;
        boolean lowerUomFlag4FirstTime2 = false;
        boolean higherUomFirstTimeFlag = true;
        boolean lowerUomFirstTimeFlag = true;


        public ViewHolderItem(@NonNull View itemView, CollectionDetailDraftAdapter.CustomTextWatcher watcher, Context context) {
            super(itemView);

            itemName = itemView.findViewById(R.id.tv_item_name_collection_detail_adapter);
             tvType = itemView.findViewById(R.id.tv_type_val_collection_detail_adapter);
             tvDisct = itemView.findViewById(R.id.tv_discount_val_collection_detail_adapter);
             tvFinal = itemView.findViewById(R.id.final_amt_val);
            itemName = itemView.findViewById(R.id.tv_item_name_collection_detail_adapter);
            llLowerUomView = itemView.findViewById(R.id.ll_pc);
            casePrice = itemView.findViewById(R.id.tv_cs_price_collection_detail_adapter);
            piecePrice = itemView.findViewById(R.id.tv_pc_price_collection_detail_adapter);
            caseUom = itemView.findViewById(R.id.tv_cs_uom_collection_detail_adapter);
            pieceUom = itemView.findViewById(R.id.tv_pc_uom_collection_detail_adapter);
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

    public int getSelectedLowerUomPosition(ArrayList<SpinnerDataModel> list, String selectedUomID) {

        for (int i = 0; i < list.size(); i++) {

            if (Integer.parseInt(list.get(i).getId()) == Integer.parseInt(selectedUomID))
                return i;
        }

        return -1;
    }

    public RouteItemsSelUOMDataModel getLowerUomDetailList(ArrayList<RouteItemsSelUOMDataModel> uomList, String lowerUomId) {

        for (int i = 0; i < uomList.size(); i++) {
            if (uomList.get(i).getUomID().equals(lowerUomId)) {
                return uomList.get(i);
            }
        }

        return null;
    }


    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private int listPosition;
        long delay = 1000;
        private String tvFlag;
        long last_text_edit_time = 0;
        String strText = "";
        Handler handler = new Handler();
        private TextView tvTotal;
        private EditText etPieceQty;


        public void updatePosition(int position, String tvFlag, int listPosition, TextView tvTotal, EditText etPieceQty) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.tvTotal = tvTotal;
            this.etPieceQty = etPieceQty;

        }

        @Override
        public void afterTextChanged(Editable s) {
            try {
                if (isEditing) {
                    strText = s.toString().trim();
                    if (tvFlag.equals("case")) {
                        item_list.get(position).setCaseQty(strText);
                        if (item_list.get(position).getCaseQty().equals("")) {
                            item_list.get(position).setCaseQty("0");
                            listener.PlusPressed(position);
                        } else {
                            listener.PlusPressed(position);
                        }

                    } else {
                        item_list.get(position).setPieceQty(strText);
                        if (item_list.get(position).getPieceQty().equals("")) {
                            item_list.get(position).setPieceQty("0");
                            listener.PlusPressed(position);
                        }
//                    else if (Integer.parseInt(item_list.get(position).getPieceQty()) >= Integer.parseInt(item_list.get(position).getLowerUpc())) {
//                        int newVal = Integer.parseInt(item_list.get(position).getLowerUpc()) - 1;
//                        item_list.get(position).setPieceQty(String.valueOf(newVal));
//                        etPieceQty.setText(String.valueOf(newVal));
//                        etPieceQty.setSelection(etPieceQty.getText().length());
//                        listener.PlusPressed(position);
//                    }
                        else {
                            listener.PlusPressed(position);
                        }

                    }
                }
//
                Double total = (Double.parseDouble(item_list.get(position).getCaseQty()) * Double.parseDouble(item_list.get(position).getCasePrice())) +
                        (Double.parseDouble(item_list.get(position).getPieceQty()) * Double.parseDouble(item_list.get(position).getPiecePrice()));
                item_list.get(position).setLineTotal(String.valueOf(total));
                tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                int orderedQty = 0;
                try {
                    orderedQty = ((Integer.parseInt(item_list.get(position).getHigherUpc()) * Integer.parseInt(item_list.get(position).getCaseQty()))
                            + (Integer.parseInt(item_list.get(position).getLowerUpc()) + Integer.parseInt(item_list.get(position).getPieceQty())));
                } catch (Exception ex) {

                }
                item_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
            }
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            Log.d("piece", etPieceQty.toString());
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
//            handler.removeCallbacks(input_finish_checker);
//            handler.removeCallbacks(null);
            Log.d("piece", etPieceQty.toString());
        }

        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                    isEditing = false;
                }
            }
        };

    }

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
}