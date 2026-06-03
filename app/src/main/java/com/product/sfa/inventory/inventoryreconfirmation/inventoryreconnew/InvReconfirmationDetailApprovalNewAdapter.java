package com.product.sfa.inventory.inventoryreconfirmation.inventoryreconnew;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutListener;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import java.util.ArrayList;
import java.util.Locale;

public class InvReconfirmationDetailApprovalNewAdapter extends RecyclerView.Adapter<InvReconfirmationDetailApprovalNewAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<InvReconfirmDataModel> transfer_Out_List;
    TransferOutListener listener;
    String page;
    Animation fadeInAnimation;


    public InvReconfirmationDetailApprovalNewAdapter(Context cContext, ArrayList<InvReconfirmDataModel> frOrderList, String page){
        this.cContext=cContext;
        this.transfer_Out_List=frOrderList;
        listener = (TransferOutListener) cContext;
        this.page = page ;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
        ItemsUOMTableAdapter.init(cContext);


    }
    @NonNull
    @Override
    public InvReconfirmationDetailApprovalNewAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.inv_reconfirmation_new_adapter, parent, false);
        return new ViewHolderCustomer(view);
    }

    @Override
    public void onBindViewHolder(@NonNull InvReconfirmationDetailApprovalNewAdapter.ViewHolderCustomer holder, int position) {
        final InvReconfirmDataModel model = transfer_Out_List.get(position);

        try {
            holder.tv_ItemName.setText(model.getItemName());
            holder.tvItemCode.setText(model.getItemCode());
            holder.tvSysStkHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCurrStkHUom()));
            holder.tvSysStkLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCurrStkLUom()));

            holder.tvPhyHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getPhyHUom()));
            holder.tvPhyLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getPhyLUom()));

            holder.tvDescHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDescHUom()));
            holder.tvDescLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDescLUom()));
            if(model.getWeighing_item().equals("Y"))
            {
                holder.tvSysStkHUomQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getCurrStkHUomQty())));
                holder.tvSysStkLUomQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getCurrStkLUomQty())));
                holder.tvPhyHUomQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getPhyHQty())));
                holder.tvPhyLUomQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getPhyLQty())));
                holder.tvDescHUomQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getDescHQty())));
                holder.tvDescLUomQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(model.getDescLQty())));

            }else{
                holder.tvSysStkHUomQty.setText(model.getCurrStkHUomQty());
                holder.tvSysStkLUomQty.setText(model.getCurrStkLUomQty());
                holder.tvPhyHUomQty.setText(model.getPhyHQty());
                holder.tvPhyLUomQty.setText(model.getPhyLQty());
                holder.tvDescHUomQty.setText(model.getDescHQty());
                holder.tvDescLUomQty.setText(model.getDescLQty());

            }
            if(!(model.getApproval_status().equals("Approved")||model.getApproval_status().equals("Rejected"))){
                holder.tv_Status.setVisibility(View.VISIBLE);
                holder.tv_StatusData.setVisibility(View.VISIBLE);
                holder.tv_StatusData.setText(cContext.getResources().getString(R.string.approval_pending));
            }else {
                holder.tv_Status.setVisibility(View.VISIBLE);
                holder.tv_StatusData.setVisibility(View.VISIBLE);
                holder.tv_StatusData.setText(model.getApproval_status());
                if(!model.getApproval_status().equals("Rejected"))
                    holder.tv_StatusData.setTextColor(Color.parseColor("#58A753"));
                else
                    holder.tv_StatusData.setTextColor(Color.parseColor("#C55757"));
            }

            if (model.getSpec().equals("Y")){
                holder.tv_Batch.setVisibility(View.VISIBLE);
                holder.tv_Serial.setVisibility(View.GONE);
            }else  if (model.getSpec().equals("S")){
                holder.tv_Serial.setVisibility(View.VISIBLE);
                holder.tv_Batch.setVisibility(View.GONE);
            }
            else{
                holder.tv_Serial.setVisibility(View.GONE);
                holder.tv_Batch.setVisibility(View.GONE);
            }
            if (model.getCurrStkHUomQty().equals("0")) {
                holder.tvSysStkHUom.setText("-");
            }
            if (model.getCurrStkLUomQty().equals("0")) {
                holder.tvSysStkLUom.setText("-");
            }

            if (model.getPhyHQty().equals("0")) {
                holder.tvPhyHUom.setText("-");
            }
            if (model.getPhyLQty().equals("0")) {
                holder.tvPhyLUom.setText("-");
            }

            if (model.getDescHQty().equals("0")) {
                holder.tvDescHUom.setText("-");
            }
            if (model.getDescLQty().equals("0")) {
                holder.tvDescLUom.setText("-");
            }
            if (LoginSharedPref.getIsSystemStkEnable().equals("N")) {
                holder.tvSysStkHUom.setVisibility(View.INVISIBLE);
                holder.tvSysStkLUom.setVisibility(View.INVISIBLE);
                holder.tvSysStkHUomQty.setVisibility(View.INVISIBLE);
                holder.tvSysStkLUomQty.setVisibility(View.INVISIBLE);
                holder.tvDescHUom.setVisibility(View.INVISIBLE);
                holder.tvDescLUom.setVisibility(View.INVISIBLE);
                holder.tvDescHUomQty.setVisibility(View.INVISIBLE);
                holder.tvDescLUomQty.setVisibility(View.INVISIBLE);
                holder.tv_li_qty_label.setVisibility(View.INVISIBLE);
                holder.tv_fin_li_qty_label.setVisibility(View.INVISIBLE);
                holder.view1.setVisibility(View.INVISIBLE);
                holder.view2.setVisibility(View.INVISIBLE);
            }

            if (page.equals("addNew")) {
                holder.rlItemParentLayout.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        holder.rlItemParentLayout.startAnimation(fadeInAnimation);

                        listener.OpenPopup(position, Integer.parseInt(model.getIndex()));
                    }
                });
            } else {

            }

            if ((model.getNewlyAdded().equals("N"))){
                holder.ll_bottom_section.setBackgroundResource(R.drawable.yellow_inv_recnfrm_approval);
            }
            else {
                if(model.getWeighing_item().equals("Y")) {
                    if (LoginSharedPref.getIsSystemStkEnable().equals("N")) {
                        if ((Double.parseDouble(model.getPhyHQty()) == 0 && Double.parseDouble(model.getPhyLQty()) == 0) && (Double.parseDouble(model.getDescHQty()) == 0 && Double.parseDouble(model.getDescLQty()) == 0)) {
                            holder.ll_bottom_section.setBackgroundResource(R.drawable.ash_inv_recnfrm_approval);
                        } else {
                            if ((Double.parseDouble(model.getDescHQty()) < 0) || (Double.parseDouble(model.getDescLQty()) < 0) || (Double.parseDouble(model.getDescHQty()) > 0) || (Double.parseDouble(model.getDescLQty()) > 0)) {
                                holder.ll_bottom_section.setBackgroundResource(R.drawable.green_inv_recnfrm_approval);
                            }
                        }
                    } else {
                        if ((Double.parseDouble(model.getPhyHQty()) == 0 && Double.parseDouble(model.getPhyLQty()) == 0) && (Double.parseDouble(model.getDescHQty()) == 0 && Double.parseDouble(model.getDescLQty()) == 0)) {
                            holder.ll_bottom_section.setBackgroundResource(R.drawable.ash_inv_recnfrm_approval);
                        } else {
                            if ((Double.parseDouble(model.getDescHQty()) < 0) || (Double.parseDouble(model.getDescLQty()) < 0)) {
                                holder.ll_bottom_section.setBackgroundResource(R.drawable.red_inv_revnfrm_approval);
                            } else if ((Double.parseDouble(model.getDescHQty()) > 0) || (Double.parseDouble(model.getDescLQty()) > 0)) {
                                holder.ll_bottom_section.setBackgroundResource(R.drawable.yellow_inv_recnfrm_approval);
                            } else {
                                holder.ll_bottom_section.setBackgroundResource(R.drawable.green_inv_recnfrm_approval);
                            }
                        }

                    }
                }
                else{
                    if (LoginSharedPref.getIsSystemStkEnable().equals("N")) {
                        if ((Integer.parseInt(model.getPhyHQty()) == 0 && Integer.parseInt(model.getPhyLQty()) == 0) && (Integer.parseInt(model.getDescHQty()) == 0 && Integer.parseInt(model.getDescLQty()) == 0)) {
                            holder.ll_bottom_section.setBackgroundResource(R.drawable.ash_inv_recnfrm_approval);
                        } else {
                            if ((Integer.parseInt(model.getDescHQty()) < 0) || (Integer.parseInt(model.getDescLQty()) < 0) || (Integer.parseInt(model.getDescHQty()) > 0) || (Integer.parseInt(model.getDescLQty()) > 0)) {
                                holder.ll_bottom_section.setBackgroundResource(R.drawable.green_inv_recnfrm_approval);
                            }
                        }
                    } else {
                        if ((Integer.parseInt(model.getPhyHQty()) == 0 && Integer.parseInt(model.getPhyLQty()) == 0) && (Integer.parseInt(model.getDescHQty()) == 0 && Integer.parseInt(model.getDescLQty()) == 0)) {
                            holder.ll_bottom_section.setBackgroundResource(R.drawable.ash_inv_recnfrm_approval);
                        } else {
                            if ((Integer.parseInt(model.getDescHQty()) < 0) || (Integer.parseInt(model.getDescLQty()) < 0)) {
                                holder.ll_bottom_section.setBackgroundResource(R.drawable.red_inv_revnfrm_approval);
                            } else if ((Integer.parseInt(model.getDescHQty()) > 0) || (Integer.parseInt(model.getDescLQty()) > 0)) {
                                holder.ll_bottom_section.setBackgroundResource(R.drawable.yellow_inv_recnfrm_approval);
                            } else {
                                holder.ll_bottom_section.setBackgroundResource(R.drawable.green_inv_recnfrm_approval);
                            }
                        }

                    }

                }
            }
        } catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");

        }
    }

    @Override
    public int getItemCount() {
        return transfer_Out_List.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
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

    public class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tv_ItemName, tvItemCode,tv_Batch,  tv_Serial , tvSysStkHUom, tvSysStkLUom, tvSysStkHUomQty, tvSysStkLUomQty,
                tvPhyHUom, tvPhyLUom, tvPhyHUomQty, tvPhyLUomQty,
                tvDescHUom, tvDescLUom, tvDescHUomQty, tvDescLUomQty,tv_Status,tv_StatusData,tv_fin_li_qty_label,tv_li_qty_label;
        RelativeLayout rlItemParentLayout;
        LinearLayout ll_bottom_section;
        View view1,view2;


        public ViewHolderCustomer(@org.checkerframework.checker.nullness.qual.NonNull View itemView) {

            super(itemView);
            tv_Status = itemView.findViewById(R.id.tv_Status);
            tv_StatusData = itemView.findViewById(R.id.tv_StatusData);
            tv_ItemName = itemView.findViewById(R.id.tv_item_name_transfer_out_adapter);
            tvItemCode = itemView.findViewById(R.id.tv_item_code_transfer_out_adapter);
            tvSysStkHUom = itemView.findViewById(R.id.tv_cs_transfer_out_adapter);
            tvSysStkLUom = itemView.findViewById(R.id.tv_pc_currnt_transfer_out_adapter);
            tvSysStkHUomQty = itemView.findViewById(R.id.tv_cs_qty_transfer_out_adapter);
            tvSysStkLUomQty = itemView.findViewById(R.id.tv_pc_currnt_qty_transfer_out_adapter);
            tvPhyHUom = itemView.findViewById(R.id.tv_cs_trn_transfer_out_adapter);
            tvPhyLUom = itemView.findViewById(R.id.tv_pc_trn_transfer_out_adapter);
            tvPhyHUomQty = itemView.findViewById(R.id.tv_cs_trn_qty_transfer_out_adapter);
            tvPhyLUomQty = itemView.findViewById(R.id.tv_pc_trn_qty_transfer_out_adapter);
            tvDescHUom = itemView.findViewById(R.id.tv_cs_bal_transfer_out_adapter);
            tvDescLUom = itemView.findViewById(R.id.tv_pc_bal_transfer_out_adapter);
            tvDescHUomQty = itemView.findViewById(R.id.tv_cs_bal_qty_transfer_out_adapter);
            tvDescLUomQty = itemView.findViewById(R.id.tv_pc_bal_qty_transfer_out_adapter);
            rlItemParentLayout = itemView.findViewById(R.id.rl_transfer_out_adapter_parent);
            tv_Batch = itemView.findViewById(R.id.tv_batch_serial_loadin_details_adapter);
            tv_Serial = itemView.findViewById(R.id.tv_serial_loadin_details_adapter);
            ll_bottom_section = itemView.findViewById(R.id.ll_bottom_section);
            tv_li_qty_label = itemView.findViewById(R.id.tv_li_qty_label);
            tv_fin_li_qty_label = itemView.findViewById(R.id.tv_fin_li_qty_label);
            view1 = itemView.findViewById(R.id.view1);
            view2 = itemView.findViewById(R.id.view2);

            tvSysStkHUomQty.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvSysStkLUomQty.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvPhyHUomQty.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvPhyLUomQty.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvDescHUomQty.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvDescLUomQty.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getPriceQtyFont()[FontSharedPref.getPriceQtyFont()]));
            tvItemCode.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getItemCodeFont()[FontSharedPref.getItemCodeFont()]));
            tv_ItemName.setTextSize(cContext.getResources().getDimensionPixelSize(Variables.getItemNameFont()[FontSharedPref.getItemNameFont()]));

        }

    }
    public void updateList(ArrayList<InvReconfirmDataModel> list) {
        transfer_Out_List = list;
        notifyDataSetChanged();
    }
}
