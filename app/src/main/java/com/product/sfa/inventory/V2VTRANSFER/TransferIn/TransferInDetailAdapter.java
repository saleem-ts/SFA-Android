package com.product.sfa.inventory.V2VTRANSFER.TransferIn;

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
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TransferInListener;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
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
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_transfer_in_new, parent, false);
        return new ViewHolderCustomer(view, new CustomTextWatcher());

    }

    @Override
    public void onBindViewHolder(@NonNull TransferInDetailAdapter.ViewHolderCustomer holder, int position) {
//try
{
        final VanTransferDataModel model= TrInDetailLIst.get(position);
        int size= TrInDetailLIst.size();
        holder.tv_ItemCode.setText(model.getItemID());
        holder.tv_ItemName.setText(model.getItemName());

        holder.tvTransLQty.setText(model.getLQty());
        holder.tvTransLuom.setText(model.getLUOMName());
        holder.tvTransHQty.setText(model.getHQty());
        holder.tvTransHuom.setText(model.getHUOMName());

    String StkH = model.getHQty();
    String stKL = model.getLQty();

    if (StkH == null || StkH.equals("0")) {
        holder.tvTransHuom.setText("-");
    } else {
        holder.tvTransHuom.setText((model.getHUOMName()));
    }

    if (stKL == null || stKL.equals("0")) {
        holder.tvTransLuom.setText("-");
    } else {
        holder.tvTransLuom.setText((model.getLUOMName()));
    }



    String csQty = model.getCsQty();
    String pcQty = model.getPcQty();


    if (csQty == null || csQty.equals("0")) {
        holder.tvHUom.setText("-");
    } else {
        holder.tvHUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getAdjHUOM()));
    }

    if (pcQty == null || pcQty.equals("0")) {
        holder.tvLUom.setText("-");
    } else {
        holder.tvLUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getAdjLUOM()));
    }
        holder.tvTrnOutHUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getConfirmHUOM()));
        holder.tvTrnOutLUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getConfirmLUOM()));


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


            String cnfrmH =String.valueOf(hval);
            String cnfrmL =String.valueOf(lval);

            if (cnfrmH == null || cnfrmH.equals("0")) {
                holder.tvTrnOutHUom.setText("-");
            } else {
                holder.tvTrnOutHUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getConfirmHUOM()));
            }

            if (cnfrmL == null || cnfrmL.equals("0")) {
                holder.tvTrnOutLUom.setText("-");
            } else {
                holder.tvTrnOutLUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getConfirmLUOM()));
            }




        }else if (Status.equals("IN")){
            if (csQty == null || csQty.equals("0")) {
                holder.tvHLiQty.setText("0");}
            else
            holder.tvHLiQty.setText(model.getCsQty());

            if (pcQty == null || pcQty.equals("0")) {
                holder.tvLLiQty.setText("0");}
            else
            holder.tvLLiQty.setText(model.getPcQty());

            holder.tvHAdjQty.setText(model.getAdjQty());
            holder.tvLAdjQty.setText(model.getLAdjQty());

            String cnfrmH =model.getAdjQty();
            String cnfrmL =model.getLAdjQty();

            if (cnfrmH == null || cnfrmH.equals("0")) {
                holder.tvTrnOutHUom.setText("-");
            } else {
                holder.tvTrnOutHUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getConfirmHUOM()));
            }

            if (cnfrmL == null || cnfrmL.equals("0")) {
                holder.tvTrnOutLUom.setText("-");
            } else {
                holder.tvTrnOutLUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getConfirmLUOM()));
            }
        }else{
            int hval =(Integer.parseInt(model.getHQty())-Integer.parseInt(model.getAdjQty()));
            int lval =(Integer.parseInt(model.getLQty())-Integer.parseInt(model.getLAdjQty()));
            holder.tvHAdjQty.setText(model.getAdjQty());
            TrInDetailLIst.get(position).setAdjQty(holder.tvHAdjQty.getText().toString());
            holder.tvLAdjQty.setText(model.getLAdjQty());
            TrInDetailLIst.get(position).setLAdjQty(holder.tvLAdjQty.getText().toString());


            String cnfrmH =model.getAdjQty();
            String cnfrmL =model.getLAdjQty();

            if (cnfrmH == null || cnfrmH.equals("0")) {
                holder.tvTrnOutHUom.setText("-");
            } else {
                holder.tvTrnOutHUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getConfirmHUOM()));
            }

            if (cnfrmL == null || cnfrmL.equals("0")) {
                holder.tvTrnOutLUom.setText("-");
            } else {
                holder.tvTrnOutLUom.setText(ItemsUOMTableAdapter.getUomNameFromID(model.getConfirmLUOM()));
            }

        }
        if (RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("Y")  ) {
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tv_Serial.setVisibility(View.GONE);

        }
        else if (RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("S")){
            holder.tvBatch.setVisibility(View.GONE);
            holder.tv_Serial.setVisibility(View.VISIBLE);

        }
        else{
            holder.tvBatch.setVisibility(View.GONE);
            holder.tv_Serial.setVisibility(View.GONE);

        }
        holder.rlItemParentLayout.setOnClickListener(view -> {
//                    if(model.getIsItemAvailable().equals("Y")) {
            if (RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("Y") || RouteItemsTableAdapter.getSpec(model.getItemCode()).equals("S")) {
                onClicklistener.onBatchClick(model.getIndex());
            }
            else{
//                if (LoginSharedPref.getRotEnableMultipleUom().equals("Y")){
                    muomClick.OpenPopup(position,model.getIndex());
//                }
            }
        });

    holder.ll_bottom_section.setBackgroundResource(R.drawable.ash_inventory_loadin_detail);

}
//catch (Exception ex) {
//    ex.printStackTrace();
//
//}
    }

    @Override
    public int getItemCount() {
        return TrInDetailLIst.size();
    }

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {


        TextView tv_ItemName, tv_ItemCode, tvTrnOutHUom, tvTrnOutLUom, tvTrnOutHUomQty, tvTrnOutLUomQty,tvTransHuom,tvTransLuom,tvTransHQty,tvTransLQty,
                tvHLiUom, tvLLiUom,tvHLiQty,tvLLiQty, tvHAdjQty,tvLAdjQty,tvBatch,tvTransQty,tvHUom,tvLUom,tv_Serial;
        ImageView ivTrnInHPlus,  ivTrnInLPlus, ivTrnInHMinus, ivTrnInLMinus;
        EditText etHUom, etLUom;
        RelativeLayout rlItemParentLayout;
        public CustomTextWatcher textWatcher;
        LinearLayout llLUom,ll_bottom_section;


        public ViewHolderCustomer(@NonNull View itemView, CustomTextWatcher watcher) {

            super(itemView);

            rlItemParentLayout = itemView.findViewById(R.id.rl_parent_transfer_in_adapter);
            tv_ItemName = itemView.findViewById(R.id.tv_item_name_loadin_details_adapter);
            tv_ItemCode = itemView.findViewById(R.id.tv_item_code_loadin_details_adapter);
            tvTrnOutHUom = itemView.findViewById(R.id.tv_cs_transfer_in_adapter);
            tvTrnOutLUom = itemView.findViewById(R.id.tv_pc_trasfer_out_adapter);
//            tvTrnOutHUomQty = itemView.findViewById(R.id.tv_cs_qty_transfer_in_adapter);
//            tvTrnOutLUomQty = itemView.findViewById(R.id.tv_pc_qty_transfer_in_adapter);

            tvBatch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tv_Serial = itemView.findViewById(R.id.tv_serial_loadin_details_adapter);
            tvTransHuom = itemView.findViewById(R.id.tv_cs_adj_good_stock_adapter);
            tvTransHQty = itemView.findViewById(R.id.tv_cs_adj_price_good_stock_adapter);
            tvTransLQty = itemView.findViewById(R.id.tv_pc_adj_price_gooda_stock_adapter);
            tvTransLuom = itemView.findViewById(R.id.tv_pc_adj_good_stock_adapter);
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
            ll_bottom_section = itemView.findViewById(R.id.ll_bottom_section);

            tvHLiUom = itemView.findViewById(R.id.tv_cs_Li_good_stock_adapter);
            tvLLiUom = itemView.findViewById(R.id.tv_pc_Li_good_stock_adapter);
            tvHLiQty = itemView.findViewById(R.id.tv_cs_Li_price_good_stock_adapter);
            tvLLiQty = itemView.findViewById(R.id.tv_pc_bal_price_good_stock_adapter);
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
