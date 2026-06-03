package com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchTotal;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class InvReconfirmBatchDetailAdapter extends RecyclerView.Adapter<InvReconfirmBatchDetailAdapter.ViewHolderCustomer> implements CustomAlertDialog.OnAlertButtonClickListeners {


    private Context cContext;
    private ArrayList<BatchArrayList> batch_list;

    BatchTotal totListener;
    String uomId, ItemID, spec;


    public InvReconfirmBatchDetailAdapter(Context cContext, ArrayList<BatchArrayList> batch_list, String ItemID, String spec) {
        this.cContext = cContext;
        this.batch_list = batch_list;
        this.ItemID = ItemID;
        this.spec = spec;

    }

    @Override
    public ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.inv_reconfirmation_batch_detail_adapter, parent, false);
        return new ViewHolderCustomer(view);
    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(@NonNull ViewHolderCustomer holder, int position) {
        try {

            final BatchArrayList model = batch_list.get(position);

            uomId = RouteItemsTableAdapter.getBaseUom(ItemID);


            holder.tvBatchDate.setText(model.getBatchNumber());
            holder.tvBatchCode.setText(model.getBatch_Date());

            if (LoginSharedPref.getIsSystemStkEnable().equals("Y")) {
                holder.tvUomQty.setVisibility(View.VISIBLE);
                holder.etAdjQty.setVisibility(View.VISIBLE);
                holder.tvUomQty.setText(model.getBatchQty());
                holder.etAdjQty.setText((model.getAdjQty()));

            }
            if (spec.equals("S")) {
                holder.etAdjQty.setVisibility(View.INVISIBLE);
                holder.tvUomQty.setVisibility(View.INVISIBLE);
                holder.etLiQty.setVisibility(View.INVISIBLE);
                holder.tvUom.setVisibility(View.INVISIBLE);
            }
            holder.tvUom.setText(ItemsUOMTableAdapter.getSingleUomName(uomId));
            holder.etLiQty.setText((model.getPhy_stk()));

//        holder.rlLiPlus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                holder.rlLiPlus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                holder.etLiQty.clearFocus();
//                if (holder.etLiQty.getText().length() > 0) {
////                    if (Integer.parseInt(model.getBatchQty()) > Integer.parseInt(holder.etLiQty.getText().toString())) {
//
//                    int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                    val = val + 1;
//                    holder.etLiQty.setText(String.valueOf(val));
//                    int Value = Integer.parseInt(model.getBatchQty()) - val;
//                    holder.etAdjQty.setText(String.valueOf(Value));
//                    batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
//                    batch_list.get(position).setPhy_stk(holder.etLiQty.getText().toString());
//                    isEditing = false;
//                    totListener.updateTotal();
//                    upDatePhyStock(ItemID,batch_list.get(position).getBatchNumber(),batch_list.get(position).getPhy_stk(),batch_list.get(position).getAdjQty());
////                   // N
////                    }
//                } else {
//                    holder.etLiQty.setText(String.valueOf(0));
//                }
//
//            }
//        });

//        holder.rlLiMinus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                {
//                    holder.rlLiMinus.startAnimation(AnimationUtils.loadAnimation(cContext, R.anim.anim_item));
//                    holder.etLiQty.clearFocus();
//                    if (!holder.etLiQty.getText().toString().equals("")) {
//                        if (Integer.parseInt(holder.etLiQty.getText().toString()) != 0) {
//                            int val = Integer.parseInt(holder.etLiQty.getText().toString());
//                            val = val - 1;
//                            if (val > 0) {
//                                val = val;
//                            } else {
//                                val = 0;
//                            }
//                            holder.etLiQty.setText(String.valueOf(val));
//                            int Value = Integer.parseInt(model.getBatchQty()) - val;
//                            holder.etAdjQty.setText(String.valueOf(Value));
//
//                            batch_list.get(position).setAdjQty(holder.etAdjQty.getText().toString());
//                            batch_list.get(position).setPhy_stk(holder.etLiQty.getText().toString());
//                            isEditing = false;
//                            totListener.updateTotal();
//                            upDatePhyStock(ItemID,batch_list.get(position).getBatchNumber(),batch_list.get(position).getPhy_stk(),batch_list.get(position).getAdjQty());
//
//                        }
//                    }
//
//
//
//                }
//            }
//        });


//        holder.etLiQty.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                holder.etLiQty.getText().clear();
//
//            }
//        });

//        holder.etLiQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
//            @Override
//            public void onFocusChange(View view, boolean b) {
//                if (b) {
//                    //if(Integer.parseInt(holder.etHUom.getText().toString().trim()) < Integer.parseInt(model.getHQty()))
//                    {
//                        holder.textWatcher.updatePosition(position, "liQty", model.getIndex(), holder.etLiQty, holder.tvUomQty, holder.etAdjQty);
//                        holder.etLiQty.addTextChangedListener(holder.textWatcher);
//                        isEditing = true;
//                    }
//                } else {
//                    holder.etLiQty.removeTextChangedListener(holder.textWatcher);
//                    isEditing = false;
//                }
//            }
//        });
//        holder.etAdjQty.setSelection(holder.etAdjQty.getText().length());
//        holder.etLiQty.setSelection(holder.etLiQty.getText().length());
////
        }catch (Exception e)
        {
            e.printStackTrace();
        }

    }

    @Override
    public int getItemCount() {
        return batch_list.size();
    }

    public boolean isNumberValid(String number) {

        return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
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
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        TextView tvBatchCode;

        TextView tvBatchDate, etLiQty;
        TextView tvUom;
        TextView tvUomQty;
        ImageView ivMinus, ivPlus;

        EditText etAdjQty;
        // RelativeLayout rlCustomerItems;
        RelativeLayout rlAdjPlus, rlLiPlus, rlAdjMinus, rlLiMinus;

//        public InvReconfirmBatchDetailAdapter.CustomTextWatcher textWatcher;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            //  rlCustomerItems= itemView.findViewById(R.id.rl_customer_profile_adapter);
            tvBatchCode = itemView.findViewById(R.id.tv_item_name_sales_adapter);
            tvBatchDate = itemView.findViewById(R.id.tv_item_code_sales_adapter);
            ivMinus = itemView.findViewById(R.id.iv_minus_case_sales_adapter1);
            ivPlus = itemView.findViewById(R.id.iv_plus_case_sales_adapter);
            tvUom = itemView.findViewById(R.id.tv_cs_price_sales_adapter);
            tvUomQty = itemView.findViewById(R.id.tv_cs_price_value_return_adapter_adapter);
            rlAdjPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter1);
            rlLiPlus = itemView.findViewById(R.id.rl_plus_case_sales_adapter);
            rlLiMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter1);
            rlAdjMinus = itemView.findViewById(R.id.rl_minus_case_sales_adapter);
            etLiQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter1);
            etAdjQty = itemView.findViewById(R.id.et_adj_csqty_sales_adapter);

//            this.textWatcher = watcher;

        }
    }

    public void updateList(ArrayList<BatchArrayList> list) {
        batch_list = list;
        notifyDataSetChanged();

    }
}
//    public void upDatePhyStock(String ItemID,String BatchNo,String PhyStk,String AdjStk){
//        InvReconfirmBatchTableAdapter.update_Stock_qty(ItemID,BatchNo, PhyStk,AdjStk);
//        //N
//    }

//    public class CustomTextWatcher implements TextWatcher {
//
//        private int position;
//        private int listPosition;
//        long delay = 1000;
//        private String tvFlag;
//        long last_text_edit_time = 0;
//        String strText = "";
////        Handler handler = new Handler();
//        private TextView tvAdjQty;
//        EditText etPieceQty,etLiQty;
//        int etVal;
//
//        public void updatePosition(int position, String tvFlag, int listPosition, EditText etPieceQty, TextView tvAdjQty,EditText etLiQty ) {
//            this.position = position;
//            this.listPosition = listPosition;
//            this.tvFlag = tvFlag;
//            this.tvAdjQty = tvAdjQty;
//            this.etPieceQty = etPieceQty;
//            this.etLiQty = etLiQty;
//
//        }
//
//        @Override
//        public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
//
//        }
//
//        @Override
//        public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
//
//        }
//
//        @Override
//        public void afterTextChanged(Editable editable) {
////            try {
//
//            if (isEditing) {
//
//                strText = editable.toString().trim();
//
//                if (tvFlag.equals("case")) {
//                    batch_list.get(position).setAdjQty(strText);
//                    if (batch_list.get(position).getAdjQty().equals("")) {
//                        batch_list.get(position).setAdjQty("0");
//                        batch_list.get(position).setPhy_stk(batch_list.get(position).getBatchQty());
//                    } else {
//                        if (Integer.parseInt(batch_list.get(position).getAdjQty()) != 0) {
//                            if (Integer.parseInt(batch_list.get(position).getBatchQty()) < Integer.parseInt(batch_list.get(position).getAdjQty())) {
//                                batch_list.get(position).setAdjQty("0");
//                                //tvAdjQty.setText(batch_list.get(position).getAdjQty());
//                                //etPieceQty.setText("0");
//                                batch_list.get(position).setAdjQty("0");
//                                batch_list.get(position).setPhy_stk("0");
//                                etLiQty.setText(batch_list.get(position).getBatchQty());
//                                totListener.updateTotal();
//                                upDatePhyStock(ItemID,batch_list.get(position).getBatchNumber(),batch_list.get(position).getPhy_stk(),batch_list.get(position).getAdjQty());
//
//                            } else if (Integer.parseInt(batch_list.get(position).getBatchQty()) == Integer.parseInt(batch_list.get(position).getAdjQty())) {
//                                batch_list.get(position).setPhy_stk("0");
//                                etLiQty.setText("0");
//                                totListener.updateTotal();
//                                upDatePhyStock(ItemID,batch_list.get(position).getBatchNumber(),batch_list.get(position).getPhy_stk(),batch_list.get(position).getAdjQty());
//
//                            } else if (Integer.parseInt(batch_list.get(position).getBatchQty()) >= Integer.parseInt(batch_list.get(position).getAdjQty())) {
//                                int adjVal = Integer.parseInt(batch_list.get(position).getBatchQty()) - Integer.parseInt(batch_list.get(position).getAdjQty());
//                                //batch_list.get(position).setPhy_stk(Integer.toString(adjVal));
//                                batch_list.get(position).setPhy_stk(String.valueOf(adjVal));
//                                etLiQty.setText(batch_list.get(position).getPhy_stk());
//                                totListener.updateTotal();
//                                upDatePhyStock(ItemID,batch_list.get(position).getBatchNumber(),batch_list.get(position).getPhy_stk(),batch_list.get(position).getAdjQty());
//
//                            }
//                        } else {
//                            // etPieceQty.setText(batch_list.get(position).getAdjQty());
//                            batch_list.get(position).setAdjQty(batch_list.get(position).getAdjQty());
//                            etLiQty.setText(batch_list.get(position).getBatchQty());
//                            notifyItemChanged(position);
//                            totListener.updateTotal();
//                            upDatePhyStock(ItemID,batch_list.get(position).getBatchNumber(),batch_list.get(position).getPhy_stk(),batch_list.get(position).getAdjQty());
//
//                            //tvAdjQty.setText(batch_list.get(position).getHQty());
//                        }
//                    }
//
//                } else {
//
//                    batch_list.get(position).setPhy_stk(strText);
//                    if (batch_list.get(position).getPhy_stk().equals("")) {
//                        batch_list.get(position).setPhy_stk("0");
//                        batch_list.get(position).setAdjQty(batch_list.get(position).getBatchQty());
//                    } else {
//                        if (!isNumberValid(strText)) {
//                            etLiQty.setText("0");
//                            batch_list.get(position).setPhy_stk("0");
//                            notifyItemChanged(position);
//                            totListener.updateTotal();
//                            upDatePhyStock(ItemID,batch_list.get(position).getBatchNumber(),batch_list.get(position).getPhy_stk(),batch_list.get(position).getAdjQty());
//
//                        } else {
//                            if (Integer.parseInt(batch_list.get(position).getPhy_stk()) != 0) {
//                                if (Integer.parseInt(batch_list.get(position).getBatchQty()) < Integer.parseInt(batch_list.get(position).getPhy_stk())) {
//
//                                    int adjVal = Integer.parseInt(batch_list.get(position).getBatchQty()) - Integer.parseInt(batch_list.get(position).getPhy_stk());
//                                    batch_list.get(position).setAdjQty(String.valueOf(adjVal));
//                                    etLiQty.setText(batch_list.get(position).getAdjQty());
//                                    notifyItemChanged(position);
//                                    totListener.updateTotal();
//                                    upDatePhyStock(ItemID,batch_list.get(position).getBatchNumber(),batch_list.get(position).getPhy_stk(),batch_list.get(position).getAdjQty());
//
//                                } else if (Integer.parseInt(batch_list.get(position).getBatchQty()) == Integer.parseInt(batch_list.get(position).getPhy_stk())) {
//                                    batch_list.get(position).setAdjQty("0");
//                                    etLiQty.setText("0");
//                                    notifyItemChanged(position);
//                                    totListener.updateTotal();
//                                    upDatePhyStock(ItemID,batch_list.get(position).getBatchNumber(),batch_list.get(position).getPhy_stk(),batch_list.get(position).getAdjQty());
//
//                                } else if (Integer.parseInt(batch_list.get(position).getBatchQty()) >= Integer.parseInt(batch_list.get(position).getPhy_stk())) {
//                                    int adjVal = Integer.parseInt(batch_list.get(position).getBatchQty()) - Integer.parseInt(batch_list.get(position).getPhy_stk());
//                                    batch_list.get(position).setAdjQty(String.valueOf(adjVal));
//                                    etLiQty.setText(batch_list.get(position).getAdjQty());
//                                    notifyItemChanged(position);
//                                    totListener.updateTotal();
//                                    upDatePhyStock(ItemID,batch_list.get(position).getBatchNumber(),batch_list.get(position).getPhy_stk(),batch_list.get(position).getAdjQty());
//
//                                }
//                            } else {
//                                // etPieceQty.setText(batch_list.get(position).getBatchQty());
//                                batch_list.get(position).setAdjQty(batch_list.get(position).getBatchQty());
//                                etLiQty.setText(batch_list.get(position).getPhy_stk());
//                                notifyItemChanged(position);
//                                totListener.updateTotal();
//                                upDatePhyStock(ItemID,batch_list.get(position).getBatchNumber(),batch_list.get(position).getPhy_stk(),batch_list.get(position).getAdjQty());
//
//                                //tvAdjQty.setText(batch_list.get(position).getHQty());
//                            }
//                        }
//                    }
//
//
//                }
//
//            }
////            }
////            catch (Exception e){
////                showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
////            }
//
//        }
//
//
//        private Runnable input_finish_checker = new Runnable() {
//            public void run() {
//                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
//                    isEditing = false;
//                }
//            }
//        };
//    }
//    public double calculatePicQty() {
//        double Total = 0;
//        for (int i = 0; i < batch_list.size(); i++) {
//
//            Total = Total + Double.parseDouble(batch_list.get(i).getPhy_stk());
//        }
//
//        return Total;
//    }

