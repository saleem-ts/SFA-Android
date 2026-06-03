package com.product.sfa.merchandisingothers.customerfoc;

import android.content.Context;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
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


import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailAdapter;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailsListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Locale;

public class FOCRequestAddAdapter extends RecyclerView.Adapter<FOCRequestAddAdapter.ViewHolderItem>  implements  CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<CustomerFocDatamodel> cusfoc_list;
    FocListener listener;
    boolean higher = false, lower = false;
    Boolean isEditing = false;
    Animation fadeInAnimation;
    LanguageManager languageManager;


    public FOCRequestAddAdapter(Context cContext, ArrayList<CustomerFocDatamodel> cusfoc_list) {
        this.cContext = cContext;
        this.cusfoc_list = cusfoc_list;
        this.listener = (FocListener) cContext;
        languageManager = new LanguageManager(cContext);
        fadeInAnimation=AnimationUtils.loadAnimation(cContext,R.anim.dim_and_restore);
    }

    @Override
    public FOCRequestAddAdapter.ViewHolderItem onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.customerfocadditem_adapter, parent, false);
        return new FOCRequestAddAdapter.ViewHolderItem(view, new FOCRequestAddAdapter.CustomTextWatcher(), cContext);

    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull FOCRequestAddAdapter.ViewHolderItem holder, int position) {
       try{
        CustomerFocDatamodel model = cusfoc_list.get(position);
            holder.itemName.setText(model.getItm_name());

        holder.itemCode.setText(model.getPrdCode());

        holder.etCaseQty.setText("");
        holder.etPieceQty.setText("");
        if (Integer.parseInt(model.getCaseQty()) > 0 || Integer.parseInt(model.getPieceQty()) > 0) {
            holder.etCaseQty.setText(model.getCaseQty());
            holder.etPieceQty.setText(model.getPieceQty());
            if (model.getCaseQty().equals("0")) {
                holder.etCaseQty.setText("");
            }
            if (model.getPieceQty().equals("0")) {
                holder.etPieceQty.setText("");
            }
        }
        holder.tvHigherUom.setText(model.gethUomName());
        holder.tvLowerUom.setText(model.getlUomName());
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

        if(model.gethUomName().equals(model.getlUomName())) {
            disableView(holder.llLowerUomView);
        }
        else
        {
            enableView(holder.llLowerUomView);
        }

        holder.casePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getCasePrice())));
        holder.piecePrice.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.getPiecePrice())));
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
       }
       catch (Exception ex) {
           // showAlertDialog(getResources().getString(R.string.alert), ex.getLocalizedMessage(), getResources().getString(R.string.ok), "", "");
       }
    }

    @Override
    public int getItemCount() {
        return cusfoc_list.size();
    }
    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvPromoStatus,itemName, casePrice, piecePrice, tvUpc, tvLineTotal, tvvatperc,tvVat,tvdrafthqty,tvdraftlqty,tvHigherUom,tvLowerUom;
        EditText etCaseQty, etPieceQty;
        ImageView csPlusIv, csMinusIv, pcPlusIv, pcMinusIV;
        ImageView plusIv, minusIv;
        Spinner spHigherUom, spLowerUom;
        TextView itemCode,tvMustSellStatus,tvApprovalStatus;
        LinearLayout llLowerUomView;
        RelativeLayout rlItemDetail,rlItemDetailpromotion;

        SpinnerAdapterUOM spHigherUomAdapter;
        SpinnerAdapterUOM spLowerUomAdapter;
        private ArrayList<SpinnerDataModelUOM> spHigherUomList = new ArrayList<>();
        private ArrayList<SpinnerDataModelUOM> spLowerUomList = new ArrayList<>();
        public FOCRequestAddAdapter.CustomTextWatcher textWatcher;
        public ViewHolderItem(@NonNull View itemView, FOCRequestAddAdapter.CustomTextWatcher watcher, Context context) {
            super(itemView);
            itemName = itemView.findViewById(R.id.tv_item_name_collection_detail_adapter);
            itemName = itemView.findViewById(R.id.tv_item_name_collection_detail_adapter);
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

            spHigherUom.setFocusableInTouchMode(true);
            spLowerUom.setFocusableInTouchMode(true);
            this.textWatcher=watcher;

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
                        cusfoc_list.get(getAbsoluteAdapterPosition()).setSelectedHigherUom(spHigherUomList.get(spPosition).getUomID());
                        cusfoc_list.get(getAbsoluteAdapterPosition()).setCaseQty("0");
                        cusfoc_list.get(getAbsoluteAdapterPosition()).setSelectedLowerUom("0");
                        cusfoc_list.get(getAbsoluteAdapterPosition()).setPieceQty("0");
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
                        cusfoc_list.get(getAbsoluteAdapterPosition()).setSelectedLowerUom(spLowerUomList.get(spPosition).getUomID());
                        cusfoc_list.get(getAbsoluteAdapterPosition()).setPieceQty("0");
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
    public void updateList(ArrayList<CustomerFocDatamodel> list) {
        cusfoc_list = list;
        notifyDataSetChanged();

    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private int listPosition;

        private String tvFlag;
        long last_text_edit_time = 0;
        long delay = 1000;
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
            if (isEditing) {
                strText = s.toString().trim();
                if (tvFlag.equals("case")) {
                    cusfoc_list.get(position).setCaseQty(strText);
                    if (cusfoc_list.get(position).getCaseQty().equals("")) {
                        cusfoc_list.get(position).setCaseQty("0");
                        listener.PlusPressed(position);
                    } else {
                        Double total = (Double.parseDouble(cusfoc_list.get(position).getCaseQty()) * Double.parseDouble(cusfoc_list.get(position).getCasePrice())) +
                                (Double.parseDouble(cusfoc_list.get(position).getPieceQty()) * Double.parseDouble(cusfoc_list.get(position).getPiecePrice()));
//                        cusfoc_list.get(position).setLineTotal(String.valueOf(total));
                        tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        int orderedQty=0;
                        try {
                            orderedQty = ((Integer.parseInt(cusfoc_list.get(position).getHigherUpc()) * Integer.parseInt(cusfoc_list.get(position).getCaseQty()))
                                    + (Integer.parseInt(cusfoc_list.get(position).getLowerUpc()) + Integer.parseInt(cusfoc_list.get(position).getPieceQty())));
                        }
                        catch (Exception ex)
                        {

                        }
                        cusfoc_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));

                        listener.PlusPressed(position);
                    }

                } else {
                    cusfoc_list.get(position).setPieceQty(strText);
                    if (cusfoc_list.get(position).getPieceQty().equals("")) {
                        cusfoc_list.get(position).setPieceQty("0");
                        listener.PlusPressed(position);
                    }
                    else {
                        Double total = (Double.parseDouble(cusfoc_list.get(position).getCaseQty()) * Double.parseDouble(cusfoc_list.get(position).getCasePrice())) +
                                (Double.parseDouble(cusfoc_list.get(position).getPieceQty()) * Double.parseDouble(cusfoc_list.get(position).getPiecePrice()));
//                        cusfoc_list.get(position).setLineTotal(String.valueOf(total));
                        tvTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        int orderedQty=0;
                        try {
                            orderedQty = ((Integer.parseInt(cusfoc_list.get(position).getHigherUpc()) * Integer.parseInt(cusfoc_list.get(position).getCaseQty()))
                                    + (Integer.parseInt(cusfoc_list.get(position).getLowerUpc()) + Integer.parseInt(cusfoc_list.get(position).getPieceQty())));
                        }
                        catch (Exception ex)
                        {

                        }
                        cusfoc_list.get(position).setOdd_TotalQty(String.valueOf(orderedQty));

                        listener.PlusPressed(position);
                    }

                }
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
    private void handleCsPlusIVClick(FOCRequestAddAdapter.ViewHolderItem holder, int position, CustomerFocDatamodel model) {
        holder.csPlusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
        holder.etCaseQty.clearFocus();

            if (holder.etCaseQty.getText().length() > 0) {
                int val = Integer.parseInt(holder.etCaseQty.getText().toString());
                val = val + 1;
                holder.etCaseQty.setText(String.valueOf(val));
            } else {

                holder.etCaseQty.setText(String.valueOf(1));
            }
            isEditing = false;
            String s = holder.etCaseQty.getText().toString();
            cusfoc_list.get(position).setCaseQty(holder.etCaseQty.getText().toString());
            // calculation

            Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                    (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
            int orderedQty = 0;
            try {
                orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
            } catch (Exception ex) {
            }
            model.setOdd_TotalQty(String.valueOf(orderedQty));
            notifyItemChanged(position);
            listener.PlusPressed(position);

    }
    private void handlePcPlusIVClick(FOCRequestAddAdapter.ViewHolderItem holder, int position, CustomerFocDatamodel model) {
        holder.pcPlusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
        holder.etPieceQty.clearFocus();

            if (holder.etPieceQty.getText().length() > 0) {
                int val = Integer.parseInt(holder.etPieceQty.getText().toString());
//                            if (val < (Integer.parseInt(model.getUpc()) - 1)) {
                val = val + 1;
                holder.etPieceQty.setText(String.valueOf(val));
                //  }
            } else {

                holder.etPieceQty.setText(String.valueOf(1));
            }
            isEditing = false;
            cusfoc_list.get(position).setPieceQty(holder.etPieceQty.getText().toString());
            // calculation

            Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                    (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
            holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
            int orderedQty = 0;
            try {
                orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
            } catch (Exception ex) {
            }
            model.setOdd_TotalQty(String.valueOf(orderedQty));
            notifyItemChanged(position);
            listener.PlusPressed(position);

    }
    private void handleCsMinusIvClick(FOCRequestAddAdapter.ViewHolderItem holder, int position, CustomerFocDatamodel model) {
        holder.etCaseQty.clearFocus();
        if (holder.etCaseQty.getText().length() > 0) {

            int val = Integer.parseInt(holder.etCaseQty.getText().toString());
            if (val > 0) {
                holder.csMinusIv.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                val = val - 1;
                if (val == 0) {
                    holder.etCaseQty.setText("");
                } else {
                    holder.etCaseQty.setText(String.valueOf(val));
                }
                isEditing = false;
                cusfoc_list.get(position).setCaseQty(String.valueOf(val));
                // calculation

                Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                holder.tvLineTotal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                int orderedQty = 0;
                try {
                    orderedQty = ((Integer.parseInt(model.getHigherUpc()) * Integer.parseInt(model.getCaseQty())) + (Integer.parseInt(model.getLowerUpc()) * Integer.parseInt(model.getPieceQty())));
                } catch (Exception ex) {
                }
                model.setOdd_TotalQty(String.valueOf(orderedQty));
                notifyItemChanged(position);
//                        listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                listener.PlusPressed(position);
            }
        } else {
            holder.etCaseQty.setText("");
            isEditing = false;
            cusfoc_list.get(position).setCaseQty("0");
            // calculation

            Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                    (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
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
    private void handlePcMinusIvClick(FOCRequestAddAdapter.ViewHolderItem holder, int position, CustomerFocDatamodel model) {
        holder.etPieceQty.clearFocus();
        if (holder.etPieceQty.getText().length() > 0) {
            int val = Integer.parseInt(holder.etPieceQty.getText().toString());
            if (val > 0) {
                holder.pcMinusIV.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                val = val - 1;
                if (val == 0) {
                    holder.etPieceQty.setText("");
                } else {
                    holder.etPieceQty.setText(String.valueOf(val));
                }
                isEditing = false;
                cusfoc_list.get(position).setPieceQty(String.valueOf(val));
                // calculation

                Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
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
            cusfoc_list.get(position).setPieceQty("0");
            // calculation

            Double total = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                    (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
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
