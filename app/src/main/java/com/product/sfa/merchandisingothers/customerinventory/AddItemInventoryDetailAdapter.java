package com.product.sfa.merchandisingothers.customerinventory;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.app.DatePickerDialog;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.chauthai.swipereveallayout.SwipeRevealLayout;
import com.chauthai.swipereveallayout.ViewBinderHelper;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.inventory.InventoryProductDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

public class AddItemInventoryDetailAdapter extends RecyclerView.Adapter<AddItemInventoryDetailAdapter.ViewHolderItem> {

    public final ViewBinderHelper viewBinderHelper = new ViewBinderHelper();
    final Calendar myCalendar = Calendar.getInstance();
    String IsPCorCs = "";
    Boolean isTextEdit = false;
    int csQty = 0;
    AddItemInventoryListener addItemInventoryListener;
    private Context cContext;
    private ArrayList<InventoryProductDataModel> orderList;
    String fromPage;


    public AddItemInventoryDetailAdapter(Context cContext, ArrayList<InventoryProductDataModel> orderList, String fromPage, String csQty, AddItemInventoryListener addItemInventoryListener) {
        this.cContext = cContext;
        this.orderList = orderList;
        this.fromPage = fromPage;
        this.csQty = Integer.parseInt(csQty);

        this.addItemInventoryListener = addItemInventoryListener;
    }
    @Override
    public AddItemInventoryDetailAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.add_item_inventory_detail_adapter, parent, false);
        return new AddItemInventoryDetailAdapter.ViewHolderItem(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(AddItemInventoryDetailAdapter.@NonNull ViewHolderItem holder, int position) {

        InventoryProductDataModel model = orderList.get(position);
        holder.etBatch.clearFocus();
        holder.tvDate.setText(model.getExp_date());
        holder.etQuantity.setText(model.getCase_qty());
        holder.etBatch.setText(model.getBatch_code());

        if(fromPage.equals("ah")){
            holder.etQuantity.setEnabled(false);
            holder.etBatch.setEnabled(false);
            holder.cvDate.setEnabled(false);
            holder.ivPlus.setVisibility(View.INVISIBLE);
            holder.ivMinus.setVisibility(View.INVISIBLE);
            holder.swipeRevealLayout.setLockDrag(true);
            viewBinderHelper.lockSwipe(String.valueOf(position));
        }

        DatePickerDialog.OnDateSetListener date = (view, year, monthOfYear, dayOfMonth) -> {

            myCalendar.set(Calendar.YEAR, year);
            myCalendar.set(Calendar.MONTH, monthOfYear);
            myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            String myFormat = "dd/MM/yy"; //In which you need put here
            SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);

            holder.tvDate.setText(sdf.format(myCalendar.getTime()));
            model.setExp_date(sdf.format(myCalendar.getTime()));
        };

        holder.cvDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new DatePickerDialog(cContext, date, myCalendar
                        .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                        myCalendar.get(Calendar.DAY_OF_MONTH)).show();
            }
        });
        holder.ivPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.etQuantity.clearFocus();
                holder.etQuantity.clearFocus();
                holder.etBatch.clearFocus();

                int quantity = Integer.parseInt(holder.etQuantity.getText().toString().isEmpty() ? "0" : holder.etQuantity.getText().toString());
                if (quantity < csQty && getTotalQtnty() < csQty) {
                    model.setCase_qty(String.valueOf(quantity + 1));
                    holder.etQuantity.setText(String.valueOf(quantity + 1));
                    notifyItemChanged(position);
                }

                addItemInventoryListener.onDisableAddItem(quantity >= csQty || getTotalQtnty() >= csQty);

//                if (holder.etQuantity.getText().toString().length() != 0) {
//                    int value = Integer.parseInt(holder.etQuantity.getText().toString());
//                    if(value < (Integer.parseInt(text))) {
//                        value = value + 1;
//                        model.setCase_qty(String.valueOf(value));
//                        notifyItemChanged(position);
//                    }
//                }
////                else {
////                    model.setCase_qty("1");

////                }
            }
        });
        holder.ivMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                holder.etQuantity.clearFocus();
                holder.etQuantity.clearFocus();
                holder.etBatch.clearFocus();
                int quantity = Integer.parseInt(holder.etQuantity.getText().toString().isEmpty() ? "0" : holder.etQuantity.getText().toString());
                if (quantity > 0) {
                    model.setCase_qty(String.valueOf(quantity - 1));
                    holder.etQuantity.setText(String.valueOf(quantity - 1));
                    notifyItemChanged(position);

                }
                addItemInventoryListener.onDisableAddItem(quantity >= csQty || getTotalQtnty() >= csQty);

            }
        });

        CustomTextWatcher customTextWatcher = new CustomTextWatcher(new CustomTextWatcherListener() {
            @Override
            public void onCSQntEdit(String qnty) {
                try {
                    int quantity = Integer.parseInt(qnty.isEmpty() ? "0" : qnty);

//                    addItemInventoryListener.onDisableAddItem((orderList.size()>1 && csQty < getTotalQtnty()) &&(orderList.size()>1 && csQty < getTotalQtnty()));
                    model.setCase_qty(qnty);
                    //1 : quantity less than zeo    set zero

                    // 2: quantity greater than cs set cs

                    // 3 : total quantity sum of list gr cs set remain value set

                    if (quantity < 0) {
                        model.setCase_qty("0");
                        holder.etQuantity.setText("0");
                    } else if (orderList.size() < 2 && quantity > csQty) {
                        model.setCase_qty(String.valueOf(csQty));
                        holder.etQuantity.setText(String.valueOf(csQty));
                        holder.etQuantity.setSelection(String.valueOf(csQty).length());

                    } else if (orderList.size() > 1 && csQty < getTotalQtnty()) {
                        int total = 0;
                        for (int i = 0; i < orderList.size() - 1; i++) {
                            total += Integer.parseInt(orderList.get(i).getCase_qty());
                        }
                        int remain = Math.abs(csQty - total);
                        model.setCase_qty(String.valueOf(remain));
                        holder.etQuantity.setText(String.valueOf(remain));
                        holder.etQuantity.setSelection(String.valueOf(remain).length());


                    }

                    addItemInventoryListener.onDisableAddItem(csQty <= getTotalQtnty());

//                  notifyItemChanged(position);
                } catch (Exception e) {
                    Log.e("Exception + Textwatcher", e.getMessage());
                }

            }

            @Override
            public void onBatchEdit(String batch) {
                if (!batch.trim().isEmpty()) {
                    model.setBatch_code(batch);
                    //      orderList.get(position).setBatch_code(batch);
                }

            }
        });

        holder.etQuantity.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                isTextEdit = b;
                if (b) {
                    IsPCorCs = "cs";
                    holder.etQuantity.setText("");
                    holder.etQuantity.addTextChangedListener(customTextWatcher);
                } else {
                    holder.etQuantity.removeTextChangedListener(customTextWatcher);
                }
            }
        });
        holder.etBatch.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean b) {
                isTextEdit = b;
                if (b) {
                    IsPCorCs = "bc";
                    holder.etBatch.setText("");
                    holder.etBatch.addTextChangedListener(customTextWatcher);
                } else {
                    holder.etBatch.removeTextChangedListener(customTextWatcher);
                }
            }
        });

        viewBinderHelper.bind(holder.swipeRevealLayout, String.valueOf(position));
        viewBinderHelper.closeLayout(String.valueOf(position));
        viewBinderHelper.setOpenOnlyOne(true);
        holder.deleteLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                orderList.remove(position);
                notifyDataSetChanged();
            }
        });

    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }


    public ArrayList<InventoryProductDataModel> getList() {
        return orderList;
    }

    private int getTotalQtnty() {
        int total = 0;

        for (InventoryProductDataModel inventoryDataModel : orderList) {
            total += Integer.parseInt(inventoryDataModel.getCase_qty().isEmpty() ? "0" : inventoryDataModel.getCase_qty());
        }
        return total;

    }

    public interface AddItemInventoryListener {
        public void onDisableAddItem(boolean isDisable);

    }

    interface CustomTextWatcherListener {
        public void onCSQntEdit(String qnty);

       public void onBatchEdit(String batch);
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        public CustomTextWatcher textWatcher;
        TextView tvDate;
        EditText etBatch, etQuantity;
        ImageView ivPlus, ivMinus;
        CardView cvExpDate, cvBatchCode, cvQuantity, cvDate;
        SwipeRevealLayout swipeRevealLayout;
        RelativeLayout deleteLayout;

        public ViewHolderItem(@NonNull View itemView) {
            super(itemView);
            tvDate = itemView.findViewById(R.id.exp_date_add_item_inventory_adapter);
            etBatch = itemView.findViewById(R.id.et_higher_batchcode_add_item_inventory_adapter);
            ivPlus = itemView.findViewById(R.id.iv_higher_Plus_batchcode_add_item_inventory_adapter);
            ivMinus = itemView.findViewById(R.id.iv_higher_minus_batchcode_add_item_inventory_adapter);
            deleteLayout = itemView.findViewById(R.id.rel_delete_inv);
            cvDate = itemView.findViewById(R.id.cv_expiry_Date_add_item_inventory_adapter);
            deleteLayout = itemView.findViewById(R.id.rel_delete_inv);
            swipeRevealLayout = itemView.findViewById(R.id.sl_swipe_layout_inv);
            etQuantity = itemView.findViewById(R.id.et_Higher_inv_qty_add_item_inventory_adapter);
        }


    }

    public class CustomTextWatcher implements TextWatcher {
        CustomTextWatcherListener customTextWatcherListener;
        private int position;

        CustomTextWatcher(CustomTextWatcherListener customTextWatcherListener) {

            this.customTextWatcherListener = customTextWatcherListener;
        }

        public void updatePosition(int position) {
            this.position = position;
        }

        @Override
        public void afterTextChanged(Editable s) {
            if (isTextEdit) {
                if (IsPCorCs.equals("cs")) {
                    this.customTextWatcherListener.onCSQntEdit(s.toString());
                } else {
                    this.customTextWatcherListener.onBatchEdit(s.toString());
                }
//                if (!s.toString().trim().isEmpty()) {
//                    if (IsPCorCs.equals("cs")) {
//                        orderList.get(position).setCase_qty(s.toString().trim());
//                    } else if (IsPCorCs.equals("bc")) {
//                        orderList.get(position).setBatch_code(s.toString().trim());
//                    }
//                } else {
//                    if (IsPCorCs.equals("cs")) {
//                        int quantity = Integer.parseInt(s.toString().isEmpty() ? "0" : s.toString());
//                        if()
//                        orderList.get(position).setCase_qty(s.toString());
//                    }
//                }
            }

        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {

        }
    }
}
