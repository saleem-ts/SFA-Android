package com.product.sfa.inventory.inventoryreconfirmation.Approval;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutListener;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.fontsettings.FontSharedPref;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class InvReconfirmationDetailApprovalAdapter extends RecyclerView.Adapter<InvReconfirmationDetailApprovalAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners{
    private Context cContext;
    private ArrayList<InvReconfirmDataModel> transfer_Out_List;
    TransferOutListener listener;
    String page;
    Animation fadeInAnimation;


    public InvReconfirmationDetailApprovalAdapter(Context cContext, ArrayList<InvReconfirmDataModel> frOrderList, String page){
        this.cContext=cContext;
        this.transfer_Out_List=frOrderList;
        listener = (TransferOutListener) cContext;
        this.page = page ;
        fadeInAnimation = AnimationUtils.loadAnimation(cContext, R.anim.dim_and_restore);
        ItemsUOMTableAdapter.init(cContext);


    }

    @NonNull
    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.inv_reconfirmation_adapter, parent, false);
        return new ViewHolderCustomer(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        final InvReconfirmDataModel model = transfer_Out_List.get(position);

        try {
            holder.tv_ItemName.setText(model.getItemName());
            holder.tvItemCode.setText(model.getItemCode());
            holder.tvSysStkHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCurrStkHUom()));
            holder.tvSysStkHUomQty.setText(model.getCurrStkHUomQty());
            holder.tvSysStkLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getCurrStkLUom()));
            holder.tvSysStkLUomQty.setText(model.getCurrStkLUomQty());

            holder.tvPhyHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getPhyHUom()));
            holder.tvPhyLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getPhyLUom()));
            holder.tvPhyHUomQty.setText(model.getPhyHQty());
            holder.tvPhyLUomQty.setText(model.getPhyLQty());

            holder.tvDescHUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDescHUom()));
            holder.tvDescLUom.setText(ItemsUOMTableAdapter.getSingleUomName(model.getDescLUom()));
            holder.tvDescHUomQty.setText(model.getDescHQty());
            holder.tvDescLUomQty.setText(model.getDescLQty());
            if(model.getApproval_status().equals("0")||model.getApproval_status().equals("0")){
                holder.tv_Status.setVisibility(View.INVISIBLE);
                holder.tv_StatusData.setText(model.getApproval_status());
            }else {
                holder.tv_Status.setVisibility(View.VISIBLE);
                holder.tv_StatusData.setText(model.getApproval_status());
                if(!model.getApproval_status().equals("Rejected"))
                holder.tv_StatusData.setTextColor(Color.parseColor("#58A753"));
                else
                holder.tv_StatusData.setTextColor(Color.parseColor("#C55757"));
            }


        if (model.getSpec().equals("Y")){

            holder.tv_Batch.setVisibility(View.VISIBLE);
            holder.tv_Batch.setText(R.string.batch);
            holder.tv_Batch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_bg));

        }
        else if(model.getSpec().equals("S")){
            holder.tv_Batch.setVisibility(View.VISIBLE);
            holder.tv_Batch.setText(R.string.serial);
            holder.tv_Batch.setBackground(cContext.getResources().getDrawable(R.drawable.batch_serial));
        }
        else {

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
            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#D5DCEB"));
        }
        else {
            if(model.getWeighing_item().equals("Y")) {
                if (LoginSharedPref.getIsSystemStkEnable().equals("N")) {
                    if ((Double.parseDouble(model.getPhyHQty()) == 0 && Double.parseDouble(model.getPhyLQty()) == 0) && (Double.parseDouble(model.getDescHQty()) == 0 && Double.parseDouble(model.getDescLQty()) == 0)) {
                        holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ffffff"));
                    } else {
                        if ((Double.parseDouble(model.getDescHQty()) < 0) || (Double.parseDouble(model.getDescLQty()) < 0) || (Double.parseDouble(model.getDescHQty()) > 0) || (Double.parseDouble(model.getDescLQty()) > 0)) {
                            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#D5F3D5"));
                        }
                    }
                } else {
                    if ((Double.parseDouble(model.getPhyHQty()) == 0 && Double.parseDouble(model.getPhyLQty()) == 0) && (Double.parseDouble(model.getDescHQty()) == 0 && Double.parseDouble(model.getDescLQty()) == 0)) {
                        holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ffffff"));
                    } else {
                        if ((Double.parseDouble(model.getDescHQty()) < 0) || (Double.parseDouble(model.getDescLQty()) < 0)) {
                            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#E9D6D6"));
                        } else if ((Double.parseDouble(model.getDescHQty()) > 0) || (Double.parseDouble(model.getDescLQty()) > 0)) {
                            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#FFFED6"));
                        } else {
                            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#D5EDD1"));
                        }
                    }
                }
            }

            else{
                if (LoginSharedPref.getIsSystemStkEnable().equals("N")) {
                    if ((Integer.parseInt(model.getPhyHQty()) == 0 && Integer.parseInt(model.getPhyLQty()) == 0) && (Integer.parseInt(model.getDescHQty()) == 0 && Integer.parseInt(model.getDescLQty()) == 0)) {
                        holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ffffff"));
                    } else {
                        if ((Integer.parseInt(model.getDescHQty()) < 0) || (Integer.parseInt(model.getDescLQty()) < 0) || (Integer.parseInt(model.getDescHQty()) > 0) || (Integer.parseInt(model.getDescLQty()) > 0)) {
                            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#D5F3D5"));
                        }
                    }
                } else {
                    if ((Integer.parseInt(model.getPhyHQty()) == 0 && Integer.parseInt(model.getPhyLQty()) == 0) && (Integer.parseInt(model.getDescHQty()) == 0 && Integer.parseInt(model.getDescLQty()) == 0)) {
                        holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#ffffff"));
                    } else {
                        if ((Integer.parseInt(model.getDescHQty()) < 0) || (Integer.parseInt(model.getDescLQty()) < 0)) {
                            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#E9D6D6"));
                        } else if ((Integer.parseInt(model.getDescHQty()) > 0) || (Integer.parseInt(model.getDescLQty()) > 0)) {
                            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#FFFED6"));
                        } else {
                            holder.rlItemParentLayout.setBackgroundColor(Color.parseColor("#D5EDD1"));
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

        TextView tv_ItemName, tvItemCode,tv_Batch, tvSysStkHUom, tvSysStkLUom, tvSysStkHUomQty, tvSysStkLUomQty,
                tvPhyHUom, tvPhyLUom, tvPhyHUomQty, tvPhyLUomQty,
                tvDescHUom, tvDescLUom, tvDescHUomQty, tvDescLUomQty,tv_Status,tv_StatusData;
        RelativeLayout rlItemParentLayout;


        public ViewHolderCustomer(@NonNull View itemView) {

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
