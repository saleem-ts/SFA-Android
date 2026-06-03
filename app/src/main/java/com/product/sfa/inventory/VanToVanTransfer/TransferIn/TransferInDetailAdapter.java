package com.product.sfa.inventory.VanToVanTransfer.TransferIn;

import android.content.Context;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TRINBatch.BatchListner;
import com.product.sfa.inventory.VanToVanTransfer.VanToVanListener;
import com.product.sfa.inventory.loadtransfer.DecimalDigitsInputFilter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.sqlite.adapter.TransferInDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class TransferInDetailAdapter extends RecyclerView.Adapter<TransferInDetailAdapter.ViewHolderCustomer> {

    private Context cContext;
    VanToVanListener listener;
    Boolean isEditing = false;
    String Status,TransferCode;
    private ArrayList<VanTransferDataModel> TrInDetailLIst;
    BatchListner onClicklistener;
    TransferInListener muomClick;

    public TransferInDetailAdapter(Context cContext, ArrayList<VanTransferDataModel> TrInDetailLIst,String Status, String TransferCode){
        // public TransferInDetailAdapter(Context cContext, ArrayList<VanTransferDataModel> TrInDetailLIst){
        this.cContext=cContext;
        this.TrInDetailLIst=TrInDetailLIst;
        this.listener = (VanToVanListener) cContext;
        this.Status =Status;
        this.TransferCode =TransferCode;
        TransferInDetailTableAdapter.init(cContext);
        this.onClicklistener = (BatchListner) cContext;
        this.muomClick = (TransferInListener) cContext;
    }

    @Override
    public TransferInDetailAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_transfer_in, parent, false);
        return new TransferInDetailAdapter.ViewHolderCustomer(view, new CustomTextWatcher());

    }

    @Override
    public void onBindViewHolder(@NonNull TransferInDetailAdapter.ViewHolderCustomer holder, int position) {
try{
        final VanTransferDataModel model= TrInDetailLIst.get(position);
        int size= TrInDetailLIst.size();
    if (model.getWeighingItem().equals("Y")){ // Allow decimals
        holder.llLUom.setVisibility(View.GONE);
        holder.etHUom.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        holder.etLUom.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        holder.etHUom.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(true)});
        holder.etLUom.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(true)});
    } else {
        // Only integers
        holder.etHUom.setInputType(InputType.TYPE_CLASS_NUMBER);
        holder.etHUom.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(false)});
     holder.etLUom.setInputType(InputType.TYPE_CLASS_NUMBER);
        holder.etLUom.setFilters(new InputFilter[]{(InputFilter) new DecimalDigitsInputFilter(false)});
    }
        holder.tv_ItemCode.setText(model.getItemID());
        holder.tv_ItemName.setText(model.getItemName());
        holder.tvTrnOutLUomQty.setText(model.getLQty());
        holder.tvTrnOutHUomQty.setText(model.getHQty());
        if (model.getCsQty() != null && model.getCsQty().equals("0"))
        holder.tvHUom.setText("-");
        else
        holder.tvHUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getAdjHUOM()));
        if (model.getPcQty() != null && model.getPcQty().equals("0"))
            holder.tvLUom.setText("-");
        else
        holder.tvLUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getAdjLUOM()));
        holder.tvTrnOutHUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getConfirmHUOM()));
        holder.tvTrnOutLUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getConfirmLUOM()));
        holder.tvTransQty.setText(cContext.getResources().getString(R.string.TransQty)+" - "+model.getHUOMName() + " : " +  model.getHQty() +"   "+model.getLUOMName() + " : " +  model.getLQty() );

        if (RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("Y")  || RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("S")) {
            holder.ivTrnInHPlus.setVisibility(View.INVISIBLE);
            holder.ivTrnInHMinus.setVisibility(View.INVISIBLE);
            holder.ivTrnInLPlus.setVisibility(View.INVISIBLE);
            holder.ivTrnInLMinus.setVisibility(View.INVISIBLE);
        }
        if (RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("Y")  || RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("S")) {
            holder.tvBatch.setVisibility(View.VISIBLE);
        } else {
            holder.tvBatch.setVisibility(View.GONE);
        }
        if (Status.equals("RC")){
            holder.ivTrnInHPlus.setVisibility(View.INVISIBLE);
            holder.ivTrnInHMinus.setVisibility(View.INVISIBLE);
            holder.ivTrnInLPlus.setVisibility(View.INVISIBLE);
            holder.ivTrnInLMinus.setVisibility(View.INVISIBLE);


            int hval =(Integer.parseInt(model.getHQty())-Integer.parseInt(model.getAdjQty()));
            holder.etHUom.setText(model.getAdjQty());
            holder.tvHAdjQty.setText(String.valueOf(hval));
            int lval =(Integer.parseInt(model.getLQty())-Integer.parseInt(model.getLAdjQty()));
            holder.etLUom.setText(model.getLAdjQty());
            holder.tvLAdjQty.setText(String.valueOf(lval));
        }else if (Status.equals("IN")){
            holder.etHUom.setText(model.getCsQty());
            holder.etLUom.setText(model.getPcQty());

            holder.tvHAdjQty.setText(model.getAdjQty());
            holder.tvLAdjQty.setText(model.getLAdjQty());

        }else{
      /*  holder.tvTrnInHUom.setVisibility(View.GONE);m
        holder.tvTrnInLUom.setVisibility(View.GONE);*/

//       holder.etHUom.setText(model.getHQty());
//        holder.etLUom.setText(model.getLQty());
            int hval =(Integer.parseInt(model.getHQty())-Integer.parseInt(model.getAdjQty()));
            holder.etHUom.setText(String.valueOf(hval));
            int lval =(Integer.parseInt(model.getLQty())-Integer.parseInt(model.getLAdjQty()));
            holder.etLUom.setText(String.valueOf(lval));
            holder.tvHAdjQty.setText(model.getAdjQty());
            TrInDetailLIst.get(position).setAdjQty(holder.tvHAdjQty.getText().toString());
//        TransferInDetailTableAdapter.updateCHQTY(TransferCode,model.getItemID(),model.getAdjQty());
            holder.tvLAdjQty.setText(model.getLAdjQty());
            TrInDetailLIst.get(position).setLAdjQty(holder.tvLAdjQty.getText().toString());
//        TransferInDetailTableAdapter.updateCLQTY(TransferCode,model.getItemID(),model.getLAdjQty());


        }
        if (RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("Y")  ) {
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setText(cContext.getResources().getString(R.string.batch));
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));

        }
        else if (RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("S")){
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setText(cContext.getResources().getString(R.string.serial));
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));

        }
        else{
            holder.tvBatch.setVisibility(View.GONE);

        }
        holder.rlItemParentLayout.setOnClickListener(view -> {
//                    if(model.getIsItemAvailable().equals("Y")) {
            if (RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("Y") || RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("S")) {
                onClicklistener.onBatchClick(model.getIndex());
            }
            else{
                if (LoginSharedPref.getRotEnableMultipleUom().equals("Y")){
                 //   muomClick.OpenPopup(position,model.getIndex());
                }
            }
        });

        holder.ivTrnInHPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {
                    if (RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("Y") || RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("S") ) {
                        onClicklistener.onBatchClick(model.getIndex());
                    }
                    else {
                    holder.ivTrnInHPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                    holder.etHUom.clearFocus();
                    if (holder.etHUom.getText().length() > 0) {

                        if (model.getWeighingItem().equals("Y")){
                            double val = Double.parseDouble(holder.etHUom.getText().toString());
                            val = val + 1;
                            if (Double.parseDouble(model.getHQty()) >= val) {

//                                double val = Double.parseDouble(holder.etHUom.getText().toString());
//                                val = val + 1;
                                holder.etHUom.setText(String.valueOf(val));
                                isEditing = false;
                                double adjQty = Double.parseDouble(model.getHQty()) - val;
                                holder.tvHAdjQty.setText((String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", adjQty)));

                                TrInDetailLIst.get(position).setAdjQty(holder.tvHAdjQty.getText().toString());
                                TrInDetailLIst.get(position).setAdjQty((String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", val)));
                                TransferInDetailTableAdapter.updateCHQTY(TransferCode, model.getItemID(), String.valueOf(val));
                                //listener.PlusHPressed(position,model.getIndex(),holder.tvHAdjQty.getText().toString());
                            }

                        }
                        else {
                            int val = Integer.parseInt(holder.etHUom.getText().toString());
                            val = val + 1;
                            if (Integer.parseInt(model.getHQty()) >= val) {

                                holder.etHUom.setText(String.valueOf(val));
                                isEditing = false;
                                int adjQty = Integer.parseInt(model.getHQty()) - val;
                                holder.tvHAdjQty.setText(String.valueOf(adjQty));

                                TrInDetailLIst.get(position).setAdjQty(holder.tvHAdjQty.getText().toString());
                                TrInDetailLIst.get(position).setAdjQty(String.valueOf(val));
                                TransferInDetailTableAdapter.updateCHQTY(TransferCode, model.getItemID(), String.valueOf(val));
                                //listener.PlusHPressed(position,model.getIndex(),holder.tvHAdjQty.getText().toString());
                            }

                        }

                    } else {
                       // holder.etHUom.setText(String.valueOf(0));
                        if (model.getWeighingItem().equals("Y")){
                            double val = 0;
                            val = val + 1;
                            if (Double.parseDouble(model.getHQty()) >= val) {

//                                double val = Double.parseDouble(holder.etHUom.getText().toString());
//                                val = val + 1;
                                holder.etHUom.setText(String.valueOf(val));
                                isEditing = false;
                                double adjQty = Double.parseDouble(model.getHQty()) - val;
                                holder.tvHAdjQty.setText((String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", (adjQty))));

                                TrInDetailLIst.get(position).setAdjQty(holder.tvHAdjQty.getText().toString());
                                TrInDetailLIst.get(position).setAdjQty((String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", val)));
                                TransferInDetailTableAdapter.updateCHQTY(TransferCode, model.getItemID(), String.valueOf(val));
                                //listener.PlusHPressed(position,model.getIndex(),holder.tvHAdjQty.getText().toString());
                            }else{

                            }

                        }
                        else {
                            int val = 0;
                            val = val + 1;
                            if (Integer.parseInt(model.getHQty()) >= val) {

                                holder.etHUom.setText(String.valueOf(val));
                                isEditing = false;
                                int adjQty = Integer.parseInt(model.getHQty()) - val;
                                holder.tvHAdjQty.setText(String.valueOf(adjQty));

                                TrInDetailLIst.get(position).setAdjQty(holder.tvHAdjQty.getText().toString());
                                TrInDetailLIst.get(position).setAdjQty(String.valueOf(val));
                                TransferInDetailTableAdapter.updateCHQTY(TransferCode, model.getItemID(), String.valueOf(val));
                                //listener.PlusHPressed(position,model.getIndex(),holder.tvHAdjQty.getText().toString());
                            }

                        }
                    }

                }
                }
            }
        });

        holder.ivTrnInHMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {

                    if (RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("Y") || RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("S")) {
                        onClicklistener.onBatchClick(model.getIndex());
                    } else {
                        holder.ivTrnInHMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        holder.etHUom.clearFocus();
                        String xval="0";
                        if (holder.etHUom.getText().toString().equals(""))
                            xval="0";
                        else
                            xval=holder.etHUom.getText().toString();

                        if (model.getWeighingItem().equals("Y")){
                            if (Double.parseDouble(xval) != 0) {
                                double val = Double.parseDouble(xval);
                                val = val - 1;
                                holder.etHUom.setText(String.valueOf(val));
                                isEditing = false;
                                double adjQty = Double.parseDouble(model.getHQty()) - val;
                                holder.tvHAdjQty.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", adjQty));
                                TrInDetailLIst.get(position).setAdjQty(holder.tvHAdjQty.getText().toString());
                                TrInDetailLIst.get(position).setAdjQty(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", val));
                                TransferInDetailTableAdapter.updateCHQTY(TransferCode, model.getItemID(), model.getAdjQty());
                            }

                        }
                        else
                        {
                            if (Integer.parseInt(xval) != 0) {
                                int val = Integer.parseInt(xval);
                                val = val - 1;
                                holder.etHUom.setText(String.valueOf(val));
                                isEditing = false;
                                int adjQty = Integer.parseInt(model.getHQty()) - val;
                                holder.tvHAdjQty.setText(String.valueOf(adjQty));
                                TrInDetailLIst.get(position).setAdjQty(holder.tvHAdjQty.getText().toString());
                                TrInDetailLIst.get(position).setAdjQty(String.valueOf(val));
                                TransferInDetailTableAdapter.updateCHQTY(TransferCode, model.getItemID(), model.getAdjQty());
                            }

                        }
                    }
                }
            }
        });

        holder.ivTrnInLPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {

                    if (RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("Y") || RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("S")) {
                        onClicklistener.onBatchClick(model.getIndex());
                    }
                    else {
                        holder.ivTrnInLPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        holder.etLUom.clearFocus();
                        if (holder.etLUom.getText().length() > 0) {
                            if (Integer.parseInt(model.getLQty()) > Integer.parseInt(holder.etLUom.getText().toString())) {

                                int val = Integer.parseInt(holder.etLUom.getText().toString());
                                val = val + 1;
                                holder.etLUom.setText(String.valueOf(val));
                                isEditing = false;
                                int adjQty = Integer.parseInt(model.getLQty()) - val;
                                holder.tvLAdjQty.setText(String.valueOf(adjQty));

                                TrInDetailLIst.get(position).setLAdjQty(holder.tvLAdjQty.getText().toString());
                                TransferInDetailTableAdapter.updateCLQTY(TransferCode, model.getItemID(), model.getLAdjQty());
                                TrInDetailLIst.get(position).setAdjLUOM(String.valueOf(val));
                            }
                        } else {
                            holder.etLUom.setText(String.valueOf(0));
                     /*   holder.tvLAdjQty.setText(model.getLQty());
                        TrInDetailLIst.get(position).setLAdjQty(holder.tvLAdjQty.getText().toString());*/
                        }

                    }
                }
            }
        });

        holder.ivTrnInLMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {

                    if (RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("Y") || RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("S")) {
                        onClicklistener.onBatchClick(model.getIndex());
                    } else {
                        holder.ivTrnInLMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        holder.etLUom.clearFocus();
                        if (Integer.parseInt(holder.etLUom.getText().toString()) != 0) {
                            int val = Integer.parseInt(holder.etLUom.getText().toString());
                            val = val - 1;
                            holder.etLUom.setText(String.valueOf(val));
                            isEditing = false;
                            int adjQty = Integer.parseInt(model.getLQty()) - val;
                            holder.tvLAdjQty.setText(String.valueOf(adjQty));
                            TrInDetailLIst.get(position).setLAdjQty(holder.tvLAdjQty.getText().toString());
                            TransferInDetailTableAdapter.updateCLQTY(TransferCode, model.getItemID(), model.getLAdjQty());
                            TrInDetailLIst.get(position).setAdjLUOM(String.valueOf(val));
                        }
                    }
                }
            }
        });


        holder.etHUom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("Y") || RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("S")) {
                    onClicklistener.onBatchClick(model.getIndex());
                }
                else {   holder.etHUom.getText().clear();
                }

            }
        });
        holder.etHUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("Y") || RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("S")) {
                    onClicklistener.onBatchClick(model.getIndex());
                }else {
                if (b) {
                    //if(Integer.parseInt(holder.etHUom.getText().toString().trim()) < Integer.parseInt(model.getHQty()))
                    {
                        holder.textWatcher.updatePosition(position, "case", model.getIndex(), holder.etHUom, holder.tvHAdjQty);
                        holder.etHUom.addTextChangedListener(holder.textWatcher);
                        isEditing = true;
                    }
                } else {
                    holder.etHUom.removeTextChangedListener(holder.textWatcher);
                    isEditing = false;
                }
            }
            }
        });


        holder.etLUom.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("Y")  || RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("S")) {
                    onClicklistener.onBatchClick(model.getIndex());
                }else {   holder.etHUom.getText().clear();
            }
            }
        });
        holder.etLUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("Y")  || RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("S")) {
                    onClicklistener.onBatchClick(model.getIndex());
                }else {
                if (b){
                  //  if(Integer.parseInt(holder.etLUom.getText().toString().trim()) < Integer.parseInt(model.getLQty()))
                    {
                        holder.textWatcher.updatePosition(position,"piece",model.getIndex(),holder.etLUom,holder.tvLAdjQty);
                        holder.etLUom.addTextChangedListener(holder.textWatcher);
                        isEditing = true;}
                }else {
                    holder.etLUom.removeTextChangedListener(holder.textWatcher);
                    isEditing = false;
                }
            }
            }
        });



} catch (Exception ex) {
    ex.printStackTrace();

}
    }

    @Override
    public int getItemCount() {
        return TrInDetailLIst.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {


        TextView tv_ItemName, tv_ItemCode, tvTrnOutHUom, tvTrnOutLUom, tvTrnOutHUomQty, tvTrnOutLUomQty,
                tvTrnInHUom, tvTrnInLUom, tvHAdjQty,tvLAdjQty,tvBatch,tvTransQty,tvHUom,tvLUom;
        ImageView ivTrnInHPlus,  ivTrnInLPlus, ivTrnInHMinus, ivTrnInLMinus;
        EditText etHUom, etLUom;
        RelativeLayout rlItemParentLayout;
        public CustomTextWatcher textWatcher;
        LinearLayout llLUom;


        public ViewHolderCustomer(@NonNull View itemView, CustomTextWatcher watcher) {

            super(itemView);

            rlItemParentLayout = itemView.findViewById(R.id.rl_parent_transfer_in_adapter);
            tv_ItemName = itemView.findViewById(R.id.tv_item_name_transfer_in_adapter);
            tv_ItemCode = itemView.findViewById(R.id.tv_Item_code_transfer_in_adapter);
            tvTrnOutHUom = itemView.findViewById(R.id.tv_cs_transfer_in_adapter);
            tvTrnOutLUom = itemView.findViewById(R.id.tv_pc_trasfer_out_adapter);
            tvTrnOutHUomQty = itemView.findViewById(R.id.tv_cs_qty_transfer_in_adapter);
            tvTrnOutLUomQty = itemView.findViewById(R.id.tv_pc_qty_transfer_in_adapter);
            tvBatch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tvTransQty = itemView.findViewById(R.id.tv_cs_qty_transfer_in);
            //  tvTrnInHUom = itemView.findViewById(R.id.tv_Higher_transfer_in_adapter);
            //tvTrnInLUom = itemView.findViewById(R.id.tv_pc_transfer_in_adapter);
            ivTrnInHMinus = itemView.findViewById(R.id.iv_minus_Higher_transfer_in_adapter);
            ivTrnInLMinus = itemView.findViewById(R.id.iv_minus_pc_transfer_in_adapter);
            ivTrnInHPlus = itemView.findViewById(R.id.iv_plus_Higher_transfer_in_adapter);
            ivTrnInLPlus = itemView.findViewById(R.id.iv_plus_pc_transfer_in_adapter);
            etHUom = itemView.findViewById(R.id.et_Higher_transfer_in_adapter);
            etLUom = itemView.findViewById(R.id.et_pc_transfer_in_adapter);
            tvHAdjQty = itemView.findViewById(R.id.tv_adj_qty_transfer_in_adapter);
            tvLAdjQty = itemView.findViewById(R.id.tv_pc_adj_qty_transfer_in_adapter);
            tvHUom = itemView.findViewById(R.id.tv_ctn_adapter);
            tvLUom = itemView.findViewById(R.id.tv_pc_adapter);
            llLUom = itemView.findViewById(R.id.ll_Lower_Uom_transfer_in_adapter);
            this.textWatcher = watcher;

        }

    }

    public void updateList(ArrayList<VanTransferDataModel> list) {
        TrInDetailLIst = list;
        notifyDataSetChanged();
    }

    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private int listPosition;
        long delay = 1000;
        private String tvFlag;
        long last_text_edit_time = 0;
        String strText = "";
        Handler handler = new Handler();
        private TextView tvAdjQty;
        private EditText etPieceQty;
        int etVal;

        public void updatePosition(int position, String tvFlag, int listPosition, EditText etPieceQty, TextView tvAdjQty) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.tvAdjQty = tvAdjQty;
            this.etPieceQty = etPieceQty;

        }

        @Override
        public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

        }

        @Override
        public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

        }

        @Override
        public void afterTextChanged(Editable editable) {

            if (isEditing) {

                strText = editable.toString().trim();

                if (tvFlag.equals("case")) {
                    TrInDetailLIst.get(position).setCsQty(strText);
                    if (TrInDetailLIst.get(position).getCsQty().equals("")) {
                        TrInDetailLIst.get(position).setCsQty("0");
                        tvAdjQty.setText(TrInDetailLIst.get(position).getHQty());
                    } else {

                        if (TrInDetailLIst.get(position).getWeighingItem().equals("Y")){
                           if (!strText.equals(".")) {
                               {
                                   if (Double.parseDouble(TrInDetailLIst.get(position).getCsQty()) != 0) {

                                       if (Double.parseDouble(TrInDetailLIst.get(position).getHQty()) < Double.parseDouble(TrInDetailLIst.get(position).getCsQty())) {
                                           TrInDetailLIst.get(position).setAdjQty("0");
                                           tvAdjQty.setText((String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(TrInDetailLIst.get(position).getAdjQty()))));
                                           etPieceQty.setText(TrInDetailLIst.get(position).getHQty());
                                       } else if (Double.parseDouble(TrInDetailLIst.get(position).getHQty()) == Double.parseDouble(TrInDetailLIst.get(position).getCsQty())) {
                                           TrInDetailLIst.get(position).setAdjQty("0");
                                           tvAdjQty.setText(((String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(TrInDetailLIst.get(position).getAdjQty())))));
                                       } else if (Double.parseDouble(TrInDetailLIst.get(position).getHQty()) >= Double.parseDouble(TrInDetailLIst.get(position).getCsQty())) {
                                           double adjVal = Double.parseDouble(TrInDetailLIst.get(position).getHQty()) - Double.parseDouble(TrInDetailLIst.get(position).getCsQty());
                                           TrInDetailLIst.get(position).setAdjQty(Double.toString(adjVal));
                                           tvAdjQty.setText(((String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(TrInDetailLIst.get(position).getAdjQty())))));
                                       }
                                   } else {
                                       tvAdjQty.setText(TrInDetailLIst.get(position).getHQty());
                                   }
                               }
                           }
                        }
                        else{
                            if (Integer.parseInt(TrInDetailLIst.get(position).getCsQty()) != 0){

                                if ( Integer.parseInt(TrInDetailLIst.get(position).getHQty()) < Integer.parseInt(TrInDetailLIst.get(position).getCsQty())){
                                    TrInDetailLIst.get(position).setAdjQty("0");
                                    tvAdjQty.setText(TrInDetailLIst.get(position).getAdjQty());
                                    etPieceQty.setText(TrInDetailLIst.get(position).getHQty());
                                }
                                else if ( Integer.parseInt(TrInDetailLIst.get(position).getHQty()) == Integer.parseInt(TrInDetailLIst.get(position).getCsQty())) {
                                    TrInDetailLIst.get(position).setAdjQty("0");
                                    tvAdjQty.setText(TrInDetailLIst.get(position).getAdjQty());
                                }else if ( Integer.parseInt(TrInDetailLIst.get(position).getHQty()) >= Integer.parseInt(TrInDetailLIst.get(position).getCsQty())) {
                                    int adjVal=Integer.parseInt(TrInDetailLIst.get(position).getHQty())-Integer.parseInt(TrInDetailLIst.get(position).getCsQty());
                                    TrInDetailLIst.get(position).setAdjQty(Integer.toString(adjVal));
                                    tvAdjQty.setText(TrInDetailLIst.get(position).getAdjQty());
                                }
                            }
                            else {
                                tvAdjQty.setText(TrInDetailLIst.get(position).getHQty());
                            }
                        }

                    }

                } else {
                    TrInDetailLIst.get(position).setPcQty(strText);
                    if (TrInDetailLIst.get(position).getPcQty().equals("")) {
                        TrInDetailLIst.get(position).setPcQty("0");
                        tvAdjQty.setText(TrInDetailLIst.get(position).getHQty());
                    } else {
                        if (Integer.parseInt(TrInDetailLIst.get(position).getPcQty()) !=0){
                            if ( Integer.parseInt(TrInDetailLIst.get(position).getLQty()) < Integer.parseInt(TrInDetailLIst.get(position).getPcQty())) {


                                TrInDetailLIst.get(position).setLAdjQty("0");
                                tvAdjQty.setText(TrInDetailLIst.get(position).getLAdjQty());
                                etPieceQty.setText(TrInDetailLIst.get(position).getLQty());

                            }else if ( Integer.parseInt(TrInDetailLIst.get(position).getLQty()) == Integer.parseInt(TrInDetailLIst.get(position).getPcQty())) {
                                TrInDetailLIst.get(position).setLAdjQty("0");
                                tvAdjQty.setText(TrInDetailLIst.get(position).getLAdjQty());
                            }else if ( Integer.parseInt(TrInDetailLIst.get(position).getLQty()) >= Integer.parseInt(TrInDetailLIst.get(position).getPcQty())) {
                                int adjVal=Integer.parseInt(TrInDetailLIst.get(position).getLQty())-Integer.parseInt(TrInDetailLIst.get(position).getPcQty());
                                TrInDetailLIst.get(position).setLAdjQty(Integer.toString(adjVal));
                                tvAdjQty.setText(TrInDetailLIst.get(position).getLAdjQty());
                            }
                        }
                        else{
                            tvAdjQty.setText(TrInDetailLIst.get(position).getLQty());
                        }
                    }

//                    else if (Integer.parseInt(TrInDetailLIst.get(position).getPieceQty()) >= Integer.parseInt(TrInDetailLIst.get(position).getLowerUpc())) {
//                        int newVal = Integer.parseInt(TrInDetailLIst.get(position).getLowerUpc()) - 1;
//                        TrInDetailLIst.get(position).setPieceQty(String.valueOf(newVal));
//                        etPieceQty.setText(String.valueOf(newVal));
//                        etPieceQty.setSelection(etPieceQty.getText().length());
//                        listener.PlusPressed(position);
//                    }


                }
            }

        }

       /* private void calculateResult(Editable editable) {
            Editable editableValue1 = editText1.getText(),
                    editableValue2 = editText2.getText();

            // Initializes the double values and result
            double value1 = 0.0,
                    value2 = 0.0,
                    result;

        }*/


        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                    isEditing = false;
                }
            }
        };
    }
}
