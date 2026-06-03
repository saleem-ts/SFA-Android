package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.buybackbatch.BuybackBatchActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.buybackbatch.BuybackBatchPopulateActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.buybackserial.BuyBackSerialActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.buybackserial.BuyBackSerialPopulateActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ReturnPromotionPopulateAdapter extends RecyclerView.Adapter<ReturnPromotionPopulateAdapter.ViewHolderItem>implements CustomAlertDialogOld.OnAlertButtonClickListeners {

    private Context cContext;
    private ArrayList<ReturnPromotionDataModel> itemList;
    Boolean isEditing = false;
    ReturnPromotionListener listener;
    boolean higher = false, lower = false;
    String rsnid,PageName,prm_id,inv_no,newEQty,item_id;

    public ReturnPromotionPopulateAdapter(Context cContext, ArrayList<ReturnPromotionDataModel> itemList, String rsnid, String PageName, String prm_id, String inv_no, String newEQty, String item_id) {
        this.cContext = cContext;
        this.itemList = itemList;
        this.rsnid = rsnid;
        this.prm_id = prm_id;
        this.PageName = PageName;
        this.inv_no = inv_no;
        this.newEQty = newEQty;
        this.item_id = item_id;
        this.listener = (ReturnPromotionListener) cContext;
        RouteItemsSelUOMTableAdapter.init(cContext);
        ReturnItemsTableAdapter.init(cContext);
    }


    @Override
    public ReturnPromotionPopulateAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        //view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_promotion_adapter, parent, false);



        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.return_promotion_adapter1, parent, false);



        return new ReturnPromotionPopulateAdapter.ViewHolderItem(view,new CustomTextWatcher());


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(@NonNull ReturnPromotionPopulateAdapter.ViewHolderItem holder, int position) {
       try{
        ReturnPromotionDataModel model = itemList.get(position);

        if (model.getCase_sales_qty().equals("0") && model.getPiece_sales_qty().equals("0")) {
            holder.itemView.setVisibility(View.GONE);
            holder.itemView.setLayoutParams(new RecyclerView.LayoutParams(0, 0)); // Hide item
            return;
        } else {
            holder.itemView.setVisibility(View.VISIBLE);
            holder.itemView.setLayoutParams(new RecyclerView.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
            ));
        }

        holder.tvItemName.setText(model.getItemName());
        holder.tvCsSalesQty.setText(model.getCase_sales_qty());
           if(model.getPiece_sales_qty().equals("0") || model.getPiece_sales_qty().equals("null"))
           {
               holder.tvPcSalesQty.setText("");

           }else {
               holder.tvPcSalesQty.setText(model.getPiece_sales_qty());
           }
//        holder.tvPcSalesQty.setText(model.getPiece_sales_qty());
        holder.tvTotAssQty.setText(model.getTotal_sales_qty());
        holder.tvCsAssQtyUom.setText(model.getCase_assign_uom());
        if(model.getPiece_assign_uom().equals("0") || model.getPiece_assign_uom().equals("null"))
        {
            holder.tvPcAssQtyUom.setText("");

        }else {
            holder.tvPcAssQtyUom.setText(model.getPiece_assign_uom());
        }
        holder.tvItemCode.setText(model.getItmcode());

       // holder.tvCsQualQty.setText(model.getCase_qual_qty());
       /// holder.tvPcQualQty.setText(model.getPiece_qual_qty());
        //holder.tvCsAssignQty.setText(model.getCase_assign_qty());
       // holder.tvPcAssignQty.setText(model.getPiece_assign_qty());
        holder.etCsBbQty.setText(model.getCase_bb_qty());
        holder.etPcBbQty.setText(model.getPiece_bb_qty());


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
            //model.setCasePrice(holder.spHigherUomList.get(posHigher).getPrice());
            //holder.casePrice.setText(model.getCasePrice());
            model.setHigherUpc(holder.spHigherUomList.get(posHigher).getUpc());
            model.setSelectedHigherUom(holder.spHigherUomList.get(posHigher).getUomID());
        } else {
            //model.setCasePrice(holder.spHigherUomList.get(0).getPrice());
            //holder.casePrice.setText(model.getCasePrice());
            model.setHigherUpc(holder.spHigherUomList.get(0).getUpc());
            model.setSelectedHigherUom(holder.spHigherUomList.get(0).getUomID());
        }
        holder.etCsBbQty.setText(model.getCase_bb_qty());


        holder.spLowerUomList.clear();
        holder.spLowerUomList.addAll(getLowerUomList(model.getUomList(), model.getHigherUpc()));
        if (holder.spLowerUomList.size() == 0) {
            //model.setPiecePrice("0.00");
            //holder.piecePrice.setText(model.getPiecePrice());
            model.setPiece_bb_qty("0");
            holder.etPcBbQty.setText(model.getPiece_bb_qty());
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
                //model.setPiecePrice(holder.spLowerUomList.get(posLower).getPrice());
                //holder.piecePrice.setText(holder.spLowerUomList.get(posLower).getPrice());
                model.setLowerUpc(holder.spLowerUomList.get(posLower).getUpc());
                model.setSelectedLowerUom(holder.spLowerUomList.get(posLower).getUomID());
            } else {
                //model.setPiecePrice(holder.spLowerUomList.get(0).getPrice());
                //holder.piecePrice.setText(holder.spLowerUomList.get(0).getPrice());
                model.setLowerUpc(holder.spLowerUomList.get(0).getUpc());
                model.setSelectedLowerUom(holder.spLowerUomList.get(0).getUomID());
            }
            holder.etPcBbQty.setText(model.getPiece_bb_qty());
        }

/*
        if(model.getCsplus().equals("0")) {
            holder.ivCsPlus.setVisibility(View.GONE);
            holder.etCsBbQty.setEnabled(false);
            holder.etPcBbQty.setEnabled(false);
        }
        else
        {
            holder.ivCsPlus.setVisibility(View.VISIBLE);
            holder.etCsBbQty.setEnabled(true);
            holder.etPcBbQty.setEnabled(true);


        }
        if(model.getCsminus().equals("0")) {
            holder.ivCsMinus.setVisibility(View.GONE);
        }
        else
        {
            holder.ivCsMinus.setVisibility(View.VISIBLE);
        }

        if(model.getPcplus().equals("0")) {
            holder.ivPcPlus.setVisibility(View.GONE);
        }
        else
        {
            holder.ivPcPlus.setVisibility(View.VISIBLE);
        }
        if(model.getPcminus().equals("0")) {
            holder.ivPcMinus.setVisibility(View.GONE);
        }
        else
        {
            holder.ivPcMinus.setVisibility(View.VISIBLE);
        }

 */

        if(model.getSpec().equals("Y")){
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));
            holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
            holder.tvBatch.setText(R.string.batch);
            holder.etCsBbQty.setEnabled(false);
            holder.etPcBbQty.setEnabled(false);
        }else if(model.getSpec().equals("S")){
            holder.tvBatch.setVisibility(View.VISIBLE);
            holder.tvBatch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
            holder.tvBatch.setTextColor(cContext.getResources().getColor(R.color.white));
            holder.tvBatch.setText(R.string.serial);
            holder.etCsBbQty.setEnabled(false);
            holder.etPcBbQty.setEnabled(false);
        }else {
            holder.tvBatch.setVisibility(View.GONE);
            holder.etCsBbQty.setEnabled(true);
            holder.etPcBbQty.setEnabled(true);
        }
        holder.ivCsPlus.setOnClickListener(new View.OnClickListener()  {
            @Override
            public void onClick(View view) {
                {
                    if (model.getSpec().equals("Y")) {
//                    if(Integer.parseInt(totalPiece) > 0 ) {

                        int Huomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getSal_itm_id(),model.getCase_assign_uomId()));
                        int Luomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getSal_itm_id(),model.getPiece_assign_uomId()));
                        String SalID = ReturnItemsTableAdapter.getSalID(inv_no);
                        Intent intent = new Intent(cContext, BuybackBatchPopulateActivity.class);
                        intent.putExtra("ItemId", model.getSal_itm_id());
                        intent.putExtra("ItemName", model.getItemName());
                        intent.putExtra("spec", model.getSpec());
                        intent.putExtra("weighingItem", model.getWeighing_item());
                        intent.putExtra("reqHuomName", model.getCase_assign_uom());
                        intent.putExtra("reqHuom", model.getCase_assign_uomId());
                        intent.putExtra("reqHQty", model.getCase_sales_qty());
                        intent.putExtra("reqLuomName",  model.getPiece_assign_uom());
                        intent.putExtra("reqLuomId", model.getPiece_assign_uomId());
                        intent.putExtra("reqLQty", model.getPiece_sales_qty());
                        intent.putExtra("reqHuomUPC", Huomupc);
                        intent.putExtra("reqLuomUpc", Luomupc);
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("PageName", PageName);
                        intent.putExtra("reasonId", rsnid);
                        intent.putExtra("reasonName", "");
                        intent.putExtra("delNumber", inv_no);
                        intent.putExtra("prmId", prm_id);
                        intent.putExtra("delNoteId", SalID);
                        intent.putExtra("retType", "");
                        intent.putExtra("newEQty", newEQty);
                        intent.putExtra("promoItemId", item_id);
                        intent.putExtra("prn_trn_Id",model.getSal_id()+"0"+prm_id);
                        intent.putExtra("page", "returnHome");
                        //intent.putExtra("status",model.getStatus());
                        ((ReturnPromotionPopulateActivity) cContext).startActivityForResult(intent, 1);
//                    }
                    }else if (model.getSpec().equals("S")) {
                    int Huomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getSal_itm_id(),model.getCase_assign_uomId()));
                    int Luomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getSal_itm_id(),model.getPiece_assign_uomId()));
                    String SalID = ReturnItemsTableAdapter.getSalID(inv_no);
                    Intent intent = new Intent(cContext, BuyBackSerialPopulateActivity.class);
                    intent.putExtra("ItemId", model.getSal_itm_id());
                    intent.putExtra("ItemName", model.getItemName());
                    intent.putExtra("spec", model.getSpec());
                    intent.putExtra("weighingItem", model.getWeighing_item());
                    intent.putExtra("reqHuomName", model.getCase_assign_uom());
                    intent.putExtra("reqHuom", model.getCase_assign_uomId());
                    intent.putExtra("reqHQty", model.getCase_sales_qty());
                    intent.putExtra("reqLuomName",  model.getPiece_assign_uom());
                    intent.putExtra("reqLuomId", model.getPiece_assign_uomId());
                    intent.putExtra("reqLQty", model.getPiece_sales_qty());
                    intent.putExtra("reqHuomUPC", Huomupc);
                    intent.putExtra("reqLuomUpc", Luomupc);
                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                    intent.putExtra("PageName", PageName);
                    intent.putExtra("reasonId", rsnid);
                    intent.putExtra("reasonName", "");
                    intent.putExtra("delNumber", inv_no);
                    intent.putExtra("prmId", prm_id);
                    intent.putExtra("delNoteId", SalID);
                    intent.putExtra("retType", "");
                    intent.putExtra("newEQty", newEQty);
                    intent.putExtra("page", "returnHome");
                    intent.putExtra("prn_trn_Id",model.getSal_id()+"0"+prm_id);
                    intent.putExtra("promoItemId", item_id);
                        //intent.putExtra("status",model.getStatus());
                    ((ReturnPromotionPopulateActivity) cContext).startActivityForResult(intent, 1);
                    }
                    else {
                        holder.ivCsPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        holder.etCsBbQty.clearFocus();
                        if (holder.etCsBbQty.getText().length() > 0) {
                            if(model.getWeighing_item().equals("Y")){
                                double val = Double.parseDouble(holder.etCsBbQty.getText().toString());
                                val = val + 1;
                                holder.etCsBbQty.setText(String.valueOf(val));
                            }else{
                                int val = Integer.parseInt(holder.etCsBbQty.getText().toString());
                                val = val + 1;
                                holder.etCsBbQty.setText(String.valueOf(val));
                            }

                        } else {
                            holder.etCsBbQty.setText("1");

                        }
                        isEditing = false;
                        if (holder.etCsBbQty.getText().toString().equals("")) {
                            itemList.get(position).setCase_bb_qty("0");
                        } else {
                            itemList.get(position).setCase_bb_qty(holder.etCsBbQty.getText().toString());
                        }

                        notifyItemChanged(position);
                        //  listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                        listener.PlusPressed(position);
                    }


                }

            }
        });
        holder.ivPcPlus.setOnClickListener(new View.OnClickListener()  {
            @Override
            public void onClick(View view) {
                {
                    if (model.getSpec().equals("Y")) {
                        int Huomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getSal_itm_id(),model.getCase_assign_uomId()));
                        int Luomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getSal_itm_id(),model.getPiece_assign_uomId()));
                        String SalID = ReturnItemsTableAdapter.getSalID(inv_no);
                        Intent intent = new Intent(cContext, BuybackBatchPopulateActivity.class);
                        intent.putExtra("ItemId", model.getSal_itm_id());
                        intent.putExtra("ItemName", model.getItemName());
                        intent.putExtra("spec", model.getSpec());
                        intent.putExtra("weighingItem", model.getWeighing_item());
                        intent.putExtra("reqHuomName", model.getCase_assign_uom());
                        intent.putExtra("reqHuom", model.getCase_assign_uomId());
                        intent.putExtra("reqHQty", model.getCase_sales_qty());
                        intent.putExtra("reqLuomName",  model.getPiece_assign_uom());
                        intent.putExtra("reqLuomId", model.getPiece_assign_uomId());
                        intent.putExtra("reqLQty", model.getPiece_sales_qty());
                        intent.putExtra("reqHuomUPC", Huomupc);
                        intent.putExtra("reqLuomUpc", Luomupc);
                        intent.putExtra("Index", String.valueOf(model.getIndex()));
                        intent.putExtra("PageName", PageName);
                        intent.putExtra("reasonId", rsnid);
                        intent.putExtra("reasonName", "");
                        intent.putExtra("delNumber", inv_no);
                        intent.putExtra("prmId", prm_id);
                        intent.putExtra("delNoteId", SalID);
                        intent.putExtra("retType", "");
                        intent.putExtra("newEQty", newEQty);
                        intent.putExtra("page", "returnHome");
                        intent.putExtra("prn_trn_Id",model.getSal_id()+"0"+prm_id);
                        intent.putExtra("promoItemId", item_id);
                        //intent.putExtra("status",model.getStatus());
                        ((ReturnPromotionPopulateActivity) cContext).startActivityForResult(intent, 1);
                    }else if (model.getSpec().equals("S")) {
//                    if(Integer.parseInt(totalPiece) > 0 ) {
                    int Huomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getSal_itm_id(),model.getCase_assign_uomId()));
                    int Luomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getSal_itm_id(),model.getPiece_assign_uomId()));
                    String SalID = ReturnItemsTableAdapter.getSalID(inv_no);
                    Intent intent = new Intent(cContext, BuyBackSerialPopulateActivity.class);
                    intent.putExtra("ItemId", model.getSal_itm_id());
                    intent.putExtra("ItemName", model.getItemName());
                    intent.putExtra("spec", model.getSpec());
                    intent.putExtra("weighingItem", model.getWeighing_item());
                    intent.putExtra("reqHuomName", model.getCase_assign_uom());
                    intent.putExtra("reqHuom", model.getCase_assign_uomId());
                    intent.putExtra("reqHQty", model.getCase_sales_qty());
                    intent.putExtra("reqLuomName",  model.getPiece_assign_uom());
                    intent.putExtra("reqLuomId", model.getPiece_assign_uomId());
                    intent.putExtra("reqLQty", model.getPiece_sales_qty());
                    intent.putExtra("reqHuomUPC", Huomupc);
                    intent.putExtra("reqLuomUpc", Luomupc);
                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                    intent.putExtra("PageName", PageName);
                    intent.putExtra("reasonId", rsnid);
                    intent.putExtra("reasonName", "");
                    intent.putExtra("delNumber", inv_no);
                    intent.putExtra("prmId", prm_id);
                    intent.putExtra("delNoteId", SalID);
                    intent.putExtra("retType", "");
                    intent.putExtra("newEQty", newEQty);
                    intent.putExtra("prn_trn_Id",model.getSal_id()+"0"+prm_id);
                    intent.putExtra("page", "returnHome");
                    intent.putExtra("promoItemId", item_id);
                        //intent.putExtra("status",model.getStatus());
                    ((ReturnPromotionPopulateActivity) cContext).startActivityForResult(intent, 1);
//                    }
                    } else {
                        holder.ivPcPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                        holder.etPcBbQty.clearFocus();
//
                        if (holder.etPcBbQty.getText().length() > 0) {
                            int val = Integer.parseInt(holder.etPcBbQty.getText().toString());

                            val = val + 1;
                            holder.etPcBbQty.setText(String.valueOf(val));


                        } else {

                            holder.etPcBbQty.setText(String.valueOf(1));


                        }
                        isEditing = false;
                        if (holder.etPcBbQty.getText().toString().equals("")) {
                            itemList.get(position).setPiece_bb_qty("0");
                        } else {
                            itemList.get(position).setPiece_bb_qty(holder.etPcBbQty.getText().toString());
                        }
                        notifyItemChanged(position);
                        //  listener.PlusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                        listener.PlusPressed(position);
                    }

                }

            }
        });
        holder.ivCsMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                 if (model.getSpec().equals("Y")) {
                    int Huomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getSal_itm_id(),model.getCase_assign_uomId()));
                    int Luomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getSal_itm_id(),model.getPiece_assign_uomId()));
                    String SalID = ReturnItemsTableAdapter.getSalID(inv_no);
                    Intent intent = new Intent(cContext, BuybackBatchPopulateActivity.class);
                    intent.putExtra("ItemId", model.getSal_itm_id());
                    intent.putExtra("ItemName", model.getItemName());
                    intent.putExtra("spec", model.getSpec());
                    intent.putExtra("weighingItem", model.getWeighing_item());
                    intent.putExtra("reqHuomName", model.getCase_assign_uom());
                    intent.putExtra("reqHuom", model.getCase_assign_uomId());
                    intent.putExtra("reqHQty", model.getCase_sales_qty());
                    intent.putExtra("reqLuomName",  model.getPiece_assign_uom());
                    intent.putExtra("reqLuomId", model.getPiece_assign_uomId());
                    intent.putExtra("reqLQty", model.getPiece_sales_qty());
                    intent.putExtra("reqHuomUPC", Huomupc);
                    intent.putExtra("reqLuomUpc", Luomupc);
                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                    intent.putExtra("PageName", PageName);
                    intent.putExtra("reasonId", rsnid);
                    intent.putExtra("reasonName", "");
                    intent.putExtra("delNumber", inv_no);
                    intent.putExtra("prmId", prm_id);
                    intent.putExtra("delNoteId", SalID);
                    intent.putExtra("retType", "");
                    intent.putExtra("newEQty", newEQty);
                    intent.putExtra("prn_trn_Id",model.getSal_id()+"0"+prm_id);
                    intent.putExtra("page", "returnHome");
                    intent.putExtra("promoItemId", item_id);
                     //intent.putExtra("status",model.getStatus());
                    ((ReturnPromotionPopulateActivity) cContext).startActivityForResult(intent, 1);
//                    }
                }else if (model.getSpec().equals("S")) {
                    int Huomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getSal_itm_id(),model.getCase_assign_uomId()));
                    int Luomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getSal_itm_id(),model.getPiece_assign_uomId()));
                    String SalID = ReturnItemsTableAdapter.getSalID(inv_no);
                    Intent intent = new Intent(cContext, BuyBackSerialPopulateActivity.class);
                    intent.putExtra("ItemId", model.getSal_itm_id());
                    intent.putExtra("ItemName", model.getItemName());
                    intent.putExtra("spec", model.getSpec());
                    intent.putExtra("weighingItem", model.getWeighing_item());
                    intent.putExtra("reqHuomName", model.getCase_assign_uom());
                    intent.putExtra("reqHuom", model.getCase_assign_uomId());
                    intent.putExtra("reqHQty", model.getCase_sales_qty());
                    intent.putExtra("reqLuomName",  model.getPiece_assign_uom());
                    intent.putExtra("reqLuomId", model.getPiece_assign_uomId());
                    intent.putExtra("reqLQty", model.getPiece_sales_qty());
                    intent.putExtra("reqHuomUPC", Huomupc);
                    intent.putExtra("reqLuomUpc", Luomupc);
                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                    intent.putExtra("PageName", PageName);
                    intent.putExtra("reasonId", rsnid);
                    intent.putExtra("reasonName", "");
                    intent.putExtra("delNumber", inv_no);
                    intent.putExtra("prmId", prm_id);
                    intent.putExtra("delNoteId", SalID);
                    intent.putExtra("retType", "");
                    intent.putExtra("newEQty", newEQty);
                    intent.putExtra("page", "returnHome");
                    intent.putExtra("prn_trn_Id",model.getSal_id()+"0"+prm_id);
                    intent.putExtra("promoItemId", item_id);

                     //intent.putExtra("status",model.getStatus());
                    ((ReturnPromotionPopulateActivity) cContext).startActivityForResult(intent, 1);
//                    }
                }
                else {
                     holder.etCsBbQty.clearFocus();
                     if (holder.etCsBbQty.getText().length() > 0) {
                         if(model.getWeighing_item().equals("Y")){
                             double val = Double.parseDouble(holder.etCsBbQty.getText().toString());
                             if (val > 0) {
                                 holder.ivCsMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                                 val = val - 1;
                                 if (val == 0) {
                                     holder.etCsBbQty.setText("");
                                 } else {
                                     holder.etCsBbQty.setText(String.valueOf(val));
                                 }
                                 isEditing = false;
                                 itemList.get(position).setCase_bb_qty(String.valueOf(val));
                                 notifyItemChanged(position);
                                 listener.PlusPressed(position);
                             }
                         }else{
                             int val = Integer.parseInt(holder.etCsBbQty.getText().toString());
                             if (val > 0) {
                                 holder.ivCsMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                                 val = val - 1;
                                 if (val == 0) {
                                     holder.etCsBbQty.setText("");
                                 } else {
                                     holder.etCsBbQty.setText(String.valueOf(val));
                                 }
                                 isEditing = false;
                                 itemList.get(position).setCase_bb_qty(String.valueOf(val));
                                 notifyItemChanged(position);
//                        listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                                 listener.PlusPressed(position);
                             }
                         }

                     } else {
                         holder.etCsBbQty.setText("");
                         isEditing = false;
                         itemList.get(position).setCase_bb_qty("0");
                         notifyItemChanged(position);
                         //  listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                         listener.PlusPressed(position);
                     }
                 }
            }
        });
        holder.ivPcMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (model.getSpec().equals("Y")) {
                    int Huomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getSal_itm_id(),model.getCase_assign_uomId()));
                    int Luomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getSal_itm_id(),model.getPiece_assign_uomId()));
                    String SalID = ReturnItemsTableAdapter.getSalID(inv_no);
                    Intent intent = new Intent(cContext, BuybackBatchPopulateActivity.class);
                    intent.putExtra("ItemId", model.getSal_itm_id());
                    intent.putExtra("ItemName", model.getItemName());
                    intent.putExtra("spec", model.getSpec());
                    intent.putExtra("weighingItem", model.getWeighing_item());
                    intent.putExtra("reqHuomName", model.getCase_assign_uom());
                    intent.putExtra("reqHuom", model.getCase_assign_uomId());
                    intent.putExtra("reqHQty", model.getCase_sales_qty());
                    intent.putExtra("reqLuomName",  model.getPiece_assign_uom());
                    intent.putExtra("reqLuomId", model.getPiece_assign_uomId());
                    intent.putExtra("reqLQty", model.getPiece_sales_qty());
                    intent.putExtra("reqHuomUPC", Huomupc);
                    intent.putExtra("reqLuomUpc", Luomupc);
                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                    intent.putExtra("PageName", PageName);
                    intent.putExtra("reasonId", rsnid);
                    intent.putExtra("reasonName", "");
                    intent.putExtra("delNumber", inv_no);
                    intent.putExtra("prmId", prm_id);
                    intent.putExtra("delNoteId", SalID);
                    intent.putExtra("retType", "");
                    intent.putExtra("newEQty", newEQty);
                    intent.putExtra("promoItemId", item_id);
                    intent.putExtra("prn_trn_Id",model.getSal_id()+"0"+prm_id);
                    intent.putExtra("page", "returnHome");
                    //intent.putExtra("status",model.getStatus());
                    ((ReturnPromotionPopulateActivity) cContext).startActivityForResult(intent, 1);
//                    }
                }else if (model.getSpec().equals("S")) {
                    int Huomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getSal_itm_id(),model.getCase_assign_uomId()));
                    int Luomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getPrdUomUpc(model.getSal_itm_id(),model.getPiece_assign_uomId()));
                    String SalID = ReturnItemsTableAdapter.getSalID(inv_no);
                    Intent intent = new Intent(cContext, BuyBackSerialActivity.class);
                    intent.putExtra("ItemId", model.getSal_itm_id());
                    intent.putExtra("ItemName", model.getItemName());
                    intent.putExtra("spec", model.getSpec());
                    intent.putExtra("weighingItem", model.getWeighing_item());
                    intent.putExtra("reqHuomName", model.getCase_assign_uom());
                    intent.putExtra("reqHuom", model.getCase_assign_uomId());
                    intent.putExtra("reqHQty", model.getCase_sales_qty());
                    intent.putExtra("reqLuomName",  model.getPiece_assign_uom());
                    intent.putExtra("reqLuomId", model.getPiece_assign_uomId());
                    intent.putExtra("reqLQty", model.getPiece_sales_qty());
                    intent.putExtra("reqHuomUPC", Huomupc);
                    intent.putExtra("reqLuomUpc", Luomupc);
                    intent.putExtra("Index", String.valueOf(model.getIndex()));
                    intent.putExtra("PageName", PageName);
                    intent.putExtra("reasonId", rsnid);
                    intent.putExtra("reasonName", "");
                    intent.putExtra("delNumber", inv_no);
                    intent.putExtra("prmId", prm_id);
                    intent.putExtra("delNoteId", SalID);
                    intent.putExtra("retType", "");
                    intent.putExtra("newEQty", newEQty);
                    intent.putExtra("page", "returnHome");
                    intent.putExtra("prn_trn_Id",model.getSal_id()+"0"+prm_id);
                    intent.putExtra("promoItemId", item_id);
                    //intent.putExtra("status",model.getStatus());
                    ((ReturnPromotionPopulateActivity) cContext).startActivityForResult(intent, 1);
//                    }
                }
                else {
                    holder.etPcBbQty.clearFocus();
                    if (holder.etPcBbQty.getText().length() > 0) {
                        int val = Integer.parseInt(holder.etPcBbQty.getText().toString());
                        if (val > 0) {
                            holder.ivPcMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
                            val = val - 1;
                            if (val == 0) {
                                holder.etPcBbQty.setText("");
                            } else {
                                holder.etPcBbQty.setText(String.valueOf(val));
                            }
                            isEditing = false;
                            itemList.get(position).setPiece_bb_qty(String.valueOf(val));
                            notifyItemChanged(position);
                            // listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                            listener.PlusPressed(position);
                        }
                    } else {
                        holder.etPcBbQty.setText("");
                        isEditing = false;
                        itemList.get(position).setPiece_bb_qty("0");
                        notifyItemChanged(position);
                        //  listener.MinusPressed(position, model.getIndex(), holder.etRecQty.getText().toString());
                        listener.PlusPressed(position);
                    }
                }

            }
        });

        if(!holder.etCsBbQty.isFocused()){

            holder.etCsBbQty.removeTextChangedListener(holder.textWatcher);
        }
        holder.etCsBbQty.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                holder.etCsBbQty.getText().clear();
            }
        });
        if(!holder.etPcBbQty.isFocused()){
            holder.etPcBbQty.removeTextChangedListener(holder.textWatcher);
        }
        holder.etPcBbQty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.etPcBbQty.getText().clear();
            }
        });
        holder.etCsBbQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (b){

//                    holder.etCaseQty.getText().clear();
                    holder.textWatcher.updatePosition(position,"case",holder.etCsBbQty,holder.etPcBbQty);
                    holder.etCsBbQty.addTextChangedListener(holder.textWatcher);
                    isEditing = true;
                }else {

                    holder.etCsBbQty.removeTextChangedListener(holder.textWatcher);
                    isEditing = false;
                }

            }
        });
        holder.etPcBbQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                if (b) {
//                        holder.etPieceQty.getText().clear();
                    holder.textWatcher.updatePosition(position, "piece", holder.etCsBbQty,holder.etPcBbQty);
                    holder.etPcBbQty.addTextChangedListener(holder.textWatcher);

                    isEditing = true;
                } else {
                    holder.etPcBbQty.removeTextChangedListener(holder.textWatcher);
                    isEditing = false;
                }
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
        return itemList.size();
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvTotAssQty,tvItemName, tvCsSalesQty,tvPcSalesQty,tvCsQualQty,tvPcQualQty,tvCsAssignQty,tvPcAssignQty,
                tvCsAssQtyUom,tvPcAssQtyUom,tvBatch;
        EditText etCsBbQty,etPcBbQty;
        ImageView ivCsMinus,ivPcMinus,ivCsPlus,ivPcPlus;
        RelativeLayout rlReturnPromotion;
        Spinner spHigherUom, spLowerUom;
        SpinnerAdapterUOM spHigherUomAdapter;
        SpinnerAdapterUOM spLowerUomAdapter;
        LinearLayout llLowerUomView,llHigherUomView;
        private ArrayList<SpinnerDataModelUOM> spHigherUomList = new ArrayList<>();
        private ArrayList<SpinnerDataModelUOM> spLowerUomList = new ArrayList<>();
        public CustomTextWatcher textWatcher;


        TextView tvItemCode,tvCsAssQty,tvPcAssQty;
        Spinner spCs, spPc;

        public ViewHolderItem(@NonNull View itemView, CustomTextWatcher watcher) {
            super(itemView);
            try {
                tvTotAssQty = itemView.findViewById(R.id.tv_tot_val_return_promotion_adapter);
                tvItemName = itemView.findViewById(R.id.tv_item_name_return_promotion_adapter);
                tvCsSalesQty = itemView.findViewById(R.id.tv_cs_val_return_promotion_adapter);
                tvPcSalesQty = itemView.findViewById(R.id.tv_pc_val_return_promotion_adapter);
                // tvCsQualQty = itemView.findViewById(R.id.tv_cs_qual_qty_return_promotion_adapter);
                // tvPcQualQty = itemView.findViewById(R.id.tv_pc_qual_qty_return_promotion_adapter);
                // tvCsAssignQty = itemView.findViewById(R.id.tv_cs_assign_qty_return_promotion_adapter);
                // tvPcAssignQty = itemView.findViewById(R.id.tv_pc_assign_qty_return_promotion_adapter);
                etCsBbQty = itemView.findViewById(R.id.et_cs_bb_qty_return_promotion_adapter);
                etPcBbQty = itemView.findViewById(R.id.et_pc_bb_qty_return_promotion_adapter);
                ivCsMinus = itemView.findViewById(R.id.iv_cs_minus_return_promotion_adapter);
                ivPcMinus = itemView.findViewById(R.id.iv_pc_minus_return_promotion_adapter);
                ivCsPlus = itemView.findViewById(R.id.iv_cs_plus_return_promotion_adapter);
                ivPcPlus = itemView.findViewById(R.id.iv_pc_plus_return_promotion_adapter);
                rlReturnPromotion = itemView.findViewById(R.id.rl_return_promotion_adapter);
                tvBatch = itemView.findViewById(R.id.tv_batch_loadin_details_adapter);

                tvCsAssQtyUom = itemView.findViewById(R.id.tv_cs_return_promotion_adapter);
                tvPcAssQtyUom = itemView.findViewById(R.id.tv_pc_return_promotion_adapter);
                tvItemCode = itemView.findViewById(R.id.tv_item_code_return_promotion_adapter);

                tvCsAssQty = itemView.findViewById(R.id.tv_cs_val_return_promotion_adapter);
                tvPcAssQty = itemView.findViewById(R.id.tv_pc_val_return_promotion_adapter);
                spCs = itemView.findViewById(R.id.sp_cs_return_promotion_adapter);
                spPc = itemView.findViewById(R.id.sp_pc_return_promotion_adapter);

                etCsBbQty.setSelectAllOnFocus(true);
                etPcBbQty.setSelectAllOnFocus(true);
                llHigherUomView = itemView.findViewById(R.id.ll_cs_return_promotion_adapter);
                llLowerUomView = itemView.findViewById(R.id.ll_pc_return_promotion_adapter);


                spHigherUom = itemView.findViewById(R.id.sp_cs_return_promotion_adapter);
                spLowerUom = itemView.findViewById(R.id.sp_pc_return_promotion_adapter);
                spHigherUom.setFocusableInTouchMode(true);
                spLowerUom.setFocusableInTouchMode(true);


                this.textWatcher = watcher;

                spHigherUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent, View view, int spPosition, long id) {

                        if (higher) {
                            higher = false;
                            itemList.get(getAbsoluteAdapterPosition()).setSelectedHigherUom(spHigherUomList.get(spPosition).getUomID());
                            itemList.get(getAbsoluteAdapterPosition()).setCase_bb_qty("0");
                            itemList.get(getAbsoluteAdapterPosition()).setSelectedLowerUom("0");
                            itemList.get(getAbsoluteAdapterPosition()).setPiece_bb_qty("0");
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
                            itemList.get(getAbsoluteAdapterPosition()).setSelectedLowerUom(spLowerUomList.get(spPosition).getUomID());
                            itemList.get(getAbsoluteAdapterPosition()).setPiece_bb_qty("0");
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
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
            }


        }
    }

    public void updateList(ArrayList<ReturnPromotionDataModel> list) {
        itemList = list;
        notifyDataSetChanged();

    }

    public ArrayList<SpinnerDataModelUOM> getLowerUomList(ArrayList<SpinnerDataModelUOM> uomList, String higherUomUpc) {


        ArrayList<SpinnerDataModelUOM> spList = new ArrayList<>();
        try {
            for (int i = 0; i < uomList.size(); i++) {
                if (Integer.parseInt(uomList.get(i).getUpc()) < Integer.parseInt(higherUomUpc)) {
                    spList.add(uomList.get(i));
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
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

    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private int listPosition;
        long delay = 1000;
        private String tvFlag;
        long last_text_edit_time = 0;
        String strText = "";
        Handler handler = new Handler();
        private TextView tvTotal;
        private EditText etPieceQty,etCaseQty;


        public void updatePosition(int position,String tvFlag,EditText etCaseQty,EditText etPieceQty) {
            this.position = position;
            this.listPosition = listPosition;
            this.tvFlag = tvFlag;
            this.tvTotal = tvTotal;
            this.etCaseQty = etCaseQty;
            this.etPieceQty = etPieceQty;


        }

        @Override
        public void afterTextChanged(Editable s) {
          try{
            if(isEditing) {
                strText = s.toString().trim();
                int totUnit =0;
                //(Integer.parseInt(promotionReview.get(position).getCaseVanStock()) * Integer.parseInt(item_list.get(position).getUpc())) +
                //Integer.parseInt(promotionReview.get(position).getPieceVanStock());

                if (tvFlag.equals("case")) {
                    itemList.get(position).setCase_bb_qty(strText);
                    if (itemList.get(position).getCase_bb_qty().equals("")) {
                        itemList.get(position).setCase_bb_qty("0");
                        listener.PlusPressed(position);
                    }
                    else if (Integer.parseInt(itemList.get(position).getCase_bb_qty()) > 0) {

                        listener.PlusPressed(position);

                    }
                    else {
                        listener.PlusPressed(position);
                    }
                }

                else {
                    itemList.get(position).setPiece_bb_qty(strText);

                    if (itemList.get(position).getPiece_bb_qty().equals("")) {
                        itemList.get(position).setPiece_bb_qty("0");
                        listener.PlusPressed(position);
                    }
                    else if (Double.parseDouble(itemList.get(position).getCase_bb_qty()) > 0) {
                        listener.PlusPressed(position);
                    }

                    else
                    {
                        listener.PlusPressed(position);
                    }

                }
            }
//
            /*
            Double total = (Double.parseDouble(promotionReview.get(position).getCaseQty()) * Double.parseDouble(promotionReview.get(position).getCasePrice())) +
                    (Double.parseDouble(promotionReview.get(position).getPieceQty()) * Double.parseDouble(promotionReview.get(position).getPiecePrice()));
            promotionReview.get(position).setLineTotal(String.valueOf(total));
            tvTotal.setText(String.format("%.2f",total));
            int orderedQty = ((Integer.parseInt(promotionReview.get(position).getUpc()) * Integer.parseInt(promotionReview.get(position).getCaseQty())) + Integer.parseInt(item_list.get(position).getPieceQty()));
            promotionReview.get(position).setOdd_TotalQty(String.valueOf(orderedQty));

             */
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

        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {

        }

        private  Runnable input_finish_checker = new Runnable() {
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