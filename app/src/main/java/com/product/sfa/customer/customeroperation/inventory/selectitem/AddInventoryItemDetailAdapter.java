package com.product.sfa.customer.customeroperation.inventory.selectitem;

import android.app.DatePickerDialog;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.chauthai.swipereveallayout.SwipeRevealLayout;
import com.chauthai.swipereveallayout.ViewBinderHelper;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.inventory.InventoryProductDataModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

public class AddInventoryItemDetailAdapter extends RecyclerView.Adapter<AddInventoryItemDetailAdapter.ViewHolderItem> {
    final Calendar myCalendar = Calendar.getInstance();
    private Context cContext;
    private ArrayList<InventoryProductDataModel> orderList;
    String IsPCorCs = "";
    Boolean isTextEdit = false;

    public final ViewBinderHelper viewBinderHelper = new ViewBinderHelper();
    public AddInventoryItemDetailAdapter(Context cContext, ArrayList<InventoryProductDataModel> orderList) {
        this.cContext = cContext;
        this.orderList = orderList;
    }

    @Override
    public AddInventoryItemDetailAdapter.ViewHolderItem onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_add_inv_item_detail, parent, false);
        return new AddInventoryItemDetailAdapter.ViewHolderItem(view, new CustomTextWatcher());


    }


    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @Override
    public void onBindViewHolder(AddInventoryItemDetailAdapter.@NonNull ViewHolderItem holder, int position) {
        try {
            InventoryProductDataModel model = orderList.get(position);
            holder.etBatch.clearFocus();
            holder.tvDate.setText(model.getExp_date());
            holder.etCase.setText(model.getCase_qty());
            holder.etPiece.setText(model.getPieces_qty());
            holder.etBatch.setText(model.getBatch_code());

            DatePickerDialog.OnDateSetListener date = (view, year, monthOfYear, dayOfMonth) -> {

                myCalendar.set(Calendar.YEAR, year);
                myCalendar.set(Calendar.MONTH, monthOfYear);
                myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                String myFormat = "dd/MM/yy"; //In which you need put here
                SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);

                holder.tvDate.setText(sdf.format(myCalendar.getTime()));
                model.setExp_date(sdf.format(myCalendar.getTime()));
            };
//        holder.tvDate.setOnClickListener(v -> new DatePickerDialog(cContext, date, myCalendar
//                .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
//                myCalendar.get(Calendar.DAY_OF_MONTH)).show());
            holder.cvDate.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    new DatePickerDialog(cContext, date, myCalendar
                            .get(Calendar.YEAR), myCalendar.get(Calendar.MONTH),
                            myCalendar.get(Calendar.DAY_OF_MONTH)).show();
                }
            });
            holder.csPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.etCase.clearFocus();
                    holder.etPiece.clearFocus();
                    holder.etBatch.clearFocus();
                    if (holder.etCase.getText().toString().length() != 0) {
                        int value = Integer.parseInt(holder.etCase.getText().toString());
                        value = value + 1;
                        model.setCase_qty(String.valueOf(value));
                        notifyItemChanged(position);
                    } else {
                        model.setCase_qty("1");
                        notifyItemChanged(position);
                    }
                }
            });
            holder.csMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.etCase.clearFocus();
                    holder.etPiece.clearFocus();
                    holder.etBatch.clearFocus();
                    if (holder.etCase.getText().toString().length() != 0) {
                        if (Integer.valueOf(model.getCase_qty()) != 0) {
                            int value = Integer.parseInt(holder.etCase.getText().toString());
                            value = value - 1;
                            model.setCase_qty(String.valueOf(value));
                            notifyItemChanged(position);
                        }

                    } else {
                        model.setCase_qty("0");
                        notifyItemChanged(position);
                    }
                }
            });
            holder.pcPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.etCase.clearFocus();
                    holder.etPiece.clearFocus();
                    holder.etBatch.clearFocus();
                    if (holder.etPiece.getText().toString().length() != 0) {
                        int value = Integer.parseInt(holder.etPiece.getText().toString());
                        value = value + 1;
                        model.setPieces_qty(String.valueOf(value));
                        notifyItemChanged(position);
                    } else {
                        model.setPieces_qty("1");
                        notifyItemChanged(position);
                    }
                }
            });
            holder.pcMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    holder.etCase.clearFocus();
                    holder.etPiece.clearFocus();
                    holder.etBatch.clearFocus();
                    if (holder.etPiece.getText().toString().length() != 0) {
                        if (Integer.valueOf(model.getPieces_qty()) != 0) {
                            int value = Integer.parseInt(holder.etPiece.getText().toString());
                            value = value - 1;
                            model.setPieces_qty(String.valueOf(value));
                            notifyItemChanged(position);
                        }

                    } else {
                        model.setPieces_qty("0");
                        notifyItemChanged(position);
                    }
                }
            });
            holder.etCase.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    isTextEdit = b;
                    if (b) {
                        IsPCorCs = "cs";
                        holder.etCase.setText("");
                        holder.textWatcher.updatePosition(position);
                        holder.etCase.addTextChangedListener(holder.textWatcher);
                    }
                }
            });

            holder.etPiece.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    isTextEdit = b;
                    if (b) {
                        IsPCorCs = "pc";
                        holder.etPiece.setText("");
                        holder.textWatcher.updatePosition(position);
                        holder.etPiece.addTextChangedListener(holder.textWatcher);
                    }
                }
            });
            holder.etCase.removeTextChangedListener(holder.textWatcher);
            holder.etPiece.removeTextChangedListener(holder.textWatcher);

            holder.etBatch.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View view, boolean b) {
                    isTextEdit = b;
                    if (b) {
                        IsPCorCs = "bc";
                        holder.etBatch.setText("");
                        //    holder.etCase.setSelection(holder.etCase.getText().length());
                        holder.textWatcher.updatePosition(position);
                        holder.etBatch.addTextChangedListener(holder.textWatcher);
                    }
                }
            });
            holder.etBatch.removeTextChangedListener(holder.textWatcher);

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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(cContext.getResources().getString(R.string.alert), fullMessage, cContext.getResources().getString(R.string.ok), "", "");
        }
    }


    @Override
    public int getItemCount() {
        return orderList.size();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(cContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }

    public static class ViewHolderItem extends RecyclerView.ViewHolder {
        TextView tvDate;
        EditText etBatch, etCase, etPiece;
        ImageView ivPlus;
        ImageView csPlus, pcPlus, csMinus, pcMinus;
        CardView cvExpCode, cvBatchCode, cvCsQty, cvPcQty,cvDate;
        public CustomTextWatcher textWatcher;
        SwipeRevealLayout swipeRevealLayout;
        RelativeLayout deleteLayout;

        public ViewHolderItem(@NonNull View itemView, CustomTextWatcher watcher) {
            super(itemView);
            this.textWatcher = watcher;
            tvDate = itemView.findViewById(R.id.exp_date);
            etBatch = itemView.findViewById(R.id.bathcode);
            etCase = itemView.findViewById(R.id.cs_qty);
            etPiece = itemView.findViewById(R.id.pc_qty);
            csPlus = itemView.findViewById(R.id.plus);
            pcPlus = itemView.findViewById(R.id.plus2);
            csMinus = itemView.findViewById(R.id.minus);
            pcMinus = itemView.findViewById(R.id.minus2);
            swipeRevealLayout = itemView.findViewById(R.id.sl_swipe_layout_inv);
            deleteLayout = itemView.findViewById(R.id.rel_delete_inv);
            cvDate = itemView.findViewById(R.id.cv_date_add_inv);
//            minus4 = itemView.findViewById(R.id.minus3);
//            cvExpCode = itemView.findViewById(R.id.cv_date);
//            cvBatchCode = itemView.findViewById(R.id.cv_bathcode);
//            cvCsQty = itemView.findViewById(R.id.cv_cs_qty);
//            cvPcQty = itemView.findViewById(R.id.cv_pc_qty1);
//

        }
    }


    public class CustomTextWatcher implements TextWatcher {

        private int position;


        public void updatePosition(int position) {
            this.position = position;
        }

        @Override
        public void afterTextChanged(Editable s) {
            try {
                if (isTextEdit) {
                    if (!s.toString().trim().isEmpty()) {
                        if (IsPCorCs.equals("cs")) {
                            orderList.get(position).setCase_qty(s.toString().trim());
                        } else if (IsPCorCs.equals("pc")) {
                            orderList.get(position).setPieces_qty(s.toString().trim());
                        } else if (IsPCorCs.equals("bc")) {
                            orderList.get(position).setBatch_code(s.toString().trim());
                        }
                    } else {
                        if (IsPCorCs.equals("cs")) {
                            orderList.get(position).setCase_qty("0");
                        } else if (IsPCorCs.equals("pc")) {
                            orderList.get(position).setPieces_qty("0");
                        }
                    }
                }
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
    }
}